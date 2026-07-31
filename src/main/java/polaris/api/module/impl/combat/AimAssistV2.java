package polaris.api.module.impl.combat;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.repository.friend.FriendUtils;

public final class AimAssistV2
extends Module {
    private static AimAssistV2 instance;
    private final NumberSetting distance = this.register(new NumberSetting("Distance", "Max target distance.", 4.0, 0.5, 6.0, 0.1));
    private final BooleanSetting changeX = this.register(new BooleanSetting("Change X", "Assist horizontal (yaw).", true));
    private final NumberSetting accelX = this.register(new NumberSetting("Accel X", "Yaw acceleration when moving toward target.", 1.75, 0.1, 5.0, 0.05));
    private final NumberSetting decelX = this.register(new NumberSetting("Decel X", "Yaw deceleration when moving away.", 0.4, 0.1, 5.0, 0.05));
    private final NumberSetting rangeX = this.register(new NumberSetting("Diff Range X", "Min yaw error (\u00b0) before assist engages.", 20.0, 0.0, 100.0, 5.0));
    private final BooleanSetting changeY = this.register(new BooleanSetting("Change Y", "Assist vertical (pitch).", false));
    private final NumberSetting accelY = this.register(new NumberSetting("Accel Y", "Pitch acceleration toward target.", 1.25, 0.1, 5.0, 0.05));
    private final NumberSetting decelY = this.register(new NumberSetting("Decel Y", "Pitch deceleration away from target.", 0.75, 0.1, 5.0, 0.05));
    private final NumberSetting rangeY = this.register(new NumberSetting("Diff Range Y", "Min pitch error (\u00b0) before assist engages.", 20.0, 0.0, 100.0, 5.0));
    private final MultiModeSetting targets = this.register(new MultiModeSetting("Targets", "Who to aim at.", new String[]{"Players", "Hostile", "Peaceful", "Naked"}, "Players"));
    private final BooleanSetting safeTarget = this.register(new BooleanSetting("Safe Target", "Ignore friends / team.", true));
    private final BooleanSetting moveFix = this.register(new BooleanSetting("Move Fix", "Correct movement to look direction while assisting.", true));
    private LivingEntity currentTarget;
    private double lastYawStep;
    private double lastPitchStep;
    private long lastNs;

    public AimAssistV2() {
        super("AimAssistV2", "Zenith multiply-style aim assist.", ModuleCategory.COMBAT);
        instance = this;
        this.accelX.visibleWhen(this.changeX::getValue);
        this.decelX.visibleWhen(this.changeX::getValue);
        this.rangeX.visibleWhen(this.changeX::getValue);
        this.accelY.visibleWhen(this.changeY::getValue);
        this.decelY.visibleWhen(this.changeY::getValue);
        this.rangeY.visibleWhen(this.changeY::getValue);
    }

    public static AimAssistV2 getInstance() {
        return instance;
    }

    public LivingEntity getTarget() {
        return this.isEnabled() ? this.currentTarget : null;
    }

    @Override
    protected void onDisable() {
        this.currentTarget = null;
        this.lastYawStep = 0.0;
        this.lastPitchStep = 0.0;
        this.lastNs = 0L;
    }

    @Override
    public void onTick(MinecraftClient client) {
        this.update(client);
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (event.getLayer() == DrawEvent.Layer.GAME) {
            this.update(MinecraftClient.getInstance());
        }
    }

    private void update(MinecraftClient client) {
        double step;
        double factor;
        if (client == null || client.player == null || client.world == null) {
            this.currentTarget = null;
            return;
        }
        if (client.currentScreen != null) {
            return;
        }
        long now = System.nanoTime();
        double frame = this.lastNs > 0L ? (double)(now - this.lastNs) / 1.66666667E7 : 1.0;
        frame = MathHelper.clamp((double)frame, (double)0.25, (double)3.0);
        this.lastNs = now;
        this.currentTarget = this.findTarget(client);
        if (this.currentTarget == null) {
            this.lastYawStep *= 0.5;
            this.lastPitchStep *= 0.5;
            return;
        }
        Vec3d aimPoint = this.currentTarget.getBoundingBox().getCenter();
        Vec3d eye = client.player.getEyePos();
        double[] desired = AimAssistV2.rotationsTo(eye, aimPoint);
        float curYaw = client.player.getYaw();
        float curPitch = client.player.getPitch();
        float dyaw = MathHelper.wrapDegrees((float)((float)desired[0] - curYaw));
        float dpitch = (float)desired[1] - curPitch;
        if (((Boolean)this.changeX.getValue()).booleanValue() && Math.abs(dyaw) > this.rangeX.getFloat()) {
            factor = AimAssistV2.multiplyFactor(this.lastYawStep, dyaw, this.accelX.getFloat(), Math.abs(dyaw) < 40.0f ? this.decelX.getFloat() : 1.0f);
            step = (double)dyaw * 0.08 * factor * frame;
            step = AimAssistV2.clampStep(step, this.lastYawStep, 2.5 + (double)this.accelX.getFloat());
            this.lastYawStep = step = AimAssistV2.clampToRemaining(step, dyaw);
            client.player.setYaw(curYaw + (float)step);
        } else {
            this.lastYawStep *= 0.4;
        }
        if (((Boolean)this.changeY.getValue()).booleanValue() && Math.abs(dpitch) > this.rangeY.getFloat()) {
            factor = AimAssistV2.multiplyFactor(this.lastPitchStep, dpitch, this.accelY.getFloat(), this.decelY.getFloat());
            step = (double)dpitch * 0.08 * factor * frame;
            step = AimAssistV2.clampStep(step, this.lastPitchStep, 2.0 + (double)this.accelY.getFloat());
            this.lastPitchStep = step = AimAssistV2.clampToRemaining(step, dpitch);
            client.player.setPitch(MathHelper.clamp((float)(curPitch + (float)step), (float)-90.0f, (float)90.0f));
        } else {
            this.lastPitchStep *= 0.4;
        }
        if (((Boolean)this.moveFix.getValue()).booleanValue()) {
            client.player.headYaw = client.player.getYaw();
        }
    }

    private static double multiplyFactor(double currentStep, float neededDelta, float accel, float decel) {
        boolean sameDir = Math.signum(currentStep) == (double)Math.signum(neededDelta) || Math.abs(currentStep) < 1.0E-4;
        return sameDir ? (double)accel : (double)decel;
    }

    private static double clampStep(double step, double previous, double maxDeltaChange) {
        double diff = step - previous;
        if (Math.abs(diff) > maxDeltaChange) {
            step = previous + Math.signum(diff) * maxDeltaChange;
        }
        return step;
    }

    private static double clampToRemaining(double step, float remaining) {
        if (Math.signum(step) != (double)Math.signum(remaining) && (double)Math.abs(remaining) > 0.001) {
            return 0.0;
        }
        if (Math.abs(step) > (double)Math.abs(remaining)) {
            return remaining;
        }
        return step;
    }

    private LivingEntity findTarget(MinecraftClient client) {
        double maxDist = (Double)this.distance.getValue();
        LivingEntity best = null;
        double bestScore = Double.MAX_VALUE;
        Vec3d eye = client.player.getEyePos();
        for (Entity entity : client.world.getEntities()) {
            double[] rot;
            float yawDiff;
            double score;
            double dist;
            LivingEntity living;
            if (!(entity instanceof LivingEntity) || !this.isValid(client, living = (LivingEntity)entity) || (dist = (double)client.player.distanceTo((Entity)living)) > maxDist || dist < 0.4 || !((score = dist + (double)(yawDiff = Math.abs(MathHelper.wrapDegrees((float)((float)(rot = AimAssistV2.rotationsTo(eye, living.getBoundingBox().getCenter()))[0] - client.player.getYaw())))) * 0.02) < bestScore)) continue;
            bestScore = score;
            best = living;
        }
        return best;
    }

    private boolean isValid(MinecraftClient client, LivingEntity e) {
        if (e == client.player || !e.isAlive()) {
            return false;
        }
        if (e instanceof PlayerEntity) {
            boolean naked;
            PlayerEntity player = (PlayerEntity)e;
            if (!this.targets.isSelected("Players") && !this.targets.isSelected("Naked")) {
                return false;
            }
            if (((Boolean)this.safeTarget.getValue()).booleanValue() && FriendUtils.isFriend((Entity)player)) {
                return false;
            }
            boolean bl = naked = !player.hasStackEquipped(EquipmentSlot.HEAD) && !player.hasStackEquipped(EquipmentSlot.CHEST) && !player.hasStackEquipped(EquipmentSlot.LEGS) && !player.hasStackEquipped(EquipmentSlot.FEET);
            if (this.targets.isSelected("Naked") && !this.targets.isSelected("Players")) {
                return naked;
            }
            return this.targets.isSelected("Players") || this.targets.isSelected("Naked") && naked;
        }
        if (e instanceof AnimalEntity) {
            return this.targets.isSelected("Peaceful");
        }
        if (e instanceof MobEntity) {
            return this.targets.isSelected("Hostile");
        }
        return false;
    }

    private static double[] rotationsTo(Vec3d from, Vec3d to) {
        double dx = to.x - from.x;
        double dy = to.y - from.y;
        double dz = to.z - from.z;
        double dist = Math.sqrt(dx * dx + dz * dz);
        double yaw = Math.toDegrees(Math.atan2(dz, dx)) - 90.0;
        double pitch = -Math.toDegrees(Math.atan2(dy, dist));
        return new double[]{yaw, pitch};
    }
}

