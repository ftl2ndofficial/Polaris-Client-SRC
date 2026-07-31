package polaris.screens.csgui.elements;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;
import polaris.api.settings.impl.ColorSetting;
import polaris.screens.csgui.elements.CsColorSetting;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsColorPicker {
    private static final CsColorPicker INSTANCE = new CsColorPicker();
    private static final float WIDTH = 132.0f;
    private static final float HEIGHT = 142.0f;
    private static final int[] HUE_COLORS = CsColorPicker.makeHueColors();
    private float x;
    private float y;
    private float hue;
    private float saturation = 1.0f;
    private float brightness = 1.0f;
    private float alphaValue = 1.0f;
    private boolean draggingWindow;
    private float dragOffX;
    private float dragOffY;
    private int dragTarget;
    private boolean editingHex;
    private String hexText = "";
    private ColorSetting currentSetting;
    private boolean open;
    private final SimpleLinearAnimation animation = new SimpleLinearAnimation(180L);
    private float svX;
    private float svY;
    private float svSize;
    private float hueX;
    private float hueY;
    private float hueW;
    private float hueH;
    private float alphaX;
    private float alphaY;
    private float alphaW;
    private float alphaH;
    private float hexX;
    private float hexY;
    private float hexW;
    private float hexH;
    private float previewX;
    private float previewY;
    private float previewW;
    private float previewH;
    private float clampMinX;
    private float clampMinY;
    private float clampMaxX;
    private float clampMaxY;
    private boolean hasClamp;

    private CsColorPicker() {
    }

    public static CsColorPicker get() {
        return INSTANCE;
    }

    public void open(ColorSetting setting, float openX, float openY) {
        this.currentSetting = setting;
        this.x = openX;
        this.y = openY;
        this.applyColor(setting.getRawValue());
        this.open = true;
        this.animation.show();
        this.editingHex = false;
        this.clampToBounds();
    }

    public void setClampBounds(float minX, float minY, float maxX, float maxY) {
        this.clampMinX = minX;
        this.clampMinY = minY;
        this.clampMaxX = maxX;
        this.clampMaxY = maxY;
        this.hasClamp = true;
        this.clampToBounds();
    }

    public void clearClamp() {
        this.hasClamp = false;
    }

    private void clampToBounds() {
        if (!this.hasClamp) {
            return;
        }
        if (this.x + 132.0f > this.clampMaxX) {
            this.x = this.clampMaxX - 132.0f;
        }
        if (this.y + 142.0f > this.clampMaxY) {
            this.y = this.clampMaxY - 142.0f;
        }
        if (this.x < this.clampMinX) {
            this.x = this.clampMinX;
        }
        if (this.y < this.clampMinY) {
            this.y = this.clampMinY;
        }
    }

    public void close() {
        if (this.open) {
            this.open = false;
            this.animation.hide();
        }
        this.draggingWindow = false;
        this.dragTarget = 0;
        this.editingHex = false;
    }

    public boolean isOpen() {
        return this.open || this.animation.getProgress() > 0.01f;
    }

    public void render(DrawContext graphics, int mouseX, int mouseY) {
        float progress = this.animation.getProgress();
        if (progress <= 0.005f) {
            return;
        }
        if (this.open) {
            this.animation.show();
        }
        if (this.dragTarget != 0 || this.draggingWindow) {
            long w = GLFW.glfwGetCurrentContext();
            if (w != 0L && GLFW.glfwGetMouseButton((long)w, (int)0) == 1) {
                if (this.draggingWindow) {
                    this.x = (float)mouseX - this.dragOffX;
                    this.y = (float)mouseY - this.dragOffY;
                    this.clampToBounds();
                } else if (this.dragTarget == 1) {
                    this.updateSV(mouseX, mouseY);
                } else if (this.dragTarget == 2) {
                    this.updateHue(mouseY);
                } else if (this.dragTarget == 3) {
                    this.updateAlpha(mouseY);
                }
            } else {
                this.dragTarget = 0;
                this.draggingWindow = false;
            }
        }
        this.layout();
        int a = Math.round(255.0f * progress);
        int bg = ColorUtil.rgba(12, 13, 18, Math.round(240.0f * progress));
        int accent = CsSettingComponent.themeAccent;
        Render2D.rect(this.x, this.y, 132.0f, 142.0f, 7.0f, bg);
        Render2D.outline(this.x, this.y, 132.0f, 142.0f, 7.0f, 0.65f, ColorUtil.rgba(255, 255, 255, Math.round(24.0f * progress)));
        Render2D.rect(this.x, this.y, 132.0f, 17.0f, 7.0f, 7.0f, 0.0f, 0.0f, ColorUtil.rgba(255, 255, 255, Math.round(7.0f * progress)));
        Render2D.text(FontType.INTER_SEMI, "Color", this.x + 7.0f, this.y + 4.5f, 8.0f, ColorUtil.rgba(220, 222, 230, a));
        Render2D.text(FontType.INTER_MEDIUM, "x", this.x + 132.0f - 12.0f, this.y + 4.0f, 8.0f, ColorUtil.rgba(200, 90, 90, a));
        this.drawSV(progress);
        this.drawHue(progress);
        this.drawAlpha(progress);
        this.drawHex(a);
        this.drawPreview(progress);
        Render2D.rect(this.x + 7.0f, this.y + 16.0f, 22.0f, 1.1f, 0.5f, ColorUtil.withAlpha(accent, Math.round(200.0f * progress)));
    }

    private void layout() {
        float pad = 7.0f;
        float titleH = 18.0f;
        this.svSize = 84.0f;
        this.svX = this.x + pad;
        this.svY = this.y + titleH + 3.0f;
        float sliderW = 7.0f;
        float gap = 4.0f;
        this.hueX = this.svX + this.svSize + gap;
        this.hueY = this.svY;
        this.hueW = sliderW;
        this.hueH = this.svSize;
        this.alphaX = this.hueX + this.hueW + gap;
        this.alphaY = this.svY;
        this.alphaW = sliderW;
        this.alphaH = this.svSize;
        float bottomY = this.svY + this.svSize + 6.0f;
        this.hexX = this.svX;
        this.hexY = bottomY;
        this.hexW = 62.0f;
        this.hexH = 16.0f;
        this.previewX = this.hexX + this.hexW + 5.0f;
        this.previewY = bottomY;
        this.previewW = 132.0f - pad * 2.0f - this.hexW - 5.0f;
        this.previewH = 16.0f;
    }

    private void drawSV(float p) {
        int hueColor = Color.HSBtoRGB(this.hue, 1.0f, 1.0f);
        int a = Math.round(255.0f * p);
        int hr = ColorUtil.getRed(hueColor);
        int hg = ColorUtil.getGreen(hueColor);
        int hb = ColorUtil.getBlue(hueColor);
        Render2D.rect(this.svX, this.svY, this.svSize, this.svSize, 5.0f, ColorUtil.rgba(255, 255, 255, a), ColorUtil.rgba(hr, hg, hb, a), ColorUtil.rgba(hr, hg, hb, a), ColorUtil.rgba(255, 255, 255, a));
        Render2D.rect(this.svX, this.svY, this.svSize, this.svSize, 5.0f, 0, 0, ColorUtil.rgba(0, 0, 0, a), ColorUtil.rgba(0, 0, 0, a));
        float sx = this.svX + this.saturation * this.svSize;
        float sy = this.svY + (1.0f - this.brightness) * this.svSize;
        Render2D.outline(sx - 3.0f, sy - 3.0f, 6.0f, 6.0f, 3.0f, 1.0f, ColorUtil.rgba(255, 255, 255, Math.round(240.0f * p)));
        Render2D.rect(sx - 1.5f, sy - 1.5f, 3.0f, 3.0f, 1.5f, ColorUtil.rgba(20, 22, 28, Math.round(200.0f * p)));
    }

    private void drawHue(float p) {
        float seg = this.hueH / (float)(HUE_COLORS.length - 1);
        int a = Math.round(255.0f * p);
        for (int i = 0; i < HUE_COLORS.length - 1; ++i) {
            int top = HUE_COLORS[i];
            int bot = HUE_COLORS[i + 1];
            float y0 = this.hueY + (float)i * seg;
            Render2D.rect(this.hueX, y0, this.hueW, seg + 0.6f, 0.0f, ColorUtil.rgba(ColorUtil.getRed(top), ColorUtil.getGreen(top), ColorUtil.getBlue(top), a), ColorUtil.rgba(ColorUtil.getRed(top), ColorUtil.getGreen(top), ColorUtil.getBlue(top), a), ColorUtil.rgba(ColorUtil.getRed(bot), ColorUtil.getGreen(bot), ColorUtil.getBlue(bot), a), ColorUtil.rgba(ColorUtil.getRed(bot), ColorUtil.getGreen(bot), ColorUtil.getBlue(bot), a));
        }
        float selY = this.hueY + this.hue * this.hueH;
        Render2D.rect(this.hueX - 1.5f, selY - 1.2f, this.hueW + 3.0f, 2.4f, 1.0f, ColorUtil.rgba(255, 255, 255, Math.round(255.0f * p)));
    }

    private void drawAlpha(float p) {
        int rgb = this.currentRgb();
        int r = ColorUtil.getRed(rgb);
        int g = ColorUtil.getGreen(rgb);
        int b = ColorUtil.getBlue(rgb);
        Render2D.rect(this.alphaX, this.alphaY, this.alphaW, this.alphaH, 2.0f, ColorUtil.rgba(r, g, b, 0), ColorUtil.rgba(r, g, b, Math.round(255.0f * p)), ColorUtil.rgba(r, g, b, Math.round(255.0f * p)), ColorUtil.rgba(r, g, b, 0));
        float selY = this.alphaY + (1.0f - this.alphaValue) * this.alphaH;
        Render2D.rect(this.alphaX - 1.5f, selY - 1.2f, this.alphaW + 3.0f, 2.4f, 1.0f, ColorUtil.rgba(255, 255, 255, Math.round(255.0f * p)));
    }

    private void drawHex(int a) {
        Render2D.rect(this.hexX, this.hexY, this.hexW, this.hexH, 4.0f, ColorUtil.rgba(255, 255, 255, Math.round(10.0f * ((float)a / 255.0f))));
        Render2D.outline(this.hexX, this.hexY, this.hexW, this.hexH, 4.0f, 0.6f, this.editingHex ? ColorUtil.withAlpha(CsSettingComponent.themeAccent, a) : ColorUtil.rgba(255, 255, 255, Math.round(40.0f * ((float)a / 255.0f))));
        String display = this.editingHex ? "#" + this.hexText : String.format("#%06X", this.currentRgb() & 0xFFFFFF);
        Render2D.text(FontType.INTER_MEDIUM, display, this.hexX + 5.0f, this.hexY + (this.hexH - 8.5f) * 0.5f, 8.5f, ColorUtil.rgba(210, 212, 220, a));
    }

    private void drawPreview(float p) {
        int rgb = this.currentRgb();
        int col = ColorUtil.rgba(ColorUtil.getRed(rgb), ColorUtil.getGreen(rgb), ColorUtil.getBlue(rgb), Math.round(this.alphaValue * 255.0f * p));
        Render2D.rect(this.previewX, this.previewY, this.previewW, this.previewH, 4.0f, col);
        Render2D.outline(this.previewX, this.previewY, this.previewW, this.previewH, 4.0f, 0.6f, ColorUtil.rgba(255, 255, 255, Math.round(40.0f * p)));
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.isOpen() || button != 0) {
            return false;
        }
        float mx = (float)mouseX;
        float my = (float)mouseY;
        this.layout();
        if (mx >= this.x + 132.0f - 18.0f && mx <= this.x + 132.0f && my >= this.y && my <= this.y + 20.0f) {
            this.close();
            return true;
        }
        if (mx >= this.svX && mx <= this.svX + this.svSize && my >= this.svY && my <= this.svY + this.svSize) {
            this.dragTarget = 1;
            this.updateSV(mx, my);
            return true;
        }
        if (mx >= this.hueX && mx <= this.hueX + this.hueW && my >= this.hueY && my <= this.hueY + this.hueH) {
            this.dragTarget = 2;
            this.updateHue(my);
            return true;
        }
        if (mx >= this.alphaX && mx <= this.alphaX + this.alphaW && my >= this.alphaY && my <= this.alphaY + this.alphaH) {
            this.dragTarget = 3;
            this.updateAlpha(my);
            return true;
        }
        if (mx >= this.hexX && mx <= this.hexX + this.hexW && my >= this.hexY && my <= this.hexY + this.hexH) {
            this.editingHex = true;
            this.hexText = String.format("%06X", this.currentRgb() & 0xFFFFFF);
            return true;
        }
        if (this.editingHex) {
            this.commitHex();
            this.editingHex = false;
        }
        if (mx >= this.x && mx <= this.x + 132.0f && my >= this.y && my <= this.y + 142.0f) {
            if (my <= this.y + 20.0f) {
                this.draggingWindow = true;
                this.dragOffX = mx - this.x;
                this.dragOffY = my - this.y;
            }
            return true;
        }
        this.close();
        return false;
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        this.draggingWindow = false;
        if (this.dragTarget != 0) {
            this.dragTarget = 0;
            return true;
        }
        return false;
    }

    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (!this.editingHex) {
            if (key == 256 && this.isOpen()) {
                this.close();
                return true;
            }
            return false;
        }
        if (key == 257 || key == 256) {
            this.commitHex();
            this.editingHex = false;
            return true;
        }
        if (key == 259 && !this.hexText.isEmpty()) {
            this.hexText = this.hexText.substring(0, this.hexText.length() - 1);
            return true;
        }
        return false;
    }

    public boolean charTyped(char codePoint, int modifiers) {
        if (!this.editingHex || this.hexText.length() >= 6) {
            return false;
        }
        String c = String.valueOf(codePoint).toUpperCase();
        if (c.matches("[0-9A-F]")) {
            this.hexText = this.hexText + c;
            return true;
        }
        return false;
    }

    private void updateSV(float mx, float my) {
        this.saturation = CsColorPicker.clamp((mx - this.svX) / this.svSize, 0.0f, 1.0f);
        this.brightness = 1.0f - CsColorPicker.clamp((my - this.svY) / this.svSize, 0.0f, 1.0f);
        this.syncSetting();
    }

    private void updateHue(float my) {
        this.hue = CsColorPicker.clamp((my - this.hueY) / this.hueH, 0.0f, 1.0f);
        this.syncSetting();
    }

    private void updateAlpha(float my) {
        this.alphaValue = 1.0f - CsColorPicker.clamp((my - this.alphaY) / this.alphaH, 0.0f, 1.0f);
        this.syncSetting();
    }

    private void commitHex() {
        try {
            String h = this.hexText.replace("#", "");
            if (h.isEmpty()) {
                return;
            }
            int rgb = Integer.parseInt(h, 16);
            Color c = new Color(rgb);
            float[] hsb = Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), null);
            this.hue = hsb[0];
            this.saturation = hsb[1];
            this.brightness = hsb[2];
            this.syncSetting();
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        this.hexText = "";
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
        if (this.currentSetting == null) {
            return;
        }
        int rgb = this.currentRgb();
        this.currentSetting.setSyncTheme(false);
        Color c = new Color(ColorUtil.getRed(rgb), ColorUtil.getGreen(rgb), ColorUtil.getBlue(rgb), Math.round(this.alphaValue * 255.0f));
        this.currentSetting.setValue(c);
        CsColorSetting.pushRecent(c.getRGB());
    }

    private static float clamp(float v, float min, float max) {
        return Math.max(min, Math.min(max, v));
    }

    private static int[] makeHueColors() {
        return new int[]{Color.HSBtoRGB(0.0f, 1.0f, 1.0f), Color.HSBtoRGB(0.16666667f, 1.0f, 1.0f), Color.HSBtoRGB(0.33333334f, 1.0f, 1.0f), Color.HSBtoRGB(0.5f, 1.0f, 1.0f), Color.HSBtoRGB(0.6666667f, 1.0f, 1.0f), Color.HSBtoRGB(0.8333333f, 1.0f, 1.0f), Color.HSBtoRGB(1.0f, 1.0f, 1.0f)};
    }
}

