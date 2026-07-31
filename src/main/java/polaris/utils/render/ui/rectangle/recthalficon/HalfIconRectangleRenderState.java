package polaris.utils.render.ui.rectangle.recthalficon;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.rectangle.recthalficon.BuiltHalfIconRectangle;
import polaris.utils.render.ui.rectangle.recthalficon.HalfIconRectangleRenderer;

final class HalfIconRectangleRenderState
implements SimpleGuiElementRenderState {
    private final Matrix3x2f pose;
    private final TextureSetup textureSetup;
    private final ScreenRect scissorArea;
    private final List<PatternBatch> batches = new ArrayList<PatternBatch>(8);
    private float minX = Float.MAX_VALUE;
    private float minY = Float.MAX_VALUE;
    private float maxX = -3.4028235E38f;
    private float maxY = -3.4028235E38f;

    HalfIconRectangleRenderState(Matrix3x2f pose, TextureSetup textureSetup, ScreenRect scissorArea) {
        this.pose = pose;
        this.textureSetup = textureSetup;
        this.scissorArea = scissorArea;
    }

    void add(BuiltHalfIconRectangle rectangle, List<IconQuad> quads) {
        if (quads.isEmpty()) {
            return;
        }
        this.batches.add(new PatternBatch(rectangle, quads));
        this.minX = Math.min(this.minX, rectangle.x());
        this.minY = Math.min(this.minY, rectangle.y());
        this.maxX = Math.max(this.maxX, rectangle.x() + rectangle.width());
        this.maxY = Math.max(this.maxY, rectangle.y() + rectangle.height());
    }

    boolean empty() {
        return this.batches.isEmpty();
    }

    public void setupVertices(VertexConsumer consumer) {
        for (PatternBatch batch : this.batches) {
            int batchIndex = HalfIconRectangleRenderer.getInstance().reserve(batch.rectangle());
            if (batchIndex < 0) continue;
            for (IconQuad quad : batch.quads()) {
                this.vertex(consumer, quad.x0(), quad.y0(), quad.u0(), quad.v0(), quad.color(), batchIndex);
                this.vertex(consumer, quad.x1(), quad.y1(), quad.u1(), quad.v1(), quad.color(), batchIndex);
                this.vertex(consumer, quad.x2(), quad.y2(), quad.u2(), quad.v2(), quad.color(), batchIndex);
                this.vertex(consumer, quad.x3(), quad.y3(), quad.u3(), quad.v3(), quad.color(), batchIndex);
            }
        }
    }

    private void vertex(VertexConsumer consumer, float x, float y, float u, float v, int color, int batchIndex) {
        consumer.vertex((Matrix3x2fc)this.pose, x, y).texture(u, v).color(color).lineWidth((float)(batchIndex + 1));
    }

    public RenderPipeline comp_4055() {
        return HalfIconRectangleRenderer.HALF_ICON_RECTANGLE_PIPELINE;
    }

    public TextureSetup comp_4056() {
        return this.textureSetup;
    }

    public ScreenRect comp_4069() {
        return this.scissorArea;
    }

    public ScreenRect comp_4274() {
        if (this.batches.isEmpty()) {
            return new ScreenRect(0, 0, 1, 1);
        }
        return new ScreenRect((int)Math.floor(this.minX), (int)Math.floor(this.minY), Math.max(1, (int)Math.ceil(this.maxX - this.minX)), Math.max(1, (int)Math.ceil(this.maxY - this.minY))).transformEachVertex((Matrix3x2fc)this.pose);
    }

    private record PatternBatch(BuiltHalfIconRectangle rectangle, List<IconQuad> quads) {
    }

    record IconQuad(float x0, float y0, float u0, float v0, float x1, float y1, float u1, float v1, float x2, float y2, float u2, float v2, float x3, float y3, float u3, float v3, int color) {
    }
}

