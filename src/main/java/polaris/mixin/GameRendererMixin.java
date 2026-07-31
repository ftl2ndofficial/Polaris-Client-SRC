package polaris.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.module.impl.player.NoEntityTrace;
import polaris.api.module.impl.visual.Ambience;
import polaris.api.module.impl.visual.AspectRatio;
import polaris.api.module.impl.visual.HandTweaker;
import polaris.api.module.impl.visual.KillEffect;
import polaris.api.module.impl.visual.MotionBlur;
import polaris.api.module.impl.visual.NoRender;
import polaris.screens.clickgui.ClickGui;
import polaris.screens.clickgui.ClickGuiOpenEffects;
import polaris.screens.modernui.impl.WorldAnimation;
import polaris.utils.render.HudRenderLayer;
import polaris.utils.render.post.saturation.Saturation2D;

@Mixin(value={GameRenderer.class})
public abstract class GameRendererMixin {
    @Shadow
    @Final
    private MinecraftClient client;
    @Shadow
    @Final
    private GuiRenderState guiState;

    @Inject(method={"render(Lnet/minecraft/RenderTickCounter;Z)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift=At.Shift.BEFORE)}, require=0)
    private void cataclysm$renderGuiOverlay(RenderTickCounter deltaTracker, boolean tick, CallbackInfo ci) {
        try {
            MotionBlur.applyIfActive();
            this.cataclysm$applyWorldSaturation();
            ClickGuiOpenEffects.renderBackdrop();
            if (!HudRenderLayer.shouldRender(this.client)) {
                return;
            }
            Screen screen = this.client.currentScreen;
            if (screen != null && !(screen instanceof ClickGui) && !(screen instanceof ChatScreen)) {
                return;
            }
            if (screen instanceof ChatScreen) {
                HudRenderLayer.renderChatOverlay(this.client, this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
                return;
            }
            HudRenderLayer.renderGameHud(this.client, this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
            if (!ClickGui.shouldRenderOverlay()) {
                return;
            }
            DrawContext graphics = this.cataclysm$newGuiGraphics();
            ClickGui.renderPanels(graphics, this.client.getWindow().getScaledWidth(), this.client.getWindow().getScaledHeight());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @Inject(method={"render(Lnet/minecraft/RenderTickCounter;Z)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/Screen;renderWithTooltip(Lnet/minecraft/DrawContext;IIF)V", shift=At.Shift.BEFORE)}, require=0)
    private void cataclysm$renderHudBehindScreen(RenderTickCounter deltaTracker, boolean tick, CallbackInfo ci) {
        if (!HudRenderLayer.shouldRender(this.client)) {
            return;
        }
        Screen screen = this.client.currentScreen;
        if (screen == null || screen instanceof ChatScreen || screen instanceof ClickGui) {
            return;
        }
        HudRenderLayer.renderScreenBackground(this.client, this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
    }

    @Inject(method={"render(Lnet/minecraft/RenderTickCounter;Z)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/InGameHud;render(Lnet/minecraft/DrawContext;Lnet/minecraft/RenderTickCounter;)V", shift=At.Shift.BEFORE)}, require=0)
    private void cataclysm$renderDrawLayerBelowVanillaHud(RenderTickCounter deltaTracker, boolean tick, CallbackInfo ci) {
        if (!HudRenderLayer.shouldRender(this.client)) {
            return;
        }
        HudRenderLayer.renderGameDrawEvents(this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
    }

    private DrawContext cataclysm$newGuiGraphics() {
        int mouseX = this.client.mouse == null || this.client.getWindow() == null ? 0 : (int)Math.round(this.client.mouse.getScaledX(this.client.getWindow()));
        int mouseY = this.client.mouse == null || this.client.getWindow() == null ? 0 : (int)Math.round(this.client.mouse.getScaledY(this.client.getWindow()));
        return new DrawContext(this.client, this.guiState, mouseX, mouseY);
    }

    @WrapOperation(method={"render(Lnet/minecraft/RenderTickCounter;Z)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V")})
    private void cataclysm$renderModernWorldAnimation(GuiRenderer renderer, GpuBufferSlice fogBuffer, Operation<Void> original, RenderTickCounter deltaTracker, boolean tick) {
        original.call(new Object[]{renderer, fogBuffer});
        if (this.client.currentScreen == null && WorldAnimation.isActive()) {
            WorldAnimation.render(renderer, this.cataclysm$newGuiGraphics(), fogBuffer, deltaTracker.getTickProgress(false));
        }
    }

    @Inject(method={"renderHand(FZLorg/joml/Matrix4f;)V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$captureHandProjection(float partialTick, boolean sleeping, Matrix4f projectionMatrix, CallbackInfo ci) {
        HandTweaker.captureProjection(projectionMatrix);
    }

    private void cataclysm$applyWorldSaturation() {
        if (this.client == null || this.client.player == null || this.client.world == null) {
            return;
        }
        float saturation = KillEffect.getWorldSaturationMultiplier();
        Ambience ambience = Ambience.getInstance();
        if (ambience != null && ambience.isEnabled()) {
            saturation *= ambience.getSaturationFactor();
        }
        if (!Float.isFinite(saturation) || Math.abs(saturation - 1.0f) <= 5.0E-4f) {
            return;
        }
        Saturation2D.applyWithCopy(Math.clamp(saturation, 0.0f, 2.0f));
    }

    @WrapOperation(method={"updateCrosshairTarget(F)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/ClientPlayerEntity;getMaxItemCount2(FLnet/minecraft/Entity;)Lnet/minecraft/HitResult;")}, require=0)
    private HitResult cataclysm$noEntityTracePick(ClientPlayerEntity player, float tickProgress, Entity cameraEntity, Operation<HitResult> original) {
        NoEntityTrace noEntityTrace = NoEntityTrace.getInstance();
        if (noEntityTrace != null && noEntityTrace.shouldIgnoreEntityTrace() && cameraEntity != null && this.client.player != null) {
            double range = Math.max(player.getBlockInteractionRange(), player.getEntityInteractionRange());
            return cameraEntity.raycast(range, tickProgress, false);
        }
        return (HitResult)original.call(new Object[]{player, Float.valueOf(tickProgress), cameraEntity});
    }

    @Inject(method={"getBasicProjectionMatrix(F)Lorg/joml/Matrix4f;"}, at={@At(value="TAIL")}, cancellable=true)
    private void cataclysm$aspectRatio(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
        if (this.client == null || this.client.getWindow() == null) {
            return;
        }
        int width = this.client.getWindow().getFramebufferWidth();
        int height = this.client.getWindow().getFramebufferHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float adjustedWidth = AspectRatio.resolveRatio(width, height);
        if (Math.abs(adjustedWidth - (float)width) <= 1.0E-4f) {
            return;
        }
        float currentAspect = (float)width / (float)height;
        float targetAspect = adjustedWidth / (float)height;
        if (targetAspect <= 1.0E-4f) {
            return;
        }
        Matrix4f matrix = new Matrix4f((Matrix4fc)cir.getReturnValue());
        matrix.m00(matrix.m00() * (currentAspect / targetAspect));
        cir.setReturnValue((Object)matrix);
    }

    @Inject(method={"tiltViewWhenHurt(Lnet/minecraft/MatrixStack;F)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$noHurtBob(MatrixStack stack, float tickDelta, CallbackInfo ci) {
        if (NoRender.isActive("Damage")) {
            ci.cancel();
        }
    }

    @Inject(method={"showFloatingItem(Lnet/minecraft/ItemStack;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$noItemActivation(ItemStack stack, CallbackInfo ci) {
        if (NoRender.isActive("Totem Animation")) {
            ci.cancel();
        }
    }
}

