package polaris.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.screens.modernui.impl.WorldAnimation;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.ui.arc.ArcOutlineRenderer;
import polaris.utils.render.ui.arc.ArcRenderer;
import polaris.utils.render.ui.blur.BlurFramebuffer;
import polaris.utils.render.ui.glass.GlassRenderer;
import polaris.utils.render.ui.image.ImageRenderer;
import polaris.utils.render.ui.outline.outline360.Outline360Renderer;
import polaris.utils.render.ui.outline.outlinedefault.DefaultOutlineRenderer;
import polaris.utils.render.ui.outline.outlineglass.GlassOutlineRenderer;
import polaris.utils.render.ui.rectangle.rectdefault.DefaultRectangleRenderer;
import polaris.utils.render.ui.rectangle.recthalficon.HalfIconRectangleRenderer;
import polaris.utils.render.ui.rectangle.recthalftone.HalftoneRectangleRenderer;
import polaris.utils.render.ui.ripple.RippleRenderer;
import polaris.utils.render.ui.shine.ShineRenderer;
import polaris.utils.render.ui.zippy.ZippyRenderer;

@Mixin(value={GuiRenderer.class})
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

    @Redirect(method={"renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/systems/RenderSystem;setProjectionMatrix(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lnet/minecraft/ProjectionType;)V", ordinal=0))
    private void cataclysm$useModernWorldProjection(GpuBufferSlice projection, ProjectionType projectionType) {
        GpuBufferSlice override = WorldAnimation.projectionOverride();
        if (override != null) {
            RenderSystem.setProjectionMatrix((GpuBufferSlice)override, (ProjectionType)ProjectionType.PERSPECTIVE);
            return;
        }
        RenderSystem.setProjectionMatrix((GpuBufferSlice)projection, (ProjectionType)projectionType);
    }

    @Inject(method={"render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"}, at={@At(value="HEAD")})
    private void cataclysm$beginBlurFrame(GpuBufferSlice fogBuffer, CallbackInfo ci) {
        BlurFramebuffer.getInstance().beginGuiFrame();
        GlassRenderer.getInstance().beginGuiFrame();
        GlassOutlineRenderer.getInstance().beginGuiFrame();
        DefaultRectangleRenderer.getInstance().beginGuiFrame();
        HalfIconRectangleRenderer.getInstance().beginGuiFrame();
        HalftoneRectangleRenderer.getInstance().beginGuiFrame();
        ZippyRenderer.getInstance().beginGuiFrame();
        ArcRenderer.getInstance().beginGuiFrame();
        ArcOutlineRenderer.getInstance().beginGuiFrame();
        DefaultOutlineRenderer.getInstance().beginGuiFrame();
        Outline360Renderer.getInstance().beginGuiFrame();
        ImageRenderer.getInstance().beginGuiFrame();
        RippleRenderer.getInstance().beginGuiFrame();
        ShineRenderer.getInstance().beginGuiFrame();
        RenderItem.beginGuiFrame();
    }

    @Inject(method={"prepare()V"}, at={@At(value="HEAD")})
    private void cataclysm$preparePendingBlurResources(CallbackInfo ci) {
        BlurFramebuffer.getInstance().preparePending();
    }

    @Inject(method={"prepare()V"}, at={@At(value="RETURN")})
    private void cataclysm$prepareRenderUniforms(CallbackInfo ci) {
        BlurFramebuffer.getInstance().prepareBuffers();
        GlassRenderer.getInstance().prepareBuffers();
        GlassOutlineRenderer.getInstance().prepareBuffers();
        DefaultRectangleRenderer.getInstance().prepareBuffers();
        HalfIconRectangleRenderer.getInstance().prepareBuffers();
        HalftoneRectangleRenderer.getInstance().prepareBuffers();
        ZippyRenderer.getInstance().prepareBuffers();
        ArcRenderer.getInstance().prepareBuffers();
        ArcOutlineRenderer.getInstance().prepareBuffers();
        DefaultOutlineRenderer.getInstance().prepareBuffers();
        Outline360Renderer.getInstance().prepareBuffers();
        ImageRenderer.getInstance().prepareBuffers();
        RippleRenderer.getInstance().prepareBuffers();
        ShineRenderer.getInstance().prepareBuffers();
        RenderItem.prepareBuffers();
    }

    @Inject(method={"renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"}, at={@At(value="HEAD")})
    private void cataclysm$prepareBlurCapture(GpuBufferSlice fogBuffer, CallbackInfo ci) {
        BlurFramebuffer.getInstance().prepareGuiDraw();
    }

    @Inject(method={"renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/GameRenderer;renderBlur()V", shift=At.Shift.BEFORE)})
    private void cataclysm$prepareBlurCaptureAfterBeforeBlur(GpuBufferSlice fogBuffer, CallbackInfo ci) {
        BlurFramebuffer.getInstance().prepareGuiDraw();
    }

    @Redirect(method={"render(Lnet/minecraft/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"))
    private void cataclysm$trackPipeline(RenderPass renderPass, RenderPipeline pipeline) {
        this.cataclysm$currentRenderPass = renderPass;
        this.cataclysm$blurDrawActive = BlurFramebuffer.getInstance().isBlurPipeline(pipeline);
        this.cataclysm$glassDrawActive = GlassRenderer.getInstance().isGlassPipeline(pipeline);
        this.cataclysm$glassOutlineDrawActive = GlassOutlineRenderer.getInstance().isGlassOutlinePipeline(pipeline);
        this.cataclysm$rectangleDrawActive = DefaultRectangleRenderer.getInstance().isRectanglePipeline(pipeline);
        this.cataclysm$halfIconRectangleDrawActive = HalfIconRectangleRenderer.getInstance().isHalfIconRectanglePipeline(pipeline);
        this.cataclysm$halftoneRectangleDrawActive = HalftoneRectangleRenderer.getInstance().isHalftoneRectanglePipeline(pipeline);
        this.cataclysm$zippyDrawActive = ZippyRenderer.getInstance().isZippyPipeline(pipeline);
        this.cataclysm$arcDrawActive = ArcRenderer.getInstance().isArcPipeline(pipeline);
        this.cataclysm$arcOutlineDrawActive = ArcOutlineRenderer.getInstance().isArcOutlinePipeline(pipeline);
        this.cataclysm$outlineDrawActive = DefaultOutlineRenderer.getInstance().isOutlinePipeline(pipeline);
        this.cataclysm$outline360DrawActive = Outline360Renderer.getInstance().isOutline360Pipeline(pipeline);
        this.cataclysm$imageDrawActive = ImageRenderer.getInstance().isImagePipeline(pipeline);
        this.cataclysm$rippleDrawActive = RippleRenderer.getInstance().isRipplePipeline(pipeline);
        this.cataclysm$shineDrawActive = ShineRenderer.getInstance().isShinePipeline(pipeline);
        this.cataclysm$itemDrawActive = RenderItem.isItemPipeline(pipeline);
        renderPass.setPipeline(pipeline);
    }

    @Inject(method={"render(Lnet/minecraft/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/systems/RenderPass;drawIndexed(IIII)V", shift=At.Shift.BEFORE)})
    private void cataclysm$bindBlurParams(@Coerce Object draw, RenderPass renderPass, GpuBuffer gpuBuffer, VertexFormat.IndexType indexType, CallbackInfo ci) {
        if (this.cataclysm$blurDrawActive && this.cataclysm$currentRenderPass != null) {
            BlurFramebuffer.getInstance().bindBlurParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$glassDrawActive && this.cataclysm$currentRenderPass != null) {
            GlassRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$glassOutlineDrawActive && this.cataclysm$currentRenderPass != null) {
            GlassOutlineRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$rectangleDrawActive && this.cataclysm$currentRenderPass != null) {
            DefaultRectangleRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$halfIconRectangleDrawActive && this.cataclysm$currentRenderPass != null) {
            HalfIconRectangleRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$halftoneRectangleDrawActive && this.cataclysm$currentRenderPass != null) {
            HalftoneRectangleRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$zippyDrawActive && this.cataclysm$currentRenderPass != null) {
            ZippyRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$arcDrawActive && this.cataclysm$currentRenderPass != null) {
            ArcRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$arcOutlineDrawActive && this.cataclysm$currentRenderPass != null) {
            ArcOutlineRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$outlineDrawActive && this.cataclysm$currentRenderPass != null) {
            DefaultOutlineRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$outline360DrawActive && this.cataclysm$currentRenderPass != null) {
            Outline360Renderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$imageDrawActive && this.cataclysm$currentRenderPass != null) {
            ImageRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$rippleDrawActive && this.cataclysm$currentRenderPass != null) {
            RippleRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$shineDrawActive && this.cataclysm$currentRenderPass != null) {
            ShineRenderer.getInstance().bindParams(this.cataclysm$currentRenderPass);
        }
        if (this.cataclysm$itemDrawActive && this.cataclysm$currentRenderPass != null) {
            RenderItem.bindParams(this.cataclysm$currentRenderPass);
        }
    }

    @Inject(method={"render(Lnet/minecraft/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V"}, at={@At(value="RETURN")})
    private void cataclysm$clearTrackedPipeline(@Coerce Object draw, RenderPass renderPass, GpuBuffer gpuBuffer, VertexFormat.IndexType indexType, CallbackInfo ci) {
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

