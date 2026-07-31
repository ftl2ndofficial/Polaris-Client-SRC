package polaris.utils.render.ui.outline.outlineglass;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.blur.BlurFramebuffer;
import polaris.utils.render.ui.outline.outlineglass.BuiltGlassOutline;
import polaris.utils.render.ui.outline.outlineglass.GlassOutlineRenderer;

final class GlassOutlineRenderState
implements SimpleGuiElementRenderState {
    private final BuiltGlassOutline outline;
    private final Matrix3x2f pose;
    private final ScreenRect scissorArea;
    private final ScreenRect bounds;

    GlassOutlineRenderState(Matrix3x2f pose, BuiltGlassOutline outline, ScreenRect scissorArea) {
        this.outline = outline;
        this.pose = pose;
        this.scissorArea = scissorArea;
        ScreenRect transformedBounds = new ScreenRect(Math.round(outline.x()), Math.round(outline.y()), Math.round(outline.width()), Math.round(outline.height())).transformEachVertex((Matrix3x2fc)this.pose);
        this.bounds = scissorArea == null ? transformedBounds : scissorArea.intersection(transformedBounds);
    }

    public void setupVertices(VertexConsumer consumer) {
        int batchIndex = GlassOutlineRenderer.getInstance().reserve(this.outline);
        if (batchIndex < 0) {
            return;
        }
        float x0 = this.outline.x();
        float y0 = this.outline.y();
        float x1 = this.outline.x() + this.outline.width();
        float y1 = this.outline.y() + this.outline.height();
        this.vertex(consumer, x0, y0, batchIndex);
        this.vertex(consumer, x0, y1, batchIndex);
        this.vertex(consumer, x1, y1, batchIndex);
        this.vertex(consumer, x1, y0, batchIndex);
    }

    private void vertex(VertexConsumer consumer, float x, float y, int batchIndex) {
        consumer.vertex((Matrix3x2fc)this.pose, x, y).color(this.outline.color()).lineWidth((float)(batchIndex + 1));
    }

    public RenderPipeline comp_4055() {
        return GlassOutlineRenderer.GLASS_OUTLINE_PIPELINE;
    }

    public TextureSetup comp_4056() {
        return BlurFramebuffer.getInstance().textureSetup();
    }

    public ScreenRect comp_4069() {
        return this.scissorArea;
    }

    public ScreenRect comp_4274() {
        return this.bounds;
    }
}

