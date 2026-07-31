package polaris.utils.render.ui.font;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import polaris.access.GuiRenderStateLayerAccessor;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.font.BuiltText;
import polaris.utils.render.ui.font.FontManager;
import polaris.utils.render.ui.font.FontStrike;
import polaris.utils.render.ui.font.GlyphAtlasPage;
import polaris.utils.render.ui.font.LayoutGlyph;
import polaris.utils.render.ui.font.TextLayout;
import polaris.utils.render.ui.font.TextRenderState;

public final class TextRenderer
implements AutoCloseable {
    private static volatile TextRenderer instance;
    public static final RenderPipeline TEXT_PIPELINE;
    public static final RenderPipeline TEXT_FADE_PIPELINE;
    private final FontManager fontManager = new FontManager();
    private final Map<FrameBatchKey, TextRenderState> frameBatches = new LinkedHashMap<FrameBatchKey, TextRenderState>(64);
    private DrawContext activeGraphics;

    private TextRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static TextRenderer getInstance() {
        TextRenderer local = instance;
        if (local != null) return local;
        Class<TextRenderer> clazz = TextRenderer.class;
        synchronized (TextRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new TextRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        TextRenderer local = instance;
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

    public void enqueue(BuiltText text) {
        this.submit(this.activeGraphics, text);
    }

    public void draw(DrawContext graphics, BuiltText text) {
        this.beginFrame(graphics);
        this.enqueue(text);
        this.flush();
    }

    public void flush() {
        this.activeGraphics = null;
        this.frameBatches.clear();
        this.fontManager.closeEvicted();
    }

    public float width(String fontName, String text, float size) {
        if (text == null || text.isEmpty()) {
            return 0.0f;
        }
        return this.fontManager.strike(fontName, size).width(text);
    }

    public GlyphLayout glyphLayout(String fontName, String text, float size) {
        if (text == null || text.isEmpty() || size <= 0.0f) {
            return GlyphLayout.EMPTY;
        }
        try {
            FontStrike strike = this.fontManager.strike(fontName, size);
            TextLayout layout = strike.layout(text);
            if (layout.empty()) {
                return GlyphLayout.EMPTY;
            }
            strike.uploadDirtyPages();
            ArrayList<GlyphPage> pages = new ArrayList<GlyphPage>(layout.pages().size());
            for (TextLayout.Page page : layout.pages()) {
                ArrayList<Glyph> glyphs = new ArrayList<Glyph>(page.glyphs().size());
                for (LayoutGlyph glyph : page.glyphs()) {
                    glyphs.add(new Glyph(glyph.x0(), glyph.y0(), glyph.x1(), glyph.y1(), glyph.u0(), glyph.v0(), glyph.u1(), glyph.v1()));
                }
                pages.add(new GlyphPage(page.page().textureSetup(), glyphs));
            }
            return new GlyphLayout(pages, layout.width(), layout.height());
        }
        catch (RuntimeException exception) {
            return GlyphLayout.EMPTY;
        }
    }

    private void submit(DrawContext graphics, BuiltText text) {
        if (graphics == null || text == null) {
            return;
        }
        BuiltText normalized = text;
        if (!normalized.visible()) {
            return;
        }
        try {
            FontStrike strike = this.fontManager.strike(normalized.fontName(), normalized.size());
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            TextLayout layout = strike.layout(normalized.text());
            if (layout.empty()) {
                return;
            }
            strike.uploadDirtyPages();
            GuiRenderState guiState = ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState();
            int layerSerial = ((GuiRenderStateLayerAccessor)guiState).cataclysm$getLayerSerial();
            PoseKey poseKey = PoseKey.of(pose);
            ScreenRect scissorArea = ScissorUtil.current();
            RenderPipeline pipeline = normalized.hasHorizontalFade() ? TEXT_FADE_PIPELINE : TEXT_PIPELINE;
            for (TextLayout.Page page : layout.pages()) {
                if (page.glyphs().isEmpty()) continue;
                FrameBatchKey key = new FrameBatchKey(guiState, layerSerial, page.page(), poseKey, scissorArea, pipeline);
                TextRenderState state = this.frameBatches.get(key);
                if (state == null) {
                    state = new TextRenderState(pose, page.page(), scissorArea, pipeline);
                    this.frameBatches.put(key, state);
                    guiState.addPreparedTextElement((SimpleGuiElementRenderState)state);
                }
                state.add(page.glyphs(), normalized.x(), normalized.y(), normalized.colorTopLeft(), normalized.colorTopRight(), normalized.colorBottomRight(), normalized.colorBottomLeft(), normalized.rotationDegrees(), normalized.rotationOriginX(), normalized.rotationOriginY(), normalized.fadeLeft(), normalized.fadeRight(), normalized.fadeLeftX(), normalized.fadeRightX(), normalized.fadeWidth(), normalized.fadeLeftStrength(), normalized.fadeRightStrength());
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    @Override
    public void close() {
        this.activeGraphics = null;
        this.frameBatches.clear();
        this.fontManager.close();
    }

    static {
        TEXT_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(TextRenderer.id("pipeline/text_atlas")).withVertexShader(TextRenderer.id("ui/shared/text_atlas")).withFragmentShader(TextRenderer.id("ui/text_atlas/text_atlas")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).build();
        TEXT_FADE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(TextRenderer.id("pipeline/text_atlas_fade")).withVertexShader(TextRenderer.id("ui/shared/text_atlas")).withFragmentShader(TextRenderer.id("ui/text_atlas_fade/text_atlas_fade")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).build();
    }

    public record GlyphLayout(List<GlyphPage> pages, float width, float height) {
        public static final GlyphLayout EMPTY = new GlyphLayout(List.of(), 0.0f, 0.0f);

        public GlyphLayout {
            pages = List.copyOf(pages);
        }

        public boolean empty() {
            return this.pages.isEmpty();
        }
    }

    public record Glyph(float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1) {
    }

    public record GlyphPage(TextureSetup textureSetup, List<Glyph> glyphs) {
        public GlyphPage {
            glyphs = List.copyOf(glyphs);
        }
    }

    private record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
        static PoseKey of(Matrix3x2f matrix) {
            return new PoseKey(matrix.m00(), matrix.m01(), matrix.m10(), matrix.m11(), matrix.m20(), matrix.m21());
        }
    }

    private record FrameBatchKey(GuiRenderState state, int layerSerial, GlyphAtlasPage page, PoseKey pose, ScreenRect scissorArea, RenderPipeline pipeline) {
    }
}

