package polaris.utils.render.world.targetesp;

import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;
import polaris.utils.render.world.targetesp.TargetEspRenderContext;

public final class VortexTargetEspRenderer {
    public static final Identifier TEXTURE_VORTEX = Identifier.of((String)"cataclysm", (String)"textures/features/targetesp/vortex.png");
    public static final Identifier TEXTURE_BRACKETS = Identifier.of((String)"cataclysm", (String)"textures/features/targetesp/brackets.png");
    private static final int LAYERS = 3;
    private static final long MODULE_START_MS = System.currentTimeMillis();
    private static final float[] rotSpeed = new float[3];
    private static final float[] pitchSpeed = new float[3];
    private static final float[] pitchPhase = new float[3];
    private static final float[] yawBase = new float[3];
    private static LivingEntity seededFor;
    private static final Random RANDOM;
    private static float sizeMul;
    private static float speedMul;
    private static boolean redOnHit;
    private static Identifier activeTexture;

    private VortexTargetEspRenderer() {
    }

    public static void configure(float size, float speed, boolean redHit) {
        VortexTargetEspRenderer.configure(size, speed, redHit, TEXTURE_VORTEX);
    }

    public static void configure(float size, float speed, boolean redHit, Identifier texture) {
        sizeMul = MathHelper.clamp((float)size, (float)0.3f, (float)3.0f);
        speedMul = MathHelper.clamp((float)speed, (float)0.0f, (float)4.0f);
        redOnHit = redHit;
        activeTexture = texture != null ? texture : TEXTURE_VORTEX;
    }

    public static void render(MatrixStack stack, VertexConsumerProvider.Immediate provider, TargetEspRenderContext context) {
        int color;
        LivingEntity target = context.target();
        if (target == null) {
            return;
        }
        if (seededFor != target) {
            VortexTargetEspRenderer.reseed(target);
        }
        float time = (float)(System.currentTimeMillis() - MODULE_START_MS) / 1000.0f;
        float speed = speedMul;
        float height = target.getHeight();
        float half = Math.max(target.getWidth(), target.getWidth()) * 2.5f * sizeMul;
        float baseY = height * 0.62f - 0.006f;
        float hurt = redOnHit ? MathHelper.clamp((float)context.hurtProgress(), (float)0.0f, (float)1.0f) : 0.0f;
        int baseColor = ColorUtil.lerpColor(context.primaryColor(), -50630, hurt);
        float[] layerAlpha = new float[3];
        float[] yawDeg = new float[3];
        float[] pitchDeg = new float[3];
        for (int j = 0; j < 3; ++j) {
            float pulse = (MathHelper.sin((double)(time * speed * 3.4f + (float)j * 2.0943952f)) + 1.0f) * 0.5f;
            layerAlpha[j] = MathHelper.lerp((float)pulse, (float)0.35f, (float)1.0f);
            yawDeg[j] = -time * 140.0f * speed * rotSpeed[j] + yawBase[j];
            pitchDeg[j] = MathHelper.sin((double)(time * pitchSpeed[j] + pitchPhase[j])) * 30.0f;
        }
        Identifier tex = activeTexture;
        VertexConsumer consumer = provider.getBuffer(ClientPipelines.ROMB_ESP.apply(tex));
        for (int k = 0; k < 3; ++k) {
            color = ColorUtil.withAlpha(baseColor, (int)(255.0f * context.alpha() * layerAlpha[k]));
            VortexTargetEspRenderer.drawLayer(stack, consumer, half, baseY + 0.006f * (float)k, yawDeg[k], pitchDeg[k], color);
        }
        for (int l = 0; l < 3; ++l) {
            color = ColorUtil.withAlpha(baseColor, (int)(255.0f * context.alpha() * layerAlpha[l] * 0.85f));
            VortexTargetEspRenderer.drawLayer(stack, consumer, half, baseY + 0.006f * (float)l, yawDeg[l], pitchDeg[l], color);
        }
    }

    private static void drawLayer(MatrixStack stack, VertexConsumer consumer, float half, float y, float yawDeg, float pitchDeg, int color) {
        stack.push();
        stack.translate(0.0f, y, 0.0f);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(90.0f + yawDeg));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(pitchDeg));
        MatrixStack.Entry pose = stack.peek();
        consumer.vertex(pose, -half, 0.0f, -half).texture(0.0f, 0.0f).color(color);
        consumer.vertex(pose, -half, 0.0f, half).texture(0.0f, 1.0f).color(color);
        consumer.vertex(pose, half, 0.0f, half).texture(1.0f, 1.0f).color(color);
        consumer.vertex(pose, half, 0.0f, -half).texture(1.0f, 0.0f).color(color);
        stack.pop();
    }

    public static void endBatch(VertexConsumerProvider.Immediate provider) {
        provider.draw(ClientPipelines.ROMB_ESP.apply(activeTexture));
    }

    public static void reset() {
        seededFor = null;
    }

    private static void reseed(LivingEntity target) {
        seededFor = target;
        for (int i = 0; i < 3; ++i) {
            VortexTargetEspRenderer.rotSpeed[i] = 0.75f + RANDOM.nextFloat() * 0.5f;
            VortexTargetEspRenderer.pitchSpeed[i] = 0.8f + RANDOM.nextFloat() * 0.8f;
            VortexTargetEspRenderer.pitchPhase[i] = RANDOM.nextFloat() * ((float)Math.PI * 2);
        }
        for (int attempt = 0; attempt < 64; ++attempt) {
            for (int j = 0; j < 3; ++j) {
                VortexTargetEspRenderer.yawBase[j] = -30.0f + RANDOM.nextFloat() * 60.0f;
            }
            boolean ok = true;
            block3: for (int a = 0; a < 3 && ok; ++a) {
                for (int b = a + 1; b < 3; ++b) {
                    if (!(Math.abs(yawBase[a] - yawBase[b]) < 22.0f)) continue;
                    ok = false;
                    continue block3;
                }
            }
            if (!ok) continue;
            return;
        }
        VortexTargetEspRenderer.yawBase[0] = -30.0f + RANDOM.nextFloat() * 4.0f;
        VortexTargetEspRenderer.yawBase[1] = -2.0f + RANDOM.nextFloat() * 4.0f;
        VortexTargetEspRenderer.yawBase[2] = 30.0f - RANDOM.nextFloat() * 4.0f;
    }

    static {
        RANDOM = new Random();
        sizeMul = 1.2f;
        speedMul = 1.0f;
        redOnHit = true;
        activeTexture = TEXTURE_VORTEX;
    }
}

