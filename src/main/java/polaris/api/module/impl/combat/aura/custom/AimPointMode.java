package polaris.api.module.impl.combat.aura.custom;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.custom.RotationPresetManager;
import polaris.api.module.impl.combat.aura.util.MathUtils;

public final class AimPointMode {
    private static int attackHold;
    private static int targetId;
    private static int pointIndex;
    private static long nextSwitchMs;
    private static boolean lookingAway;
    private static long lookAwayStart;
    private static int lookAwayHoldMs;
    private static long nextLookAwayAt;

    private AimPointMode() {
    }

    public static Angle aim(LivingEntity living, Angle current) {
        Vec3d point;
        Vec3d dir;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || living == null) {
            return current;
        }
        RotationPresetManager pm = RotationPresetManager.resolve();
        long now = System.currentTimeMillis();
        if (targetId != living.getId()) {
            targetId = living.getId();
            attackHold = 0;
            pointIndex = 0;
            nextSwitchMs = 0L;
        }
        if ((dir = (point = AimPointMode.resolveAimPoint(living, pm, now)).subtract(mc.player.getEyePos())).lengthSquared() < 1.0E-8) {
            return current;
        }
        float yaw = (float)Math.toDegrees(Math.atan2(-dir.x, dir.z));
        float pitch = (float)MathHelper.clamp((double)(-Math.toDegrees(Math.atan2(dir.y, Math.hypot(dir.x, dir.z)))), (double)-90.0, (double)90.0);
        if ("Static".equals(pm.smooth)) {
            pitch *= 0.4f;
        } else if ("Locked".equals(pm.smooth)) {
            pitch = 0.0f;
        }
        if (pm.flag2 && AimPointMode.lookAwayActive(now, pm)) {
            pitch = -pm.floatValue23;
        }
        float jy = (float)(Math.cos((double)now / 40.0) * (double)pm.floatValue7) + MathUtils.getRandom(-pm.floatValue7, pm.floatValue7) * 0.5f;
        float jp = (float)(Math.sin((double)now / 70.0) * (double)pm.floatValue8) + MathUtils.getRandom(-pm.floatValue8, pm.floatValue8) * 0.5f;
        float aimYaw = yaw + pm.floatValue15 + jy;
        float aimPitch = MathHelper.clamp((float)(pitch + pm.floatValue16 + jp), (float)pm.floatValue17, (float)pm.floatValue18);
        aimPitch = MathHelper.clamp((float)aimPitch, (float)-90.0f, (float)90.0f);
        boolean attack = AimPointMode.isAttacking(living);
        float[] speeds = AimPointMode.speeds(pm, attack);
        Angle from = current != null ? current : new Angle(mc.player.getYaw(), mc.player.getPitch());
        float dy = MathHelper.wrapDegrees((float)(aimYaw - from.getYaw()));
        float dp = aimPitch - from.getPitch();
        float stepYaw = MathHelper.clamp((float)dy, (float)(-speeds[0]), (float)speeds[0]);
        float stepPitch = MathHelper.clamp((float)dp, (float)(-speeds[1]), (float)speeds[1]);
        return new Angle(from.getYaw() + stepYaw, MathHelper.clamp((float)(from.getPitch() + stepPitch), (float)-90.0f, (float)90.0f));
    }

    private static boolean isAttacking(LivingEntity living) {
        boolean can;
        AuraModule aura = AuraModule.getInstance();
        if (aura == null) {
            return false;
        }
        StrikeManager handler = aura.getAttackHandlerRaw();
        boolean bl = can = handler != null && handler.canAttack(aura.getConfig(), 0) && MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().player.distanceTo((Entity)living) <= aura.attackDistance();
        if (can) {
            attackHold = 2;
        }
        if (attackHold <= 0) {
            return false;
        }
        --attackHold;
        return true;
    }

    private static float[] speeds(RotationPresetManager pm, boolean attack) {
        float pitch;
        float yaw = attack ? pm.floatValue5 : AimPointMode.rand(pm.floatValue, pm.floatValue2);
        float f = pitch = attack ? pm.floatValue6 : AimPointMode.rand(pm.floatValue3, pm.floatValue4);
        if ("Static".equals(pm.smooth)) {
            pitch *= 0.3f;
        }
        return new float[]{yaw, pitch};
    }

    private static float rand(float a, float b) {
        if (b < a) {
            float t = a;
            a = b;
            b = t;
        }
        return a == b ? a : a + ThreadLocalRandom.current().nextFloat() * (b - a);
    }

    private static boolean lookAwayActive(long now, RotationPresetManager pm) {
        long interval = (long)(pm.floatValue24 * 1000.0f);
        if (!lookingAway && now - nextLookAwayAt >= interval) {
            lookingAway = true;
            lookAwayStart = now;
            lookAwayHoldMs = ThreadLocalRandom.current().nextInt(200, 320);
            nextLookAwayAt = now;
        }
        if (lookingAway && now - lookAwayStart >= (long)lookAwayHoldMs) {
            lookingAway = false;
        }
        return lookingAway;
    }

    private static Vec3d resolveAimPoint(LivingEntity living, RotationPresetManager pm, long now) {
        Vec3d base;
        Box box = living.getBoundingBox();
        if (pm.items != null && !pm.items.isEmpty()) {
            base = AimPointMode.multipoint(living, box, pm, now);
        } else {
            base = switch (pm.multipoint == null ? "Multipoint" : pm.multipoint) {
                case "Center" -> box.getCenter();
                case "Eyes" -> new Vec3d(living.getX(), living.getEyeY(), living.getZ());
                case "Closest" -> AimPointMode.closest(box, MinecraftClient.getInstance().player.getEyePos());
                default -> AimPointMode.softBody(box);
            };
        }
        double oscScale = Math.max(0.2, (double)pm.floatValue11);
        double ox = (double)pm.floatValue9 * Math.sin((double)now / (250.0 / oscScale));
        double oy = (double)pm.floatValue10 * Math.cos((double)now / (520.0 / oscScale));
        double sx = 0.0;
        double sz = 0.0;
        if (pm.floatValue12 > 0.001f) {
            Vec3d side = AimPointMode.sideDir(living);
            double amp = (double)pm.floatValue12 * Math.sin((double)now / 300.0);
            sx = side.x * amp;
            sz = side.z * amp;
        }
        Vec3d p = base.add(ox + sx, oy, sz);
        if (pm.floatValue19 > 0.001f) {
            Vec3d vel = living.getVelocity();
            p = p.add(vel.x * (double)pm.floatValue19 * 3.0, 0.0, vel.z * (double)pm.floatValue19 * 3.0);
        }
        return p;
    }

    private static Vec3d softBody(Box box) {
        MinecraftClient mc = MinecraftClient.getInstance();
        double h = MathHelper.clamp((double)(mc.player.getEyeY() - box.minY), (double)0.15, (double)(box.getLengthY() * 0.85));
        Vec3d c = box.getCenter();
        return new Vec3d(c.x, box.minY + h, c.z);
    }

    private static Vec3d closest(Box box, Vec3d eye) {
        return new Vec3d(MathHelper.clamp((double)eye.x, (double)box.minX, (double)box.maxX), MathHelper.clamp((double)eye.y, (double)box.minY, (double)box.maxY), MathHelper.clamp((double)eye.z, (double)box.minZ, (double)box.maxZ));
    }

    private static Vec3d multipoint(LivingEntity living, Box box, RotationPresetManager pm, long now) {
        int n = pm.items.size();
        long dwell = (long)(pm.floatValue14 * 1000.0f / Math.max(0.1f, pm.floatValue22));
        if ("Cycle".equals(pm.cycle)) {
            if (now >= nextSwitchMs) {
                pointIndex = (pointIndex + 1) % n;
                nextSwitchMs = now + dwell;
            }
            return AimPointMode.pointFrom(living, box, pm.items.get(Math.min(pointIndex, n - 1)));
        }
        if ("Random".equals(pm.cycle)) {
            if (now >= nextSwitchMs) {
                pointIndex = ThreadLocalRandom.current().nextInt(n);
                nextSwitchMs = now + dwell;
            }
            return AimPointMode.pointFrom(living, box, pm.items.get(Math.min(pointIndex, n - 1)));
        }
        Vec3d eye = MinecraftClient.getInstance().player.getEyePos();
        Vec3d look = MinecraftClient.getInstance().player.getRotationVec(1.0f).normalize();
        Vec3d best = null;
        double bestAng = Double.MAX_VALUE;
        for (RotationPresetManager.RotationPresetManagerState st : pm.items) {
            Vec3d p = AimPointMode.pointFrom(living, box, st);
            Vec3d d = p.subtract(eye).normalize();
            double ang = Math.acos(MathHelper.clamp((double)look.dotProduct(d), (double)-1.0, (double)1.0));
            if (!(ang < bestAng)) continue;
            bestAng = ang;
            best = p;
        }
        return best != null ? best : box.getCenter();
    }

    private static Vec3d pointFrom(LivingEntity living, Box box, RotationPresetManager.RotationPresetManagerState st) {
        Vec3d side = AimPointMode.sideDir(living);
        double cx = (box.minX + box.maxX) * 0.5;
        double cz = (box.minZ + box.maxZ) * 0.5;
        double w = box.maxX - box.minX;
        double h = box.maxY - box.minY;
        return new Vec3d(cx + side.x * ((double)st.floatValue * w), box.minY + (double)st.floatValue2 * h, cz + side.z * ((double)st.floatValue * w));
    }

    private static Vec3d sideDir(LivingEntity living) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Vec3d d = living.getEntityPos().subtract(mc.player.getEntityPos());
        double len = Math.hypot(d.x, d.z);
        return len < 1.0E-4 ? new Vec3d(1.0, 0.0, 0.0) : new Vec3d(-d.z / len, 0.0, d.x / len);
    }

    public static void reset() {
        attackHold = 0;
        targetId = -1;
        pointIndex = 0;
        nextSwitchMs = 0L;
        lookingAway = false;
    }

    static {
        targetId = -1;
    }
}

