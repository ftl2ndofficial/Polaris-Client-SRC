package polaris.api.module.impl.visual.cosmetics;

import java.awt.Color;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.IMinecraft;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;

public final class WingsEffect
implements IMinecraft {
    private static final float[][] SHAPE = new float[][]{{0.06f, 0.08f, 0.95f}, {0.22f, 0.38f, 0.88f}, {0.48f, 0.78f, 0.72f}, {0.78f, 0.42f, 0.62f}, {1.06f, 0.58f, 0.5f}, {1.28f, 0.22f, 0.38f}, {1.18f, -0.08f, 0.34f}, {1.32f, -0.48f, 0.26f}, {1.02f, -0.38f, 0.28f}, {0.96f, -0.86f, 0.18f}, {0.66f, -0.62f, 0.22f}, {0.42f, -1.08f, 0.14f}, {0.18f, -0.48f, 0.22f}, {0.08f, -0.12f, 0.55f}};
    private final BooleanSetting enabled = new BooleanSetting("Wings", "Animated translucent wings behind the back.", false);
    private final BooleanSetting self = new BooleanSetting("Wing Self", "Render on yourself.", true);
    private final BooleanSetting players = new BooleanSetting("Wing Players", "Render on other players.", false);
    private final NumberSetting size = new NumberSetting("Wing Size", "Wing scale.", 1.0, 0.6, 1.6, 0.05);
    private final NumberSetting flapSpeed = new NumberSetting("Wing Flap Speed", "Wing flap speed.", 1.0, 0.2, 2.5, 0.05);
    private final NumberSetting flapStrength = new NumberSetting("Wing Flap Strength", "How wide the wings beat.", 1.0, 0.2, 2.0, 0.05);
    private final ColorSetting color = new ColorSetting("Wing Color", "Wing color.", new Color(127, 242, 255, 220));
    private final Map<PlayerEntity, WingState> states = new IdentityHashMap<PlayerEntity, WingState>();

    public WingsEffect() {
        this.self.visibleWhen(this.enabled::getValue);
        this.players.visibleWhen(this.enabled::getValue);
        this.size.visibleWhen(this.enabled::getValue);
        this.flapSpeed.visibleWhen(this.enabled::getValue);
        this.flapStrength.visibleWhen(this.enabled::getValue);
        this.color.visibleWhen(this.enabled::getValue);
    }

    public List<Setting<?>> settings() {
        return List.of(this.enabled, this.self, this.players, this.size, this.flapSpeed, this.flapStrength, this.color);
    }

    public boolean isOn() {
        return (Boolean)this.enabled.getValue();
    }

    public void onDisable() {
        this.states.clear();
    }

    public void onWorldRender(WorldRenderEvent event) {
        if (WingsEffect.mc.player == null || WingsEffect.mc.world == null) {
            return;
        }
        float partial = event.getPartialTicks();
        Vec3d cam = WingsEffect.mc.gameRenderer.getCamera().getCameraPos();
        MatrixStack stack = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        if (((Boolean)this.self.getValue()).booleanValue() && !WingsEffect.mc.options.getPerspective().isFirstPerson() && WingsEffect.mc.player.isAlive() && !this.hasElytra((PlayerEntity)WingsEffect.mc.player)) {
            this.renderWings(stack, provider, (PlayerEntity)WingsEffect.mc.player, partial, cam);
        }
        if (((Boolean)this.players.getValue()).booleanValue()) {
            for (PlayerEntity player : WingsEffect.mc.world.getPlayers()) {
                if (player == WingsEffect.mc.player || !player.isAlive() || this.hasElytra(player)) continue;
                this.renderWings(stack, provider, player, partial, cam);
            }
        }
        this.states.keySet().removeIf(p -> p == null || !p.isAlive() || p.isRemoved());
        provider.draw(ClientPipelines.CRYSTAL_GLOW);
        provider.draw(ClientPipelines.CRYSTAL_FILLED);
    }

    private boolean hasElytra(PlayerEntity player) {
        return player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
    }

    private void renderWings(MatrixStack stack, VertexConsumerProvider.Immediate provider, PlayerEntity player, float partial, Vec3d cam) {
        WingState st = this.states.computeIfAbsent(player, p -> new WingState());
        st.tick(player, partial, this.flapSpeed.getFloat(), this.flapStrength.getFloat());
        double x = MathHelper.lerp((double)partial, (double)player.lastX, (double)player.getX()) - cam.x;
        double y = MathHelper.lerp((double)partial, (double)player.lastY, (double)player.getY()) - cam.y;
        double z = MathHelper.lerp((double)partial, (double)player.lastZ, (double)player.getZ()) - cam.z;
        int base = this.color.getValue().getRGB();
        int glow = ColorUtil.lerpColor(base, -1, 0.35f);
        int core = ColorUtil.lerpColor(base, -1, 0.6f);
        float scale = this.size.getFloat() * st.scaleMul;
        stack.push();
        stack.translate(x, y, z);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - st.bodyYaw));
        if (st.pitch != 0.0f) {
            stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(st.pitch));
        }
        stack.translate(0.0f, st.anchorY, st.anchorZ);
        stack.scale(scale, scale, scale);
        this.renderSide(stack, provider, -1.0f, st, base, glow, core);
        this.renderSide(stack, provider, 1.0f, st, base, glow, core);
        stack.pop();
    }

    private void renderSide(MatrixStack stack, VertexConsumerProvider.Immediate provider, float side, WingState st, int base, int glow, int core) {
        stack.push();
        stack.translate(side * st.sideOffset, 0.0f, 0.05f);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(side * st.openAngle));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(side * st.roll));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(st.sidePitch + st.flapPitch * side * 0.15f));
        VertexConsumer glowVc = provider.getBuffer(ClientPipelines.CRYSTAL_GLOW);
        this.membrane(stack, glowVc, side, 1.28f, ColorUtil.withAlpha(glow, 48), ColorUtil.withAlpha(glow, 0));
        this.membrane(stack, glowVc, side, 0.92f, ColorUtil.withAlpha(core, 58), ColorUtil.withAlpha(core, 0));
        VertexConsumer baseVc = provider.getBuffer(ClientPipelines.CRYSTAL_FILLED);
        this.membrane(stack, baseVc, side, 1.0f, ColorUtil.withAlpha(base, 210), ColorUtil.withAlpha(base, 16));
        stack.translate(0.0f, 0.02f, -0.015f);
        this.membrane(stack, baseVc, side, 0.86f, ColorUtil.withAlpha(base, 120), ColorUtil.withAlpha(base, 8));
        stack.pop();
    }

    private void membrane(MatrixStack stack, VertexConsumer vc, float side, float scale, int rootColor, int edgeColor) {
        MatrixStack.Entry pose = stack.peek();
        for (int i = 0; i < SHAPE.length; ++i) {
            float[] cur = SHAPE[i];
            float[] next = SHAPE[(i + 1) % SHAPE.length];
            int cCur = this.applyPointAlpha(edgeColor, cur[2]);
            int cNext = this.applyPointAlpha(edgeColor, next[2]);
            vc.vertex(pose, 0.0f, 0.0f, 0.0f).color(rootColor);
            vc.vertex(pose, side * cur[0] * scale, cur[1] * scale, 0.0f).color(cCur);
            vc.vertex(pose, side * next[0] * scale, next[1] * scale, 0.0f).color(cNext);
            vc.vertex(pose, side * next[0] * scale, next[1] * scale, 0.0f).color(cNext);
        }
    }

    private int applyPointAlpha(int color, float multiplier) {
        return ColorUtil.withAlpha(color, MathHelper.clamp((int)((int)((float)ColorUtil.getAlpha(color) * multiplier)), (int)0, (int)255));
    }

    private static final class WingState {
        float bodyYaw;
        boolean yawInit;
        float openAngle;
        float flapPhase;
        float flapPitch;
        float roll;
        float sidePitch;
        float sideOffset = 0.07f;
        float anchorY = 1.35f;
        float anchorZ = 0.1f;
        float pitch;
        float scaleMul = 1.0f;
        long lastNs = System.nanoTime();

        private WingState() {
        }

        void tick(PlayerEntity player, float partial, float speedMul, float strengthMul) {
            long now = System.nanoTime();
            float dt = Math.min(0.05f, (float)(now - this.lastNs) / 1.0E9f);
            this.lastNs = now;
            float targetYaw = MathHelper.lerpAngleDegrees((float)partial, (float)player.lastBodyYaw, (float)player.bodyYaw);
            if (!this.yawInit) {
                this.bodyYaw = targetYaw;
                this.yawInit = true;
            } else {
                float d = MathHelper.wrapDegrees((float)(targetYaw - this.bodyYaw));
                this.bodyYaw += MathHelper.clamp((float)d, (float)-18.0f, (float)18.0f) * Math.min(1.0f, dt * 14.0f);
            }
            float walk = MathHelper.clamp((float)player.limbAnimator.getAmplitude(partial), (float)0.0f, (float)1.0f);
            boolean flying = player.isGliding();
            boolean crouch = player.isInSneakingPose();
            boolean airborne = !player.isOnGround() && !flying;
            float phaseSpeed = (0.9f + walk * 2.4f + (airborne ? 1.6f : 0.0f) + (flying ? 0.4f : 0.0f)) * speedMul;
            this.flapPhase += dt * phaseSpeed * 6.5f;
            float flapWave = MathHelper.sin((double)this.flapPhase);
            float flapWave2 = MathHelper.sin((double)(this.flapPhase * 0.5f + 0.4f));
            float baseOpen = 10.0f + walk * 8.0f;
            if (flying) {
                float flightTicks = (float)player.getGlidingTicks() + partial;
                float flightProgress = MathHelper.clamp((float)(flightTicks * flightTicks / 100.0f), (float)0.0f, (float)1.0f);
                float lookPitch = MathHelper.lerp((float)partial, (float)player.lastPitch, (float)player.getPitch());
                this.pitch = flightProgress * (-90.0f - lookPitch);
                baseOpen = 28.0f + flapWave * 4.0f * strengthMul;
                this.flapPitch = flapWave * 6.0f * strengthMul;
                this.roll = -4.0f;
                this.sidePitch = -8.0f;
                this.anchorY = 0.95f;
                this.anchorZ = 0.08f;
                this.scaleMul = 0.95f;
            } else if (crouch) {
                this.pitch = 16.0f;
                baseOpen = 6.0f + flapWave * 2.0f;
                this.flapPitch = flapWave * 3.0f;
                this.roll = -14.0f;
                this.sidePitch = -6.0f;
                this.anchorY = 1.05f;
                this.anchorZ = 0.12f;
                this.scaleMul = 0.96f;
            } else if (airborne) {
                this.pitch = 0.0f;
                baseOpen = 18.0f + flapWave * 12.0f * strengthMul;
                this.flapPitch = flapWave * 14.0f * strengthMul + flapWave2 * 3.0f;
                this.roll = -9.0f + flapWave * 2.0f;
                this.sidePitch = -5.0f + flapWave * 4.0f;
                this.anchorY = 1.32f;
                this.anchorZ = 0.1f;
                this.scaleMul = 1.0f;
            } else {
                this.pitch = 0.0f;
                baseOpen = 9.0f + walk * 10.0f + flapWave * (5.0f + walk * 6.0f) * strengthMul;
                this.flapPitch = flapWave * (5.0f + walk * 8.0f) * strengthMul;
                this.roll = -11.0f + walk * 2.0f;
                this.sidePitch = -4.0f;
                this.anchorY = 1.36f;
                this.anchorZ = 0.1f;
                this.scaleMul = 1.0f;
            }
            this.openAngle += (baseOpen - this.openAngle) * Math.min(1.0f, dt * 10.0f);
            this.sideOffset = 0.065f + walk * 0.01f;
        }
    }
}

