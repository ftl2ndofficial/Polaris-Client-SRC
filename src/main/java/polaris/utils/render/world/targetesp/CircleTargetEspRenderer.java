package polaris.utils.render.world.targetesp;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import polaris.utils.render.WorldVertex;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;
import polaris.utils.render.world.targetesp.TargetEspMath;
import polaris.utils.render.world.targetesp.TargetEspRenderContext;

public final class CircleTargetEspRenderer {
    private static final Identifier GLOW_TEXTURE = Identifier.of((String)"cataclysm", (String)"textures/particles/glow.png");
    private static final int ANGLE_STEP = 2;
    private static final int LAYERS = 15;
    private static final float SPRITE_SIZE = 0.2f;
    private static float jelloMoving;

    private CircleTargetEspRenderer() {
    }

    public static void render(MatrixStack stack, VertexConsumerProvider.Immediate provider, TargetEspRenderContext context) {
        float zOffset;
        float xOffset;
        double rad;
        int i;
        jelloMoving += 4.0f;
        float alpha = context.alpha();
        if (alpha <= 0.0f) {
            return;
        }
        LivingEntity target = context.target();
        float entityWidth = target.getWidth() * 1.65f;
        float entityHeight = target.getHeight() - 0.15f;
        float alphaAnim = TargetEspMath.easeOutCubic(alpha);
        float scale = Math.max(0.5f, 0.7f - 0.2f * alphaAnim);
        int color = CircleTargetEspRenderer.damageColor(context);
        int r = color >> 16 & 0xFF;
        int g = color >> 8 & 0xFF;
        int b = color & 0xFF;
        Quaternionf cameraRotation = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
        VertexConsumer buffer = provider.getBuffer(ClientPipelines.WORLD_PARTICLES_GLOW.apply(GLOW_TEXTURE));
        for (i = 0; i < 360; i += 2) {
            rad = Math.toRadians((float)i + jelloMoving);
            xOffset = (float)(Math.cos(rad) * (double)entityWidth * (double)scale);
            zOffset = (float)(Math.sin(rad) * (double)entityWidth * (double)scale);
            for (int j = 0; j < 15; ++j) {
                float yLayer = entityHeight / 1.7f + entityHeight / 2.0f * (float)Math.cos(Math.toRadians(jelloMoving / 1.5f + (float)j * 2.0f));
                int a = (int)(255.0f * alphaAnim * ((float)j / 15.0f) * 0.05f);
                CircleTargetEspRenderer.appendSprite(stack, buffer, cameraRotation, xOffset, yLayer, zOffset, 0.2f, r, g, b, a);
            }
        }
        for (i = 0; i < 360; i += 2) {
            rad = Math.toRadians((float)i + jelloMoving);
            xOffset = (float)(Math.cos(rad) * (double)entityWidth * (double)scale);
            zOffset = (float)(Math.sin(rad) * (double)entityWidth * (double)scale);
            float yOffset = entityHeight / 1.75f + entityHeight / 2.0f * (float)Math.cos(Math.toRadians(jelloMoving / 1.5f + 30.0f));
            int a = (int)(255.0f * alphaAnim * 0.2f);
            CircleTargetEspRenderer.appendSprite(stack, buffer, cameraRotation, xOffset, yOffset, zOffset, 0.2f, r, g, b, a);
        }
    }

    private static void appendSprite(MatrixStack stack, VertexConsumer buffer, Quaternionf cameraRotation, float x, float y, float z, float size, int r, int g, int b, int alpha) {
        if (alpha <= 0) {
            return;
        }
        int color = ColorUtil.rgba(r, g, b, MathHelper.clamp((int)alpha, (int)0, (int)255));
        stack.push();
        stack.translate(x, y, z);
        stack.multiply((Quaternionfc)cameraRotation);
        MatrixStack.Entry pose = stack.peek();
        float h = size / 2.0f;
        WorldVertex.textured(buffer, pose, -h, -h, 0.0f, 0.0f, 0.0f, color);
        WorldVertex.textured(buffer, pose, h, -h, 0.0f, 1.0f, 0.0f, color);
        WorldVertex.textured(buffer, pose, h, h, 0.0f, 1.0f, 1.0f, color);
        WorldVertex.textured(buffer, pose, -h, h, 0.0f, 0.0f, 1.0f, color);
        stack.pop();
    }

    private static int damageColor(TargetEspRenderContext context) {
        int base = context.primaryColor() | 0xFF000000;
        float hurt = context.hurtProgress();
        if (hurt > 0.0f) {
            float impact = TargetEspMath.easeOutCubic(MathHelper.clamp((float)hurt, (float)0.0f, (float)1.0f));
            int red = ColorUtil.rgba(255, 50, 50, 255);
            base = ColorUtil.lerpColor(base, red, impact);
        }
        return base;
    }

    public static void endBatch(VertexConsumerProvider.Immediate provider) {
        provider.draw(ClientPipelines.WORLD_PARTICLES_GLOW.apply(GLOW_TEXTURE));
    }

    public static void reset() {
        jelloMoving = 0.0f;
    }
}

