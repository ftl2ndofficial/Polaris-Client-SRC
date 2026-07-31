package polaris.utils.render.ui.shine;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.shine.BuiltShine;
import polaris.utils.render.ui.shine.ShineRenderer;

public final class ShineRenderState
implements SimpleGuiElementRenderState {
    private final Matrix3x2f pose;
    private final BuiltShine shine;
    private final ScreenRect scissorArea;

    public ShineRenderState(Matrix3x2f pose, BuiltShine shine, ScreenRect scissorArea) {
        this.pose = pose;
        this.shine = shine;
        this.scissorArea = scissorArea;
    }

    public void setupVertices(VertexConsumer consumer) {
        if (!ShineRenderer.getInstance().reserve(this.shine)) {
            return;
        }
        consumer.vertex((Matrix3x2fc)this.pose, this.shine.x(), this.shine.y()).texture(0.0f, 0.0f);
        consumer.vertex((Matrix3x2fc)this.pose, this.shine.x(), this.shine.y() + this.shine.height()).texture(0.0f, 1.0f);
        consumer.vertex((Matrix3x2fc)this.pose, this.shine.x() + this.shine.width(), this.shine.y() + this.shine.height()).texture(1.0f, 1.0f);
        consumer.vertex((Matrix3x2fc)this.pose, this.shine.x() + this.shine.width(), this.shine.y()).texture(1.0f, 0.0f);
    }

    public RenderPipeline comp_4055() {
        return ShineRenderer.SHINE_PIPELINE;
    }

    public TextureSetup comp_4056() {
        return TextureSetup.empty();
    }

    public ScreenRect comp_4069() {
        return this.scissorArea;
    }

    public ScreenRect comp_4274() {
        return new ScreenRect(Math.round(this.shine.x()), Math.round(this.shine.y()), Math.round(this.shine.width()), Math.round(this.shine.height())).transformEachVertex((Matrix3x2fc)this.pose);
    }
}

