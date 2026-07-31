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
import org.joml.Vector3f;
import org.joml.Vector3fc;
import polaris.utils.render.WorldVertex;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;
import polaris.utils.render.world.targetesp.TargetEspRenderContext;

public final class CrystalTargetEspRenderer {
    private static final Identifier BLOOM = Identifier.of((String)"cataclysm", (String)"textures/bloom.png");
    private static final Vector3f[] VERTICES = new Vector3f[]{new Vector3f(0.0f, 1.5f, 0.0f), new Vector3f(0.0f, -1.5f, 0.0f), new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(-1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(0.0f, 0.0f, -1.0f)};
    private static final int[][] FACES = new int[][]{{0, 2, 4}, {0, 4, 3}, {0, 3, 5}, {0, 5, 2}, {1, 4, 2}, {1, 3, 4}, {1, 5, 3}, {1, 2, 5}};
    private static final float[] FACE_BRIGHTNESS = new float[]{1.0f, 0.8f, 0.6f, 0.9f, 0.7f, 0.5f, 0.4f, 0.6f};
    private static final float CRYSTAL_SIZE = 0.1f;
    private static final float BLOOM_SIZE = 1.0f;

    private CrystalTargetEspRenderer() {
    }

    public static void render(MatrixStack stack, VertexConsumerProvider.Immediate provider, TargetEspRenderContext context) {
        LivingEntity target = context.target();
        float anim = MathHelper.clamp((float)context.alpha(), (float)0.0f, (float)1.0f);
        if (anim <= 0.01f || target == null) {
            return;
        }
        float moving = (float)(context.frameTimeMs() % 100000L) * 0.2f;
        float width = target.getWidth() * 1.5f;
        float height = target.getHeight();
        int rgb = context.primaryColor() | 0xFF000000;
        int baseColor = ColorUtil.withAlpha(rgb, Math.round(255.0f * anim));
        int bloomColor = ColorUtil.withAlpha(rgb, Math.round(255.0f * anim * 0.2f));
        VertexConsumer crystal = provider.getBuffer(ClientPipelines.CRYSTAL_FILLED_TRIANGLES);
        for (int i = 0; i < 360; i += 20) {
            float val = 1.2f - 0.5f * anim;
            float angle = (float)Math.toRadians((float)i + moving * 0.3f);
            float sin = (float)(Math.sin(angle) * (double)width * (double)val);
            float cos = (float)(Math.cos(angle) * (double)width * (double)val);
            float yOff = 0.1f + height * Math.abs((float)Math.sin(i));
            stack.push();
            stack.translate(sin, yOff, cos);
            Vector3f dir = new Vector3f(-sin, height * 0.5f - 1.0f, -cos);
            if (dir.lengthSquared() < 1.0E-8f) {
                dir.set(0.0f, 1.0f, 0.0f);
            } else {
                dir.normalize();
            }
            stack.multiply((Quaternionfc)new Quaternionf().rotationTo((Vector3fc)new Vector3f(0.0f, 1.0f, 0.0f), (Vector3fc)dir));
            CrystalTargetEspRenderer.renderCrystalMesh(stack, crystal, 0.1f, baseColor);
            stack.pop();
        }
        provider.draw(ClientPipelines.CRYSTAL_FILLED_TRIANGLES);
        VertexConsumer bloom = provider.getBuffer(ClientPipelines.BLOOM_ESP.apply(BLOOM));
        Quaternionf camRot = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
        float half = 0.5f;
        for (int i = 0; i < 360; i += 20) {
            float val = 1.2f - 0.5f * anim;
            float angle = (float)Math.toRadians((float)i + moving * 0.3f);
            float sin = (float)(Math.sin(angle) * (double)width * (double)val);
            float cos = (float)(Math.cos(angle) * (double)width * (double)val);
            float yOff = 0.1f + height * Math.abs((float)Math.sin(i));
            stack.push();
            stack.translate(sin, yOff, cos);
            stack.multiply((Quaternionfc)camRot);
            MatrixStack.Entry pose = stack.peek();
            WorldVertex.textured(bloom, pose, -half, -half, 0.0f, 0.0f, 0.0f, bloomColor);
            WorldVertex.textured(bloom, pose, half, -half, 0.0f, 1.0f, 0.0f, bloomColor);
            WorldVertex.textured(bloom, pose, half, half, 0.0f, 1.0f, 1.0f, bloomColor);
            WorldVertex.textured(bloom, pose, -half, half, 0.0f, 0.0f, 1.0f, bloomColor);
            stack.pop();
        }
        provider.draw(ClientPipelines.BLOOM_ESP.apply(BLOOM));
    }

    public static void endBatch(VertexConsumerProvider.Immediate provider) {
    }

    private static void renderCrystalMesh(MatrixStack matrices, VertexConsumer buffer, float size, int color) {
        matrices.push();
        matrices.scale(size, size, size);
        MatrixStack.Entry pose = matrices.peek();
        for (int i = 0; i < FACES.length; ++i) {
            int[] face = FACES[i];
            int shaded = CrystalTargetEspRenderer.applyBrightness(color, FACE_BRIGHTNESS[i]);
            Vector3f v1 = VERTICES[face[0]];
            Vector3f v2 = VERTICES[face[1]];
            Vector3f v3 = VERTICES[face[2]];
            buffer.vertex(pose, v1.x, v1.y, v1.z).color(shaded);
            buffer.vertex(pose, v2.x, v2.y, v2.z).color(shaded);
            buffer.vertex(pose, v3.x, v3.y, v3.z).color(shaded);
        }
        matrices.pop();
    }

    private static int applyBrightness(int color, float brightness) {
        int alpha = color >> 24 & 0xFF;
        int red = Math.min(255, Math.max(0, (int)((float)(color >> 16 & 0xFF) * brightness)));
        int green = Math.min(255, Math.max(0, (int)((float)(color >> 8 & 0xFF) * brightness)));
        int blue = Math.min(255, Math.max(0, (int)((float)(color & 0xFF) * brightness)));
        return alpha << 24 | red << 16 | green << 8 | blue;
    }
}

