package polaris.api.drag.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.nio.ByteBuffer;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.Formatting;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import org.lwjgl.opengl.GL11;
import polaris.api.drag.impl.BakekAnimation;
import polaris.api.drag.impl.HudPanel;
import polaris.api.drag.impl.HudRenderCompat;
import polaris.api.drag.impl.HudTheme;
import polaris.api.settings.impl.BooleanSetting;
import polaris.mixin.accessor.BossHealthOverlayAccessor;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.animation.TimerTextAnimator;
import polaris.utils.render.ui.Render2D;
import polaris.utils.sounds.SoundManager;

public final class DynamicIsland
extends HudPanel {
    private static final float DEFAULT_PILL_H = 15.0f;
    private static final float NOTIFICATION_PILL_H = 20.0f;
    private static final float DEFAULT_RADIUS = 7.0f;
    private static final float NOTIFICATION_RADIUS = 9.0f;
    private static final float ISLAND_Y = 7.0f;
    private static final float TEXT_SIZE = 7.0f;
    private static final float TIMER_TEXT_SIZE = 6.0f;
    private static final float TEXT_Y_NUDGE = -0.6f;
    private static final float SIDE_GAP = 4.0f;
    private static final int BAR_COUNT = 4;
    private static final float BAR_W = 2.0f;
    private static final float BAR_STEP = 2.7f;
    private static final float BAR_MAX_H = 6.0f;
    private static final float BAR_GROUP_W = 10.1f;
    private static final float PLANE_SIZE = 8.0f;
    private static final float TIMER_CAP_PAD = 2.75f;
    private static final float TIMER_LABEL_GAP = 3.5f;
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final Pattern TIME_MM_SS = Pattern.compile("\\b\\d{1,2}:\\d{2}\\b");
    private static final Pattern TIME_DIGITS = Pattern.compile("\\b\\d{1,3}\\b");
    private static final float MIN_PILL_W = 48.0f;
    private static final String DEFAULT_LABEL = "Polaris";
    private static volatile Notif active = null;
    private static volatile long activeEnd = 0L;
    private static final long SHOW_MS = 1000L;
    private static final long WARNING_SHOW_MS = 2200L;
    private static volatile long activeRevision = 0L;
    private float pillW = 48.0f;
    private float pillH = 15.0f;
    private float pillRadius = 7.0f;
    private Notif displayedNotif = null;
    private Notif pendingNotif = null;
    private boolean switchingNotif = false;
    private long lastSeenRevision = -1L;
    private final BakekAnimation widthAnim = new BakekAnimation(500L, 48.0f, BakekAnimation.SIZE);
    private final BakekAnimation heightAnim = new BakekAnimation(500L, 15.0f, BakekAnimation.SIZE);
    private final BakekAnimation radiusAnim = new BakekAnimation(500L, 7.0f, BakekAnimation.SIZE);
    private final BakekAnimation statusAnim = new BakekAnimation(500L, 1.0f, BakekAnimation.SIZE);
    private final BakekAnimation notifAnim = new BakekAnimation(500L, 0.0f, BakekAnimation.SIZE);
    private final BakekAnimation showPingAnim = new BakekAnimation(500L, 0.0f, BakekAnimation.BAKEK);
    private final BakekAnimation adaptRAnim = new BakekAnimation(300L, 255.0f, BakekAnimation.LINEAR);
    private final BakekAnimation adaptGAnim = new BakekAnimation(300L, 255.0f, BakekAnimation.LINEAR);
    private final BakekAnimation adaptBAnim = new BakekAnimation(300L, 255.0f, BakekAnimation.LINEAR);
    private boolean pingSoundPlayed = false;
    private boolean useDark = false;
    private long lastAdaptSampleAt = 0L;
    private static final ByteBuffer PIXEL_BUFFER = ByteBuffer.allocateDirect(4);
    private final Set<String> warnedExpiringEffects = new HashSet<String>();
    private long nextArmorCheckAt = 0L;
    private final BooleanSetting showPingSetting;
    private final BooleanSetting effectWarnings;
    private final BooleanSetting durabilityWarnings;
    private final SmoothAnimation panelAnimation = new SmoothAnimation();
    private static final String AIRPLANE_ICON = "cataclysm:textures/ui/elements/airplane.png";
    private static Boolean airplaneIconExists = null;
    private static volatile long lastRenderMs;
    private static volatile float lastBottomFixed;

    public DynamicIsland() {
        super("dynamic_island", "DynamicIsland", 0.0f, 7.0f, 48.0f, 15.0f);
        this.showPingSetting = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u043f\u0438\u043d\u0433", "show_ping", true);
        this.effectWarnings = new BooleanSetting("\u041f\u0440\u0435\u0434\u0443\u043f\u0440. \u043e \u0437\u0435\u043b\u044c\u044f\u0445", "warn_effects", true);
        this.durabilityWarnings = new BooleanSetting("\u041f\u0440\u0435\u0434\u0443\u043f\u0440. \u043e \u0431\u0440\u043e\u043d\u0438", "warn_durability", true);
    }

    public static void addNotification(String text, NotificationType type) {
        Notif notif;
        if (text == null || text.isEmpty()) {
            return;
        }
        active = notif = new Notif(text, type == null ? NotificationType.INFO : type);
        activeEnd = System.currentTimeMillis() + (type == NotificationType.WARNING ? 2200L : 1000L);
        ++activeRevision;
    }

    private static boolean iconExists(String path) {
        try {
            Identifier id = Identifier.tryParse((String)path);
            if (id == null) {
                return false;
            }
            Optional resource = MinecraftClient.getInstance().getResourceManager().getResource(id);
            return resource.isPresent();
        }
        catch (Exception e) {
            return false;
        }
    }

    private static boolean hasAirplaneIcon() {
        if (airplaneIconExists == null) {
            airplaneIconExists = DynamicIsland.iconExists(AIRPLANE_ICON);
        }
        return airplaneIconExists;
    }

    public static void notifyModuleToggle(String name, boolean enabled) {
        if (name == null || name.isEmpty()) {
            return;
        }
        String compact = name.replace(" ", "");
        String text = compact + (enabled ? " \u0432\u043a\u043b\u044e\u0447\u0435\u043d" : " \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d");
        NotificationType type = enabled ? NotificationType.SUCCESS : NotificationType.ERROR;
        active = new Notif(text, type);
        activeEnd = System.currentTimeMillis() + 1000L;
        ++activeRevision;
    }

    @Override
    public void render() {
        float targetW;
        float targetRadius;
        boolean hasPvp;
        Notif renderNotif;
        boolean hasNotif;
        if (this.mc == null || this.mc.player == null || this.mc.getWindow() == null) {
            return;
        }
        if (!this.selected()) {
            this.contentVisible(false);
            return;
        }
        this.panelAnimation.update();
        this.panelAnimation.run(1.0, 0.24f, Easings.EXPO_OUT, true);
        float alpha = this.panelAnimation.get();
        this.contentVisible(alpha > 0.01f);
        if (alpha <= 0.01f) {
            return;
        }
        if (((Boolean)this.effectWarnings.getValue()).booleanValue()) {
            this.tickExpiringPotionWarnings();
        }
        if (((Boolean)this.durabilityWarnings.getValue()).booleanValue()) {
            this.tickArmorDurabilityWarnings();
        }
        if (active != null && System.currentTimeMillis() >= activeEnd) {
            active = null;
            activeEnd = 0L;
        }
        if (this.lastSeenRevision != activeRevision) {
            this.handleNotificationRevision();
            this.lastSeenRevision = activeRevision;
        }
        float scaledWidth = Render2D.getFixedScaledWidth();
        boolean bl = hasNotif = active != null && System.currentTimeMillis() < activeEnd;
        if (hasNotif && this.displayedNotif == null && !this.switchingNotif) {
            this.displayedNotif = active;
        }
        if (this.switchingNotif && this.notifAnim.get() <= 0.02f) {
            this.displayedNotif = this.pendingNotif;
            this.pendingNotif = null;
            this.switchingNotif = false;
        }
        boolean shouldShowNotif = !this.switchingNotif && hasNotif;
        float nAnim = this.notifAnim.update(shouldShowNotif);
        Notif notif = renderNotif = nAnim > 0.02f || shouldShowNotif ? this.displayedNotif : null;
        if (!shouldShowNotif && nAnim <= 0.02f && !this.switchingNotif) {
            this.displayedNotif = null;
        }
        boolean showNotif = renderNotif != null && nAnim > 0.02f;
        String teleportRaw = this.getTeleportBossbarText();
        boolean hasTeleport = teleportRaw != null && !teleportRaw.isEmpty();
        String pvpRaw = this.getPvpBossbarText();
        boolean bl2 = hasPvp = pvpRaw != null && !pvpRaw.isEmpty();
        float sAnim = showNotif ? this.statusAnim.update(1.0f) : (hasTeleport || hasPvp ? this.statusAnim.update(1.0f) : this.statusAnim.update(1.0f));
        float targetH = showNotif ? 20.0f : 15.0f;
        float f = targetRadius = showNotif ? 9.0f : 7.0f;
        if (showNotif) {
            float tw = Render2D.textWidth(TEXT_FONT, renderNotif.text(), 7.0f);
            targetW = 21.0f + tw + 7.0f;
        } else if (hasTeleport) {
            targetW = this.timerTargetWidth("\u0422\u0435\u043b\u0435\u043f\u043e\u0440\u0442", this.extractPvpTimer(teleportRaw));
            targetH = 15.0f;
            targetRadius = 7.0f;
        } else if (hasPvp) {
            targetW = this.timerTargetWidth("\u0412\u044b \u0432 PVP \u0440\u0435\u0436\u0438\u043c\u0435", this.extractPvpTimer(pvpRaw));
            targetH = 15.0f;
            targetRadius = 7.0f;
        } else {
            float nameW = Render2D.textWidth(TEXT_FONT, DEFAULT_LABEL, 7.0f);
            targetW = 20.0f + nameW;
        }
        targetW = Math.max(targetW, 48.0f);
        this.pillW = this.widthAnim.update(targetW);
        this.pillH = this.heightAnim.update(targetH);
        this.pillRadius = this.radiusAnim.update(targetRadius);
        String time = LocalTime.now().format(TIME_FORMATTER);
        float timeW = Render2D.textWidth(TEXT_FONT, time, 7.0f);
        float pillX = scaledWidth / 2.0f - this.pillW / 2.0f;
        float pillY = 7.0f;
        float textY = DynamicIsland.textBaselineY(pillY, this.pillH, 7.0f);
        float totalW = this.pillW + timeW + 8.0f;
        this.size(totalW, this.pillH + 2.0f);
        this.drag.position(pillX - timeW - 4.0f, pillY);
        this.drag.locked(true);
        float showPing = this.showPingAnim.get();
        if (((Boolean)this.showPingSetting.getValue()).booleanValue()) {
            float rightExtra = 14.1f + 4.0f * showPing;
            this.size(totalW + rightExtra, this.pillH + 2.0f);
        }
        int bgAlpha = (int)(255.0f * alpha);
        this.updateAdaptiveColor();
        int adaptTextColor = this.adaptiveTextColor(bgAlpha, 1.0f);
        Render2D.text(TEXT_FONT, time, pillX - timeW - 4.0f, textY, 7.0f, adaptTextColor);
        int mainBgAlpha = DynamicIsland.clamp255((int)((float)bgAlpha * HudTheme.current().hudOpacity));
        int washA = DynamicIsland.clamp255((int)((float)bgAlpha * 0.1f));
        int washRgb = this.adaptiveWashColor(washA);
        DynamicIsland.drawGlow(pillX, pillY, this.pillW, this.pillH, bgAlpha, this.pillRadius);
        Render2D.rect(pillX - 1.0f, pillY - 1.0f, this.pillW + 2.0f, this.pillH + 2.0f, this.pillRadius + 1.0f, washRgb);
        HudRenderCompat.background(pillX, pillY, this.pillW, this.pillH, this.pillRadius, Math.max(8.0f, HudTheme.BLUR_RADIUS * 0.85f), 2.0f, HudTheme.current().backgroundWithAlpha(mainBgAlpha));
        DynamicIsland.drawShine(pillX, pillY, this.pillW, this.pillH, this.pillRadius, (float)bgAlpha / 255.0f);
        if (showNotif) {
            this.drawNotificationContent(pillX, pillY, renderNotif, bgAlpha, nAnim);
        } else if (hasTeleport) {
            String t = this.extractPvpTimer(teleportRaw);
            this.drawTimerStatus(pillX, pillY, new Color(1798116), "\u0422\u0435\u043b\u0435\u043f\u043e\u0440\u0442", t, bgAlpha, sAnim);
        } else if (hasPvp) {
            String t = this.extractPvpTimer(pvpRaw);
            this.drawTimerStatus(pillX, pillY, new Color(185, 28, 28), "\u0412\u044b \u0432 PVP \u0440\u0435\u0436\u0438\u043c\u0435", t, bgAlpha, sAnim);
        } else {
            this.drawDefaultContent(pillX, pillY, bgAlpha, sAnim);
        }
        if (((Boolean)this.showPingSetting.getValue()).booleanValue()) {
            this.drawPing(pillX, this.pillW, pillY, adaptTextColor, bgAlpha);
        }
        lastBottomFixed = pillY + this.pillH;
        lastRenderMs = System.currentTimeMillis();
    }

    private static float textBaselineY(float pillY, float pillH, float fontSize) {
        return DynamicIsland.centeredTextY(pillY, pillH, fontSize);
    }

    private static float centeredTextY(float boxY, float boxH, float fontSize) {
        return boxY + (boxH - fontSize) * 0.5f + -0.6f * (fontSize / 7.0f);
    }

    private static String timerSample(String timer) {
        return timer == null || timer.isEmpty() ? "0:00" : timer;
    }

    private float timerTargetWidth(String label, String timer) {
        float labelW = Render2D.textWidth(TEXT_FONT, label, 7.0f);
        float timerW = Render2D.textWidth(TEXT_FONT, DynamicIsland.timerSample(timer), 6.0f);
        return 17.0f + labelW + timerW;
    }

    private void drawDefaultContent(float pillX, float pillY, int bgAlpha, float anim) {
        Color accent = HudTheme.current().accentColor();
        Color dark = DynamicIsland.mixColor(accent, Color.BLACK, 0.55f);
        int darkC = DynamicIsland.withAlpha(dark.getRGB(), bgAlpha);
        int accentC = DynamicIsland.withAlpha(accent.getRGB(), bgAlpha);
        float orbSize = 7.0f;
        float orbX = pillX - 6.0f + 10.0f * anim;
        float orbY = pillY + (this.pillH - orbSize) * 0.5f;
        Render2D.rect(orbX, orbY, orbSize, orbSize, 3.0f, darkC, darkC, darkC, accentC);
        Render2D.text(TEXT_FONT, DEFAULT_LABEL, pillX + 25.0f - 10.0f * anim, DynamicIsland.textBaselineY(pillY, this.pillH, 7.0f), 7.0f, HudTheme.current().textWithAlpha(bgAlpha));
    }

    private void drawNotificationContent(float pillX, float pillY, Notif notif, int bgAlpha, float progress) {
        progress = Math.max(0.0f, Math.min(1.0f, progress));
        float slide = 6.0f * (1.0f - progress);
        int contentAlpha = DynamicIsland.clamp255((int)((float)bgAlpha * progress));
        float iconSize = 10.0f;
        float leftPad = 6.0f;
        float iconGap = 5.0f;
        float capsuleX = pillX + leftPad + slide;
        float capsuleY = pillY + (this.pillH - iconSize) * 0.5f;
        float capsuleR = iconSize / 2.0f - 1.0f;
        Color c1 = notif.color1();
        Color c2 = notif.color2();
        int c1Alpha = DynamicIsland.withAlpha(c1.getRGB(), contentAlpha);
        int c2Alpha = DynamicIsland.withAlpha(c2.getRGB(), contentAlpha);
        Render2D.rect(capsuleX, capsuleY, iconSize, iconSize, capsuleR, c2Alpha, c2Alpha, c2Alpha, c1Alpha);
        String icon = notif.icon();
        if (icon != null && DynamicIsland.iconExists(icon)) {
            float ix = capsuleX + 2.0f;
            float iy = capsuleY + 2.0f;
            int iconColor = DynamicIsland.multAlpha(-1, (float)contentAlpha / 255.0f);
            Render2D.image(icon, ix, iy, 6.0f, 6.0f, 0.0f, iconColor);
        }
        Render2D.text(TEXT_FONT, notif.text(), capsuleX + iconSize + iconGap, DynamicIsland.textBaselineY(pillY, this.pillH, 7.0f), 7.0f, HudTheme.current().textWithAlpha(contentAlpha));
    }

    private void drawTimerStatus(float pillX, float pillY, Color capsuleColor, String label, String timer, int bgAlpha, float anim) {
        String t = timer == null ? "" : timer;
        float timerW = Render2D.textWidth(TEXT_FONT, DynamicIsland.timerSample(t), 6.0f);
        float capW = 5.5f + timerW;
        float capH = 8.0f;
        float capX = pillX - 16.0f + 20.0f * anim;
        float capY = pillY + (this.pillH - capH) * 0.5f;
        int capAlpha = DynamicIsland.clamp255((int)((float)bgAlpha * anim));
        Color cap = new Color(capsuleColor.getRed(), capsuleColor.getGreen(), capsuleColor.getBlue(), capAlpha);
        Render2D.rect(capX, capY, capW, capH, 3.0f, cap.getRGB());
        int whiteRgb = DynamicIsland.clamp255(capAlpha) << 24 | 0xFFFFFF;
        if (!t.isEmpty()) {
            float actualW = Render2D.textWidth(TEXT_FONT, t, 6.0f);
            float tx = capX + (capW - actualW) * 0.5f;
            float ty = DynamicIsland.centeredTextY(capY, capH, 6.0f);
            TimerTextAnimator.draw(TEXT_FONT, "island_timer_" + label, t, tx, ty, 6.0f, whiteRgb);
        }
        float labelX = capX + capW + 3.5f;
        Render2D.text(TEXT_FONT, label, labelX, DynamicIsland.textBaselineY(pillY, this.pillH, 7.0f), 7.0f, HudTheme.current().textWithAlpha(DynamicIsland.clamp255((int)((float)bgAlpha * anim))));
    }

    private void drawPing(float pillX, float pillW, float pillY, int adaptTextColor, int bgAlpha) {
        float bh;
        float bx;
        int i;
        int ping;
        block10: {
            float planeY = pillY + (this.pillH - 8.0f) * 0.5f;
            float planeX = pillX + pillW + 4.0f + 1.0500002f;
            if (this.mc.isConnectedToLocalServer() || this.mc.getNetworkHandler() == null) {
                this.drawAirplane(planeX, planeY, adaptTextColor);
                return;
            }
            ping = 0;
            try {
                ClientPlayNetworkHandler connection = this.mc.getNetworkHandler();
                if (connection == null || this.mc.player == null) break block10;
                for (PlayerListEntry entry : connection.getPlayerList()) {
                    if (!entry.getProfile().id().equals(this.mc.player.getUuid())) continue;
                    ping = entry.getLatency();
                    break;
                }
            }
            catch (Exception e) {
                this.drawAirplane(planeX, planeY, adaptTextColor);
                return;
            }
        }
        if (ping > 200) {
            if (!this.pingSoundPlayed) {
                this.pingSoundPlayed = true;
                SoundManager.playSoundDirect(SoundManager.PLAYERPING, 1.0f, 1.0f);
            }
        } else {
            this.pingSoundPlayed = false;
        }
        float midY = pillY + this.pillH * 0.5f;
        float textY = DynamicIsland.textBaselineY(pillY, this.pillH, 7.0f);
        float barBaseline = midY + 3.0f;
        float previousShow = this.showPingAnim.get();
        float hoverX = pillX + pillW + 4.0f - 2.0f + 4.0f * previousShow;
        float hoverY = pillY + 2.0f;
        float hoverW = 14.1f;
        float hoverH = this.pillH - 2.0f;
        double guiScaleX = (double)this.mc.getWindow().getScaledWidth() / (double)this.mc.getWindow().getWidth();
        double guiScaleY = (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight();
        float mouseX = (float)(this.mc.mouse.getX() * guiScaleX);
        float mouseY = (float)(this.mc.mouse.getY() * guiScaleY);
        boolean hovered = mouseX >= hoverX && mouseX <= hoverX + hoverW && mouseY >= hoverY && mouseY <= hoverY + hoverH;
        float showPing = this.showPingAnim.update(hovered);
        float barX = pillX + pillW + 4.0f + 4.0f * showPing;
        if (showPing > 0.01f) {
            Render2D.text(TEXT_FONT, ping + " ms", barX, textY, 7.0f, DynamicIsland.multAlpha(adaptTextColor, showPing));
        }
        int[] thresholds = new int[]{450, 300, 150, 75};
        for (i = 0; i < 4; ++i) {
            bx = barX + (float)i * 2.7f;
            bh = 3.0f + (float)i;
            int dim = DynamicIsland.multAlpha(adaptTextColor, 0.2f * (1.0f - showPing));
            Render2D.rect(bx, barBaseline - bh, 2.0f, bh, 0.1f, dim);
        }
        for (i = 0; i < 4; ++i) {
            if (ping >= thresholds[i]) continue;
            bx = barX + (float)i * 2.7f;
            bh = 3.0f + (float)i;
            int lit = DynamicIsland.multAlpha(adaptTextColor, 1.0f - showPing);
            Render2D.rect(bx, barBaseline - bh, 2.0f, bh, 0.1f, lit);
        }
    }

    private void drawAirplane(float x, float y, int color) {
        if (!DynamicIsland.hasAirplaneIcon()) {
            return;
        }
        float ay = y;
        Render2D.image(AIRPLANE_ICON, x, ay, 8.0f, 8.0f, 0.0f, color);
    }

    private void updateAdaptiveColor() {
        long now = System.currentTimeMillis();
        if (now - this.lastAdaptSampleAt >= 500L && this.mc.currentScreen == null) {
            this.lastAdaptSampleAt = now;
            try {
                float pixelX = (float)this.mc.getWindow().getFramebufferWidth() / 2.0f;
                float pixelY = (float)this.mc.getWindow().getFramebufferHeight() - 12.0f;
                Color sample = DynamicIsland.samplePixel(pixelX, pixelY);
                if (sample != null) {
                    float avg = (float)(sample.getRed() + sample.getGreen() + sample.getBlue()) / 3.0f;
                    this.useDark = avg > 70.0f;
                }
            }
            catch (Throwable pixelX) {
                // empty catch block
            }
        }
        float target = this.useDark ? 0.0f : 255.0f;
        this.adaptRAnim.update(target);
        this.adaptGAnim.update(target);
        this.adaptBAnim.update(target);
    }

    private int adaptiveTextColor(int bgAlpha, float alphaMul) {
        int a = DynamicIsland.clamp255((int)((float)bgAlpha * alphaMul));
        int r = DynamicIsland.clamp255(Math.round(this.adaptRAnim.get()));
        int g = DynamicIsland.clamp255(Math.round(this.adaptGAnim.get()));
        int b = DynamicIsland.clamp255(Math.round(this.adaptBAnim.get()));
        return a << 24 | r << 16 | g << 8 | b;
    }

    private int adaptiveWashColor(int alpha) {
        int c = DynamicIsland.clamp255(Math.round(this.adaptRAnim.get()));
        return alpha << 24 | c << 16 | c << 8 | c;
    }

    private static Color samplePixel(float pixelX, float pixelY) {
        try {
            PIXEL_BUFFER.clear();
            GL11.glReadPixels((int)((int)pixelX), (int)((int)pixelY), (int)1, (int)1, (int)6408, (int)5121, (ByteBuffer)PIXEL_BUFFER);
            int red = PIXEL_BUFFER.get(0) & 0xFF;
            int green = PIXEL_BUFFER.get(1) & 0xFF;
            int blue = PIXEL_BUFFER.get(2) & 0xFF;
            return new Color(red, green, blue);
        }
        catch (Throwable t) {
            return null;
        }
    }

    private void tickArmorDurabilityWarnings() {
        long now = System.currentTimeMillis();
        if (now < this.nextArmorCheckAt) {
            return;
        }
        this.nextArmorCheckAt = now + 1200L;
        this.strengthNotification();
    }

    private void strengthNotification() {
        if (this.mc == null || this.mc.player == null) {
            return;
        }
        EquipmentSlot[] slots = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        String[] names = new String[]{"\u0428\u043b\u0435\u043c", "\u041d\u0430\u0433\u0440\u0443\u0434\u043d\u0438\u043a", "\u041f\u043e\u043d\u043e\u0436\u0438", "\u0411\u043e\u0442\u0438\u043d\u043a\u0438"};
        for (int i = 0; i < slots.length; ++i) {
            float pct;
            ItemStack stack = this.mc.player.getEquippedStack(slots[i]);
            if (stack.isEmpty() || !stack.isDamageable() || !((pct = (float)(stack.getMaxDamage() - stack.getDamage()) / (float)stack.getMaxDamage()) <= 0.1f) || !(pct > 0.0f)) continue;
            DynamicIsland.addNotification(names[i] + " \u0441\u043a\u043e\u0440\u043e \u0441\u043b\u043e\u043c\u0430\u0435\u0442\u0441\u044f!", NotificationType.WARNING);
            SoundManager.playSoundDirect(SoundManager.LOW, 1.0f, 1.0f);
        }
    }

    private void tickExpiringPotionWarnings() {
        if (this.mc.player == null) {
            return;
        }
        HashSet<CallSite> activeKeys = new HashSet<CallSite>();
        for (StatusEffectInstance effect : this.mc.player.getStatusEffects()) {
            String effectName = ((StatusEffect)effect.getEffectType().comp_349()).getName().getString();
            int amp = effect.getAmplifier() + 1;
            String key = effectName + ":" + amp;
            activeKeys.add((CallSite)((Object)key));
            int seconds = effect.getDuration() / 20;
            if (seconds <= 0 || seconds > 30 || this.warnedExpiringEffects.contains(key)) continue;
            DynamicIsland.addNotification("\u0417\u0435\u043b\u044c\u0435 " + effectName + " " + amp + " \u0437\u0430\u043a\u0430\u043d\u0447\u0438\u0432\u0430\u0435\u0442\u0441\u044f (" + seconds + "s)", NotificationType.WARNING);
            this.warnedExpiringEffects.add(key);
        }
        Iterator<String> it = this.warnedExpiringEffects.iterator();
        while (it.hasNext()) {
            String key = it.next();
            if (activeKeys.contains(key)) continue;
            it.remove();
        }
    }

    public static boolean isLive() {
        return System.currentTimeMillis() - lastRenderMs < 250L;
    }

    public static float bossbarPushDown() {
        if (!DynamicIsland.isLive()) {
            return 0.0f;
        }
        float k = Render2D.guiToFixed(1.0f);
        float bottomGui = Math.abs(k) <= 1.0E-4f ? lastBottomFixed : lastBottomFixed / k;
        return Math.max(0.0f, bottomGui + 4.0f - 12.0f);
    }

    public static boolean isIntegratedBossbar(ClientBossBar bar) {
        if (!DynamicIsland.isLive() || bar == null || bar.getName() == null) {
            return false;
        }
        String raw = Formatting.strip((String)bar.getName().getString());
        if (raw == null || raw.isEmpty()) {
            return false;
        }
        String low = raw.toLowerCase(Locale.ROOT);
        return DynamicIsland.isPvpText(low) || DynamicIsland.isTeleportText(low);
    }

    private static boolean isPvpText(String low) {
        return low.contains("pvp") || low.contains("\u043f\u0432\u043f") || low.contains("\u0440\u0435\u0436\u0438\u043c \u0431\u043e\u044f") || low.contains("\u0432 \u0431\u043e\u044e") || low.contains("\u0431\u043e\u0439:") || low.contains("combat");
    }

    private static boolean isTeleportText(String low) {
        return low.contains("\u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446") || low.contains("\u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442") || low.contains("\u043f\u0435\u0440\u0435\u043c\u0435\u0449") || low.contains("teleport") || low.contains("tp ");
    }

    private String getPvpBossbarText() {
        if (this.mc == null || this.mc.inGameHud == null) {
            return null;
        }
        try {
            BossBarHud bossOverlay = this.mc.inGameHud.getBossBarHud();
            if (bossOverlay == null) {
                return null;
            }
            Map<UUID, ClientBossBar> events = ((BossHealthOverlayAccessor)bossOverlay).cataclysm$getEvents();
            if (events == null) {
                return null;
            }
            for (Map.Entry<UUID, ClientBossBar> entry : events.entrySet()) {
                String low;
                String raw;
                ClientBossBar bar = entry.getValue();
                if (bar == null || bar.getName() == null || (raw = Formatting.strip((String)bar.getName().getString())) == null || raw.isEmpty() || !DynamicIsland.isPvpText(low = raw.toLowerCase(Locale.ROOT))) continue;
                return raw;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private String getTeleportBossbarText() {
        if (this.mc == null || this.mc.inGameHud == null) {
            return null;
        }
        try {
            BossBarHud bossOverlay = this.mc.inGameHud.getBossBarHud();
            if (bossOverlay == null) {
                return null;
            }
            Map<UUID, ClientBossBar> events = ((BossHealthOverlayAccessor)bossOverlay).cataclysm$getEvents();
            if (events == null) {
                return null;
            }
            for (Map.Entry<UUID, ClientBossBar> entry : events.entrySet()) {
                String low;
                String raw;
                ClientBossBar bar = entry.getValue();
                if (bar == null || bar.getName() == null || (raw = Formatting.strip((String)bar.getName().getString())) == null || raw.isEmpty() || !DynamicIsland.isTeleportText(low = raw.toLowerCase(Locale.ROOT))) continue;
                return raw;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private String extractPvpTimer(String text) {
        if (text == null) {
            return null;
        }
        Matcher mmss = TIME_MM_SS.matcher(text);
        if (mmss.find()) {
            return mmss.group();
        }
        Matcher digits = TIME_DIGITS.matcher(text);
        if (digits.find()) {
            return digits.group() + "s";
        }
        return null;
    }

    private void handleNotificationRevision() {
        Notif next = active;
        if (next == null) {
            this.pendingNotif = null;
            this.switchingNotif = false;
            return;
        }
        if (this.displayedNotif == null || this.notifAnim.get() <= 0.02f) {
            this.displayedNotif = next;
            this.pendingNotif = null;
            this.switchingNotif = false;
            return;
        }
        if (DynamicIsland.sameNotif(this.displayedNotif, next)) {
            this.pendingNotif = null;
            this.switchingNotif = false;
            return;
        }
        this.pendingNotif = next;
        this.switchingNotif = true;
    }

    private static boolean sameNotif(Notif first, Notif second) {
        if (first == second) {
            return true;
        }
        if (first == null || second == null) {
            return false;
        }
        return Objects.equals(first.text(), second.text()) && Objects.equals(first.icon(), second.icon()) && first.type() == second.type();
    }

    private static Color mixColor(Color c1, Color c2, float ratio) {
        int r = (int)((float)c1.getRed() * (1.0f - ratio) + (float)c2.getRed() * ratio);
        int g = (int)((float)c1.getGreen() * (1.0f - ratio) + (float)c2.getGreen() * ratio);
        int b = (int)((float)c1.getBlue() * (1.0f - ratio) + (float)c2.getBlue() * ratio);
        return new Color(DynamicIsland.clamp255(r), DynamicIsland.clamp255(g), DynamicIsland.clamp255(b));
    }

    private static int clamp255(int v) {
        return Math.max(0, Math.min(255, v));
    }

    private static int multAlpha(int color, float alphaMult) {
        int a = color >>> 24 & 0xFF;
        int newAlpha = DynamicIsland.clamp255((int)((float)a * alphaMult));
        return color & 0xFFFFFF | newAlpha << 24;
    }

    private record Notif(String text, NotificationType type, Color overrideColor, String overrideIcon) {
        Notif(String text, NotificationType type) {
            this(text, type, null, null);
        }

        Color color1() {
            return this.overrideColor != null ? this.overrideColor : this.type.color1();
        }

        Color color2() {
            if (this.overrideColor != null) {
                return DynamicIsland.mixColor(this.overrideColor, Color.BLACK, 0.3f);
            }
            return this.type.color2();
        }

        String icon() {
            return this.overrideIcon != null ? this.overrideIcon : this.type.icon();
        }
    }

    public static enum NotificationType {
        SUCCESS(new Color(72, 201, 124), new Color(25, 138, 79), "cataclysm:textures/ui/elements/success.png"),
        ERROR(new Color(255, 105, 105), new Color(190, 45, 45), "cataclysm:textures/ui/elements/error.png"),
        WARNING(new Color(255, 205, 87), new Color(234, 179, 8), "cataclysm:textures/ui/elements/info.png"),
        INFO(new Color(255, 205, 87), new Color(234, 179, 8), "cataclysm:textures/ui/elements/info.png"),
        DEFAULT(new Color(120, 180, 255), new Color(60, 100, 180), null){

            @Override
            public Color color1() {
                return HudTheme.current().accentColor();
            }

            @Override
            public Color color2() {
                return DynamicIsland.mixColor(HudTheme.current().accentColor(), Color.BLACK, 0.45f);
            }
        };

        private final Color color1;
        private final Color color2;
        private final String icon;

        private NotificationType(Color color1, Color color2, String icon) {
            this.color1 = color1;
            this.color2 = color2;
            this.icon = icon;
        }

        public Color color() {
            return this.color1();
        }

        public Color color1() {
            return this.color1;
        }

        public Color color2() {
            return this.color2;
        }

        public String icon() {
            return this.icon;
        }
    }
}

