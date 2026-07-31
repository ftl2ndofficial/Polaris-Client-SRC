package polaris.screens.csgui.elements;

import java.util.List;
import polaris.api.settings.impl.ModeSetting;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsModeSetting
extends CsSettingComponent<ModeSetting> {
    private static final float NAME_SIZE = 8.5f;
    private static final float NAME_GAP = 3.0f;
    private static final float BOX_H = 18.0f;
    private static final float ROW_H = 17.0f;
    private static final float DROP_PAD = 3.0f;
    private static final float DROP_GAP = 2.0f;
    private static final float OUTLINE = 0.9f;
    private static final float RADIUS = 3.0f;
    public static CsModeSetting openInstance;
    private final SimpleLinearAnimation expandAnim = new SimpleLinearAnimation(180L);
    private boolean expanded;
    private final String[] modes;
    private float lastBoxX;
    private float lastBoxY;
    private float lastBoxW;
    private float lastBoxH;
    private float lastDropY;

    public CsModeSetting(ModeSetting setting, float width) {
        super(setting, width);
        List<String> list = setting.getModes();
        this.modes = list.toArray(new String[0]);
        this.height = this.getHeight();
    }

    private float collapsedHeight() {
        return CsModeSetting.sc(30.5f);
    }

    private float dropdownHeight(float ep) {
        if (ep <= 0.01f) {
            return 0.0f;
        }
        return (CsModeSetting.sc(2.0f) + (float)this.modes.length * CsModeSetting.sc(17.0f) + CsModeSetting.sc(3.0f) * 2.0f) * ep;
    }

    @Override
    public float getHeight() {
        if (this.expanded) {
            this.expandAnim.show();
        } else {
            this.expandAnim.hide();
        }
        return this.collapsedHeight() + this.dropdownHeight(this.expandAnim.getProgress());
    }

    public boolean isExpanded() {
        return this.expanded || this.expandAnim.getProgress() > 0.01f;
    }

    public void collapse() {
        this.expanded = false;
        this.expandAnim.hide();
        if (openInstance == this) {
            openInstance = null;
        }
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        if (this.expanded) {
            this.expandAnim.show();
        } else {
            this.expandAnim.hide();
        }
        float ep = this.expandAnim.getProgress();
        this.height = this.collapsedHeight() + this.dropdownHeight(ep);
        float va = this.getVisibilityAlpha();
        int a = Math.round((float)alpha * va);
        if (a <= 0) {
            return;
        }
        float pad = CsModeSetting.sc(2.0f);
        float nameSz = CsModeSetting.sc(8.5f);
        float boxH = CsModeSetting.sc(18.0f);
        float rowX = x + pad;
        float rowW = Math.max(CsModeSetting.sc(8.0f), this.width - pad * 2.0f);
        CsModeSetting.drawClippedText(FontType.INTER_MEDIUM, ((ModeSetting)this.setting).getName(), rowX, y, rowW, nameSz, CsModeSetting.withAlpha(-3223339, a));
        float boxX = rowX;
        float boxY = y + nameSz + CsModeSetting.sc(3.0f);
        float boxW = rowW;
        this.lastBoxX = boxX;
        this.lastBoxY = boxY;
        this.lastBoxW = boxW;
        this.lastBoxH = boxH;
        this.lastDropY = boxY + boxH + CsModeSetting.sc(2.0f);
        boolean boxHov = (float)mouseX >= boxX && (float)mouseX <= boxX + boxW && (float)mouseY >= boxY && (float)mouseY <= boxY + boxH;
        this.updateHoverState(boxHov || this.expanded);
        float hp = this.hoverAnimation.getProgress();
        int ol = CsModeSetting.blend(CsModeSetting.rgba(255, 255, 255, Math.round((float)a * 0.16f)), CsModeSetting.rgba(255, 255, 255, Math.round((float)a * 0.42f)), hp);
        ol = CsModeSetting.blend(ol, CsModeSetting.themeAccent(Math.round((float)a * 0.55f)), ep);
        float radius = CsModeSetting.sc(3.0f);
        Render2D.outline(boxX, boxY, boxW, boxH, radius, CsModeSetting.sc(0.9f), ol);
        float icon = CsModeSetting.sc(11.0f);
        float arrow = CsModeSetting.sc(10.0f);
        float textSz = CsModeSetting.sc(8.5f);
        String val = ((ModeSetting)this.setting).getValue() != null ? (String)((ModeSetting)this.setting).getValue() : "";
        float ix = boxX + CsModeSetting.sc(7.0f);
        CsMenuAssets.icon("cataclysm:icons/menu/new/enum.png", ix, boxY + (boxH - icon) * 0.5f, icon, CsModeSetting.withAlpha(-7433056, a));
        float ax = boxX + boxW - CsModeSetting.sc(7.0f) - arrow;
        CsMenuAssets.icon("cataclysm:icons/menu/new/arrow.png", ax, boxY + (boxH - arrow) * 0.5f, arrow, CsModeSetting.blend(CsModeSetting.withAlpha(-7433056, a), CsModeSetting.themeAccent(a), ep));
        float tx = ix + icon + CsModeSetting.sc(5.0f);
        float textMax = Math.max(CsModeSetting.sc(6.0f), ax - tx - CsModeSetting.sc(6.0f));
        CsModeSetting.drawClippedText(FontType.INTER_SEMI, val, tx, boxY + (boxH - textSz) * 0.5f, textMax, textSz, CsModeSetting.withAlpha(-1644306, a));
        if (ep > 0.02f) {
            float ry;
            float dropY = this.lastDropY;
            float rowH = CsModeSetting.sc(17.0f);
            float dPad = CsModeSetting.sc(3.0f);
            float dropH = (float)this.modes.length * rowH + dPad * 2.0f;
            int dropA = Math.round((float)a * ep);
            float dropR = CsModeSetting.sc(3.0f);
            int panelOl = CsModeSetting.rgba(255, 255, 255, Math.min(48, Math.round(44.0f * ((float)dropA / 255.0f))));
            Render2D.outline(boxX, dropY, boxW, dropH * ep, dropR, CsModeSetting.sc(0.9f), panelOl);
            float visibleH = dropH * ep;
            String current = (String)((ModeSetting)this.setting).getValue();
            for (int i = 0; i < this.modes.length && !((ry = dropY + dPad + (float)i * rowH) + rowH * 0.3f > dropY + visibleH); ++i) {
                boolean hov;
                boolean sel = current != null && current.equalsIgnoreCase(this.modes[i]);
                boolean bl = hov = (float)mouseX >= boxX && (float)mouseX <= boxX + boxW && (float)mouseY >= ry && (float)mouseY <= ry + rowH;
                if (sel || hov) {
                    int rowBg = sel ? CsModeSetting.themeAccent(Math.round((float)dropA * 0.28f)) : CsModeSetting.rgba(255, 255, 255, Math.round((float)dropA * 0.07f));
                    Render2D.rect(boxX + CsModeSetting.sc(3.0f), ry + CsModeSetting.sc(1.0f), boxW - CsModeSetting.sc(6.0f), rowH - CsModeSetting.sc(2.0f), CsModeSetting.sc(2.0f), rowBg);
                }
                float tSz = CsModeSetting.sc(8.5f);
                CsModeSetting.drawClippedText(FontType.INTER_SEMI, this.modes[i], boxX + CsModeSetting.sc(9.0f), ry + (rowH - tSz) * 0.5f, boxW - CsModeSetting.sc(28.0f), tSz, CsModeSetting.withAlpha(sel ? -1 : -4143924, dropA));
                if (!sel) continue;
                CsMenuAssets.iconCentered("cataclysm:icons/menu/new/checkmark.png", boxX + boxW - CsModeSetting.sc(13.0f), ry + rowH * 0.5f, CsModeSetting.sc(9.0f), CsModeSetting.rgba(255, 255, 255, dropA));
            }
        }
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        if (button != 0) {
            return;
        }
        float pad = CsModeSetting.sc(2.0f);
        float nameSz = CsModeSetting.sc(8.5f);
        float boxH = CsModeSetting.sc(18.0f);
        float rowX = x + pad;
        float rowW = Math.max(CsModeSetting.sc(8.0f), this.width - pad * 2.0f);
        float boxX = rowX;
        float boxY = y + nameSz + CsModeSetting.sc(3.0f);
        float boxW = rowW;
        float dropY = boxY + boxH + CsModeSetting.sc(2.0f);
        float rowH = CsModeSetting.sc(17.0f);
        float dPad = CsModeSetting.sc(3.0f);
        this.lastBoxX = boxX;
        this.lastBoxY = boxY;
        this.lastBoxW = boxW;
        this.lastBoxH = boxH;
        this.lastDropY = dropY;
        if (this.expanded || this.expandAnim.getProgress() > 0.4f) {
            for (int i = 0; i < this.modes.length; ++i) {
                float ry = dropY + dPad + (float)i * rowH;
                if (!(mouseX >= (double)boxX) || !(mouseX <= (double)(boxX + boxW)) || !(mouseY >= (double)ry) || !(mouseY <= (double)(ry + rowH))) continue;
                ((ModeSetting)this.setting).setValue(this.modes[i]);
                this.collapse();
                return;
            }
        }
        if (mouseX >= (double)boxX && mouseX <= (double)(boxX + boxW) && mouseY >= (double)boxY && mouseY <= (double)(boxY + boxH)) {
            if (this.expanded) {
                this.collapse();
            } else {
                if (openInstance != null && openInstance != this) {
                    openInstance.collapse();
                }
                this.expanded = true;
                this.expandAnim.show();
                openInstance = this;
            }
        }
    }
}

