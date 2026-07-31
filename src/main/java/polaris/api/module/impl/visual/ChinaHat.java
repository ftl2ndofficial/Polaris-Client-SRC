package polaris.api.module.impl.visual;

import java.awt.Color;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.api.drag.impl.HudTheme;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;

public final class ChinaHat
extends Module {
    private static final String COLOR_THEME = "Theme";
    private static final String COLOR_CUSTOM = "Custom";
    private static final int SEGMENTS = 96;
    private static final float HEAD_PIVOT = 1.501f;
    private static final float BRIM_ABOVE_PIVOT = 0.503f;
    private static final float CROUCH_DROP = 0.28f;
    private static final float[][] RING_BANDS = new float[][]{{0.0f, 0.07f}, {-0.13f, -0.08f}};
    private static final float[] RING_ALPHA = new float[]{0.68f, 0.42f};
    private static final float TIP_ALPHA = 0.58f;
    private final BooleanSetting self = this.register(new BooleanSetting("Self", "Render on yourself.", true));
    private final BooleanSetting players = this.register(new BooleanSetting("Players", "Render on other players.", true));
    private final NumberSetting radius = this.register(new NumberSetting("Radius", "Brim radius.", 0.56, 0.3, 1.0, 0.01));
    private final NumberSetting height = this.register(new NumberSetting("Height", "Cone height.", 0.27, 0.1, 0.7, 0.01));
    private final NumberSetting lift = this.register(new NumberSetting("Lift", "Extra height above the head.", 0.0, -0.2, 0.5, 0.01));
    private final NumberSetting opacity = this.register(new NumberSetting("Opacity", "Brim opacity (%).", 92.0, 10.0, 100.0, 1.0));
    private final BooleanSetting rings = this.register(new BooleanSetting("Rings", "Decorative rings around the cone.", true));
    private final NumberSetting ringPosition = this.register(new NumberSetting("Ring Position", "Where the rings sit: 0 = tip, 1 = brim.", 0.86, 0.15, 1.0, 0.01));
    private final BooleanSetting underside = this.register(new BooleanSetting("Underside", "Fill the hat from below.", true));
    private final NumberSetting spinSpeed = this.register(new NumberSetting("Spin", "Rotation speed (0 = static).", 0.0, 0.0, 120.0, 1.0));
    private final NumberSetting bob = this.register(new NumberSetting("Bob", "Floating amplitude (0 = off).", 0.0, 0.0, 0.12, 0.005));
    private final ModeSetting colorMode = this.register(new ModeSetting("Color", "Where the hat takes its colour from.", "Theme", "Theme", "Custom"));
    private final ColorSetting customColor = this.register(new ColorSetting("Custom Color", "Hat colour.", new Color(255, 120, 90)));

    public ChinaHat() {
        super("ChinaHat", "Conical hat above the head, in the theme colour.", ModuleCategory.VISUAL);
        this.customColor.visibleWhen(() -> this.colorMode.is(COLOR_CUSTOM));
        this.ringPosition.visibleWhen(this.rings::getValue);
    }

    @SubscribeEvent
    private void onRender(WorldRenderEvent event) {
        if (ChinaHat.mc.player == null || ChinaHat.mc.world == null) {
            return;
        }
        float partial = event.getPartialTicks();
        Vec3d cam = ChinaHat.mc.gameRenderer.getCamera().getCameraPos();
        MatrixStack stack = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        if (((Boolean)this.self.getValue()).booleanValue() && !ChinaHat.mc.options.getPerspective().isFirstPerson() && this.isRenderable((PlayerEntity)ChinaHat.mc.player)) {
            this.renderHat(stack, provider, (PlayerEntity)ChinaHat.mc.player, partial, cam);
        }
        if (((Boolean)this.players.getValue()).booleanValue()) {
            for (PlayerEntity player : ChinaHat.mc.world.getPlayers()) {
                if (player == ChinaHat.mc.player || !this.isRenderable(player)) continue;
                this.renderHat(stack, provider, player, partial, cam);
            }
        }
        provider.draw(ClientPipelines.CRYSTAL_GLOW);
        provider.draw(ClientPipelines.CRYSTAL_FILLED);
    }

    private boolean isRenderable(PlayerEntity player) {
        return player != null && player.isAlive() && !player.isSpectator() && !player.isInvisible();
    }

    private void renderHat(MatrixStack stack, VertexConsumerProvider.Immediate provider, PlayerEntity player, float partial, Vec3d cam) {
        double x = MathHelper.lerp((double)partial, (double)player.lastX, (double)player.getX()) - cam.x;
        double y = MathHelper.lerp((double)partial, (double)player.lastY, (double)player.getY()) - cam.y;
        double z = MathHelper.lerp((double)partial, (double)player.lastZ, (double)player.getZ()) - cam.z;
        float pivot = 1.501f + (player.isInSneakingPose() ? -0.28f : 0.0f);
        float time = (float)(System.currentTimeMillis() % 3600000L) / 1000.0f;
        float floatY = this.bob.getFloat() <= 1.0E-4f ? 0.0f : (float)Math.sin(time * 1.7f) * this.bob.getFloat();
        stack.push();
        stack.translate(x, y + (double)pivot, z);
        float headYaw = MathHelper.lerpAngleDegrees((float)partial, (float)player.lastHeadYaw, (float)player.headYaw);
        float pitch = MathHelper.lerp((float)partial, (float)player.lastPitch, (float)player.getPitch());
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-headYaw));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(pitch));
        stack.translate(0.0f, 0.503f + this.lift.getFloat() + floatY, 0.0f);
        if (this.spinSpeed.getFloat() > 0.01f) {
            stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(time * this.spinSpeed.getFloat() % 360.0f));
        }
        int base = this.resolveColor();
        int brimAlpha = Math.round(255.0f * MathHelper.clamp((float)(this.opacity.getFloat() / 100.0f), (float)0.0f, (float)1.0f));
        int brim = ColorUtil.withAlpha(base, brimAlpha);
        int tip = ColorUtil.withAlpha(ColorUtil.lerpColor(base, ColorUtil.WHITE, 0.35f), Math.round((float)brimAlpha * 0.58f));
        float r = this.radius.getFloat();
        float h = this.height.getFloat();
        VertexConsumer filled = provider.getBuffer(ClientPipelines.CRYSTAL_FILLED);
        this.cone(stack, filled, r, h, tip, brim, false);
        if (((Boolean)this.underside.getValue()).booleanValue()) {
            this.cone(stack, filled, r * 0.995f, h * 0.98f, ColorUtil.withAlpha(tip, Math.round((float)brimAlpha * 0.35f)), ColorUtil.withAlpha(brim, Math.round((float)brimAlpha * 0.6f)), true);
        }
        if (((Boolean)this.rings.getValue()).booleanValue()) {
            VertexConsumer glow = provider.getBuffer(ClientPipelines.CRYSTAL_GLOW);
            int ringColor = ColorUtil.lerpColor(base, ColorUtil.WHITE, 0.55f);
            float anchor = this.ringPosition.getFloat();
            for (int i = 0; i < RING_BANDS.length; ++i) {
                float innerT = MathHelper.clamp((float)(anchor + RING_BANDS[i][0]), (float)0.05f, (float)1.0f);
                float outerT = MathHelper.clamp((float)(anchor + RING_BANDS[i][1]), (float)0.05f, (float)1.0f);
                if (outerT - innerT < 0.005f) continue;
                this.ring(stack, glow, r, h, innerT, outerT, ColorUtil.withAlpha(ringColor, Math.round((float)brimAlpha * RING_ALPHA[i])));
            }
        }
        stack.pop();
    }

    private void cone(MatrixStack stack, VertexConsumer buffer, float coneRadius, float coneHeight, int tipColor, int brimColor, boolean flip) {
        MatrixStack.Entry pose = stack.peek();
        float step = 0.06544985f;
        for (int i = 0; i < 96; ++i) {
            float a0 = (float)(flip ? 96 - i : i) * step;
            float a1 = (float)(flip ? 96 - i - 1 : i + 1) * step;
            float x0 = MathHelper.cos((double)a0) * coneRadius;
            float z0 = MathHelper.sin((double)a0) * coneRadius;
            float x1 = MathHelper.cos((double)a1) * coneRadius;
            float z1 = MathHelper.sin((double)a1) * coneRadius;
            buffer.vertex(pose, 0.0f, coneHeight, 0.0f).color(tipColor);
            buffer.vertex(pose, x0, 0.0f, z0).color(brimColor);
            buffer.vertex(pose, x1, 0.0f, z1).color(brimColor);
            buffer.vertex(pose, x1, 0.0f, z1).color(brimColor);
        }
    }

    private void ring(MatrixStack stack, VertexConsumer buffer, float coneRadius, float coneHeight, float innerT, float outerT, int color) {
        MatrixStack.Entry pose = stack.peek();
        float step = 0.06544985f;
        float rInner = coneRadius * innerT;
        float rOuter = coneRadius * outerT;
        float yInner = coneHeight * (1.0f - innerT) + 0.002f;
        float yOuter = coneHeight * (1.0f - outerT) + 0.002f;
        for (int i = 0; i < 96; ++i) {
            float a0 = (float)i * step;
            float a1 = (float)(i + 1) * step;
            float c0 = MathHelper.cos((double)a0);
            float s0 = MathHelper.sin((double)a0);
            float c1 = MathHelper.cos((double)a1);
            float s1 = MathHelper.sin((double)a1);
            buffer.vertex(pose, c0 * rInner, yInner, s0 * rInner).color(color);
            buffer.vertex(pose, c0 * rOuter, yOuter, s0 * rOuter).color(color);
            buffer.vertex(pose, c1 * rOuter, yOuter, s1 * rOuter).color(color);
            buffer.vertex(pose, c1 * rInner, yInner, s1 * rInner).color(color);
        }
    }

    private int resolveColor() {
        if (this.colorMode.is(COLOR_CUSTOM)) {
            return this.customColor.getValue().getRGB();
        }
        return HudTheme.current().accentColor;
    }
}

