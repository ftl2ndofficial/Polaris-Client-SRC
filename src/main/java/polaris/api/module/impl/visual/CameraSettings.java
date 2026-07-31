package polaris.api.module.impl.visual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.CameraEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.player.FreeLook;
import polaris.api.module.impl.visual.Animations;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;

public class CameraSettings
extends Module {
    private static CameraSettings instance;
    private final BooleanSetting clipThroughBlocks = this.register(new BooleanSetting("\u0421\u043a\u0432\u043e\u0437\u044c \u0431\u043b\u043e\u043a\u0438", "\u041a\u0430\u043c\u0435\u0440\u0430 \u043f\u0440\u043e\u0445\u043e\u0434\u0438\u0442 \u0441\u043a\u0432\u043e\u0437\u044c \u0431\u043b\u043e\u043a\u0438 \u0432 3-\u043c \u043b\u0438\u0446\u0435.", true));
    private final NumberSetting distance = this.register(new NumberSetting("\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f F5", "\u0420\u0430\u0441\u0441\u0442\u043e\u044f\u043d\u0438\u0435 \u043a\u0430\u043c\u0435\u0440\u044b \u0432 \u0442\u0440\u0435\u0442\u044c\u0435\u043c \u043b\u0438\u0446\u0435.", 4.0, 1.0, 12.0, 0.1));
    private final NumberSetting smoothSpeed = this.register(new NumberSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c F5", "\u0411\u0430\u0437\u043e\u0432\u0430\u044f \u0441\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0430\u043d\u0438\u043c\u0430\u0446\u0438\u0438 F5 (\u0432\u043a\u043b/\u0432\u044b\u043a\u043b \u2014 \u0432 \u043c\u043e\u0434\u0443\u043b\u0435 Animations).", 0.14, 0.04, 0.5, 0.01));
    private final BooleanSetting worldTransition = this.register(new BooleanSetting("\u0410\u043d\u0438\u043c\u0430\u0446\u0438\u044f \u043c\u0438\u0440\u0430", "\u041d\u0430\u043a\u043b\u043e\u043d \u043a\u0430\u043c\u0435\u0440\u044b \u0432\u043d\u0438\u0437 \u043f\u0440\u0438 \u0441\u043c\u0435\u043d\u0435 \u043c\u0438\u0440\u0430 / \u0432\u044b\u0445\u043e\u0434\u0435.", true));
    private final NumberSetting transitionSpeed = this.register(new NumberSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u043f\u0435\u0440\u0435\u0445\u043e\u0434\u0430", "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0430\u043d\u0438\u043c\u0430\u0446\u0438\u0438 \u043d\u0430\u043a\u043b\u043e\u043d\u0430 \u043a\u0430\u043c\u0435\u0440\u044b.", 0.12, 0.03, 0.4, 0.01));
    private float smoothDistance;
    private float smoothReverse;
    private float switchPunch;
    private Perspective lastType;
    private float transitionProgress;
    private boolean hadWorld;
    private boolean transitionActive;

    public CameraSettings() {
        super("Camera Settings", "Custom F5 distance, smooth perspective and world transition.", ModuleCategory.VISUAL);
        instance = this;
        this.setEnabled(true);
    }

    public static CameraSettings getInstance() {
        return instance;
    }

    @Override
    protected void onEnable() {
        Perspective type;
        MinecraftClient mc = MinecraftClient.getInstance();
        this.lastType = type = CameraSettings.currentType(mc);
        this.smoothDistance = this.targetDistance(type);
        this.smoothReverse = this.targetReverse(type);
        this.switchPunch = 0.0f;
        this.transitionProgress = 0.0f;
        this.hadWorld = mc.world != null;
        this.transitionActive = false;
    }

    @Override
    protected void onDisable() {
        this.smoothDistance = 0.0f;
        this.smoothReverse = 0.0f;
        this.switchPunch = 0.0f;
        this.transitionProgress = 0.0f;
        this.transitionActive = false;
        this.lastType = null;
    }

    @SubscribeEvent
    public void onCamera(CameraEvent event) {
        Angle angle;
        boolean needCustom;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null) {
            return;
        }
        this.updateTransition(mc);
        Perspective type = CameraSettings.currentType(mc);
        if (this.lastType == null) {
            this.lastType = type;
        }
        if (type != this.lastType) {
            if (CameraSettings.smoothF5()) {
                this.switchPunch = 1.0f;
                if (!CameraSettings.isThird(this.lastType) || !CameraSettings.isThird(type) || this.targetReverse(this.lastType) == this.targetReverse(type)) {
                    if (!CameraSettings.isThird(this.lastType) && CameraSettings.isThird(type)) {
                        this.smoothDistance = Math.min(this.smoothDistance, 0.15f);
                        this.smoothReverse = this.targetReverse(type);
                    } else if (CameraSettings.isThird(this.lastType) && !CameraSettings.isThird(type)) {
                        // empty if block
                    }
                }
            } else {
                this.smoothDistance = this.targetDistance(type);
                this.smoothReverse = this.targetReverse(type);
            }
            this.lastType = type;
        }
        float targetDist = this.targetDistance(type);
        float targetRev = this.targetReverse(type);
        if (CameraSettings.smoothF5()) {
            float factor = MathHelper.clamp((float)(this.smoothSpeed.getFloat() * Animations.perspectiveRate()), (float)0.02f, (float)1.0f);
            float distFactor = factor * (1.0f + this.switchPunch * 0.35f);
            float revFactor = factor * 0.85f;
            this.smoothDistance += (targetDist - this.smoothDistance) * distFactor;
            this.smoothReverse += (targetRev - this.smoothReverse) * revFactor;
            this.switchPunch += (0.0f - this.switchPunch) * Math.min(1.0f, factor * 1.6f);
            if (Math.abs(targetDist - this.smoothDistance) < 0.01f) {
                this.smoothDistance = targetDist;
            }
            if (Math.abs(targetRev - this.smoothReverse) < 0.005f) {
                this.smoothReverse = targetRev;
            }
            if (this.switchPunch < 0.01f) {
                this.switchPunch = 0.0f;
            }
        } else {
            this.smoothDistance = targetDist;
            this.smoothReverse = targetRev;
            this.switchPunch = 0.0f;
        }
        float punchBoost = this.switchPunch * Math.max(0.35f, this.distance.getFloat() * 0.18f);
        float finalDistance = Math.max(0.0f, this.smoothDistance + punchBoost);
        boolean bl = needCustom = finalDistance > 0.04f || this.smoothReverse > 0.01f || CameraSettings.isThird(type);
        if (!needCustom) {
            return;
        }
        event.setCameraClip((Boolean)this.clipThroughBlocks.getValue());
        event.setDistance(Math.max(0.05f, finalDistance));
        event.setReverseAmount(MathHelper.clamp((float)this.smoothReverse, (float)0.0f, (float)1.0f));
        Angle freeAngle = FreeLook.getActiveAngle();
        if (freeAngle != null) {
            event.setAngle(freeAngle);
        } else {
            event.setAngle(new Angle(mc.player.getYaw(), mc.player.getPitch()));
        }
        if (((Boolean)this.worldTransition.getValue()).booleanValue() && this.transitionProgress > 0.001f && (angle = event.getAngle()) != null) {
            float tilted = angle.getPitch() + (90.0f - angle.getPitch()) * this.transitionProgress;
            event.setAngle(new Angle(angle.getYaw(), tilted));
        }
        event.setCancelled(true);
    }

    @Override
    public void onTick(MinecraftClient client) {
        this.updateTransition(client);
    }

    private void updateTransition(MinecraftClient mc) {
        float target;
        boolean hasWorld;
        if (!((Boolean)this.worldTransition.getValue()).booleanValue() || mc == null) {
            this.transitionProgress = 0.0f;
            this.transitionActive = false;
            this.hadWorld = mc != null && mc.world != null;
            return;
        }
        boolean bl = hasWorld = mc.world != null && mc.player != null;
        if (this.hadWorld && !hasWorld) {
            this.transitionActive = true;
            this.transitionProgress = 1.0f;
        } else if (!this.hadWorld && hasWorld) {
            this.transitionActive = true;
            this.transitionProgress = 1.0f;
        }
        this.hadWorld = hasWorld;
        if (!hasWorld) {
            return;
        }
        boolean focused = mc.isWindowFocused();
        float f = target = this.transitionActive || !focused ? 1.0f : 0.0f;
        if (focused && this.transitionProgress > 0.95f) {
            this.transitionActive = false;
            target = 0.0f;
        }
        float factor = MathHelper.clamp((float)this.transitionSpeed.getFloat(), (float)0.01f, (float)1.0f);
        this.transitionProgress += (target - this.transitionProgress) * factor;
        if (Math.abs(target - this.transitionProgress) < 0.01f) {
            this.transitionProgress = target;
        }
    }

    public static float applyTransitionPitch(float pitch) {
        CameraSettings settings = instance;
        if (settings == null || !settings.isEnabled() || !((Boolean)settings.worldTransition.getValue()).booleanValue()) {
            return pitch;
        }
        float progress = settings.transitionProgress;
        if (progress <= 0.001f) {
            return pitch;
        }
        return pitch + (90.0f - pitch) * progress;
    }

    public static boolean isAnimatingDetached() {
        CameraSettings settings = instance;
        return settings != null && settings.isEnabled() && settings.smoothDistance > 0.04f;
    }

    private static boolean smoothF5() {
        return Animations.perspectiveEnabled();
    }

    private float targetDistance(Perspective type) {
        return CameraSettings.isThird(type) ? this.distance.getFloat() : 0.0f;
    }

    private float targetReverse(Perspective type) {
        return type == Perspective.THIRD_PERSON_FRONT ? 1.0f : 0.0f;
    }

    private static boolean isThird(Perspective type) {
        return type != null && !type.isFirstPerson();
    }

    private static Perspective currentType(MinecraftClient mc) {
        if (mc == null || mc.options == null) {
            return Perspective.FIRST_PERSON;
        }
        return mc.options.getPerspective();
    }
}

