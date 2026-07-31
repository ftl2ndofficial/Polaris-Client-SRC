package polaris.utils.render.ui.rectangle.recthalftone;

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
import polaris.utils.render.ui.rectangle.recthalftone.BuiltHalftoneRectangle;
import polaris.utils.render.ui.rectangle.recthalftone.HalftoneRectangleRenderState;

public final class HalftoneRectangleRenderer
implements AutoCloseable {
    private static final int MAX_RECTANGLES = 384;
    private static final int PARAMS_PER_RECTANGLE = 8;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 49152;
    private static volatile HalftoneRectangleRenderer instance;
    public static final RenderPipeline HALFTONE_RECTANGLE_PIPELINE;
    private final List<BuiltHalftoneRectangle> preparedRectangles = new ArrayList<BuiltHalftoneRectangle>(64);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty = true;

    private HalftoneRectangleRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static HalftoneRectangleRenderer getInstance() {
        HalftoneRectangleRenderer local = instance;
        if (local != null) return local;
        Class<HalftoneRectangleRenderer> clazz = HalftoneRectangleRenderer.class;
        synchronized (HalftoneRectangleRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new HalftoneRectangleRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        HalftoneRectangleRenderer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public void beginFrame(DrawContext graphics) {
        this.activeGraphics = graphics;
    }

    public void draw(DrawContext graphics, BuiltHalftoneRectangle rectangle) {
        this.beginFrame(graphics);
        this.enqueue(rectangle);
        this.flush();
    }

    public void enqueue(BuiltHalftoneRectangle rectangle) {
        this.submit(this.activeGraphics, rectangle);
    }

    public void flush() {
        this.activeGraphics = null;
    }

    public void beginGuiFrame() {
        this.preparedRectangles.clear();
        this.paramsDirty = false;
    }

    public boolean isHalftoneRectanglePipeline(RenderPipeline pipeline) {
        return pipeline == HALFTONE_RECTANGLE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedRectangles.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("HalftoneRectangleParamsArray", buffer);
        }
    }

    public void prepareBuffers() {
        if (this.preparedRectangles.isEmpty() || !this.paramsDirty) {
            return;
        }
        GpuBuffer buffer = this.ensureWritableParamsBuffer();
        if (buffer == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedRectangles);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, (long)uniformData.remaining()), uniformData);
            this.paramsDirty = false;
        }
        catch (RuntimeException ignored) {
            this.paramsDirty = true;
        }
    }

    int reserve(BuiltHalftoneRectangle rectangle) {
        int index = this.preparedRectangles.size();
        if (index == 384) {
            return -1;
        }
        this.preparedRectangles.add(rectangle);
        this.paramsDirty = true;
        return index;
    }

    private void submit(DrawContext graphics, BuiltHalftoneRectangle rectangle) {
        if (graphics == null || rectangle == null || !rectangle.visible()) {
            return;
        }
        try {
            BuiltHalftoneRectangle normalized = this.normalize(rectangle);
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState().addSimpleElement((SimpleGuiElementRenderState)new HalftoneRectangleRenderState(pose, normalized, ScissorUtil.current()));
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
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedRectangles);
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_halftone_params", 128, uniformData);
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
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_halftone_params", 136, 49152L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltHalftoneRectangle> batch) {
        int usedBytes = Math.max(1, batch.size()) * 8 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltHalftoneRectangle rectangle = batch.get(i);
            int offset = i * 8 * 4 * 4;
            data.putFloat(offset, rectangle.radiusTopLeft());
            data.putFloat(offset + 4, rectangle.radiusTopRight());
            data.putFloat(offset + 8, rectangle.radiusBottomRight());
            data.putFloat(offset + 12, rectangle.radiusBottomLeft());
            data.putFloat(offset + 16, rectangle.width());
            data.putFloat(offset + 20, rectangle.height());
            data.putFloat(offset + 24, rectangle.smoothness());
            data.putFloat(offset + 28, rectangle.dotSize());
            HalftoneRectangleRenderer.putColor(data, offset + 32, rectangle.colorTopLeft());
            HalftoneRectangleRenderer.putColor(data, offset + 48, rectangle.colorTopRight());
            HalftoneRectangleRenderer.putColor(data, offset + 64, rectangle.colorBottomRight());
            HalftoneRectangleRenderer.putColor(data, offset + 80, rectangle.colorBottomLeft());
            HalftoneRectangleRenderer.putColor(data, offset + 96, rectangle.dotColor());
            data.putFloat(offset + 112, rectangle.dotSpacing());
            data.putFloat(offset + 116, 0.0f);
            data.putFloat(offset + 120, 0.0f);
            data.putFloat(offset + 124, 0.0f);
        }
        data.position(0);
        return data;
    }

    private BuiltHalftoneRectangle normalize(BuiltHalftoneRectangle rectangle) {
        float maxRadius = Math.max(0.0f, Math.min(rectangle.width(), rectangle.height()) * 0.5f);
        float maxDotSize = Math.max(Math.min(rectangle.width(), rectangle.height()), 0.0f);
        float radiusTopLeft = HalftoneRectangleRenderer.clamp(rectangle.radiusTopLeft(), 0.0f, maxRadius);
        float radiusTopRight = HalftoneRectangleRenderer.clamp(rectangle.radiusTopRight(), 0.0f, maxRadius);
        float radiusBottomRight = HalftoneRectangleRenderer.clamp(rectangle.radiusBottomRight(), 0.0f, maxRadius);
        float radiusBottomLeft = HalftoneRectangleRenderer.clamp(rectangle.radiusBottomLeft(), 0.0f, maxRadius);
        float smoothness = Math.max(rectangle.smoothness(), 0.5f);
        float dotSize = HalftoneRectangleRenderer.clamp(rectangle.dotSize(), 0.0f, maxDotSize);
        float dotSpacing = Math.max(rectangle.dotSpacing(), 0.0f);
        if (radiusTopLeft == rectangle.radiusTopLeft() && radiusTopRight == rectangle.radiusTopRight() && radiusBottomRight == rectangle.radiusBottomRight() && radiusBottomLeft == rectangle.radiusBottomLeft() && smoothness == rectangle.smoothness() && dotSize == rectangle.dotSize() && dotSpacing == rectangle.dotSpacing()) {
            return rectangle;
        }
        return new BuiltHalftoneRectangle(rectangle.x(), rectangle.y(), rectangle.width(), rectangle.height(), radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, rectangle.colorTopLeft(), rectangle.colorTopRight(), rectangle.colorBottomRight(), rectangle.colorBottomLeft(), smoothness, rectangle.dotColor(), dotSize, dotSpacing);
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
        this.preparedRectangles.clear();
        this.activeGraphics = null;
        this.closeParamsBuffer();
    }

    static {
        HALFTONE_RECTANGLE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(HalftoneRectangleRenderer.id("pipeline/rect_halftone")).withVertexShader(HalftoneRectangleRenderer.id("ui/shared/halftone_zippy")).withFragmentShader(HalftoneRectangleRenderer.id("ui/rect_halftone/rect_halftone")).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("HalftoneRectangleParamsArray", UniformType.UNIFORM_BUFFER).build();
    }
}

