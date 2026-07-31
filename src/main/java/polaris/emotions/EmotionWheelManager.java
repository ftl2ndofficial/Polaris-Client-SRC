package polaris.emotions;

import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.model.ModelPart;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.KeyEvent;
import polaris.api.events.impl.MouseRotationEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.impl.visual.Emotions;
import polaris.api.settings.bind.KeyBind;
import polaris.emotions.EmotionType;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class EmotionWheelManager {
    private static final float FADE_IN_MS = 280.0f;
    private static final float FADE_OUT_MS = 320.0f;
    private static final EmotionType[] EMOTIONS = EmotionType.values();
    private static final int SLOT_COUNT = EMOTIONS.length;
    private static EmotionWheelManager instance;
    private final Map<UUID, ActiveEmotion> activeEmotions = new ConcurrentHashMap<UUID, ActiveEmotion>();
    private boolean wheelOpen;
    private float wheelAnim;
    private float wheelAnimTarget;
    private long lastAnimMs;
    private final float[] slotHover = new float[SLOT_COUNT];
    private double cursorX;
    private double cursorY;
    private int stickySlot = -1;
    private EmotionType hovered;
    private EmotionType previewEmotion = EmotionType.HELLO;
    private long previewStartedAtMs;

    private EmotionWheelManager() {
    }

    public static EmotionWheelManager create() {
        instance = new EmotionWheelManager();
        return instance;
    }

    public static EmotionWheelManager getInstance() {
        return instance;
    }

    public boolean isWheelOpen() {
        return this.wheelOpen || this.wheelAnim > 0.01f;
    }

    @SubscribeEvent
    public void onKey(KeyEvent event) {
        Emotions module = Emotions.getInstance();
        if (module == null || !module.isEnabled()) {
            return;
        }
        int openKey = ((KeyBind)module.getWheelBind().getValue()).getCode();
        if (openKey < 0 || event.key() != openKey || event.type() != InputUtil.Type.KEYSYM) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (event.action() == 1) {
            if (mc.player != null && mc.world != null && mc.currentScreen == null) {
                this.openWheel();
            }
        } else if (event.action() == 0 && this.wheelOpen) {
            EmotionType pick = this.hovered;
            this.closeWheel(false);
            if (pick != null) {
                this.playSelectedEmotion(pick);
            }
        }
    }

    @SubscribeEvent
    public void onMouse(MouseRotationEvent event) {
        if (!this.wheelOpen) {
            return;
        }
        this.cursorX += (double)event.getCursorDeltaX() * 0.85;
        this.cursorY += (double)event.getCursorDeltaY() * 0.85;
        double max = 160.0;
        double len = Math.hypot(this.cursorX, this.cursorY);
        if (len > max) {
            this.cursorX = this.cursorX / len * max;
            this.cursorY = this.cursorY / len * max;
        }
        event.setCancelled(true);
    }

    @SubscribeEvent
    public void onTick(TickEvent.Post event) {
        Emotions module = Emotions.getInstance();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (module == null || !module.isEnabled()) {
            this.closeWheel(true);
            this.stopLocalEmotion();
            return;
        }
        if (mc.player == null || mc.world == null) {
            this.closeWheel(true);
            this.stopLocalEmotion();
            return;
        }
        if (mc.currentScreen != null && this.wheelOpen) {
            this.closeWheel(true);
        }
        Iterator<Map.Entry<UUID, ActiveEmotion>> it = this.activeEmotions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, ActiveEmotion> entry = it.next();
            if (!entry.getValue().isExpired()) continue;
            if (entry.getValue().local && mc.player.getUuid().equals(entry.getKey())) {
                mc.options.setPerspective(entry.getValue().previousCameraType);
            }
            it.remove();
        }
    }

    @SubscribeEvent
    public void onDraw(DrawEvent event) {
        if (event.getLayer() != DrawEvent.Layer.GAME) {
            return;
        }
        long now = System.currentTimeMillis();
        float dt = this.lastAnimMs == 0L ? 0.016f : MathHelper.clamp((float)((float)(now - this.lastAnimMs) / 1000.0f), (float)0.001f, (float)0.05f);
        this.lastAnimMs = now;
        this.wheelAnimTarget = this.wheelOpen ? 1.0f : 0.0f;
        this.wheelAnim = EmotionWheelManager.approach(this.wheelAnim, this.wheelAnimTarget, dt, 10.0f);
        if (this.wheelAnim <= 0.001f && !this.wheelOpen) {
            return;
        }
        this.updateHoverStable();
        for (int i = 0; i < SLOT_COUNT; ++i) {
            float target = this.stickySlot == i ? 1.0f : 0.0f;
            this.slotHover[i] = EmotionWheelManager.approach(this.slotHover[i], target, dt, 14.0f);
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getWindow() == null) {
            return;
        }
        this.drawWheel(event);
    }

    public void closeWheel() {
        this.closeWheel(true);
    }

    public void closeWheel(boolean force) {
        this.wheelOpen = false;
        if (force) {
            this.hovered = null;
            this.stickySlot = -1;
        }
    }

    public void openFromModule() {
        Emotions module = Emotions.getInstance();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (module == null || !module.isEnabled()) {
            return;
        }
        if (mc.player == null || mc.world == null || mc.currentScreen != null) {
            return;
        }
        this.openWheel();
    }

    public void setPreviewEmotion(EmotionType emotionType) {
        if (emotionType == null) {
            return;
        }
        if (this.previewEmotion != emotionType) {
            this.previewEmotion = emotionType;
            this.previewStartedAtMs = System.currentTimeMillis();
        }
    }

    public EmotionType getPreviewEmotion() {
        return this.previewEmotion;
    }

    public void playSelectedEmotion(EmotionType emotionType) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || emotionType == null) {
            return;
        }
        this.startEmotion((PlayerEntity)mc.player, emotionType, true, System.currentTimeMillis());
    }

    public void applyToModel(PlayerEntityRenderState state, ModelPart head, ModelPart hat, ModelPart body, ModelPart rightArm, ModelPart leftArm, ModelPart rightLeg, ModelPart leftLeg) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null) {
            return;
        }
        Entity entity = mc.world.getEntityById(state.id);
        if (!(entity instanceof PlayerEntity)) {
            return;
        }
        PlayerEntity player = (PlayerEntity)entity;
        EmotionType type = null;
        float blend = 0.0f;
        long startedAt = 0L;
        ActiveEmotion active = this.activeEmotions.get(player.getUuid());
        if (active != null) {
            type = active.type;
            blend = active.getBlend();
            startedAt = active.startedAt;
        } else if (this.isWheelOpen() && mc.player != null && player == mc.player && this.hovered != null) {
            type = this.hovered;
            startedAt = this.previewStartedAtMs;
            blend = MathHelper.clamp((float)(this.wheelAnim * 0.85f), (float)0.0f, (float)1.0f);
        }
        if (type == null || blend <= 0.001f) {
            return;
        }
        long elapsed = Math.max(0L, System.currentTimeMillis() - startedAt);
        boolean hands = EmotionWheelManager.canAnimateHands(player);
        switch (type) {
            case DEB: {
                this.poseDeb(blend, hands, head, rightArm, leftArm);
                break;
            }
            case FLOSS: {
                this.poseFloss(blend, elapsed, hands, body, rightArm, leftArm, rightLeg, leftLeg);
                break;
            }
            case MASTURBATE: {
                this.poseMasturbate(blend, elapsed, hands, player, body, rightArm, leftArm, rightLeg, leftLeg);
                break;
            }
            case HELLO: {
                this.poseHello(blend, elapsed, hands, rightArm);
                break;
            }
            case GET_GRIDDY: {
                this.poseGriddy(blend, elapsed, hands, head, body, rightArm, leftArm, rightLeg, leftLeg);
                break;
            }
            case HAPPY: {
                this.poseHappy(blend, hands, rightArm, leftArm);
            }
        }
        hat.pitch = head.pitch;
        hat.yaw = head.yaw;
        hat.roll = head.roll;
    }

    private void openWheel() {
        this.wheelOpen = true;
        this.cursorX = 0.0;
        this.cursorY = 0.0;
        this.stickySlot = -1;
        this.hovered = null;
        this.previewEmotion = EmotionType.HELLO;
        this.previewStartedAtMs = System.currentTimeMillis();
        this.lastAnimMs = System.currentTimeMillis();
    }

    private void updateHoverStable() {
        double len = Math.hypot(this.cursorX, this.cursorY);
        if (len < 28.0) {
            this.hovered = this.stickySlot >= 0 && this.stickySlot < SLOT_COUNT ? EMOTIONS[this.stickySlot] : null;
            return;
        }
        double ang = Math.atan2(this.cursorY, this.cursorX);
        double deg = Math.toDegrees(ang);
        double fromTop = deg + 90.0;
        if (fromTop < 0.0) {
            fromTop += 360.0;
        }
        if (fromTop >= 360.0) {
            fromTop -= 360.0;
        }
        float sector = 360.0f / (float)SLOT_COUNT;
        int raw = (int)Math.floor(fromTop / (double)sector + 1.0E-4);
        raw = MathHelper.clamp((int)raw, (int)0, (int)(SLOT_COUNT - 1));
        if (this.stickySlot < 0) {
            this.stickySlot = raw;
        } else if (raw != this.stickySlot) {
            double dSticky;
            double centerOfRaw = (double)((float)raw * sector) + (double)sector * 0.5;
            double centerOfSticky = (double)((float)this.stickySlot * sector) + (double)sector * 0.5;
            double dRaw = EmotionWheelManager.angularDist(fromTop, centerOfRaw);
            if (dRaw + 8.0 < (dSticky = EmotionWheelManager.angularDist(fromTop, centerOfSticky))) {
                this.stickySlot = raw;
            }
        }
        if (this.stickySlot >= 0 && this.stickySlot < SLOT_COUNT) {
            this.hovered = EMOTIONS[this.stickySlot];
            this.setPreviewEmotion(this.hovered);
        } else {
            this.hovered = null;
        }
    }

    private void drawWheel(DrawEvent event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        float guiW = mc.getWindow().getScaledWidth();
        float guiH = mc.getWindow().getScaledHeight();
        float anim = EmotionWheelManager.easeOutCubic(MathHelper.clamp((float)this.wheelAnim, (float)0.0f, (float)1.0f));
        Render2D.beginFrame(event.getGraphics());
        Render2D.rect(0.0f, 0.0f, Render2D.guiToFixed(guiW), Render2D.guiToFixed(guiH), 0.0f, EmotionWheelManager.withAlpha(-16777216, 0.45f * anim));
        float cx = guiW * 0.5f;
        float cy = guiH * 0.5f;
        float fcx = Render2D.guiToFixed(cx);
        float fcy = Render2D.guiToFixed(cy);
        float ringR = 118.0f * (0.7f + 0.3f * anim);
        float slotBase = 46.0f;
        float hubR = 58.0f;
        float outerSize = (ringR + slotBase + 14.0f) * 2.0f;
        Render2D.rect(Render2D.guiToFixed(cx - outerSize / 2.0f), Render2D.guiToFixed(cy - outerSize / 2.0f), Render2D.guiToFixed(outerSize), Render2D.guiToFixed(outerSize), Render2D.guiToFixed(outerSize / 2.0f), EmotionWheelManager.withAlpha(-15591908, 0.72f * anim));
        float hubSize = hubR * 2.0f;
        Render2D.rect(Render2D.guiToFixed(cx - hubR), Render2D.guiToFixed(cy - hubR), Render2D.guiToFixed(hubSize), Render2D.guiToFixed(hubSize), Render2D.guiToFixed(hubR), EmotionWheelManager.withAlpha(-14933460, 0.95f * anim));
        Render2D.rect(Render2D.guiToFixed(cx - hubR + 6.0f), Render2D.guiToFixed(cy - hubR + 6.0f), Render2D.guiToFixed(hubSize - 12.0f), Render2D.guiToFixed(hubSize - 12.0f), Render2D.guiToFixed(hubR - 6.0f), EmotionWheelManager.withAlpha(-14340806, 0.95f * anim));
        String hubText = this.hovered != null ? this.hovered.getLocalized() : "\u042d\u043c\u043e\u0446\u0438\u0438";
        float hubTw = Render2D.textWidth(FontType.SEMIBOLD, hubText, 15.0f);
        Render2D.text(FontType.SEMIBOLD, hubText, fcx - hubTw / 2.0f, fcy - Render2D.guiToFixed(7.0f), 15.0f, EmotionWheelManager.withAlpha(-1, anim));
        for (int i = 0; i < SLOT_COUNT; ++i) {
            float hover = this.slotHover[i];
            double ang = Math.toRadians(-90.0 + (double)i * (360.0 / (double)SLOT_COUNT));
            float sx = cx + (float)Math.cos(ang) * ringR;
            float sy = cy + (float)Math.sin(ang) * ringR;
            float r = slotBase * (0.92f + 0.18f * hover) * (0.85f + 0.15f * anim);
            float size = r * 2.0f;
            int plate = EmotionWheelManager.lerpColor(-14538701, -12750880, hover);
            Render2D.rect(Render2D.guiToFixed(sx - r), Render2D.guiToFixed(sy - r), Render2D.guiToFixed(size), Render2D.guiToFixed(size), Render2D.guiToFixed(r), EmotionWheelManager.withAlpha(plate, anim));
            if (hover > 0.02f) {
                float gr = r + 5.0f * hover;
                Render2D.rect(Render2D.guiToFixed(sx - gr), Render2D.guiToFixed(sy - gr), Render2D.guiToFixed(gr * 2.0f), Render2D.guiToFixed(gr * 2.0f), Render2D.guiToFixed(gr), EmotionWheelManager.withAlpha(-10777345, anim * hover * 0.22f));
            }
            EmotionType type = EMOTIONS[i];
            float icon = r * (1.15f + 0.2f * hover);
            Render2D.image(type.getTexture(), Render2D.guiToFixed(sx - icon / 2.0f), Render2D.guiToFixed(sy - icon / 2.0f), Render2D.guiToFixed(icon), Render2D.guiToFixed(icon), 0.0f, EmotionWheelManager.withAlpha(-1, anim * (0.7f + 0.3f * hover)));
        }
        String title = "\u0412\u044b\u0431\u0435\u0440\u0438 \u043d\u0443\u0436\u043d\u0443\u044e \u044d\u043c\u043e\u0446\u0438\u044e";
        String sub = "\u041e\u0442\u043f\u0443\u0441\u0442\u0438 \u043a\u043b\u0430\u0432\u0438\u0448\u0443 \u0447\u0442\u043e\u0431\u044b \u043f\u0440\u0438\u043c\u0435\u043d\u0438\u0442\u044c";
        float titleY = cy - ringR - slotBase - 36.0f - 24.0f * (1.0f - anim);
        float tw = Render2D.textWidth(FontType.SEMIBOLD, title, 20.0f);
        Render2D.text(FontType.SEMIBOLD, title, fcx - tw / 2.0f, Render2D.guiToFixed(titleY), 20.0f, EmotionWheelManager.withAlpha(-1, anim));
        float sw = Render2D.textWidth(FontType.REGULAR, sub, 13.0f);
        Render2D.text(FontType.REGULAR, sub, fcx - sw / 2.0f, Render2D.guiToFixed(titleY + 18.0f), 13.0f, EmotionWheelManager.withAlpha(-5720892, anim));
        float mx = (float)((double)cx + this.cursorX);
        float my = (float)((double)cy + this.cursorY);
        Render2D.rect(Render2D.guiToFixed(mx - 3.5f), Render2D.guiToFixed(my - 3.5f), Render2D.guiToFixed(7.0f), Render2D.guiToFixed(7.0f), Render2D.guiToFixed(3.5f), EmotionWheelManager.withAlpha(-1, anim * 0.9f));
        Render2D.flush();
    }

    private void poseDeb(float b, boolean hands, ModelPart head, ModelPart rightArm, ModelPart leftArm) {
        if (hands) {
            EmotionWheelManager.armXZ(rightArm, b, -0.7f, -2.0f);
            EmotionWheelManager.armXZ(leftArm, b, -0.7f, -2.0f);
        }
        head.pitch = MathHelper.lerp((float)b, (float)head.pitch, (float)0.7f);
        head.yaw = MathHelper.lerp((float)b, (float)head.yaw, (float)0.5f);
        head.roll = MathHelper.lerp((float)b, (float)head.roll, (float)0.0f);
    }

    private void poseFloss(float b, long t, boolean hands, ModelPart body, ModelPart rightArm, ModelPart leftArm, ModelPart rightLeg, ModelPart leftLeg) {
        float action = EmotionWheelManager.tri(t, 250L);
        float rightSide = EmotionWheelManager.tri(t, 500L);
        float leftSide = EmotionWheelManager.tri(t + 250L, 500L);
        if (hands) {
            EmotionWheelManager.armXZ(rightArm, b, 0.5f - rightSide, 1.0f - 2.0f * action);
            EmotionWheelManager.armXZ(leftArm, b, 0.5f - leftSide, 1.5f - 2.0f * action);
        }
        body.roll = MathHelper.lerp((float)b, (float)body.roll, (float)(0.3f * action - 0.15f));
        rightLeg.originX = MathHelper.lerp((float)b, (float)rightLeg.originX, (float)(-0.5f - 3.0f * action));
        leftLeg.originX = MathHelper.lerp((float)b, (float)leftLeg.originX, (float)(3.0f - 2.5f * action));
    }

    private void poseHello(float b, long t, boolean hands, ModelPart rightArm) {
        if (!hands) {
            return;
        }
        float wave = EmotionWheelManager.tri(t, 250L);
        EmotionWheelManager.armXZ(rightArm, b, -0.2f, 2.75f - 0.25f * wave);
    }

    private void poseHappy(float b, boolean hands, ModelPart rightArm, ModelPart leftArm) {
        if (!hands) {
            return;
        }
        EmotionWheelManager.armXZ(rightArm, b, 0.0f, 2.75f);
        EmotionWheelManager.armXZ(leftArm, b, 0.0f, -2.75f);
    }

    private void poseMasturbate(float b, long t, boolean hands, PlayerEntity player, ModelPart body, ModelPart rightArm, ModelPart leftArm, ModelPart rightLeg, ModelPart leftLeg) {
        float action = EmotionWheelManager.tri(t, 100L);
        if (!player.isSneaking()) {
            if (hands) {
                EmotionWheelManager.armXZ(rightArm, b, -0.3f - 0.7f * action, -0.55f);
                EmotionWheelManager.armXZ(leftArm, b, 0.3f, 1.0f);
            }
            body.pitch = MathHelper.lerp((float)b, (float)body.pitch, (float)-0.1f);
            rightLeg.originZ = MathHelper.lerp((float)b, (float)rightLeg.originZ, (float)-1.0f);
            leftLeg.originZ = MathHelper.lerp((float)b, (float)leftLeg.originZ, (float)-1.0f);
        } else if (hands) {
            EmotionWheelManager.armXZ(rightArm, b, 0.7f - 0.7f * action, -0.55f);
        }
    }

    private void poseGriddy(float b, long t, boolean hands, ModelPart head, ModelPart body, ModelPart rightArm, ModelPart leftArm, ModelPart rightLeg, ModelPart leftLeg) {
        float action = EmotionWheelManager.tri(t, 350L);
        float leg = EmotionWheelManager.tri(t, 300L);
        float eye = EmotionWheelManager.griddyEye(t);
        if (hands) {
            float armX = 1.0f - 1.5f * action - 3.5f * eye;
            EmotionWheelManager.armXZ(rightArm, b, armX, 0.5f - 0.75f * action);
            EmotionWheelManager.armXZ(leftArm, b, armX, -0.5f + 0.75f * action);
        }
        body.pitch = MathHelper.lerp((float)b, (float)body.pitch, (float)(0.2f - 0.05f * action));
        rightLeg.originZ = MathHelper.lerp((float)b, (float)rightLeg.originZ, (float)(2.0f - 0.5f * action));
        leftLeg.originZ = MathHelper.lerp((float)b, (float)leftLeg.originZ, (float)(2.0f - 0.5f * action));
        rightLeg.pitch = MathHelper.lerp((float)b, (float)rightLeg.pitch, (float)(0.3f * leg - 0.3f));
        leftLeg.pitch = MathHelper.lerp((float)b, (float)leftLeg.pitch, (float)(-0.3f * leg - 0.1f));
        head.yaw = MathHelper.lerp((float)b, (float)head.yaw, (float)(-0.4f + 0.4f * eye));
        head.pitch = MathHelper.lerp((float)b, (float)head.pitch, (float)(-0.3f * eye));
        head.roll = MathHelper.lerp((float)b, (float)head.roll, (float)0.0f);
    }

    private static void armXZ(ModelPart arm, float blend, float xRot, float zRot) {
        float a = MathHelper.clamp((float)blend, (float)0.0f, (float)1.0f);
        arm.pitch = MathHelper.lerp((float)a, (float)arm.pitch, (float)xRot);
        arm.roll = MathHelper.lerp((float)a, (float)arm.roll, (float)zRot);
    }

    private static float tri(long elapsed, long halfMs) {
        if (halfMs <= 0L) {
            return 0.0f;
        }
        long cycle = halfMs * 2L;
        long m = elapsed % cycle;
        return m < halfMs ? (float)m / (float)halfMs : 2.0f - (float)m / (float)halfMs;
    }

    private static float griddyEye(long elapsed) {
        long cycle = elapsed % 3100L;
        if (cycle < 2100L) {
            return 0.0f;
        }
        return EmotionWheelManager.tri(cycle - 2100L, 500L);
    }

    private static boolean canAnimateHands(PlayerEntity target) {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player == null || target != mc.player || !mc.options.getPerspective().isFirstPerson();
    }

    private void stopLocalEmotion() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            this.activeEmotions.clear();
            return;
        }
        ActiveEmotion active = this.activeEmotions.remove(mc.player.getUuid());
        if (active != null && active.local) {
            mc.options.setPerspective(active.previousCameraType);
        }
    }

    private void startEmotion(PlayerEntity player, EmotionType type, boolean local, long startedAt) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Perspective previous = Perspective.FIRST_PERSON;
        if (local) {
            ActiveEmotion prev = this.activeEmotions.get(player.getUuid());
            previous = prev != null && prev.local ? prev.previousCameraType : mc.options.getPerspective();
            mc.options.setPerspective(Perspective.THIRD_PERSON_FRONT);
        }
        this.activeEmotions.put(player.getUuid(), new ActiveEmotion(type, startedAt, previous, local));
    }

    private static float approach(float current, float target, float dt, float speed) {
        float t = 1.0f - (float)Math.exp(-speed * dt);
        return current + (target - current) * t;
    }

    private static float easeOutCubic(float x) {
        float inv = 1.0f - x;
        return 1.0f - inv * inv * inv;
    }

    private static double angularDist(double a, double b) {
        double d = Math.abs(a - b) % 360.0;
        return d > 180.0 ? 360.0 - d : d;
    }

    private static int withAlpha(int argb, float alpha) {
        int a = MathHelper.clamp((int)((int)((float)(argb >>> 24 & 0xFF) * MathHelper.clamp((float)alpha, (float)0.0f, (float)1.0f))), (int)0, (int)255);
        if ((argb >>> 24 & 0xFF) == 0) {
            a = MathHelper.clamp((int)((int)(255.0f * MathHelper.clamp((float)alpha, (float)0.0f, (float)1.0f))), (int)0, (int)255);
        }
        return a << 24 | argb & 0xFFFFFF;
    }

    private static int lerpColor(int a, int b, float t) {
        t = MathHelper.clamp((float)t, (float)0.0f, (float)1.0f);
        int aa = a >>> 24 & 0xFF;
        int ar = a >>> 16 & 0xFF;
        int ag = a >>> 8 & 0xFF;
        int ab = a & 0xFF;
        int ba = b >>> 24 & 0xFF;
        int br = b >>> 16 & 0xFF;
        int bg = b >>> 8 & 0xFF;
        int bb = b & 0xFF;
        if (aa == 0) {
            aa = 255;
        }
        if (ba == 0) {
            ba = 255;
        }
        int ra = (int)((float)aa + (float)(ba - aa) * t);
        int rr = (int)((float)ar + (float)(br - ar) * t);
        int rg = (int)((float)ag + (float)(bg - ag) * t);
        int rb = (int)((float)ab + (float)(bb - ab) * t);
        return ra << 24 | rr << 16 | rg << 8 | rb;
    }

    private static final class ActiveEmotion {
        private final EmotionType type;
        private final long startedAt;
        private final Perspective previousCameraType;
        private final boolean local;

        private ActiveEmotion(EmotionType type, long startedAt, Perspective previousCameraType, boolean local) {
            this.type = type;
            this.startedAt = startedAt;
            this.previousCameraType = previousCameraType;
            this.local = local;
        }

        private long elapsed() {
            return System.currentTimeMillis() - this.startedAt;
        }

        private boolean isExpired() {
            return this.elapsed() >= this.type.getDurationMs();
        }

        private float getBlend() {
            long e = this.elapsed();
            long left = Math.max(0L, this.type.getDurationMs() - e);
            float in = MathHelper.clamp((float)((float)e / 280.0f), (float)0.0f, (float)1.0f);
            float out = MathHelper.clamp((float)((float)left / 320.0f), (float)0.0f, (float)1.0f);
            float v = Math.min(in, out);
            return v * v * (3.0f - 2.0f * v);
        }
    }
}

