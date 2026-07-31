package polaris.utils.render.ui.image;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.access.GuiRenderStateLayerAccessor;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.image.BuiltImage;
import polaris.utils.render.ui.image.ImageQuad;
import polaris.utils.render.ui.image.ImageRenderState;
import polaris.utils.render.ui.image.ImageTexture;

public final class ImageRenderer
implements AutoCloseable {
    private static final int MAX_IMAGES = 1024;
    private static final int PARAMS_PER_IMAGE = 3;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 49152;
    private static volatile ImageRenderer instance;
    private static final VertexFormat IMAGE_VERTEX_FORMAT;
    public static final RenderPipeline IMAGE_PIPELINE;
    private final Map<TextureCacheKey, CachedTexture> textures = new HashMap<TextureCacheKey, CachedTexture>();
    private final Map<FrameBatchKey, ImageRenderState> frameBatches = new LinkedHashMap<FrameBatchKey, ImageRenderState>(32);
    private final List<ImageQuad> preparedImages = new ArrayList<ImageQuad>(128);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty;

    private ImageRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static ImageRenderer getInstance() {
        ImageRenderer local = instance;
        if (local != null) return local;
        Class<ImageRenderer> clazz = ImageRenderer.class;
        synchronized (ImageRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new ImageRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        ImageRenderer local = instance;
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

    public void enqueue(BuiltImage image) {
        this.submit(this.activeGraphics, image);
    }

    public void flush() {
        this.activeGraphics = null;
        this.frameBatches.clear();
    }

    public void barrier() {
        this.frameBatches.clear();
    }

    public void beginGuiFrame() {
        this.preparedImages.clear();
        this.paramsDirty = false;
    }

    public boolean isImagePipeline(RenderPipeline pipeline) {
        return pipeline == IMAGE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedImages.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("ImageParamsArray", buffer);
        }
    }

    public void prepareBuffers() {
        if (this.preparedImages.isEmpty() || !this.paramsDirty) {
            return;
        }
        GpuBuffer buffer = this.ensureWritableParamsBuffer();
        if (buffer == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, (long)uniformData.remaining()), uniformData);
            this.paramsDirty = false;
        }
        catch (RuntimeException ignored) {
            this.paramsDirty = true;
        }
    }

    int reserve(ImageQuad image) {
        int index = this.preparedImages.size();
        if (index == 1024) {
            return -1;
        }
        this.preparedImages.add(image);
        this.paramsDirty = true;
        return index;
    }

    private void submit(DrawContext graphics, BuiltImage image) {
        float height;
        if (graphics == null || image == null || !image.visible()) {
            return;
        }
        ImageTexture texture = this.resolveTexture(image.texture(), image.nearestFilter());
        if (texture == null) {
            return;
        }
        float width = image.hasExplicitDimensions() ? image.explicitWidth() : texture.drawWidth(image.size());
        float f = height = image.hasExplicitDimensions() ? image.explicitHeight() : texture.drawHeight(image.size());
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float maxRadius = Math.max(0.0f, Math.min(width, height) * 0.5f);
        float rotation = image.rotationDegrees();
        float radians = (float)Math.toRadians(rotation);
        ImageQuad quad = new ImageQuad(image.x(), image.y(), width, height, ImageRenderer.clamp(image.radius(), 0.0f, maxRadius), Math.max(0.001f, image.smoothness()), rotation, image.rotationOriginX(), image.rotationOriginY(), (float)Math.cos(radians), (float)Math.sin(radians), ImageRenderer.clamp(image.u0(), 0.0f, 1.0f), ImageRenderer.clamp(image.v0(), 0.0f, 1.0f), ImageRenderer.clamp(image.u1(), 0.0f, 1.0f), ImageRenderer.clamp(image.v1(), 0.0f, 1.0f), ImageRenderer.normalizeColor(image.colorTopLeft()), ImageRenderer.normalizeColor(image.colorTopRight()), ImageRenderer.normalizeColor(image.colorBottomRight()), ImageRenderer.normalizeColor(image.colorBottomLeft()));
        try {
            GuiRenderState guiState = ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState();
            int layerSerial = ((GuiRenderStateLayerAccessor)guiState).cataclysm$getLayerSerial();
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            ScreenRect scissorArea = ScissorUtil.current();
            FrameBatchKey key = new FrameBatchKey(guiState, layerSerial, texture.id(), texture.nearestFilter(), PoseKey.of(pose), scissorArea);
            ImageRenderState state = this.frameBatches.get(key);
            if (state == null) {
                state = new ImageRenderState(pose, texture, scissorArea);
                state.add(quad);
                this.frameBatches.put(key, state);
                guiState.addSimpleElement((SimpleGuiElementRenderState)state);
            } else {
                state.add(quad);
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    public static void invalidateTexture(Identifier id) {
        if (id == null) {
            return;
        }
        ImageRenderer renderer = ImageRenderer.getInstance();
        renderer.textures.entrySet().removeIf(e -> id.equals((Object)((TextureCacheKey)e.getKey()).id()));
    }

    private ImageTexture resolveTexture(String path, boolean nearestFilter) {
        Identifier id = this.resolveIdentifier(path);
        if (id == null) {
            return null;
        }
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null) {
            return null;
        }
        TextureManager textureManager = minecraft.getTextureManager();
        if (textureManager == null) {
            return null;
        }
        AbstractTexture texture = textureManager.getTexture(id);
        if (texture == null || texture.getGlTextureView() == null || texture.getGlTexture() == null) {
            return null;
        }
        int width = Math.max(1, texture.getGlTexture().getWidth(0));
        int height = Math.max(1, texture.getGlTexture().getHeight(0));
        TextureSetup setup = TextureSetup.of((GpuTextureView)texture.getGlTextureView(), (GpuSampler)RenderSystem.getSamplerCache().get(nearestFilter ? FilterMode.NEAREST : FilterMode.LINEAR));
        ImageTexture value = new ImageTexture(id, setup, nearestFilter, width, height);
        TextureCacheKey key = new TextureCacheKey(id, nearestFilter);
        this.textures.put(key, new CachedTexture(texture, value));
        return value;
    }

    private Identifier resolveIdentifier(String rawPath) {
        int slash;
        if (rawPath == null || rawPath.isBlank()) {
            return null;
        }
        Object path = rawPath.trim().replace('\\', '/');
        if (((String)path).startsWith("/")) {
            path = ((String)path).substring(1);
        }
        if (((String)path).startsWith("assets/") && (slash = ((String)(path = ((String)path).substring("assets/".length()))).indexOf(47)) >= 0) {
            String namespace = ((String)path).substring(0, slash);
            String resourcePath = ((String)path).substring(slash + 1);
            return Identifier.of((String)namespace, (String)resourcePath);
        }
        if (((String)path).indexOf(58) >= 0) {
            return Identifier.tryParse((String)path);
        }
        if (!((String)path).startsWith("images/")) {
            path = "images/" + (String)path;
        }
        if (!((String)path).contains(".")) {
            path = (String)path + ".png";
        }
        return Identifier.of((String)"cataclysm", (String)path);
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
            ByteBuffer uniformData = this.buildUniformData(stack);
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_image_params", 128, uniformData);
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
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_image_params", 136, 49152L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack) {
        int usedBytes = Math.max(1, this.preparedImages.size()) * 3 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < this.preparedImages.size(); ++i) {
            ImageQuad image = this.preparedImages.get(i);
            int offset = i * 3 * 4 * 4;
            data.putFloat(offset, image.radius());
            data.putFloat(offset + 4, image.radius());
            data.putFloat(offset + 8, image.radius());
            data.putFloat(offset + 12, image.radius());
            data.putFloat(offset + 16, image.width());
            data.putFloat(offset + 20, image.height());
            data.putFloat(offset + 24, image.smoothness());
            data.putFloat(offset + 28, 0.0f);
            data.putFloat(offset + 32, image.u0());
            data.putFloat(offset + 36, image.v0());
            data.putFloat(offset + 40, image.u1());
            data.putFloat(offset + 44, image.v1());
        }
        data.position(0);
        return data;
    }

    private static int normalizeColor(int color) {
        if ((color & 0xFF000000) == 0 && (color & 0xFFFFFF) != 0) {
            return color | 0xFF000000;
        }
        return color;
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
        this.frameBatches.clear();
        this.preparedImages.clear();
        this.textures.clear();
        this.activeGraphics = null;
        this.closeParamsBuffer();
    }

    static {
        IMAGE_VERTEX_FORMAT = VertexFormat.builder().add("Position", VertexFormatElement.POSITION).add("UV0", VertexFormatElement.UV0).add("Color", VertexFormatElement.COLOR).add("LineWidth", VertexFormatElement.LINE_WIDTH).build();
        IMAGE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(ImageRenderer.id("pipeline/image")).withVertexShader(ImageRenderer.id("ui/image/image")).withFragmentShader(ImageRenderer.id("ui/image/image")).withVertexFormat(IMAGE_VERTEX_FORMAT, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("ImageParamsArray", UniformType.UNIFORM_BUFFER).build();
    }

    private record FrameBatchKey(GuiRenderState state, int layerSerial, Identifier texture, boolean nearestFilter, PoseKey pose, ScreenRect scissorArea) {
    }

    private record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
        static PoseKey of(Matrix3x2f matrix) {
            return new PoseKey(matrix.m00(), matrix.m01(), matrix.m10(), matrix.m11(), matrix.m20(), matrix.m21());
        }
    }

    private record TextureCacheKey(Identifier id, boolean nearestFilter) {
    }

    private record CachedTexture(AbstractTexture texture, ImageTexture value) {
    }
}

