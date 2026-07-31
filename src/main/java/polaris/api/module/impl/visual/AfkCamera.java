package polaris.api.module.impl.visual;

import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.CameraEvent;
import polaris.api.events.impl.CameraPositionEvent;
import polaris.api.events.impl.InputEvent;
import polaris.api.events.impl.KeyEvent;
import polaris.api.events.impl.MouseRotationEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.player.FreeCam;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;

public final class AfkCamera
extends Module {
    private static AfkCamera instance;
    private final NumberSetting delayMinutes = this.register(new NumberSetting("AFK (\u043c\u0438\u043d)", "\u0427\u0435\u0440\u0435\u0437 \u0441\u043a\u043e\u043b\u044c\u043a\u043e \u043c\u0438\u043d\u0443\u0442 \u0431\u0435\u0437\u0434\u0435\u0439\u0441\u0442\u0432\u0438\u044f \u0432\u043a\u043b\u044e\u0447\u0438\u0442\u044c \u043a\u0430\u043c\u0435\u0440\u0443.", 3.0, 1.0, 30.0, 1.0));
    private final NumberSetting orbitSpeed = this.register(new NumberSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0432\u0440\u0430\u0449\u0435\u043d\u0438\u044f \u043a\u0430\u043c\u0435\u0440\u044b (\u0433\u0440\u0430\u0434/\u0441\u0435\u043a).", 8.0, 1.0, 40.0, 0.5));
    private final NumberSetting distance = this.register(new NumberSetting("\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f", "\u0420\u0430\u0434\u0438\u0443\u0441 \u043e\u0440\u0431\u0438\u0442\u044b \u0432\u043e\u043a\u0440\u0443\u0433 \u0438\u0433\u0440\u043e\u043a\u0430.", 5.5, 2.0, 16.0, 0.1));
    private final NumberSetting height = this.register(new NumberSetting("\u0412\u044b\u0441\u043e\u0442\u0430", "\u0421\u043c\u0435\u0449\u0435\u043d\u0438\u0435 \u043a\u0430\u043c\u0435\u0440\u044b \u043f\u043e Y \u043e\u0442\u043d\u043e\u0441\u0438\u0442\u0435\u043b\u044c\u043d\u043e \u0433\u043b\u0430\u0437.", 0.6, -1.5, 4.0, 0.1));
    private final NumberSetting lookPitch = this.register(new NumberSetting("\u041d\u0430\u043a\u043b\u043e\u043d", "\u0414\u043e\u043f\u043e\u043b\u043d\u0438\u0442\u0435\u043b\u044c\u043d\u044b\u0439 \u043d\u0430\u043a\u043b\u043e\u043d \u0432\u0437\u0433\u043b\u044f\u0434\u0430 \u0432\u043d\u0438\u0437 (+).", 8.0, -20.0, 35.0, 1.0));
    private final BooleanSetting hideHud = this.register(new BooleanSetting("\u0421\u043a\u0440\u044b\u0442\u044c HUD", "\u041f\u0440\u044f\u0447\u0435\u0442 HUD / \u0445\u043e\u0442\u0431\u0430\u0440 / \u0431\u043e\u0441\u0441\u0431\u0430\u0440 \u043a\u0430\u043a F1.", true));
    private final BooleanSetting onlyWhenStanding = this.register(new BooleanSetting("\u0422\u043e\u043b\u044c\u043a\u043e \u0441\u0442\u043e\u044f", "\u041d\u0435 \u0437\u0430\u043f\u0443\u0441\u043a\u0430\u0442\u044c \u0435\u0441\u043b\u0438 \u0438\u0433\u0440\u043e\u043a \u0434\u0432\u0438\u0433\u0430\u0435\u0442\u0441\u044f / \u0432 \u0432\u043e\u0437\u0434\u0443\u0445\u0435 / \u0432 GUI.", true));
    private long lastActivityMs;
    private boolean cinematic;
    private boolean savedHideGui;
    private boolean hideGuiTouched;
    private Perspective savedCameraType;
    private long cinematicStartNs;
    private float startOrbitDeg;
    private float fadeIn;
    private long fadeStartNs;
    private Angle lookAngle;
    private float smoothYaw;
    private float smoothPitch;
    private boolean lookInit;

    public AfkCamera() {
        super("AFK Camera", "Cinematic orbit camera after AFK idle time.", ModuleCategory.VISUAL);
        instance = this;
        this.lastActivityMs = System.currentTimeMillis();
    }

    public static AfkCamera getInstance() {
        return instance;
    }

    public static boolean isCinematicActive() {
        return instance != null && instance.isEnabled() && AfkCamera.instance.cinematic;
    }

    public static boolean shouldHideAllHud() {
        return AfkCamera.isCinematicActive() && (Boolean)AfkCamera.instance.hideHud.getValue() != false;
    }

    public static Angle getActiveAngle() {
        AfkCamera cam = instance;
        if (cam == null || !cam.isEnabled() || !cam.cinematic || cam.lookAngle == null) {
            return null;
        }
        return cam.lookAngle;
    }

    @Override
    protected void onEnable() {
        this.resetIdle();
        this.stopCinematic(false);
    }

    @Override
    protected void onDisable() {
        this.stopCinematic(true);
    }

    @SubscribeEvent
    public void onTick(TickEvent.Post event) {
        MinecraftClient mc = event.getClient();
        if (mc.player == null || mc.world == null) {
            this.stopCinematic(true);
            this.resetIdle();
            return;
        }
        FreeCam freeCam = FreeCam.getInstance();
        if (freeCam != null && freeCam.isEnabled()) {
            if (this.cinematic) {
                this.stopCinematic(true);
            }
            this.resetIdle();
            return;
        }
        if (this.cinematic) {
            if (AfkCamera.isPlayerActive(mc) || AfkCamera.hasMovementInput(mc) || mc.currentScreen != null) {
                this.stopCinematic(true);
                this.resetIdle();
                return;
            }
            if (((Boolean)this.hideHud.getValue()).booleanValue() && mc.options != null && !mc.options.hudHidden) {
                mc.options.hudHidden = true;
            }
            return;
        }
        if (AfkCamera.isPlayerActive(mc) || AfkCamera.hasMovementInput(mc) || mc.currentScreen != null) {
            this.resetIdle();
            return;
        }
        if (((Boolean)this.onlyWhenStanding.getValue()).booleanValue() && (!mc.player.isOnGround() || mc.player.hasVehicle() || mc.player.isSwimming() || mc.player.isGliding())) {
            this.resetIdle();
            return;
        }
        long needMs = (long)((Double)this.delayMinutes.getValue() * 60000.0);
        if (System.currentTimeMillis() - this.lastActivityMs >= needMs) {
            this.startCinematic(mc);
        }
    }

    @SubscribeEvent
    public void onKey(KeyEvent event) {
        if (event.action() != 0) {
            if (this.cinematic) {
                this.stopCinematic(true);
            }
            this.resetIdle();
        }
    }

    @SubscribeEvent
    public void onMouse(MouseRotationEvent event) {
        if ((double)Math.abs(event.getCursorDeltaX()) > 0.01 || (double)Math.abs(event.getCursorDeltaY()) > 0.01) {
            if (this.cinematic) {
                this.stopCinematic(true);
            }
            this.resetIdle();
        }
    }

    @SubscribeEvent
    public void onInput(InputEvent event) {
        if ((float)Math.abs(event.forward()) > 0.01f || Math.abs(event.sideways()) > 0.01f || event.getInput().comp_3163() || event.getInput().comp_3164()) {
            if (this.cinematic) {
                this.stopCinematic(true);
            }
            this.resetIdle();
        }
    }

    @SubscribeEvent
    public void onCameraPosition(CameraPositionEvent event) {
        if (!this.cinematic) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            return;
        }
        float pt = mc.getRenderTickCounter() != null ? MathHelper.clamp((float)mc.getRenderTickCounter().getTickProgress(false), (float)0.0f, (float)1.0f) : 1.0f;
        double elapsedSec = (double)(System.nanoTime() - this.cinematicStartNs) / 1.0E9;
        float orbitDeg = this.startOrbitDeg + (float)(elapsedSec * (double)this.orbitSpeed.getFloat());
        double yawRad = Math.toRadians(orbitDeg);
        double radius = (Double)this.distance.getValue();
        double yOff = (Double)this.height.getValue();
        Vec3d focus = mc.player.getCameraPosVec(pt).add(0.0, -0.15, 0.0);
        double cx = focus.x + -Math.sin(yawRad) * radius;
        double cz = focus.z + Math.cos(yawRad) * radius;
        double cy = focus.y + yOff;
        Vec3d orbitPos = new Vec3d(cx, cy, cz);
        double fadeElapsed = (double)(System.nanoTime() - this.fadeStartNs) / 1.0E9;
        this.fadeIn = MathHelper.clamp((float)((float)(fadeElapsed / 1.6)), (float)0.0f, (float)1.0f);
        float fade = AfkCamera.smoothstep(this.fadeIn);
        Vec3d eyes = mc.player.getCameraPosVec(pt);
        Vec3d finalPos = eyes.lerp(orbitPos, (double)fade);
        event.setPos(finalPos);
        double dx = focus.x - finalPos.x;
        double dy = focus.y - finalPos.y;
        double dz = focus.z - finalPos.z;
        double horiz = Math.sqrt(dx * dx + dz * dz);
        float targetYaw = (float)(MathHelper.atan2((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
        float targetPitch = (float)(-(MathHelper.atan2((double)dy, (double)horiz) * 57.29577951308232));
        targetPitch = MathHelper.clamp((float)(targetPitch + this.lookPitch.getFloat()), (float)-89.0f, (float)89.0f);
        if (!this.lookInit) {
            this.smoothYaw = targetYaw;
            this.smoothPitch = targetPitch;
            this.lookInit = true;
        } else {
            float yawDelta = MathHelper.wrapDegrees((float)(targetYaw - this.smoothYaw));
            this.smoothYaw += yawDelta * 0.22f;
            this.smoothPitch += (targetPitch - this.smoothPitch) * 0.22f;
        }
        this.lookAngle = new Angle(this.smoothYaw, this.smoothPitch);
        if (mc.options != null) {
            mc.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        }
    }

    @SubscribeEvent
    public void onCamera(CameraEvent event) {
        if (!this.cinematic || this.lookAngle == null) {
            return;
        }
        event.setAngle(this.lookAngle);
        event.setDistance(0.05f);
        event.setReverseAmount(0.0f);
        event.setCameraClip(true);
        event.setCancelled(true);
    }

    private void startCinematic(MinecraftClient mc) {
        if (this.cinematic || mc.player == null) {
            return;
        }
        this.cinematic = true;
        this.fadeStartNs = this.cinematicStartNs = System.nanoTime();
        this.fadeIn = 0.0f;
        this.startOrbitDeg = mc.player.getYaw() + 180.0f;
        this.lookInit = false;
        this.lookAngle = null;
        if (mc.options != null) {
            this.savedCameraType = mc.options.getPerspective();
            this.savedHideGui = mc.options.hudHidden;
            if (((Boolean)this.hideHud.getValue()).booleanValue()) {
                mc.options.hudHidden = true;
                this.hideGuiTouched = true;
            }
            mc.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        }
    }

    private void stopCinematic(boolean restoreGui) {
        if (!this.cinematic) {
            this.cinematic = false;
            this.lookAngle = null;
            this.lookInit = false;
            this.fadeIn = 0.0f;
            return;
        }
        this.cinematic = false;
        this.lookAngle = null;
        this.lookInit = false;
        this.fadeIn = 0.0f;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) {
            if (restoreGui && this.hideGuiTouched) {
                mc.options.hudHidden = this.savedHideGui;
            }
            if (this.savedCameraType != null) {
                mc.options.setPerspective(this.savedCameraType);
            }
        }
        this.hideGuiTouched = false;
        this.savedCameraType = null;
    }

    private void resetIdle() {
        this.lastActivityMs = System.currentTimeMillis();
    }

    private static boolean isPlayerActive(MinecraftClient mc) {
        if (mc.player == null) {
            return true;
        }
        Vec3d vel = mc.player.getVelocity();
        if (vel.horizontalLengthSquared() > 1.0E-4 || Math.abs(vel.y) > 0.08) {
            return true;
        }
        return mc.player.handSwinging || mc.player.isUsingItem() || mc.player.hurtTime > 0;
    }

    private static boolean hasMovementInput(MinecraftClient mc) {
        if (mc.player == null || mc.player.input == null) {
            return false;
        }
        Vec2f input = mc.player.input.getMovementInput();
        return Math.abs(input.x) > 0.01f || Math.abs(input.y) > 0.01f || mc.player.input.playerInput.comp_3163() || mc.player.input.playerInput.comp_3164();
    }

    private static float smoothstep(float x) {
        x = MathHelper.clamp((float)x, (float)0.0f, (float)1.0f);
        return x * x * (3.0f - 2.0f * x);
    }
}

