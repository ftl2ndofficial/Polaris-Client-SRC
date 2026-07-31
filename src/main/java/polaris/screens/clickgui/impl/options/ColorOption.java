package polaris.screens.clickgui.impl.options;

import java.awt.Color;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.ColorSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;

public class ColorOption
extends ClickGuiOption {
    private static final int[] HUE_COLORS = new int[]{Color.HSBtoRGB(0.0f, 1.0f, 1.0f), Color.HSBtoRGB(0.16666667f, 1.0f, 1.0f), Color.HSBtoRGB(0.33333334f, 1.0f, 1.0f), Color.HSBtoRGB(0.5f, 1.0f, 1.0f), Color.HSBtoRGB(0.6666667f, 1.0f, 1.0f), Color.HSBtoRGB(0.8333333f, 1.0f, 1.0f), Color.HSBtoRGB(1.0f, 1.0f, 1.0f)};
    private final SmoothAnimation openAnimation = new SmoothAnimation();
    private final ColorSetting setting;
    private float hue;
    private float saturation;
    private float brightness;
    private float alphaValue;
    private boolean open;
    private int dragMode;
    private float swatchX;
    private float swatchY;
    private float swatchSize;
    private float popupX;
    private float popupY;
    private float popupWidth;
    private float popupHeight;
    private float paletteX;
    private float paletteY;
    private float paletteSize;
    private float hueX;
    private float hueY;
    private float hueWidth;
    private float hueHeight;

    public ColorOption(ColorSetting setting) {
        super(setting.getName());
        this.setting = setting;
        this.applyColor(setting.getValue());
        this.openAnimation.set(0.0);
    }

    @Override
    protected void renderControl(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        if (this.dragMode == 0) {
            this.applyColor(this.setting.getValue());
        }
        this.swatchSize = 10.0f * scale;
        this.swatchX = x + width - this.swatchSize - 8.0f * scale;
        this.swatchY = y + 9.0f * scale;
        int current = this.currentRgb();
        Render2D.glassOutline(this.swatchX - 3.0f * scale, this.swatchY - 3.0f * scale, this.swatchSize + 5.5f * scale, this.swatchSize + 5.0f * scale, 6.5f * scale, 0.9f * scale, this.color(232, 232, 235, 170, alpha), 1.0f, 35.0f, this.color(162, 162, 168, 122, alpha), 0.42f * alpha, false, 0.45f, 0.0015f, 1.0f, 0.0f);
        Render2D.rect(this.swatchX + 0.25f, this.swatchY, this.swatchSize - 1.0f, this.swatchSize - 1.0f, 3.5f * scale, this.color(ColorOption.red(current), ColorOption.green(current), ColorOption.blue(current), Math.round(this.alphaValue * 255.0f), alpha));
        float iconSize = 15.0f;
        this.renderGuiIcon("R", x + 3.5f * scale, this.swatchY - 6.0f * scale, iconSize, scale);
        this.renderOptionLabel(graphics, "color", x + 15.5f * scale, this.swatchY - 1.0f * scale, 7.2f, this.swatchX - 5.0f * scale, y, height);
    }

    @Override
    public void renderOverlay(DrawContext graphics) {
        this.openAnimation.update();
        float progress = this.openAnimation.get();
        if (progress <= 0.01f) {
            return;
        }
        float popupAlpha = this.alpha * progress;
        this.popupWidth = 87.0f * this.scale;
        this.popupHeight = 76.0f * this.scale;
        this.popupX = this.x + this.width + 7.0f * this.scale;
        this.popupY = this.y - 5.0f * this.scale;
        this.paletteX = this.popupX + 7.0f * this.scale;
        this.paletteY = this.popupY + 7.0f * this.scale;
        this.paletteSize = 62.0f * this.scale;
        this.hueX = this.paletteX + this.paletteSize + 5.0f * this.scale;
        this.hueY = this.paletteY;
        this.hueWidth = 7.0f * this.scale;
        this.hueHeight = this.paletteSize;
        float radius = 9.0f * this.scale;
        Render2D.blur(this.popupX, this.popupY, this.popupWidth, this.popupHeight, radius, 1.0f, 1.0f, this.color(255, 255, 255, 255, popupAlpha));
        Render2D.glass(this.popupX, this.popupY, this.popupWidth, this.popupHeight, radius, this.color(255, 255, 255, 82, popupAlpha), 0.64f * popupAlpha, 42.0f, this.color(255, 255, 255, 154, popupAlpha), 0.16f * popupAlpha, true, 0.22f, 0.003f, 1.0f, 0.0f);
        Render2D.glassOutline(this.popupX, this.popupY, this.popupWidth, this.popupHeight, radius, 0.9f * this.scale, this.color(255, 255, 255, 170, popupAlpha), 1.0f, 35.0f, this.color(162, 162, 168, 122, popupAlpha), 0.42f * popupAlpha, false, 0.45f, 0.0015f, 1.0f, 0.0f);
        this.drawPalette(popupAlpha);
        this.drawHueSlider(popupAlpha);
    }

    @Override
    public boolean mouseClicked(Click event, boolean doubled) {
        if (event.button() != 0) {
            return false;
        }
        double mouseX = event.comp_4798();
        double mouseY = event.comp_4799();
        if (this.isPopupVisible()) {
            if (this.hovered(mouseX, mouseY, this.paletteX, this.paletteY, this.paletteSize, this.paletteSize)) {
                this.dragMode = 1;
                this.updatePalette(mouseX, mouseY);
                return true;
            }
            if (this.hovered(mouseX, mouseY, this.hueX, this.hueY, this.hueWidth, this.hueHeight)) {
                this.dragMode = 2;
                this.updateHue(mouseY);
                return true;
            }
        }
        if (this.hovered(mouseX, mouseY, this.swatchX - 3.0f * this.scale, this.swatchY - 3.0f * this.scale, this.swatchSize + 6.0f * this.scale, this.swatchSize + 6.0f * this.scale)) {
            this.setOpen(!this.open);
            return true;
        }
        if (this.open) {
            this.setOpen(false);
        }
        return false;
    }

    @Override
    public boolean wantsMousePriority(Click event) {
        return this.isPopupVisible() && this.hovered(event.comp_4798(), event.comp_4799(), this.popupX, this.popupY, this.popupWidth, this.popupHeight);
    }

    @Override
    public boolean hasOpenPopup() {
        return this.isPopupVisible();
    }

    @Override
    public boolean mouseReleased(Click event) {
        if (this.dragMode == 0) {
            return false;
        }
        this.dragMode = 0;
        return true;
    }

    @Override
    public boolean mouseDragged(Click event, double dragX, double dragY) {
        if (this.dragMode == 0) {
            return false;
        }
        if (this.dragMode == 1) {
            this.updatePalette(event.comp_4798(), event.comp_4799());
        } else if (this.dragMode == 2) {
            this.updateHue(event.comp_4799());
        }
        return true;
    }

    @Override
    public void closePopup() {
        if (this.open) {
            this.setOpen(false);
        }
    }

    private void drawPalette(float popupAlpha) {
        int hueColor = Color.HSBtoRGB(this.hue, 1.0f, 1.0f);
        int topLeft = this.color(255, 255, 255, 255, popupAlpha);
        int topRight = this.color(ColorOption.red(hueColor), ColorOption.green(hueColor), ColorOption.blue(hueColor), 255, popupAlpha);
        int bottom = this.color(0, 0, 0, 255, popupAlpha);
        Render2D.rect(this.paletteX, this.paletteY, this.paletteSize, this.paletteSize, 4.0f * this.scale, topLeft, topRight, bottom, bottom);
        float selectorX = this.paletteX + this.saturation * this.paletteSize;
        float selectorY = this.paletteY + (1.0f - this.brightness) * this.paletteSize;
        Render2D.outline(selectorX - 2.5f * this.scale, selectorY - 2.5f * this.scale, 5.0f * this.scale, 5.0f * this.scale, 1.5f * this.scale, 1.0f * this.scale, this.color(255, 255, 255, 245, popupAlpha));
        Render2D.rect(selectorX - 1.0f * this.scale, selectorY - 1.0f * this.scale, 2.0f * this.scale, 2.0f * this.scale, 0.5f * this.scale, this.color(20, 24, 32, 180, popupAlpha));
    }

    private void drawHueSlider(float popupAlpha) {
        float segmentHeight = this.hueHeight / (float)(HUE_COLORS.length - 1);
        for (int i = 0; i < HUE_COLORS.length - 1; ++i) {
            int top = HUE_COLORS[i];
            int bottom = HUE_COLORS[i + 1];
            float overlap = 0.8f * this.scale;
            float segmentY = this.hueY + (float)i * segmentHeight - (i == 0 ? 0.0f : overlap);
            float segmentBottom = this.hueY + (float)(i + 1) * segmentHeight + (i == HUE_COLORS.length - 2 ? 0.0f : overlap);
            float radius = 1.5f * this.scale;
            Render2D.rect(this.hueX, segmentY, this.hueWidth, segmentBottom - segmentY, i == 0 ? radius : 0.0f, i == 0 ? radius : 0.0f, i == HUE_COLORS.length - 2 ? radius : 0.0f, i == HUE_COLORS.length - 2 ? radius : 0.0f, this.color(ColorOption.red(top), ColorOption.green(top), ColorOption.blue(top), 255, popupAlpha), this.color(ColorOption.red(top), ColorOption.green(top), ColorOption.blue(top), 255, popupAlpha), this.color(ColorOption.red(bottom), ColorOption.green(bottom), ColorOption.blue(bottom), 255, popupAlpha), this.color(ColorOption.red(bottom), ColorOption.green(bottom), ColorOption.blue(bottom), 255, popupAlpha));
        }
        float selectorY = this.hueY + this.hue * this.hueHeight;
        Render2D.rect(this.hueX - 1.0f * this.scale, selectorY - 1.0f * this.scale, this.hueWidth + 2.0f * this.scale, 2.0f * this.scale, 0.0f * this.scale, this.color(255, 255, 255, 255, popupAlpha));
    }

    private void updatePalette(double mouseX, double mouseY) {
        this.saturation = this.clamp((float)((mouseX - (double)this.paletteX) / (double)this.paletteSize), 0.0f, 1.0f);
        this.brightness = 1.0f - this.clamp((float)((mouseY - (double)this.paletteY) / (double)this.paletteSize), 0.0f, 1.0f);
        float alphaZoneTop = this.paletteY + this.paletteSize - 12.0f * this.scale;
        this.alphaValue = mouseY >= (double)alphaZoneTop ? this.clamp((float)((mouseX - (double)this.paletteX) / (double)this.paletteSize), 0.0f, 1.0f) : 1.0f;
        this.syncSetting();
    }

    private void updateHue(double mouseY) {
        this.hue = this.clamp((float)((mouseY - (double)this.hueY) / (double)this.hueHeight), 0.0f, 1.0f);
        this.syncSetting();
    }

    private void applyColor(Color color) {
        float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        this.hue = hsb[0];
        this.saturation = hsb[1];
        this.brightness = hsb[2];
        this.alphaValue = (float)color.getAlpha() / 255.0f;
    }

    private int currentRgb() {
        return Color.HSBtoRGB(this.hue, this.saturation, this.brightness);
    }

    private void syncSetting() {
        int color = this.currentRgb();
        this.setting.setValue(new Color(ColorOption.red(color), ColorOption.green(color), ColorOption.blue(color), Math.round(this.alphaValue * 255.0f)));
    }

    private boolean isPopupVisible() {
        return this.open || this.openAnimation.get() > 0.01f || this.openAnimation.isAlive();
    }

    private void setOpen(boolean open) {
        if (this.open == open) {
            return;
        }
        this.open = open;
        this.openAnimation.run(open ? 1.0 : 0.0, 0.16, Easings.CUBIC_OUT);
    }

    private static int red(int color) {
        return color >>> 16 & 0xFF;
    }

    private static int green(int color) {
        return color >>> 8 & 0xFF;
    }

    private static int blue(int color) {
        return color & 0xFF;
    }

    @Override
    protected int color(int red, int green, int blue, int alpha, float alphaMultiplier) {
        return ColorUtil.rgba(red, green, blue, (int)((float)alpha * alphaMultiplier));
    }
}

