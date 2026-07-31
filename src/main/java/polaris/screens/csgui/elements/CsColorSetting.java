package polaris.screens.csgui.elements;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import polaris.api.settings.impl.ColorSetting;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.elements.CsColorPicker;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class CsColorSetting
extends CsSettingComponent<ColorSetting> {
    private static final float NAME_SIZE = 8.5f;
    private static final float BAR_H = 13.0f;
    private static final float BAR_GAP = 3.0f;
    private static final float SWATCH_R = 4.0f;
    private static final float SWATCH_STEP = 12.0f;
    private static final int MAX_RECENT = 6;
    private static final List<Integer> RECENT = new ArrayList<Integer>();
    private static final int[] PRESETS = new int[]{-8472833, -10496, -7965702, -3815736, -3981248, -6760248};
    private final SimpleLinearAnimation pressAnim = new SimpleLinearAnimation(160L);

    public CsColorSetting(ColorSetting setting, float width) {
        super(setting, width);
        this.height = CsColorSetting.sc(25.5f);
    }

    @Override
    public float getHeight() {
        return CsColorSetting.sc(25.5f);
    }

    public static void pushRecent(int argb) {
        int rgb = argb | 0xFF000000;
        RECENT.removeIf(c -> (c & 0xFFFFFF) == (rgb & 0xFFFFFF));
        RECENT.add(0, rgb);
        while (RECENT.size() > 6) {
            RECENT.remove(RECENT.size() - 1);
        }
    }

    private List<Integer> swatchColors() {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(themeAccent | 0xFF000000);
        for (int p : PRESETS) {
            if (!list.stream().noneMatch(c -> (c & 0xFFFFFF) == (p & 0xFFFFFF))) continue;
            list.add(p);
        }
        Object object = RECENT.iterator();
        while (object.hasNext()) {
            int r = (Integer)object.next();
            if (!list.stream().noneMatch(c -> (c & 0xFFFFFF) == (r & 0xFFFFFF))) continue;
            list.add(r);
        }
        return list;
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        int i;
        this.height = this.getHeight();
        float va = this.getVisibilityAlpha();
        int a = Math.round((float)alpha * va);
        if (a <= 0) {
            return;
        }
        float pad = CsColorSetting.sc(2.0f);
        float nameSz = CsColorSetting.sc(8.5f);
        float barH = CsColorSetting.sc(13.0f);
        float rowX = x + pad;
        float rowW = Math.max(CsColorSetting.sc(8.0f), this.width - pad * 2.0f);
        CsColorSetting.drawClippedText(FontType.INTER_MEDIUM, ((ColorSetting)this.setting).getName(), rowX, y, rowW, nameSz, CsColorSetting.withAlpha(-3223339, a));
        float barY = y + nameSz + CsColorSetting.sc(3.0f);
        boolean hov = (float)mouseX >= rowX && (float)mouseX <= rowX + rowW && (float)mouseY >= barY && (float)mouseY <= barY + barH;
        this.updateHoverState(hov);
        float hp = this.hoverAnimation.getProgress();
        int bg = CsColorSetting.blend(CsColorSetting.rgba(18, 19, 24, Math.round((float)a * 0.92f)), CsColorSetting.rgba(26, 28, 34, Math.round((float)a * 0.95f)), hp);
        int ol = CsColorSetting.rgba(255, 255, 255, Math.round((float)a * (0.1f + 0.05f * hp)));
        float radius = CsColorSetting.sc(5.0f);
        Render2D.rect(rowX, barY, rowW, barH, radius, bg);
        Render2D.outline(rowX, barY, rowW, barH, radius, 0.8f, ol);
        Color display = ((ColorSetting)this.setting).getValue();
        int rgb = display.getRGB() & 0xFFFFFF;
        int colA = Math.round((float)display.getAlpha() * ((float)a / 255.0f));
        float previewW = CsColorSetting.sc(28.0f);
        int tint = colA << 24 | rgb;
        try {
            Render2D.image("cataclysm:icons/menu/new/container.png", rowX, barY, previewW, barH, radius, tint);
        }
        catch (Throwable t) {
            Render2D.rect(rowX, barY, previewW, barH, radius, 0.0f, 0.0f, radius, tint);
        }
        float brush = CsColorSetting.sc(10.0f);
        CsMenuAssets.iconCentered("cataclysm:icons/menu/new/brush.png", rowX + previewW * 0.5f, barY + barH * 0.5f, brush, CsColorSetting.rgba(255, 255, 255, Math.round((float)a * 0.9f)));
        float divX = rowX + previewW;
        Render2D.rect(divX, barY + CsColorSetting.sc(2.5f), 1.0f, barH - CsColorSetting.sc(5.0f), CsColorSetting.rgba(255, 255, 255, Math.round((float)a * 0.1f)));
        List<Integer> swatches = this.swatchColors();
        float sx = divX + CsColorSetting.sc(7.0f);
        float mid = barY + barH * 0.5f;
        float step = CsColorSetting.sc(12.0f);
        float r = CsColorSetting.sc(4.0f);
        float maxRight = rowX + rowW - CsColorSetting.sc(6.0f);
        int maxSw = 0;
        for (i = 0; i < swatches.size() && !(sx + (float)i * step + r > maxRight); ++i) {
            ++maxSw;
        }
        maxSw = Math.min(maxSw, swatches.size());
        for (i = 0; i < maxSw; ++i) {
            int scolor = swatches.get(i);
            float cx = sx + (float)i * step;
            boolean selected = (scolor & 0xFFFFFF) == rgb;
            float rr = r + (selected ? CsColorSetting.sc(1.0f) : 0.0f);
            Render2D.rect(cx - rr, mid - rr, rr * 2.0f, rr * 2.0f, rr, scolor | 0xFF000000);
            if (!selected) continue;
            CsMenuAssets.iconCentered("cataclysm:icons/menu/new/checkmark.png", cx, mid, CsColorSetting.sc(7.0f), CsColorSetting.rgba(20, 22, 28, a));
        }
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        float cx;
        if (button != 0 && button != 2) {
            return;
        }
        if (!this.hovered(x, y, (int)mouseX, (int)mouseY)) {
            return;
        }
        float pad = CsColorSetting.sc(2.0f);
        float nameSz = CsColorSetting.sc(8.5f);
        float barH = CsColorSetting.sc(13.0f);
        float rowX = x + pad;
        float rowW = Math.max(CsColorSetting.sc(8.0f), this.width - pad * 2.0f);
        float barY = y + nameSz + CsColorSetting.sc(3.0f);
        if (button == 2) {
            ((ColorSetting)this.setting).reset();
            ((ColorSetting)this.setting).setSyncTheme(false);
            return;
        }
        float previewW = CsColorSetting.sc(28.0f);
        float divX = rowX + previewW;
        float sx = divX + CsColorSetting.sc(7.0f);
        float mid = barY + barH * 0.5f;
        float step = CsColorSetting.sc(12.0f);
        float r = CsColorSetting.sc(4.0f) + CsColorSetting.sc(2.0f);
        float maxRight = rowX + rowW - CsColorSetting.sc(6.0f);
        List<Integer> swatches = this.swatchColors();
        for (int i = 0; i < swatches.size() && !((cx = sx + (float)i * step) + r > maxRight); ++i) {
            if (!(mouseX >= (double)(cx - r)) || !(mouseX <= (double)(cx + r)) || !(mouseY >= (double)(mid - r)) || !(mouseY <= (double)(mid + r))) continue;
            int c = swatches.get(i);
            Color cur = ((ColorSetting)this.setting).getValue();
            ((ColorSetting)this.setting).setSyncTheme(false);
            ((ColorSetting)this.setting).setValue(new Color(c >> 16 & 0xFF, c >> 8 & 0xFF, c & 0xFF, cur.getAlpha()));
            CsColorSetting.pushRecent(c);
            this.pressAnim.show();
            return;
        }
        CsColorPicker.get().open((ColorSetting)this.setting, (float)mouseX + 6.0f, (float)mouseY - 10.0f);
        CsColorSetting.pushRecent(((ColorSetting)this.setting).getValue().getRGB());
        this.pressAnim.show();
    }
}

