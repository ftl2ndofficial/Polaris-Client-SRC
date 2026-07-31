package polaris.utils.render.ui.effecticon;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.effecticon.EffectIconQuad;
import polaris.utils.render.ui.effecticon.EffectIconRenderer;
import polaris.utils.render.ui.effecticon.EffectIconTexture;

final class EffectIconRenderState
implements SimpleGuiElementRenderState {
    private final Matrix3x2f pose;
    private final EffectIconTexture texture;
    private final ScreenRect scissorArea;
    private final List<EffectIconQuad> icons = new ArrayList<EffectIconQuad>(16);
    private float minX = Float.MAX_VALUE;
    private float minY = Float.MAX_VALUE;
    private float maxX = -3.4028235E38f;
    private float maxY = -3.4028235E38f;

    EffectIconRenderState(Matrix3x2f pose, EffectIconTexture texture, ScreenRect scissorArea) {
        this.pose = pose;
        this.texture = texture;
        this.scissorArea = scissorArea;
    }

    void add(EffectIconQuad icon) {
        this.icons.add(icon);
        this.minX = Math.min(this.minX, icon.x());
        this.minY = Math.min(this.minY, icon.y());
        this.maxX = Math.max(this.maxX, icon.x() + icon.size());
        this.maxY = Math.max(this.maxY, icon.y() + icon.size());
    }

    public void setupVertices(VertexConsumer consumer) {
        for (EffectIconQuad icon : this.icons) {
            float x0 = icon.x();
            float y0 = icon.y();
            float x1 = icon.x() + icon.size();
            float y1 = icon.y() + icon.size();
            int color = icon.color();
            this.vertex(consumer, x0, y0, icon.u0(), icon.v0(), color);
            this.vertex(consumer, x0, y1, icon.u0(), icon.v1(), color);
            this.vertex(consumer, x1, y1, icon.u1(), icon.v1(), color);
            this.vertex(consumer, x1, y0, icon.u1(), icon.v0(), color);
        }
    }

    private void vertex(VertexConsumer consumer, float x, float y, float u, float v, int color) {
        consumer.vertex((Matrix3x2fc)this.pose, x, y).texture(u, v).color(color);
    }

    public RenderPipeline comp_4055() {
        return EffectIconRenderer.EFFECT_ICON_PIPELINE;
    }

    public TextureSetup comp_4056() {
        return this.texture.setup();
    }

    public ScreenRect comp_4069() {
        return this.scissorArea;
    }

    public ScreenRect comp_4274() {
        if (this.icons.isEmpty()) {
            return new ScreenRect(0, 0, 1, 1);
        }
        int x = (int)Math.floor(this.minX);
        int y = (int)Math.floor(this.minY);
        int width = Math.max(1, (int)Math.ceil(this.maxX - this.minX));
        int height = Math.max(1, (int)Math.ceil(this.maxY - this.minY));
        return new ScreenRect(x, y, width, height).transformEachVertex((Matrix3x2fc)this.pose);
    }
}

