package polaris.utils.render.ui;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleResourceReloader;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.entry.RegistryEntry;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.arc.ArcOutlineRenderer;
import polaris.utils.render.ui.arc.ArcRenderer;
import polaris.utils.render.ui.arc.BuiltArc;
import polaris.utils.render.ui.arc.BuiltArcOutline;
import polaris.utils.render.ui.blur.BlurBuilder;
import polaris.utils.render.ui.blur.BlurFramebuffer;
import polaris.utils.render.ui.blur.BuiltBlur;
import polaris.utils.render.ui.effecticon.BuiltEffectIcon;
import polaris.utils.render.ui.effecticon.EffectIconRenderer;
import polaris.utils.render.ui.font.BuiltText;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.render.ui.font.TextRenderer;
import polaris.utils.render.ui.glass.BuiltGlass;
import polaris.utils.render.ui.glass.GlassRenderer;
import polaris.utils.render.ui.image.BuiltImage;
import polaris.utils.render.ui.image.ImageRenderer;
import polaris.utils.render.ui.msdf.MsdfIconRenderer;
import polaris.utils.render.ui.outline.outline360.BuiltOutline360;
import polaris.utils.render.ui.outline.outline360.Outline360Range;
import polaris.utils.render.ui.outline.outline360.Outline360Renderer;
import polaris.utils.render.ui.outline.outlinedefault.BuiltOutline;
import polaris.utils.render.ui.outline.outlinedefault.DefaultOutlineRenderer;
import polaris.utils.render.ui.outline.outlineglass.BuiltGlassOutline;
import polaris.utils.render.ui.outline.outlineglass.GlassOutlineRenderer;
import polaris.utils.render.ui.rectangle.rectdefault.BuiltRectangle;
import polaris.utils.render.ui.rectangle.rectdefault.DefaultRectangleRenderer;
import polaris.utils.render.ui.rectangle.recthalficon.BuiltHalfIconRectangle;
import polaris.utils.render.ui.rectangle.recthalficon.HalfIconRectangleRenderer;
import polaris.utils.render.ui.rectangle.recthalftone.BuiltHalftoneRectangle;
import polaris.utils.render.ui.rectangle.recthalftone.HalftoneRectangleRenderer;
import polaris.utils.render.ui.ripple.BuiltRipple;
import polaris.utils.render.ui.ripple.RippleRenderer;
import polaris.utils.render.ui.shine.BuiltShine;
import polaris.utils.render.ui.shine.ShineRenderer;
import polaris.utils.render.ui.zippy.BuiltZippy;
import polaris.utils.render.ui.zippy.ZippyRenderer;

public final class Render2D {
    private static final PointProjector IDENTITY_PROJECTOR = ProjectedPoint::new;
    private static final Deque<Matrix4f> PROJECTION_OVERRIDES = new ArrayDeque<Matrix4f>();
    private static final Deque<PointProjector> POINT_PROJECTORS = new ArrayDeque<PointProjector>();
    private static boolean reloadListenerRegistered;

    private Render2D() {
    }

    public static void init() {
        Render2D.registerReloadListener();
    }

    private static void registerReloadListener() {
        if (reloadListenerRegistered) {
            return;
        }
        Identifier id = Identifier.of((String)"cataclysm", (String)"ui_renderers");
        ResourceLoader.get((ResourceType)ResourceType.CLIENT_RESOURCES).registerReloader(id, (ResourceReloader)new SimpleResourceReloader<Void>(){

            protected Void prepare(ResourceReloader.Store state) {
                return null;
            }

            protected void apply(Void prepared, ResourceReloader.Store state) {
                Render2D.close();
            }
        });
        reloadListenerRegistered = true;
    }

