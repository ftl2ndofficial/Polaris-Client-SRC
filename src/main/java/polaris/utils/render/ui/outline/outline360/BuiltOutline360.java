package polaris.utils.render.ui.outline.outline360;

import java.util.List;
import net.minecraft.client.gui.DrawContext;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.outline.outline360.Outline360Range;
import polaris.utils.render.ui.outline.outline360.Outline360Renderer;

public record BuiltOutline360(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int defaultColor, float smoothness, float blendDegrees, float angleOffsetDegrees, List<Outline360Range> ranges) {
    public static final float DEFAULT_SMOOTHNESS = 1.0f;
    public static final float DEFAULT_BLEND_DEGREES = 14.0f;
    public static final int DEFAULT_COLOR = ColorUtil.rgba(48, 48, 48, 255);

    public BuiltOutline360 {
        ranges = ranges == null ? List.of() : List.copyOf(ranges);
    }

    public BuiltOutline360(float x, float y, float width, float height, float radius, float thickness, int defaultColor, List<Outline360Range> ranges) {
        this(x, y, width, height, radius, radius, radius, radius, thickness, defaultColor, 1.0f, 14.0f, 0.0f, ranges);
    }

    public BuiltOutline360(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int defaultColor, List<Outline360Range> ranges) {
        this(x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft, thickness, defaultColor, 1.0f, 14.0f, 0.0f, ranges);
    }

    public BuiltOutline360 withSmoothness(float smoothness) {
        return new BuiltOutline360(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.defaultColor, smoothness, this.blendDegrees, this.angleOffsetDegrees, this.ranges);
    }

    public BuiltOutline360 withBlendDegrees(float blendDegrees) {
        return new BuiltOutline360(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.defaultColor, this.smoothness, blendDegrees, this.angleOffsetDegrees, this.ranges);
    }

    public BuiltOutline360 withAngleOffset(float angleOffsetDegrees) {
        return new BuiltOutline360(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.defaultColor, this.smoothness, this.blendDegrees, angleOffsetDegrees, this.ranges);
    }

    public void render(DrawContext graphics) {
        Outline360Renderer.getInstance().draw(graphics, this);
    }

    public boolean visible() {
        return this.width > 0.0f && this.height > 0.0f && this.thickness > 0.0f && this.defaultColor >>> 24 != 0;
    }
}

