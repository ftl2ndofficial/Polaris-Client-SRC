package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;
import polaris.utils.render.world.glow.Glow3D;

public final class PrismESP
extends Module {
    private static PrismESP instance;
    private static final float[][] OCT;
    private static final int[][] EDGES;
    private static final int[][] FACES;
    private static final List<CrystalDef> BODY_CRYSTALS;
    private final ColorSetting color = this.register(new ColorSetting("Color", "Crystal color.", new Color(80, 180, 255)));
    private final NumberSetting size = this.register(new NumberSetting("Size", "Crystal size multiplier.", 1.0, 0.4, 2.2, 0.05));
    private final NumberSetting range = this.register(new NumberSetting("Range", "Render range.", 64.0, 8.0, 256.0, 1.0));
    private final NumberSetting spinSpeed = this.register(new NumberSetting("Spin", "Crystal spin speed.", 1.0, 0.0, 5.0, 0.1));
    private final NumberSetting limbFollow = this.register(new NumberSetting("Limb Follow", "How strongly limbs follow walk cycle.", 1.0, 0.0, 2.0, 0.05));
    private final BooleanSetting hidePlayers = this.register(new BooleanSetting("Hide Players", "Hide original player models.", true));
    private final BooleanSetting filled = this.register(new BooleanSetting("Filled", "Draw filled crystal faces.", true));
    private final BooleanSetting lines = this.register(new BooleanSetting("Edges", "Draw crystal edges.", true));
    private final BooleanSetting showGlow = this.register(new BooleanSetting("Glow", "Show body glow.", true));
    private final BooleanSetting self = this.register(new BooleanSetting("Self", "Render on yourself (F5).", false));

    private static List<CrystalDef> buildBodyMap() {
        ArrayList<CrystalDef> list = new ArrayList<CrystalDef>();
        int p = 0;
        list.add(new CrystalDef(0.0f, 1.72f, 0.0f, 0.2f, 0.22f, 0.2f, Limb.HEAD, p++));
        list.add(new CrystalDef(0.12f, 1.62f, 0.06f, 0.1f, 0.11f, 0.1f, Limb.HEAD, p++));
        list.add(new CrystalDef(-0.12f, 1.62f, 0.06f, 0.1f, 0.11f, 0.1f, Limb.HEAD, p++));
        list.add(new CrystalDef(0.0f, 1.58f, -0.1f, 0.11f, 0.12f, 0.11f, Limb.HEAD, p++));
        list.add(new CrystalDef(0.0f, 1.28f, 0.08f, 0.16f, 0.14f, 0.12f, Limb.BODY, p++));
        list.add(new CrystalDef(0.0f, 1.1f, 0.1f, 0.18f, 0.16f, 0.13f, Limb.BODY, p++));
        list.add(new CrystalDef(0.0f, 0.92f, 0.08f, 0.17f, 0.14f, 0.12f, Limb.BODY, p++));
        list.add(new CrystalDef(0.0f, 0.76f, 0.04f, 0.15f, 0.12f, 0.11f, Limb.BODY, p++));
        list.add(new CrystalDef(0.16f, 1.15f, 0.02f, 0.1f, 0.12f, 0.09f, Limb.BODY, p++));
        list.add(new CrystalDef(-0.16f, 1.15f, 0.02f, 0.1f, 0.12f, 0.09f, Limb.BODY, p++));
        list.add(new CrystalDef(0.14f, 0.95f, 0.02f, 0.09f, 0.11f, 0.08f, Limb.BODY, p++));
        list.add(new CrystalDef(-0.14f, 0.95f, 0.02f, 0.09f, 0.11f, 0.08f, Limb.BODY, p++));
        list.add(new CrystalDef(0.0f, 1.18f, -0.1f, 0.12f, 0.14f, 0.1f, Limb.BODY, p++));
        list.add(new CrystalDef(0.0f, 0.98f, -0.09f, 0.12f, 0.13f, 0.1f, Limb.BODY, p++));
        list.add(new CrystalDef(-0.36f, 1.38f, 0.0f, 0.11f, 0.12f, 0.11f, Limb.ARM_R, p++));
        list.add(new CrystalDef(-0.38f, 1.22f, 0.0f, 0.1f, 0.13f, 0.1f, Limb.ARM_R, p++));
        list.add(new CrystalDef(-0.4f, 1.05f, 0.0f, 0.09f, 0.12f, 0.09f, Limb.ARM_R, p++));
        list.add(new CrystalDef(-0.42f, 0.88f, 0.0f, 0.09f, 0.12f, 0.09f, Limb.ARM_R, p++));
        list.add(new CrystalDef(-0.43f, 0.72f, 0.0f, 0.08f, 0.1f, 0.08f, Limb.ARM_R, p++));
        list.add(new CrystalDef(0.36f, 1.38f, 0.0f, 0.11f, 0.12f, 0.11f, Limb.ARM_L, p++));
        list.add(new CrystalDef(0.38f, 1.22f, 0.0f, 0.1f, 0.13f, 0.1f, Limb.ARM_L, p++));
        list.add(new CrystalDef(0.4f, 1.05f, 0.0f, 0.09f, 0.12f, 0.09f, Limb.ARM_L, p++));
        list.add(new CrystalDef(0.42f, 0.88f, 0.0f, 0.09f, 0.12f, 0.09f, Limb.ARM_L, p++));
        list.add(new CrystalDef(0.43f, 0.72f, 0.0f, 0.08f, 0.1f, 0.08f, Limb.ARM_L, p++));
        list.add(new CrystalDef(-0.14f, 0.62f, 0.0f, 0.12f, 0.14f, 0.11f, Limb.LEG_R, p++));
        list.add(new CrystalDef(-0.14f, 0.42f, 0.0f, 0.11f, 0.14f, 0.1f, Limb.LEG_R, p++));
        list.add(new CrystalDef(-0.14f, 0.24f, 0.0f, 0.1f, 0.13f, 0.1f, Limb.LEG_R, p++));
        list.add(new CrystalDef(-0.14f, 0.08f, 0.02f, 0.11f, 0.1f, 0.12f, Limb.LEG_R, p++));
        list.add(new CrystalDef(0.14f, 0.62f, 0.0f, 0.12f, 0.14f, 0.11f, Limb.LEG_L, p++));
        list.add(new CrystalDef(0.14f, 0.42f, 0.0f, 0.11f, 0.14f, 0.1f, Limb.LEG_L, p++));
        list.add(new CrystalDef(0.14f, 0.24f, 0.0f, 0.1f, 0.13f, 0.1f, Limb.LEG_L, p++));
        list.add(new CrystalDef(0.14f, 0.08f, 0.02f, 0.11f, 0.1f, 0.12f, Limb.LEG_L, p++));
        return List.copyOf(list);
    }

    public PrismESP() {
        super("PrismESP", "Full-body animated crystal suit on players.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static PrismESP getInstance() {
        return instance;
    }

    public static boolean shouldHidePlayers() {
        return instance != null && instance.isEnabled() && (Boolean)PrismESP.instance.hidePlayers.getValue() != false;
    }

    @SubscribeEvent
    private void onRender(WorldRenderEvent event) {
        if (PrismESP.mc.player == null || PrismESP.mc.world == null) {
            return;
        }
        float partial = event.getPartialTicks();
        Vec3d cam = PrismESP.mc.gameRenderer.getCamera().getCameraPos();
        MatrixStack stack = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        float rangeSq = this.range.getFloat() * this.range.getFloat();
        int baseColor = this.color.getValue().getRGB();
        float scaleMul = this.size.getFloat();
        float spin = this.spinSpeed.getFloat();
        float limbMul = this.limbFollow.getFloat();
        long time = System.currentTimeMillis();
        ArrayList<Object> targets = new ArrayList<Object>();
        for (Object player : PrismESP.mc.world.getPlayers()) {
            double dz;
            double dy;
            double d;
            if (player == PrismESP.mc.player && !((Boolean)this.self.getValue()).booleanValue() || player == PrismESP.mc.player && PrismESP.mc.options.getPerspective().isFirstPerson() || !player.isAlive() || (d = player.getX() - PrismESP.mc.player.getX()) * d + (dy = player.getY() - PrismESP.mc.player.getY()) * dy + (dz = player.getZ() - PrismESP.mc.player.getZ()) * dz > (double)rangeSq) continue;
            targets.add(player);
        }
        if (targets.isEmpty()) {
            return;
        }
        if (((Boolean)this.filled.getValue()).booleanValue()) {
            VertexConsumer fill = provider.getBuffer(ClientPipelines.CRYSTAL_FILLED);
            for (AbstractClientPlayerEntity TrackedPosition : targets) {
                this.drawPlayer(stack, fill, null, null, TrackedPosition, cam, partial, baseColor, scaleMul, spin, limbMul, time, true, false, false);
            }
            provider.draw(ClientPipelines.CRYSTAL_FILLED);
        }
        if (((Boolean)this.lines.getValue()).booleanValue()) {
            VertexConsumer lineVc = provider.getBuffer(ClientPipelines.WORLD_PARTICLES_LINES);
            for (AbstractClientPlayerEntity abstractClientPlayerEntity3 : targets) {
                this.drawPlayer(stack, null, lineVc, null, abstractClientPlayerEntity3, cam, partial, baseColor, scaleMul, spin, limbMul, time, false, true, false);
            }
            provider.draw(ClientPipelines.WORLD_PARTICLES_LINES);
        }
        if (((Boolean)this.showGlow.getValue()).booleanValue()) {
            for (Object player : targets) {
                double d = MathHelper.lerp((double)partial, (double)((AbstractClientPlayerEntity)player).lastX, (double)player.getX());
                double wy = MathHelper.lerp((double)partial, (double)((AbstractClientPlayerEntity)player).lastY, (double)player.getY()) + 1.0;
                double wz = MathHelper.lerp((double)partial, (double)((AbstractClientPlayerEntity)player).lastZ, (double)player.getZ());
                Glow3D.begin();
                Glow3D.glow(d, wy + 0.2, wz, 0.55f * scaleMul, baseColor, 0.4f);
                Glow3D.glow(d, wy - 0.3, wz, 0.4f * scaleMul, baseColor, 0.25f);
                Glow3D.end();
            }
        }
    }

    private void drawPlayer(MatrixStack stack, VertexConsumer fill, VertexConsumer lines, VertexConsumer glow, AbstractClientPlayerEntity player, Vec3d cam, float partial, int baseColor, float scaleMul, float spin, float limbMul, long time, boolean doFill, boolean doLines, boolean doGlow) {
        double px = MathHelper.lerp((double)partial, (double)player.lastX, (double)player.getX()) - cam.x;
        double py = MathHelper.lerp((double)partial, (double)player.lastY, (double)player.getY()) - cam.y;
        double pz = MathHelper.lerp((double)partial, (double)player.lastZ, (double)player.getZ()) - cam.z;
        float bodyYaw = MathHelper.lerpAngleDegrees((float)partial, (float)player.lastBodyYaw, (float)player.bodyYaw);
        float headYaw = MathHelper.lerpAngleDegrees((float)partial, (float)player.lastHeadYaw, (float)player.headYaw);
        float headPitch = MathHelper.lerp((float)partial, (float)player.lastPitch, (float)player.getPitch());
        float walkPos = player.limbAnimator.getAnimationProgress(partial);
        float walkSpeed = MathHelper.clamp((float)player.limbAnimator.getAmplitude(partial), (float)0.0f, (float)1.0f);
        float swing = walkPos * 0.6662f;
        float swingAmt = walkSpeed * 1.4f * limbMul;
        boolean crouch = player.isInSneakingPose();
        float crouchOff = crouch ? -0.18f : 0.0f;
        float headRelYaw = MathHelper.wrapDegrees((float)(headYaw - bodyYaw));
        float armR = MathHelper.cos((double)swing) * swingAmt * 48.0f;
        float armL = MathHelper.cos((double)(swing + (float)Math.PI)) * swingAmt * 48.0f;
        float legR = MathHelper.cos((double)(swing + (float)Math.PI)) * swingAmt * 42.0f;
        float legL = MathHelper.cos((double)swing) * swingAmt * 42.0f;
        if (player.handSwinging) {
            float sp = player.getHandSwingProgress(partial);
            armR += -MathHelper.sin((double)(sp * (float)Math.PI)) * 55.0f;
        }
        stack.push();
        stack.translate(px, py, pz);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-bodyYaw));
        for (CrystalDef def : BODY_CRYSTALS) {
            float limbPitch = 0.0f;
            float limbRoll = 0.0f;
            float partYaw = 0.0f;
            float rootX = 0.0f;
            float rootY = 0.0f;
            float rootZ = 0.0f;
            switch (def.limb.ordinal()) {
                case 0: {
                    rootY = crouch ? 1.38f : 1.52f;
                    partYaw = headRelYaw;
                    limbPitch = headPitch * 0.55f;
                    break;
                }
                case 1: {
                    rootY = crouchOff;
                    limbPitch = crouch ? 16.0f : 0.0f;
                    break;
                }
                case 2: {
                    rootX = -0.32f;
                    rootY = crouch ? 1.2f : 1.35f;
                    limbPitch = armR;
                    limbRoll = walkSpeed * 5.0f;
                    break;
                }
                case 3: {
                    rootX = 0.32f;
                    rootY = crouch ? 1.2f : 1.35f;
                    limbPitch = armL;
                    limbRoll = -walkSpeed * 5.0f;
                    break;
                }
                case 4: {
                    rootX = -0.12f;
                    rootY = crouch ? 0.55f : 0.7f;
                    limbPitch = legR;
                    break;
                }
                case 5: {
                    rootX = 0.12f;
                    rootY = crouch ? 0.55f : 0.7f;
                    limbPitch = legL;
                }
            }
            float localX = def.ox - rootX;
            float localY = def.oy - rootY + (def.limb == Limb.BODY || def.limb == Limb.HEAD ? crouchOff : 0.0f);
            float localZ = def.oz - rootZ;
            if (def.limb == Limb.HEAD) {
                localX = def.ox;
                localY = def.oy - (crouch ? 1.38f : 1.52f) + crouchOff * 0.3f;
                localZ = def.oz;
            }
            if (def.limb == Limb.BODY) {
                localX = def.ox;
                localY = def.oy + crouchOff;
                localZ = def.oz;
            }
            float bob = MathHelper.sin((double)((float)time * 0.0038f + (float)def.phase * 0.7f)) * 0.012f;
            float pulse = 1.0f + MathHelper.sin((double)((float)time * 0.0045f + (float)def.phase * 0.55f)) * 0.05f;
            float spinY = (float)(time % 9000L) / 9000.0f * 360.0f * spin + (float)def.phase * 17.0f;
            float spinX = MathHelper.sin((double)((float)time * 0.0022f + (float)def.phase * 0.4f)) * 10.0f;
            stack.push();
            if (def.limb != Limb.BODY) {
                stack.translate(rootX, rootY, rootZ);
                if (def.limb == Limb.HEAD) {
                    stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-partYaw));
                }
                stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(limbPitch));
                stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(limbRoll));
                stack.translate(localX, localY + bob, localZ);
            } else {
                stack.translate(localX, localY + bob, localZ);
                stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(limbPitch));
            }
            stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(spinY));
            stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(spinX));
            stack.scale(def.sx * scaleMul * pulse, def.sy * scaleMul * pulse, def.sz * scaleMul * pulse);
            MatrixStack.Entry entry = stack.peek();
            boolean isHead = def.limb == Limb.HEAD;
            int fillCol = ColorUtil.withAlpha(baseColor, isHead ? 100 : 70);
            int lineCol = ColorUtil.withAlpha(baseColor, isHead ? 255 : 200);
            if (doFill && fill != null) {
                for (int[] face : FACES) {
                    float[] a = OCT[face[0]];
                    float[] b = OCT[face[1]];
                    float[] c = OCT[face[2]];
                    fill.vertex(entry, a[0], a[1], a[2]).color(fillCol);
                    fill.vertex(entry, b[0], b[1], b[2]).color(fillCol);
                    fill.vertex(entry, c[0], c[1], c[2]).color(fillCol);
                    fill.vertex(entry, c[0], c[1], c[2]).color(fillCol);
                }
            }
            if (doLines && lines != null) {
                for (int[] edge : EDGES) {
                    float[] from = OCT[edge[0]];
                    float[] to = OCT[edge[1]];
                    lines.vertex(entry, from[0], from[1], from[2]).color(lineCol);
                    lines.vertex(entry, to[0], to[1], to[2]).color(lineCol);
                }
            }
            stack.pop();
        }
        stack.pop();
    }

    static {
        OCT = new float[][]{{0.0f, 1.15f, 0.0f}, {0.0f, -1.15f, 0.0f}, {0.0f, 0.0f, 1.0f}, {0.0f, 0.0f, -1.0f}, {-1.0f, 0.0f, 0.0f}, {1.0f, 0.0f, 0.0f}};
        EDGES = new int[][]{{0, 2}, {0, 3}, {0, 4}, {0, 5}, {1, 2}, {1, 3}, {1, 4}, {1, 5}, {2, 5}, {5, 3}, {3, 4}, {4, 2}};
        FACES = new int[][]{{0, 2, 5}, {0, 5, 3}, {0, 3, 4}, {0, 4, 2}, {1, 5, 2}, {1, 3, 5}, {1, 4, 3}, {1, 2, 4}};
        BODY_CRYSTALS = PrismESP.buildBodyMap();
    }

    private static final class CrystalDef {
        final float ox;
        final float oy;
        final float oz;
        final float sx;
        final float sy;
        final float sz;
        final Limb limb;
        final int phase;

        CrystalDef(float ox, float oy, float oz, float sx, float sy, float sz, Limb limb, int phase) {
            this.ox = ox;
            this.oy = oy;
            this.oz = oz;
            this.sx = sx;
            this.sy = sy;
            this.sz = sz;
            this.limb = limb;
            this.phase = phase;
        }
    }

    private static enum Limb {
        HEAD,
        BODY,
        ARM_R,
        ARM_L,
        LEG_R,
        LEG_L;

    }
}

