package polaris.screens.csgui.elements;

import java.util.List;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsMultiModeSetting
extends CsSettingComponent<MultiModeSetting> {
    private static final float NAME_SIZE = 9.5f;
    private static final float CHIP_TEXT = 8.0f;
    private static final float CHIP_H = 16.0f;
    private static final float CHIP_GAP = 3.0f;
    private static final float CHIP_LINE_GAP = 3.0f;
    private static final float CHIPS_Y = 14.0f;
    private static final float BOTTOM = 2.0f;
    private static final float CHIP_PAD_X = 8.0f;
    private static final float CHECK_BOX = 10.0f;
    private static final float CHECK_GAP = 4.0f;
    private final SimpleLinearAnimation[] selAnims;
    private final SimpleLinearAnimation[] hovAnims;
    private final float[] chipX;
    private final float[] chipY;
    private final float[] chipW;
    private final String[] modes;
    private int chipCount;
    private float layoutW = -1.0f;
    private float layoutScaleSnap = -1.0f;

    public CsMultiModeSetting(MultiModeSetting setting, float width) {
        super(setting, width);
        List<String> list = setting.getModes();
        this.modes = list.toArray(new String[0]);
        int n = this.modes.length;
        this.selAnims = new SimpleLinearAnimation[n];
        this.hovAnims = new SimpleLinearAnimation[n];
        for (int i = 0; i < n; ++i) {
            this.selAnims[i] = new SimpleLinearAnimation(180L);
            this.hovAnims[i] = new SimpleLinearAnimation(140L);
            if (!setting.isSelected(this.modes[i])) continue;
            this.selAnims[i].setImmediate(true);
        }
        this.chipX = new float[n];
        this.chipY = new float[n];
        this.chipW = new float[n];
        this.layout(0.0f);
    }

    @Override
    public void setWidth(float width) {
        super.setWidth(width);
        if (Math.abs(this.layoutW - width) > 0.5f || Math.abs(this.layoutScaleSnap - layoutScale) > 0.001f) {
            this.layout(0.0f);
        }
    }

    @Override
    public float getHeight() {
        if (Math.abs(this.layoutW - this.width) > 0.5f || Math.abs(this.layoutScaleSnap - layoutScale) > 0.001f) {
            this.layout(0.0f);
        }
        return this.height;
    }

    private void layout(float originX) {
        this.layoutW = this.width;
        this.layoutScaleSnap = layoutScale;
        this.chipCount = this.modes.length;
        float chipText = CsMultiModeSetting.sc(8.0f);
        float chipH = CsMultiModeSetting.sc(16.0f);
        float chipGap = CsMultiModeSetting.sc(3.0f);
        float chipLineGap = CsMultiModeSetting.sc(3.0f);
        float chipsY = CsMultiModeSetting.sc(14.0f);
        float bottom = CsMultiModeSetting.sc(2.0f);
        float chipPadX = CsMultiModeSetting.sc(8.0f);
        float checkBox = CsMultiModeSetting.sc(10.0f);
        float checkGap = CsMultiModeSetting.sc(4.0f);
        float pad = CsMultiModeSetting.sc(2.5f);
        float rowX = originX + pad;
        float rowW = Math.max(CsMultiModeSetting.sc(8.0f), this.width - pad * 2.0f);
        float x = rowX;
        float y = chipsY;
        float right = rowX + rowW;
        for (int i = 0; i < this.chipCount; ++i) {
            float tw = CsMultiModeSetting.textWidth(FontType.INTER_SEMI, this.modes[i], chipText);
            float w = Math.min(rowW, Math.max(CsMultiModeSetting.sc(28.0f), chipPadX + checkBox + checkGap + tw + chipPadX * 0.55f));
            if (x > rowX && x + w > right + 0.5f) {
                x = rowX;
                y += chipH + chipLineGap;
            }
            this.chipX[i] = x;
            this.chipY[i] = y;
            this.chipW[i] = w;
            x += w + chipGap;
        }
        float chipsBottom = this.chipCount == 0 ? chipsY : y + chipH;
        this.height = chipsBottom + bottom;
    }

    private int selectedCount() {
        int n = 0;
        for (String m : this.modes) {
            if (!((MultiModeSetting)this.setting).isSelected(m)) continue;
            ++n;
        }
        return n;
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        this.layout(x);
        float nameSz = CsMultiModeSetting.sc(9.5f);
        float chipText = CsMultiModeSetting.sc(8.0f);
        float chipH = CsMultiModeSetting.sc(16.0f);
        float checkBox = CsMultiModeSetting.sc(10.0f);
        float checkGap = CsMultiModeSetting.sc(4.0f);
        float chipPadX = CsMultiModeSetting.sc(8.0f);
        float pad = CsMultiModeSetting.sc(2.5f);
        float labelX = x + pad;
        float rowW = Math.max(CsMultiModeSetting.sc(8.0f), this.width - pad * 2.0f);
        int count = this.selectedCount();
        String badge = count + "/" + this.chipCount;
        float badgeSz = CsMultiModeSetting.sc(7.5f);
        float badgeW = CsMultiModeSetting.textWidth(FontType.INTER_SEMI, badge, badgeSz) + CsMultiModeSetting.sc(8.0f);
        float badgeH = CsMultiModeSetting.sc(12.0f);
        float badgeX = labelX + rowW - badgeW;
        float badgeY = y + (nameSz - badgeH) * 0.5f + CsMultiModeSetting.sc(0.5f);
        float nameMax = Math.max(CsMultiModeSetting.sc(8.0f), badgeX - labelX - CsMultiModeSetting.sc(6.0f));
        CsMultiModeSetting.drawClippedText(FontType.INTER_SEMI, ((MultiModeSetting)this.setting).getName(), labelX, y, nameMax, nameSz, CsMultiModeSetting.withAlpha(-3223339, alpha));
        int badgeBg = count > 0 ? CsMultiModeSetting.themeAccent(Math.round((float)alpha * 0.45f)) : CsMultiModeSetting.rgba(255, 255, 255, Math.round((float)alpha * 0.08f));
        Render2D.rect(badgeX, badgeY, badgeW, badgeH, CsMultiModeSetting.sc(4.0f), badgeBg);
        Render2D.outline(badgeX, badgeY, badgeW, badgeH, CsMultiModeSetting.sc(4.0f), 0.8f, CsMultiModeSetting.rgba(255, 255, 255, Math.round((float)alpha * 0.14f)));
        float bw = CsMultiModeSetting.textWidth(FontType.INTER_SEMI, badge, badgeSz);
        Render2D.text(FontType.INTER_SEMI, badge, badgeX + (badgeW - bw) * 0.5f, badgeY + (badgeH - badgeSz) * 0.5f, badgeSz, count > 0 ? CsMultiModeSetting.rgba(255, 255, 255, alpha) : CsMultiModeSetting.withAlpha(-6907226, alpha));
        for (int i = 0; i < this.chipCount; ++i) {
            boolean hov;
            float cx = this.chipX[i];
            float cy = y + this.chipY[i];
            float cw = this.chipW[i];
            float ch = chipH;
            boolean selected = ((MultiModeSetting)this.setting).isSelected(this.modes[i]);
            boolean bl = hov = (float)mouseX >= cx && (float)mouseX <= cx + cw && (float)mouseY >= cy && (float)mouseY <= cy + ch;
            if (selected) {
                this.selAnims[i].show();
            } else {
                this.selAnims[i].hide();
            }
            if (hov) {
                this.hovAnims[i].show();
            } else {
                this.hovAnims[i].hide();
            }
            float sp = this.selAnims[i].getProgress();
            float hp = this.hovAnims[i].getProgress();
            int bgOff = CsMultiModeSetting.rgba(255, 255, 255, Math.round((float)alpha * (0.06f + 0.04f * hp)));
            int bgOn = CsMultiModeSetting.themeAccent(Math.round((float)alpha * (0.55f + 0.15f * hp)));
            Render2D.rect(cx, cy, cw, ch, CsMultiModeSetting.sc(5.0f), CsMultiModeSetting.blend(bgOff, bgOn, sp));
            Render2D.outline(cx, cy, cw, ch, CsMultiModeSetting.sc(5.0f), 1.0f, CsMultiModeSetting.blend(CsMultiModeSetting.rgba(255, 255, 255, Math.round((float)alpha * (0.14f + 0.06f * hp))), CsMultiModeSetting.themeAccent(Math.round((float)alpha * 0.7f)), sp));
            float box = checkBox;
            float bx = cx + chipPadX * 0.5f;
            float by = cy + (ch - box) * 0.5f;
            int boxOff = CsMultiModeSetting.rgba(255, 255, 255, Math.round((float)alpha * 0.1f));
            int boxOn = CsMultiModeSetting.themeAccent(Math.round((float)alpha * 0.95f));
            Render2D.rect(bx, by, box, box, CsMultiModeSetting.sc(3.0f), CsMultiModeSetting.blend(boxOff, boxOn, sp));
            Render2D.outline(bx, by, box, box, CsMultiModeSetting.sc(3.0f), 1.0f, CsMultiModeSetting.rgba(255, 255, 255, Math.round((float)alpha * (0.2f + 0.15f * (1.0f - sp)))));
            if (sp > 0.08f) {
                CsMenuAssets.iconCentered("cataclysm:icons/menu/new/checkmark.png", bx + box * 0.5f, by + box * 0.5f, box * 0.7f, CsMultiModeSetting.rgba(255, 255, 255, Math.round((float)alpha * sp)));
            }
            float textX = bx + box + checkGap;
            float textMax = Math.max(CsMultiModeSetting.sc(4.0f), cx + cw - textX - CsMultiModeSetting.sc(4.0f));
            int textCol = CsMultiModeSetting.blend(CsMultiModeSetting.withAlpha(-4143924, alpha), CsMultiModeSetting.rgba(255, 255, 255, alpha), sp);
            CsMultiModeSetting.drawClippedText(FontType.INTER_SEMI, this.modes[i], textX, cy + (ch - chipText) * 0.5f, textMax, chipText, textCol);
        }
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        if (button != 0 && button != 2) {
            return;
        }
        this.layout(x);
        float chipH = CsMultiModeSetting.sc(16.0f);
        if (button == 2) {
            if (this.hovered(x, y, (int)mouseX, (int)mouseY)) {
                ((MultiModeSetting)this.setting).reset();
            }
            return;
        }
        for (int i = 0; i < this.chipCount; ++i) {
            float cx = this.chipX[i];
            float cy = y + this.chipY[i];
            if (!(mouseX >= (double)cx) || !(mouseX <= (double)(cx + this.chipW[i])) || !(mouseY >= (double)cy) || !(mouseY <= (double)(cy + chipH))) continue;
            boolean next = !((MultiModeSetting)this.setting).isSelected(this.modes[i]);
            ((MultiModeSetting)this.setting).setSelected(this.modes[i], next);
            if (next) {
                this.selAnims[i].show();
            } else {
                this.selAnims[i].hide();
            }
            return;
        }
    }
}

