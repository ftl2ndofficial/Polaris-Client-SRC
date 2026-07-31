package polaris.utils.render.ui.blur;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.util.Window;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.render.BuiltBuffer;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.screens.modernui.impl.WorldAnimation;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.post.fogblur.FogBlurRenderer;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.blur.BlurRenderState;
import polaris.utils.render.ui.blur.BuiltBlur;

public final class BlurFramebuffer
implements AutoCloseable {
    private static final int MAX_BLUR_RECTS = 1024;
    private static final int MAX_BLUR_ITERATIONS = 4;
    private static final int PARAMS_PER_RECT = 2;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 32768;
    private static final int REGION_UNIFORM_BYTES = 16;
    private static final int KAWASE_UNIFORM_BYTES = 48;
    private static final float MAX_BLUR_RENDER_SCALE = 0.5f;
    private static final float MEDIUM_BLUR_RENDER_SCALE = 0.44f;
    private static final float MIN_BLUR_RENDER_SCALE = 0.4f;
    private static volatile BlurFramebuffer instance;
    private static float skyFallbackRed;
    private static float skyFallbackGreen;
    private static float skyFallbackBlue;
    public static final RenderPipeline BATCHED_BLUR_PIPELINE;
    public static final RenderPipeline KAWASE_DOWN_PIPELINE;
    public static final RenderPipeline KAWASE_UP_PIPELINE;
    private final List<PendingBlur> pendingBlurs = new ArrayList<PendingBlur>(32);
    private final List<BuiltBlur> preparedBlurs = new ArrayList<BuiltBlur>(32);
    private DrawContext activeGraphics;
    private SimpleFramebuffer blurTarget;
    private final SimpleFramebuffer[] downTargets = new SimpleFramebuffer[4];
    private final SimpleFramebuffer[] upTargets = new SimpleFramebuffer[4];
    private GpuBuffer fullscreenQuadBuffer;
    private GpuBuffer paramsBuffer;
    private GpuBuffer regionBuffer;
    private GpuBuffer kawaseParamsBuffer;
    private TextureSetup blurTextureSetup = TextureSetup.empty();
    private boolean captureRequested;
    private boolean paramsDirty = true;
    private boolean regionDirty = true;
    private int regionX;
    private int regionY;
    private int regionWidth;
    private int regionHeight;
    private int preparedIterations;
    private float maxBlurRadius;

    private BlurFramebuffer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static BlurFramebuffer getInstance() {
        BlurFramebuffer local = instance;
        if (local != null) return local;
        Class<BlurFramebuffer> clazz = BlurFramebuffer.class;
        synchronized (BlurFramebuffer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new BlurFramebuffer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        BlurFramebuffer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public static void setSkyFallbackColor(float red, float green, float blue) {
        if (!(Float.isFinite(red) && Float.isFinite(green) && Float.isFinite(blue))) {
            return;
        }
        skyFallbackRed = BlurFramebuffer.clamp(red, 0.0f, 1.0f);
        skyFallbackGreen = BlurFramebuffer.clamp(green, 0.0f, 1.0f);
        skyFallbackBlue = BlurFramebuffer.clamp(blue, 0.0f, 1.0f);
    }

    public void beginFrame(DrawContext graphics) {
        this.activeGraphics = graphics;
    }

    public void draw(DrawContext graphics, BuiltBlur blur) {
        this.beginFrame(graphics);
        this.enqueue(blur);
        this.flush();
    }

    public void enqueue(BuiltBlur blur) {
        this.submit(this.activeGraphics, blur);
    }

    public void flush() {
        this.activeGraphics = null;
    }

    public void beginGuiFrame() {
        this.preparedBlurs.clear();
        this.captureRequested = false;
        this.paramsDirty = false;
        this.regionDirty = false;
        this.regionWidth = 0;
        this.regionHeight = 0;
        this.preparedIterations = 0;
        this.maxBlurRadius = 0.0f;
        this.blurTextureSetup = TextureSetup.empty();
    }

    public void preparePending() {
        TextureSetup textureSetup;
        if (this.pendingBlurs.isEmpty()) {
            return;
        }
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null) {
            this.pendingBlurs.clear();
            return;
        }
        Framebuffer mainTarget = minecraft.getFramebuffer();
        if (mainTarget == null || mainTarget.getColorAttachment() == null || !this.computeBlurRegion(minecraft, mainTarget)) {
            this.pendingBlurs.clear();
            return;
        }
        this.preparedIterations = this.computeIterations(this.maxBlurRadius);
        this.ensureBlurTargets(this.regionWidth, this.regionHeight, this.computeRenderScale(this.maxBlurRadius, this.regionWidth, this.regionHeight), this.preparedIterations);
        if (this.blurTarget == null || this.blurTarget.getColorAttachmentView() == null) {
            this.pendingBlurs.clear();
            return;
        }
        this.blurTextureSetup = textureSetup = TextureSetup.of((GpuTextureView)this.blurTarget.getColorAttachmentView(), (GpuSampler)RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
        this.captureRequested = true;
        this.regionDirty = true;
        this.uploadRegionBuffer();
        this.pendingBlurs.clear();
    }

    public TextureSetup textureSetup() {
        return this.blurTextureSetup;
    }

    public void requestCapture(DrawContext graphics, BuiltBlur blur) {
        if (graphics == null || blur == null || !blur.visible()) {
            return;
        }
        try {
            BuiltBlur normalized = this.normalize(blur);
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            this.pendingBlurs.add(new PendingBlur(normalized, pose, ScissorUtil.current()));
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    public void prepareGuiDraw() {
        if (!this.captureRequested || this.regionWidth <= 0 || this.regionHeight <= 0) {
            return;
        }
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null) {
            return;
        }
        Framebuffer mainTarget = minecraft.getFramebuffer();
        if (mainTarget == null || mainTarget.getColorAttachmentView() == null) {
            return;
        }
        GpuTextureView guiSource = this.shouldUseMainTargetSource(minecraft) ? null : FogBlurRenderer.getGuiSourceTextureView(mainTarget.textureWidth, mainTarget.textureHeight);
        this.renderBlurChain(mainTarget, guiSource);
    }

    private boolean shouldUseMainTargetSource(MinecraftClient minecraft) {
        if (WorldAnimation.isActive()) {
            return true;
        }
        if (minecraft.currentScreen == null) {
            return false;
        }
        String name = minecraft.currentScreen.getClass().getName();
        return name.endsWith(".ClickGuiScreen") || name.contains(".modernui.ClickGuiScreen");
    }

    public boolean isBlurPipeline(RenderPipeline pipeline) {
        return pipeline == BATCHED_BLUR_PIPELINE;
    }

    public void bindBlurParams(RenderPass renderPass) {
        GpuBuffer region;
        if (renderPass == null || this.preparedBlurs.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("BlurParamsArray", buffer);
        }
        if ((region = this.ensureRegionBuffer()) != null) {
            renderPass.setUniform("BlurRegion", region);
        }
    }

    public void bindBlurRegion(RenderPass renderPass) {
        if (renderPass == null) {
            return;
        }
        GpuBuffer region = this.ensureRegionBuffer();
        if (region != null) {
            renderPass.setUniform("BlurRegion", region);
        }
    }

    int reserve(BuiltBlur blur) {
        int index = this.preparedBlurs.size();
        if (index == 1024) {
            return -1;
        }
        this.preparedBlurs.add(blur);
        this.paramsDirty = true;
        this.maxBlurRadius = Math.max(this.maxBlurRadius, blur.blurRadius());
        return index;
    }

    private void submit(DrawContext graphics, BuiltBlur blur) {
        if (blur == null || !blur.visible()) {
            return;
        }
        if (graphics == null) {
            return;
        }
        try {
            BuiltBlur normalized = this.normalize(blur);
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            ScreenRect scissorArea = ScissorUtil.current();
            this.pendingBlurs.add(new PendingBlur(normalized, pose, scissorArea));
            ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState().addSimpleElement((SimpleGuiElementRenderState)new BlurRenderState(pose, normalized, scissorArea));
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private GpuBuffer ensureParamsBuffer() {
        GpuBuffer buffer = this.ensureWritableParamsBuffer();
        if (buffer == null) {
            return null;
        }
        if (!this.paramsDirty) {
            return buffer;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedBlurs);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, (long)uniformData.remaining()), uniformData);
            this.paramsDirty = false;
        }
        catch (RuntimeException ignored) {
            this.paramsDirty = true;
        }
        return buffer;
    }

    public void prepareBuffers() {
        if (this.preparedBlurs.isEmpty() || !this.paramsDirty) {
            return;
        }
        GpuBuffer buffer = this.ensureWritableParamsBuffer();
        if (buffer == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedBlurs);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, (long)uniformData.remaining()), uniformData);
            this.paramsDirty = false;
        }
        catch (RuntimeException ignored) {
            this.paramsDirty = true;
        }
    }

    private GpuBuffer ensureWritableParamsBuffer() {
        if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 32768L) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try {
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_params", 136, 32768L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltBlur> batch) {
        int usedBytes = Math.max(1, batch.size()) * 2 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltBlur blur = batch.get(i);
            int offset = i * 2 * 4 * 4;
            data.putFloat(offset, blur.radiusTopLeft());
            data.putFloat(offset + 4, blur.radiusTopRight());
            data.putFloat(offset + 8, blur.radiusBottomRight());
            data.putFloat(offset + 12, blur.radiusBottomLeft());
            data.putFloat(offset + 16, blur.width());
            data.putFloat(offset + 20, blur.height());
            data.putFloat(offset + 24, blur.smoothness());
            data.putFloat(offset + 28, blur.blurRadius());
        }
        data.position(0);
        return data;
    }

    private void ensureBlurTargets(int width, int height, float renderScale, int iterations) {
        if (width <= 0 || height <= 0) {
            return;
        }
        int resultWidth = Math.max(Math.round((float)width * renderScale), 1);
        int resultHeight = Math.max(Math.round((float)height * renderScale), 1);
        if (this.blurTarget == null) {
            this.blurTarget = new SimpleFramebuffer("cataclysm_blur_result", resultWidth, resultHeight, false);
        } else if (this.blurTarget.textureWidth != resultWidth || this.blurTarget.textureHeight != resultHeight) {
            this.blurTarget.resize(resultWidth, resultHeight);
        }
        int targetWidth = resultWidth;
        int targetHeight = resultHeight;
        for (int i = 0; i < iterations; ++i) {
            this.downTargets[i] = this.ensureTarget(this.downTargets[i], "cataclysm_blur_down_" + i, targetWidth, targetHeight);
            if (i < iterations - 1) {
                this.upTargets[i] = this.ensureTarget(this.upTargets[i], "cataclysm_blur_up_" + i, targetWidth, targetHeight);
            }
            targetWidth = Math.max(targetWidth / 2, 1);
            targetHeight = Math.max(targetHeight / 2, 1);
        }
    }

    private SimpleFramebuffer ensureTarget(SimpleFramebuffer target, String name, int width, int height) {
        if (target == null) {
            return new SimpleFramebuffer(name, width, height, false);
        }
        if (target.textureWidth != width || target.textureHeight != height) {
            target.resize(width, height);
        }
        return target;
    }

    private boolean computeBlurRegion(MinecraftClient minecraft, Framebuffer mainTarget) {
        Window window = minecraft.getWindow();
        int guiWidth = Math.max(window.getScaledWidth(), 1);
        int guiHeight = Math.max(window.getScaledHeight(), 1);
        float scaleX = (float)mainTarget.textureWidth / (float)guiWidth;
        float scaleY = (float)mainTarget.textureHeight / (float)guiHeight;
        float minX = guiWidth;
        float minY = guiHeight;
        float maxX = 0.0f;
        float maxY = 0.0f;
        this.maxBlurRadius = 0.0f;
        boolean hasBounds = false;
        for (PendingBlur pendingBlur : this.pendingBlurs) {
            BuiltBlur blur = pendingBlur.blur();
            float padding = Render2DCoordinateSpace.toGui(Math.max(16.0f, blur.blurRadius() * 2.0f));
            ScreenRect bounds = new ScreenRect(Math.round(blur.x()), Math.round(blur.y()), Math.round(blur.width()), Math.round(blur.height())).transformEachVertex((Matrix3x2fc)pendingBlur.pose());
            if (pendingBlur.scissorArea() != null && (bounds = pendingBlur.scissorArea().intersection(bounds)) == null) continue;
            minX = Math.min(minX, (float)bounds.getLeft() - padding);
            minY = Math.min(minY, (float)bounds.getTop() - padding);
            maxX = Math.max(maxX, (float)bounds.getRight() + padding);
            maxY = Math.max(maxY, (float)bounds.getBottom() + padding);
            this.maxBlurRadius = Math.max(this.maxBlurRadius, blur.blurRadius());
            hasBounds = true;
        }
        if (!hasBounds) {
            return false;
        }
        minX = BlurFramebuffer.clamp(minX, 0.0f, guiWidth);
        minY = BlurFramebuffer.clamp(minY, 0.0f, guiHeight);
        maxX = BlurFramebuffer.clamp(maxX, minX + 1.0f, guiWidth);
        maxY = BlurFramebuffer.clamp(maxY, minY + 1.0f, guiHeight);
        int x0 = BlurFramebuffer.clampInt((int)Math.floor(minX * scaleX), 0, mainTarget.textureWidth - 1);
        int x1 = BlurFramebuffer.clampInt((int)Math.ceil(maxX * scaleX), x0 + 1, mainTarget.textureWidth);
        int y0 = BlurFramebuffer.clampInt((int)Math.floor(((float)guiHeight - maxY) * scaleY), 0, mainTarget.textureHeight - 1);
        int y1 = BlurFramebuffer.clampInt((int)Math.ceil(((float)guiHeight - minY) * scaleY), y0 + 1, mainTarget.textureHeight);
        this.regionX = x0;
        this.regionY = y0;
        this.regionWidth = Math.max(x1 - x0, 1);
        this.regionHeight = Math.max(y1 - y0, 1);
        return this.regionWidth > 0 && this.regionHeight > 0;
    }

    private void renderBlurChain(Framebuffer mainTarget, GpuTextureView sourceOverride) {
        SimpleFramebuffer target;
        int i;
        if (this.blurTarget == null) {
            return;
        }
        int iterations = this.preparedIterations > 0 ? this.preparedIterations : this.computeIterations(this.maxBlurRadius);
        float offsetScale = BlurFramebuffer.clamp(this.maxBlurRadius / 18.0f, 0.85f, 2.0f);
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        GpuTextureView source = sourceOverride != null ? sourceOverride : mainTarget.getColorAttachmentView();
        int sourceWidth = mainTarget.textureWidth;
        int sourceHeight = mainTarget.textureHeight;
        float sourceX = (float)this.regionX / (float)Math.max(mainTarget.textureWidth, 1);
        float sourceY = (float)this.regionY / (float)Math.max(mainTarget.textureHeight, 1);
        float sourceW = (float)this.regionWidth / (float)Math.max(mainTarget.textureWidth, 1);
        float sourceH = (float)this.regionHeight / (float)Math.max(mainTarget.textureHeight, 1);
        for (i = 0; i < iterations; ++i) {
            target = this.downTargets[i];
            this.renderKawasePass(KAWASE_DOWN_PIPELINE, source, sourceWidth, sourceHeight, target, offsetScale, sourceX, sourceY, sourceW, sourceH, sampler);
            source = target.getColorAttachmentView();
            sourceWidth = target.textureWidth;
            sourceHeight = target.textureHeight;
            sourceX = 0.0f;
            sourceY = 0.0f;
            sourceW = 1.0f;
            sourceH = 1.0f;
        }
        for (i = iterations - 2; i >= 0; --i) {
            target = this.upTargets[i];
            this.renderKawasePass(KAWASE_UP_PIPELINE, source, sourceWidth, sourceHeight, target, offsetScale, 0.0f, 0.0f, 1.0f, 1.0f, sampler);
            source = target.getColorAttachmentView();
            sourceWidth = target.textureWidth;
            sourceHeight = target.textureHeight;
        }
        this.renderKawasePass(KAWASE_UP_PIPELINE, source, sourceWidth, sourceHeight, this.blurTarget, offsetScale, 0.0f, 0.0f, 1.0f, 1.0f, sampler);
    }

    private int computeIterations(float blurRadius) {
        if (blurRadius >= 52.0f) {
            return 4;
        }
        if (blurRadius >= 36.0f) {
            return 3;
        }
        return 2;
    }

    private float computeRenderScale(float blurRadius, int width, int height) {
        int area = Math.max(width, 1) * Math.max(height, 1);
        if (blurRadius >= 30.0f || area >= 220000) {
            return 0.4f;
        }
        if (blurRadius >= 18.0f || area >= 120000) {
            return 0.44f;
        }
        return 0.5f;
    }

    private void renderKawasePass(RenderPipeline pipeline, GpuTextureView source, int sourceWidth, int sourceHeight, SimpleFramebuffer target, float offsetScale, float sourceX, float sourceY, float sourceW, float sourceH, GpuSampler sampler) {
        if (source == null || target == null) {
            return;
        }
        GpuBuffer fullscreenQuad = this.ensureFullscreenQuadBuffer();
        if (fullscreenQuad == null) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        RenderSystem.ShapeIndexBuffer indexBuffer = RenderSystem.getSequentialBuffer((VertexFormat.DrawMode)VertexFormat.DrawMode.QUADS);
        GpuBuffer indices = indexBuffer.getIndexBuffer(6);
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = stack.calloc(48);
            uniformData.putFloat(0, sourceX);
            uniformData.putFloat(4, sourceY);
            uniformData.putFloat(8, sourceW);
            uniformData.putFloat(12, sourceH);
            uniformData.putFloat(16, offsetScale / (float)Math.max(sourceWidth, 1));
            uniformData.putFloat(20, offsetScale / (float)Math.max(sourceHeight, 1));
            uniformData.putFloat(32, skyFallbackRed);
            uniformData.putFloat(36, skyFallbackGreen);
            uniformData.putFloat(40, skyFallbackBlue);
            uniformData.putFloat(44, 1.0f);
            uniformData.position(0);
            GpuBuffer uniformBuffer = this.ensureKawaseParamsBuffer();
            if (uniformBuffer == null) {
                return;
            }
            encoder.writeToBuffer(uniformBuffer.slice(0L, 48L), uniformData);
            try (RenderPass renderPass = encoder.createRenderPass(() -> "cataclysm_kawase_blur", target.getColorAttachmentView(), OptionalInt.of(ColorUtil.TRANSPARENT), null, OptionalDouble.empty());){
                renderPass.setPipeline(pipeline);
                renderPass.bindTexture("Sampler0", source, sampler);
                renderPass.setUniform("KawaseParams", uniformBuffer);
                renderPass.setVertexBuffer(0, fullscreenQuad);
                renderPass.setIndexBuffer(indices, indexBuffer.getIndexType());
                renderPass.drawIndexed(0, 0, 6, 1);
            }
        }
    }

    private GpuBuffer ensureRegionBuffer() {
        if (this.regionDirty) {
            this.closeRegionBuffer();
            try (MemoryStack stack = MemoryStack.stackPush();){
                ByteBuffer data = this.buildRegionData(stack);
                this.regionBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_region", 136, data);
            }
            this.regionDirty = false;
            return this.regionBuffer;
        }
        if (this.regionBuffer == null || this.regionBuffer.isClosed() || this.regionBuffer.size() < 16L) {
            this.closeRegionBuffer();
            this.regionBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_region", 136, 16L);
        }
        return this.regionBuffer;
    }

    private void uploadRegionBuffer() {
        GpuBuffer buffer = this.ensureWritableRegionBuffer();
        if (buffer == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer data = this.buildRegionData(stack);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, 16L), data);
            this.regionDirty = false;
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private GpuBuffer ensureWritableRegionBuffer() {
        if (this.regionBuffer != null && !this.regionBuffer.isClosed() && this.regionBuffer.size() >= 16L) {
            return this.regionBuffer;
        }
        this.closeRegionBuffer();
        try {
            this.regionBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_region", 136, 16L);
            return this.regionBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildRegionData(MemoryStack stack) {
        ByteBuffer data = stack.calloc(16);
        data.putFloat(0, this.regionX);
        data.putFloat(4, this.regionY);
        data.putFloat(8, this.regionWidth);
        data.putFloat(12, this.regionHeight);
        data.position(0);
        return data;
    }

    private GpuBuffer ensureKawaseParamsBuffer() {
        if (this.kawaseParamsBuffer == null || this.kawaseParamsBuffer.isClosed() || this.kawaseParamsBuffer.size() < 48L) {
            this.closeKawaseParamsBuffer();
            this.kawaseParamsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_kawase_params", 136, 48L);
        }
        return this.kawaseParamsBuffer;
    }

    private GpuBuffer ensureFullscreenQuadBuffer() {
        if (this.fullscreenQuadBuffer != null) {
            return this.fullscreenQuadBuffer;
        }
        try (BufferAllocator allocator = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());){
            GpuBuffer gpuBuffer;
            block12: {
                BuiltBuffer meshData = this.buildFullscreenQuad(allocator);
                try {
                    gpuBuffer = this.fullscreenQuadBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_fullscreen_quad", 32, meshData.getBuffer());
                    if (meshData == null) break block12;
                }
                catch (Throwable throwable) {
                    if (meshData != null) {
                        try {
                            meshData.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                meshData.close();
            }
            return gpuBuffer;
        }
    }

    private BuiltBuffer buildFullscreenQuad(BufferAllocator allocator) {
        BufferBuilder builder = new BufferBuilder(allocator, VertexFormat.DrawMode.QUADS, VertexFormats.POSITION);
        builder.vertex(-1.0f, -1.0f, 0.0f);
        builder.vertex(-1.0f, 1.0f, 0.0f);
        builder.vertex(1.0f, 1.0f, 0.0f);
        builder.vertex(1.0f, -1.0f, 0.0f);
        return builder.end();
    }

    private BuiltBlur normalize(BuiltBlur blur) {
        float maxRadius = Math.max(0.0f, Math.min(blur.width(), blur.height()) * 0.5f);
        float radiusTopLeft = BlurFramebuffer.clamp(blur.radiusTopLeft(), 0.0f, maxRadius);
        float radiusTopRight = BlurFramebuffer.clamp(blur.radiusTopRight(), 0.0f, maxRadius);
        float radiusBottomRight = BlurFramebuffer.clamp(blur.radiusBottomRight(), 0.0f, maxRadius);
        float radiusBottomLeft = BlurFramebuffer.clamp(blur.radiusBottomLeft(), 0.0f, maxRadius);
        float smoothness = Math.max(0.0f, blur.smoothness());
        float blurRadius = Math.max(0.0f, blur.blurRadius());
        if (radiusTopLeft == blur.radiusTopLeft() && radiusTopRight == blur.radiusTopRight() && radiusBottomRight == blur.radiusBottomRight() && radiusBottomLeft == blur.radiusBottomLeft() && smoothness == blur.smoothness() && blurRadius == blur.blurRadius()) {
            return blur;
        }
        return new BuiltBlur(blur.x(), blur.y(), blur.width(), blur.height(), radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, smoothness, blurRadius, blur.colorTopLeft(), blur.colorTopRight(), blur.colorBottomRight(), blur.colorBottomLeft());
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static int clampInt(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private void closeParamsBuffer() {
        if (this.paramsBuffer != null) {
            this.paramsBuffer.close();
            this.paramsBuffer = null;
        }
    }

    private void closeRegionBuffer() {
        if (this.regionBuffer != null) {
            this.regionBuffer.close();
            this.regionBuffer = null;
        }
    }

    private void closeKawaseParamsBuffer() {
        if (this.kawaseParamsBuffer != null) {
            this.kawaseParamsBuffer.close();
            this.kawaseParamsBuffer = null;
        }
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    @Override
    public void close() {
        this.pendingBlurs.clear();
        this.preparedBlurs.clear();
        this.activeGraphics = null;
        this.captureRequested = false;
        this.blurTextureSetup = TextureSetup.empty();
        this.closeParamsBuffer();
        this.closeRegionBuffer();
        this.closeKawaseParamsBuffer();
        if (this.blurTarget != null) {
            this.blurTarget.delete();
            this.blurTarget = null;
        }
        for (int i = 0; i < 4; ++i) {
            if (this.downTargets[i] != null) {
                this.downTargets[i].delete();
                this.downTargets[i] = null;
            }
            if (this.upTargets[i] == null) continue;
            this.upTargets[i].delete();
            this.upTargets[i] = null;
        }
        if (this.fullscreenQuadBuffer != null) {
            this.fullscreenQuadBuffer.close();
            this.fullscreenQuadBuffer = null;
        }
    }

    static {
        skyFallbackRed = 0.55f;
        skyFallbackGreen = 0.65f;
        skyFallbackBlue = 0.78f;
        BATCHED_BLUR_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(BlurFramebuffer.id("pipeline/batched_blur")).withVertexShader(BlurFramebuffer.id("ui/batched_blur/batched_blur")).withFragmentShader(BlurFramebuffer.id("ui/batched_blur/batched_blur")).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("BlurParamsArray", UniformType.UNIFORM_BUFFER).withUniform("BlurRegion", UniformType.UNIFORM_BUFFER).build();
        KAWASE_DOWN_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(BlurFramebuffer.id("pipeline/kawase_down")).withVertexShader(BlurFramebuffer.id("ui/kawase/down")).withFragmentShader(BlurFramebuffer.id("ui/kawase/down")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("KawaseParams", UniformType.UNIFORM_BUFFER).build();
        KAWASE_UP_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(BlurFramebuffer.id("pipeline/kawase_up")).withVertexShader(BlurFramebuffer.id("ui/kawase/down")).withFragmentShader(BlurFramebuffer.id("ui/kawase/up")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("KawaseParams", UniformType.UNIFORM_BUFFER).build();
    }

    private record PendingBlur(BuiltBlur blur, Matrix3x2f pose, ScreenRect scissorArea) {
    }
}

