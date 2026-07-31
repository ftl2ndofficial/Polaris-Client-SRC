package polaris.screens.handeditor;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.drag.impl.HudTheme;
import polaris.api.module.Module;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.visual.HandTweaker;
import polaris.api.settings.Setting;
import polaris.api.settings.SettingType;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ButtonSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.manager.Manager;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class HandEditorScreen
extends Screen {
    private static final float COL_W = 148.0f;
    private static final float MARGIN = 12.0f;
    private static final float PAD = 8.0f;
    private static final float ROUND = 6.0f;
    private static final float GAP = 6.0f;
    private static final float TITLE_H = 16.0f;
    private static final float BUTTON_H = 18.0f;
    private static final float SCROLLBAR_W = 3.0f;
    private static final float SCROLLBAR_GAP = 3.0f;
    private static final String[] HAND_LABELS = new String[]{"X", "Y", "Z", "Scale", "Pitch", "Yaw", "Roll"};
    private static final float HAND_ROW_H = 18.0f;
    private static final float TRACK_H = 3.0f;
    private static final String[] LEFT_MODULES = new String[]{"Hands", "ShaderHand"};
    private static final String[] RIGHT_MODULES = new String[]{"Swing Animation"};
    private static final float MODULE_ROW_H = 18.0f;
    private static final float SETTING_ROW_H = 16.0f;
    private static final float SETTING_SLIDER_H = 23.0f;
    private static final float SETTING_INDENT = 10.0f;
    private static final float RAIL_X = 4.0f;
    private static final float RAIL_W = 1.5f;
    private static final float MIN_MODULE_PANEL_H = 58.0f;
    private static final float LABEL_SIZE = 7.0f;
    private static final float VALUE_SIZE = 6.5f;
    private static final float CHIP_PAD_X = 4.0f;
    private static final float CHIP_H = 10.0f;
    private static final float GRAB_HALF_X = 0.38f;
    private static final float GRAB_HALF_Y = 0.34f;
    private static final float GRAB_MIN = 24.0f;
    private static final float FALLBACK_PER_UNIT = 320.0f;
    private final Screen parent;
    private int handDragRow = -1;
    private boolean handDragRight;
    private boolean grabbing;
    private boolean grabbingRight;
    private double grabOffsetX;
    private double grabOffsetY;
    private float perUnitX = 320.0f;
    private float perUnitY = -320.0f;
    private String expandedModule;
    private final float[] moduleScroll = new float[2];
    private Row settingDragRow;
    private float settingDragPanelX;

    public HandEditorScreen(Screen parent) {
        super((Text)Text.literal((String)"Hand Editor"));
        this.parent = parent;
    }

    public boolean shouldPause() {
        return false;
    }

    public void renderBackground(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
    }

    public void render(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
        HandTweaker tweaker = HandTweaker.getInstance();
        if (tweaker == null) {
            this.close();
            return;
        }
        Render2D.beginFrame(graphics);
        int accent = HudTheme.current().accentColor;
        this.renderModulePanel(graphics, false, mouseX, mouseY, accent);
        this.renderModulePanel(graphics, true, mouseX, mouseY, accent);
        this.renderHandPanel(tweaker, false, mouseX, mouseY, accent);
        this.renderHandPanel(tweaker, true, mouseX, mouseY, accent);
        this.renderHint(accent);
        this.renderButton(this.resetBothRect(), "Reset both", HandEditorScreen.inside(mouseX, mouseY, this.resetBothRect()), accent);
        Render2D.flush();
    }

    private float columnX(boolean right) {
        return right ? (float)this.width - 12.0f - 148.0f : 12.0f;
    }

    private float handPanelH() {
        return 16.0f + (float)HAND_LABELS.length * 18.0f + 8.0f;
    }

    private float handPanelY() {
        return Math.max(76.0f, (float)this.height * 0.5f - this.handPanelH() * 0.5f);
    }

    private float modulePanelY() {
        return 32.0f;
    }

    private float modulePanelH() {
        return Math.max(58.0f, this.handPanelY() - 6.0f - 12.0f);
    }

    private float moduleViewH() {
        return this.modulePanelH() - 16.0f - 4.0f - 4.0f;
    }

    private float[] resetRect(boolean right) {
        return new float[]{this.columnX(right), this.handPanelY() + this.handPanelH() + 6.0f, 148.0f, 18.0f};
    }

    private float[] resetBothRect() {
        float w = 140.0f;
        return new float[]{(float)this.width * 0.5f - w * 0.5f, (float)this.height - 12.0f - 18.0f, w, 18.0f};
    }

    private float handRowY(int row) {
        return this.handPanelY() + 16.0f + (float)row * 18.0f;
    }

    private static boolean inside(double mx, double my, float[] rect) {
        return mx >= (double)rect[0] && mx <= (double)(rect[0] + rect[2]) && my >= (double)rect[1] && my <= (double)(rect[1] + rect[3]);
    }

    private float[] track(float panelX, float rowY, float rowH, float indent, float reserveRight) {
        float x = panelX + 8.0f + indent;
        float w = 132.0f - indent - reserveRight;
        return new float[]{x, rowY + rowH - 3.0f - 3.5f, Math.max(4.0f, w)};
    }

    private void renderHandPanel(HandTweaker tweaker, boolean right, int mouseX, int mouseY, int accent) {
        float x = this.columnX(right);
        float y = this.handPanelY();
        float h = this.handPanelH();
        this.surface(x, y, 148.0f, h);
        this.header(x, y, right ? "Right hand" : "Left hand");
        NumberSetting[] settings = tweaker.all(right);
        for (int i = 0; i < settings.length; ++i) {
            float rowY = this.handRowY(i);
            NumberSetting setting = settings[i];
            this.label(x + 8.0f, rowY, HAND_LABELS[i], ColorUtil.rgba(168, 171, 181, 255));
            this.value(x, rowY, HandEditorScreen.format((Double)setting.getValue()), ColorUtil.rgba(230, 233, 240, 255));
            float[] t = this.track(x, rowY, 18.0f, 0.0f, 0.0f);
            this.slider(t, (float)HandEditorScreen.progressOf(setting), accent, true);
        }
        float[] reset = this.resetRect(right);
        this.renderButton(reset, right ? "Reset right" : "Reset left", HandEditorScreen.inside(mouseX, mouseY, reset), accent);
    }

    private static String[] columnModules(boolean right) {
        return right ? RIGHT_MODULES : LEFT_MODULES;
    }

    private static Module lookup(String name) {
        ModuleManager manager = Manager.getModules();
        return manager == null ? null : (Module)manager.getByName(name).orElse(null);
    }

    private static Kind kindOf(Setting<?> setting) {
        return switch (setting.getType()) {
            case SettingType.BOOLEAN -> Kind.BOOL;
            case SettingType.NUMBER -> Kind.NUMBER;
            case SettingType.MODE -> Kind.MODE;
            case SettingType.COLOR -> Kind.COLOR;
            case SettingType.BUTTON -> Kind.BUTTON;
            default -> Kind.READONLY;
        };
    }

    private List<Row> moduleRows(boolean right) {
        ArrayList<Row> rows = new ArrayList<Row>();
        float y = 0.0f;
        for (String name : HandEditorScreen.columnModules(right)) {
            Module module = HandEditorScreen.lookup(name);
            rows.add(new Row(Kind.MODULE, y, 18.0f, module, null, name));
            y += 18.0f;
            if (module == null || !name.equals(this.expandedModule)) continue;
            for (Setting<?> setting : module.getSettings()) {
                if (!setting.isVisible()) continue;
                Kind kind = HandEditorScreen.kindOf(setting);
                float h = kind == Kind.NUMBER || kind == Kind.COLOR ? 23.0f : 16.0f;
                rows.add(new Row(kind, y, h, module, setting, setting.getName()));
                y += h;
            }
            y += 2.0f;
        }
        return rows;
    }

    private float moduleContentH(boolean right) {
        List<Row> rows = this.moduleRows(right);
        if (rows.isEmpty()) {
            return 0.0f;
        }
        Row last = rows.get(rows.size() - 1);
        return last.y + last.h;
    }

    private float moduleMaxScroll(boolean right) {
        return Math.max(0.0f, this.moduleContentH(right) - this.moduleViewH());
    }

    private float scroll(boolean right) {
        int index = right ? 1 : 0;
        this.moduleScroll[index] = Math.clamp(this.moduleScroll[index], 0.0f, this.moduleMaxScroll(right));
        return this.moduleScroll[index];
    }

    private void renderModulePanel(DrawContext graphics, boolean right, int mouseX, int mouseY, int accent) {
        float x = this.columnX(right);
        float y = 12.0f;
        float h = this.modulePanelH();
        float viewY = this.modulePanelY();
        float viewH = this.moduleViewH();
        this.surface(x, y, 148.0f, h);
        this.header(x, y, right ? "Hand FX" : "Hand modules");
        float offset = this.scroll(right);
        float maxScroll = this.moduleMaxScroll(right);
        float contentW = 132.0f - (maxScroll > 0.0f ? 6.0f : 0.0f);
        Render2D.pushScissor(graphics, x, viewY, 148.0f, viewH);
        for (Row row : this.moduleRows(right)) {
            boolean hovered;
            float rowY = viewY + row.y - offset;
            if (rowY + row.h < viewY || rowY > viewY + viewH) continue;
            boolean bl = hovered = (float)mouseX >= x && (float)mouseX <= x + 148.0f && (float)mouseY >= rowY && (float)mouseY < rowY + row.h && (float)mouseY >= viewY && (float)mouseY < viewY + viewH;
            if (row.kind == Kind.MODULE) {
                this.renderModuleRow(row, x, rowY, contentW, hovered, accent);
                continue;
            }
            this.renderSettingRow(row, x, rowY, contentW, hovered, accent);
        }
        Render2D.popScissor(graphics);
        if (maxScroll > 0.0f) {
            float trackX = x + 148.0f - 8.0f - 3.0f;
            float thumbH = Math.max(14.0f, viewH * (viewH / (viewH + maxScroll)));
            float thumbY = viewY + offset / maxScroll * (viewH - thumbH);
            Render2D.rect(trackX, viewY, 3.0f, viewH, 1.5f, ColorUtil.rgba(255, 255, 255, 16));
            Render2D.rect(trackX, thumbY, 3.0f, thumbH, 1.5f, ColorUtil.rgba(255, 255, 255, 62));
        }
    }

    private void renderModuleRow(Row row, float x, float rowY, float contentW, boolean hovered, int accent) {
        boolean open;
        boolean missing = row.module == null;
        boolean on = !missing && row.module.isEnabled();
        boolean bl = open = !missing && row.label.equals(this.expandedModule);
        if (hovered && !missing) {
            Render2D.rect(x + 3.0f, rowY + 1.0f, contentW + 16.0f - 6.0f, row.h - 2.0f, 3.0f, ColorUtil.rgba(255, 255, 255, 16));
        }
        if (open) {
            Render2D.rect(x + 3.0f, rowY + 3.0f, 2.0f, row.h - 6.0f, 1.0f, accent);
        }
        int color = missing ? ColorUtil.rgba(108, 110, 118, 255) : (hovered || open ? ColorUtil.rgba(240, 242, 248, 255) : ColorUtil.rgba(178, 181, 191, 255));
        Render2D.text(FontType.INTER_SEMI, row.label, x + 8.0f + 4.0f, rowY + (row.h - 7.0f) * 0.5f + 0.5f, 7.0f, color);
        Render2D.text(FontType.INTER_MEDIUM, open ? "-" : "+", x + 8.0f - 1.0f, rowY + (row.h - 7.0f) * 0.5f + 0.5f, 7.0f, color);
        if (missing) {
            return;
        }
        this.pill(x + 8.0f + contentW - 14.0f, rowY + (row.h - 7.0f) * 0.5f, 14.0f, 7.0f, on, accent);
    }

    private void renderSettingRow(Row row, float x, float rowY, float contentW, boolean hovered, int accent) {
        int labelColor;
        float labelX = x + 8.0f + 10.0f;
        float rightEdge = x + 8.0f + contentW;
        boolean sliderRow = row.kind == Kind.NUMBER || row.kind == Kind.COLOR;
        float labelY = sliderRow ? rowY + 3.0f : rowY + (row.h - 7.0f) * 0.5f + 0.5f;
        int n = labelColor = hovered ? ColorUtil.rgba(226, 229, 237, 255) : ColorUtil.rgba(160, 163, 173, 255);
        if (hovered) {
            Render2D.rect(x + 4.0f + 1.5f + 2.0f, rowY, rightEdge - x - 4.0f - 1.5f - 2.0f, row.h, 3.0f, ColorUtil.rgba(255, 255, 255, 12));
        }
        Render2D.rect(x + 4.0f, rowY, 1.5f, row.h, ColorUtil.withAlpha(accent, hovered ? 120 : 58));
        Render2D.text(FontType.INTER_MEDIUM, row.label, labelX, labelY, 7.0f, labelColor);
        switch (row.kind.ordinal()) {
            case 1: {
                boolean on = Boolean.TRUE.equals(((BooleanSetting)row.setting).getValue());
                this.pill(rightEdge - 14.0f, rowY + (row.h - 7.5f) * 0.5f, 14.0f, 7.5f, on, accent);
                break;
            }
            case 3: {
                this.chip(rightEdge, rowY, row.h, String.valueOf(row.setting.getValue()), hovered ? ColorUtil.withAlpha(accent, 46) : ColorUtil.rgba(255, 255, 255, 16), hovered ? ColorUtil.withAlpha(accent, 255) : ColorUtil.rgba(228, 231, 238, 255));
                break;
            }
            case 2: {
                NumberSetting number = (NumberSetting)row.setting;
                this.chip(rightEdge, rowY + 3.0f - (row.h - 10.0f) * 0.5f, row.h, HandEditorScreen.format((Double)number.getValue()), ColorUtil.rgba(255, 255, 255, 16), ColorUtil.rgba(230, 233, 240, 255));
                this.slider(this.settingTrack(row, x, rowY, contentW), (float)HandEditorScreen.progressOf(number), accent, true);
                break;
            }
            case 4: {
                Color current = ((ColorSetting)row.setting).getValue();
                float sw = 9.0f;
                Render2D.rect(rightEdge - sw, rowY + 2.5f, sw, sw, 2.5f, ColorUtil.withAlpha(current.getRGB(), 255));
                Render2D.outline(rightEdge - sw, rowY + 2.5f, sw, sw, 2.5f, 0.7f, ColorUtil.rgba(255, 255, 255, 40));
                float[] t = this.settingTrack(row, x, rowY, contentW);
                int steps = 16;
                float stepW = t[2] / (float)steps;
                for (int i = 0; i < steps; ++i) {
                    Render2D.rect(t[0] + (float)i * stepW, t[1], stepW + 0.6f, 3.0f, ColorUtil.withAlpha(Color.HSBtoRGB((float)i / (float)steps, 0.85f, 1.0f), 255));
                }
                float[] hsb = Color.RGBtoHSB(current.getRed(), current.getGreen(), current.getBlue(), null);
                float knob = 4.5f;
                Render2D.rect(t[0] + t[2] * hsb[0] - knob * 0.5f, t[1] + 1.5f - knob * 0.5f, knob, knob, knob * 0.5f, ColorUtil.rgba(245, 246, 250, 255));
                break;
            }
            case 5: {
                this.chip(rightEdge, rowY, row.h, "run", hovered ? ColorUtil.withAlpha(accent, 60) : ColorUtil.rgba(255, 255, 255, 16), hovered ? ColorUtil.withAlpha(accent, 255) : ColorUtil.rgba(196, 199, 208, 255));
                break;
            }
            default: {
                String text = HandEditorScreen.readonlyText(row.setting);
                float w = Render2D.textWidth(FontType.INTER_MEDIUM, text, 6.5f);
                Render2D.text(FontType.INTER_MEDIUM, text, rightEdge - w, rowY + (row.h - 6.5f) * 0.5f + 0.5f, 6.5f, ColorUtil.rgba(124, 127, 136, 255));
            }
        }
    }

    private void chip(float rightEdge, float rowY, float rowH, String text, int fill, int textColor) {
        float w = Render2D.textWidth(FontType.INTER_SEMI, text, 6.5f) + 8.0f;
        float x = rightEdge - w;
        float y = rowY + (rowH - 10.0f) * 0.5f;
        Render2D.rect(x, y, w, 10.0f, 3.0f, fill);
        Render2D.text(FontType.INTER_SEMI, text, x + 4.0f, y + 1.75f + 0.5f, 6.5f, textColor);
    }

    private static String readonlyText(Setting<?> setting) {
        if (setting instanceof MultiModeSetting) {
            MultiModeSetting multi = (MultiModeSetting)setting;
            return multi.selectedCount() + "/" + multi.getModes().size();
        }
        String text = String.valueOf(setting.getValue());
        return text.length() > 12 ? text.substring(0, 11) + ".." : text;
    }

    private float[] settingTrack(Row row, float panelX, float rowY, float contentW) {
        float x = panelX + 8.0f + 10.0f;
        float w = contentW - 10.0f;
        return new float[]{x, rowY + row.h - 3.0f - 5.0f, Math.max(4.0f, w)};
    }

    private float[] grabBox(float[] projected) {
        float halfW = Math.max(24.0f, Math.abs(projected[2]) * 0.38f);
        float halfH = Math.max(24.0f, Math.abs(projected[3]) * 0.34f);
        halfW = Math.min(halfW, (float)this.width * 0.35f);
        halfH = Math.min(halfH, (float)this.height * 0.4f);
        return new float[]{projected[0] - halfW, projected[1] - halfH, halfW * 2.0f, halfH * 2.0f};
    }

    private boolean hitsHand(double mx, double my, float[] projected) {
        float[] box = this.grabBox(projected);
        return mx >= (double)box[0] && mx <= (double)(box[0] + box[2]) && my >= (double)box[1] && my <= (double)(box[1] + box[3]);
    }

    private static double anchorDistSq(double mx, double my, float[] projected) {
        double dx = mx - (double)projected[0];
        double dy = my - (double)projected[1];
        return dx * dx + dy * dy;
    }

    private void surface(float x, float y, float w, float h) {
        Render2D.rect(x, y, w, h, 6.0f, ColorUtil.rgba(10, 10, 13, 228));
        Render2D.outline(x, y, w, h, 6.0f, 0.8f, ColorUtil.rgba(66, 66, 74, 234));
    }

    private void header(float x, float y, String title) {
        Render2D.text(FontType.INTER_SEMI, title, x + 8.0f, y + 4.25f + 0.5f, 7.5f, ColorUtil.rgba(238, 240, 246, 255));
        Render2D.rect(x + 8.0f, y + 16.0f - 0.6f, 132.0f, 0.6f, ColorUtil.rgba(64, 64, 72, 215));
    }

    private void label(float x, float rowY, String text, int color) {
        Render2D.text(FontType.INTER_MEDIUM, text, x, rowY + 1.5f, 7.5f, color);
    }

    private void value(float panelX, float rowY, String text, int color) {
        float w = Render2D.textWidth(FontType.INTER_SEMI, text, 7.5f);
        Render2D.text(FontType.INTER_SEMI, text, panelX + 148.0f - 8.0f - w, rowY + 1.5f, 7.5f, color);
    }

    private void slider(float[] t, float progress, int accent, boolean knob) {
        Render2D.rect(t[0], t[1], t[2], 3.0f, 1.5f, ColorUtil.rgba(255, 255, 255, 20));
        Render2D.rect(t[0], t[1], Math.max(3.0f, t[2] * progress), 3.0f, 1.5f, accent);
        if (knob) {
            float k = 4.5f;
            Render2D.rect(t[0] + t[2] * progress - k * 0.5f, t[1] + 1.5f - k * 0.5f, k, k, k * 0.5f, ColorUtil.rgba(245, 246, 250, 255));
        }
    }

    private void pill(float x, float y, float w, float h, boolean on, int accent) {
        Render2D.rect(x, y, w, h, h * 0.5f, on ? ColorUtil.withAlpha(accent, 222) : ColorUtil.rgba(255, 255, 255, 22));
        float knob = h - 2.6f;
        float knobX = on ? x + w - knob - 1.3f : x + 1.3f;
        Render2D.rect(knobX, y + 1.3f, knob, knob, knob * 0.5f, on ? ColorUtil.rgba(250, 251, 255, 255) : ColorUtil.rgba(150, 152, 162, 255));
    }

    private void renderButton(float[] rect, String text, boolean hovered, int accent) {
        Render2D.rect(rect[0], rect[1], rect[2], rect[3], 4.0f, hovered ? ColorUtil.withAlpha(accent, 60) : ColorUtil.rgba(255, 255, 255, 16));
        Render2D.outline(rect[0], rect[1], rect[2], rect[3], 4.0f, 0.8f, hovered ? ColorUtil.withAlpha(accent, 190) : ColorUtil.rgba(255, 255, 255, 28));
        float size = 7.5f;
        float w = Render2D.textWidth(FontType.INTER_SEMI, text, size);
        Render2D.text(FontType.INTER_SEMI, text, rect[0] + (rect[2] - w) * 0.5f, rect[1] + (rect[3] - size) * 0.5f + 0.5f, size, ColorUtil.rgba(238, 240, 246, 255));
    }

    private void renderHint(int accent) {
        String hint = "Drag the item itself  \u2022  wheel = depth  \u2022  click a module to unfold";
        float size = 7.5f;
        float textW = Render2D.textWidth(FontType.INTER_MEDIUM, hint, size);
        float boxW = textW + 16.0f;
        float boxH = 16.0f;
        float x = (float)this.width * 0.5f - boxW * 0.5f;
        Render2D.rect(x, 12.0f, boxW, boxH, 4.0f, ColorUtil.rgba(10, 10, 13, 200));
        Render2D.outline(x, 12.0f, boxW, boxH, 4.0f, 0.7f, ColorUtil.withAlpha(accent, 90));
        Render2D.text(FontType.INTER_MEDIUM, hint, x + 8.0f, 12.0f + (boxH - size) * 0.5f + 0.5f, size, ColorUtil.rgba(205, 208, 216, 255));
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        int button;
        double my;
        double mx = event.comp_4798();
        if (this.handleModulePanelClick(mx, my = event.comp_4799(), button = event.button())) {
            return true;
        }
        HandTweaker tweaker = HandTweaker.getInstance();
        if (tweaker == null || button != 0) {
            return super.mouseClicked(event, doubled);
        }
        if (HandEditorScreen.inside(mx, my, this.resetBothRect())) {
            tweaker.resetBoth();
            return true;
        }
        float[] picked = null;
        boolean pickedRight = false;
        double pickedDist = Double.MAX_VALUE;
        for (boolean right : new boolean[]{true, false}) {
            double dist;
            float[] p = tweaker.projectHand(right, this.width, this.height);
            if (p == null || !this.hitsHand(mx, my, p) || !((dist = HandEditorScreen.anchorDistSq(mx, my, p)) < pickedDist)) continue;
            pickedDist = dist;
            picked = p;
            pickedRight = right;
        }
        if (picked != null) {
            this.grabbing = true;
            this.grabbingRight = pickedRight;
            this.grabOffsetX = mx - (double)picked[0];
            this.grabOffsetY = my - (double)picked[1];
            this.perUnitX = picked[2];
            this.perUnitY = picked[3];
            return true;
        }
        for (boolean right : new boolean[]{false, true}) {
            if (HandEditorScreen.inside(mx, my, this.resetRect(right))) {
                tweaker.reset(right);
                return true;
            }
            float x = this.columnX(right);
            if (mx < (double)x || mx > (double)(x + 148.0f)) continue;
            NumberSetting[] settings = tweaker.all(right);
            for (int i = 0; i < settings.length; ++i) {
                float rowY = this.handRowY(i);
                if (!(my >= (double)rowY) || !(my <= (double)(rowY + 18.0f))) continue;
                this.handDragRow = i;
                this.handDragRight = right;
                this.applyHandSlider(settings[i], mx, x);
                return true;
            }
            if (!(my >= (double)this.handPanelY()) || !(my <= (double)(this.handPanelY() + this.handPanelH()))) continue;
            return true;
        }
        return true;
    }

    private boolean handleModulePanelClick(double mx, double my, int button) {
        for (boolean right : new boolean[]{false, true}) {
            float x = this.columnX(right);
            if (mx < (double)x || mx > (double)(x + 148.0f) || my < 12.0 || my > (double)(12.0f + this.modulePanelH())) continue;
            float viewY = this.modulePanelY();
            float viewH = this.moduleViewH();
            if (my < (double)viewY || my > (double)(viewY + viewH)) {
                return true;
            }
            float offset = this.scroll(right);
            float contentW = 132.0f - (this.moduleMaxScroll(right) > 0.0f ? 6.0f : 0.0f);
            for (Row row : this.moduleRows(right)) {
                float rowY = viewY + row.y - offset;
                if (my < (double)rowY || my >= (double)(rowY + row.h)) continue;
                if (row.kind == Kind.MODULE) {
                    if (row.module == null) {
                        return true;
                    }
                    if (mx >= (double)(x + 8.0f + contentW - 17.0f)) {
                        row.module.toggle();
                    } else {
                        this.expandedModule = row.label.equals(this.expandedModule) ? null : row.label;
                    }
                    return true;
                }
                this.applySettingClick(row, x, rowY, contentW, mx, button);
                return true;
            }
            return true;
        }
        return false;
    }

    private void applySettingClick(Row row, float panelX, float rowY, float contentW, double mx, int button) {
        switch (row.kind.ordinal()) {
            case 1: {
                BooleanSetting bool = (BooleanSetting)row.setting;
                bool.setValue(!Boolean.TRUE.equals(bool.getValue()));
                break;
            }
            case 3: {
                ModeSetting mode = (ModeSetting)row.setting;
                List<String> modes = mode.getModes();
                if (modes.isEmpty()) {
                    return;
                }
                int index = Math.max(0, modes.indexOf(mode.getValue()));
                int next = button == 1 ? (index - 1 + modes.size()) % modes.size() : (index + 1) % modes.size();
                mode.setValue(modes.get(next));
                break;
            }
            case 5: {
                ((ButtonSetting)row.setting).press();
                break;
            }
            case 2: 
            case 4: {
                this.settingDragRow = row;
                this.settingDragPanelX = panelX;
                this.applySettingSlider(row, panelX, rowY, contentW, mx);
                break;
            }
        }
    }

    private void applySettingSlider(Row row, float panelX, float rowY, float contentW, double mx) {
        float[] t = this.settingTrack(row, panelX, rowY, contentW);
        double p = Math.clamp((mx - (double)t[0]) / (double)t[2], 0.0, 1.0);
        if (row.kind == Kind.NUMBER) {
            NumberSetting number = (NumberSetting)row.setting;
            number.setValue(number.getMin() + (number.getMax() - number.getMin()) * p);
            return;
        }
        ColorSetting color = (ColorSetting)row.setting;
        Color current = color.getValue();
        float[] hsb = Color.RGBtoHSB(current.getRed(), current.getGreen(), current.getBlue(), null);
        int rgb = Color.HSBtoRGB((float)p, Math.max(0.15f, hsb[1]), Math.max(0.25f, hsb[2]));
        color.setValue(new Color(rgb >> 16 & 0xFF, rgb >> 8 & 0xFF, rgb & 0xFF, current.getAlpha()));
    }

    public boolean mouseDragged(Click event, double deltaX, double deltaY) {
        HandTweaker tweaker = HandTweaker.getInstance();
        if (tweaker == null) {
            return false;
        }
        double mouseX = event.comp_4798();
        double mouseY = event.comp_4799();
        if (this.settingDragRow != null) {
            boolean right = this.settingDragPanelX > (float)this.width * 0.5f;
            float contentW = 132.0f - (this.moduleMaxScroll(right) > 0.0f ? 6.0f : 0.0f);
            this.applySettingSlider(this.settingDragRow, this.settingDragPanelX, this.modulePanelY() + this.settingDragRow.y - this.scroll(right), contentW, mouseX);
            return true;
        }
        if (this.handDragRow >= 0) {
            this.applyHandSlider(tweaker.all(this.handDragRight)[this.handDragRow], mouseX, this.columnX(this.handDragRight));
            return true;
        }
        if (this.grabbing) {
            float[] p = tweaker.projectHand(this.grabbingRight, this.width, this.height);
            if (p == null) {
                HandEditorScreen.nudge(tweaker.x(this.grabbingRight), deltaX / 320.0);
                HandEditorScreen.nudge(tweaker.y(this.grabbingRight), -deltaY / 320.0);
                return true;
            }
            this.perUnitX = p[2];
            this.perUnitY = p[3];
            NumberSetting sx = tweaker.x(this.grabbingRight);
            NumberSetting sy = tweaker.y(this.grabbingRight);
            HandEditorScreen.set(sx, (Double)sx.getValue() + (mouseX - this.grabOffsetX - (double)p[0]) / (double)this.perUnitX);
            HandEditorScreen.set(sy, (Double)sy.getValue() + (mouseY - this.grabOffsetY - (double)p[1]) / (double)this.perUnitY);
            return true;
        }
        return super.mouseDragged(event, deltaX, deltaY);
    }

    public boolean mouseReleased(Click event) {
        this.handDragRow = -1;
        this.grabbing = false;
        this.settingDragRow = null;
        return super.mouseReleased(event);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (vertical == 0.0) {
            return false;
        }
        for (boolean right : new boolean[]{false, true}) {
            float x = this.columnX(right);
            if (!(mouseX >= (double)x) || !(mouseX <= (double)(x + 148.0f)) || !(mouseY >= 12.0) || !(mouseY <= (double)(12.0f + this.modulePanelH()))) continue;
            int index = right ? 1 : 0;
            this.moduleScroll[index] = Math.clamp(this.moduleScroll[index] - (float)vertical * 14.0f, 0.0f, this.moduleMaxScroll(right));
            return true;
        }
        HandTweaker tweaker = HandTweaker.getInstance();
        if (tweaker == null) {
            return false;
        }
        boolean right = mouseX >= (double)this.width * 0.5;
        NumberSetting z = tweaker.z(right);
        HandEditorScreen.nudge(z, vertical * z.getStep() * 2.0 / (z.getMax() - z.getMin()));
        return true;
    }

    public boolean keyPressed(KeyInput event) {
        if (event.comp_4795() == 256) {
            this.close();
            return true;
        }
        return super.keyPressed(event);
    }

    public void close() {
        if (this.client != null) {
            this.client.setScreen(this.parent);
            return;
        }
        super.close();
    }

    private void applyHandSlider(NumberSetting setting, double mouseX, float panelX) {
        float trackX = panelX + 8.0f;
        float trackW = 132.0f;
        double t = Math.clamp((mouseX - (double)trackX) / (double)trackW, 0.0, 1.0);
        setting.setValue(setting.getMin() + (setting.getMax() - setting.getMin()) * t);
    }

    private static void nudge(NumberSetting setting, double fraction) {
        double range = setting.getMax() - setting.getMin();
        HandEditorScreen.set(setting, (Double)setting.getValue() + range * fraction);
    }

    private static void set(NumberSetting setting, double value) {
        setting.setValue(Math.clamp(value, setting.getMin(), setting.getMax()));
    }

    private static double progressOf(NumberSetting setting) {
        double range = setting.getMax() - setting.getMin();
        if (range <= 0.0) {
            return 0.0;
        }
        return Math.clamp(((Double)setting.getValue() - setting.getMin()) / range, 0.0, 1.0);
    }

    private static String format(double value) {
        if (Math.abs(value - Math.rint(value)) < 0.005) {
            return String.valueOf((int)Math.rint(value));
        }
        return String.format(Locale.ROOT, "%.2f", value);
    }

    private static enum Kind {
        MODULE,
        BOOL,
        NUMBER,
        MODE,
        COLOR,
        BUTTON,
        READONLY;

    }

    private record Row(Kind kind, float y, float h, Module module, Setting<?> setting, String label) {
    }
}

