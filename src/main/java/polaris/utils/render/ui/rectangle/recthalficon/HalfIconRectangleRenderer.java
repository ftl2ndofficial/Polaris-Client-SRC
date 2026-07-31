package polaris.utils.render.ui.rectangle.recthalficon;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.access.GuiRenderStateLayerAccessor;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.font.TextRenderer;
import polaris.utils.render.ui.rectangle.recthalficon.BuiltHalfIconRectangle;
import polaris.utils.render.ui.rectangle.recthalficon.HalfIconRectangleRenderState;

public final class HalfIconRectangleRenderer
implements AutoCloseable {
    private static final int MAX_RECTANGLES = 256;
    private static final int PARAMS_PER_RECTANGLE = 3;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 12288;
    private static final int MAX_ICON_COLUMNS = 96;
    private static final int MAX_ICON_ROWS = 96;
    private static final VertexFormat POSITION_TEX_COLOR_LINE_WIDTH = VertexFormat.builder().add("Position", VertexFormatElement.POSITION).add("UV0", VertexFormatElement.UV0).add("Color", VertexFormatElement.COLOR).add("LineWidth", VertexFormatElement.LINE_WIDTH).build();
    private static volatile HalfIconRectangleRenderer instance;
    public static final RenderPipeline HALF_ICON_RECTANGLE_PIPELINE;
    private final List<BuiltHalfIconRectangle> preparedRectangles = new ArrayList<BuiltHalfIconRectangle>(32);
    private final Map<FrameBatchKey, HalfIconRectangleRenderState> frameBatches = new LinkedHashMap<FrameBatchKey, HalfIconRectangleRenderState>(32);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty = true;

    private HalfIconRectangleRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static HalfIconRectangleRenderer getInstance() {
        HalfIconRectangleRenderer local = instance;
        if (local != null) return local;
        Class<HalfIconRectangleRenderer> clazz = HalfIconRectangleRenderer.class;
        synchronized (HalfIconRectangleRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new HalfIconRectangleRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        HalfIconRectangleRenderer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public void beginFrame(DrawContext graphics) {
        if (this.activeGraphics != graphics) {
            this.frameBatches.clear();
        }
        this.activeGraphics = graphics;
    }

    public void draw(DrawContext graphics, BuiltHalfIconRectangle rectangle) {
        this.beginFrame(graphics);
        this.enqueue(rectangle);
        this.flush();
    }

    public void enqueue(BuiltHalfIconRectangle rectangle) {
        this.submit(this.activeGraphics, rectangle);
    }

    public void flush() {
        this.activeGraphics = null;
        this.frameBatches.clear();
    }

    public void beginGuiFrame() {
        this.preparedRectangles.clear();
        this.paramsDirty = false;
    }

    public boolean isHalfIconRectanglePipeline(RenderPipeline pipeline) {
        return pipeline == HALF_ICON_RECTANGLE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedRectangles.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("RectHalfIconParamsArray", buffer);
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

    int reserve(BuiltHalfIconRectangle rectangle) {
        int index = this.preparedRectangles.size();
        if (index == 256) {
            return -1;
        }
        this.preparedRectangles.add(rectangle);
        this.paramsDirty = true;
        return index;
    }

    private void submit(DrawContext graphics, BuiltHalfIconRectangle rectangle) {
        if (graphics == null || rectangle == null || !rectangle.iconsVisible()) {
            return;
        }
        try {
            BuiltHalfIconRectangle normalized = this.normalize(rectangle);
            TextRenderer.GlyphLayout layout = TextRenderer.getInstance().glyphLayout(normalized.fontName(), normalized.icon(), normalized.iconSize());
            if (layout.empty()) {
                return;
            }
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            GuiRenderState guiState = ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState();
            int layerSerial = ((GuiRenderStateLayerAccessor)guiState).cataclysm$getLayerSerial();
            PoseKey poseKey = PoseKey.of(pose);
            for (TextRenderer.GlyphPage page : layout.pages()) {
                List<HalfIconRectangleRenderState.IconQuad> quads;
                if (page.glyphs().isEmpty() || (quads = this.buildIconQuads(normalized, layout, page)).isEmpty()) continue;
                FrameBatchKey key = new FrameBatchKey(guiState, layerSerial, page.textureSetup(), poseKey);
                HalfIconRectangleRenderState state = this.frameBatches.get(key);
                if (state == null) {
                    state = new HalfIconRectangleRenderState(pose, page.textureSetup(), ScissorUtil.current());
                    state.add(normalized, quads);
                    this.frameBatches.put(key, state);
                    guiState.addSimpleElement((SimpleGuiElementRenderState)state);
                    continue;
                }
                state.add(normalized, quads);
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private List<HalfIconRectangleRenderState.IconQuad> buildIconQuads(BuiltHalfIconRectangle rectangle, TextRenderer.GlyphLayout layout, TextRenderer.GlyphPage page) {
        ArrayList<HalfIconRectangleRenderState.IconQuad> quads = new ArrayList<HalfIconRectangleRenderState.IconQuad>(64);
        float spacingX = Math.max(rectangle.spacingX(), Math.max(layout.width(), 1.0f));
        float spacingY = Math.max(rectangle.spacingY(), Math.max(layout.height(), 1.0f));
        float startX = rectangle.x() + rectangle.paddingX() + layout.width() * 0.5f;
        float startY = rectangle.y() + rectangle.paddingY() + layout.height() * 0.5f;
        float endX = rectangle.x() + rectangle.width() - rectangle.paddingX() - layout.width() * 0.5f;
        float endY = rectangle.y() + rectangle.height() - rectangle.paddingY() - layout.height() * 0.5f;
        if (endX < startX || endY < startY) {
            return List.of();
        }
        int rows = Math.min(96, Math.max(1, (int)Math.floor((endY - startY) / spacingY) + 1));
        int columns = Math.min(96, Math.max(1, (int)Math.floor((endX - startX) / spacingX) + 1));
        for (int row = 0; row < rows; ++row) {
            for (int column = 0; column < columns; ++column) {
                float centerX = startX + (float)column * spacingX + HalfIconRectangleRenderer.randomSigned(rectangle.seed(), column, row, 1) * rectangle.jitterX();
                float centerY = startY + (float)row * spacingY + HalfIconRectangleRenderer.randomSigned(rectangle.seed(), column, row, 2) * rectangle.jitterY();
                float angle = (float)Math.toRadians(HalfIconRectangleRenderer.randomSigned(rectangle.seed(), column, row, 3) * rectangle.rotationMaxDegrees());
                float sin = (float)Math.sin(angle);
                float cos = (float)Math.cos(angle);
                float originX = centerX - layout.width() * 0.5f;
                float originY = centerY - layout.height() * 0.5f;
                int iconColor = HalfIconRectangleRenderer.withAlphaMultiplier(rectangle.iconColor(), 1.0f - HalfIconRectangleRenderer.clamp((centerY - rectangle.y()) / Math.max(rectangle.height(), 1.0f), 0.0f, 1.0f) * 0.92f);
                for (TextRenderer.Glyph glyph : page.glyphs()) {
                    float x0 = originX + glyph.x0();
                    float y0 = originY + glyph.y0();
                    float x1 = originX + glyph.x1();
                    float y1 = originY + glyph.y1();
                    RotatedPoint topLeft = HalfIconRectangleRenderer.rotate(x0, y0, centerX, centerY, sin, cos);
                    RotatedPoint bottomLeft = HalfIconRectangleRenderer.rotate(x0, y1, centerX, centerY, sin, cos);
                    RotatedPoint bottomRight = HalfIconRectangleRenderer.rotate(x1, y1, centerX, centerY, sin, cos);
                    RotatedPoint topRight = HalfIconRectangleRenderer.rotate(x1, y0, centerX, centerY, sin, cos);
                    quads.add(new HalfIconRectangleRenderState.IconQuad(topLeft.x(), topLeft.y(), glyph.u0(), glyph.v0(), bottomLeft.x(), bottomLeft.y(), glyph.u0(), glyph.v1(), bottomRight.x(), bottomRight.y(), glyph.u1(), glyph.v1(), topRight.x(), topRight.y(), glyph.u1(), glyph.v0(), iconColor));
                }
            }
        }
        return quads;
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltHalfIconRectangle> batch) {
        int usedBytes = Math.max(1, batch.size()) * 3 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltHalfIconRectangle rectangle = batch.get(i);
            int offset = i * 3 * 4 * 4;
            data.putFloat(offset, rectangle.x());
            data.putFloat(offset + 4, rectangle.y());
            data.putFloat(offset + 8, rectangle.width());
            data.putFloat(offset + 12, rectangle.height());
            data.putFloat(offset + 16, rectangle.radiusTopLeft());
            data.putFloat(offset + 20, rectangle.radiusTopRight());
            data.putFloat(offset + 24, rectangle.radiusBottomRight());
            data.putFloat(offset + 28, rectangle.radiusBottomLeft());
            data.putFloat(offset + 32, rectangle.smoothness());
            data.putFloat(offset + 36, 0.0f);
            data.putFloat(offset + 40, 0.0f);
            data.putFloat(offset + 44, 0.0f);
        }
        data.position(0);
        return data;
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
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_half_icon_params", 128, uniformData);
            this.paramsDirty = false;
            GpuBuffer gpuBuffer = this.paramsBuffer;
            return gpuBuffer;
        }
    }

    private GpuBuffer ensureWritableParamsBuffer() {
        if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 12288L) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try {
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_half_icon_params", 136, 12288L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private BuiltHalfIconRectangle normalize(BuiltHalfIconRectangle rectangle) {
        float maxRadius = Math.max(0.0f, Math.min(rectangle.width(), rectangle.height()) * 0.5f);
        float iconSize = Math.max(rectangle.iconSize(), 1.0f);
        float radiusTopLeft = HalfIconRectangleRenderer.clamp(rectangle.radiusTopLeft(), 0.0f, maxRadius);
        float radiusTopRight = HalfIconRectangleRenderer.clamp(rectangle.radiusTopRight(), 0.0f, maxRadius);
        float radiusBottomRight = HalfIconRectangleRenderer.clamp(rectangle.radiusBottomRight(), 0.0f, maxRadius);
        float radiusBottomLeft = HalfIconRectangleRenderer.clamp(rectangle.radiusBottomLeft(), 0.0f, maxRadius);
        float smoothness = Math.max(rectangle.smoothness(), 0.5f);
        float spacingX = Math.max(rectangle.spacingX(), iconSize);
        float spacingY = Math.max(rectangle.spacingY(), iconSize);
        float paddingX = Math.max(rectangle.paddingX(), 0.0f);
        float paddingY = Math.max(rectangle.paddingY(), 0.0f);
        float jitterX = Math.max(rectangle.jitterX(), 0.0f);
        float jitterY = Math.max(rectangle.jitterY(), 0.0f);
        float rotationMaxDegrees = HalfIconRectangleRenderer.clamp(rectangle.rotationMaxDegrees(), 0.0f, 90.0f);
        if (radiusTopLeft == rectangle.radiusTopLeft() && radiusTopRight == rectangle.radiusTopRight() && radiusBottomRight == rectangle.radiusBottomRight() && radiusBottomLeft == rectangle.radiusBottomLeft() && smoothness == rectangle.smoothness() && iconSize == rectangle.iconSize() && spacingX == rectangle.spacingX() && spacingY == rectangle.spacingY() && paddingX == rectangle.paddingX() && paddingY == rectangle.paddingY() && jitterX == rectangle.jitterX() && jitterY == rectangle.jitterY() && rotationMaxDegrees == rectangle.rotationMaxDegrees()) {
            return rectangle;
        }
        return new BuiltHalfIconRectangle(rectangle.x(), rectangle.y(), rectangle.width(), rectangle.height(), radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, rectangle.colorTopLeft(), rectangle.colorTopRight(), rectangle.colorBottomRight(), rectangle.colorBottomLeft(), smoothness, rectangle.fontName(), rectangle.icon(), iconSize, rectangle.iconColor(), spacingX, spacingY, paddingX, paddingY, jitterX, jitterY, rotationMaxDegrees, rectangle.seed());
    }

    private static RotatedPoint rotate(float x, float y, float centerX, float centerY, float sin, float cos) {
        float localX = x - centerX;
        float localY = y - centerY;
        return new RotatedPoint(centerX + localX * cos - localY * sin, centerY + localX * sin + localY * cos);
    }

    private static float randomSigned(long seed, int column, int row, int salt) {
        long value = seed ^ (long)column * -7046029254386353131L ^ (long)row * -4658895280553007687L ^ (long)salt * -7723592293110705685L;
        value ^= value >>> 30;
        value *= -4658895280553007687L;
        value ^= value >>> 27;
        value *= -7723592293110705685L;
        value ^= value >>> 31;
        return (float)(value & 0xFFFFFFL) / 1.6777215E7f * 2.0f - 1.0f;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static int withAlphaMultiplier(int color, float multiplier) {
        int alpha = Math.round((float)(color >>> 24 & 0xFF) * HalfIconRectangleRenderer.clamp(multiplier, 0.0f, 1.0f));
        return alpha << 24 | color & 0xFFFFFF;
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
        this.frameBatches.clear();
        this.activeGraphics = null;
        this.closeParamsBuffer();
    }

    static {
        HALF_ICON_RECTANGLE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(HalfIconRectangleRenderer.id("pipeline/rect_half_icon")).withVertexShader(HalfIconRectangleRenderer.id("ui/rect_half_icon/rect_half_icon")).withFragmentShader(HalfIconRectangleRenderer.id("ui/rect_half_icon/rect_half_icon")).withVertexFormat(POSITION_TEX_COLOR_LINE_WIDTH, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("RectHalfIconParamsArray", UniformType.UNIFORM_BUFFER).build();
    }

    private record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
        static PoseKey of(Matrix3x2f matrix) {
            return new PoseKey(matrix.m00(), matrix.m01(), matrix.m10(), matrix.m11(), matrix.m20(), matrix.m21());
        }
    }

    private record FrameBatchKey(GuiRenderState state, int layerSerial, TextureSetup textureSetup, PoseKey pose) {
    }

    private record RotatedPoint(float x, float y) {
    }
}

