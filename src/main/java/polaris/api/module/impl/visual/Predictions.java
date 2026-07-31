package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.TridentItem;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector4f;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.Render3D;
import polaris.utils.render.WorldVertex;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;

public final class Predictions
extends Module {
    private static final int MAX_PARTICLES = 650;
    private static final long PARTICLE_SPAWN_INTERVAL_MS = 42L;
    private static final String TEXTURE_GLOW = "Glow";
    private static final String TEXTURE_STAR = "Star";
    private static final String TEXTURE_HEART = "Heart";
    private static final String TEXTURE_LIGHTNING = "Lightning";
    private static final String TEXTURE_TRIANGLE = "Triangle";
    private static final String TEXTURE_CROSS = "Cross";
    private static final String TEXTURE_CROWN = "Crown";
    private static final String TEXTURE_DOLLAR = "Dollar";
    private static final String TEXTURE_RHOMBUS = "Rhombus";
    private static final String TEXTURE_SNOWFLAKE = "Snowflake";
    private static final String TEXTURE_SKULL = "Skull";
    private static final String TEXTURE_CUBE = "Cube";
    private static final String TEXTURE_SQUARE = "Square";
    private static final String TEXTURE_RANDOM = "Random";
    private static final Identifier PARTICLE_GLOW = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/glow.png");
    private static final Identifier PARTICLE_STAR = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/star.png");
    private static final Identifier PARTICLE_HEART = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/heart.png");
    private static final Identifier PARTICLE_LIGHTNING = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/lightning.png");
    private static final Identifier PARTICLE_TRIANGLE = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/triangle.png");
    private static final Identifier PARTICLE_CROSS = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/cross.png");
    private static final Identifier PARTICLE_CROWN = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/crown.png");
    private static final Identifier PARTICLE_DOLLAR = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/dollar.png");
    private static final Identifier PARTICLE_SQUARE = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/square.png");
    private static final Identifier PARTICLE_SNOWFLAKE = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/snowflake.png");
    private static final Identifier PARTICLE_SKULL = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/skull.png");
    private static final Identifier PARTICLE_CUBE = Identifier.of((String)"cataclysm", (String)"textures/features/predictions/particles/cube.png");
    private static final ProjectileProfile PROFILE_PEARL = new ProjectileProfile(0.99, 0.03);
    private static final ProjectileProfile PROFILE_ITEM = new ProjectileProfile(0.98, 0.04);
    private static final ProjectileProfile PROFILE_ARROW = new ProjectileProfile(0.99, 0.05);
    private static final String[] PARTICLE_TEXTURE_MODES = new String[]{"Glow", "Star", "Heart", "Lightning", "Triangle", "Cross", "Crown", "Dollar", "Rhombus", "Snowflake", "Skull", "Cube", "Square", "Random"};
    private final MultiModeSetting targets = this.register(new MultiModeSetting("Targets", "Objects rendered by predictions.", new String[]{"Held", "Pearls", "Arrows", "Tridents", "Items"}, "Held", "Pearls", "Arrows", "Tridents", "Items"));
    private final MultiModeSetting render = this.register(new MultiModeSetting("Render", "Prediction visuals.", new String[]{"Trajectory", "Landing", "Particles"}, "Trajectory", "Landing", "Particles"));
    private final NumberSetting range = this.register(new NumberSetting("Range", "Maximum prediction render distance.", 128.0, 16.0, 256.0, 1.0));
    private final NumberSetting lineWidth = this.register(new NumberSetting("Line Width", "Trajectory line width.", 2.0, 1.0, 2.5, 0.1));
    private final ModeSetting particleTexture = this.register(new ModeSetting("Particle Texture", "Texture used for projectile particles.", "Glow", PARTICLE_TEXTURE_MODES));
    private final NumberSetting particleCount = this.register(new NumberSetting("Particle Count", "Particles spawned per moving projectile pulse.", 4.0, 1.0, 10.0, 1.0));
    private final NumberSetting particleSize = this.register(new NumberSetting("Particle Size", "Projectile particle quad size.", 0.23, 0.05, 0.75, 0.01));
    private final NumberSetting particleSpeed = this.register(new NumberSetting("Particle Speed", "Projectile particle scatter speed.", 0.3, 0.05, 1.5, 0.01));
    private final NumberSetting particleLifetime = this.register(new NumberSetting("Particle Lifetime", "Projectile particle lifetime in milliseconds.", 900.0, 250.0, 2500.0, 50.0));
    private final BooleanSetting randomParticleColor = this.register(new BooleanSetting("Random Particle Color", "Uses random particle colors.", false));
    private final BooleanSetting particleWhiteCenter = this.register(new BooleanSetting("White Center", "Draws a bright center inside projectile particles.", true));
    private final BooleanSetting particleSpin = this.register(new BooleanSetting("Particle Spin", "Rotates projectile particles.", true));
    private final ColorSetting lineColor = this.register(new ColorSetting("Line Color", "Prediction line color.", new Color(127, 242, 255, 230)));
    private final ColorSetting particleColor = this.register(new ColorSetting("Particle Color", "Thrown object trail color.", new Color(185, 125, 255, 215)));
    private final Random random = new Random();
    private final List<PredictionParticle> particles = new ArrayList<PredictionParticle>();
    private final List<Vec3d> simulationPoints = new ArrayList<Vec3d>(181);
    private final Map<Integer, Long> lastParticleSpawnMs = new HashMap<Integer, Long>();
    private final Set<RenderLayer> usedParticleRenderTypes = new HashSet<RenderLayer>();
    private final Matrix4f inverseProjection = new Matrix4f();
    private final Matrix4f inverseView = new Matrix4f();
    private final Vector4f unprojectScratch = new Vector4f();
    private long lastParticleUpdateMs;

    public Predictions() {
        super("Predictions", "Draws projectile and thrown item trajectories.", ModuleCategory.VISUAL);
        this.particleTexture.visibleWhen(() -> this.render.isSelected("Particles"));
        this.particleCount.visibleWhen(() -> this.render.isSelected("Particles"));
        this.particleSize.visibleWhen(() -> this.render.isSelected("Particles"));
        this.particleSpeed.visibleWhen(() -> this.render.isSelected("Particles"));
        this.particleLifetime.visibleWhen(() -> this.render.isSelected("Particles"));
        this.randomParticleColor.visibleWhen(() -> this.render.isSelected("Particles"));
        this.particleWhiteCenter.visibleWhen(() -> this.render.isSelected("Particles"));
        this.particleSpin.visibleWhen(() -> this.render.isSelected("Particles"));
        this.particleColor.visibleWhen(() -> this.render.isSelected("Particles") && (Boolean)this.randomParticleColor.getValue() == false);
    }

    @Override
    protected void onDisable() {
        this.particles.clear();
        this.lastParticleSpawnMs.clear();
        this.usedParticleRenderTypes.clear();
        this.lastParticleUpdateMs = 0L;
    }

    @SubscribeEvent
    private void onWorldRender(WorldRenderEvent event) {
        if (Predictions.mc.player == null || Predictions.mc.world == null) {
            this.particles.clear();
            this.lastParticleSpawnMs.clear();
            return;
        }
        boolean trajectoryEnabled = this.render.isSelected("Trajectory");
        boolean particlesEnabled = this.render.isSelected("Particles");
        boolean landingEnabled = this.render.isSelected("Landing");
        if (!trajectoryEnabled && !particlesEnabled) {
            this.particles.clear();
            this.lastParticleSpawnMs.clear();
            return;
        }
        long now = System.currentTimeMillis();
        float frameDelta = this.frameDelta(now);
        double simulationLimitSqr = this.simulationLimitSqr();
        float lineWidthValue = this.lineWidth.getFloat();
        if (trajectoryEnabled) {
            this.drawHeldPrediction(event.getPartialTicks(), simulationLimitSqr, lineWidthValue, landingEnabled);
        }
        for (Entity entity : Predictions.mc.world.getEntities()) {
            Vec3d velocity;
            ProjectileTarget target = this.targetFor(entity);
            if (target == null || !this.targets.isSelected(target.settingName()) || !this.isInRange(entity) || !this.shouldRenderLive(entity, velocity = entity.getVelocity())) continue;
            ProjectileProfile profile = this.profileFor(target);
            Vec3d start = entity.getLerpedPos(event.getPartialTicks());
            if (trajectoryEnabled) {
                boolean hit = this.simulate(start, velocity, profile, 180, entity, simulationLimitSqr, this.simulationPoints);
                this.drawPath(this.simulationPoints, hit, this.lineColor.getValue().getRGB(), lineWidthValue, landingEnabled);
            }
            if (!particlesEnabled) continue;
            this.spawnProjectileParticles(entity, start, velocity, now);
        }
        if (particlesEnabled) {
            this.updateParticles(frameDelta, now);
            this.drawParticles(event, now);
            this.lastParticleSpawnMs.entrySet().removeIf(entry -> now - (Long)entry.getValue() > 2000L);
        } else {
            this.particles.clear();
            this.lastParticleSpawnMs.clear();
        }
    }

    private void drawHeldPrediction(float partialTicks, double simulationLimitSqr, float lineWidthValue, boolean landingEnabled) {
        if (!this.targets.isSelected("Held") || Predictions.mc.player == null) {
            return;
        }
        HeldProjectile held = this.heldProjectile((PlayerEntity)Predictions.mc.player, Predictions.mc.player.getMainHandStack());
        if (held == null) {
            held = this.heldProjectile((PlayerEntity)Predictions.mc.player, Predictions.mc.player.getOffHandStack());
        }
        if (held == null || !this.targets.isSelected(held.target().settingName())) {
            return;
        }
        AimRay ray = this.centerScreenRay(Predictions.mc.gameRenderer.getCamera());
        if (ray == null || ray.direction().lengthSquared() < 1.0E-6) {
            return;
        }
        Vec3d start = ray.origin().add(ray.direction().multiply(0.05));
        Vec3d velocity = ray.direction().multiply(held.speed());
        boolean hit = this.simulate(start, velocity, this.profileFor(held.target()), 180, (Entity)Predictions.mc.player, simulationLimitSqr, this.simulationPoints);
        this.drawPath(this.simulationPoints, hit, this.lineColor.getValue().getRGB(), lineWidthValue, landingEnabled);
    }

    private AimRay centerScreenRay(Camera camera) {
        AimRay matrixRay;
        Vec3d cameraPos = Render3D.lastCameraPos;
        if (cameraPos == null || !this.isFinite(cameraPos)) {
            cameraPos = camera.getCameraPos();
        }
        if ((matrixRay = this.centerScreenRayFromMatrices(cameraPos)) != null) {
            return matrixRay;
        }
        Vec3d direction = this.directionFromRotation(camera.getPitch(), camera.getYaw());
        return this.isFinite(direction) && direction.lengthSquared() > 1.0E-6 ? new AimRay(cameraPos, direction) : null;
    }

    private AimRay centerScreenRayFromMatrices(Vec3d cameraPos) {
        try {
            this.inverseProjection.set((Matrix4fc)Render3D.lastProjMat).invert();
            this.inverseView.set((Matrix4fc)Render3D.lastModMat).invert();
            Vec3d near = this.unprojectCenter(this.inverseProjection, this.inverseView, -1.0f);
            Vec3d far = this.unprojectCenter(this.inverseProjection, this.inverseView, 1.0f);
            if (!this.isFinite(near) || !this.isFinite(far)) {
                return null;
            }
            Vec3d direction = far.subtract(near);
            if (direction.lengthSquared() < 1.0E-8) {
                return null;
            }
            return new AimRay(cameraPos.add(near), direction.normalize());
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private Vec3d unprojectCenter(Matrix4f inverseProjection, Matrix4f inverseView, float z) {
        Vector4f point = this.unprojectScratch.set(0.0f, 0.0f, z, 1.0f);
        inverseProjection.transform(point);
        if (Math.abs(point.w) > 1.0E-6f) {
            point.div(point.w);
        }
        inverseView.transform(point);
        if (Math.abs(point.w) > 1.0E-6f) {
            point.div(point.w);
        }
        return new Vec3d((double)point.x, (double)point.y, (double)point.z);
    }

    private Vec3d directionFromRotation(float pitch, float yaw) {
        float pitchRad = pitch * ((float)Math.PI / 180);
        float yawRad = -yaw * ((float)Math.PI / 180);
        float cosPitch = MathHelper.cos((double)pitchRad);
        return new Vec3d((double)(MathHelper.sin((double)yawRad) * cosPitch), (double)(-MathHelper.sin((double)pitchRad)), (double)(MathHelper.cos((double)yawRad) * cosPitch)).normalize();
    }

    private HeldProjectile heldProjectile(PlayerEntity player, ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        if (stack.getItem() == Items.ENDER_PEARL) {
            return new HeldProjectile(ProjectileTarget.PEARLS, 1.5);
        }
        if (stack.getItem() instanceof BowItem) {
            if (!this.isUsing(player, stack)) {
                return null;
            }
            float power = BowItem.getPullProgress((int)player.getItemUseTime());
            return power > 0.1f ? new HeldProjectile(ProjectileTarget.ARROWS, (double)power * 3.0) : null;
        }
        if (stack.getItem() instanceof CrossbowItem) {
            if (CrossbowItem.isCharged((ItemStack)stack)) {
                return new HeldProjectile(ProjectileTarget.ARROWS, 3.15);
            }
            if (!this.isUsing(player, stack)) {
                return null;
            }
            float charge = (float)player.getItemUseTime() / (float)CrossbowItem.getPullTime((ItemStack)stack, (LivingEntity)player);
            return charge > 0.1f ? new HeldProjectile(ProjectileTarget.ARROWS, 3.15 * (double)MathHelper.clamp((float)charge, (float)0.0f, (float)1.0f)) : null;
        }
        if (stack.getItem() instanceof TridentItem) {
            if (!this.isUsing(player, stack)) {
                return null;
            }
            float charge = MathHelper.clamp((float)((float)player.getItemUseTime() / 10.0f), (float)0.0f, (float)1.0f);
            return charge > 0.1f ? new HeldProjectile(ProjectileTarget.TRIDENTS, 2.5 * (double)charge) : null;
        }
        return null;
    }

    private boolean isUsing(PlayerEntity player, ItemStack stack) {
        return player.isUsingItem() && !player.getActiveItem().isEmpty() && player.getActiveItem().getItem() == stack.getItem();
    }

    private boolean simulate(Vec3d start, Vec3d velocity, ProjectileProfile profile, int maxTicks, Entity collider, double simulationLimitSqr, List<Vec3d> points) {
        points.clear();
        points.add(start);
        Vec3d position = start;
        Vec3d motion = velocity;
        boolean hit = false;
        for (int i = 0; i < maxTicks; ++i) {
            Vec3d next = position.add(motion);
            BlockHitResult blockHit = Predictions.mc.world.raycast(new RaycastContext(position, next, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, collider));
            if (blockHit != null && blockHit.getType() != HitResult.Type.MISS) {
                points.add(blockHit.getPos());
                hit = true;
                break;
            }
            points.add(next);
            position = next;
            motion = motion.multiply(profile.drag()).add(0.0, -profile.gravity(), 0.0);
            if (position.y < -128.0 || position.squaredDistanceTo(start) > simulationLimitSqr) break;
        }
        return hit;
    }

    private void drawPath(List<Vec3d> points, boolean hit, int color, float lineWidthValue, boolean landingEnabled) {
        if (points.size() < 2) {
            return;
        }
        int count = points.size() - 1;
        for (int i = 1; i < points.size(); ++i) {
            float startAlpha = 1.0f - (float)(i - 1) / (float)count * 0.55f;
            float endAlpha = 1.0f - (float)i / (float)count * 0.55f;
            Render3D.drawLineGradient(points.get(i - 1), points.get(i), ColorUtil.multAlpha(color, startAlpha), ColorUtil.multAlpha(color, endAlpha), lineWidthValue, false);
        }
        if (landingEnabled && hit) {
            Vec3d end = points.get(points.size() - 1);
            double size = 0.11;
            Box marker = new Box(end.x - size, end.y - 0.015, end.z - size, end.x + size, end.y + 0.015, end.z + size);
            Render3D.drawBox(marker, ColorUtil.multAlpha(color, 0.65f), 1.0f, true, true, false);
            Render3D.drawBoxOverlay(marker, ColorUtil.multAlpha(color, 0.85f), 1.25f);
        }
    }

    private double simulationLimitSqr() {
        double value = this.range.getFloat();
        return value * value * 4.0;
    }

    private float frameDelta(long now) {
        if (this.lastParticleUpdateMs == 0L) {
            this.lastParticleUpdateMs = now;
            return 1.0f;
        }
        long elapsed = Math.max(1L, Math.min(50L, now - this.lastParticleUpdateMs));
        this.lastParticleUpdateMs = now;
        return MathHelper.clamp((float)((float)elapsed / 16.6667f), (float)0.25f, (float)3.0f);
    }

    private void spawnProjectileParticles(Entity entity, Vec3d position, Vec3d velocity, long now) {
        long last = this.lastParticleSpawnMs.getOrDefault(entity.getId(), 0L);
        if (now - last < 42L) {
            return;
        }
        this.lastParticleSpawnMs.put(entity.getId(), now);
        int count = Math.max(1, (int)Math.round((Double)this.particleCount.getValue()));
        double spread = Math.max(0.12, (double)entity.getWidth() * 0.8);
        double height = Math.max(0.12, (double)entity.getHeight());
        double motionRange = (double)this.particleSpeed.getFloat() / 18.0;
        for (int i = 0; i < count; ++i) {
            Vec3d spawn = position.add(this.randomRange(-spread, spread), this.random.nextDouble() * height, this.randomRange(-spread, spread));
            Vec3d motion = new Vec3d(this.randomRange(-motionRange, motionRange), this.randomRange(-motionRange, motionRange), this.randomRange(-motionRange, motionRange)).add(velocity.multiply(-0.018));
            this.particles.add(new PredictionParticle(this.particleTexture(), spawn, motion, now, Math.round(this.particleLifetime.getFloat()), this.particleBaseColor(), this.random.nextFloat() * 360.0f, this.randomRange(-5.0, 5.0), 0.78f + this.random.nextFloat() * 0.5f));
        }
        int overflow = this.particles.size() - 650;
        if (overflow > 0) {
            this.particles.subList(0, overflow).clear();
        }
    }

    private void updateParticles(float frameDelta, long now) {
        if (this.particles.isEmpty()) {
            return;
        }
        this.particles.removeIf(particle -> particle.dead(now));
        for (PredictionParticle particle2 : this.particles) {
            particle2.update(frameDelta);
        }
    }

    private void drawParticles(WorldRenderEvent event, long now) {
        if (this.particles.isEmpty() || Predictions.mc.gameRenderer == null) {
            return;
        }
        MatrixStack stack = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        Vec3d cameraPos = Predictions.mc.gameRenderer.getCamera().getCameraPos();
        Quaternionf cameraRotation = Predictions.mc.gameRenderer.getCamera().getRotation();
        this.usedParticleRenderTypes.clear();
        for (PredictionParticle particle : this.particles) {
            this.renderParticle(stack, provider, cameraPos, cameraRotation, particle, now);
        }
        for (RenderLayer type : this.usedParticleRenderTypes) {
            provider.draw(type);
        }
        this.usedParticleRenderTypes.clear();
    }

    private void renderParticle(MatrixStack stack, VertexConsumerProvider.Immediate provider, Vec3d cameraPos, Quaternionf cameraRotation, PredictionParticle particle, long now) {
        float alpha = particle.alpha(now);
        if (alpha <= 0.01f) {
            return;
        }
        float size = this.particleSize.getFloat() * particle.scale() * (0.55f + alpha * 0.45f);
        int color = ColorUtil.multAlpha(particle.color(), alpha);
        float rotation = (Boolean)this.particleSpin.getValue() != false ? particle.rotation() : 3.15f;
        this.drawBillboard(stack, provider, particle.texture(), particle.position(), cameraPos, cameraRotation, size, rotation, color);
        if (((Boolean)this.particleWhiteCenter.getValue()).booleanValue()) {
            this.drawBillboard(stack, provider, particle.texture(), particle.position(), cameraPos, cameraRotation, size * 0.42f, rotation, ColorUtil.rgba(255, 255, 255, Math.round(230.0f * alpha)));
        }
    }

    private void drawBillboard(MatrixStack stack, VertexConsumerProvider.Immediate provider, Identifier texture, Vec3d pos, Vec3d cameraPos, Quaternionf cameraRotation, float size, float rotation, int color) {
        if (texture == null || size <= 0.001f || ColorUtil.getAlpha(color) <= 0) {
            return;
        }
        RenderLayer renderType = ClientPipelines.WORLD_PARTICLES_GLOW.apply(texture);
        this.usedParticleRenderTypes.add(renderType);
        VertexConsumer consumer = provider.getBuffer(renderType);
        stack.push();
        stack.translate(pos.x - cameraPos.x, pos.y - cameraPos.y, pos.z - cameraPos.z);
        stack.multiply((Quaternionfc)cameraRotation);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(rotation));
        MatrixStack.Entry pose = stack.peek();
        float half = size * 0.5f;
        WorldVertex.textured(consumer, pose, -half, -half, 0.0f, 0.0f, 0.0f, color);
        WorldVertex.textured(consumer, pose, half, -half, 0.0f, 1.0f, 0.0f, color);
        WorldVertex.textured(consumer, pose, half, half, 0.0f, 1.0f, 1.0f, color);
        WorldVertex.textured(consumer, pose, -half, half, 0.0f, 0.0f, 1.0f, color);
        stack.pop();
    }

    private Identifier particleTexture() {
        String mode = (String)this.particleTexture.getValue();
        if (TEXTURE_RANDOM.equals(mode)) {
            mode = PARTICLE_TEXTURE_MODES[this.random.nextInt(PARTICLE_TEXTURE_MODES.length - 1)];
        }
        return switch (mode) {
            case TEXTURE_STAR -> PARTICLE_STAR;
            case TEXTURE_HEART -> PARTICLE_HEART;
            case TEXTURE_LIGHTNING -> PARTICLE_LIGHTNING;
            case TEXTURE_TRIANGLE -> PARTICLE_TRIANGLE;
            case TEXTURE_CROSS -> PARTICLE_CROSS;
            case TEXTURE_CROWN -> PARTICLE_CROWN;
            case TEXTURE_DOLLAR -> PARTICLE_DOLLAR;
            case TEXTURE_RHOMBUS, TEXTURE_SQUARE -> PARTICLE_SQUARE;
            case TEXTURE_SNOWFLAKE -> PARTICLE_SNOWFLAKE;
            case TEXTURE_SKULL -> PARTICLE_SKULL;
            case TEXTURE_CUBE -> PARTICLE_CUBE;
            default -> PARTICLE_GLOW;
        };
    }

    private int particleBaseColor() {
        if (((Boolean)this.randomParticleColor.getValue()).booleanValue()) {
            return Color.HSBtoRGB(this.random.nextFloat(), 0.78f, 1.0f) | 0xFF000000;
        }
        return this.particleColor.getValue().getRGB();
    }

    private double randomRange(double min, double max) {
        return min + (max - min) * this.random.nextDouble();
    }

    private boolean isFinite(Vec3d pos) {
        return pos != null && Double.isFinite(pos.x) && Double.isFinite(pos.y) && Double.isFinite(pos.z);
    }

    private boolean shouldRenderLive(Entity entity, Vec3d velocity) {
        if (entity instanceof ItemEntity) {
            ItemEntity item = (ItemEntity)entity;
            return !this.isGroundedItem(item, velocity) && velocity.lengthSquared() > 1.0E-5;
        }
        return velocity.lengthSquared() > 1.0E-5;
    }

    private boolean isGroundedItem(ItemEntity item, Vec3d velocity) {
        Vec3d to;
        if (item.isOnGround()) {
            return true;
        }
        if (Predictions.mc.world == null) {
            return false;
        }
        Box box = item.getBoundingBox();
        Vec3d from = new Vec3d(item.getX(), box.minY + 0.08, item.getZ());
        BlockHitResult hit = Predictions.mc.world.raycast(new RaycastContext(from, to = new Vec3d(item.getX(), box.minY - 0.16, item.getZ()), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)item));
        boolean blockUnderItem = hit != null && hit.getType() != HitResult.Type.MISS;
        return blockUnderItem && velocity.y > -0.08;
    }

    private boolean isInRange(Entity entity) {
        float maxRange = this.range.getFloat();
        return maxRange <= 0.0f || Predictions.mc.player == null || Predictions.mc.player.squaredDistanceTo(entity) <= (double)(maxRange * maxRange);
    }

    private ProjectileTarget targetFor(Entity entity) {
        ItemEntity item;
        if (entity instanceof EnderPearlEntity) {
            return ProjectileTarget.PEARLS;
        }
        if (entity instanceof TridentEntity) {
            return ProjectileTarget.TRIDENTS;
        }
        if (entity instanceof PersistentProjectileEntity) {
            return ProjectileTarget.ARROWS;
        }
        if (entity instanceof ItemEntity && !(item = (ItemEntity)entity).getStack().isEmpty()) {
            return ProjectileTarget.ITEMS;
        }
        return null;
    }

    private ProjectileProfile profileFor(ProjectileTarget target) {
        return switch (target.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> PROFILE_PEARL;
            case 3 -> PROFILE_ITEM;
            case 1, 2 -> PROFILE_ARROW;
        };
    }

    private static enum ProjectileTarget {
        PEARLS("Pearls"),
        ARROWS("Arrows"),
        TRIDENTS("Tridents"),
        ITEMS("Items");

        private final String settingName;

        private ProjectileTarget(String settingName) {
            this.settingName = settingName;
        }

        private String settingName() {
            return this.settingName;
        }
    }

    private record ProjectileProfile(double drag, double gravity) {
    }

    private record HeldProjectile(ProjectileTarget target, double speed) {
    }

    private record AimRay(Vec3d origin, Vec3d direction) {
    }

    private static final class PredictionParticle {
        private final Identifier texture;
        private Vec3d position;
        private Vec3d motion;
        private final long spawnMs;
        private final long lifetimeMs;
        private final int color;
        private float rotation;
        private final float rotationSpeed;
        private final float scale;

        private PredictionParticle(Identifier texture, Vec3d position, Vec3d motion, long spawnMs, long lifetimeMs, int color, float rotation, double rotationSpeed, float scale) {
            this.texture = texture;
            this.position = position;
            this.motion = motion;
            this.spawnMs = spawnMs;
            this.lifetimeMs = Math.max(1L, lifetimeMs);
            this.color = color;
            this.rotation = rotation;
            this.rotationSpeed = (float)rotationSpeed;
            this.scale = scale;
        }

        private void update(float frameDelta) {
            this.position = this.position.add(this.motion.multiply((double)frameDelta));
            this.motion = this.motion.multiply(Math.pow(0.985, frameDelta)).add(0.0, -0.0018 * (double)frameDelta, 0.0);
            this.rotation += this.rotationSpeed * frameDelta;
        }

        private boolean dead(long now) {
            return now - this.spawnMs >= this.lifetimeMs;
        }

        private float alpha(long now) {
            float progress = MathHelper.clamp((float)((float)(now - this.spawnMs) / (float)this.lifetimeMs), (float)0.0f, (float)1.0f);
            if (progress < 0.18f) {
                return progress / 0.18f;
            }
            if (progress > 0.62f) {
                float out = (progress - 0.62f) / 0.38f;
                return 1.0f - out * out * (3.0f - 2.0f * out);
            }
            return 1.0f;
        }

        private Identifier texture() {
            return this.texture;
        }

        private Vec3d position() {
            return this.position;
        }

        private int color() {
            return this.color;
        }

        private float rotation() {
            return this.rotation;
        }

        private float scale() {
            return this.scale;
        }
    }
}

