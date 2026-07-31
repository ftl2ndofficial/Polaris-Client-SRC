package polaris.screens.csgui.elements;

import java.util.Locale;
import org.lwjgl.glfw.GLFW;
import polaris.api.settings.impl.NumberSetting;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class CsNumberSetting
extends CsSettingComponent<NumberSetting> {
    private static final float NAME_SIZE = 8.5f;
    private static final float VALUE_SIZE = 8.0f;
    private static final float TRACK_H = 3.0f;
    private static final float KNOB_R = 4.0f;
    private boolean dragging;
    private double visualPercent;

    public CsNumberSetting(NumberSetting setting, float width) {
        super(setting, width);
        this.height = CsNumberSetting.sc(28.0f);
        this.visualPercent = this.percent();
    }

    @Override
    public float getHeight() {
        return CsNumberSetting.sc(28.0f);
    }

    private float percent() {
        double min = ((NumberSetting)this.setting).getMin();
        double max = ((NumberSetting)this.setting).getMax();
        double range = max - min;
        if (range <= 0.0) {
            return 0.0f;
        }
        return (float)Math.max(0.0, Math.min(1.0, ((Double)((NumberSetting)this.setting).getValue() - min) / range));
    }

    @Override
    public void draw(float x, float y, int mouseX, int mouseY, int alpha) {
        int count;
        this.height = this.getHeight();
        float vis = this.getVisibilityAlpha();
        int a = Math.round((float)alpha * vis);
        if (a <= 0) {
            return;
        }
        float target = this.percent();
        this.visualPercent += ((double)target - this.visualPercent) * 0.28;
        float p = (float)this.visualPercent;
        float nameSz = CsNumberSetting.sc(8.5f);
        float valueSz = CsNumberSetting.sc(8.0f);
        float trackH = CsNumberSetting.sc(3.0f);
        float knobR = CsNumberSetting.sc(4.0f);
        this.drawSettingIcon("H", x, y, CsNumberSetting.sc(13.0f), a, this.iconSize(), FontType.GUI_ICONS);
        float rowX = this.contentX(x);
        float rowW = this.contentWidth();
        if (this.dragging) {
            long w = GLFW.glfwGetCurrentContext();
            if (w == 0L || GLFW.glfwGetMouseButton((long)w, (int)0) != 1) {
                this.dragging = false;
            } else {
                this.setFromMouse(mouseX, rowX, rowW);
                p = this.percent();
                this.visualPercent = p;
            }
        }
        float barY = y + CsNumberSetting.sc(15.0f);
        boolean barHov = (float)mouseX >= rowX && (float)mouseX <= rowX + rowW && (float)mouseY >= barY - CsNumberSetting.sc(6.0f) && (float)mouseY <= barY + trackH + CsNumberSetting.sc(8.0f);
        this.updateHoverState(barHov || this.dragging);
        float hp = this.hoverAnimation.getProgress();
        String valStr = CsNumberSetting.formatValue((Double)((NumberSetting)this.setting).getValue(), ((NumberSetting)this.setting).getStep());
        float vw = CsNumberSetting.textWidth(FontType.INTER_SEMI, valStr, valueSz);
        CsNumberSetting.drawClippedText(FontType.INTER_MEDIUM, ((NumberSetting)this.setting).getName(), rowX, y + CsNumberSetting.sc(1.5f), Math.max(CsNumberSetting.sc(8.0f), rowW - vw - CsNumberSetting.sc(8.0f)), nameSz, CsNumberSetting.withAlpha(-3223339, a));
        Render2D.text(FontType.INTER_SEMI, valStr, rowX + rowW - vw, y + CsNumberSetting.sc(2.0f), valueSz, CsNumberSetting.themeAccent(a));
        float barX = rowX;
        float barW = rowW;
        int trackBg = CsNumberSetting.rgba(255, 255, 255, Math.round((float)a * 0.12f));
        Render2D.rect(barX, barY, barW, trackH, trackH * 0.5f, trackBg);
        double step = ((NumberSetting)this.setting).getStep();
        double min = ((NumberSetting)this.setting).getMin();
        double max = ((NumberSetting)this.setting).getMax();
        double range = max - min;
        if (step > 0.0 && range > 0.0 && (count = (int)Math.round(range / step)) > 0 && count <= 50) {
            int tickCol = CsNumberSetting.rgba(255, 255, 255, Math.round((float)a * 0.14f));
            for (int i = 1; i < count; ++i) {
                float t = (float)i / (float)count;
                Render2D.rect(barX + barW * t - 0.5f, barY + CsNumberSetting.sc(0.6f), 1.0f, trackH - CsNumberSetting.sc(1.2f), 0.5f, tickCol);
            }
        }
        int fill = CsNumberSetting.blend(CsNumberSetting.themeAccent(a), CsNumberSetting.themeAccent(Math.round((float)a * 0.85f)), hp);
        float fw = barW * p;
        if (fw > 0.5f) {
            Render2D.rect(barX, barY, fw, trackH, trackH * 0.5f, fill);
        }
        float kr = knobR + CsNumberSetting.sc(1.0f) * hp + (this.dragging ? CsNumberSetting.sc(0.6f) : 0.0f);
        float kx = barX + fw;
        float ky = barY + trackH * 0.5f;
        Render2D.rect(kx - kr - 1.0f, ky - kr - 1.0f, (kr + 1.0f) * 2.0f, (kr + 1.0f) * 2.0f, kr + 1.0f, CsNumberSetting.rgba(0, 0, 0, Math.round((float)a * 0.2f)));
        Render2D.rect(kx - kr, ky - kr, kr * 2.0f, kr * 2.0f, kr, CsNumberSetting.rgba(245, 246, 250, a));
        float labelY = barY + trackH + CsNumberSetting.sc(3.5f);
        float ls = CsNumberSetting.sc(7.0f);
        int lc = CsNumberSetting.rgba(150, 154, 166, Math.round((float)a * 0.85f));
        String minS = CsNumberSetting.formatValue(min, step);
        String midS = CsNumberSetting.formatValue(min + range * 0.5, step);
        String maxS = CsNumberSetting.formatValue(max, step);
        Render2D.text(FontType.INTER_MEDIUM, minS, barX, labelY, ls, lc);
        float midW = CsNumberSetting.textWidth(FontType.INTER_MEDIUM, midS, ls);
        Render2D.text(FontType.INTER_MEDIUM, midS, barX + barW * 0.5f - midW * 0.5f, labelY, ls, lc);
        float maxW = CsNumberSetting.textWidth(FontType.INTER_MEDIUM, maxS, ls);
        Render2D.text(FontType.INTER_MEDIUM, maxS, barX + barW - maxW, labelY, ls, lc);
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button, float x, float y) {
        float rowX = this.contentX(x);
        float rowW = this.contentWidth();
        if (button == 0) {
            float barY = y + CsNumberSetting.sc(15.0f);
            float trackH = CsNumberSetting.sc(3.0f);
            if (mouseX >= (double)rowX && mouseX <= (double)(rowX + rowW) && mouseY >= (double)(barY - CsNumberSetting.sc(6.0f)) && mouseY <= (double)(barY + trackH + CsNumberSetting.sc(8.0f))) {
                this.dragging = true;
                this.setFromMouse(mouseX, rowX, rowW);
            }
        } else if (button == 2) {
            ((NumberSetting)this.setting).reset();
        }
    }

    private void setFromMouse(double mx, float barX, float barW) {
        double min = ((NumberSetting)this.setting).getMin();
        double max = ((NumberSetting)this.setting).getMax();
        double range = max - min;
        if (range <= 0.0 || barW <= 0.0f) {
            return;
        }
        double pct = Math.max(0.0, Math.min(1.0, (mx - (double)barX) / (double)barW));
        double value = min + range * pct;
        double step = ((NumberSetting)this.setting).getStep();
        if (step > 0.0) {
            value = (double)Math.round(value / step) * step;
        }
        ((NumberSetting)this.setting).setValue(value);
    }

    private static String formatValue(double value, double step) {
        if (step >= 1.0) {
            return String.valueOf(Math.round(value));
        }
        String s = String.format(Locale.US, "%.2f", value);
        while (s.contains(".") && s.endsWith("0")) {
            s = s.substring(0, s.length() - 1);
        }
        return s.endsWith(".") ? s.substring(0, s.length() - 1) : s;
    }
}

