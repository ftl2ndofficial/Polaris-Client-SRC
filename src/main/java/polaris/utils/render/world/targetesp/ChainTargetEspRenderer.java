package polaris.utils.render.world.targetesp;

import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;
import polaris.utils.render.world.targetesp.TargetEspMath;
import polaris.utils.render.world.targetesp.TargetEspRenderContext;

public final class ChainTargetEspRenderer {
    private static final Identifier CHAIN_TEXTURE = Identifier.of((String)"cataclysm", (String)"textures/features/targetesp/chain.png");

    private ChainTargetEspRenderer() {
    }

    public static void render(MatrixStack stack, VertexConsumerProvider.Immediate provider, TargetEspRenderContext context) {
        VertexConsumer consumer = provider.getBuffer(ClientPipelines.CHAIN_ESP.apply(CHAIN_TEXTURE));
        float sizeScale = 1.0f;
        float speedScale = 1.0f;
        float animationTime = ((float)context.target().age + context.partialTicks()) * speedScale;
        float impact = TargetEspMath.easeOutCubic(context.chainImpactProgress());
        float baseRadius = context.target().getWidth() * 1.35f * sizeScale;
        float bandHeight = Math.max(0.9f, context.target().getHeight() * 0.54f * sizeScale);
        float compressedRadius = baseRadius * (1.0f - impact * 0.18f);
        float primaryBandHeight = bandHeight * (1.0f - impact * 0.08f);
        float secondaryBandHeight = bandHeight * 0.8f * (1.0f - impact * 0.12f);
        float roll = MathHelper.sin((double)(animationTime * 0.22f)) * 18.0f;
        float pitch = MathHelper.cos((double)(animationTime * 0.18f)) * 18.0f;
        float spin = animationTime * 5.0f;
        int startColor = ColorUtil.tintForDamage(context.primaryColor(), context.hurtProgress());
        int endColor = ColorUtil.tintForDamage(context.secondaryColor(), context.hurtProgress());
        stack.push();
        stack.translate(0.0f, context.target().getHeight() * 0.52f, 0.0f);
        ChainTargetEspRenderer.renderChainBand(stack, consumer, compressedRadius * 0.9f, primaryBandHeight, roll, pitch, spin, context.alpha(), startColor, endColor, 0.0f, speedScale);
        ChainTargetEspRenderer.renderChainBand(stack, consumer, compressedRadius * 0.98f, secondaryBandHeight, -roll, -pitch, -spin * 0.92f, context.alpha() * 0.92f, endColor, startColor, 0.38f, speedScale);
        stack.pop();
    }

    private static void renderChainBand(MatrixStack stack, VertexConsumer consumer, float radius, float bandHeight, float roll, float pitch, float spin, float alpha, int startColor, int endColor, float uvOffset, float speedScale) {
        stack.push();
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(roll));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(pitch));
        MatrixStack.Entry entry = stack.peek();
        float bottomY = -bandHeight * 0.5f;
        float topY = bandHeight * 0.5f;
        int segments = 64;
        float uvRepeats = 4.0f;
        for (int i = 0; i < segments; ++i) {
            float progress0 = (float)i / (float)segments;
            float progress1 = (float)(i + 1) / (float)segments;
            float angle0 = progress0 * 360.0f + spin;
            float angle1 = progress1 * 360.0f + spin;
            float rad0 = angle0 * ((float)Math.PI / 180);
            float rad1 = angle1 * ((float)Math.PI / 180);
            float x0 = MathHelper.sin((double)rad0) * radius;
            float z0 = MathHelper.cos((double)rad0) * radius;
            float x1 = MathHelper.sin((double)rad1) * radius;
            float z1 = MathHelper.cos((double)rad1) * radius;
            float wobble0 = MathHelper.sin((double)(progress0 * ((float)Math.PI * 2) + spin * 0.05f)) * (0.06f * speedScale);
            float wobble1 = MathHelper.sin((double)(progress1 * ((float)Math.PI * 2) + spin * 0.05f)) * (0.06f * speedScale);
            int color0 = ColorUtil.scaleAlpha(ColorUtil.lerpColor(startColor, endColor, progress0), alpha);
            int color1 = ColorUtil.scaleAlpha(ColorUtil.lerpColor(startColor, endColor, progress1), alpha);
            float u0 = progress0 * uvRepeats + uvOffset;
            float u1 = progress1 * uvRepeats + uvOffset;
            consumer.vertex(entry, x0, bottomY + wobble0, z0).texture(u0, 0.0f).color(color0);
            consumer.vertex(entry, x1, bottomY + wobble1, z1).texture(u1, 0.0f).color(color1);
            consumer.vertex(entry, x1, topY + wobble1, z1).texture(u1, 1.0f).color(color1);
            consumer.vertex(entry, x0, topY + wobble0, z0).texture(u0, 1.0f).color(color0);
        }
        stack.pop();
    }

    public static void endBatch(VertexConsumerProvider.Immediate provider) {
        provider.draw(ClientPipelines.CHAIN_ESP.apply(CHAIN_TEXTURE));
    }
}

