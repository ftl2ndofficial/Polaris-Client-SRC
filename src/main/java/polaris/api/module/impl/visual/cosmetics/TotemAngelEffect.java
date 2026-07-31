package polaris.api.module.impl.visual.cosmetics;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.IMinecraft;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;

public final class TotemAngelEffect
implements IMinecraft {
    private static final int TOTEM_EVENT_ID = 35;
    private static final float UNIT = 0.0625f;
    private static final int MAX_GHOSTS = 8;
    private static final float[][] WING_SHAPE = new float[][]{{0.06f, 0.08f, 0.95f}, {0.22f, 0.38f, 0.88f}, {0.48f, 0.78f, 0.72f}, {0.78f, 0.42f, 0.62f}, {1.06f, 0.58f, 0.5f}, {1.28f, 0.22f, 0.38f}, {1.18f, -0.08f, 0.34f}, {1.32f, -0.48f, 0.26f}, {1.02f, -0.38f, 0.28f}, {0.96f, -0.86f, 0.18f}, {0.66f, -0.62f, 0.22f}, {0.42f, -1.08f, 0.14f}, {0.18f, -0.48f, 0.22f}, {0.08f, -0.12f, 0.55f}};
    private final BooleanSetting enabled = new BooleanSetting("Totem Angel", "Angel ghost with wings on totem pop.", false);
    private final NumberSetting riseHeight = new NumberSetting("Angel Rise Height", "How high the ghost floats.", 3.2, 0.5, 6.0, 0.1);
    private final NumberSetting lifetime = new NumberSetting("Angel Lifetime", "Ghost lifetime in seconds.", 3.2, 0.5, 7.0, 0.1);
    private final NumberSetting wingSize = new NumberSetting("Angel Wing Size", "Wing scale.", 1.15, 0.5, 2.0, 0.05);
    private final ColorSetting color = new ColorSetting("Angel Color", "Ghost color.", new Color(127, 242, 255, 200));
    private final List<Ghost> ghosts = new ArrayList<Ghost>();

    public TotemAngelEffect() {
        this.riseHeight.visibleWhen(this.enabled::getValue);
        this.lifetime.visibleWhen(this.enabled::getValue);
        this.wingSize.visibleWhen(this.enabled::getValue);
        this.color.visibleWhen(this.enabled::getValue);
    }

    public List<Setting<?>> settings() {
        return List.of(this.enabled, this.riseHeight, this.lifetime, this.wingSize, this.color);
    }

    public boolean isOn() {
        return (Boolean)this.enabled.getValue();
    }

    public void onDisable() {
        this.ghosts.clear();
    }

    public void onPacket(PacketEvent event) {
        try {
            PlayerEntity player;
            if (!event.isReceive() || TotemAngelEffect.mc.world == null) {
                return;
            }
            Packet<?> packet2 = event.getPacket();
            if (!(packet2 instanceof EntityStatusS2CPacket)) {
                return;
            }
            EntityStatusS2CPacket packet = (EntityStatusS2CPacket)packet2;
            if (packet.getStatus() != 35) {
                return;
            }
            Entity entity = packet.getEntity((World)TotemAngelEffect.mc.world);
            if (!(entity instanceof PlayerEntity) || !(player = (PlayerEntity)entity).isAlive()) {
                return;
            }
            if (this.ghosts.size() >= 8) {
                this.ghosts.remove(0);
            }
            float bodyYaw = MathHelper.lerpAngleDegrees((float)1.0f, (float)player.lastBodyYaw, (float)player.bodyYaw);
            this.ghosts.add(new Ghost(player.getX(), player.getY(), player.getZ(), bodyYaw, System.currentTimeMillis()));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public void onWorldRender(WorldRenderEvent event) {
        if (this.ghosts.isEmpty() || TotemAngelEffect.mc.player == null || TotemAngelEffect.mc.world == null) {
            return;
        }
        try {
            long now = System.currentTimeMillis();
            float lifeMs = this.lifetime.getFloat() * 1000.0f;
            Iterator<Ghost> it = this.ghosts.iterator();
            while (it.hasNext()) {
                if (!((float)(now - it.next().startTime) >= lifeMs)) continue;
                it.remove();
            }
            if (this.ghosts.isEmpty()) {
                return;
            }
            Vec3d cam = TotemAngelEffect.mc.gameRenderer.getCamera().getCameraPos();
            MatrixStack stack = event.getStack();
            VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
            int baseColor = this.color.getValue().getRGB();
            for (Ghost ghost : this.ghosts) {
                float progress = (float)(now - ghost.startTime) / lifeMs;
                if (progress < 0.0f || progress >= 1.0f) continue;
                this.renderGhost(stack, provider, ghost, cam, baseColor, progress);
            }
            provider.draw(ClientPipelines.CRYSTAL_GLOW);
            provider.draw(ClientPipelines.CRYSTAL_FILLED);
        }
        catch (Throwable t) {
            this.ghosts.clear();
        }
    }

    private void renderGhost(MatrixStack stack, VertexConsumerProvider.Immediate provider, Ghost ghost, Vec3d cam, int baseColor, float progress) {
        double rise = (Double)this.riseHeight.getValue() * this.easeOutCubic(Math.min(progress, 0.75f) / 0.75f);
        float alpha = this.ghostAlpha(progress);
        if (alpha <= 0.01f) {
            return;
        }
        int col = ColorUtil.withAlpha(baseColor, (int)(alpha * 255.0f));
        int wingCol = ColorUtil.withAlpha(baseColor, (int)(alpha * 210.0f));
        float flap = MathHelper.sin((double)(progress * 14.0f)) * 16.0f * (1.0f - progress * 0.4f);
        float open = 18.0f + flap + progress * 22.0f;
        float spin = progress * 12.0f;
        float wScale = this.wingSize.getFloat() * (0.85f + 0.2f * (1.0f - progress));
        stack.push();
        stack.translate(ghost.x - cam.x, ghost.y - cam.y + rise, ghost.z - cam.z);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - ghost.bodyYaw + spin));
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.translate(0.0, -1.501, 0.0);
        float split = this.splitProgress(progress);
        float headRise = -7.0f * split;
        float armLift = -4.0f * split;
        float armSpread = 6.0f * split;
        float legDrop = 4.0f * split;
        float legSpread = 2.5f * split;
        VertexConsumer body = provider.getBuffer(ClientPipelines.CRYSTAL_FILLED);
        this.part(stack, body, col, 0.0f, 0.0f, 0.0f, 0.0f, headRise, 0.0f, -4, -8, -4, 4, 0, 4);
        this.part(stack, body, col, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4, 0, -2, 4, 12, 2);
        this.part(stack, body, col, -5.0f, 2.0f, 0.0f, -armSpread, armLift, 0.0f, -3, -2, -2, 1, 10, 2);
        this.part(stack, body, col, 5.0f, 2.0f, 0.0f, armSpread, armLift, 0.0f, -1, -2, -2, 3, 10, 2);
        this.part(stack, body, col, -1.9f, 12.0f, 0.0f, -legSpread, legDrop, 0.0f, -2, 0, -2, 2, 12, 2);
        this.part(stack, body, col, 1.9f, 12.0f, 0.0f, legSpread, legDrop, 0.0f, -2, 0, -2, 2, 12, 2);
        stack.push();
        stack.translate(0.0f, 0.25f, 0.15625f);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(wScale, wScale, wScale);
        int glow = ColorUtil.lerpColor(wingCol, -1, 0.4f);
        int core = ColorUtil.lerpColor(wingCol, -1, 0.6f);
        this.wingSide(stack, provider, -1.0f, open, flap, wingCol, glow, core, alpha);
        this.wingSide(stack, provider, 1.0f, open, flap, wingCol, glow, core, alpha);
        stack.pop();
        stack.pop();
    }

    private void wingSide(MatrixStack stack, VertexConsumerProvider.Immediate provider, float side, float open, float flap, int base, int glow, int core, float alpha) {
        stack.push();
        stack.translate(side * 0.07f, 0.0f, 0.04f);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(side * open));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(side * (-10.0f + flap * 0.15f)));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-4.0f + flap * 0.2f * side));
        VertexConsumer glowVc = provider.getBuffer(ClientPipelines.CRYSTAL_GLOW);
        this.membrane(stack, glowVc, side, 1.26f, ColorUtil.withAlpha(glow, (int)(55.0f * alpha)), ColorUtil.withAlpha(glow, 0));
        glowVc = provider.getBuffer(ClientPipelines.CRYSTAL_GLOW);
        this.membrane(stack, glowVc, side, 0.9f, ColorUtil.withAlpha(core, (int)(65.0f * alpha)), ColorUtil.withAlpha(core, 0));
        VertexConsumer fill = provider.getBuffer(ClientPipelines.CRYSTAL_FILLED);
        this.membrane(stack, fill, side, 1.0f, ColorUtil.withAlpha(base, (int)(200.0f * alpha)), ColorUtil.withAlpha(base, (int)(12.0f * alpha)));
        stack.pop();
    }

    private void membrane(MatrixStack stack, VertexConsumer vc, float side, float scale, int rootColor, int edgeColor) {
        MatrixStack.Entry pose = stack.peek();
        for (int i = 0; i < WING_SHAPE.length; ++i) {
            float[] cur = WING_SHAPE[i];
            float[] next = WING_SHAPE[(i + 1) % WING_SHAPE.length];
            int cCur = ColorUtil.withAlpha(edgeColor, MathHelper.clamp((int)((int)((float)ColorUtil.getAlpha(edgeColor) * cur[2])), (int)0, (int)255));
            int cNext = ColorUtil.withAlpha(edgeColor, MathHelper.clamp((int)((int)((float)ColorUtil.getAlpha(edgeColor) * next[2])), (int)0, (int)255));
            vc.vertex(pose, 0.0f, 0.0f, 0.0f).color(rootColor);
            vc.vertex(pose, side * cur[0] * scale, cur[1] * scale, 0.0f).color(cCur);
            vc.vertex(pose, side * next[0] * scale, next[1] * scale, 0.0f).color(cNext);
            vc.vertex(pose, side * next[0] * scale, next[1] * scale, 0.0f).color(cNext);
        }
    }

    private void part(MatrixStack stack, VertexConsumer vc, int color, float pivotX, float pivotY, float pivotZ, float offX, float offY, float offZ, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        stack.push();
        stack.translate((pivotX + offX) * 0.0625f, (pivotY + offY) * 0.0625f, (pivotZ + offZ) * 0.0625f);
        this.box(stack.peek(), vc, color, (float)minX * 0.0625f, (float)minY * 0.0625f, (float)minZ * 0.0625f, (float)maxX * 0.0625f, (float)maxY * 0.0625f, (float)maxZ * 0.0625f);
        stack.pop();
    }

    private void box(MatrixStack.Entry pose, VertexConsumer vc, int c, float x1, float y1, float z1, float x2, float y2, float z2) {
        this.face(pose, vc, c, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
        this.face(pose, vc, c, x2, y1, z1, x1, y1, z1, x1, y2, z1, x2, y2, z1);
        this.face(pose, vc, c, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
        this.face(pose, vc, c, x1, y1, z2, x1, y1, z1, x2, y1, z1, x2, y1, z2);
        this.face(pose, vc, c, x2, y1, z2, x2, y1, z1, x2, y2, z1, x2, y2, z2);
        this.face(pose, vc, c, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
    }

    private void face(MatrixStack.Entry pose, VertexConsumer vc, int c, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4) {
        vc.vertex(pose, x1, y1, z1).color(c);
        vc.vertex(pose, x2, y2, z2).color(c);
        vc.vertex(pose, x3, y3, z3).color(c);
        vc.vertex(pose, x4, y4, z4).color(c);
    }

    private double easeOutCubic(double v) {
        double c = MathHelper.clamp((float)((float)v), (float)0.0f, (float)1.0f);
        return 1.0 - Math.pow(1.0 - c, 3.0);
    }

    private float ghostAlpha(float progress) {
        float c = MathHelper.clamp((float)progress, (float)0.0f, (float)1.0f);
        float fadeIn = this.easeOut(MathHelper.clamp((float)(c / 0.12f), (float)0.0f, (float)1.0f));
        float fadeOut = 1.0f - this.easeOut(MathHelper.clamp((float)((c - 0.4f) / 0.6f), (float)0.0f, (float)1.0f));
        return 0.78f * fadeIn * fadeOut;
    }

    private float splitProgress(float progress) {
        return this.easeOut(MathHelper.clamp((float)((progress - 0.28f) / 0.55f), (float)0.0f, (float)1.0f));
    }

    private float easeOut(float v) {
        return 1.0f - (float)Math.pow(1.0f - v, 3.0);
    }

    private static final class Ghost {
        final double x;
        final double y;
        final double z;
        final float bodyYaw;
        final long startTime;

        Ghost(double x, double y, double z, float bodyYaw, long startTime) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.bodyYaw = bodyYaw;
            this.startTime = startTime;
        }
    }
}

