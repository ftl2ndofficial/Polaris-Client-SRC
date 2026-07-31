package polaris.utils.render.ui.blur;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.blur.BlurFramebuffer;
import polaris.utils.render.ui.blur.BuiltBlur;

final class BlurRenderState
implements SimpleGuiElementRenderState {
    private final BuiltBlur blur;
    private final Matrix3x2f pose;
    private final ScreenRect scissorArea;
    private final ScreenRect bounds;

    BlurRenderState(Matrix3x2f pose, BuiltBlur blur, ScreenRect scissorArea) {
        this.blur = blur;
        this.pose = pose;
        this.scissorArea = scissorArea;
        ScreenRect transformedBounds = new ScreenRect(Math.round(blur.x()), Math.round(blur.y()), Math.round(blur.width()), Math.round(blur.height())).transformEachVertex((Matrix3x2fc)this.pose);
        this.bounds = scissorArea == null ? transformedBounds : scissorArea.intersection(transformedBounds);
    }

    public void setupVertices(VertexConsumer consumer) {
        int batchIndex = BlurFramebuffer.getInstance().reserve(this.blur);
        if (batchIndex < 0) {
            return;
        }
        float x0 = this.blur.x();
        float y0 = this.blur.y();
        float x1 = this.blur.x() + this.blur.width();
        float y1 = this.blur.y() + this.blur.height();
        this.vertex(consumer, x0, y0, this.blur.colorTopLeft(), batchIndex);
        this.vertex(consumer, x0, y1, this.blur.colorBottomLeft(), batchIndex);
        this.vertex(consumer, x1, y1, this.blur.colorBottomRight(), batchIndex);
        this.vertex(consumer, x1, y0, this.blur.colorTopRight(), batchIndex);
    }

    private void vertex(VertexConsumer consumer, float x, float y, int color, int batchIndex) {
        consumer.vertex((Matrix3x2fc)this.pose, x, y).color(color).lineWidth((float)(batchIndex + 1));
    }

    public RenderPipeline comp_4055() {
        return BlurFramebuffer.BATCHED_BLUR_PIPELINE;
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

