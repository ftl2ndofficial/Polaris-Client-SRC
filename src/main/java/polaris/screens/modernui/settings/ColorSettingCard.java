package polaris.screens.modernui.settings;

import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.ColorSetting;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class ColorSettingCard
extends SettingCardComponent<ColorSetting> {
    ColorSettingCard(ColorSetting setting) {
        super(setting);
    }

    @Override
    int order() {
        return 4;
    }

    @Override
    float height(SettingCardContext context) {
        return this.height(this.descriptionLines(context, 131.0f).size());
    }

    @Override
    void render(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        List<String> descriptionLines = this.descriptionLines(context, 131.0f);
        float rowHeight = this.height(descriptionLines.size());
        this.markRow(cardX, y, rowHeight);
        float rowX = cardX + 8.0f;
        float rowY = y - 3.0f;
        this.state.box(rowX, rowY, 162.0f, rowHeight);
        this.state.colorX = cardX + 158.5f;
        this.state.colorY = rowY + 5.0f;
        this.state.colorWidth = 9.0f;
        this.state.colorHeight = 9.0f;
        this.updateStateFromSetting(context);
        Render2D.outline(this.state.colorX, this.state.colorY, 9.0f, 9.0f, 3.5f, 0.5f, context.color(255, 255, 255, 255), context.color(255, 255, 255, 50), context.color(255, 255, 255, 255), context.color(255, 255, 255, 50));
        Render2D.rect(this.state.colorX, this.state.colorY, 9.0f, 9.0f, 3.5f, context.multiplyAlpha(((ColorSetting)this.setting).getValue().getRGB(), 1.0f), context.multiplyAlpha(((ColorSetting)this.setting).getValue().getRGB(), 1.0f), context.multiplyAlpha(((ColorSetting)this.setting).getValue().getRGB(), 1.0f), context.multiplyAlpha(((ColorSetting)this.setting).getValue().getRGB(), 1.0f));
        Render2D.text(FontType.MAINMENUSCREEN, "J", this.state.colorX - 11.0f, this.state.colorY + 0.5f, 8.0f, context.color(128, 128, 128, 255));
        context.renderClippedText(graphics, FontType.SEMIBOLD, ((ColorSetting)this.setting).getName(), cardX + 10.0f, rowY + 3.0f, 131.0f, 6.0f, new Color(225, 225, 225, 255).getRGB());
        if (!descriptionLines.isEmpty()) {
            context.renderWrappedText(graphics, FontType.SEMIBOLD, descriptionLines, cardX + 10.0f, rowY + 10.5f, 131.0f, 5.0f, 5.5f, new Color(145, 145, 145, 190).getRGB());
        }
    }

    @Override
    void renderFloatingOverlay(DrawContext graphics, SettingCardContext context) {
        boolean active = context.activeColor == this.setting && this.state.visible;
        this.state.colorPickerAnimation.setDirection(active ? Direction.FORWARDS : Direction.BACKWARDS);
        float animation = context.clamp(this.state.colorPickerAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        if (animation <= 0.01f) {
            return;
        }
        if (active) {
            this.state.popupWidth = 87.0f;
            this.state.popupHeight = 76.0f;
            this.state.popupX = this.state.colorX - this.state.popupWidth - 6.0f;
            this.state.popupY = this.state.colorY - 4.0f;
            this.state.paletteX = this.state.popupX + 7.0f;
            this.state.paletteY = this.state.popupY + 7.0f;
            this.state.paletteSize = 62.0f;
            this.state.hueX = this.state.paletteX + this.state.paletteSize + 5.0f;
            this.state.hueY = this.state.paletteY;
            this.state.hueWidth = 7.0f;
            this.state.hueHeight = this.state.paletteSize;
        } else if (this.state.popupWidth <= 0.0f || this.state.popupHeight <= 0.0f) {
            return;
        }
        Render2D.rect(this.state.popupX, this.state.popupY, this.state.popupWidth, this.state.popupHeight, 5.0f, context.withAlpha(new Color(125, 125, 125, 220), animation), context.withAlpha(new Color(125, 125, 125, 220), animation), context.withAlpha(new Color(115, 115, 115, 220), animation), context.withAlpha(new Color(115, 115, 115, 220), animation));
        Render2D.outline(this.state.popupX, this.state.popupY, this.state.popupWidth, this.state.popupHeight, 5.0f, 0.35f, context.withAlpha(new Color(255, 255, 255, 90), animation), context.withAlpha(new Color(255, 255, 255, 45), animation), context.withAlpha(new Color(255, 255, 255, 90), animation), context.withAlpha(new Color(255, 255, 255, 45), animation));
        int hueColor = Color.HSBtoRGB(this.state.hue, 1.0f, 1.0f);
        Render2D.rect(this.state.paletteX, this.state.paletteY, this.state.paletteSize, this.state.paletteSize, 4.0f, this.colorWithAlpha(255, 255, 255, animation), this.colorWithAlpha(SettingCardContext.red(hueColor), SettingCardContext.green(hueColor), SettingCardContext.blue(hueColor), animation), this.colorWithAlpha(0, 0, 0, animation), this.colorWithAlpha(0, 0, 0, animation));
        float selectorX = this.state.paletteX + this.state.saturation * this.state.paletteSize;
        float selectorY = this.state.paletteY + (1.0f - this.state.brightness) * this.state.paletteSize;
        Render2D.outline(selectorX - 2.5f, selectorY - 2.5f, 5.0f, 5.0f, 1.5f, 1.0f, context.withAlpha(new Color(255, 255, 255, 245), animation));
        int[] hueColors = new int[]{Color.HSBtoRGB(0.0f, 1.0f, 1.0f), Color.HSBtoRGB(0.16666667f, 1.0f, 1.0f), Color.HSBtoRGB(0.33333334f, 1.0f, 1.0f), Color.HSBtoRGB(0.5f, 1.0f, 1.0f), Color.HSBtoRGB(0.6666667f, 1.0f, 1.0f), Color.HSBtoRGB(0.8333333f, 1.0f, 1.0f), Color.HSBtoRGB(1.0f, 1.0f, 1.0f)};
        float segmentHeight = this.state.hueHeight / (float)(hueColors.length - 1);
        for (int i = 0; i < hueColors.length - 1; ++i) {
            int top = hueColors[i];
            int bottom = hueColors[i + 1];
            float segmentY = this.state.hueY + (float)i * segmentHeight;
            Render2D.rect(this.state.hueX, segmentY, this.state.hueWidth, segmentHeight + 0.8f, i == 0 ? 1.5f : 0.0f, i == 0 ? 1.5f : 0.0f, i == hueColors.length - 2 ? 1.5f : 0.0f, i == hueColors.length - 2 ? 1.5f : 0.0f, this.colorWithAlpha(SettingCardContext.red(top), SettingCardContext.green(top), SettingCardContext.blue(top), animation), this.colorWithAlpha(SettingCardContext.red(top), SettingCardContext.green(top), SettingCardContext.blue(top), animation), this.colorWithAlpha(SettingCardContext.red(bottom), SettingCardContext.green(bottom), SettingCardContext.blue(bottom), animation), this.colorWithAlpha(SettingCardContext.red(bottom), SettingCardContext.green(bottom), SettingCardContext.blue(bottom), animation));
        }
        Render2D.rect(this.state.hueX - 1.0f, this.state.hueY + this.state.hue * this.state.hueHeight - 1.0f, this.state.hueWidth + 2.0f, 2.0f, 0.0f, this.colorWithAlpha(255, 255, 255, animation));
    }

    @Override
    boolean mouseClickedOverlay(Click event, SettingCardContext context) {
        if (context.activeColor != this.setting || event.button() != 0) {
            return false;
        }
        if (!this.state.visible) {
            context.activeColor = null;
            return false;
        }
        if (context.inside(event.comp_4798(), event.comp_4799(), this.state.paletteX, this.state.paletteY, this.state.paletteSize, this.state.paletteSize)) {
            context.draggingColor = (ColorSetting)this.setting;
            context.draggingColorPart = 1;
            this.updateValue(context, event.comp_4798(), event.comp_4799(), 1);
            return true;
        }
        if (context.inside(event.comp_4798(), event.comp_4799(), this.state.hueX, this.state.hueY, this.state.hueWidth, this.state.hueHeight)) {
            context.draggingColor = (ColorSetting)this.setting;
            context.draggingColorPart = 2;
            this.updateValue(context, event.comp_4798(), event.comp_4799(), 2);
            return true;
        }
        if (!context.inside(event.comp_4798(), event.comp_4799(), this.state.colorX, this.state.colorY, this.state.colorWidth, this.state.colorHeight)) {
            context.activeColor = null;
        }
        return false;
    }

    @Override
    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        if (event.button() != 0 || !context.inside(event.comp_4798(), event.comp_4799(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
            return false;
        }
        context.activeColor = context.activeColor == this.setting ? null : (ColorSetting)this.setting;
        return true;
    }

    @Override
    boolean mouseReleased(Click event, SettingCardContext context) {
        if (context.draggingColor != this.setting) {
            return false;
        }
        context.draggingColor = null;
        context.draggingColorPart = 0;
        return true;
    }

    @Override
    boolean mouseDragged(Click event, double dragX, double dragY, SettingCardContext context) {
        if (context.draggingColor != this.setting) {
            return false;
        }
        this.updateValue(context, event.comp_4798(), event.comp_4799(), context.draggingColorPart);
        return true;
    }

    private void updateValue(SettingCardContext context, double mouseX, double mouseY, int part) {
        if (part == 1) {
            this.state.saturation = context.clamp((float)((mouseX - (double)this.state.paletteX) / (double)this.state.paletteSize), 0.0f, 1.0f);
            this.state.brightness = 1.0f - context.clamp((float)((mouseY - (double)this.state.paletteY) / (double)this.state.paletteSize), 0.0f, 1.0f);
        } else if (part == 2) {
            this.state.hue = context.clamp((float)((mouseY - (double)this.state.hueY) / (double)this.state.hueHeight), 0.0f, 1.0f);
        }
        int rgb = Color.HSBtoRGB(this.state.hue, this.state.saturation, this.state.brightness);
        ((ColorSetting)this.setting).setValue(new Color(SettingCardContext.red(rgb), SettingCardContext.green(rgb), SettingCardContext.blue(rgb), ((ColorSetting)this.setting).getValue().getAlpha()));
        this.state.colorSynced = true;
    }

    private void updateStateFromSetting(SettingCardContext context) {
        if (context.draggingColor == this.setting) {
            return;
        }
        Color color = ((ColorSetting)this.setting).getValue();
        float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        this.state.hue = hsb[0];
        this.state.saturation = hsb[1];
        this.state.brightness = hsb[2];
        this.state.colorSynced = true;
    }

    private float height(int descriptionLineCount) {
        if (descriptionLineCount <= 0) {
            return 18.0f;
        }
        return 17.0f + (float)(descriptionLineCount - 1) * 5.5f;
    }

    private int colorWithAlpha(int red, int green, int blue, float alpha) {
        return new Color(red, green, blue, Math.max(0, Math.min(255, Math.round(255.0f * alpha)))).getRGB();
    }
}

