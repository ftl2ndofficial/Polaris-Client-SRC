package polaris.utils.render.ui.arc;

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
import polaris.utils.render.ui.arc.ArcOutlineRenderState;
import polaris.utils.render.ui.arc.BuiltArcOutline;

public final class ArcOutlineRenderer
implements AutoCloseable {
    private static final int MAX_ARC_OUTLINES = 256;
    private static final int PARAMS_PER_ARC_OUTLINE = 4;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 16384;
    private static volatile ArcOutlineRenderer instance;
    public static final RenderPipeline ARC_OUTLINE_PIPELINE;
    private final List<BuiltArcOutline> preparedOutlines = new ArrayList<BuiltArcOutline>(64);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty = true;

    private ArcOutlineRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static ArcOutlineRenderer getInstance() {
        ArcOutlineRenderer local = instance;
        if (local != null) return local;
        Class<ArcOutlineRenderer> clazz = ArcOutlineRenderer.class;
        synchronized (ArcOutlineRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new ArcOutlineRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        ArcOutlineRenderer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public void beginFrame(DrawContext graphics) {
        this.activeGraphics = graphics;
    }

    public void draw(DrawContext graphics, BuiltArcOutline outline) {
        this.beginFrame(graphics);
        this.enqueue(outline);
        this.flush();
    }

    public void enqueue(BuiltArcOutline outline) {
        this.submit(this.activeGraphics, outline);
    }

    public void flush() {
        this.activeGraphics = null;
    }

    public void beginGuiFrame() {
        this.preparedOutlines.clear();
        this.paramsDirty = false;
    }

    public boolean isArcOutlinePipeline(RenderPipeline pipeline) {
        return pipeline == ARC_OUTLINE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedOutlines.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("ArcOutlineParamsArray", buffer);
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

    int reserve(BuiltArcOutline outline) {
        int index = this.preparedOutlines.size();
        if (index == 256) {
            return -1;
        }
        this.preparedOutlines.add(outline);
        this.paramsDirty = true;
        return index;
    }

    private void submit(DrawContext graphics, BuiltArcOutline outline) {
        if (graphics == null || outline == null || !outline.visible()) {
            return;
        }
        try {
            BuiltArcOutline normalized = this.normalize(outline);
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState().addSimpleElement((SimpleGuiElementRenderState)new ArcOutlineRenderState(pose, normalized, ScissorUtil.current()));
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
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_arc_outline_params", 128, uniformData);
            this.paramsDirty = false;
            GpuBuffer gpuBuffer = this.paramsBuffer;
            return gpuBuffer;
        }
    }

    private GpuBuffer ensureWritableParamsBuffer() {
        if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 16384L) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try {
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_arc_outline_params", 136, 16384L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltArcOutline> batch) {
        int usedBytes = Math.max(1, batch.size()) * 4 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltArcOutline outline = batch.get(i);
            int offset = i * 4 * 4 * 4;
            data.putFloat(offset, outline.size());
            data.putFloat(offset + 4, outline.arcThickness());
            data.putFloat(offset + 8, outline.degree());
            data.putFloat(offset + 12, outline.rotation());
            data.putFloat(offset + 16, outline.outlineThickness());
            data.putFloat(offset + 20, 0.0f);
            data.putFloat(offset + 24, 0.0f);
            data.putFloat(offset + 28, 0.0f);
            this.putColor(data, offset + 32, outline.fillColor());
            this.putColor(data, offset + 48, outline.outlineColor());
        }
        data.position(0);
        return data;
    }

    private BuiltArcOutline normalize(BuiltArcOutline outline) {
        float size = Math.max(0.0f, outline.size());
        float arcThickness = Math.max(0.0f, Math.min(outline.arcThickness(), size));
        float degree = Math.max(0.0f, Math.min(outline.degree(), 360.0f));
        float outlineThickness = Math.max(0.0f, Math.min(outline.outlineThickness(), arcThickness * 0.5f));
        return new BuiltArcOutline(outline.x(), outline.y(), size, arcThickness, degree, outline.rotation(), outlineThickness, outline.fillColor(), outline.outlineColor());
    }

    private void putColor(ByteBuffer data, int offset, int color) {
        data.putFloat(offset, (float)(color >>> 16 & 0xFF) / 255.0f);
        data.putFloat(offset + 4, (float)(color >>> 8 & 0xFF) / 255.0f);
        data.putFloat(offset + 8, (float)(color & 0xFF) / 255.0f);
        data.putFloat(offset + 12, (float)(color >>> 24 & 0xFF) / 255.0f);
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    @Override
    public void close() {
        this.closeParamsBuffer();
    }

    private void closeParamsBuffer() {
        if (this.paramsBuffer != null) {
            this.paramsBuffer.close();
            this.paramsBuffer = null;
        }
    }

    static {
        ARC_OUTLINE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(ArcOutlineRenderer.id("pipeline/arc_outline")).withVertexShader(ArcOutlineRenderer.id("ui/shared/outline_quad")).withFragmentShader(ArcOutlineRenderer.id("ui/arc/arc_outline")).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("ArcOutlineParamsArray", UniformType.UNIFORM_BUFFER).build();
    }
}

