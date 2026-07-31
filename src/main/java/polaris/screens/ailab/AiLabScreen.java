package polaris.screens.ailab;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.ai.AiRotationTelemetry;
import polaris.api.module.impl.combat.aura.ai.AiRotationTrainer;
import polaris.screens.lab.ScaledLabPanel;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.string.chat.ChatMessage;

public final class AiLabScreen
extends Screen {
    private static final float DW = 600.0f;
    private static final float DH = 360.0f;
    private static final String[] TABS = new String[]{"\u0410\u043d\u0430\u043b\u0438\u0442\u0438\u043a\u0430", "\u041e\u0431\u0443\u0447\u0435\u043d\u0438\u0435", "\u0421\u0440\u0430\u0432\u043d\u0435\u043d\u0438\u0435"};
    private final ScaledLabPanel lab = new ScaledLabPanel();
    private final List<BoundsAction> buttons = new ArrayList<BoundsAction>();
    private final List<Slider> sliders = new ArrayList<Slider>();
    private final Bounds[] tabBtns = new Bounds[]{Bounds.ZERO, Bounds.ZERO, Bounds.ZERO};
    private Bounds closeBtn = Bounds.ZERO;
    private int tab;
    private AiRotationTelemetry telemetry;
    private long lastRefresh;
    private Slider dragging;
    private boolean closing;
    private float openAnim;

    public AiLabScreen() {
        super((Text)Text.literal((String)"AI Lab"));
        this.refresh();
    }

    private void refresh() {
        this.telemetry = AiRotationTrainer.resolve7();
        this.lastRefresh = System.currentTimeMillis();
    }

    public void render(DrawContext graphics, int mx, int my, float delta) {
        if (!AiRotationTrainer.isFlag() && System.currentTimeMillis() - this.lastRefresh > 2000L) {
            this.refresh();
        }
        this.openAnim = MathHelper.clamp((float)(this.openAnim + (this.closing ? -0.12f : 0.16f)), (float)0.0f, (float)1.0f);
        if (this.closing && this.openAnim <= 0.02f) {
            MinecraftClient.getInstance().setScreen(null);
            return;
        }
        Render2D.beginFrame(graphics);
        this.lab.begin(600.0f, 360.0f, mx, my);
        this.lab.drawShell(this.openAnim);
        this.buttons.clear();
        this.sliders.clear();
        float s = this.lab.s;
        int textCol = this.lab.text(Math.round(246.0f * this.openAnim));
        int muted = AiLabScreen.rgba(150, 156, 168, Math.round(210.0f * this.openAnim));
        int accent = this.lab.accent(Math.round(220.0f * this.openAnim));
        AiLabScreen.text("AI Lab", this.lab.px(14.0f), this.lab.py(16.0f), 13.0f * s, textCol);
        AiLabScreen.text("\u041f\u0440\u043e\u0444\u0438\u043b\u044c " + AiRotationTrainer.getDefaultValue() + "  \u00b7  " + AiRotationTrainer.resolve12(), this.lab.px(14.0f), this.lab.py(30.0f), 8.0f * s, muted);
        this.closeBtn = new Bounds(this.lab.px(572.0f), this.lab.py(10.0f), this.lab.u(18.0f), this.lab.u(18.0f));
        this.rect(this.closeBtn, this.closeBtn.contains(this.lab.mouseX, this.lab.mouseY) ? AiLabScreen.rgba(230, 70, 80, 230) : AiLabScreen.rgba(255, 255, 255, 18), 5.0f * s);
        AiLabScreen.center("x", this.closeBtn, 9.0f * s, textCol);
        float tabY = this.lab.py(50.0f);
        float tw = (this.lab.w - this.lab.u(36.0f)) / 3.0f;
        for (int i = 0; i < TABS.length; ++i) {
            boolean on;
            Bounds b;
            this.tabBtns[i] = b = new Bounds(this.lab.px(14.0f) + (float)i * (tw + this.lab.u(4.0f)), tabY, tw, this.lab.u(17.0f));
            boolean bl = on = this.tab == i;
            this.rect(b, on ? accent : AiLabScreen.rgba(255, 255, 255, b.contains(this.lab.mouseX, this.lab.mouseY) ? 26 : 12), 5.0f * s);
            AiLabScreen.center(TABS[i], b, 8.0f * s, on ? AiLabScreen.rgba(255, 255, 255, 246) : AiLabScreen.rgba(180, 188, 204, 220));
        }
        float cx = this.lab.px(14.0f);
        float cy = this.lab.py(74.0f);
        float cw = this.lab.w - this.lab.u(28.0f);
        float ch = this.lab.h - this.lab.u(74.0f) - this.lab.u(12.0f);
        switch (this.tab) {
            case 1: {
                this.drawTrain(cx, cy, cw, ch, s);
                break;
            }
            case 2: {
                this.drawCompare(cx, cy, cw, ch, s);
                break;
            }
            default: {
                this.drawAnalytics(cx, cy, cw, ch, s);
            }
        }
        Render2D.flush();
        super.render(graphics, mx, my, delta);
    }

    private void drawAnalytics(float f, float g, float h, float i, float s) {
        AiRotationTelemetry t = this.telemetry;
        if (t == null || !t.flag) {
            this.empty(f, g, h, i, "\u041d\u0435\u0442 \u0437\u0430\u043f\u0438\u0441\u0438. \u0412\u043a\u043b\u0430\u0434\u043a\u0430 \u041e\u0431\u0443\u0447\u0435\u043d\u0438\u0435 \u2192 \u0417\u0430\u043f\u0438\u0441\u044c.");
            return;
        }
        AiLabScreen.text("\u041a\u0430\u0434\u0440\u043e\u0432 " + t.intValue + "  \u0423\u0434\u0430\u0440\u044b " + t.intValue2 + "  \u041f\u0440\u043e\u043c\u0430\u0445\u0438 " + Math.round(t.floatValue * 100.0f) + "%  \u0414\u0438\u0441\u0442 " + AiLabScreen.fmt1(t.floatValue3) + "-" + AiLabScreen.fmt1(t.floatValue4) + "\u043c", f, g + this.lab.u(2.0f), 8.0f * s, AiLabScreen.rgba(200, 208, 222, 230));
        float halfW = (h - this.lab.u(10.0f)) * 0.5f;
        float chartY = g + this.lab.u(18.0f);
        float chartH = (i - this.lab.u(24.0f)) * 0.5f - this.lab.u(6.0f);
        this.card(f, chartY, halfW, chartH, "\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f");
        this.drawDistBars(f + this.lab.u(10.0f), chartY + this.lab.u(22.0f), halfW - this.lab.u(20.0f), chartH - this.lab.u(30.0f), t, s);
        this.card(f + halfW + this.lab.u(10.0f), chartY, halfW, chartH, "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c");
        this.drawSpeedBars(f + halfW + this.lab.u(20.0f), chartY + this.lab.u(22.0f), halfW - this.lab.u(28.0f), chartH - this.lab.u(34.0f), t, s);
        float botY = chartY + chartH + this.lab.u(8.0f);
        this.card(f, botY, halfW, chartH, "Yaw");
        this.drawHist(f + this.lab.u(10.0f), botY + this.lab.u(22.0f), halfW - this.lab.u(20.0f), chartH - this.lab.u(30.0f), t.ints2, t.intValue6, AiLabScreen.rgba(110, 200, 255, 255));
        this.card(f + halfW + this.lab.u(10.0f), botY, halfW, chartH, "Pitch");
        this.drawHist(f + halfW + this.lab.u(20.0f), botY + this.lab.u(22.0f), halfW - this.lab.u(28.0f), chartH - this.lab.u(30.0f), t.ints3, t.intValue7, AiLabScreen.rgba(255, 156, 86, 255));
    }

    private void drawDistBars(float x, float y, float w, float h, AiRotationTelemetry t, float s) {
        int total = Math.max(1, t.ints[0] + t.ints[1] + t.ints[2]);
        String[] labels = new String[]{"\u0411\u043b\u0438\u0437\u043a\u043e", "\u0421\u0440\u0435\u0434\u043d\u0435", "\u0414\u0430\u043b\u0435\u043a\u043e"};
        int[] cols = new int[]{AiLabScreen.rgba(92, 235, 182, 255), AiLabScreen.rgba(110, 200, 255, 255), AiLabScreen.rgba(255, 156, 86, 255)};
        float bw = w / 3.0f - this.lab.u(8.0f);
        for (int i = 0; i < 3; ++i) {
            float p = (float)t.ints[i] / (float)total;
            float bh = Math.max(this.lab.u(3.0f), p * (h - this.lab.u(18.0f)));
            float bx = x + (float)i * (w / 3.0f) + this.lab.u(4.0f);
            Render2D.rect(bx, y + h - this.lab.u(16.0f) - bh, bw, bh, 4.0f * s, cols[i]);
            AiLabScreen.text(Math.round(p * 100.0f) + "%", bx, y + h - this.lab.u(18.0f) - bh - this.lab.u(9.0f), 7.0f * s, AiLabScreen.rgba(235, 240, 250, 235));
            AiLabScreen.text(labels[i], bx, y + h - this.lab.u(10.0f), 7.0f * s, AiLabScreen.rgba(170, 178, 194, 220));
        }
    }

    private void drawSpeedBars(float x, float y, float w, float h, AiRotationTelemetry t, float s) {
        int n;
        float max = Math.max(1.0f, t.floatValue7);
        int n2 = n = t.floats == null ? 0 : t.floats.length;
        if (n == 0) {
            return;
        }
        float step = w / (float)n;
        for (int i = 0; i < n; ++i) {
            float bh = Math.max(1.0f, t.floats[i] / max * (h - this.lab.u(4.0f)));
            Render2D.rect(x + (float)i * step, y + h - bh, Math.max(1.0f, step * 0.85f), bh, 0.0f, this.lab.accent(230));
        }
    }

    private void drawHist(float x, float y, float w, float h, int[] bins, int peak, int color) {
        if (bins == null) {
            return;
        }
        float step = w / (float)bins.length;
        float max = Math.max(1.0f, (float)peak);
        for (int i = 0; i < bins.length; ++i) {
            float bh = Math.max(1.0f, (float)bins[i] / max * (h - 2.0f));
            Render2D.rect(x + (float)i * step, y + h - bh, Math.max(1.0f, step * 0.8f), bh, 0.0f, color);
        }
        Render2D.rect(x + w * 0.5f - 0.5f, y, 1.0f, h, 0.0f, AiLabScreen.rgba(255, 255, 255, 40));
    }

    private void drawTrain(float f, float g, float h, float i, float s) {
        float sy;
        List<String> profiles = AiRotationTrainer.resolve27();
        String active = AiRotationTrainer.getDefaultValue();
        this.card(f, g, h, this.lab.u(78.0f), "\u041f\u0440\u043e\u0444\u0438\u043b\u044c");
        Bounds prev = new Bounds(f + this.lab.u(10.0f), g + this.lab.u(28.0f), this.lab.u(28.0f), this.lab.u(22.0f));
        Bounds mid = new Bounds(f + this.lab.u(44.0f), g + this.lab.u(28.0f), this.lab.u(130.0f), this.lab.u(22.0f));
        Bounds next = new Bounds(mid.x + mid.w + this.lab.u(6.0f), g + this.lab.u(28.0f), this.lab.u(28.0f), this.lab.u(22.0f));
        this.button(prev, "<", false, false, () -> this.cycleProfile(profiles, -1));
        this.rect(mid, AiLabScreen.rgba(255, 255, 255, 16), 5.0f * s);
        AiLabScreen.center(active, mid, 9.0f * s, AiLabScreen.rgba(235, 240, 250, 235));
        this.button(next, ">", false, false, () -> this.cycleProfile(profiles, 1));
        Bounds neu = new Bounds(next.x + next.w + this.lab.u(8.0f), g + this.lab.u(28.0f), this.lab.u(70.0f), this.lab.u(22.0f));
        Bounds del = new Bounds(neu.x + neu.w + this.lab.u(6.0f), g + this.lab.u(28.0f), this.lab.u(70.0f), this.lab.u(22.0f));
        this.button(neu, "+ \u041d\u043e\u0432\u044b\u0439", false, false, () -> {
            String msg = AiRotationTrainer.createNextProfile();
            if (msg != null) {
                ChatMessage.brandmessage(msg);
            }
            this.refresh();
        });
        this.button(del, "\u0423\u0434\u0430\u043b\u0438\u0442\u044c", true, false, () -> {
            String msg = AiRotationTrainer.deleteProfile(AiRotationTrainer.getDefaultValue());
            if (msg != null) {
                ChatMessage.brandmessage(msg);
            }
            this.refresh();
        });
        AiLabScreen.text("\u0417\u0430\u043f\u0438\u0441\u044c \u0441\u043e\u0445\u0440\u0430\u043d\u044f\u0435\u0442\u0441\u044f \u0432 \u0442\u0435\u043a\u0443\u0449\u0438\u0439 \u043f\u0440\u043e\u0444\u0438\u043b\u044c. + \u041d\u043e\u0432\u044b\u0439 \u2014 \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u0435\u0449\u0451 \u043e\u0434\u0438\u043d.", f + this.lab.u(10.0f), g + this.lab.u(56.0f), 7.0f * s, AiLabScreen.rgba(150, 158, 176, 210));
        float by = g + this.lab.u(88.0f);
        float bw = (h - this.lab.u(18.0f)) / 4.0f - this.lab.u(6.0f);
        boolean rec = AiRotationTrainer.isFlag();
        boolean run = AiRotationTrainer.isFlag2();
        boolean train = AiRotationTrainer.isFlag6();
        this.button(new Bounds(f, by, bw, this.lab.u(26.0f)), rec ? "\u0417\u0430\u043f\u0438\u0441\u044c..." : "\u0417\u0430\u043f\u0438\u0441\u044c", false, rec, AiRotationTrainer::resolve);
        this.button(new Bounds(f + (bw + this.lab.u(8.0f)), by, bw, this.lab.u(26.0f)), "\u0421\u0442\u043e\u043f", true, false, () -> {
            AiRotationTrainer.resolve2();
            this.refresh();
        });
        this.button(new Bounds(f + (bw + this.lab.u(8.0f)) * 2.0f, by, bw, this.lab.u(26.0f)), train ? "\u041e\u0431\u0443\u0447\u0435\u043d\u0438\u0435..." : "\u041e\u0431\u0443\u0447\u0438\u0442\u044c", false, train, () -> {
            String msg = AiRotationTrainer.resolve4();
            if (msg != null) {
                ChatMessage.brandmessage(msg);
            }
        });
        this.button(new Bounds(f + (bw + this.lab.u(8.0f)) * 3.0f, by, bw, this.lab.u(26.0f)), run ? "\u0418\u0434\u0451\u0442" : "\u0417\u0430\u043f\u0443\u0441\u043a", false, run, this::startRun);
        float py = by + this.lab.u(36.0f);
        this.card(f, py, h, this.lab.u(90.0f), "\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440\u044b");
        AuraModule aura = AuraModule.getInstance();
        if (aura != null) {
            this.slider(new Bounds(f + this.lab.u(10.0f), py + this.lab.u(32.0f), h - this.lab.u(20.0f), this.lab.u(22.0f)), "AI Jitter", 0.0f, 2.0f, () -> aura.getAiJitter().getFloat(), v -> aura.getAiJitter().setValue(Double.valueOf(v)));
            Bounds logB = new Bounds(f + this.lab.u(10.0f), py + this.lab.u(60.0f), this.lab.u(140.0f), this.lab.u(20.0f));
            boolean logOn = (Boolean)aura.getAiDebugLog().getValue();
            this.button(logB, logOn ? "\u041b\u043e\u0433\u0438: \u0412\u041a\u041b" : "\u041b\u043e\u0433\u0438: \u0412\u042b\u041a\u041b", false, logOn, () -> aura.getAiDebugLog().setValue((Boolean)aura.getAiDebugLog().getValue() == false));
            Bounds missB = new Bounds(logB.x + logB.w + this.lab.u(8.0f), py + this.lab.u(60.0f), this.lab.u(140.0f), this.lab.u(20.0f));
            boolean missOn = (Boolean)aura.getAiHumanMisses().getValue();
            this.button(missB, missOn ? "\u041f\u0440\u043e\u043c\u0430\u0445\u0438: \u0412\u041a\u041b" : "\u041f\u0440\u043e\u043c\u0430\u0445\u0438: \u0412\u042b\u041a\u041b", false, missOn, () -> aura.getAiHumanMisses().setValue((Boolean)aura.getAiHumanMisses().getValue() == false));
        }
        if ((sy = py + this.lab.u(98.0f)) + this.lab.u(20.0f) < g + i) {
            String frames = this.telemetry != null && this.telemetry.flag ? String.valueOf(this.telemetry.intValue) : "-";
            String loss = AiRotationTrainer.getFloatValue17() < 0.0f ? "-" : String.format(Locale.ROOT, "%.4f", Float.valueOf(AiRotationTrainer.getFloatValue17()));
            AiLabScreen.text("\u041a\u0430\u0434\u0440\u043e\u0432 " + frames + "   Loss " + loss, f, sy, 8.0f * s, AiLabScreen.rgba(195, 204, 220, 230));
            AiLabScreen.text("\u041f\u0438\u0448\u0438 \u043d\u0430 \u0440\u0430\u0437\u043d\u044b\u0445 \u0434\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f\u0445, \u0432\u0435\u0434\u0438 \u043f\u043b\u0430\u0432\u043d\u043e.", f, sy + this.lab.u(12.0f), 7.0f * s, AiLabScreen.rgba(150, 158, 176, 205));
        }
    }

    private void drawCompare(float f, float g, float h, float i, float s) {
        AiRotationTelemetry t = this.telemetry;
        if (t == null || !t.flag) {
            this.empty(f, g, h, i, "\u041d\u0435\u0442 \u0434\u0430\u043d\u043d\u044b\u0445. \u0421\u043d\u0430\u0447\u0430\u043b\u0430 \u0437\u0430\u043f\u0438\u0441\u044c \u0438 \u043e\u0431\u0443\u0447\u0435\u043d\u0438\u0435.");
            return;
        }
        float half = (i - this.lab.u(10.0f)) * 0.5f - this.lab.u(4.0f);
        this.drawSeries(f, g, h, half, "Yaw: \u0442\u044b vs \u043d\u0435\u0439\u0440\u043e\u0441\u0435\u0442\u044c", t.floats2, t.flag2 ? t.floats4 : null, s);
        this.drawSeries(f, g + half + this.lab.u(8.0f), h, half, "Pitch: \u0442\u044b vs \u043d\u0435\u0439\u0440\u043e\u0441\u0435\u0442\u044c", t.floats3, t.flag2 ? t.floats5 : null, s);
        if (!t.flag2) {
            AiLabScreen.text("\u041c\u043e\u0434\u0435\u043b\u044c \u043d\u0435 \u043e\u0431\u0443\u0447\u0435\u043d\u0430 \u2014 \u0436\u043c\u0438 \u041e\u0431\u0443\u0447\u0438\u0442\u044c.", f + this.lab.u(10.0f), g + this.lab.u(22.0f), 8.0f * s, AiLabScreen.rgba(255, 180, 110, 230));
        }
    }

    private void drawSeries(float f, float g, float h, float i, String title, float[] you, float[] nn, float s) {
        this.card(f, g, h, i, title);
        float x = f + this.lab.u(10.0f);
        float y = g + this.lab.u(24.0f);
        float w = h - this.lab.u(20.0f);
        float hh = i - this.lab.u(40.0f);
        float mid = y + hh * 0.5f;
        Render2D.rect(x, mid - 0.5f, w, 1.0f, 0.0f, AiLabScreen.rgba(255, 255, 255, 36));
        float scale = 6.0f;
        if (you != null) {
            for (float v : you) {
                scale = Math.max(scale, Math.abs(v));
            }
        }
        if (nn != null) {
            for (float v : nn) {
                scale = Math.max(scale, Math.abs(v));
            }
        }
        scale = Math.min(scale, 35.0f);
        this.plot(x, mid, w, hh * 0.5f - 2.0f, you, scale, AiLabScreen.rgba(120, 210, 255, 235));
        this.plot(x, mid, w, hh * 0.5f - 2.0f, nn, scale, AiLabScreen.rgba(255, 150, 90, 235));
        AiLabScreen.text("\u0442\u044b", x, y + hh + this.lab.u(8.0f), 7.0f * s, AiLabScreen.rgba(120, 210, 255, 220));
        AiLabScreen.text("\u043d\u0435\u0439\u0440\u043e\u0441\u0435\u0442\u044c", x + this.lab.u(36.0f), y + hh + this.lab.u(8.0f), 7.0f * s, AiLabScreen.rgba(255, 150, 90, 220));
    }

    private void plot(float x, float mid, float w, float amp, float[] fs, float scale, int color) {
        if (fs == null || fs.length == 0) {
            return;
        }
        float step = w / (float)fs.length;
        float k = amp / scale;
        for (int i = 0; i < fs.length; ++i) {
            float v = MathHelper.clamp((float)(fs[i] * k), (float)(-amp), (float)amp);
            if (v >= 0.0f) {
                Render2D.rect(x + (float)i * step, mid - v, Math.max(1.0f, step * 0.8f), v, 0.0f, color);
                continue;
            }
            Render2D.rect(x + (float)i * step, mid, Math.max(1.0f, step * 0.8f), -v, 0.0f, color);
        }
    }

    private void startRun() {
        String msg = AiRotationTrainer.resolve3();
        AuraModule aura = AuraModule.getInstance();
        if (aura != null && AiRotationTrainer.isFlag2()) {
            aura.mode.setValue("AI");
            if (!aura.isEnabled()) {
                aura.setEnabled(true);
            }
        }
        if (msg != null && !msg.isEmpty()) {
            ChatMessage.brandmessage(msg);
        }
        this.refresh();
    }

    private void cycleProfile(List<String> list, int dir) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int idx = list.indexOf(AiRotationTrainer.getDefaultValue());
        idx = Math.floorMod((idx < 0 ? 0 : idx) + dir, list.size());
        AiRotationTrainer.resolve26(list.get(idx));
        this.refresh();
    }

    private void card(float x, float y, float w, float h, String title) {
        this.rect(new Bounds(x, y, w, h), AiLabScreen.rgba(255, 255, 255, 10), 8.0f * this.lab.s);
        Render2D.outline(x, y, w, h, 8.0f * this.lab.s, Math.max(1.0f, this.lab.s), AiLabScreen.rgba(255, 255, 255, 16));
        AiLabScreen.text(title, x + this.lab.u(10.0f), y + this.lab.u(8.0f), 9.0f * this.lab.s, AiLabScreen.rgba(210, 218, 232, 235));
    }

    private void empty(float x, float y, float w, float h, String msg) {
        AiLabScreen.text(msg, x + (w - AiLabScreen.textW(msg, 10.0f * this.lab.s)) * 0.5f, y + h * 0.5f, 10.0f * this.lab.s, AiLabScreen.rgba(170, 178, 196, 220));
    }

    private void button(Bounds b, String label, boolean danger, boolean active, Runnable action) {
        boolean hov = b.contains(this.lab.mouseX, this.lab.mouseY);
        int c = active ? this.lab.accent(220) : (danger ? (hov ? AiLabScreen.rgba(230, 78, 90, 230) : AiLabScreen.rgba(150, 52, 60, 170)) : (hov ? this.lab.accent(180) : AiLabScreen.rgba(255, 255, 255, 16)));
        this.rect(b, c, 5.0f * this.lab.s);
        AiLabScreen.center(label, b, 8.0f * this.lab.s, AiLabScreen.rgba(238, 242, 250, 240));
        this.buttons.add(new BoundsAction(b, action));
    }

    private void slider(Bounds b, String label, float min, float max, FloatSupplier get, FloatConsumer set) {
        float val = get.get();
        AiLabScreen.text(label + "  " + String.format(Locale.ROOT, "%.2f", Float.valueOf(val)), b.x, b.y - this.lab.u(2.0f), 8.0f * this.lab.s, AiLabScreen.rgba(190, 198, 214, 225));
        float ty = b.y + this.lab.u(12.0f);
        float th = Math.max(3.0f, this.lab.u(4.0f));
        Render2D.rect(b.x, ty, b.w, th, th * 0.5f, AiLabScreen.rgba(255, 255, 255, 30));
        float t = AiLabScreen.measure((val - min) / (max - min), 0.0f, 1.0f);
        Render2D.rect(b.x, ty, b.w * t, th, th * 0.5f, this.lab.accent(235));
        Render2D.rect(b.x + b.w * t - this.lab.u(3.0f), ty - this.lab.u(2.0f), this.lab.u(6.0f), this.lab.u(8.0f), 3.0f * this.lab.s, AiLabScreen.rgba(235, 242, 255, 245));
        this.sliders.add(new Slider(min, max, get, set, new Bounds(b.x, ty - this.lab.u(8.0f), b.w, this.lab.u(20.0f))));
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        float y;
        float x = (float)event.comp_4798();
        if (this.closeBtn.contains(x, y = (float)event.comp_4799())) {
            this.close();
            return true;
        }
        for (int i = 0; i < this.tabBtns.length; ++i) {
            if (!this.tabBtns[i].contains(x, y)) continue;
            this.tab = i;
            return true;
        }
        for (Slider s : this.sliders) {
            if (!s.bounds.contains(x, y)) continue;
            this.dragging = s;
            s.apply(x);
            return true;
        }
        for (BoundsAction b : this.buttons) {
            if (!b.bounds.contains(x, y)) continue;
            b.action.run();
            return true;
        }
        return super.mouseClicked(event, doubled);
    }

    public boolean mouseReleased(Click event) {
        this.dragging = null;
        return super.mouseReleased(event);
    }

    public boolean mouseDragged(Click event, double dx, double dy) {
        if (this.dragging != null) {
            this.dragging.apply((float)event.comp_4798());
            return true;
        }
        return super.mouseDragged(event, dx, dy);
    }

    public boolean keyPressed(KeyInput event) {
        if (event.comp_4795() == 256) {
            this.close();
            return true;
        }
        return super.keyPressed(event);
    }

    public void close() {
        this.closing = true;
    }

    public boolean shouldPause() {
        return false;
    }

    private void rect(Bounds b, int c, float r) {
        Render2D.rect(b.x, b.y, b.w, b.h, r, c);
    }

    private static void text(String s, float x, float y, float size, int color) {
        Render2D.text(FontType.BOLD, s, x, y, size, color);
    }

    private static void center(String s, Bounds b, float size, int color) {
        AiLabScreen.text(s, b.x + (b.w - AiLabScreen.textW(s, size)) * 0.5f, b.y + b.h * 0.5f - size * 0.35f, size, color);
    }

    private static float textW(String s, float size) {
        return Render2D.textWidth(FontType.BOLD, s, size);
    }

    private static String fmt1(float f) {
        return String.format(Locale.ROOT, "%.1f", Float.valueOf(f));
    }

    private static float measure(float f, float g, float h) {
        return ScaledLabPanel.clamp(f, g, h);
    }

    private static int rgba(int r, int g, int b, int a) {
        return ColorUtil.rgba(r, g, b, a);
    }

    private static final class Bounds {
        static final Bounds ZERO = new Bounds(0.0f, 0.0f, 0.0f, 0.0f);
        final float x;
        final float y;
        final float w;
        final float h;

        Bounds(float x, float y, float w, float h) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }

        boolean contains(float mx, float my) {
            return mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + this.h;
        }
    }

    @FunctionalInterface
    private static interface FloatSupplier {
        public float get();
    }

    @FunctionalInterface
    private static interface FloatConsumer {
        public void set(float var1);
    }

    private record BoundsAction(Bounds bounds, Runnable action) {
    }

    private static final class Slider {
        final float min;
        final float max;
        final FloatSupplier get;
        final FloatConsumer set;
        final Bounds bounds;

        Slider(float min, float max, FloatSupplier get, FloatConsumer set, Bounds bounds) {
            this.min = min;
            this.max = max;
            this.get = get;
            this.set = set;
            this.bounds = bounds;
        }

        void apply(float mx) {
            float t = AiLabScreen.measure((mx - this.bounds.x) / Math.max(1.0f, this.bounds.w), 0.0f, 1.0f);
            this.set.set(AiLabScreen.measure((float)Math.round((this.min + t * (this.max - this.min)) * 100.0f) / 100.0f, this.min, this.max));
        }
    }
}

