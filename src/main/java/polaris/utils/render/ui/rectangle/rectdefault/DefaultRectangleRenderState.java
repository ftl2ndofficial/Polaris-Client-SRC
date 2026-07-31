package polaris.utils.render.ui.rectangle.rectdefault;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.rectangle.rectdefault.BuiltRectangle;
import polaris.utils.render.ui.rectangle.rectdefault.DefaultRectangleRenderer;

final class DefaultRectangleRenderState
implements SimpleGuiElementRenderState {
    private final BuiltRectangle rectangle;
    private final Matrix3x2f pose;
    private final ScreenRect scissorArea;
    private final ScreenRect bounds;

    DefaultRectangleRenderState(Matrix3x2f pose, BuiltRectangle rectangle, ScreenRect scissorArea) {
        this.rectangle = rectangle;
        this.pose = pose;
        this.scissorArea = scissorArea;
        ScreenRect transformedBounds = new ScreenRect(Math.round(rectangle.x()), Math.round(rectangle.y()), Math.round(rectangle.width()), Math.round(rectangle.height())).transformEachVertex((Matrix3x2fc)this.pose);
        this.bounds = scissorArea == null ? transformedBounds : scissorArea.intersection(transformedBounds);
    }

    public void setupVertices(VertexConsumer consumer) {
        if (!DefaultRectangleRenderer.getInstance().reserve(this.rectangle)) {
            return;
        }
        float x0 = this.rectangle.x();
        float y0 = this.rectangle.y();
        float x1 = this.rectangle.x() + this.rectangle.width();
        float y1 = this.rectangle.y() + this.rectangle.height();
        this.vertex(consumer, x0, y0);
        this.vertex(consumer, x0, y1);
        this.vertex(consumer, x1, y1);
        this.vertex(consumer, x1, y0);
    }

    private void vertex(VertexConsumer consumer, float x, float y) {
        consumer.vertex((Matrix3x2fc)this.pose, x, y);
    }

    public RenderPipeline comp_4055() {
        return DefaultRectangleRenderer.RECTANGLE_PIPELINE;
    }

    public TextureSetup comp_4056() {
        return TextureSetup.empty();
    }

    public ScreenRect comp_4069() {
        return this.scissorArea;
    }

    public ScreenRect comp_4274() {
        return this.bounds;
    }
}

