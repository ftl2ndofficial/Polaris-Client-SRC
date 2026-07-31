package polaris.screens.rotationbuilder;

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
import polaris.api.module.impl.combat.aura.custom.RotationPresetEditorState;
import polaris.api.module.impl.combat.aura.custom.RotationPresetManager;
import polaris.api.module.impl.combat.aura.custom.RotationPresetStore;
import polaris.screens.lab.ScaledLabPanel;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.string.chat.ChatMessage;

public final class RotationBuilderScreen
extends Screen {
    private static final float DW = 620.0f;
    private static final float DH = 380.0f;
    private static final String[] ENGINES = RotationPresetManager.FUNTIME;
    private final ScaledLabPanel lab = new ScaledLabPanel();
    private final RotationPresetManager pm = RotationPresetManager.resolve();
    private final RotationPresetStore store = RotationPresetStore.getINSTANCE();
    private final List<Slider> sliders = new ArrayList<Slider>();
    private final List<Btn> buttons = new ArrayList<Btn>();
    private final List<Cycle> cycles = new ArrayList<Cycle>();
    private Bounds closeBtn = Bounds.ZERO;
    private Bounds preview = Bounds.ZERO;
    private float modelOx;
    private float modelOy;
    private float modelW;
    private float modelH;
    private Slider dragging;
    private int dragPoint = -1;
    private int selectedPoint = -1;
    private boolean closing;
    private float openAnim;
    private int page;
    private long lastPointCycle;
    private int previewIdx;
    private float crossX;
    private float crossY;
    private float contentScroll;

    public RotationBuilderScreen() {
        super((Text)Text.literal((String)"Rotation Builder"));
    }

    public void render(DrawContext g, int mouseX, int mouseY, float delta) {
        String eng;
        float cw;
        this.openAnim = MathHelper.clamp((float)(this.openAnim + (this.closing ? -0.12f : 0.16f)), (float)0.0f, (float)1.0f);
        if (this.closing && this.openAnim <= 0.02f) {
            RotationPresetManager.invoke10();
            MinecraftClient.getInstance().setScreen(null);
            return;
        }
        Render2D.beginFrame(g);
        this.lab.begin(620.0f, 380.0f, mouseX, mouseY);
        this.lab.drawShell(this.openAnim);
        this.sliders.clear();
        this.buttons.clear();
        this.cycles.clear();
        float s = this.lab.s;
        int text = this.lab.text(Math.round(246.0f * this.openAnim));
        int muted = RotationBuilderScreen.rgba(150, 156, 168, Math.round(210.0f * this.openAnim));
        int accent = this.lab.accent(Math.round(220.0f * this.openAnim));
        RotationBuilderScreen.text("Rotation Builder", this.lab.px(14.0f), this.lab.py(16.0f), 13.0f * s, text);
        RotationBuilderScreen.text("Engine " + this.pm.funtime2 + "  \u00b7  " + this.pm.items.size() + "/12", this.lab.px(14.0f), this.lab.py(30.0f), 8.0f * s, muted);
        this.closeBtn = new Bounds(this.lab.px(592.0f), this.lab.py(10.0f), this.lab.u(18.0f), this.lab.u(18.0f));
        this.rect(this.closeBtn, this.closeBtn.contains(this.lab.mouseX, this.lab.mouseY) ? RotationBuilderScreen.rgba(230, 70, 80, 230) : RotationBuilderScreen.rgba(255, 255, 255, 18), 5.0f * s);
        RotationBuilderScreen.center("x", this.closeBtn, 9.0f * s, text);
        float chipX = this.lab.px(14.0f);
        float chipY = this.lab.py(48.0f);
        float chipH = this.lab.u(15.0f);
        float maxX = this.lab.x + this.lab.w - this.lab.u(14.0f);
        String[] stringArray = ENGINES;
        int n = stringArray.length;
        for (int i = 0; i < n && !(chipX + (cw = RotationBuilderScreen.textW(eng = stringArray[i], 8.0f * s) + this.lab.u(10.0f)) > maxX); ++i) {
            boolean on;
            Bounds b = new Bounds(chipX, chipY, cw, chipH);
            boolean bl = on = eng.equals(this.pm.funtime2) || eng.equals(this.pm.funtime3);
            this.rect(b, on ? accent : RotationBuilderScreen.rgba(255, 255, 255, b.contains(this.lab.mouseX, this.lab.mouseY) ? 28 : 12), 4.0f * s);
            RotationBuilderScreen.center(eng, b, 8.0f * s, text);
            this.buttons.add(new Btn(b, () -> {
                this.pm.invoke5(eng);
                RotationPresetManager.invoke10();
            }));
            chipX += cw + this.lab.u(4.0f);
        }
        float bodyTop = this.lab.py(70.0f);
        float bodyH = this.lab.h - this.lab.u(70.0f) - this.lab.u(36.0f);
        float leftW = this.lab.u(170.0f);
        this.preview = new Bounds(this.lab.px(12.0f), bodyTop, leftW, bodyH);
        this.rect(this.preview, RotationBuilderScreen.rgba(255, 255, 255, 10), 8.0f * s);
        this.outline(this.preview, RotationBuilderScreen.rgba(255, 255, 255, 18), 8.0f * s);
        RotationBuilderScreen.text("\u041b\u041a\u041c \u0442\u043e\u0447\u043a\u0430 \u00b7 \u041f\u041a\u041c \u0443\u0434\u0430\u043b\u0438\u0442\u044c", this.preview.x + this.lab.u(8.0f), this.preview.y + this.lab.u(8.0f), 7.0f * s, muted);
        this.modelH = bodyH * 0.7f;
        this.modelW = this.modelH * 0.42f;
        this.modelOx = this.preview.x + this.preview.w * 0.5f;
        this.modelOy = this.preview.y + this.preview.h - this.lab.u(20.0f);
        RotationPresetEditorState.drawModel(this.modelOx, this.modelOy, this.modelW, this.modelH, this.openAnim);
        this.updateCross(delta);
        this.drawPoints(accent);
        this.rect(new Bounds(this.crossX - 5.0f, this.crossY - 0.6f, 10.0f, 1.2f), RotationBuilderScreen.rgba(255, 90, 110, 220), 0.0f);
        this.rect(new Bounds(this.crossX - 0.6f, this.crossY - 5.0f, 1.2f, 10.0f), RotationBuilderScreen.rgba(255, 90, 110, 220), 0.0f);
        this.action(new Bounds(this.preview.x + this.lab.u(8.0f), this.preview.y + this.preview.h - this.lab.u(20.0f), this.lab.u(66.0f), this.lab.u(14.0f)), "\u041e\u0447\u0438\u0441\u0442\u0438\u0442\u044c", true, this.pm::invoke3);
        float rx = this.preview.x + this.preview.w + this.lab.u(10.0f);
        float rw = this.lab.x + this.lab.w - this.lab.u(12.0f) - rx;
        String[] tabs = new String[]{"\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u0438", "\u0421\u043c\u0435\u0449\u0435\u043d\u0438\u044f", "\u041f\u0440\u0435\u0441\u0435\u0442\u044b"};
        float tw = (rw - this.lab.u(8.0f)) / 3.0f;
        int i = 0;
        while (i < 3) {
            boolean on;
            Bounds b = new Bounds(rx + (float)i * (tw + this.lab.u(4.0f)), bodyTop, tw, this.lab.u(17.0f));
            boolean bl = on = this.page == i;
            this.rect(b, on ? accent : RotationBuilderScreen.rgba(255, 255, 255, b.contains(this.lab.mouseX, this.lab.mouseY) ? 26 : 12), 5.0f * s);
            RotationBuilderScreen.center(tabs[i], b, 8.0f * s, text);
            int idx = i++;
            this.buttons.add(new Btn(b, () -> {
                this.page = idx;
                this.contentScroll = 0.0f;
            }));
        }
        float sy = bodyTop + this.lab.u(22.0f);
        float sh = bodyH - this.lab.u(22.0f);
        if (this.page == 0) {
            this.drawSpeed(rx, sy, rw, sh, s);
        } else if (this.page == 1) {
            this.drawOffset(rx, sy, rw, sh, s);
        } else {
            this.drawPresets(rx, sy, rw, sh, s);
        }
        float by = this.lab.y + this.lab.h - this.lab.u(26.0f);
        this.action(new Bounds(this.lab.px(12.0f), by, this.lab.u(70.0f), this.lab.u(16.0f)), "\u0421\u0431\u0440\u043e\u0441", true, this.pm::invoke7);
        this.action(new Bounds(this.lab.px(88.0f), by, this.lab.u(78.0f), this.lab.u(16.0f)), "\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c", false, () -> {
            RotationPresetManager.invoke10();
            ChatMessage.brandmessage("Custom rotation \u0441\u043e\u0445\u0440\u0430\u043d\u0451\u043d.");
        });
        this.action(new Bounds(this.lab.px(172.0f), by, this.lab.u(84.0f), this.lab.u(16.0f)), "\u041a\u043e\u043f\u0438\u0440\u043e\u0432\u0430\u0442\u044c", false, () -> {
            MinecraftClient.getInstance().keyboard.setClipboard(this.pm.resolve4());
            ChatMessage.brandmessage("\u041a\u043e\u0434 \u0441\u043a\u043e\u043f\u0438\u0440\u043e\u0432\u0430\u043d.");
        });
        this.action(new Bounds(this.lab.px(262.0f), by, this.lab.u(78.0f), this.lab.u(16.0f)), "\u0412\u0441\u0442\u0430\u0432\u0438\u0442\u044c", false, () -> {
            boolean ok = RotationPresetManager.check3(MinecraftClient.getInstance().keyboard.getClipboard());
            ChatMessage.brandmessage(ok ? "\u041f\u0440\u0435\u0441\u0435\u0442 \u0438\u043c\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u043d." : "\u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 \u043a\u043e\u0434.");
        });
        Render2D.flush();
        super.render(g, mouseX, mouseY, delta);
    }

    private void drawSpeed(float x, float y, float w, float h, float s) {
        float col = (w - this.lab.u(8.0f)) * 0.5f;
        float gap = this.lab.u(26.0f);
        float sy = y;
        this.slider(x, sy, col, "Yaw \u043c\u0438\u043d", 0.0f, 180.0f, true, () -> this.pm.floatValue, v -> {
            this.pm.floatValue = v;
        });
        this.slider(x, sy += gap, col, "Yaw \u043c\u0430\u043a\u0441", 0.0f, 180.0f, true, () -> this.pm.floatValue2, v -> {
            this.pm.floatValue2 = v;
        });
        this.slider(x, sy += gap, col, "Pitch \u043c\u0438\u043d", 0.0f, 120.0f, true, () -> this.pm.floatValue3, v -> {
            this.pm.floatValue3 = v;
        });
        this.slider(x, sy += gap, col, "Pitch \u043c\u0430\u043a\u0441", 0.0f, 120.0f, true, () -> this.pm.floatValue4, v -> {
            this.pm.floatValue4 = v;
        });
        this.slider(x, sy += gap, col, "\u0423\u0434\u0430\u0440 Yaw", 0.0f, 240.0f, true, () -> this.pm.floatValue5, v -> {
            this.pm.floatValue5 = v;
        });
        this.slider(x, sy += gap, col, "\u0423\u0434\u0430\u0440 Pitch", 0.0f, 240.0f, true, () -> this.pm.floatValue6, v -> {
            this.pm.floatValue6 = v;
        });
        sy += gap;
        if (sy < y + h - gap) {
            this.slider(x, sy, col, "\u0420\u0430\u043d\u0434\u043e\u043c Y", 0.0f, 20.0f, false, () -> this.pm.floatValue7, v -> {
                this.pm.floatValue7 = v;
            });
            sy += gap;
        }
        if (sy < y + h - gap) {
            this.slider(x, sy, col, "\u0420\u0430\u043d\u0434\u043e\u043c P", 0.0f, 20.0f, false, () -> this.pm.floatValue8, v -> {
                this.pm.floatValue8 = v;
            });
        }
        float rx = x + col + this.lab.u(8.0f);
        float ry = y;
        this.slider(rx, ry, col, "\u041e\u0441\u0446. X", 0.0f, 1.0f, false, () -> this.pm.floatValue9, v -> {
            this.pm.floatValue9 = v;
        });
        this.slider(rx, ry += gap, col, "\u041e\u0441\u0446. Y", 0.0f, 1.0f, false, () -> this.pm.floatValue10, v -> {
            this.pm.floatValue10 = v;
        });
        this.slider(rx, ry += gap, col, "\u0427\u0430\u0441\u0442\u043e\u0442\u0430", 0.2f, 3.0f, false, () -> this.pm.floatValue11, v -> {
            this.pm.floatValue11 = v;
        });
        this.slider(rx, ry += gap, col, "\u0411\u043e\u043a. \u0442\u043e\u0447\u043a\u0430", 0.0f, 0.6f, false, () -> this.pm.floatValue12, v -> {
            this.pm.floatValue12 = v;
        });
        this.slider(rx, ry += gap, col, "\u0412\u043e\u0437\u0432\u0440\u0430\u0442", 5.0f, 120.0f, true, () -> this.pm.floatValue13, v -> {
            this.pm.floatValue13 = v;
        });
        this.slider(rx, ry += gap, col, "\u0421\u043c\u0435\u043d\u0430 \u0442\u0447\u043a", 0.1f, 3.0f, false, () -> this.pm.floatValue14, v -> {
            this.pm.floatValue14 = v;
        });
        ry += gap;
        if (ry < y + h - this.lab.u(20.0f)) {
            this.cycle(rx, ry, col, "\u0426\u0438\u043a\u043b", RotationPresetManager.CYCLE, () -> this.pm.cycle, v -> {
                this.pm.cycle = v;
            });
            ry += this.lab.u(20.0f);
        }
        if (ry < y + h - this.lab.u(18.0f)) {
            this.toggle(rx, ry, col, "\u0413\u043e\u043b\u043e\u0432\u0430", () -> this.pm.flag, v -> {
                this.pm.flag = v;
            });
        }
    }

    private void drawOffset(float x, float y, float w, float h, float s) {
        float col = (w - this.lab.u(8.0f)) * 0.5f;
        float gap = this.lab.u(26.0f);
        float sy = y;
        this.slider(x, sy, col, "\u0421\u043c\u0435\u0449. Yaw", -30.0f, 30.0f, true, () -> this.pm.floatValue15, v -> {
            this.pm.floatValue15 = v;
        });
        this.slider(x, sy += gap, col, "\u0421\u043c\u0435\u0449. Pitch", -30.0f, 30.0f, true, () -> this.pm.floatValue16, v -> {
            this.pm.floatValue16 = v;
        });
        this.slider(x, sy += gap, col, "Pitch min", -90.0f, 0.0f, true, () -> this.pm.floatValue17, v -> {
            this.pm.floatValue17 = v;
        });
        this.slider(x, sy += gap, col, "Pitch max", 0.0f, 90.0f, true, () -> this.pm.floatValue18, v -> {
            this.pm.floatValue18 = v;
        });
        this.slider(x, sy += gap, col, "\u0423\u043f\u0440\u0435\u0436\u0434\u0435\u043d\u0438\u0435", 0.0f, 0.6f, false, () -> this.pm.floatValue19, v -> {
            this.pm.floatValue19 = v;
        });
        float rx = x + col + this.lab.u(8.0f);
        float ry = y;
        this.toggle(rx, ry, col, "\u041e\u0442\u0432\u043e\u0434", () -> this.pm.flag2, v -> {
            this.pm.flag2 = v;
        });
        this.slider(rx, ry += this.lab.u(22.0f), col, "\u0423\u0433\u043e\u043b \u043e\u0442\u0432\u043e\u0434\u0430", 0.0f, 90.0f, true, () -> this.pm.floatValue23, v -> {
            this.pm.floatValue23 = v;
        });
        this.slider(rx, ry += gap, col, "\u0418\u043d\u0442\u0435\u0440\u0432\u0430\u043b", 1.5f, 15.0f, false, () -> this.pm.floatValue24, v -> {
            this.pm.floatValue24 = v;
        });
        this.cycle(rx, ry += gap, col, "Pitch", RotationPresetManager.SMOOTH, () -> this.pm.smooth, v -> {
            this.pm.smooth = v;
        });
        this.cycle(rx, ry += this.lab.u(20.0f), col, "\u0422\u043e\u0447\u043a\u0430", RotationPresetManager.MULTIPOINT, () -> this.pm.multipoint, v -> {
            this.pm.multipoint = v;
        });
    }

    private void drawPresets(float x, float y, float w, float h, float s) {
        RotationBuilderScreen.text("\u0421\u043e\u0445\u0440\u0430\u043d\u0451\u043d\u043d\u044b\u0435 \u043f\u0440\u0435\u0441\u0435\u0442\u044b", x, y, 9.0f * s, RotationBuilderScreen.rgba(200, 208, 222, 230));
        this.action(new Bounds(x, y + this.lab.u(14.0f), this.lab.u(96.0f), this.lab.u(15.0f)), "\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c", false, () -> {
            RotationPresetStore.RotationPresetStoreTimedEntry e = this.store.resolve2("preset", this.pm);
            ChatMessage.brandmessage((String)(e != null ? "\u0421\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u043e: " + e.name() : "\u041e\u0448\u0438\u0431\u043a\u0430."));
        });
        float py = y + this.lab.u(34.0f);
        float rowH = this.lab.u(18.0f);
        for (RotationPresetStore.RotationPresetStoreTimedEntry e : this.store.resolve()) {
            if (py + rowH > y + h) break;
            Bounds row = new Bounds(x, py, w, rowH);
            this.rect(row, RotationBuilderScreen.rgba(255, 255, 255, 12), 4.0f * s);
            RotationBuilderScreen.text(e.name(), row.x + this.lab.u(6.0f), row.y + this.lab.u(5.0f), 8.0f * s, RotationBuilderScreen.rgba(220, 226, 236, 230));
            this.action(new Bounds(row.x + row.w - this.lab.u(96.0f), row.y + this.lab.u(2.0f), this.lab.u(44.0f), this.lab.u(14.0f)), "Load", false, () -> ChatMessage.brandmessage(this.store.check(e.id()) ? "\u0417\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u043e" : "\u041e\u0448\u0438\u0431\u043a\u0430"));
            this.action(new Bounds(row.x + row.w - this.lab.u(48.0f), row.y + this.lab.u(2.0f), this.lab.u(40.0f), this.lab.u(14.0f)), "Del", true, () -> this.store.check2(e.id()));
            py += rowH + this.lab.u(4.0f);
        }
    }

    private void updateCross(float delta) {
        float ty;
        float tx;
        long now = System.currentTimeMillis();
        if (this.pm.items != null && !this.pm.items.isEmpty()) {
            if (now >= this.lastPointCycle) {
                this.previewIdx = "Random".equals(this.pm.cycle) ? (int)(Math.random() * (double)this.pm.items.size()) : (this.previewIdx + 1) % this.pm.items.size();
                this.lastPointCycle = now + (long)(this.pm.floatValue14 * 1000.0f / Math.max(0.1f, this.pm.floatValue22));
            }
            RotationPresetManager.RotationPresetManagerState st = this.pm.items.get(MathHelper.clamp((int)this.previewIdx, (int)0, (int)(this.pm.items.size() - 1)));
            tx = this.modelOx + st.floatValue * this.modelW;
            ty = this.modelOy - st.floatValue2 * this.modelH;
        } else {
            float[] p = RotationPresetEditorState.toScreen(this.modelOx, this.modelOy, this.modelW, this.modelH, 0.0f, 0.5625f);
            tx = p[0];
            ty = p[1];
        }
        float k = MathHelper.clamp((float)(delta * 12.0f), (float)0.05f, (float)1.0f);
        if (this.crossX == 0.0f && this.crossY == 0.0f) {
            this.crossX = tx;
            this.crossY = ty;
        } else {
            this.crossX += (tx - this.crossX) * k;
            this.crossY += (ty - this.crossY) * k;
        }
    }

    private void drawPoints(int accent) {
        if (this.pm.items == null) {
            return;
        }
        for (int i = 0; i < this.pm.items.size(); ++i) {
            RotationPresetManager.RotationPresetManagerState st = this.pm.items.get(i);
            float x = this.modelOx + st.floatValue * this.modelW;
            float y = this.modelOy - st.floatValue2 * this.modelH;
            float r = (i == this.selectedPoint ? 5.0f : 3.5f) * this.lab.s;
            if (i == this.selectedPoint) {
                Render2D.rect(x - r - 2.0f, y - r - 2.0f, (r + 2.0f) * 2.0f, (r + 2.0f) * 2.0f, 5.0f, RotationBuilderScreen.rgba(95, 210, 255, 70));
            }
            Render2D.rect(x - r, y - r, r * 2.0f, r * 2.0f, 5.0f, accent);
        }
    }

    private void slider(float x, float y, float w, String label, float min, float max, boolean whole, FGet get, FSet set) {
        float val = get.get();
        float fs = 8.0f * this.lab.s;
        RotationBuilderScreen.text(label + " " + String.format(Locale.ROOT, whole ? "%.0f" : "%.2f", Float.valueOf(val)), x, y, fs, RotationBuilderScreen.rgba(190, 198, 214, 220));
        float ty = y + this.lab.u(11.0f);
        float th = Math.max(3.0f, this.lab.u(4.0f));
        Render2D.rect(x, ty, w, th, th * 0.5f, RotationBuilderScreen.rgba(255, 255, 255, 28));
        float t = RotationBuilderScreen.clamp((val - min) / (max - min), 0.0f, 1.0f);
        Render2D.rect(x, ty, w * t, th, th * 0.5f, this.lab.accent(230));
        Render2D.rect(x + w * t - this.lab.u(3.0f), ty - this.lab.u(2.0f), this.lab.u(6.0f), this.lab.u(8.0f), 3.0f * this.lab.s, RotationBuilderScreen.rgba(235, 242, 255, 245));
        this.sliders.add(new Slider(min, max, whole, get, set, new Bounds(x, ty - this.lab.u(8.0f), w, this.lab.u(20.0f))));
    }

    private void cycle(float x, float y, float w, String label, String[] options, SGet get, SSet set) {
        RotationBuilderScreen.text(label, x, y + this.lab.u(2.0f), 8.0f * this.lab.s, RotationBuilderScreen.rgba(190, 198, 214, 220));
        Bounds b = new Bounds(x + w - this.lab.u(90.0f), y, this.lab.u(90.0f), this.lab.u(15.0f));
        this.rect(b, RotationBuilderScreen.rgba(255, 255, 255, b.contains(this.lab.mouseX, this.lab.mouseY) ? 28 : 14), 4.0f * this.lab.s);
        RotationBuilderScreen.center(get.get(), b, 8.0f * this.lab.s, RotationBuilderScreen.rgba(235, 240, 250, 235));
        this.cycles.add(new Cycle(b, options, get, set));
    }

    private void toggle(float x, float y, float w, String label, BGet get, BSet set) {
        RotationBuilderScreen.text(label, x, y + this.lab.u(2.0f), 8.0f * this.lab.s, RotationBuilderScreen.rgba(190, 198, 214, 220));
        Bounds b = new Bounds(x + w - this.lab.u(52.0f), y, this.lab.u(52.0f), this.lab.u(15.0f));
        boolean on = get.get();
        this.rect(b, on ? this.lab.accent(210) : RotationBuilderScreen.rgba(255, 255, 255, 14), 4.0f * this.lab.s);
        RotationBuilderScreen.center(on ? "ON" : "OFF", b, 8.0f * this.lab.s, RotationBuilderScreen.rgba(235, 240, 250, 235));
        this.buttons.add(new Btn(b, () -> {
            set.set(!get.get());
            RotationPresetManager.invoke10();
        }));
    }

    private void action(Bounds b, String label, boolean danger, Runnable action) {
        boolean hov = b.contains(this.lab.mouseX, this.lab.mouseY);
        int c = danger ? (hov ? RotationBuilderScreen.rgba(230, 78, 90, 220) : RotationBuilderScreen.rgba(140, 48, 56, 160)) : (hov ? this.lab.accent(200) : RotationBuilderScreen.rgba(255, 255, 255, 16));
        this.rect(b, c, 4.0f * this.lab.s);
        RotationBuilderScreen.center(label, b, 8.0f * this.lab.s, RotationBuilderScreen.rgba(238, 242, 250, 240));
        this.buttons.add(new Btn(b, () -> {
            action.run();
            RotationPresetManager.invoke10();
        }));
    }

    private int hitPoint(float x, float y) {
        if (this.pm.items == null) {
            return -1;
        }
        for (int i = this.pm.items.size() - 1; i >= 0; --i) {
            RotationPresetManager.RotationPresetManagerState st = this.pm.items.get(i);
            float px = this.modelOx + st.floatValue * this.modelW;
            float py = this.modelOy - st.floatValue2 * this.modelH;
            if (!(Math.hypot(x - px, y - py) <= 8.0 * (double)this.lab.s)) continue;
            return i;
        }
        return -1;
    }

    private boolean hitModel(float x, float y) {
        if (this.modelW <= 1.0f) {
            return false;
        }
        return RotationPresetEditorState.hitModel((x - this.modelOx) / this.modelW, (this.modelOy - y) / this.modelH);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        float x = (float)event.comp_4798();
        float y = (float)event.comp_4799();
        int btn = event.button();
        if (this.closeBtn.contains(x, y)) {
            this.close();
            return true;
        }
        if (this.preview.contains(x, y)) {
            int hit = this.hitPoint(x, y);
            if (btn == 1) {
                if (hit >= 0) {
                    this.pm.invoke4(this.pm.items.get(hit));
                    this.selectedPoint = -1;
                    RotationPresetManager.invoke10();
                }
                return true;
            }
            if (btn == 0) {
                if (hit >= 0) {
                    this.selectedPoint = hit;
                    this.dragPoint = hit;
                    return true;
                }
                if (this.hitModel(x, y) && this.pm.items.size() < 12) {
                    this.pm.invoke2(RotationBuilderScreen.clamp((x - this.modelOx) / this.modelW, -0.5f, 0.5f), RotationBuilderScreen.clamp((this.modelOy - y) / this.modelH, 0.0f, 1.0f));
                    this.selectedPoint = this.pm.items.size() - 1;
                    RotationPresetManager.invoke10();
                    return true;
                }
            }
        }
        for (Slider s : this.sliders) {
            if (!s.bounds.contains(x, y)) continue;
            this.dragging = s;
            s.apply(x);
            return true;
        }
        for (Cycle c : this.cycles) {
            if (!c.bounds.contains(x, y)) continue;
            c.next();
            RotationPresetManager.invoke10();
            return true;
        }
        for (Btn b : this.buttons) {
            if (!b.bounds.contains(x, y)) continue;
            b.action.run();
            return true;
        }
        return super.mouseClicked(event, doubled);
    }

    public boolean mouseReleased(Click event) {
        if (this.dragging != null) {
            RotationPresetManager.invoke10();
            this.dragging = null;
        }
        if (this.dragPoint >= 0) {
            RotationPresetManager.invoke10();
            this.dragPoint = -1;
        }
        return super.mouseReleased(event);
    }

    public boolean mouseDragged(Click event, double dx, double dy) {
        float x = (float)event.comp_4798();
        float y = (float)event.comp_4799();
        if (this.dragging != null) {
            this.dragging.apply(x);
            return true;
        }
        if (this.dragPoint >= 0 && this.dragPoint < this.pm.items.size()) {
            RotationPresetManager.RotationPresetManagerState st = this.pm.items.get(this.dragPoint);
            st.floatValue = RotationBuilderScreen.clamp((x - this.modelOx) / this.modelW, -0.5f, 0.5f);
            st.floatValue2 = RotationBuilderScreen.clamp((this.modelOy - y) / this.modelH, 0.0f, 1.0f);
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

    private void outline(Bounds b, int c, float r) {
        Render2D.outline(b.x, b.y, b.w, b.h, r, Math.max(1.0f, this.lab.s), c);
    }

    private static void text(String s, float x, float y, float size, int color) {
        Render2D.text(FontType.BOLD, s, x, y, size, color);
    }

    private static void center(String s, Bounds b, float size, int color) {
        RotationBuilderScreen.text(s, b.x + (b.w - RotationBuilderScreen.textW(s, size)) * 0.5f, b.y + b.h * 0.5f - size * 0.35f, size, color);
    }

    private static float textW(String s, float size) {
        return Render2D.textWidth(FontType.BOLD, s, size);
    }

    private static float clamp(float f, float a, float b) {
        return ScaledLabPanel.clamp(f, a, b);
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

    private record Btn(Bounds bounds, Runnable action) {
    }

    @FunctionalInterface
    private static interface FGet {
        public float get();
    }

    @FunctionalInterface
    private static interface FSet {
        public void set(float var1);
    }

    @FunctionalInterface
    private static interface SGet {
        public String get();
    }

    @FunctionalInterface
    private static interface SSet {
        public void set(String var1);
    }

    @FunctionalInterface
    private static interface BGet {
        public boolean get();
    }

    @FunctionalInterface
    private static interface BSet {
        public void set(boolean var1);
    }

    private static final class Slider {
        final float min;
        final float max;
        final boolean whole;
        final FGet get;
        final FSet set;
        final Bounds bounds;

        Slider(float min, float max, boolean whole, FGet get, FSet set, Bounds bounds) {
            this.min = min;
            this.max = max;
            this.whole = whole;
            this.get = get;
            this.set = set;
            this.bounds = bounds;
        }

        void apply(float mx) {
            float t = RotationBuilderScreen.clamp((mx - this.bounds.x) / Math.max(1.0f, this.bounds.w), 0.0f, 1.0f);
            float v = this.min + t * (this.max - this.min);
            v = this.whole ? (float)Math.round(v) : (float)Math.round(v * 100.0f) / 100.0f;
            this.set.set(RotationBuilderScreen.clamp(v, this.min, this.max));
        }
    }

    private static final class Cycle {
        final Bounds bounds;
        final String[] options;
        final SGet get;
        final SSet set;

        Cycle(Bounds bounds, String[] options, SGet get, SSet set) {
            this.bounds = bounds;
            this.options = options;
            this.get = get;
            this.set = set;
        }

        void next() {
            int i = 0;
            for (int n = 0; n < this.options.length; ++n) {
                if (!this.options[n].equals(this.get.get())) continue;
                i = n;
                break;
            }
            this.set.set(this.options[(i + 1) % this.options.length]);
        }
    }
}

