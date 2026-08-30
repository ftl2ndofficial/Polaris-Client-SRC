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


import polaris.core.CGVRFZQvwbk;
import polaris.core.CZAyN8ZzqKQMDziItx;
import polaris.core.EnCaYyUvCCYwiK;
import polaris.core.HYuWxb1Quo;
import polaris.core.LACghIyMz6v;
import polaris.core.RYBxVaWKzq7svcH;
import polaris.core.TGwnYjIqMBiVHgY;
import polaris.core.VuB8aDyBACmFVAD;
import polaris.core.ZFGJlKWoCkHWfYKiZF;
import polaris.core.d1Vwc9idovsWJcKuBk;
import polaris.core.hWZ4KGkjnAsD;
import polaris.core.hZGBvzNjAA4;
import polaris.core.nMLdqTOGAvMdW;
import polaris.core.pwMSPGBvHbvpu;
import polaris.core.yrlYZfGNSf;
import polaris.core.zQO6ezf9ggnHiY;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin {
   private RenderPass cataclysm$currentRenderPass;
   private boolean cataclysm$blurDrawActive;
   private boolean cataclysm$glassDrawActive;
   private boolean cataclysm$glassOutlineDrawActive;
   private boolean cataclysm$rectangleDrawActive;
   private boolean cataclysm$halfIconRectangleDrawActive;
   private boolean cataclysm$halftoneRectangleDrawActive;
   private boolean cataclysm$zippyDrawActive;
   private boolean cataclysm$arcDrawActive;
   private boolean cataclysm$arcOutlineDrawActive;
   private boolean cataclysm$outlineDrawActive;
   private boolean cataclysm$outline360DrawActive;
   private boolean cataclysm$imageDrawActive;
   private boolean cataclysm$itemDrawActive;
   private boolean cataclysm$rippleDrawActive;
   private boolean cataclysm$shineDrawActive;

   @Redirect(
      method = "renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;setProjectionMatrix(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/systems/ProjectionType;)V",
         ordinal = 0
      )
   )
   private void cataclysm$useModernWorldProjection(GpuBufferSlice projection, ProjectionType projectionType) {
      GpuBufferSlice override = CGVRFZQvwbk.projectionOverride();
      if (override != null) {
         RenderSystem.setProjectionMatrix(override, ProjectionType.PERSPECTIVE);
      } else {
         RenderSystem.setProjectionMatrix(projection, projectionType);
      }
   }

   @Inject(method = "render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", at = @At("HEAD"))
   private void cataclysm$beginBlurFrame(GpuBufferSlice fogBuffer, CallbackInfo ci) {
      hWZ4KGkjnAsD.getInstance().beginGuiFrame();
      nMLdqTOGAvMdW.getInstance().beginGuiFrame();
      VuB8aDyBACmFVAD.getInstance().beginGuiFrame();
      EnCaYyUvCCYwiK.getInstance().beginGuiFrame();
      TGwnYjIqMBiVHgY.getInstance().beginGuiFrame();
      pwMSPGBvHbvpu.getInstance().beginGuiFrame();
      CZAyN8ZzqKQMDziItx.getInstance().beginGuiFrame();
      d1Vwc9idovsWJcKuBk.getInstance().beginGuiFrame();
      yrlYZfGNSf.getInstance().beginGuiFrame();
      LACghIyMz6v.getInstance().beginGuiFrame();
      RYBxVaWKzq7svcH.getInstance().beginGuiFrame();
      HYuWxb1Quo.getInstance().beginGuiFrame();
      zQO6ezf9ggnHiY.getInstance().beginGuiFrame();
      ZFGJlKWoCkHWfYKiZF.getInstance().beginGuiFrame();
      hZGBvzNjAA4.beginGuiFrame();
   }

   @Inject(method = "prepare()V", at = @At("HEAD"))
   private void cataclysm$preparePendingBlurResources(CallbackInfo ci) {
      hWZ4KGkjnAsD.getInstance().preparePending();
   }

   @Inject(method = "prepare()V", at = @At("RETURN"))
   private void cataclysm$prepareRenderUniforms(CallbackInfo ci) {
      hWZ4KGkjnAsD.getInstance().prepareBuffers();
      nMLdqTOGAvMdW.getInstance().prepareBuffers();
      VuB8aDyBACmFVAD.getInstance().prepareBuffers();
      EnCaYyUvCCYwiK.getInstance().prepareBuffers();
      TGwnYjIqMBiVHgY.getInstance().prepareBuffers();
      pwMSPGBvHbvpu.getInstance().prepareBuffers();
      CZAyN8ZzqKQMDziItx.getInstance().prepareBuffers();
      d1Vwc9idovsWJcKuBk.getInstance().prepareBuffers();
      yrlYZfGNSf.getInstance().prepareBuffers();
      LACghIyMz6v.getInstance().prepareBuffers();
      RYBxVaWKzq7svcH.getInstance().prepareBuffers();
      HYuWxb1Quo.getInstance().prepareBuffers();
      zQO6ezf9ggnHiY.getInstance().prepareBuffers();
      ZFGJlKWoCkHWfYKiZF.getInstance().prepareBuffers();
      hZGBvzNjAA4.prepareBuffers();
   }

   @Inject(method = "renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", at = @At("HEAD"))
   private void cataclysm$prepareBlurCapture(GpuBufferSlice fogBuffer, CallbackInfo ci) {
      hWZ4KGkjnAsD.getInstance().prepareGuiDraw();
   }

   @Inject(
      method = "renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderBlur()V", shift = Shift.BEFORE)
   )
   private void cataclysm$prepareBlurCaptureAfterBeforeBlur(GpuBufferSlice fogBuffer, CallbackInfo ci) {
      hWZ4KGkjnAsD.getInstance().prepareGuiDraw();
   }

   @Redirect(
      method = "render(Lnet/minecraft/client/gui/render/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V")
   )
   private void cataclysm$trackPipeline(RenderPass renderPass, RenderPipeline pipeline) {
      this.cataclysm$currentRenderPass = renderPass;
      this.cataclysm$blurDrawActive = hWZ4KGkjnAsD.getInstance().isBlurPipeline(pipeline);
      this.cataclysm$glassDrawActive = nMLdqTOGAvMdW.getInstance().isGlassPipeline(pipeline);
      this.cataclysm$glassOutlineDrawActive = VuB8aDyBACmFVAD.getInstance().isGlassOutlinePipeline(pipeline);
      this.cataclysm$rectangleDrawActive = EnCaYyUvCCYwiK.getInstance().isRectanglePipeline(pipeline);
      this.cataclysm$halfIconRectangleDrawActive = TGwnYjIqMBiVHgY.getInstance().isHalfIconRectanglePipeline(pipeline);
      this.cataclysm$halftoneRectangleDrawActive = pwMSPGBvHbvpu.getInstance().isHalftoneRectanglePipeline(pipeline);
      this.cataclysm$zippyDrawActive = CZAyN8ZzqKQMDziItx.getInstance().isZippyPipeline(pipeline);
      this.cataclysm$arcDrawActive = d1Vwc9idovsWJcKuBk.getInstance().isArcPipeline(pipeline);
      this.cataclysm$arcOutlineDrawActive = yrlYZfGNSf.getInstance().isArcOutlinePipeline(pipeline);
      this.cataclysm$outlineDrawActive = LACghIyMz6v.getInstance().isOutlinePipeline(pipeline);
      this.cataclysm$outline360DrawActive = RYBxVaWKzq7svcH.getInstance().isOutline360Pipeline(pipeline);
      this.cataclysm$imageDrawActive = HYuWxb1Quo.getInstance().isImagePipeline(pipeline);
      this.cataclysm$rippleDrawActive = zQO6ezf9ggnHiY.getInstance().isRipplePipeline(pipeline);
      this.cataclysm$shineDrawActive = ZFGJlKWoCkHWfYKiZF.getInstance().isShinePipeline(pipeline);
      this.cataclysm$itemDrawActive = hZGBvzNjAA4.isItemPipeline(pipeline);
      renderPass.setPipeline(pipeline);
   }

   @Inject(
      method = "render(Lnet/minecraft/client/gui/render/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;drawIndexed(IIII)V", shift = Shift.BEFORE)
   )
   private void cataclysm$bindBlurParams(@Coerce Object draw, RenderPass renderPass, GpuBuffer gpuBuffer, IndexType indexType, CallbackInfo ci) {
      if (this.cataclysm$blurDrawActive && this.cataclysm$currentRenderPass != null) {
         hWZ4KGkjnAsD.getInstance().bindBlurParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$glassDrawActive && this.cataclysm$currentRenderPass != null) {
         nMLdqTOGAvMdW.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$glassOutlineDrawActive && this.cataclysm$currentRenderPass != null) {
         VuB8aDyBACmFVAD.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$rectangleDrawActive && this.cataclysm$currentRenderPass != null) {
         EnCaYyUvCCYwiK.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$halfIconRectangleDrawActive && this.cataclysm$currentRenderPass != null) {
         TGwnYjIqMBiVHgY.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$halftoneRectangleDrawActive && this.cataclysm$currentRenderPass != null) {
         pwMSPGBvHbvpu.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$zippyDrawActive && this.cataclysm$currentRenderPass != null) {
         CZAyN8ZzqKQMDziItx.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$arcDrawActive && this.cataclysm$currentRenderPass != null) {
         d1Vwc9idovsWJcKuBk.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$arcOutlineDrawActive && this.cataclysm$currentRenderPass != null) {
         yrlYZfGNSf.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$outlineDrawActive && this.cataclysm$currentRenderPass != null) {
         LACghIyMz6v.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$outline360DrawActive && this.cataclysm$currentRenderPass != null) {
         RYBxVaWKzq7svcH.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$imageDrawActive && this.cataclysm$currentRenderPass != null) {
         HYuWxb1Quo.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$rippleDrawActive && this.cataclysm$currentRenderPass != null) {
         zQO6ezf9ggnHiY.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$shineDrawActive && this.cataclysm$currentRenderPass != null) {
         ZFGJlKWoCkHWfYKiZF.getInstance().bindParams(this.cataclysm$currentRenderPass);
      }

      if (this.cataclysm$itemDrawActive && this.cataclysm$currentRenderPass != null) {
         hZGBvzNjAA4.bindParams(this.cataclysm$currentRenderPass);
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/gui/render/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V",
      at = @At("RETURN")
   )
   private void cataclysm$clearTrackedPipeline(@Coerce Object draw, RenderPass renderPass, GpuBuffer gpuBuffer, IndexType indexType, CallbackInfo ci) {
      this.cataclysm$currentRenderPass = null;
      this.cataclysm$blurDrawActive = false;
      this.cataclysm$glassDrawActive = false;
      this.cataclysm$glassOutlineDrawActive = false;
      this.cataclysm$rectangleDrawActive = false;
      this.cataclysm$halfIconRectangleDrawActive = false;
      this.cataclysm$halftoneRectangleDrawActive = false;
      this.cataclysm$zippyDrawActive = false;
      this.cataclysm$arcDrawActive = false;
      this.cataclysm$arcOutlineDrawActive = false;
      this.cataclysm$outlineDrawActive = false;
      this.cataclysm$outline360DrawActive = false;
      this.cataclysm$imageDrawActive = false;
      this.cataclysm$itemDrawActive = false;
      this.cataclysm$rippleDrawActive = false;
      this.cataclysm$shineDrawActive = false;
   }
}
