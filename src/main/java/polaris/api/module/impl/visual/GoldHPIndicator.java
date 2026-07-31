package polaris.api.module.impl.visual;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.WorldVertex;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;

public final class GoldHPIndicator
extends Module {
    private static final Identifier HEART_TEXTURE = Identifier.of((String)"cataclysm", (String)"textures/particles/heart1.png");
    private static final Random RANDOM = new Random();
    private static GoldHPIndicator instance;
    private final NumberSetting heartSize = this.register(new NumberSetting("Size", "Heart particle size.", 0.25, 0.05, 0.8, 0.05));
    private final NumberSetting spawnRate = this.register(new NumberSetting("Spawn Rate", "Hearts per second per player.", 3.0, 0.5, 10.0, 0.5));
    private final NumberSetting lifetime = this.register(new NumberSetting("Lifetime", "Heart lifetime ms.", 1500.0, 500.0, 4000.0, 100.0));
    private final NumberSetting spread = this.register(new NumberSetting("Spread", "Horizontal spread.", 0.4, 0.0, 1.0, 0.05));
    private final NumberSetting riseSpeed = this.register(new NumberSetting("Rise Speed", "Upward speed.", 0.03, 0.005, 0.1, 0.005));
    private final List<HeartParticle> particles = new ArrayList<HeartParticle>();
    private long lastTickTime = System.currentTimeMillis();

    public GoldHPIndicator() {
        super("GoldHPIndicator", "Golden hearts on players with absorption.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static GoldHPIndicator getInstance() {
        return instance;
    }

    @SubscribeEvent
    private void onTick(TickEvent.Post event) {
        if (GoldHPIndicator.mc.world == null || GoldHPIndicator.mc.player == null) {
            return;
        }
        long now = System.currentTimeMillis();
        float dt = Math.min(0.1f, (float)(now - this.lastTickTime) / 1000.0f);
        this.lastTickTime = now;
        for (Entity entity : GoldHPIndicator.mc.world.getEntities()) {
            float absorption;
            PlayerEntity player;
            if (!(entity instanceof PlayerEntity) || (player = (PlayerEntity)entity) == GoldHPIndicator.mc.player || !player.isAlive() || !((absorption = player.getAbsorptionAmount()) > 0.0f)) continue;
            float rate = this.spawnRate.getFloat();
            float chance = rate * dt;
            if (!(RANDOM.nextFloat() < chance)) continue;
            this.spawnHeart((LivingEntity)player);
        }
        Iterator<HeartParticle> it = this.particles.iterator();
        while (it.hasNext()) {
            HeartParticle p = it.next();
            p.age += (long)(dt * 1000.0f);
            p.y += (double)(this.riseSpeed.getFloat() * dt * 60.0f);
            p.x += p.motionX * (double)dt;
            p.z += p.motionZ * (double)dt;
            if (p.age < p.lifetime) continue;
            it.remove();
        }
    }

    private void spawnHeart(LivingEntity entity) {
        double x = entity.getX() + (RANDOM.nextDouble() - 0.5) * (Double)this.spread.getValue() * 2.0;
        double y = entity.getY() + (double)entity.getHeight() * 0.8 + RANDOM.nextDouble() * 0.3;
        double z = entity.getZ() + (RANDOM.nextDouble() - 0.5) * (Double)this.spread.getValue() * 2.0;
        double motionX = (RANDOM.nextDouble() - 0.5) * 0.008;
        double motionZ = (RANDOM.nextDouble() - 0.5) * 0.008;
        long lt = ((Double)this.lifetime.getValue()).longValue() + RANDOM.nextLong(500L);
        this.particles.add(new HeartParticle(x, y, z, motionX, motionZ, lt, this.heartSize.getFloat()));
    }

    @SubscribeEvent
    private void onRender(WorldRenderEvent event) {
        if (this.particles.isEmpty() || GoldHPIndicator.mc.world == null) {
            return;
        }
        Camera camera = GoldHPIndicator.mc.gameRenderer.getCamera();
        Vec3d cam = camera.getCameraPos();
        Quaternionf camRot = camera.getRotation();
        MatrixStack stack = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        for (HeartParticle p : this.particles) {
            float progress = Math.min(1.0f, (float)p.age / (float)p.lifetime);
            int alpha = (int)(255.0f * (1.0f - progress));
            if (alpha <= 0) continue;
            int color = ColorUtil.rgba(255, 215, 0, alpha);
            float scale = p.size * (1.0f - progress * 0.3f);
            stack.push();
            stack.translate(p.x - cam.x, p.y - cam.y, p.z - cam.z);
            stack.multiply((Quaternionfc)camRot);
            stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(180.0f));
            MatrixStack.Entry pose = stack.peek();
            RenderLayer type = ClientPipelines.WORLD_PARTICLES_GLOW.apply(HEART_TEXTURE);
            VertexConsumer consumer = provider.getBuffer(type);
            WorldVertex.textured(consumer, pose, -scale, -scale, 0.0f, 0.0f, 0.0f, color);
            WorldVertex.textured(consumer, pose, scale, -scale, 0.0f, 1.0f, 0.0f, color);
            WorldVertex.textured(consumer, pose, scale, scale, 0.0f, 1.0f, 1.0f, color);
            WorldVertex.textured(consumer, pose, -scale, scale, 0.0f, 0.0f, 1.0f, color);
            stack.pop();
        }
    }

    private static final class HeartParticle {
        double x;
        double y;
        double z;
        double motionX;
        double motionZ;
        long age;
        long lifetime;
        float size;

        HeartParticle(double x, double y, double z, double motionX, double motionZ, long lifetime, float size) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.motionX = motionX;
            this.motionZ = motionZ;
            this.lifetime = lifetime;
            this.size = size;
        }
    }
}

