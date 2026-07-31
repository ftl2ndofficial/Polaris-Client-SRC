package polaris.screens.clickgui.impl.options;

import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;

public class BindOption
extends ClickGuiOption {
    private final BindSetting setting;
    private String key;
    private boolean listening;
    private float boxX;
    private float boxY;
    private float boxWidth;
    private float boxHeight;

    public BindOption(BindSetting setting) {
        super(setting.getName());
        this.setting = setting;
        this.key = ((KeyBind)setting.getValue()).getDisplayName();
    }

    @Override
    protected void renderControl(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        if (!this.listening) {
            this.key = ((KeyBind)this.setting.getValue()).getDisplayName();
        }
        String text = this.listening ? "..." : this.key;
        float textSize = 6.0f;
        float textWidth = this.textWidth(text, textSize);
        this.boxWidth = Math.max(15.0f * scale, Math.min(39.0f * scale, textWidth + 10.0f * scale));
        this.boxHeight = 13.0f * scale;
        this.boxX = x + width - this.boxWidth - 6.0f * scale;
        this.boxY = y + 5.5f * scale;
        this.renderGlassControl(this.boxX + 1.0f, this.boxY + 1.0f, this.boxWidth, this.boxHeight, 4.0f * scale, alpha);
        float keyClipX = this.boxX + 4.0f * scale;
        float keyClipWidth = this.boxWidth - 8.0f * scale;
        float keyTextX = keyClipX + Math.max(0.0f, (keyClipWidth - textWidth) / 2.0f);
        this.renderScrollingText(graphics, "bind:value", text, keyTextX, this.boxY + 3.5f * scale, textSize, this.color(255, 255, 255, 235, alpha), keyClipX, this.boxY, keyClipWidth, this.boxHeight, this.boxX, this.boxY, this.boxWidth, this.boxHeight);
        float iconSize = 8.0f;
        this.renderGuiIcon("L", x + 3.5f * scale, this.boxY + 3.5f * scale, iconSize, scale);
        this.renderOptionLabel(graphics, "bind", x + 15.5f * scale, this.boxY + 2.0f * scale, 7.2f, this.boxX - 4.0f * scale, y, height);
    }

    @Override
    public boolean mouseClicked(Click event, boolean doubled) {
        if (this.listening) {
            KeyBind bind = KeyBind.mouse(event.button());
            this.key = bind.getDisplayName();
            this.setting.setValue(bind);
            this.listening = false;
            return true;
        }
        if (event.button() == 0 && this.hovered(event.comp_4798(), event.comp_4799(), this.boxX, this.boxY, this.boxWidth, this.boxHeight)) {
            this.listening = true;
            return true;
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyInput event) {
        if (!this.listening) {
            return false;
        }
        if (event.comp_4795() == 256 || event.comp_4795() == 259) {
            this.setting.setValue(KeyBind.NONE);
        } else {
            this.setting.setValue(KeyBind.keyboard(event.comp_4795()));
        }
        this.key = ((KeyBind)this.setting.getValue()).getDisplayName();
        this.listening = false;
        return true;
    }
}

