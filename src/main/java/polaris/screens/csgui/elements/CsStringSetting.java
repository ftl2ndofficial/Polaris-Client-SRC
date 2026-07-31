package polaris.screens.csgui.elements;

import polaris.api.settings.impl.StringSetting;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.screens.csgui.elements.TextInputField;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class CsStringSetting
extends CsSettingComponent<StringSetting> {
    public static CsStringSetting editing;
    private final TextInputField textField;
    private static final float NAME_SIZE = 9.5f;
    private static final float INPUT_H = 18.0f;
    private final SimpleLinearAnimation focusAnim = new SimpleLinearAnimation(150L);

    public CsStringSetting(StringSetting setting, float width) {
        super(setting, width);
        this.height = CsStringSetting.sc(28.0f);
        this.textField = new TextInputField(0.0f, 0.0f, width, CsStringSetting.sc(18.0f), CsStringSetting.sc(5.0f));
        this.textField.setBackgroundColor(CsStringSetting.rgba(255, 255, 255, 20));
        this.textField.setChangeCallback(v -> setting.setValue(v));
    }

    @Override
    public float getHeight() {
        return CsStringSetting.sc(28.0f);
    }

    @Override
    public void setWidth(float width) {
        super.setWidth(width);
        float pad = CsStringSetting.sc(2.5f);
        this.textField.setSize(Math.max(CsStringSetting.sc(20.0f), width - pad * 2.0f), CsStringSetting.sc(18.0f));
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        boolean focused;
        this.height = this.getHeight();
        float nameSz = CsStringSetting.sc(9.5f);
        float inputH = CsStringSetting.sc(18.0f);
        float pad = CsStringSetting.sc(2.5f);
        float rowX = x + pad;
        float rowW = Math.max(CsStringSetting.sc(8.0f), this.width - pad * 2.0f);
        CsStringSetting.drawClippedText(FontType.INTER_SEMI, ((StringSetting)this.setting).getName(), rowX, y + CsStringSetting.sc(0.5f), rowW, nameSz, CsStringSetting.withAlpha(-3223339, alpha));
        float inputY = y + this.height - inputH;
        boolean bl = focused = editing == this;
        if (focused) {
            this.focusAnim.show();
        } else {
            this.focusAnim.hide();
        }
        float fp = this.focusAnim.getProgress();
        int bg = CsStringSetting.blend(CsStringSetting.rgba(255, 255, 255, Math.round((float)alpha * 0.06f)), CsStringSetting.themeAccent(Math.round((float)alpha * 0.14f)), fp);
        Render2D.rect(rowX, inputY, rowW, inputH, CsStringSetting.sc(6.0f), bg);
        Render2D.outline(rowX, inputY, rowW, inputH, CsStringSetting.sc(6.0f), 1.1f, CsStringSetting.blend(CsStringSetting.rgba(255, 255, 255, Math.round((float)alpha * 0.14f)), CsStringSetting.themeAccent(Math.round((float)alpha * 0.55f)), fp));
        if (focused) {
            this.textField.setPosition(rowX, inputY);
            this.textField.setSize(rowW, inputH);
            this.textField.setTextSize(CsStringSetting.sc(9.0f));
            this.textField.render(null);
        } else {
            String val = (String)((StringSetting)this.setting).getValue();
            if (val == null || val.isEmpty()) {
                float phSz = CsStringSetting.sc(8.0f);
                CsStringSetting.drawClippedText(FontType.INTER_SEMI, "Click to edit\u2026", rowX + CsStringSetting.sc(7.0f), inputY + (inputH - phSz) * 0.5f, rowW - CsStringSetting.sc(14.0f), phSz, CsStringSetting.withAlpha(-6907226, alpha));
            } else {
                float vSz = CsStringSetting.sc(9.0f);
                CsStringSetting.drawClippedText(FontType.INTER_SEMI, val, rowX + CsStringSetting.sc(7.0f), inputY + (inputH - vSz) * 0.5f, rowW - CsStringSetting.sc(14.0f), vSz, CsStringSetting.withAlpha(-3618094, alpha));
            }
        }
        this.updateHoverState(this.hovered(x, y, mouseX, mouseY));
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        if (button != 0) {
            return;
        }
        float pad = CsStringSetting.sc(2.5f);
        float rowX = x + pad;
        float rowW = Math.max(CsStringSetting.sc(8.0f), this.width - pad * 2.0f);
        float inputH = CsStringSetting.sc(18.0f);
        float inputY = y + this.height - inputH;
        if (editing == this) {
            if (mouseX < (double)rowX || mouseX > (double)(rowX + rowW) || mouseY < (double)inputY || mouseY > (double)(inputY + inputH)) {
                editing = null;
                this.textField.setFocused(false);
            } else {
                this.textField.mouseClicked(mouseX, mouseY, button);
            }
            return;
        }
        if (mouseX >= (double)rowX && mouseX <= (double)(rowX + rowW) && mouseY >= (double)inputY && mouseY <= (double)(inputY + inputH)) {
            if (editing != null) {
                CsStringSetting.editing.textField.setFocused(false);
            }
            editing = this;
            this.textField.setText(((StringSetting)this.setting).getValue() != null ? (String)((StringSetting)this.setting).getValue() : "");
            this.textField.setPosition(rowX, inputY);
            this.textField.setSize(rowW, inputH);
            this.textField.setFocused(true);
        }
    }

    public boolean keyPressed(int key, int scan, int mods) {
        if (editing != this) {
            return false;
        }
        if (key == 256 || key == 257 || key == 335) {
            editing = null;
            this.textField.setFocused(false);
            return true;
        }
        return this.textField.keyPressed(key, scan, mods);
    }

    public boolean charTyped(char c, int mods) {
        if (editing != this) {
            return false;
        }
        return this.textField.charTyped(c, mods);
    }
}

