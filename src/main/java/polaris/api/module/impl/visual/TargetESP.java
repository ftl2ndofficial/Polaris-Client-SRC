package polaris.api.module.impl.visual;

import java.awt.Color;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.LegitAura;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.world.targetesp.ChainTargetEspRenderer;
import polaris.utils.render.world.targetesp.CircleTargetEspRenderer;
import polaris.utils.render.world.targetesp.CrystalTargetEspRenderer;
import polaris.utils.render.world.targetesp.GhostTargetEspRenderer;
import polaris.utils.render.world.targetesp.MarkerTargetEspRenderer;
import polaris.utils.render.world.targetesp.RhombTargetEspRenderer;
import polaris.utils.render.world.targetesp.SkullTargetEspRenderer;
import polaris.utils.render.world.targetesp.TargetEspMath;
import polaris.utils.render.world.targetesp.TargetEspRenderContext;
import polaris.utils.render.world.targetesp.VortexTargetEspRenderer;

public class TargetESP
extends Module {
    private static TargetESP instance;
    private final SmoothAnimation alphaAnimation = new SmoothAnimation();
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Target highlight type.", "Crystals", "Crystals", "Rhomb", "Rhomb 2", "Ghost", "Chain", "Skull", "Jello", "Vortex", "Brackets"));
    private final ColorSetting color1 = this.register(new ColorSetting("Color 1", "Primary target ESP color.", new Color(127, 242, 255, 136)));
    private final ColorSetting color2 = this.register(new ColorSetting("Color 2", "Secondary target ESP color.", new Color(255, 50, 150, 255)));
    private final NumberSetting vortexSize = this.register(new NumberSetting("Plane Size", "Zenith Vortex/Brackets plane scale.", 1.2, 0.3, 3.0, 0.05));
    private final NumberSetting vortexSpeed = this.register(new NumberSetting("Plane Speed", "Zenith Vortex/Brackets spin speed.", 1.0, 0.0, 4.0, 0.05));
    private final BooleanSetting vortexRed = this.register(new BooleanSetting("Plane Hurt Red", "Tint Vortex/Brackets red on hit (Zenith).", true));
    private Vec3d smoothedPos;
    private LivingEntity lastTarget;
    private float hurtProgress;
    private float chainImpactProgress;
    private long lastFrameTime = System.currentTimeMillis();

    public TargetESP() {
        super("Target ESP", "Highlights the current Aura target.", ModuleCategory.VISUAL);
        instance = this;
        this.alphaAnimation.set(0.0);
        this.vortexSize.visibleWhen(() -> this.mode.is("Vortex") || this.mode.is("Brackets"));
        this.vortexSpeed.visibleWhen(() -> this.mode.is("Vortex") || this.mode.is("Brackets"));
        this.vortexRed.visibleWhen(() -> this.mode.is("Vortex") || this.mode.is("Brackets"));
    }

    public static TargetESP getInstance() {
        return instance;
    }

    @Override
    protected void onDisable() {
        this.alphaAnimation.set(0.0);
        this.smoothedPos = null;
        this.lastTarget = null;
        this.hurtProgress = 0.0f;
        this.chainImpactProgress = 0.0f;
        CircleTargetEspRenderer.reset();
        VortexTargetEspRenderer.reset();
    }

    @SubscribeEvent
    private void onRender3D(WorldRenderEvent event) {
        long frameTime = System.currentTimeMillis();
        float deltaTime = Math.max(1.0f, Math.min((float)(frameTime - this.lastFrameTime), 100.0f)) / 16.666666f;
        this.lastFrameTime = frameTime;
        LivingEntity target = null;
        if (AuraModule.getInstance() != null && AuraModule.getInstance().isEnabled() && AuraModule.target != null) {
            target = AuraModule.target;
        } else if (LegitAura.getInstance() != null && LegitAura.getInstance().isEnabled() && LegitAura.getInstance().triggerTarget != null) {
            target = LegitAura.getInstance().triggerTarget;
        }
        if (target == null || !target.isAlive()) {
            this.alphaAnimation.run(0.0, 0.25, Easings.CUBIC_OUT, true);
        } else {
            if (this.lastTarget != target || this.smoothedPos == null) {
                this.lastTarget = target;
                this.smoothedPos = target.getLerpedPos(event.getPartialTicks());
            } else {
                this.smoothToTarget(target, event.getPartialTicks());
            }
            this.alphaAnimation.run(1.0, 0.25, Easings.CUBIC_OUT, true);
        }
        this.alphaAnimation.update();
        float alpha = MathHelper.clamp((float)this.alphaAnimation.get(), (float)0.0f, (float)1.0f);
        if (alpha <= 0.01f || this.lastTarget == null || this.smoothedPos == null) {
            return;
        }
        this.hurtProgress = this.lastTarget.hurtTime > 0 ? (float)this.lastTarget.hurtTime / 10.0f : Math.max(0.0f, this.hurtProgress - 0.1f * deltaTime);
        float impactTarget = this.lastTarget.hurtTime > 0 ? 1.0f : 0.0f;
        float impactStep = (impactTarget > this.chainImpactProgress ? 0.3f : 0.1f) * deltaTime;
        this.chainImpactProgress = TargetEspMath.approach(this.chainImpactProgress, impactTarget, impactStep);
        Vec3d cameraPos = TargetESP.mc.gameRenderer.getCamera().getCameraPos();
        float cameraFade = this.computeCameraFade(this.lastTarget, cameraPos, this.smoothedPos);
        float renderAlpha = alpha * cameraFade;
        if (renderAlpha <= 0.01f) {
            return;
        }
        MatrixStack stack = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        stack.push();
        stack.translate(this.smoothedPos.x - cameraPos.x, this.smoothedPos.y - cameraPos.y, this.smoothedPos.z - cameraPos.z);
        TargetEspRenderContext context = new TargetEspRenderContext(this.lastTarget, this.smoothedPos, renderAlpha, event.getPartialTicks(), frameTime, this.color1.getValue().getRGB(), this.color2.getValue().getRGB(), this.hurtProgress, this.chainImpactProgress);
        if (this.mode.is("Crystals")) {
            CrystalTargetEspRenderer.render(stack, provider, context);
        } else if (this.mode.is("Rhomb")) {
            RhombTargetEspRenderer.render(stack, provider, context);
            RhombTargetEspRenderer.endBatch(provider);
        } else if (this.mode.is("Rhomb 2")) {
            MarkerTargetEspRenderer.render(stack, provider, context);
            MarkerTargetEspRenderer.endBatch(provider);
        } else if (this.mode.is("Ghost")) {
            GhostTargetEspRenderer.render(stack, provider, context);
            GhostTargetEspRenderer.endBatch(provider);
        } else if (this.mode.is("Chain")) {
            ChainTargetEspRenderer.render(stack, provider, context);
            ChainTargetEspRenderer.endBatch(provider);
        } else if (this.mode.is("Skull")) {
            SkullTargetEspRenderer.render(stack, provider, context);
            SkullTargetEspRenderer.endBatch(provider);
        } else if (this.mode.is("Jello")) {
            CircleTargetEspRenderer.render(stack, provider, context);
            CircleTargetEspRenderer.endBatch(provider);
        } else if (this.mode.is("Vortex")) {
            VortexTargetEspRenderer.configure(this.vortexSize.getFloat(), this.vortexSpeed.getFloat(), (Boolean)this.vortexRed.getValue(), VortexTargetEspRenderer.TEXTURE_VORTEX);
            VortexTargetEspRenderer.render(stack, provider, context);
            VortexTargetEspRenderer.endBatch(provider);
        } else if (this.mode.is("Brackets")) {
            VortexTargetEspRenderer.configure(this.vortexSize.getFloat(), this.vortexSpeed.getFloat(), (Boolean)this.vortexRed.getValue(), VortexTargetEspRenderer.TEXTURE_BRACKETS);
            VortexTargetEspRenderer.render(stack, provider, context);
            VortexTargetEspRenderer.endBatch(provider);
        }
        stack.pop();
    }

    private void smoothToTarget(LivingEntity target, float partialTicks) {
        Vec3d targetPos = target.getLerpedPos(partialTicks);
        float smoothing = Math.min(1.0f, Math.max(0.12f, partialTicks * 1.5f));
        this.smoothedPos = new Vec3d(this.smoothedPos.x + (targetPos.x - this.smoothedPos.x) * (double)smoothing, this.smoothedPos.y + (targetPos.y - this.smoothedPos.y) * (double)smoothing, this.smoothedPos.z + (targetPos.z - this.smoothedPos.z) * (double)smoothing);
    }

    private float computeCameraFade(LivingEntity target, Vec3d cameraPos, Vec3d targetPos) {
        Box dangerZone = target.getBoundingBox().expand(0.35);
        if (dangerZone.contains(cameraPos)) {
            return 0.0f;
        }
        double distance = cameraPos.distanceTo(targetPos);
        float fadeStart = Math.max(1.25f, target.getWidth() * 1.6f);
        float fadeEnd = fadeStart + 0.9f;
        return MathHelper.clamp((float)((float)((distance - (double)fadeStart) / (double)(fadeEnd - fadeStart))), (float)0.0f, (float)1.0f);
    }
}

