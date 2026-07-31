package polaris.utils.render.ui.outline.outlinedefault;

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
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.outline.outlinedefault.BuiltOutline;
import polaris.utils.render.ui.outline.outlinedefault.DefaultOutlineRenderState;

public final class DefaultOutlineRenderer
implements AutoCloseable {
    private static final int MAX_OUTLINES = 512;
    private static final int PARAMS_PER_OUTLINE = 6;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 49152;
    private static volatile DefaultOutlineRenderer instance;
    public static final RenderPipeline OUTLINE_PIPELINE;
    private final List<BuiltOutline> preparedOutlines = new ArrayList<BuiltOutline>(128);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty = true;

    private DefaultOutlineRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static DefaultOutlineRenderer getInstance() {
        DefaultOutlineRenderer local = instance;
        if (local != null) return local;
        Class<DefaultOutlineRenderer> clazz = DefaultOutlineRenderer.class;
        synchronized (DefaultOutlineRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new DefaultOutlineRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        DefaultOutlineRenderer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public void beginFrame(DrawContext graphics) {
        this.activeGraphics = graphics;
    }

    public void draw(DrawContext graphics, BuiltOutline outline) {
        this.beginFrame(graphics);
        this.enqueue(outline);
        this.flush();
    }

    public void enqueue(BuiltOutline outline) {
        this.submit(this.activeGraphics, outline);
    }

    public void flush() {
        this.activeGraphics = null;
    }

    public void beginGuiFrame() {
        this.preparedOutlines.clear();
        this.paramsDirty = false;
    }

    public boolean isOutlinePipeline(RenderPipeline pipeline) {
        return pipeline == OUTLINE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedOutlines.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("OutlineParamsArray", buffer);
        }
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

    int reserve(BuiltOutline outline) {
        int index = this.preparedOutlines.size();
        if (index == 512) {
            return -1;
        }
        this.preparedOutlines.add(outline);
        this.paramsDirty = true;
        return index;
    }

    private void submit(DrawContext graphics, BuiltOutline outline) {
        if (graphics == null || outline == null || !outline.visible()) {
            return;
        }
        try {
            BuiltOutline normalized = this.normalize(outline);
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState().addSimpleElement((SimpleGuiElementRenderState)new DefaultOutlineRenderState(pose, normalized, ScissorUtil.current()));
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
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_default_params", 128, uniformData);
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
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_default_params", 136, 49152L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltOutline> batch) {
        int usedBytes = Math.max(1, batch.size()) * 6 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltOutline outline = batch.get(i);
            int offset = i * 6 * 4 * 4;
            data.putFloat(offset, outline.radiusTopLeft());
            data.putFloat(offset + 4, outline.radiusTopRight());
            data.putFloat(offset + 8, outline.radiusBottomRight());
            data.putFloat(offset + 12, outline.radiusBottomLeft());
            data.putFloat(offset + 16, outline.width());
            data.putFloat(offset + 20, outline.height());
            data.putFloat(offset + 24, outline.thickness());
            data.putFloat(offset + 28, outline.smoothness());
            DefaultOutlineRenderer.putColor(data, offset + 32, outline.colorTopLeft());
            DefaultOutlineRenderer.putColor(data, offset + 48, outline.colorTopRight());
            DefaultOutlineRenderer.putColor(data, offset + 64, outline.colorBottomRight());
            DefaultOutlineRenderer.putColor(data, offset + 80, outline.colorBottomLeft());
        }
        data.position(0);
        return data;
    }

    private BuiltOutline normalize(BuiltOutline outline) {
        float maxRadius = Math.max(0.0f, Math.min(outline.width(), outline.height()) * 0.5f);
        float maxThickness = Math.max(0.0f, Math.min(outline.width(), outline.height()) * 0.5f);
        float radiusTopLeft = DefaultOutlineRenderer.clamp(outline.radiusTopLeft(), 0.0f, maxRadius);
        float radiusTopRight = DefaultOutlineRenderer.clamp(outline.radiusTopRight(), 0.0f, maxRadius);
        float radiusBottomRight = DefaultOutlineRenderer.clamp(outline.radiusBottomRight(), 0.0f, maxRadius);
        float radiusBottomLeft = DefaultOutlineRenderer.clamp(outline.radiusBottomLeft(), 0.0f, maxRadius);
        float thickness = DefaultOutlineRenderer.clamp(outline.thickness(), 0.0f, maxThickness);
        float smoothness = Math.max(outline.smoothness(), 0.5f);
        if (radiusTopLeft == outline.radiusTopLeft() && radiusTopRight == outline.radiusTopRight() && radiusBottomRight == outline.radiusBottomRight() && radiusBottomLeft == outline.radiusBottomLeft() && thickness == outline.thickness() && smoothness == outline.smoothness()) {
            return outline;
        }
        return new BuiltOutline(outline.x(), outline.y(), outline.width(), outline.height(), radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, outline.colorTopLeft(), outline.colorTopRight(), outline.colorBottomRight(), outline.colorBottomLeft(), smoothness);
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
        OUTLINE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(DefaultOutlineRenderer.id("pipeline/outline_default")).withVertexShader(DefaultOutlineRenderer.id("ui/shared/outline_quad")).withFragmentShader(DefaultOutlineRenderer.id("ui/outline_default/outline_default")).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("OutlineParamsArray", UniformType.UNIFORM_BUFFER).build();
    }
}

