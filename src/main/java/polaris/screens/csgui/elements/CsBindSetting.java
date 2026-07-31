package polaris.screens.csgui.elements;

import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsBindSetting
extends CsSettingComponent<BindSetting> {
    private static final float NAME_SIZE = 8.5f;
    private static final float BOX_H = 18.0f;
    private static final float OUTLINE = 0.85f;
    private static final float PAD_X = 8.0f;
    private final SimpleLinearAnimation listenAnim = new SimpleLinearAnimation(180L);
    private final SimpleLinearAnimation widthAnim = new SimpleLinearAnimation(180L);
    private float targetBoxW = 40.0f;
    private float visualBoxW = 40.0f;

    public CsBindSetting(BindSetting setting, float width) {
        super(setting, width);
        this.height = CsBindSetting.sc(18.0f);
        this.widthAnim.setImmediate(true);
    }

    @Override
    public float getHeight() {
        return CsBindSetting.sc(18.0f);
    }

    private boolean hasBind() {
        KeyBind b = (KeyBind)((BindSetting)this.setting).getValue();
        return b != null && b.isBound();
    }

    public void applyBind(KeyBind bind) {
        ((BindSetting)this.setting).setValue(bind != null ? bind : KeyBind.NONE);
        listeningBindComp = null;
        this.listenAnim.hide();
    }

    private float measureBoxW(boolean listening) {
        String text = listening ? "..." : (this.hasBind() ? ((KeyBind)((BindSetting)this.setting).getValue()).getDisplayName() : "None");
        float textSz = CsBindSetting.sc(8.0f);
        float tw = CsBindSetting.textWidth(FontType.INTER_SEMI, text, textSz);
        float icon = !this.hasBind() || listening ? CsBindSetting.sc(11.0f) + CsBindSetting.sc(5.0f) : 0.0f;
        return Math.max(CsBindSetting.sc(36.0f), icon + tw + CsBindSetting.sc(8.0f) * 2.0f);
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        boolean listening;
        this.height = this.getHeight();
        float va = this.getVisibilityAlpha();
        int a = Math.round((float)alpha * va);
        if (a <= 0) {
            return;
        }
        boolean bl = listening = listeningBindComp == this;
        if (listening) {
            this.listenAnim.show();
        } else {
            this.listenAnim.hide();
        }
        float lp = this.listenAnim.getProgress();
        this.targetBoxW = this.measureBoxW(listening);
        this.visualBoxW += (this.targetBoxW - this.visualBoxW) * 0.28f;
        float pad = CsBindSetting.sc(2.0f);
        float nameSz = CsBindSetting.sc(8.5f);
        float boxH = CsBindSetting.sc(18.0f);
        float midY = y + this.height * 0.5f;
        float right = x + this.width - pad;
        float boxW = this.visualBoxW;
        float boxX = right - boxW;
        float boxY = midY - boxH * 0.5f;
        boolean hov = (float)mouseX >= boxX && (float)mouseX <= boxX + boxW && (float)mouseY >= boxY && (float)mouseY <= boxY + boxH || this.hovered(x, y, mouseX, mouseY);
        this.updateHoverState(hov);
        float hp = this.hoverAnimation.getProgress();
        float nameAvail = Math.max(0.0f, boxX - (x + pad) - CsBindSetting.sc(6.0f));
        CsBindSetting.drawClippedText(FontType.INTER_MEDIUM, ((BindSetting)this.setting).getName(), x + pad, midY - nameSz * 0.5f, nameAvail, nameSz, CsBindSetting.withAlpha(-3223339, a));
        int fill = CsBindSetting.blend(CsBindSetting.rgba(255, 255, 255, Math.round((float)a * (0.07f + 0.04f * hp))), CsBindSetting.themeAccent(Math.round((float)a * (0.55f + 0.2f * lp))), lp);
        int outline = CsBindSetting.blend(CsBindSetting.rgba(255, 255, 255, Math.round((float)a * (0.16f + 0.08f * hp))), CsBindSetting.themeAccent(Math.round((float)a * 0.9f)), lp);
        float radius = CsBindSetting.sc(5.0f);
        Render2D.rect(boxX, boxY, boxW, boxH, radius, fill);
        Render2D.outline(boxX, boxY, boxW, boxH, radius, CsBindSetting.sc(0.85f), outline);
        String text = listening ? "..." : (this.hasBind() ? ((KeyBind)((BindSetting)this.setting).getValue()).getDisplayName() : "None");
        float textSz = CsBindSetting.sc(8.0f);
        float tw = CsBindSetting.textWidth(FontType.INTER_SEMI, text, textSz);
        boolean showIcon = !this.hasBind() || listening;
        float icon = CsBindSetting.sc(11.0f);
        float contentW = (showIcon ? icon + CsBindSetting.sc(5.0f) : 0.0f) + tw;
        float cx = boxX + (boxW - contentW) * 0.5f;
        int iconCol = CsBindSetting.blend(CsBindSetting.withAlpha(-6643540, a), CsBindSetting.rgba(255, 255, 255, a), lp);
        int textCol = CsBindSetting.blend(CsBindSetting.withAlpha(-5196610, a), CsBindSetting.rgba(255, 255, 255, a), Math.max(lp, this.hasBind() ? 0.85f : 0.0f));
        if (showIcon) {
            CsMenuAssets.icon("cataclysm:icons/menu/new/keyboard.png", cx, boxY + (boxH - icon) * 0.5f, icon, iconCol);
            cx += icon + CsBindSetting.sc(5.0f);
        }
        Render2D.text(FontType.INTER_SEMI, text, cx, boxY + (boxH - textSz) * 0.5f, textSz, textCol);
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        boolean onBox;
        float pad = CsBindSetting.sc(2.0f);
        float boxH = CsBindSetting.sc(18.0f);
        float midY = y + this.height * 0.5f;
        float right = x + this.width - pad;
        float boxW = this.visualBoxW;
        float boxX = right - boxW;
        float boxY = midY - boxH * 0.5f;
        boolean bl = onBox = mouseX >= (double)boxX && mouseX <= (double)(boxX + boxW) && mouseY >= (double)boxY && mouseY <= (double)(boxY + boxH);
        if (listeningBindComp == this) {
            if (button == 0) {
                listeningBindComp = null;
                this.listenAnim.hide();
                return;
            }
            this.applyBind(KeyBind.mouse(button));
            return;
        }
        if (!onBox && !this.hovered(x, y, (int)mouseX, (int)mouseY)) {
            return;
        }
        if (button == 0) {
            listeningBindComp = this;
            this.listenAnim.show();
        } else if (button == 1) {
            this.applyBind(KeyBind.NONE);
        } else if (button == 2) {
            ((BindSetting)this.setting).reset();
            listeningBindComp = null;
        }
    }
}

