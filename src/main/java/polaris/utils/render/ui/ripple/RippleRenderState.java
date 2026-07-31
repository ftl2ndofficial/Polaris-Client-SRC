package polaris.utils.render.ui.ripple;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import polaris.utils.render.ui.ripple.BuiltRipple;
import polaris.utils.render.ui.ripple.RippleRenderer;

public final class RippleRenderState
implements SimpleGuiElementRenderState {
    private final Matrix3x2f pose;
    private final BuiltRipple ripple;
    private final ScreenRect scissorArea;

    public RippleRenderState(Matrix3x2f pose, BuiltRipple ripple, ScreenRect scissorArea) {
        this.pose = pose;
        this.ripple = ripple;
        this.scissorArea = scissorArea;
    }

    public void setupVertices(VertexConsumer consumer) {
        if (!RippleRenderer.getInstance().reserve(this.ripple)) {
            return;
        }
        consumer.vertex((Matrix3x2fc)this.pose, this.ripple.x(), this.ripple.y()).texture(0.0f, 0.0f);
        consumer.vertex((Matrix3x2fc)this.pose, this.ripple.x(), this.ripple.y() + this.ripple.height()).texture(0.0f, 1.0f);
        consumer.vertex((Matrix3x2fc)this.pose, this.ripple.x() + this.ripple.width(), this.ripple.y() + this.ripple.height()).texture(1.0f, 1.0f);
        consumer.vertex((Matrix3x2fc)this.pose, this.ripple.x() + this.ripple.width(), this.ripple.y()).texture(1.0f, 0.0f);
    }

    public RenderPipeline comp_4055() {
        return RippleRenderer.RIPPLE_PIPELINE;
    }

    public TextureSetup comp_4056() {
        return TextureSetup.empty();
    }

    public ScreenRect comp_4069() {
        return this.scissorArea;
    }

    public ScreenRect comp_4274() {
        return new ScreenRect(Math.round(this.ripple.x()), Math.round(this.ripple.y()), Math.round(this.ripple.width()), Math.round(this.ripple.height())).transformEachVertex((Matrix3x2fc)this.pose);
    }
}

