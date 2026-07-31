package polaris.utils.render.world.targetesp;

import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import polaris.utils.render.WorldVertex;

final class TargetEspQuadRenderer {
    private TargetEspQuadRenderer() {
    }

    static void billboard(MatrixStack stack, VertexConsumerProvider.Immediate provider, Identifier texture, float y, float scale, float rotation, int c1, int c2, int c3, int c4) {
        VertexConsumer consumer = provider.getBuffer(RenderLayers.entityTranslucent((Identifier)texture));
        Quaternionf cameraRotation = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
        stack.push();
        stack.translate(0.0f, y, 0.0f);
        stack.multiply((Quaternionfc)cameraRotation);
        if (rotation != 0.0f) {
            stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(rotation));
        }
        stack.scale(scale, scale, 1.0f);
        MatrixStack.Entry pose = stack.peek();
        WorldVertex.textured(consumer, pose, -1.0f, -1.0f, 0.0f, 0.0f, 0.0f, c1);
        WorldVertex.textured(consumer, pose, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, c2);
        WorldVertex.textured(consumer, pose, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, c3);
        WorldVertex.textured(consumer, pose, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, c4);
        stack.pop();
    }

    static void end(VertexConsumerProvider.Immediate provider, Identifier texture) {
        provider.draw(RenderLayers.entityTranslucent((Identifier)texture));
    }
}

