package polaris.screens.csgui.elements;

import polaris.api.settings.impl.BooleanSetting;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class CsBooleanSetting
extends CsSettingComponent<BooleanSetting> {
    private static final float NAME_SIZE = 8.5f;
    private static final float BOX = 12.5f;
    private static final String KEYBOARD_ICON = "m";
    private static final float KEY_ICON_SIZE = 9.0f;
    private static final float KEY_ICON_GAP = 4.5f;
    private final SimpleLinearAnimation toggleAnim = new SimpleLinearAnimation(220L);
    private final SimpleLinearAnimation textColorAnim = new SimpleLinearAnimation(260L);

    public CsBooleanSetting(BooleanSetting setting, float width) {
        super(setting, width);
        this.height = CsBooleanSetting.sc(16.0f);
        this.toggleAnim.setImmediate((Boolean)setting.getValue());
        this.textColorAnim.setImmediate((Boolean)setting.getValue());
    }

    @Override
    public float getHeight() {
        return CsBooleanSetting.sc(16.0f);
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        this.height = this.getHeight();
        float va = this.getVisibilityAlpha();
        if (va <= 0.005f) {
            return;
        }
        int a = Math.round((float)alpha * va);
        boolean on = (Boolean)((BooleanSetting)this.setting).getValue();
        if (on) {
            this.toggleAnim.show();
            this.textColorAnim.show();
        } else {
            this.toggleAnim.hide();
            this.textColorAnim.hide();
        }
        boolean hov = this.hovered(x, y, mouseX, mouseY);
        this.updateHoverState(hov);
        float hp = this.hoverAnimation.getProgress();
        float p = this.toggleAnim.getProgress();
        float tp = this.textColorAnim.getProgress();
        float nameSz = CsBooleanSetting.sc(8.5f);
        float boxBase = CsBooleanSetting.sc(12.5f);
        float keySz = CsBooleanSetting.sc(9.0f);
        float keyGap = CsBooleanSetting.sc(4.5f);
        this.drawSettingIcon("Z", x, y, this.height, a);
        float labelX = this.contentX(x);
        float right = x + this.width - this.rowPad();
        float box = boxBase * (1.0f + 0.03f * hp);
        float boxX = right - boxBase + (boxBase - box) * 0.5f;
        float boxY = y + (this.height - box) * 0.5f;
        float keyIconX = boxX - keyGap - keySz;
        float keyIconY = y + (this.height - keySz) * 0.5f + CsBooleanSetting.sc(1.0f);
        int keyCol = CsBooleanSetting.withAlpha(-7696744, a);
        if (hov) {
            keyCol = CsBooleanSetting.blend(keyCol, CsBooleanSetting.themeAccent(a), hp * 0.55f);
        }
        Render2D.text(FontType.MAINMENUSCREEN, KEYBOARD_ICON, keyIconX, keyIconY, keySz, keyCol);
        float nameAvail = Math.max(0.0f, keyIconX - labelX - CsBooleanSetting.sc(6.0f));
        int nameCol = CsBooleanSetting.blend(CsBooleanSetting.withAlpha(-3223339, a), CsBooleanSetting.themeAccent(a), tp);
        if (nameAvail > 0.0f) {
            CsBooleanSetting.drawClippedText(FontType.INTER_MEDIUM, ((BooleanSetting)this.setting).getName(), labelX, y + (this.height - nameSz) * 0.5f, nameAvail, nameSz, nameCol);
        }
        int bgOff = CsBooleanSetting.rgba(255, 255, 255, Math.round((float)a * (0.1f + 0.05f * hp)));
        int bgOn = CsBooleanSetting.themeAccent(Math.round((float)a * 0.95f));
        float radius = CsBooleanSetting.sc(3.5f);
        Render2D.rect(boxX, boxY, box, box, radius, CsBooleanSetting.blend(bgOff, bgOn, p));
        if (p < 0.95f) {
            Render2D.outline(boxX, boxY, box, box, radius, 0.7f, CsBooleanSetting.rgba(255, 255, 255, Math.round((float)a * (0.16f + 0.08f * hp) * (1.0f - p))));
        }
        if (p > 0.05f) {
            float inset = box * 0.12f;
            CsBooleanSetting.drawCheckMark(boxX + inset, boxY + inset, box - inset * 2.0f, box - inset * 2.0f, CsBooleanSetting.rgba(255, 255, 255, Math.round((float)a * p)));
        }
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        if (!this.hovered(x, y, (int)mouseX, (int)mouseY)) {
            return;
        }
        if (button == 0) {
            boolean v = (Boolean)((BooleanSetting)this.setting).getValue() == false;
            ((BooleanSetting)this.setting).setValue(v);
            if (v) {
                this.toggleAnim.show();
                this.textColorAnim.show();
            } else {
                this.toggleAnim.hide();
                this.textColorAnim.hide();
            }
        } else if (button == 2) {
            ((BooleanSetting)this.setting).reset();
            boolean d = (Boolean)((BooleanSetting)this.setting).getValue();
            this.toggleAnim.setImmediate(d);
            this.textColorAnim.setImmediate(d);
        }
    }
}

