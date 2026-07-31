package polaris.api.drag.impl;

import polaris.api.drag.impl.HudPanel;
import polaris.api.settings.impl.BooleanSetting;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class Info
extends HudPanel {
    private static final float HEIGHT = 16.0f;
    private static final float ICON_SIZE = 9.0f;
    private static final float PADDING = 6.0f;
    private static final float FONT_SIZE = 6.0f;
    private static final float FONT_SMALL = 4.5f;
    private double lastX = 0.0;
    private double lastZ = 0.0;
    private double currentBps = 0.0;
    private double displayBps = 0.0;
    private double targetBps = 0.0;
    private long lastBpsTime = 0L;
    private static final double BPS_SMOOTHING = 0.05;
    private static final double DISPLAY_SMOOTHING = 0.03;
    private static final long CACHE_UPDATE_INTERVAL = 100L;
    private String cachedXValue = "0";
    private String cachedYValue = "0";
    private String cachedZValue = "0";
    private String cachedBpsValue = "0.00";
    private long lastCacheUpdate = 0L;
    private float cachedXValueWidth = 0.0f;
    private float cachedYValueWidth = 0.0f;
    private float cachedZValueWidth = 0.0f;
    private float cachedBpsValueWidth = 0.0f;
    private float wxText = -1.0f;
    private float wyText = -1.0f;
    private float wzText = -1.0f;
    private float wbpsText = -1.0f;
    private final BooleanSetting showCoords;
    private final BooleanSetting showBps;
    private final SmoothAnimation panelAnimation = new SmoothAnimation();

    public Info() {
        super("info", "Info", 5.0f, 180.0f, 200.0f, 16.0f);
        this.showCoords = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u043a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b", "show_coords", true);
        this.showBps = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c BPS", "show_bps", true);
    }

    @Override
    public void render() {
        if (this.mc.player == null) {
            return;
        }
        this.tickBps();
        long currentTime = System.currentTimeMillis();
        boolean hasContent = true;
        this.panelAnimation.update();
        this.panelAnimation.run(hasContent ? 1.0 : 0.0, 0.24f, hasContent ? Easings.EXPO_OUT : Easings.EXPO_IN, true);
        float alpha = this.panelAnimation.get();
        this.contentVisible(alpha > 0.01f);
        if (alpha <= 0.01f) {
            return;
        }
        if (currentTime - this.lastCacheUpdate > 100L) {
            String newBps;
            int playerX = (int)this.mc.player.getX();
            int playerY = (int)this.mc.player.getY();
            int playerZ = (int)this.mc.player.getZ();
            String newX = Integer.toString(playerX);
            String newY = Integer.toString(playerY);
            String newZ = Integer.toString(playerZ);
            if (!newX.equals(this.cachedXValue)) {
                this.cachedXValue = newX;
                this.cachedXValueWidth = Render2D.textWidth(TEXT_FONT, newX, 6.0f);
            }
            if (!newY.equals(this.cachedYValue)) {
                this.cachedYValue = newY;
                this.cachedYValueWidth = Render2D.textWidth(TEXT_FONT, newY, 6.0f);
            }
            if (!newZ.equals(this.cachedZValue)) {
                this.cachedZValue = newZ;
                this.cachedZValueWidth = Render2D.textWidth(TEXT_FONT, newZ, 6.0f);
            }
            if (!(newBps = Info.fastFormat2(this.roundToStep(this.displayBps, 0.5))).equals(this.cachedBpsValue)) {
                this.cachedBpsValue = newBps;
                this.cachedBpsValueWidth = Render2D.textWidth(TEXT_FONT, newBps, 6.0f);
            }
            this.lastCacheUpdate = currentTime;
        }
        if (this.wxText < 0.0f) {
            this.wxText = Render2D.textWidth(TEXT_FONT, "x", 6.0f);
            this.wyText = Render2D.textWidth(TEXT_FONT, "y", 6.0f);
            this.wzText = Render2D.textWidth(TEXT_FONT, "z", 6.0f);
            this.wbpsText = Render2D.textWidth(TEXT_FONT, "b/s", 6.0f);
        }
        boolean showC = (Boolean)this.showCoords.getValue();
        boolean showB = (Boolean)this.showBps.getValue();
        float totalWidth = 19.0f;
        if (showC) {
            totalWidth += this.wxText + 2.0f + this.cachedXValueWidth + 12.0f + this.wyText + 2.0f + this.cachedYValueWidth + 12.0f + this.wzText + 2.0f + this.cachedZValueWidth;
        }
        if (showB) {
            if (showC) {
                totalWidth += 12.0f;
            }
            totalWidth += 13.0f + this.cachedBpsValueWidth + 2.0f + this.wbpsText;
        }
        float x = this.drag.x();
        float y = this.drag.y();
        this.size(totalWidth += 6.0f, 16.0f);
        int bgAlpha = (int)(235.0f * alpha);
        Info.drawPanel(x, y, totalWidth, 16.0f, bgAlpha, 5.0f);
        float textY = y + 5.0f - 1.0f;
        float iconY = y + 3.5f;
        float textX = x + 6.0f;
        int accentRgb = Info.withAlpha(Info.accentColor(), (int)(255.0f * alpha));
        int textRgb = Info.withAlpha(TEXT_COLOR, (int)(255.0f * alpha));
        int dimRgb = Info.withAlpha(TEXT_SECONDARY, (int)(200.0f * alpha));
        Render2D.text(FontType.MAINMENUSCREEN, "x", textX, iconY, 9.0f, accentRgb);
        float offsetX = textX + 9.0f + 4.0f;
        if (showC) {
            offsetX = this.drawLabeledValue("x", this.cachedXValue, offsetX, textY, dimRgb, textRgb);
            offsetX = this.drawSeparator(offsetX, y, alpha);
            offsetX = this.drawLabeledValue("y", this.cachedYValue, offsetX, textY, dimRgb, textRgb);
            offsetX = this.drawSeparator(offsetX, y, alpha);
            offsetX = this.drawLabeledValue("z", this.cachedZValue, offsetX, textY, dimRgb, textRgb);
        }
        if (showB) {
            if (showC) {
                Render2D.rect(offsetX += 6.0f, y + 4.0f, 1.0f, 8.0f, 0.5f, Info.withAlpha(BORDER_COLOR, (int)(200.0f * alpha)));
                offsetX += 6.0f;
            }
            Render2D.text(FontType.MAINMENUSCREEN, "j", offsetX, iconY, 9.0f, accentRgb);
            offsetX += 13.0f;
            offsetX = this.drawLabeledValue("", this.cachedBpsValue, offsetX, textY, 0, textRgb);
            Render2D.text(TEXT_FONT, "b/s", offsetX += 2.0f, textY + 0.7f, 4.5f, Info.withAlpha(dimRgb, (int)(150.0f * alpha)));
        }
    }

    private void tickBps() {
        long now = System.currentTimeMillis();
        long deltaMs = now - this.lastBpsTime;
        if (this.lastBpsTime > 0L && deltaMs > 0L && deltaMs < 1000L) {
            double dx = this.mc.player.getX() - this.lastX;
            double dz = this.mc.player.getZ() - this.lastZ;
            double distance = Math.sqrt(dx * dx + dz * dz);
            double instantBps = distance / ((double)deltaMs / 1000.0);
            this.currentBps += (instantBps - this.currentBps) * 0.05;
            this.targetBps = this.roundToStep(this.currentBps, 0.5);
        }
        this.displayBps += (this.targetBps - this.displayBps) * 0.03;
        this.lastX = this.mc.player.getX();
        this.lastZ = this.mc.player.getZ();
        this.lastBpsTime = now;
    }

    private float drawLabeledValue(String label, String value, float x, float y, int labelColor, int valueColor) {
        if (!label.isEmpty()) {
            Render2D.text(TEXT_FONT, label, x, y, 6.0f, labelColor);
            float labelW = Render2D.textWidth(TEXT_FONT, label, 6.0f);
            x += labelW + 2.0f;
        }
        Render2D.text(TEXT_FONT, value, x, y, 6.0f, valueColor);
        float valW = Render2D.textWidth(TEXT_FONT, value, 6.0f);
        return x + valW;
    }

    private float drawSeparator(float x, float y, float alpha) {
        float sepY = y + 8.0f - 3.0f;
        Render2D.rect(x + 4.0f, sepY, 1.0f, 6.0f, 1.0f, Info.withAlpha(BORDER_COLOR, (int)(180.0f * alpha)));
        return x + 12.0f;
    }

    private double roundToStep(double value, double step) {
        return (double)Math.round(value / step) * step;
    }

    private static String fastFormat2(double v) {
        long whole;
        long frac;
        boolean neg;
        boolean bl = neg = v < 0.0;
        if (neg) {
            v = -v;
        }
        if ((frac = (long)((v - (double)(whole = (long)v)) * 100.0 + 0.5)) >= 100L) {
            ++whole;
            frac -= 100L;
        }
        StringBuilder sb = new StringBuilder(8);
        if (neg) {
            sb.append('-');
        }
        sb.append(whole).append('.');
        if (frac < 10L) {
            sb.append('0');
        }
        sb.append(frac);
        return sb.toString();
    }
}