    public static int getFixedScaledWidth() {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getWindow() == null) {
            return 1;
        }
        return Math.max(1, (int)Math.ceil((float)minecraft.getWindow().getFramebufferWidth() / Render2DCoordinateSpace.designGuiScale()));
    }

    public static int getFixedScaledHeight() {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getWindow() == null) {
            return 1;
        }
        return Math.max(1, (int)Math.ceil((float)minecraft.getWindow().getFramebufferHeight() / Render2DCoordinateSpace.designGuiScale()));
    }

    public static float guiToFixed(float value) {
        float scale = Render2DCoordinateSpace.guiIndependentScale();
        if (Math.abs(scale) <= 1.0E-4f) {
            return value;
        }
        return value / scale;
    }

    public static double guiToFixed(double value) {
        float scale = Render2DCoordinateSpace.guiIndependentScale();
        if (Math.abs(scale) <= 1.0E-4f) {
            return value;
        }
        return value / (double)scale;
    }

    public static void withProjection(Matrix4f projection, PointProjector projector, Runnable block) {
        PROJECTION_OVERRIDES.addLast(new Matrix4f((Matrix4fc)projection));
        POINT_PROJECTORS.addLast(projector == null ? IDENTITY_PROJECTOR : projector);
        try {
            block.run();
        }
        finally {
            PROJECTION_OVERRIDES.removeLast();
            POINT_PROJECTORS.removeLast();
        }
    }

    public static PointProjector getCurrentProjector() {
        return POINT_PROJECTORS.peekLast();
    }

    public static boolean hasProjectionOverride() {
        return !PROJECTION_OVERRIDES.isEmpty();
    }

    public static ProjectedRect projectRect(float x, float y, float width, float height) {
        PointProjector projector = Render2D.getCurrentProjector();
        if (projector == null) {
            return new ProjectedRect(x, y, width, height);
        }
        ProjectedPoint[] points = new ProjectedPoint[]{projector.project(x, y), projector.project(x + width, y), projector.project(x + width, y + height), projector.project(x, y + height)};
        float minX = Float.POSITIVE_INFINITY;
        float minY = Float.POSITIVE_INFINITY;
        float maxX = Float.NEGATIVE_INFINITY;
        float maxY = Float.NEGATIVE_INFINITY;
        boolean hasPoint = false;
        for (ProjectedPoint point : points) {
            if (point == null) continue;
            hasPoint = true;
            minX = Math.min(minX, point.x());
            minY = Math.min(minY, point.y());
            maxX = Math.max(maxX, point.x());
            maxY = Math.max(maxY, point.y());
        }
        if (!hasPoint) {
            return null;
        }
        return new ProjectedRect(minX, minY, Math.max(0.0f, maxX - minX), Math.max(0.0f, maxY - minY));
    }

    public static void shine(float x, float y, float width, float height, float radius, float smoothness, float progress, float dirX, float dirY, float bandWidth, float intensity, int color) {
        Render2D.imageBarrier();
        Render2D.shine().enqueue(new BuiltShine(x, y, width, height, radius, smoothness, progress, dirX, dirY, bandWidth, intensity, color));
    }

    public static void beginFrame(DrawContext graphics) {
        Render2D.blur().beginFrame(graphics);
        Render2D.glass().beginFrame(graphics);
        Render2D.glassOutline().beginFrame(graphics);
        Render2D.rectangle().beginFrame(graphics);
        Render2D.halfIconRectangle().beginFrame(graphics);
        Render2D.halftoneRectangle().beginFrame(graphics);
        Render2D.zippy().beginFrame(graphics);
        Render2D.arc().beginFrame(graphics);
        Render2D.arcOutline().beginFrame(graphics);
        Render2D.outline().beginFrame(graphics);
        Render2D.outline360().beginFrame(graphics);
        Render2D.text().beginFrame(graphics);
        Render2D.msdfIcon().beginFrame(graphics);
        Render2D.image().beginFrame(graphics);
        Render2D.effectIcon().beginFrame(graphics);
        Render2D.ripple().beginFrame(graphics);
        Render2D.shine().beginFrame(graphics);
    }

    public static void flush() {
        Render2D.blur().flush();
        Render2D.glass().flush();
        Render2D.glassOutline().flush();
        Render2D.rectangle().flush();
        Render2D.halfIconRectangle().flush();
        Render2D.halftoneRectangle().flush();
        Render2D.zippy().flush();
        Render2D.arc().flush();
        Render2D.arcOutline().flush();
        Render2D.outline().flush();
        Render2D.outline360().flush();
        Render2D.text().flush();
        Render2D.msdfIcon().flush();
        Render2D.image().flush();
        Render2D.effectIcon().flush();
        Render2D.ripple().flush();
        Render2D.shine().flush();
    }

    public static void blur(float x, float y, float width, float height, float radius) {
        Render2D.blur(x, y, width, height, radius, 16.0f, 1.0f, ColorUtil.WHITE);
    }

    public static void blur(float x, float y, float width, float height, float radius, float blurRadius) {
        Render2D.blur(x, y, width, height, radius, blurRadius, 1.0f, ColorUtil.WHITE);
    }

    public static void blur(float x, float y, float width, float height, float radius, float blurRadius, float smoothness, int color) {
        Render2D.imageBarrier();
        Render2D.blur().enqueue(new BuiltBlur(x, y, width, height, radius, smoothness, blurRadius).withColor(color));
    }

    public static void blur(float x, float y, float width, float height, float radius, float blurRadius, float smoothness, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
        Render2D.imageBarrier();
        Render2D.blur().enqueue(new BuiltBlur(x, y, width, height, radius, smoothness, blurRadius).withColors(colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft));
    }

    public static void blur(DrawContext graphics, float x, float y, float width, float height, float radius, float blurRadius) {
        Render2D.beginFrame(graphics);
        Render2D.blur(x, y, width, height, radius, blurRadius);
        Render2D.flush();
    }

    public static void blur(BuiltBlur blur) {
        Render2D.imageBarrier();
        Render2D.blur().enqueue(blur);
    }

    public static BlurBuilder blurBuilder() {
        return new BlurBuilder();
    }

    public static void glass(float x, float y, float width, float height, float[] radius, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        Render2D.imageBarrier();
        Render2D.glass().enqueue(new BuiltGlass(x, y, width, height, radius, color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, z));
    }

    public static void glass(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        Render2D.imageBarrier();
        Render2D.glass().enqueue(new BuiltGlass(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, z));
    }

    public static void glass(float x, float y, float width, float height, float radius, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        Render2D.imageBarrier();
        Render2D.glass().enqueue(new BuiltGlass(x, y, width, height, radius, radius, radius, radius, color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, z));
    }

    public static void glass(BuiltGlass glass) {
        Render2D.imageBarrier();
        Render2D.glass().enqueue(glass);
    }

    public static void liquidGlass(float x, float y, float width, float height, float squirt, float power, float radius, int color) {
        Render2D.glass(x, y, width, height, radius * squirt / 2.0f, radius * squirt / 2.0f, radius * squirt / 2.0f, radius * squirt / 2.0f, color, (float)(color >>> 24 & 0xFF) / 255.0f, height == 240.0f ? 100.0f : 50.0f, color | 0xFF000000, 1.0f, true, 0.0f, power, squirt, 0.0f);
    }

    public static void glassOutline(float x, float y, float width, float height, float[] radius, float thickness, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        Render2D.imageBarrier();
        Render2D.glassOutline().enqueue(new BuiltGlassOutline(x, y, width, height, radius, thickness, color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, z));
    }

    public static void glassOutline(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        Render2D.imageBarrier();
        Render2D.glassOutline().enqueue(new BuiltGlassOutline(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, 1.0f, z));
    }

    public static void glassOutline(float x, float y, float width, float height, float radius, float thickness, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        Render2D.imageBarrier();
        Render2D.glassOutline().enqueue(new BuiltGlassOutline(x, y, width, height, radius, radius, radius, radius, thickness, color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, 1.0f, z));
    }

    public static void glassOutline(BuiltGlassOutline outline) {
        Render2D.imageBarrier();
        Render2D.glassOutline().enqueue(outline);
    }

    public static void liquidGlassOutline(float x, float y, float width, float height, float squirt, float power, float radius, float thickness, int color) {
        Render2D.glassOutline(x, y, width, height, radius * squirt / 2.0f, radius * squirt / 2.0f, radius * squirt / 2.0f, radius * squirt / 2.0f, thickness, color, (float)(color >>> 24 & 0xFF) / 255.0f, height == 240.0f ? 100.0f : 50.0f, color | 0xFF000000, 1.0f, true, 0.0f, power, squirt, 0.0f);
    }

    public static void rect(float x, float y, float width, float height, int color) {
        Render2D.rect(x, y, width, height, 0.0f, color);
    }

    public static void rect(float x, float y, float width, float height, float radius, int color) {
        Render2D.imageBarrier();
        Render2D.rectangle().enqueue(new BuiltRectangle(x, y, width, height, radius, color));
    }

    public static void rect(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color) {
        Render2D.imageBarrier();
        Render2D.rectangle().enqueue(new BuiltRectangle(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, color));
    }

    public static void rect(float x, float y, float width, float height, float radius, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
        Render2D.rect(x, y, width, height, radius, radius, radius, radius, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft);
    }

    public static void rect(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
        Render2D.imageBarrier();
        Render2D.rectangle().enqueue(new BuiltRectangle(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, 1.0f));
    }

    public static void rect(DrawContext graphics, float x, float y, float width, float height, float radius, int color) {
        Render2D.beginFrame(graphics);
        Render2D.rect(x, y, width, height, radius, color);
        Render2D.flush();
    }

    public static void rect(BuiltRectangle rectangle) {
        Render2D.rectangle().enqueue(rectangle);
    }

    public static void arc(float x, float y, float size, float thickness, float degree, float rotation, int color) {
        Render2D.imageBarrier();
        Render2D.arc().enqueue(new BuiltArc(x, y, size, thickness, degree, rotation, color));
    }

    public static void arc(float x, float y, float size, float thickness, float degree, float rotation, int ... colors) {
        Render2D.imageBarrier();
        Render2D.arc().enqueue(new BuiltArc(x, y, size, thickness, degree, rotation, colors));
    }

    public static void arc(BuiltArc arc) {
        Render2D.imageBarrier();
        Render2D.arc().enqueue(arc);
    }

    public static void arcOutline(float x, float y, float size, float arcThickness, float degree, float rotation, float outlineThickness, int fillColor, int outlineColor) {
        Render2D.imageBarrier();
        Render2D.arcOutline().enqueue(new BuiltArcOutline(x, y, size, arcThickness, degree, rotation, outlineThickness, fillColor, outlineColor));
    }

    public static void arcOutline(BuiltArcOutline outline) {
        Render2D.imageBarrier();
        Render2D.arcOutline().enqueue(outline);
    }

    public static void halftoneRect(float x, float y, float width, float height, float radius, int color, int dotColor, float dotSize, float dotSpacing) {
        Render2D.imageBarrier();
        Render2D.halftoneRectangle().enqueue(new BuiltHalftoneRectangle(x, y, width, height, radius, color, dotColor, dotSize, dotSpacing));
    }

    public static void halftoneRect(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, int dotColor, float dotSize, float dotSpacing) {
        Render2D.imageBarrier();
        Render2D.halftoneRectangle().enqueue(new BuiltHalftoneRectangle(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, color, dotColor, dotSize, dotSpacing));
    }

    public static void halftoneRect(float x, float y, float width, float height, float radius, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, int dotColor, float dotSize, float dotSpacing) {
        Render2D.halftoneRect(x, y, width, height, radius, radius, radius, radius, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, dotColor, dotSize, dotSpacing);
    }

    public static void halftoneRect(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, int dotColor, float dotSize, float dotSpacing) {
        Render2D.imageBarrier();
        Render2D.halftoneRectangle().enqueue(new BuiltHalftoneRectangle(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, 1.0f, dotColor, dotSize, dotSpacing));
    }

    public static void halftoneRect(BuiltHalftoneRectangle rectangle) {
        Render2D.imageBarrier();
        Render2D.halftoneRectangle().enqueue(rectangle);
    }

    public static void halfIconRect(float x, float y, float width, float height, float radius, int color, int iconColor, String fontName, String icon, float iconSize, float spacingX, float spacingY, float rotationMaxDegrees) {
        Render2D.halfIconRect(new BuiltHalfIconRectangle(x, y, width, height, radius, color, fontName, icon, iconSize, iconColor, spacingX, spacingY, rotationMaxDegrees));
    }

    public static void halfIconRect(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, int iconColor, String fontName, String icon, float iconSize, float spacingX, float spacingY, float paddingX, float paddingY, float jitterX, float jitterY, float rotationMaxDegrees, long seed) {
        Render2D.halfIconRect(new BuiltHalfIconRectangle(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, color, color, color, color, 1.0f, fontName, icon, iconSize, iconColor, spacingX, spacingY, paddingX, paddingY, jitterX, jitterY, rotationMaxDegrees, seed));
    }

    public static void halfIconRect(BuiltHalfIconRectangle rectangle) {
        Render2D.imageBarrier();
        if (rectangle != null && rectangle.backgroundVisible()) {
            Render2D.rect(rectangle.x(), rectangle.y(), rectangle.width(), rectangle.height(), rectangle.radiusTopLeft(), rectangle.radiusTopRight(), rectangle.radiusBottomRight(), rectangle.radiusBottomLeft(), rectangle.colorTopLeft(), rectangle.colorTopRight(), rectangle.colorBottomRight(), rectangle.colorBottomLeft());
        }
        if (rectangle != null && rectangle.iconsVisible()) {
            Render2D.halfIconRectangle().enqueue(rectangle);
        }
    }

    public static void zippy(float x, float y, float width, float height, float radius, int color) {
        Render2D.imageBarrier();
        Render2D.zippy().enqueue(new BuiltZippy(x, y, width, height, radius, color));
    }

    public static void zippy(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color) {
        Render2D.imageBarrier();
        Render2D.zippy().enqueue(new BuiltZippy(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, color));
    }

    public static void zippy(BuiltZippy zippy) {
        Render2D.imageBarrier();
        Render2D.zippy().enqueue(zippy);
    }

    public static void rectHalftone(float x, float y, float width, float height, float radius, int color, int dotColor, float dotSize, float dotSpacing) {
        Render2D.halftoneRect(x, y, width, height, radius, color, dotColor, dotSize, dotSpacing);
    }

    public static void outline(float x, float y, float width, float height, float radius, float thickness, int color) {
        Render2D.imageBarrier();
        Render2D.outline().enqueue(new BuiltOutline(x, y, width, height, radius, thickness, color));
    }

    public static void outline(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int color) {
        Render2D.imageBarrier();
        Render2D.outline().enqueue(new BuiltOutline(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, color));
    }

    public static void outline(float x, float y, float width, float height, float radius, float thickness, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
        Render2D.outline(x, y, width, height, radius, radius, radius, radius, thickness, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft);
    }

    public static void outline(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
        Render2D.imageBarrier();
        Render2D.outline().enqueue(new BuiltOutline(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, 1.0f));
    }

    public static void outline(DrawContext graphics, float x, float y, float width, float height, float radius, float thickness, int color) {
        Render2D.beginFrame(graphics);
        Render2D.outline(x, y, width, height, radius, thickness, color);
        Render2D.flush();
    }

    public static void outline(BuiltOutline outline) {
        Render2D.imageBarrier();
        Render2D.outline().enqueue(outline);
    }

    public static Outline360Range outline360Range(float startDegrees, float endDegrees, int color) {
        return Outline360Range.of(startDegrees, endDegrees, color);
    }

    public static void outline360(float x, float y, float width, float height, float radius, float thickness, int defaultColor, Outline360Range ... ranges) {
        Render2D.imageBarrier();
        Render2D.outline360(x, y, width, height, radius, thickness, defaultColor, Arrays.asList(ranges));
    }

    public static void outline360(float x, float y, float width, float height, float radius, float thickness, int defaultColor, List<Outline360Range> ranges) {
        Render2D.imageBarrier();
        Render2D.outline360().enqueue(new BuiltOutline360(x, y, width, height, radius, thickness, defaultColor, ranges));
    }

    public static void outline360(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int defaultColor, Outline360Range ... ranges) {
        Render2D.imageBarrier();
        Render2D.outline360(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, defaultColor, Arrays.asList(ranges));
    }

    public static void outline360(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int defaultColor, List<Outline360Range> ranges) {
        Render2D.imageBarrier();
        Render2D.outline360().enqueue(new BuiltOutline360(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, defaultColor, ranges));
    }

    public static void outline360(BuiltOutline360 outline) {
        Render2D.imageBarrier();
        Render2D.outline360().enqueue(outline);
    }

    public static void text(String nameFont, String text, float x, float y, float size, int color) {
        Render2D.imageBarrier();
        Render2D.text().enqueue(new BuiltText(nameFont, text, x, y, size, color));
    }

    public static void text(FontType font, String text, float x, float y, float size, int color) {
        if (Render2D.canUseMsdf(font, text)) {
            Render2D.imageBarrier();
            Render2D.msdfIcon().draw(font, text, x, y, size, color);
            return;
        }
        Render2D.text(Render2D.fontName(font), text, x, y, size, color);
        if (font == FontType.BOLD) {
            Render2D.text(Render2D.fontName(font), text, x + Render2D.boldOffset(size), y, size, color);
        }
    }

    public static void textFade(String nameFont, String text, float x, float y, float size, int color, float fadeLeftX, float fadeRightX, float fadeWidth, boolean fadeLeft, boolean fadeRight) {
        Render2D.imageBarrier();
        Render2D.text().enqueue(new BuiltText(nameFont, text, x, y, size, color).withHorizontalFade(fadeLeftX, fadeRightX, fadeWidth, fadeLeft, fadeRight));
    }

    public static void textFade(FontType font, String text, float x, float y, float size, int color, float fadeLeftX, float fadeRightX, float fadeWidth, boolean fadeLeft, boolean fadeRight) {
        if (Render2D.canUseMsdf(font, text)) {
            Render2D.imageBarrier();
            Render2D.msdfIcon().draw(font, text, x, y, size, color, color, color, color, 0.0f, x, y, fadeLeft, fadeRight, fadeLeftX, fadeRightX, fadeWidth, fadeLeft ? 1.0f : 0.0f, fadeRight ? 1.0f : 0.0f);
            return;
        }
        Render2D.textFade(Render2D.fontName(font), text, x, y, size, color, fadeLeftX, fadeRightX, fadeWidth, fadeLeft, fadeRight);
        if (font == FontType.BOLD) {
            Render2D.textFade(Render2D.fontName(font), text, x + Render2D.boldOffset(size), y, size, color, fadeLeftX, fadeRightX, fadeWidth, fadeLeft, fadeRight);
        }
    }

    public static void textFade(String nameFont, String text, float x, float y, float size, int color, float fadeLeftX, float fadeRightX, float fadeWidth, float fadeLeftStrength, float fadeRightStrength) {
        Render2D.imageBarrier();
        Render2D.text().enqueue(new BuiltText(nameFont, text, x, y, size, color).withHorizontalFade(fadeLeftX, fadeRightX, fadeWidth, fadeLeftStrength, fadeRightStrength));
    }

    public static void textFade(FontType font, String text, float x, float y, float size, int color, float fadeLeftX, float fadeRightX, float fadeWidth, float fadeLeftStrength, float fadeRightStrength) {
        if (Render2D.canUseMsdf(font, text)) {
            Render2D.imageBarrier();
            Render2D.msdfIcon().draw(font, text, x, y, size, color, color, color, color, 0.0f, x, y, fadeLeftStrength > 0.001f, fadeRightStrength > 0.001f, fadeLeftX, fadeRightX, fadeWidth, fadeLeftStrength, fadeRightStrength);
            return;
        }
        Render2D.textFade(Render2D.fontName(font), text, x, y, size, color, fadeLeftX, fadeRightX, fadeWidth, fadeLeftStrength, fadeRightStrength);
        if (font == FontType.BOLD) {
            Render2D.textFade(Render2D.fontName(font), text, x + Render2D.boldOffset(size), y, size, color, fadeLeftX, fadeRightX, fadeWidth, fadeLeftStrength, fadeRightStrength);
        }
    }

    public static void text(String nameFont, String text, float x, float y, float size, int color, float rotationDegrees, float rotationOriginX, float rotationOriginY) {
        Render2D.imageBarrier();
        Render2D.text().enqueue(new BuiltText(nameFont, text, x, y, size, color, color, color, color, rotationDegrees, rotationOriginX, rotationOriginY, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public static void text(FontType font, String text, float x, float y, float size, int color, float rotationDegrees, float rotationOriginX, float rotationOriginY) {
        if (Render2D.canUseMsdf(font, text)) {
            Render2D.imageBarrier();
            Render2D.msdfIcon().draw(font, text, x, y, size, color, color, color, color, rotationDegrees, rotationOriginX, rotationOriginY, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        Render2D.text(Render2D.fontName(font), text, x, y, size, color, rotationDegrees, rotationOriginX, rotationOriginY);
        if (font == FontType.BOLD) {
            Render2D.text(Render2D.fontName(font), text, x + Render2D.boldOffset(size), y, size, color, rotationDegrees, rotationOriginX, rotationOriginY);
        }
    }

    public static void text(String nameFont, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
        Render2D.imageBarrier();
        Render2D.text().enqueue(new BuiltText(nameFont, text, x, y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft));
    }

    public static void text(FontType font, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
        if (Render2D.canUseMsdf(font, text)) {
            Render2D.imageBarrier();
            Render2D.msdfIcon().draw(font, text, x, y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, 0.0f, x, y, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        Render2D.text(Render2D.fontName(font), text, x, y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft);
        if (font == FontType.BOLD) {
            Render2D.text(Render2D.fontName(font), text, x + Render2D.boldOffset(size), y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft);
        }
    }

    public static void ripple(float x, float y, float width, float height, float radius, float centerX, float centerY, float progress, int sourceColor, int targetColor) {
        Render2D.ripple(x, y, width, height, radius, 0.5f, centerX, centerY, progress, 25.0f, sourceColor, targetColor);
    }

    public static void ripple(float x, float y, float width, float height, float radius, float smoothness, float centerX, float centerY, float progress, float rippleSmoothness, int sourceColor, int targetColor) {
        Render2D.ripple().enqueue(new BuiltRipple(x, y, width, height, radius, radius, radius, radius, smoothness, centerX, centerY, progress, rippleSmoothness, sourceColor, targetColor, false));
    }

    public static void rippleIcon(float x, float y, float width, float height, float radius, float centerX, float centerY, float progress, int sourceColor, int targetColor) {
        Render2D.ripple().enqueue(new BuiltRipple(x, y, width, height, radius, radius, radius, radius, 0.5f, centerX, centerY, progress, 25.0f, sourceColor, targetColor, true));
    }

    public static void text(String nameFont, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float rotationDegrees, float rotationOriginX, float rotationOriginY) {
        Render2D.imageBarrier();
        Render2D.text().enqueue(new BuiltText(nameFont, text, x, y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, rotationDegrees, rotationOriginX, rotationOriginY, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public static void text(FontType font, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float rotationDegrees, float rotationOriginX, float rotationOriginY) {
        if (Render2D.canUseMsdf(font, text)) {
            Render2D.imageBarrier();
            Render2D.msdfIcon().draw(font, text, x, y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, rotationDegrees, rotationOriginX, rotationOriginY, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        Render2D.text(Render2D.fontName(font), text, x, y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, rotationDegrees, rotationOriginX, rotationOriginY);
        if (font == FontType.BOLD) {
            Render2D.text(Render2D.fontName(font), text, x + Render2D.boldOffset(size), y, size, colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft, rotationDegrees, rotationOriginX, rotationOriginY);
        }
    }

    public static void text(DrawContext graphics, String nameFont, String text, float x, float y, float size, int color) {
        Render2D.beginFrame(graphics);
        Render2D.text(nameFont, text, x, y, size, color);
        Render2D.flush();
    }

    public static void text(DrawContext graphics, FontType font, String text, float x, float y, float size, int color) {
        Render2D.beginFrame(graphics);
        Render2D.text(font, text, x, y, size, color);
        Render2D.flush();
    }

    public static void text(BuiltText text) {
        Render2D.imageBarrier();
        Render2D.text().enqueue(text);
    }

    public static void image(String texture, float x, float y, float size, float radius) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, size, radius));
    }

    public static void image(String texture, float x, float y, float size, float radius, int color) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, size, radius, color));
    }

    public static void image(String texture, float x, float y, float size, float radius, int ... colors) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, size, radius).withColors(colors));
    }

    public static void image(String texture, float x, float y, float width, float height, float radius, int color) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, width, height, radius, color));
    }

    public static void image(String texture, float x, float y, float width, float height, float radius, int ... colors) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, width, height, radius).withColors(colors));
    }

    public static void imageUv(String texture, float x, float y, float width, float height, float radius, float u0, float v0, float u1, float v1, int color) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, width, height, radius, color).withUv(u0, v0, u1, v1));
    }

    public static void imageUv(String texture, float x, float y, float width, float height, float radius, float u0, float v0, float u1, float v1, int ... colors) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, width, height, radius).withUv(u0, v0, u1, v1).withColors(colors));
    }

    public static void imageUvSmooth(String texture, float x, float y, float width, float height, float radius, float smoothness, float u0, float v0, float u1, float v1, int color) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, width, height, radius, color).withSmoothness(Math.max(0.001f, smoothness)).withUv(u0, v0, u1, v1));
    }

    public static void invalidateImageTexture(Identifier id) {
        ImageRenderer.invalidateTexture(id);
    }

    public static void imageUvNearest(String texture, float x, float y, float width, float height, float radius, float smoothness, float u0, float v0, float u1, float v1, int color) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, width, height, radius, color).withSmoothness(smoothness).withNearestFilter().withUv(u0, v0, u1, v1));
    }

    public static void imageUvNearest(String texture, float x, float y, float width, float height, float radius, float smoothness, float u0, float v0, float u1, float v1, int ... colors) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, width, height, radius).withSmoothness(smoothness).withNearestFilter().withUv(u0, v0, u1, v1).withColors(colors));
    }

    public static void image(String texture, float x, float y, float size, float radius, float rotationDegrees, float originX, float originY, int color) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, size, radius, color).withRotation(rotationDegrees, originX, originY));
    }

    public static void image(String texture, float x, float y, float size, float radius, float rotationDegrees, float originX, float originY, int ... colors) {
        Render2D.image().enqueue(new BuiltImage(texture, x, y, size, radius).withColors(colors).withRotation(rotationDegrees, originX, originY));
    }

    public static void effectIcon(RegistryEntry<StatusEffect> effect, float x, float y, float size) {
        Render2D.effectIcon().enqueue(new BuiltEffectIcon(effect, x, y, size));
    }

    public static void effectIcon(RegistryEntry<StatusEffect> effect, float x, float y, float size, int color) {
        Render2D.effectIcon().enqueue(new BuiltEffectIcon(effect, x, y, size, color));
    }

    public static void effectIcon(StatusEffectInstance effect, float x, float y, float size) {
        if (effect != null && effect.shouldShowIcon()) {
            Render2D.effectIcon().enqueue(new BuiltEffectIcon(effect, x, y, size));
        }
    }

    public static void effectIcon(StatusEffectInstance effect, float x, float y, float size, int color) {
        if (effect != null && effect.shouldShowIcon()) {
            Render2D.effectIcon().enqueue(new BuiltEffectIcon(effect, x, y, size, color));
        }
    }

    public static float textWidth(String nameFont, String text, float size) {
        return Render2D.text().width(nameFont, text, size);
    }

    public static float textWidth(FontType font, String text, float size) {
        if (Render2D.canUseMsdf(font, text)) {
            return Render2D.msdfIcon().width(font, text, size);
        }
        return Render2D.textWidth(Render2D.fontName(font), text, size) + (font == FontType.BOLD ? Render2D.boldOffset(size) : 0.0f);
    }

    public static void warmupText(String nameFont, String text, float size) {
        Render2D.text().glyphLayout(nameFont, text, size);
    }

    public static void warmupText(FontType font, String text, float size) {
        if (Render2D.canUseMsdf(font, text)) {
            Render2D.msdfIcon().width(font, text, size);
            return;
        }
        Render2D.warmupText(Render2D.fontName(font), text, size);
    }

    public static void pushScissor(DrawContext graphics, float x, float y, float width, float height) {
        float scissorX = x;
        float scissorY = y;
        float scissorWidth = width;
        float scissorHeight = height;
        if (Render2D.hasProjectionOverride()) {
            ProjectedRect projected = Render2D.projectRect(x, y, width, height);
            if (projected == null) {
                projected = new ProjectedRect(0.0f, 0.0f, 0.0f, 0.0f);
            }
            scissorX = projected.x();
            scissorY = projected.y();
            scissorWidth = projected.width();
            scissorHeight = projected.height();
        }
        int left = Render2DCoordinateSpace.toGuiInt(scissorX);
        int top = Render2DCoordinateSpace.toGuiInt(scissorY);
        int right = Render2DCoordinateSpace.toGuiInt(scissorX + scissorWidth);
        int bottom = Render2DCoordinateSpace.toGuiInt(scissorY + scissorHeight);
        ScissorUtil.push(left, top, right, bottom);
        if (graphics != null) {
            graphics.enableScissor(left, top, right, bottom);
        }
    }

    public static void popScissor(DrawContext graphics) {
        if (graphics != null) {
            graphics.disableScissor();
        }
        ScissorUtil.pop();
    }

    public static void close() {
        BlurFramebuffer.closeInstance();
        GlassRenderer.closeInstance();
        GlassOutlineRenderer.closeInstance();
        DefaultRectangleRenderer.closeInstance();
        HalfIconRectangleRenderer.closeInstance();
        HalftoneRectangleRenderer.closeInstance();
        ZippyRenderer.closeInstance();
        ArcRenderer.closeInstance();
        ArcOutlineRenderer.closeInstance();
        DefaultOutlineRenderer.closeInstance();
        Outline360Renderer.closeInstance();
        TextRenderer.closeInstance();
        MsdfIconRenderer.closeInstance();
        ImageRenderer.closeInstance();
        EffectIconRenderer.closeInstance();
        RippleRenderer.closeInstance();
        ShineRenderer.closeInstance();
    }

    private static BlurFramebuffer blur() {
        return BlurFramebuffer.getInstance();
    }

    private static GlassRenderer glass() {
        return GlassRenderer.getInstance();
    }

    private static GlassOutlineRenderer glassOutline() {
        return GlassOutlineRenderer.getInstance();
    }

    private static DefaultRectangleRenderer rectangle() {
        return DefaultRectangleRenderer.getInstance();
    }

    private static HalfIconRectangleRenderer halfIconRectangle() {
        return HalfIconRectangleRenderer.getInstance();
    }

    private static HalftoneRectangleRenderer halftoneRectangle() {
        return HalftoneRectangleRenderer.getInstance();
    }

    private static ZippyRenderer zippy() {
        return ZippyRenderer.getInstance();
    }

    private static ArcRenderer arc() {
        return ArcRenderer.getInstance();
    }

    private static ArcOutlineRenderer arcOutline() {
        return ArcOutlineRenderer.getInstance();
    }

    private static DefaultOutlineRenderer outline() {
        return DefaultOutlineRenderer.getInstance();
    }

    private static Outline360Renderer outline360() {
        return Outline360Renderer.getInstance();
    }

    private static TextRenderer text() {
        return TextRenderer.getInstance();
    }

    private static MsdfIconRenderer msdfIcon() {
        return MsdfIconRenderer.getInstance();
    }

    private static ImageRenderer image() {
        return ImageRenderer.getInstance();
    }

    private static EffectIconRenderer effectIcon() {
        return EffectIconRenderer.getInstance();
    }

    private static RippleRenderer ripple() {
        return RippleRenderer.getInstance();
    }

    private static ShineRenderer shine() {
        return ShineRenderer.getInstance();
    }

    private static void imageBarrier() {
        ImageRenderer.getInstance().barrier();
        EffectIconRenderer.getInstance().barrier();
    }

    private static String fontName(FontType font) {
        return font == null ? FontType.DEFAULT.fontName() : font.fontName();
    }

    private static boolean canUseMsdf(FontType font, String text) {
        return font != null && font.msdf() && Render2D.msdfIcon().canRender(font, text);
    }

    private static float boldOffset(float size) {
        return Math.max(0.16f, Math.min(0.42f, size * 0.035f));
    }

    @FunctionalInterface
    public static interface PointProjector {
        public ProjectedPoint project(float var1, float var2);
    }

    public record ProjectedRect(float x, float y, float width, float height) {
    }

    public record ProjectedPoint(float x, float y) {
    }
}

