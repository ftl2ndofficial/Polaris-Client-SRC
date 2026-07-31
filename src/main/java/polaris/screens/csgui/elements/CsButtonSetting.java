package polaris.screens.csgui.elements;

import polaris.api.settings.impl.ButtonSetting;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class CsButtonSetting
extends CsSettingComponent<ButtonSetting> {
    private static final float TEXT_SIZE = 8.5f;
    private static final float BTN_H = 16.0f;
    private final SimpleLinearAnimation pressAnim = new SimpleLinearAnimation(200L);

    public CsButtonSetting(ButtonSetting setting, float width) {
        super(setting, width);
        this.height = CsButtonSetting.sc(16.0f);
    }

    @Override
    public float getHeight() {
        return CsButtonSetting.sc(16.0f);
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        this.height = this.getHeight();
        float pad = CsButtonSetting.sc(2.0f);
        float rowX = x + pad;
        float rowW = Math.max(CsButtonSetting.sc(8.0f), this.width - pad * 2.0f);
        boolean h = (float)mouseX >= rowX && (float)mouseX <= rowX + rowW && (float)mouseY >= y && (float)mouseY <= y + this.height;
        this.updateHoverState(h);
        float hp = this.hoverAnimation.getProgress();
        float pp = this.pressAnim.getProgress();
        if (pp >= 1.0f) {
            this.pressAnim.hide();
        }
        float textSz = CsButtonSetting.sc(8.5f);
        float scale = 1.0f + 0.012f * hp - 0.025f * pp;
        float dw = rowW * scale;
        float dh = this.height * scale;
        float dx = rowX + (rowW - dw) * 0.5f;
        float dy = y + (this.height - dh) * 0.5f;
        float radius = CsButtonSetting.sc(5.0f);
        int bg = CsButtonSetting.blend(CsButtonSetting.rgba(255, 255, 255, Math.round((float)alpha * 0.07f)), CsButtonSetting.themeAccent(Math.round((float)alpha * 0.78f)), hp);
        Render2D.rect(dx, dy, dw, dh, radius, bg);
        Render2D.outline(dx, dy, dw, dh, radius, 0.9f, CsButtonSetting.blend(CsButtonSetting.rgba(255, 255, 255, Math.round((float)alpha * 0.14f)), CsButtonSetting.themeAccent(Math.round((float)alpha * 0.6f)), hp));
        String label = ((ButtonSetting)this.setting).getName();
        int tc = CsButtonSetting.blend(CsButtonSetting.withAlpha(-3223339, alpha), CsButtonSetting.rgba(255, 255, 255, alpha), hp);
        float maxW = Math.max(CsButtonSetting.sc(8.0f), dw - CsButtonSetting.sc(8.0f));
        float tw = CsButtonSetting.textWidth(FontType.INTER_SEMI, label, textSz);
        if (tw <= maxW) {
            Render2D.text(FontType.INTER_SEMI, label, dx + (dw - tw) / 2.0f, dy + (dh - textSz) / 2.0f, textSz, tc);
        } else {
            CsButtonSetting.drawClippedText(FontType.INTER_SEMI, label, dx + CsButtonSetting.sc(4.0f), dy + (dh - textSz) / 2.0f, maxW, textSz, tc);
        }
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        float pad = CsButtonSetting.sc(2.0f);
        float rowX = x + pad;
        float rowW = Math.max(CsButtonSetting.sc(8.0f), this.width - pad * 2.0f);
        if (button == 0 && mouseX >= (double)rowX && mouseX <= (double)(rowX + rowW) && mouseY >= (double)y && mouseY <= (double)(y + this.height)) {
            ((ButtonSetting)this.setting).press();
            this.pressAnim.show();
        }
    }
}

