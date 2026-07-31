package polaris.utils.render.ui.msdf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import polaris.access.GuiRenderStateLayerAccessor;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.render.ui.msdf.MsdfGlyph;
import polaris.utils.render.ui.msdf.MsdfIconRenderState;

public final class MsdfIconRenderer
implements AutoCloseable {
    private static volatile MsdfIconRenderer instance;
    private static final int MAX_WIDTH_CACHE = 512;
    private static final VertexFormat MSDF_ICON_VERTEX_FORMAT;
    public static final RenderPipeline MSDF_ICON_PIPELINE;
    private final Map<String, Atlas> atlases = new HashMap<String, Atlas>();
    private final Map<FrameBatchKey, MsdfIconRenderState> frameBatches = new LinkedHashMap<FrameBatchKey, MsdfIconRenderState>(32);
    private final Map<WidthKey, Float> widthCache = new LinkedHashMap<WidthKey, Float>(128, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<WidthKey, Float> eldest) {
            return this.size() > 512;
        }
    };
    private DrawContext activeGraphics;

    private MsdfIconRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static MsdfIconRenderer getInstance() {
        MsdfIconRenderer local = instance;
        if (local != null) return local;
        Class<MsdfIconRenderer> clazz = MsdfIconRenderer.class;
        synchronized (MsdfIconRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new MsdfIconRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        MsdfIconRenderer local = instance;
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

    public void draw(FontType font, String text, float x, float y, float size, int color) {
        this.draw(font, text, x, y, size, color, color, color, color, 0.0f, x, y, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void draw(FontType font, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float rotationDegrees, float rotationOriginX, float rotationOriginY, boolean fadeLeft, boolean fadeRight, float fadeLeftX, float fadeRightX, float fadeWidth, float fadeLeftStrength, float fadeRightStrength) {
        if (this.activeGraphics == null || font == null || text == null || text.isEmpty() || size <= 0.0f || MsdfIconRenderer.maxAlpha(colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft) <= 0) {
            return;
        }
        Atlas atlas = this.atlas(font);
        TextureSetup setup = this.textureSetup(font, atlas);
        if (setup == null) {
            return;
        }
        try {
            GuiRenderState guiState = ((GuiGraphicsExtractorAccessor)this.activeGraphics).cataclysm$getGuiRenderState();
            int layerSerial = ((GuiRenderStateLayerAccessor)guiState).cataclysm$getLayerSerial();
            Matrix3x2f pose = Render2DCoordinateSpace.pose(this.activeGraphics);
            ScreenRect scissorArea = ScissorUtil.current();
            FrameBatchKey key = new FrameBatchKey(guiState, layerSerial, PoseKey.of(pose), scissorArea, setup);
            MsdfIconRenderState state = this.frameBatches.get(key);
            if (state == null) {
                state = new MsdfIconRenderState(pose, setup, scissorArea, atlas.distanceRange());
                this.frameBatches.put(key, state);
                guiState.addPreparedTextElement((SimpleGuiElementRenderState)state);
            }
            float cursorX = x;
            float scale = size / atlas.fontSize();
            int index = 0;
            while (index < text.length()) {
                int codePoint = text.codePointAt(index);
                index += Character.charCount(codePoint);
                MsdfGlyph glyph = MsdfIconRenderer.glyph(atlas, codePoint);
                if (glyph == null) continue;
                if (glyph.drawable()) {
                    float glyphX = cursorX + glyph.xOffset() * scale;
                    float glyphY = y + glyph.yOffset() * scale;
                    float glyphWidth = glyph.width() * scale;
                    float glyphHeight = glyph.height() * scale;
                    state.add(glyphX, glyphY, glyphWidth, glyphHeight, glyph, MsdfIconRenderer.normalizeColor(colorTopLeft), MsdfIconRenderer.normalizeColor(colorTopRight), MsdfIconRenderer.normalizeColor(colorBottomRight), MsdfIconRenderer.normalizeColor(colorBottomLeft), rotationDegrees, rotationOriginX, rotationOriginY, fadeLeft, fadeRight, fadeLeftX, fadeRightX, fadeWidth, fadeLeftStrength, fadeRightStrength);
                }
                cursorX += glyph.advance() * scale;
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    public boolean canRender(FontType font, String text) {
        int codePoint;
        if (font == null || text == null || text.isEmpty()) {
            return false;
        }
        Atlas atlas = this.atlas(font);
        if (!atlas.ready()) {
            return false;
        }
        for (int index = 0; index < text.length(); index += Character.charCount(codePoint)) {
            codePoint = text.codePointAt(index);
            if (!Character.isISOControl(codePoint)) continue;
            return false;
        }
        return true;
    }

    public float width(FontType font, String text, float size) {
        if (font == null || text == null || text.isEmpty() || size <= 0.0f) {
            return 0.0f;
        }
        Atlas atlas = this.atlas(font);
        if (!atlas.ready()) {
            return 0.0f;
        }
        if (text.codePointCount(0, text.length()) == 1) {
            MsdfGlyph glyph = MsdfIconRenderer.glyph(atlas, text.codePointAt(0));
            return glyph == null ? 0.0f : glyph.advance() * (size / atlas.fontSize());
        }
        WidthKey key = new WidthKey(font.fontName(), text, MsdfIconRenderer.normalizeSize(size));
        Float cached = this.widthCache.get(key);
        if (cached != null) {
            return cached.floatValue();
        }
        float scale = size / atlas.fontSize();
        float width = 0.0f;
        int index = 0;
        while (index < text.length()) {
            int codePoint = text.codePointAt(index);
            index += Character.charCount(codePoint);
            MsdfGlyph glyph = MsdfIconRenderer.glyph(atlas, codePoint);
            if (glyph == null) continue;
            width += glyph.advance() * scale;
        }
        this.widthCache.put(key, Float.valueOf(width));
        return width;
    }

    public void flush() {
        this.activeGraphics = null;
        this.frameBatches.clear();
    }

    private Atlas atlas(FontType font) {
        return this.atlases.computeIfAbsent(font.fontName(), ignored -> this.load(font));
    }

    private Atlas load(FontType font) {
        HashMap<Integer, MsdfGlyph> glyphs = new HashMap<Integer, MsdfGlyph>();
        Object[] asciiGlyphs = new MsdfGlyph[128];
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getResourceManager() == null) {
            return new Atlas(font.path(), glyphs, (MsdfGlyph[])asciiGlyphs, null, 96.0f, 8.0f);
        }
        Identifier jsonId = Identifier.of((String)"cataclysm", (String)("ui/msdf/" + font.path() + ".json"));
        Optional resource = minecraft.getResourceManager().getResource(jsonId);
        if (resource.isEmpty()) {
            return new Atlas(font.path(), glyphs, (MsdfGlyph[])asciiGlyphs, null, 96.0f, 8.0f);
        }
        float fontSize = 96.0f;
        float distanceRange = 8.0f;
        try (InputStream stream = ((Resource)resource.get()).getInputStream();
             InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);){
            JsonObject root = JsonParser.parseReader((Reader)reader).getAsJsonObject();
            JsonObject atlas = root.getAsJsonObject("atlas");
            float atlasWidth = MsdfIconRenderer.getFloat(atlas, "width", 4096.0f);
            float atlasHeight = MsdfIconRenderer.getFloat(atlas, "height", 4096.0f);
            fontSize = MsdfIconRenderer.getFloat(atlas, "size", 96.0f);
            distanceRange = Math.max(1.0f, MsdfIconRenderer.getFloat(atlas, "distanceRange", 8.0f));
            boolean originBottom = atlas.has("yOrigin") && "bottom".equalsIgnoreCase(atlas.get("yOrigin").getAsString());
            for (JsonElement element : root.getAsJsonArray("glyphs")) {
                MsdfGlyph msdfGlyph;
                JsonObject glyph = element.getAsJsonObject();
                if (!glyph.has("unicode")) continue;
                int unicode = glyph.get("unicode").getAsInt();
                if (glyph.has("atlasBounds") && glyph.has("planeBounds")) {
                    JsonObject atlasBounds = glyph.getAsJsonObject("atlasBounds");
                    JsonObject planeBounds = glyph.getAsJsonObject("planeBounds");
                    float left = MsdfIconRenderer.getFloat(atlasBounds, "left", 0.0f);
                    float bottom = MsdfIconRenderer.getFloat(atlasBounds, "bottom", 0.0f);
                    float right = MsdfIconRenderer.getFloat(atlasBounds, "right", 0.0f);
                    float top = MsdfIconRenderer.getFloat(atlasBounds, "top", 0.0f);
                    float textureY = originBottom ? atlasHeight - top : bottom;
                    float planeLeft = MsdfIconRenderer.getFloat(planeBounds, "left", 0.0f);
                    float planeBottom = MsdfIconRenderer.getFloat(planeBounds, "bottom", 0.0f);
                    float planeRight = MsdfIconRenderer.getFloat(planeBounds, "right", 0.0f);
                    float planeTop = MsdfIconRenderer.getFloat(planeBounds, "top", 0.0f);
                    float ascender = 0.95f;
                    msdfGlyph = new MsdfGlyph(planeLeft * fontSize, (ascender - planeTop) * fontSize, (planeRight - planeLeft) * fontSize, (planeTop - planeBottom) * fontSize, MsdfIconRenderer.getFloat(glyph, "advance", 1.0f) * fontSize, left / atlasWidth, textureY / atlasHeight, right / atlasWidth, (textureY + top - bottom) / atlasHeight);
                } else {
                    msdfGlyph = new MsdfGlyph(0.0f, 0.0f, 0.0f, 0.0f, MsdfIconRenderer.getFloat(glyph, "advance", 1.0f) * fontSize, 0.0f, 0.0f, 0.0f, 0.0f);
                }
                glyphs.put(unicode, msdfGlyph);
                if (unicode < 0 || unicode >= asciiGlyphs.length) continue;
                asciiGlyphs[unicode] = msdfGlyph;
            }
        }
        catch (Exception ignored) {
            glyphs.clear();
            Arrays.fill(asciiGlyphs, null);
        }
        return new Atlas(font.path(), glyphs, (MsdfGlyph[])asciiGlyphs, null, fontSize, distanceRange);
    }

    private TextureSetup textureSetup(FontType font, Atlas atlas) {
        if (atlas.textureSetup() != null) {
            return atlas.textureSetup();
        }
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getTextureManager() == null) {
            return null;
        }
        Identifier textureId = Identifier.of((String)"cataclysm", (String)("ui/msdf/" + font.path() + ".png"));
        AbstractTexture texture = minecraft.getTextureManager().getTexture(textureId);
        if (texture == null || texture.getGlTextureView() == null) {
            return null;
        }
        TextureSetup setup = TextureSetup.of((GpuTextureView)texture.getGlTextureView(), (GpuSampler)RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
        this.atlases.put(font.fontName(), atlas.withTextureSetup(setup));
        return setup;
    }

    private static float getFloat(JsonObject object, String key, float fallback) {
        return object != null && object.has(key) ? object.get(key).getAsFloat() : fallback;
    }

    private static int normalizeColor(int color) {
        return color;
    }

    private static int effectiveAlpha(int color) {
        return color >>> 24 & 0xFF;
    }

    private static int maxAlpha(int ... colors) {
        int alpha = 0;
        for (int color : colors) {
            alpha = Math.max(alpha, MsdfIconRenderer.effectiveAlpha(color));
        }
        return alpha;
    }

    private static MsdfGlyph glyph(Atlas atlas, int codePoint) {
        if (codePoint >= 0 && codePoint < atlas.asciiGlyphs().length) {
            return atlas.asciiGlyphs()[codePoint];
        }
        return atlas.glyphs().get(codePoint);
    }

    private static float normalizeSize(float size) {
        return Math.max(1.0f, Math.min(512.0f, (float)Math.round(size * 4.0f) / 4.0f));
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    @Override
    public void close() {
        this.atlases.clear();
        this.frameBatches.clear();
        this.widthCache.clear();
        this.activeGraphics = null;
    }

    static {
        MSDF_ICON_VERTEX_FORMAT = VertexFormat.builder().add("Position", VertexFormatElement.POSITION).add("UV0", VertexFormatElement.UV0).add("Color", VertexFormatElement.COLOR).add("LineWidth", VertexFormatElement.LINE_WIDTH).build();
        MSDF_ICON_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(MsdfIconRenderer.id("pipeline/msdf_icon")).withVertexShader(MsdfIconRenderer.id("ui/msdf_icon/msdf_icon")).withFragmentShader(MsdfIconRenderer.id("ui/msdf_icon/msdf_icon")).withVertexFormat(MSDF_ICON_VERTEX_FORMAT, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler("Sampler0").withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).build();
    }

    private record Atlas(String path, Map<Integer, MsdfGlyph> glyphs, MsdfGlyph[] asciiGlyphs, TextureSetup textureSetup, float fontSize, float distanceRange) {
        private boolean ready() {
            return !this.glyphs.isEmpty();
        }

        private Atlas withTextureSetup(TextureSetup setup) {
            return new Atlas(this.path, this.glyphs, this.asciiGlyphs, setup, this.fontSize, this.distanceRange);
        }
    }

    private record FrameBatchKey(GuiRenderState state, int layerSerial, PoseKey pose, ScreenRect scissorArea, TextureSetup textureSetup) {
    }

    private record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
        static PoseKey of(Matrix3x2f matrix) {
            return new PoseKey(matrix.m00(), matrix.m01(), matrix.m10(), matrix.m11(), matrix.m20(), matrix.m21());
        }
    }

    private record WidthKey(String fontName, String text, float size) {
    }
}

