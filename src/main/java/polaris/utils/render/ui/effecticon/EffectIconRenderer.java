package polaris.utils.render.ui.effecticon;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Atlases;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import polaris.access.GuiRenderStateLayerAccessor;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.effecticon.BuiltEffectIcon;
import polaris.utils.render.ui.effecticon.EffectIconQuad;
import polaris.utils.render.ui.effecticon.EffectIconRenderState;
import polaris.utils.render.ui.effecticon.EffectIconTexture;

public final class EffectIconRenderer
implements AutoCloseable {
    private static volatile EffectIconRenderer instance;
    private static final VertexFormat EFFECT_ICON_VERTEX_FORMAT;
    public static final RenderPipeline EFFECT_ICON_PIPELINE;
    private final Map<Identifier, CachedTexture> textures = new HashMap<Identifier, CachedTexture>();
    private final Map<FrameBatchKey, EffectIconRenderState> frameBatches = new LinkedHashMap<FrameBatchKey, EffectIconRenderState>(16);
    private DrawContext activeGraphics;

    private EffectIconRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static EffectIconRenderer getInstance() {
        EffectIconRenderer local = instance;
        if (local != null) return local;
        Class<EffectIconRenderer> clazz = EffectIconRenderer.class;
        synchronized (EffectIconRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new EffectIconRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        EffectIconRenderer local = instance;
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

    public void enqueue(BuiltEffectIcon icon) {
        this.submit(this.activeGraphics, icon);
    }

    public void flush() {
        this.activeGraphics = null;
        this.frameBatches.clear();
    }

    public void barrier() {
        this.frameBatches.clear();
    }

    private void submit(DrawContext graphics, BuiltEffectIcon icon) {
        if (graphics == null || icon == null || !icon.visible()) {
            return;
        }
        Sprite sprite = this.resolveSprite(icon);
        if (sprite == null) {
            return;
        }
        EffectIconTexture texture = this.resolveTexture(sprite.getAtlasId());
        if (texture == null) {
            return;
        }
        EffectIconQuad quad = new EffectIconQuad(icon.x(), icon.y(), icon.size(), sprite.getMinU(), sprite.getMinV(), sprite.getMaxU(), sprite.getMaxV(), EffectIconRenderer.normalizeColor(icon.color()));
        try {
            GuiRenderState guiState = ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState();
            int layerSerial = ((GuiRenderStateLayerAccessor)guiState).cataclysm$getLayerSerial();
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            FrameBatchKey key = new FrameBatchKey(guiState, layerSerial, texture.id(), PoseKey.of(pose));
            EffectIconRenderState state = this.frameBatches.get(key);
            if (state == null) {
                state = new EffectIconRenderState(pose, texture, ScissorUtil.current());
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

    private Sprite resolveSprite(BuiltEffectIcon icon) {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || icon.effect() == null) {
            return null;
        }
        SpriteAtlasTexture atlas = minecraft.getAtlasManager().getAtlasTexture(Atlases.GUI);
        Identifier spriteId = InGameHud.getEffectTexture(icon.effect());
        return atlas.getSprite(spriteId);
    }

    private EffectIconTexture resolveTexture(Identifier atlasLocation) {
        if (atlasLocation == null) {
            return null;
        }
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getTextureManager() == null) {
            return null;
        }
        AbstractTexture texture = minecraft.getTextureManager().getTexture(atlasLocation);
        if (texture == null || texture.getGlTextureView() == null) {
            return null;
        }
        CachedTexture cached = this.textures.get(atlasLocation);
        if (cached != null && cached.texture() == texture) {
            return cached.value();
        }
        TextureSetup setup = TextureSetup.of((GpuTextureView)texture.getGlTextureView(), (GpuSampler)RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
        EffectIconTexture value = new EffectIconTexture(atlasLocation, setup);
        this.textures.put(atlasLocation, new CachedTexture(texture, value));
        return value;
    }

    private static int normalizeColor(int color) {
        if ((color & 0xFF000000) == 0 && (color & 0xFFFFFF) != 0) {
            return color | 0xFF000000;
        }
        return color;
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    @Override
    public void close() {
        this.frameBatches.clear();
        this.textures.clear();
        this.activeGraphics = null;
    }

    static {
        EFFECT_ICON_VERTEX_FORMAT = VertexFormat.builder().add("Position", VertexFormatElement.POSITION).add("UV0", VertexFormatElement.UV0).add("Color", VertexFormatElement.COLOR).build();
        EFFECT_ICON_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(EffectIconRenderer.id("pipeline/effect_icon")).withVertexShader(EffectIconRenderer.id("ui/effect_icon/effect_icon")).withFragmentShader(EffectIconRenderer.id("ui/effect_icon/effect_icon")).withVertexFormat(EFFECT_ICON_VERTEX_FORMAT, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).build();
    }

    private record FrameBatchKey(GuiRenderState state, int layerSerial, Identifier texture, PoseKey pose) {
    }

    private record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
        static PoseKey of(Matrix3x2f matrix) {
            return new PoseKey(matrix.m00(), matrix.m01(), matrix.m10(), matrix.m11(), matrix.m20(), matrix.m21());
        }
    }

    private record CachedTexture(AbstractTexture texture, EffectIconTexture value) {
    }
}

