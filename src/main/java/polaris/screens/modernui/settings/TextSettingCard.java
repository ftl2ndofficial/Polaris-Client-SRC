package polaris.screens.modernui.settings;

import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.StringSetting;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class TextSettingCard
extends SettingCardComponent<StringSetting> {
    TextSettingCard(StringSetting setting) {
        super(setting);
    }

    @Override
    int order() {
        return 6;
    }

    @Override
    float height(SettingCardContext context) {
        return 18.0f + this.descriptionOffset(context, 92.0f);
    }

    @Override
    void render(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        this.markRow(cardX, y, this.height(context));
        float descriptionOffset = this.descriptionOffset(context, 92.0f);
        float boxX = cardX + 117.0f;
        float boxY = y - 2.0f + descriptionOffset;
        float boxWidth = 52.5f;
        float boxHeight = 12.5f;
        this.state.box(boxX, boxY, boxWidth, boxHeight);
        if (context.focusedText != this.setting) {
            this.state.text = (String)((StringSetting)this.setting).getValue();
            this.state.cursor = Math.min(this.state.cursor, this.state.text.length());
        }
        this.renderNameAndDescription(graphics, context, cardX + 10.0f, y + 4.0f, 92.0f, 92.0f);
        Render2D.rect(boxX, boxY, boxWidth, boxHeight, 2.0f, context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50));
        Render2D.outline(boxX, boxY, boxWidth, boxHeight, 2.0f, 0.15f, context.color(255, 255, 255, 255), context.color(255, 255, 255, 50), context.color(255, 255, 255, 255), context.color(255, 255, 255, 50));
        Render2D.text(FontType.MAINMENUSCREEN, "D", boxX - 10.0f, boxY + 3.0f, 8.0f, context.color(128, 128, 128, 255));
        Render2D.pushScissor(graphics, boxX + 4.0f, boxY, boxWidth - 8.0f, boxHeight);
        String text = this.state.text == null || this.state.text.isEmpty() ? "Text..." : this.state.text;
        int alpha = this.state.text == null || this.state.text.isEmpty() ? 165 : 225;
        Render2D.text(FontType.SEMIBOLD, text, boxX + 4.0f, boxY + 3.5f, 5.0f, context.color(225, 225, 225, alpha));
        if (context.focusedText == this.setting && !this.state.selectedAll && System.currentTimeMillis() / 420L % 2L == 0L) {
            float cursorX = boxX + 4.0f + Render2D.textWidth(FontType.SEMIBOLD, this.state.text.substring(0, Math.min(this.state.cursor, this.state.text.length())), 5.0f) + 1.0f;
            Render2D.rect(cursorX - 1.0f, boxY + 2.5f, 0.65f, 7.0f, 0.0f, context.color(230, 230, 230, 220));
        }
        Render2D.popScissor(graphics);
    }

    @Override
    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        if (event.button() != 0 || !context.inside(event.comp_4798(), event.comp_4799(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
            return false;
        }
        context.focusedText = (StringSetting)this.setting;
        this.state.text = (String)((StringSetting)this.setting).getValue();
        this.state.cursor = this.state.text.length();
        this.state.selectedAll = doubled;
        context.activeColor = null;
        return true;
    }

    @Override
    boolean keyPressed(KeyInput event, SettingCardContext context) {
        boolean control;
        if (context.focusedText != this.setting) {
            return false;
        }
        if (this.state.text == null) {
            this.state.text = (String)((StringSetting)this.setting).getValue();
        }
        boolean bl = control = (event.comp_4797() & 2) != 0;
        if (control && event.comp_4795() == 65) {
            this.state.selectedAll = true;
            this.state.cursor = this.state.text.length();
            return true;
        }
        if (control && event.comp_4795() == 67) {
            context.setClipboard(this.state.text);
            return true;
        }
        if (control && event.comp_4795() == 86) {
            this.insertText(context.getClipboard());
            return true;
        }
        if (event.comp_4795() == 259) {
            if (this.state.selectedAll) {
                this.state.text = "";
                this.state.cursor = 0;
                this.state.selectedAll = false;
            } else if (this.state.cursor > 0) {
                this.state.text = this.state.text.substring(0, this.state.cursor - 1) + this.state.text.substring(this.state.cursor);
                --this.state.cursor;
            }
            ((StringSetting)this.setting).setValue(this.state.text);
            return true;
        }
        if (event.comp_4795() == 261) {
            if (this.state.selectedAll) {
                this.state.text = "";
                this.state.cursor = 0;
                this.state.selectedAll = false;
            } else if (this.state.cursor < this.state.text.length()) {
                this.state.text = this.state.text.substring(0, this.state.cursor) + this.state.text.substring(this.state.cursor + 1);
            }
            ((StringSetting)this.setting).setValue(this.state.text);
            return true;
        }
        if (event.comp_4795() == 263) {
            this.state.cursor = Math.max(0, this.state.cursor - 1);
            this.state.selectedAll = false;
            return true;
        }
        if (event.comp_4795() == 262) {
            this.state.cursor = Math.min(this.state.text.length(), this.state.cursor + 1);
            this.state.selectedAll = false;
            return true;
        }
        if (event.comp_4795() == 257 || event.comp_4795() == 335 || event.comp_4795() == 256) {
            context.focusedText = null;
            this.state.selectedAll = false;
            return true;
        }
        return true;
    }

    @Override
    boolean charTyped(CharInput event, SettingCardContext context) {
        if (context.focusedText != this.setting || !event.isValidChar()) {
            return false;
        }
        this.insertText(event.asString());
        return true;
    }

    private void insertText(String text) {
        if (text == null || text.isEmpty()) {
            return;
        }
        if (this.state.text == null) {
            this.state.text = (String)((StringSetting)this.setting).getValue();
        }
        String cleaned = text.replace("\r", "").replace("\n", " ");
        if (this.state.selectedAll) {
            this.state.text = cleaned;
            this.state.selectedAll = false;
        } else {
            this.state.text = this.state.text.substring(0, this.state.cursor) + cleaned + this.state.text.substring(this.state.cursor);
        }
        this.state.cursor = Math.min(this.state.text.length(), this.state.cursor + cleaned.length());
        ((StringSetting)this.setting).setValue(this.state.text);
        this.state.text = (String)((StringSetting)this.setting).getValue();
        this.state.cursor = Math.min(this.state.cursor, this.state.text.length());
    }
}

