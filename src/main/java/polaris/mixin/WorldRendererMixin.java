package polaris.mixin;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import polaris.core.LJxSQlCZbhXeRqHNVT;
import polaris.core.SCOZtK7NtjajyOr4;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.SR6rsMZhryt;
import polaris.module.visual.FogBlurModule;
import polaris.core.U40czXlVcs;
import polaris.core.WXd8WYDVZT8aKHy6OO;
import polaris.core.WZ64zrilb51OcRhHV;
import polaris.core.WiOGBcsT4VFTbov;
import polaris.module.visual.KillEffectModule;
import polaris.core.eCxp6c9nLhwvCfxAZ;
import polaris.core.geuUFHnUlsju;
import polaris.core.hWZ4KGkjnAsD;
import polaris.core.pCfJ30VBYaZE2khYWp;
import polaris.util.MinecraftInstance;
import polaris.module.visual.NoRenderModule;
import polaris.module.visual.AmbienceModule;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.opengl.GlStateManager;
import java.util.Set;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.BlockRenderView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.client.util.Handle;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.render.WorldRenderer.BrightnessGetter;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin implements MinecraftInstance {
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   @Final
   private BufferBuilderStorage bufferBuilders;
   @Shadow
   @Final
   private SkyRendering skyRendering;
   @Shadow
   private ClientWorld world;
   @Shadow
   private Framebuffer entityOutlineFramebuffer;

   @Redirect(
      method = "render(Lnet/minecraft/client/util/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gl/ShaderLoader;loadPostEffect(Lnet/minecraft/util/Identifier;Ljava/util/Set;)Lnet/minecraft/client/gl/PostEffectProcessor;"),
      require = 0
   )
   private PostEffectProcessor cataclysm$skipOutlineSobel(ShaderLoader manager, Identifier id, Set<Identifier> targetSet) {
      return LJxSQlCZbhXeRqHNVT.isActive() && "entity_outline".equals(id.getPath()) ? null : manager.loadPostEffect(id, targetSet);
   }

   @Inject(method = "drawEntityOutlinesFramebuffer()V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$shaderChamsComposite(CallbackInfo ci) {
      LJxSQlCZbhXeRqHNVT chams = LJxSQlCZbhXeRqHNVT.getInstance();
      if (chams != null && chams.isEnabled()) {
         ci.cancel();
         if (LJxSQlCZbhXeRqHNVT.isActive() && this.entityOutlineFramebuffer != null) {
            chams.onComposite(this.client.getFramebuffer(), this.entityOutlineFramebuffer);
         }
      }
   }

   @Inject(
      method = "renderSky(Lnet/minecraft/client/render/FrameGraphBuilder;Lnet/minecraft/client/render/Camera;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void onRenderSky(FrameGraphBuilder frameGraphBuilder, Camera camera, GpuBufferSlice fog, CallbackInfo ci) {
      NoRenderModule noRender = NoRenderModule.getInstance();
      if (noRender != null && noRender.shouldHideSkyBackground() && this.world != null) {
         ci.cancel();
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/util/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At("HEAD")
   )
   private void onRenderHead(
      ObjectAllocator allocator,
      RenderTickCounter tickCounter,
      boolean renderBlockOutline,
      Camera camera,
      Matrix4f positionMatrix,
      Matrix4f projectionMatrix,
      Matrix4f frustumMatrix,
      GpuBufferSlice fog,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      MatrixStack captureStack = new MatrixStack();
      captureStack.multiplyPositionMatrix(new Matrix4f(positionMatrix));
      U40czXlVcs.lastProjMat.set(projectionMatrix);
      U40czXlVcs.lastModMat.set(positionMatrix);
      U40czXlVcs.lastWorldSpaceMatrix.set(captureStack.peek().getPositionMatrix());
      U40czXlVcs.setLastWorldSpaceEntry(captureStack.peek());
      U40czXlVcs.setLastTickDelta(tickCounter.getTickProgress(true));
      U40czXlVcs.setLastCameraPos(camera.getCameraPos());
      U40czXlVcs.setLastCameraRotation(new Quaternionf(camera.getRotation()));
      geuUFHnUlsju.setMatrices(projectionMatrix, positionMatrix);
      WZ64zrilb51OcRhHV.setMatrices(projectionMatrix, positionMatrix);
      SR6rsMZhryt.setMatrices(projectionMatrix, positionMatrix);
      if (fogColor != null) {
         AmbienceModule ambience = AmbienceModule.getInstance();
         if (ambience != null && ambience.isEnabled() && ambience.hasCustomSkyColor()) {
            int customColor = ambience.getCustomSkyColor();
            float r = (customColor >> 16 & 0xFF) / 255.0F;
            float g = (customColor >> 8 & 0xFF) / 255.0F;
            float b = (customColor & 0xFF) / 255.0F;
            fogColor.set(fogColor.x * 0.25F + r * 0.75F, fogColor.y * 0.25F + g * 0.75F, fogColor.z * 0.25F + b * 0.75F, fogColor.w);
         }

         float saturation = KillEffectModule.getWorldSaturationMultiplier();
         if (ambience != null && ambience.isEnabled()) {
            saturation *= ambience.getSaturationFactor();
         }

         if (Float.isFinite(saturation) && Math.abs(saturation - 1.0F) > 5.0E-4F) {
            saturation = Math.clamp(saturation, 0.0F, 2.0F);
            float luminance = fogColor.x * 0.2126F + fogColor.y * 0.7152F + fogColor.z * 0.0722F;
            fogColor.set(
               luminance + (fogColor.x - luminance) * saturation,
               luminance + (fogColor.y - luminance) * saturation,
               luminance + (fogColor.z - luminance) * saturation,
               fogColor.w
            );
         }

         hWZ4KGkjnAsD.setSkyFallbackColor(fogColor.x, fogColor.y, fogColor.z);
         pCfJ30VBYaZE2khYWp.setFallbackColor(fogColor.x, fogColor.y, fogColor.z);
      }
   }

   @Inject(method = "hasBlindnessOrDarkness(Lnet/minecraft/client/render/Camera;)Z", at = @At("HEAD"), cancellable = true)
   private void onHasBlindnessOrDarkness(Camera camera, CallbackInfoReturnable<Boolean> cir) {
      NoRenderModule noRender = NoRenderModule.getInstance();
      if (noRender != null && noRender.isEnabled()) {
         if (camera.getFocusedEntity() instanceof LivingEntity livingEntity) {
            boolean hasBlindness = livingEntity.hasStatusEffect(StatusEffects.BLINDNESS);
            boolean hasDarkness = livingEntity.hasStatusEffect(StatusEffects.DARKNESS);
            if (NoRenderModule.isActive("Bad Effects") && hasBlindness && !hasDarkness) {
               cir.setReturnValue(false);
            }

            if (NoRenderModule.isActive("Darkness") && hasDarkness && !hasBlindness) {
               cir.setReturnValue(false);
            }

            if (NoRenderModule.isActive("Bad Effects") && NoRenderModule.isActive("Darkness")) {
               cir.setReturnValue(false);
            }
         }
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/util/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At("RETURN")
   )
   private void onRenderWorld(
      ObjectAllocator allocator,
      RenderTickCounter tickCounter,
      boolean renderBlockOutline,
      Camera camera,
      Matrix4f positionMatrix,
      Matrix4f projectionMatrix,
      Matrix4f frustumMatrix,
      GpuBufferSlice fog,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      if (mc.world != null && mc.player != null) {
         WiOGBcsT4VFTbov.primeFromCurrentContext();
         MatrixStack stack = new MatrixStack();
         stack.multiplyPositionMatrix(new Matrix4f(positionMatrix));
         boolean prevDepthTest = GL11.glIsEnabled(2929);
         boolean prevBlend = GL11.glIsEnabled(3042);
         boolean prevCull = GL11.glIsEnabled(2884);
         boolean prevScissor = GL11.glIsEnabled(3089);
         boolean prevDepthMask = GL11.glGetBoolean(2930);
         int prevDepthFunc = GL11.glGetInteger(2932);
         int prevBlendSrcRgb = GL11.glGetInteger(32969);
         int prevBlendDstRgb = GL11.glGetInteger(32968);
         int prevBlendSrcAlpha = GL11.glGetInteger(32971);
         int prevBlendDstAlpha = GL11.glGetInteger(32970);
         int[] prevScissorBox = new int[4];
         GL11.glGetIntegerv(3088, prevScissorBox);

         try {
            eCxp6c9nLhwvCfxAZ event = new eCxp6c9nLhwvCfxAZ(stack, tickCounter.getTickProgress(true));
            SEM94wVxyfftRmvERT.postEvent(event);
            U40czXlVcs.onWorldRender(event);
         } finally {
            this.restoreRenderState(
               prevDepthTest,
               prevBlend,
               prevCull,
               prevScissor,
               prevDepthMask,
               prevDepthFunc,
               prevBlendSrcRgb,
               prevBlendDstRgb,
               prevBlendSrcAlpha,
               prevBlendDstAlpha,
               prevScissorBox
            );
         }
      }
   }

   @Inject(
      method = "method_62214(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lnet/minecraft/client/render/state/WorldRenderState;Lnet/minecraft/util/profiler/Profiler;Lorg/joml/Matrix4f;Lnet/minecraft/client/util/Handle;Lnet/minecraft/client/util/Handle;ZLnet/minecraft/client/util/Handle;Lnet/minecraft/client/util/Handle;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/SectionRenderState;renderSection(Lnet/minecraft/client/render/BlockRenderLayerGroup;Lnet/minecraft/client/gl/GpuSampler;)V",
         ordinal = 1,
         shift = Shift.AFTER
      ),
      require = 0
   )
   private void cataclysm$fragEffectAfterTranslucent(
      GpuBufferSlice fog,
      WorldRenderState levelRenderState,
      Profiler profiler,
      Matrix4f positionMatrix,
      Handle<Framebuffer> mainTarget,
      Handle<Framebuffer> translucentTarget,
      boolean renderBlockOutline,
      Handle<Framebuffer> itemEntityTarget,
      Handle<Framebuffer> entityOutlineTarget,
      CallbackInfo ci
   ) {
      if (mc.world != null && mc.player != null) {
         Framebuffer target = mainTarget != null ? (Framebuffer)mainTarget.get() : this.client.getFramebuffer();
         FogBlurModule fogBlur = FogBlurModule.getInstance();
         if (fogBlur != null && fogBlur.isEnabled()) {
            fogBlur.onAfterTranslucent(target);
         }

         SCOZtK7NtjajyOr4 shaderFog = SCOZtK7NtjajyOr4.getInstance();
         if (shaderFog != null && shaderFog.isEnabled()) {
            shaderFog.onAfterTranslucent(target);
         }

         KillEffectModule killEffect = KillEffectModule.getInstanceIfReady();
         if (killEffect != null && killEffect.isEnabled()) {
            killEffect.onAfterTranslucent(target, U40czXlVcs.lastProjMat, positionMatrix, U40czXlVcs.lastCameraPos);
         } else {
            WXd8WYDVZT8aKHy6OO.renderScanIfNeeded(target, U40czXlVcs.lastProjMat, positionMatrix, U40czXlVcs.lastCameraPos);
         }
      }
   }

   private void restoreRenderState(
      boolean depthTest,
      boolean blend,
      boolean cull,
      boolean scissor,
      boolean depthMask,
      int depthFunc,
      int blendSrcRgb,
      int blendDstRgb,
      int blendSrcAlpha,
      int blendDstAlpha,
      int[] scissorBox
   ) {
      if (depthTest) {
         GlStateManager._enableDepthTest();
      } else {
         GlStateManager._disableDepthTest();
      }

      GlStateManager._depthMask(depthMask);
      GlStateManager._depthFunc(depthFunc);
      GlStateManager._colorMask(true, true, true, true);
      if (blend) {
         GlStateManager._enableBlend();
         GlStateManager._blendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);
      } else {
         GlStateManager._disableBlend();
      }

      if (cull) {
         GlStateManager._enableCull();
      } else {
         GlStateManager._disableCull();
      }

      if (scissor) {
         GlStateManager._enableScissorTest();
         GlStateManager._scissorBox(scissorBox[0], scissorBox[1], scissorBox[2], scissorBox[3]);
      } else {
         GlStateManager._disableScissorTest();
      }
   }

   @Inject(
      method = "getLightmapCoordinates(Lnet/minecraft/client/render/WorldRenderer$BrightnessGetter;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;)I",
      at = @At("RETURN"),
      cancellable = true,
      require = 0
   )
   private static void cataclysm$torchLight(
      BrightnessGetter brightnessGetter, BlockRenderView level, BlockState state, BlockPos pos, CallbackInfoReturnable<Integer> cir
   ) {
      if (AmbienceModule.isTorchLightActive()) {
         int extra = AmbienceModule.torchLightAt(pos.getX(), pos.getY(), pos.getZ());
         if (extra > 0) {
            int packed = cir.getReturnValueI();
            if (extra > LightmapTextureManager.getBlockLightCoordinates(packed)) {
               cir.setReturnValue(LightmapTextureManager.pack(extra, LightmapTextureManager.getSkyLightCoordinates(packed)));
            }
         }
      }
   }
}
