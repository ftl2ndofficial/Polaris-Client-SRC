package polaris.utils.render.ui.outline.outlineglass;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.blur.BlurFramebuffer;
import polaris.utils.render.ui.blur.BuiltBlur;
import polaris.utils.render.ui.outline.outlineglass.BuiltGlassOutline;
import polaris.utils.render.ui.outline.outlineglass.GlassOutlineRenderState;

public final class GlassOutlineRenderer
implements AutoCloseable {
    private static final int MAX_OUTLINES = 512;
    private static final int PARAMS_PER_OUTLINE = 6;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 49152;
    private static volatile GlassOutlineRenderer instance;
    public static final RenderPipeline GLASS_OUTLINE_PIPELINE;
    private final List<BuiltGlassOutline> preparedOutlines = new ArrayList<BuiltGlassOutline>(128);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty = true;

    private GlassOutlineRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static GlassOutlineRenderer getInstance() {
        GlassOutlineRenderer local = instance;
        if (local != null) return local;
        Class<GlassOutlineRenderer> clazz = GlassOutlineRenderer.class;
        synchronized (GlassOutlineRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new GlassOutlineRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        GlassOutlineRenderer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public void beginFrame(DrawContext graphics) {
        this.activeGraphics = graphics;
    }

    public void draw(DrawContext graphics, BuiltGlassOutline outline) {
        this.beginFrame(graphics);
        this.enqueue(outline);
        this.flush();
    }

    public void enqueue(BuiltGlassOutline outline) {
        this.submit(this.activeGraphics, outline);
    }

    public void flush() {
        this.activeGraphics = null;
    }

    public void beginGuiFrame() {
        this.preparedOutlines.clear();
        this.paramsDirty = false;
    }

    public boolean isGlassOutlinePipeline(RenderPipeline pipeline) {
        return pipeline == GLASS_OUTLINE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedOutlines.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("GlassOutlineParamsArray", buffer);
        }
        BlurFramebuffer.getInstance().bindBlurRegion(renderPass);
    }

    public void prepareBuffers() {
        if (this.preparedOutlines.isEmpty() || !this.paramsDirty) {
            return;
        }
        GpuBuffer buffer = this.ensureWritableParamsBuffer();
        if (buffer == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedOutlines);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, (long)uniformData.remaining()), uniformData);
            this.paramsDirty = false;
        }
        catch (RuntimeException ignored) {
            this.paramsDirty = true;
        }
    }

    int reserve(BuiltGlassOutline outline) {
        int index = this.preparedOutlines.size();
        if (index == 512) {
            return -1;
        }
        this.preparedOutlines.add(outline);
        this.paramsDirty = true;
        return index;
    }

    private void submit(DrawContext graphics, BuiltGlassOutline outline) {
        if (graphics == null || outline == null || !outline.visible()) {
            return;
        }
        try {
            BuiltGlassOutline normalized = this.normalize(outline);
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            BlurFramebuffer.getInstance().requestCapture(graphics, new BuiltBlur(normalized.x(), normalized.y(), normalized.width(), normalized.height(), normalized.radiusTopLeft(), normalized.radiusTopRight(), normalized.radiusBottomRight(), normalized.radiusBottomLeft(), 1.0f, 30.0f, ColorUtil.WHITE));
            ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState().addSimpleElement((SimpleGuiElementRenderState)new GlassOutlineRenderState(pose, normalized, ScissorUtil.current()));
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private GpuBuffer ensureParamsBuffer() {
        if (!this.paramsDirty && this.paramsBuffer != null) {
            return this.paramsBuffer;
        }
        this.prepareBuffers();
        if (!this.paramsDirty && this.paramsBuffer != null) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedOutlines);
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_glass_params", 128, uniformData);
            this.paramsDirty = false;
            GpuBuffer gpuBuffer = this.paramsBuffer;
            return gpuBuffer;
        }
    }

    private GpuBuffer ensureWritableParamsBuffer() {
        if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 49152L) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try {
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_glass_params", 136, 49152L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltGlassOutline> batch) {
        int usedBytes = Math.max(1, batch.size()) * 6 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltGlassOutline outline = batch.get(i);
            int offset = i * 6 * 4 * 4;
            data.putFloat(offset, outline.radiusTopLeft());
            data.putFloat(offset + 4, outline.radiusTopRight());
            data.putFloat(offset + 8, outline.radiusBottomRight());
            data.putFloat(offset + 12, outline.radiusBottomLeft());
            data.putFloat(offset + 16, outline.width());
            data.putFloat(offset + 20, outline.height());
            data.putFloat(offset + 24, outline.thickness());
            data.putFloat(offset + 28, outline.smoothness());
            data.putFloat(offset + 32, outline.globalAlpha());
            data.putFloat(offset + 36, outline.fresnelPower());
            data.putFloat(offset + 40, outline.baseAlpha());
            data.putFloat(offset + 44, outline.fresnelMix());
            GlassOutlineRenderer.putColor(data, offset + 48, outline.fresnelColor());
            data.putFloat(offset + 64, outline.fresnelInvert() ? 1.0f : 0.0f);
            data.putFloat(offset + 68, outline.distortStrength());
            data.putFloat(offset + 72, outline.z());
            data.putFloat(offset + 76, Math.max(outline.squirt(), 0.001f));
            GlassOutlineRenderer.putColor(data, offset + 80, outline.color());
        }
        data.position(0);
        return data;
    }

    private BuiltGlassOutline normalize(BuiltGlassOutline outline) {
        float maxRadius = Math.max(0.0f, Math.min(outline.width(), outline.height()) * 0.5f);
        float maxThickness = Math.max(0.0f, Math.min(outline.width(), outline.height()) * 0.5f);
        float radiusTopLeft = GlassOutlineRenderer.clamp(outline.radiusTopLeft(), 0.0f, maxRadius);
        float radiusTopRight = GlassOutlineRenderer.clamp(outline.radiusTopRight(), 0.0f, maxRadius);
        float radiusBottomRight = GlassOutlineRenderer.clamp(outline.radiusBottomRight(), 0.0f, maxRadius);
        float radiusBottomLeft = GlassOutlineRenderer.clamp(outline.radiusBottomLeft(), 0.0f, maxRadius);
        float thickness = GlassOutlineRenderer.clamp(outline.thickness(), 0.0f, maxThickness);
        float globalAlpha = GlassOutlineRenderer.clamp(outline.globalAlpha(), 0.0f, 1.0f);
        float fresnelPower = Math.max(outline.fresnelPower(), 0.001f);
        float baseAlpha = GlassOutlineRenderer.clamp(outline.baseAlpha(), 0.0f, 1.0f);
        float fresnelMix = GlassOutlineRenderer.clamp(outline.fresnelMix(), 0.0f, 1.0f);
        float squirt = Math.max(outline.squirt(), 0.001f);
        float smoothness = Math.max(outline.smoothness(), 0.5f);
        if (radiusTopLeft == outline.radiusTopLeft() && radiusTopRight == outline.radiusTopRight() && radiusBottomRight == outline.radiusBottomRight() && radiusBottomLeft == outline.radiusBottomLeft() && thickness == outline.thickness() && globalAlpha == outline.globalAlpha() && fresnelPower == outline.fresnelPower() && baseAlpha == outline.baseAlpha() && fresnelMix == outline.fresnelMix() && squirt == outline.squirt() && smoothness == outline.smoothness()) {
            return outline;
        }
        return new BuiltGlassOutline(outline.x(), outline.y(), outline.width(), outline.height(), radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, outline.color(), globalAlpha, fresnelPower, outline.fresnelColor(), baseAlpha, outline.fresnelInvert(), fresnelMix, outline.distortStrength(), squirt, smoothness, outline.z());
    }

    private static void putColor(ByteBuffer data, int offset, int color) {
        data.putFloat(offset, (float)(color >>> 16 & 0xFF) / 255.0f);
        data.putFloat(offset + 4, (float)(color >>> 8 & 0xFF) / 255.0f);
        data.putFloat(offset + 8, (float)(color & 0xFF) / 255.0f);
        data.putFloat(offset + 12, (float)(color >>> 24 & 0xFF) / 255.0f);
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private void closeParamsBuffer() {
        if (this.paramsBuffer != null) {
            this.paramsBuffer.close();
            this.paramsBuffer = null;
        }
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    @Override
    public void close() {
        this.preparedOutlines.clear();
        this.activeGraphics = null;
        this.closeParamsBuffer();
    }

    static {
        GLASS_OUTLINE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(GlassOutlineRenderer.id("pipeline/outline_glass")).withVertexShader(GlassOutlineRenderer.id("ui/outline_glass/outline_glass")).withFragmentShader(GlassOutlineRenderer.id("ui/outline_glass/outline_glass")).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("GlassOutlineParamsArray", UniformType.UNIFORM_BUFFER).withUniform("BlurRegion", UniformType.UNIFORM_BUFFER).build();
    }
}

