package polaris.utils.render.ui.image;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.image.ImageQuad;
import polaris.utils.render.ui.image.ImageRenderer;
import polaris.utils.render.ui.image.ImageTexture;

final class ImageRenderState
implements SimpleGuiElementRenderState {
    private final Matrix3x2f pose;
    private final ImageTexture texture;
    private final ScreenRect scissorArea;
    private final List<ImageQuad> images = new ArrayList<ImageQuad>(16);
    private float minX = Float.MAX_VALUE;
    private float minY = Float.MAX_VALUE;
    private float maxX = -3.4028235E38f;
    private float maxY = -3.4028235E38f;

    ImageRenderState(Matrix3x2f pose, ImageTexture texture, ScreenRect scissorArea) {
        this.pose = pose;
        this.texture = texture;
        this.scissorArea = scissorArea;
    }

    void add(ImageQuad image) {
        this.images.add(image);
        this.includeBounds(image, image.x(), image.y());
        this.includeBounds(image, image.x(), image.y() + image.height());
        this.includeBounds(image, image.x() + image.width(), image.y() + image.height());
        this.includeBounds(image, image.x() + image.width(), image.y());
    }

    public void setupVertices(VertexConsumer consumer) {
        for (ImageQuad image : this.images) {
            int batchIndex = ImageRenderer.getInstance().reserve(image);
            if (batchIndex < 0) continue;
            float x0 = image.x();
            float y0 = image.y();
            float x1 = image.x() + image.width();
            float y1 = image.y() + image.height();
            this.vertex(consumer, image, x0, y0, 0.0f, 0.0f, image.colorTopLeft(), batchIndex);
            this.vertex(consumer, image, x0, y1, 0.0f, 1.0f, image.colorBottomLeft(), batchIndex);
            this.vertex(consumer, image, x1, y1, 1.0f, 1.0f, image.colorBottomRight(), batchIndex);
            this.vertex(consumer, image, x1, y0, 1.0f, 0.0f, image.colorTopRight(), batchIndex);
        }
    }

    private void vertex(VertexConsumer consumer, ImageQuad image, float x, float y, float u, float v, int color, int batchIndex) {
        consumer.vertex((Matrix3x2fc)this.pose, ImageRenderState.rotateX(image, x, y), ImageRenderState.rotateY(image, x, y)).texture(u, v).color(color).lineWidth((float)(batchIndex + 1));
    }

    private void includeBounds(ImageQuad image, float x, float y) {
        float rotatedX = ImageRenderState.rotateX(image, x, y);
        float rotatedY = ImageRenderState.rotateY(image, x, y);
        this.minX = Math.min(this.minX, rotatedX);
        this.minY = Math.min(this.minY, rotatedY);
        this.maxX = Math.max(this.maxX, rotatedX);
        this.maxY = Math.max(this.maxY, rotatedY);
    }

    private static float rotateX(ImageQuad image, float x, float y) {
        float rotation = image.rotationDegrees();
        if (rotation == 0.0f) {
            return x;
        }
        float dx = x - image.rotationOriginX();
        float dy = y - image.rotationOriginY();
        return image.rotationOriginX() + dx * image.rotationCos() - dy * image.rotationSin();
    }

    private static float rotateY(ImageQuad image, float x, float y) {
        float rotation = image.rotationDegrees();
        if (rotation == 0.0f) {
            return y;
        }
        float dx = x - image.rotationOriginX();
        float dy = y - image.rotationOriginY();
        return image.rotationOriginY() + dx * image.rotationSin() + dy * image.rotationCos();
    }

    public RenderPipeline comp_4055() {
        return ImageRenderer.IMAGE_PIPELINE;
    }

    public TextureSetup comp_4056() {
        return this.texture.setup();
    }

    public ScreenRect comp_4069() {
        return this.scissorArea;
    }

    public ScreenRect comp_4274() {
        if (this.images.isEmpty()) {
            return new ScreenRect(0, 0, 1, 1);
        }
        int x = (int)Math.floor(this.minX);
        int y = (int)Math.floor(this.minY);
        int width = Math.max(1, (int)Math.ceil(this.maxX - this.minX));
        int height = Math.max(1, (int)Math.ceil(this.maxY - this.minY));
        ScreenRect transformedBounds = new ScreenRect(x, y, width, height).transformEachVertex((Matrix3x2fc)this.pose);
        return this.scissorArea == null ? transformedBounds : this.scissorArea.intersection(transformedBounds);
    }
}

