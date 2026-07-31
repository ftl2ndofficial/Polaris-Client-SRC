package polaris.screens.csgui;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import polaris.api.config.ConfigManager;
import polaris.manager.Manager;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.elements.TextInputField;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsConfigPanel {
    private static final FontType FONT = FontType.INTER_SEMI;
    private static final FontType FONT_BOLD = FontType.INTER_BOLD;
    private static final float CARD_H_BASE = 40.0f;
    private static final float CARD_R_BASE = 8.0f;
    private static final float GAP_BASE = 4.0f;
    private static final float ICON_BOX_BASE = 24.0f;
    private final TextInputField nameInput;
    private float s = 1.0f;
    private float scroll;
    private float targetScroll;
    private float viewX;
    private float viewY;
    private float viewW;
    private float viewH;
    private final List<Row> rows = new ArrayList<Row>();
    private float createX;
    private float createY;
    private float createW;
    private float createH;
    private float fieldX;
    private float fieldY;
    private float fieldW;
    private float fieldH;
    private String status = "";
    private long statusUntil = 0L;
    private boolean statusOk = true;
    private String selectedName = "";
    private float saveRectX;
    private float saveRectY;
    private float saveRectW;
    private float saveRectH;

    private float u(float v) {
        return v * this.s;
    }

    private float cardH() {
        return this.u(40.0f);
    }

    private float cardR() {
        return this.u(8.0f);
    }

    private float gap() {
        return this.u(4.0f);
    }

    private float iconBox() {
        return this.u(24.0f);
    }

    public CsConfigPanel(TextInputField nameInput) {
        this.nameInput = nameInput;
        nameInput.setTextSize(9.0f);
    }

    public void reset() {
        this.targetScroll = 0.0f;
        this.scroll = 0.0f;
        this.status = "";
    }

    public float getScroll() {
        return this.targetScroll;
    }

    public void setScroll(float value) {
        this.scroll = this.targetScroll = Math.max(0.0f, value);
    }

    public boolean mouseScrolled(double amount) {
        this.targetScroll = Math.max(0.0f, this.targetScroll - (float)amount * this.u(28.0f));
        return true;
    }

    private ConfigManager cm() {
        try {
            Manager m = Manager.getInstance();
            return m != null ? m.getConfigManager() : null;
        }
        catch (Throwable t) {
            return null;
        }
    }

    private void setStatus(String msg, boolean ok) {
        this.status = msg;
        this.statusOk = ok;
        this.statusUntil = System.currentTimeMillis() + 2200L;
    }

    private String formatDate(String presetName) {
        try {
            Path p = ConfigManager.userConfigDirectory().resolve(presetName + ".polaris");
            if (!Files.exists(p, new LinkOption[0])) {
                return "\u2014";
            }
            FileTime ft = Files.getLastModifiedTime(p, new LinkOption[0]);
            return new SimpleDateFormat("dd.MM.yyyy").format(new Date(ft.toMillis()));
        }
        catch (Exception e) {
            return "\u2014";
        }
    }

    public void render(float x, float y, float w, float h, float alpha, float scale, int accent, int mx, int my) {
        this.s = Math.max(0.5f, Math.min(2.0f, scale));
        this.viewX = x;
        this.viewY = y;
        this.viewW = w;
        this.viewH = h;
        int a = Math.round(255.0f * alpha);
        int text = ColorUtil.rgba(210, 214, 222, a);
        int dim = ColorUtil.rgba(120, 124, 136, a);
        int outline = ColorUtil.rgba(255, 255, 255, Math.round(14.0f * alpha));
        ConfigManager mgr = this.cm();
        List<Object> names = mgr != null ? mgr.listUserConfigs() : List.of();
        float headerH = 56.0f;
        float hx = x;
        float hy = y;
        float badgeIcon = 10.0f;
        CsMenuAssets.icon("cataclysm:icons/menu/new/folder_fill.png", hx + 3.0f, hy + 1.0f, badgeIcon, ColorUtil.withAlpha(accent, Math.round(220.0f * alpha)));
        Render2D.text(FONT, "\u041a\u043e\u043d\u0444\u0438\u0433\u0438", hx + 3.0f + badgeIcon + 4.0f, hy + 2.0f, 9.0f, text);
        Render2D.text(FONT, "\u0414\u043e\u0441\u0442\u0443\u043f\u043d\u044b\u0435 \u043a\u043e\u043d\u0444\u0438\u0433\u0438", hx + 3.0f, hy + 14.0f, 9.0f, dim);
        String createLbl = "\u0421\u043e\u0437\u0434\u0430\u0442\u044c";
        float createIcon = 9.0f;
        float createTextW = Render2D.textWidth(FONT, createLbl, 8.0f);
        this.createW = 7.0f + createIcon + 4.0f + createTextW + 7.0f;
        this.createH = 16.0f;
        this.createX = x + w - this.createW;
        this.createY = hy + 11.0f;
        boolean createHov = CsConfigPanel.hit(mx, my, this.createX, this.createY, this.createW, this.createH);
        CsConfigPanel.drawPill(this.createX, this.createY, this.createW, this.createH, alpha, createHov, accent);
        CsMenuAssets.icon("cataclysm:icons/menu/new/click.png", this.createX + 6.0f, this.createY + (this.createH - createIcon) * 0.5f, createIcon, ColorUtil.rgba(230, 232, 238, a));
        Render2D.text(FONT, createLbl, this.createX + 6.0f + createIcon + 4.0f, this.createY + (this.createH - 8.0f) * 0.5f, 8.0f, text);
        this.fieldH = 17.0f;
        this.fieldY = hy + 30.0f;
        String saveLbl = "\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c";
        float saveIcon = 9.0f;
        float saveTextW = Render2D.textWidth(FONT, saveLbl, 8.0f);
        float saveW = 7.0f + saveIcon + 4.0f + saveTextW + 7.0f;
        float gap = 5.0f;
        this.fieldX = hx + 3.0f;
        this.fieldW = Math.max(36.0f, w - 6.0f - saveW - gap);
        float saveX = this.fieldX + this.fieldW + gap;
        float saveY = this.fieldY;
        float saveH = this.fieldH;
        boolean fieldFocus = this.nameInput.isFocused();
        Render2D.rect(this.fieldX, this.fieldY, this.fieldW, this.fieldH, 5.0f, ColorUtil.rgba(16, 17, 22, Math.round(230.0f * alpha)));
        Render2D.outline(this.fieldX, this.fieldY, this.fieldW, this.fieldH, 5.0f, 0.9f, fieldFocus ? ColorUtil.withAlpha(accent, Math.round(160.0f * alpha)) : outline);
        this.nameInput.setPosition(this.fieldX, this.fieldY);
        this.nameInput.setSize(this.fieldW, this.fieldH);
        this.nameInput.render(null);
        boolean saveHov = CsConfigPanel.hit(mx, my, saveX, saveY, saveW, saveH);
        CsConfigPanel.drawPill(saveX, saveY, saveW, saveH, alpha, saveHov, accent);
        CsMenuAssets.icon("cataclysm:icons/menu/new/save.png", saveX + 6.0f, saveY + (saveH - saveIcon) * 0.5f, saveIcon, ColorUtil.rgba(235, 236, 242, a));
        Render2D.text(FONT, saveLbl, saveX + 6.0f + saveIcon + 4.0f, saveY + (saveH - 8.0f) * 0.5f, 8.0f, text);
        if (!this.status.isEmpty() && System.currentTimeMillis() < this.statusUntil) {
            int sc = this.statusOk ? ColorUtil.rgba(140, 210, 160, a) : ColorUtil.rgba(220, 130, 130, a);
            Render2D.text(FONT, this.status, hx + 3.0f, hy + headerH - 9.0f, 7.5f, sc);
        }
        float listTop = y + headerH + 3.0f;
        float listH = Math.max(20.0f, h - (listTop - y));
        String count = names.isEmpty() ? "\u041d\u0435\u0442 \u043a\u043e\u043d\u0444\u0438\u0433\u043e\u0432" : names.size() + " " + CsConfigPanel.configsWord(names.size());
        Render2D.text(FONT, count, x + 2.0f, listTop, 8.0f, dim);
        float listY = listTop + 12.0f;
        float listBodyH = Math.max(8.0f, h - (listY - y));
        this.rows.clear();
        if (names.isEmpty()) {
            float ey = listY + listBodyH * 0.3f;
            float box = 28.0f;
            Render2D.rect(x + w * 0.5f - box * 0.5f, ey, box, box, 8.0f, ColorUtil.rgba(18, 19, 24, Math.round(230.0f * alpha)));
            Render2D.outline(x + w * 0.5f - box * 0.5f, ey, box, box, 8.0f, 0.9f, outline);
            CsMenuAssets.iconCentered("cataclysm:icons/menu/new/folder_fill.png", x + w * 0.5f, ey + box * 0.5f, 12.0f, ColorUtil.rgba(140, 144, 155, a));
            String empty = "\u041f\u0443\u0441\u0442\u043e";
            float ew = Render2D.textWidth(FONT_BOLD, empty, 10.0f);
            Render2D.text(FONT_BOLD, empty, x + (w - ew) * 0.5f, ey + box + 8.0f, 10.0f, dim);
            String tip = "\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u043a\u043e\u043d\u0444\u0438\u0433 \u0432\u044b\u0448\u0435";
            float tw = Render2D.textWidth(FONT, tip, 7.5f);
            Render2D.text(FONT, tip, x + (w - tw) * 0.5f, ey + box + 22.0f, 7.5f, ColorUtil.rgba(100, 104, 116, a));
            return;
        }
        float content = (float)names.size() * (this.cardH() + this.gap());
        float maxScroll = Math.max(0.0f, content - listBodyH);
        this.targetScroll = Math.max(0.0f, Math.min(this.targetScroll, maxScroll));
        this.scroll = Math.abs(this.targetScroll - this.scroll) < 0.15f ? this.targetScroll : (this.scroll += (this.targetScroll - this.scroll) * 0.22f);
        Render2D.pushScissor(null, x, listY, w, listBodyH);
        float cy = listY - this.scroll;
        float iconBtn = 12.0f;
        float iconGap = 8.0f;
        for (String string : names) {
            boolean hov;
            Row row = new Row();
            row.name = string;
            row.date = this.formatDate(string);
            row.x = x;
            row.y = cy;
            row.w = w;
            row.h = this.cardH();
            row.iconBtn = iconBtn;
            row.iconBoxX = x + 6.0f;
            row.iconBoxY = cy + (this.cardH() - this.iconBox()) * 0.5f;
            float right = x + w - 8.0f;
            row.delX = right - iconBtn;
            row.saveX = row.delX - iconGap - iconBtn;
            row.loadX = row.saveX - iconGap - iconBtn;
            this.rows.add(row);
            boolean selected = string.equals(this.selectedName);
            boolean bl = hov = CsConfigPanel.hit(mx, my, row.x, row.y, row.w, row.h) && (float)my >= listY && (float)my <= listY + listBodyH;
            if (selected || hov) {
                float alphaBoost = selected ? 0.55f : 0.28f;
                Render2D.rect(row.x, row.y, row.w, row.h, this.cardR(), ColorUtil.rgba(16, 17, 22, Math.round(240.0f * alpha * alphaBoost)));
                Render2D.outline(row.x, row.y, row.w, row.h, this.cardR(), 1.0f, selected ? ColorUtil.withAlpha(accent, Math.round(120.0f * alpha)) : ColorUtil.rgba(255, 255, 255, Math.round(18.0f * alpha)));
            }
            Render2D.rect(row.iconBoxX, row.iconBoxY, this.iconBox(), this.iconBox(), 6.0f, ColorUtil.rgba(22, 24, 30, Math.round(240.0f * alpha)));
            Render2D.outline(row.iconBoxX, row.iconBoxY, this.iconBox(), this.iconBox(), 6.0f, 0.9f, selected ? ColorUtil.withAlpha(accent, Math.round(100.0f * alpha)) : ColorUtil.rgba(255, 255, 255, Math.round(12.0f * alpha)));
            CsMenuAssets.iconCentered("cataclysm:icons/menu/new/folder_fill.png", row.iconBoxX + this.iconBox() * 0.5f, row.iconBoxY + this.iconBox() * 0.5f, 11.0f, selected ? ColorUtil.rgba(255, 210, 90, a) : ColorUtil.rgba(150, 154, 165, a));
            float textX = row.iconBoxX + this.iconBox() + 6.0f;
            float dateY = row.iconBoxY + 1.0f;
            CsMenuAssets.icon("cataclysm:icons/menu/new/calendar.png", textX, dateY, 8.0f, ColorUtil.rgba(100, 104, 116, a));
            Render2D.text(FONT_BOLD, row.date, textX + 11.0f, dateY, 8.0f, ColorUtil.rgba(100, 104, 116, a));
            float nameY = dateY + 11.0f;
            float nameMax = row.loadX - textX - 6.0f;
            String display = CsConfigPanel.clip(string, nameMax, 10.0f);
            Render2D.text(FONT_BOLD, display, textX, nameY, 10.0f, text);
            float by = row.iconBoxY + (this.iconBox() - iconBtn) * 0.5f;
            CsConfigPanel.drawIconBtn("cataclysm:icons/menu/new/display.png", row.loadX, by, iconBtn, hov && CsConfigPanel.hit(mx, my, row.loadX, by, iconBtn, iconBtn), accent, a, alpha);
            CsConfigPanel.drawIconBtn("cataclysm:icons/menu/new/save.png", row.saveX, by, iconBtn, hov && CsConfigPanel.hit(mx, my, row.saveX, by, iconBtn, iconBtn), accent, a, alpha);
            CsConfigPanel.drawIconBtn("cataclysm:icons/menu/new/trash.png", row.delX, by, iconBtn, hov && CsConfigPanel.hit(mx, my, row.delX, by, iconBtn, iconBtn), -3909030, a, alpha);
            cy += this.cardH() + this.gap();
        }
        Render2D.popScissor(null);
        if (maxScroll > 0.5f) {
            float thumbH = Math.max(24.0f, listBodyH * (listBodyH / (listBodyH + maxScroll)));
            float f = Math.max(1.0f, listBodyH - thumbH);
            float thumbY = listY + this.scroll / maxScroll * f;
            float tw = 3.0f;
            float tx = x + w + 5.0f;
            Render2D.rect(tx, listY, tw, listBodyH, tw * 0.5f, ColorUtil.rgba(255, 255, 255, Math.round(10.0f * alpha)));
            Render2D.rect(tx, thumbY, tw, thumbH, tw * 0.5f, ColorUtil.rgba(255, 255, 255, Math.round(42.0f * alpha)));
        }
        this.saveRectX = saveX;
        this.saveRectY = saveY;
        this.saveRectW = saveW;
        this.saveRectH = saveH;
    }

    private static void drawPill(float x, float y, float w, float h, float alpha, boolean hov, int accent) {
        float r = Math.min(5.0f, h * 0.4f);
        Render2D.rect(x, y, w, h, r, ColorUtil.rgba(18, 19, 24, Math.round((float)(hov ? 250 : 220) * alpha)));
        Render2D.outline(x, y, w, h, r, 0.9f, hov ? ColorUtil.withAlpha(accent, Math.round(140.0f * alpha)) : ColorUtil.rgba(255, 255, 255, Math.round(14.0f * alpha)));
    }

    private static void drawIconBtn(String icon, float x, float y, float size, boolean hov, int accentOrRed, int a, float alpha) {
        if (hov) {
            Render2D.rect(x - 1.5f, y - 1.5f, size + 3.0f, size + 3.0f, 3.5f, ColorUtil.rgba(255, 255, 255, Math.round(12.0f * alpha)));
        }
        CsMenuAssets.icon(icon, x, y, size, hov ? ColorUtil.withAlpha(accentOrRed, a) : ColorUtil.rgba(150, 154, 165, a));
    }

    private static String clip(String text, float maxW, float size) {
        if (Render2D.textWidth(FONT_BOLD, text, size) <= maxW) {
            return text;
        }
        String s = text;
        while (s.length() > 1 && Render2D.textWidth(FONT_BOLD, s + "\u2026", size) > maxW) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "\u2026";
    }

    private static boolean hit(double mx, double my, float x, float y, float w, float h) {
        return mx >= (double)x && mx <= (double)(x + w) && my >= (double)y && my <= (double)(y + h);
    }

    public boolean mouseClicked(double mx, double my, int button) {
        if (button != 0) {
            return false;
        }
        if (!CsConfigPanel.hit(mx, my, this.viewX, this.viewY, this.viewW, this.viewH)) {
            return false;
        }
        if (CsConfigPanel.hit(mx, my, this.fieldX, this.fieldY, this.fieldW, this.fieldH)) {
            this.nameInput.setFocused(true);
            return true;
        }
        if (CsConfigPanel.hit(mx, my, this.createX, this.createY, this.createW, this.createH)) {
            this.createFromServer();
            return true;
        }
        if (CsConfigPanel.hit(mx, my, this.saveRectX, this.saveRectY, this.saveRectW, this.saveRectH)) {
            this.savePreset();
            return true;
        }
        ConfigManager mgr = this.cm();
        if (mgr == null) {
            return true;
        }
        for (Row row : this.rows) {
            if (my < (double)row.y || my > (double)(row.y + row.h)) continue;
            float by = row.iconBoxY + (this.iconBox() - row.iconBtn) * 0.5f;
            if (CsConfigPanel.hit(mx, my, row.loadX, by, row.iconBtn, row.iconBtn)) {
                if (mgr.loadPreset(row.name)) {
                    this.selectedName = row.name;
                    this.setStatus("\u0417\u0430\u0433\u0440\u0443\u0436\u0435\u043d \u00b7 " + row.name, true);
                } else {
                    this.setStatus("\u041e\u0448\u0438\u0431\u043a\u0430 \u0437\u0430\u0433\u0440\u0443\u0437\u043a\u0438", false);
                }
                return true;
            }
            if (CsConfigPanel.hit(mx, my, row.saveX, by, row.iconBtn, row.iconBtn)) {
                if (mgr.savePreset(row.name)) {
                    this.setStatus("\u0421\u043e\u0445\u0440\u0430\u043d\u0451\u043d \u00b7 " + row.name, true);
                } else {
                    this.setStatus("\u041e\u0448\u0438\u0431\u043a\u0430 \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0438\u044f", false);
                }
                return true;
            }
            if (CsConfigPanel.hit(mx, my, row.delX, by, row.iconBtn, row.iconBtn)) {
                if (mgr.deletePreset(row.name)) {
                    if (row.name.equals(this.selectedName)) {
                        this.selectedName = "";
                    }
                    this.setStatus("\u0423\u0434\u0430\u043b\u0451\u043d \u00b7 " + row.name, true);
                } else {
                    this.setStatus("\u041e\u0448\u0438\u0431\u043a\u0430 \u0443\u0434\u0430\u043b\u0435\u043d\u0438\u044f", false);
                }
                return true;
            }
            this.selectedName = row.name;
            return true;
        }
        return true;
    }

    public void savePreset() {
        ConfigManager mgr = this.cm();
        if (mgr == null) {
            this.setStatus("\u041c\u0435\u043d\u0435\u0434\u0436\u0435\u0440 \u043a\u043e\u043d\u0444\u0438\u0433\u043e\u0432 \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d", false);
            return;
        }
        String name = this.nameInput.getText().trim();
        if (name.isEmpty()) {
            this.setStatus("\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u0438\u043c\u044f", false);
            return;
        }
        if (mgr.savePreset(name)) {
            this.setStatus("\u0421\u043e\u0445\u0440\u0430\u043d\u0451\u043d \u00b7 " + name, true);
            this.selectedName = name;
            this.nameInput.setText("");
        } else {
            this.setStatus("\u041e\u0448\u0438\u0431\u043a\u0430 \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0438\u044f", false);
        }
    }

    public void createFromServer() {
        ConfigManager mgr = this.cm();
        if (mgr == null) {
            this.setStatus("\u041c\u0435\u043d\u0435\u0434\u0436\u0435\u0440 \u043a\u043e\u043d\u0444\u0438\u0433\u043e\u0432 \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d", false);
            return;
        }
        String name = CsConfigPanel.resolveCreateName(mgr.listUserConfigs());
        if (name == null || name.isEmpty()) {
            this.setStatus("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0432\u044b\u0431\u0440\u0430\u0442\u044c \u0438\u043c\u044f", false);
            return;
        }
        if (mgr.savePreset(name)) {
            this.setStatus("\u0421\u043e\u0437\u0434\u0430\u043d \u00b7 " + name, true);
            this.selectedName = name;
            this.nameInput.setText(name);
        } else {
            this.setStatus("\u041e\u0448\u0438\u0431\u043a\u0430 \u0441\u043e\u0437\u0434\u0430\u043d\u0438\u044f", false);
        }
    }

    private static String resolveCreateName(List<String> existing) {
        String fromServer = CsConfigPanel.serverHostName();
        if (fromServer != null && !fromServer.isEmpty()) {
            return fromServer;
        }
        return CsConfigPanel.nextNumericName(existing);
    }

    private static String serverHostName() {
        try {
            int colon;
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc == null || mc.getNetworkHandler() == null) {
                return null;
            }
            ServerInfo data = mc.getNetworkHandler().getServerInfo();
            if (data == null) {
                return null;
            }
            String ip = data.address;
            if (ip == null || ip.isBlank()) {
                return null;
            }
            String host = ip.trim().toLowerCase(Locale.ROOT);
            if (host.startsWith("minecraft://")) {
                host = host.substring("minecraft://".length());
            }
            if ((colon = host.indexOf(58)) > 0) {
                host = host.substring(0, colon);
            }
            if (host.endsWith("/")) {
                host = host.substring(0, host.length() - 1);
            }
            if (host.startsWith("www.")) {
                host = host.substring(4);
            }
            if (host.matches("\\d{1,3}(\\.\\d{1,3}){3}") || host.contains(":")) {
                return null;
            }
            String[] parts = host.split("\\.");
            if (parts.length == 0) {
                return null;
            }
            String label = parts.length >= 2 ? parts[parts.length - 2] : parts[0];
            if ((label = label.replaceAll("[^a-zA-Z0-9_-]", "")).isEmpty() || label.matches("\\d+")) {
                return null;
            }
            return label;
        }
        catch (Throwable t) {
            return null;
        }
    }

    private static String nextNumericName(List<String> existing) {
        HashSet<String> set = new HashSet<String>();
        if (existing != null) {
            for (String n : existing) {
                if (n == null) continue;
                set.add(n);
            }
        }
        int n = 1;
        while (set.contains(String.valueOf(n))) {
            if (++n <= 9999) continue;
            return String.valueOf(System.currentTimeMillis() % 100000L);
        }
        return String.valueOf(n);
    }

    private static String configsWord(int n) {
        int mod10 = n % 10;
        int mod100 = n % 100;
        if (mod10 == 1 && mod100 != 11) {
            return "\u043a\u043e\u043d\u0444\u0438\u0433";
        }
        if (mod10 >= 2 && mod10 <= 4 && (mod100 < 12 || mod100 > 14)) {
            return "\u043a\u043e\u043d\u0444\u0438\u0433\u0430";
        }
        return "\u043a\u043e\u043d\u0444\u0438\u0433\u043e\u0432";
    }

    private static final class Row {
        String name;
        String date;
        float x;
        float y;
        float w;
        float h;
        float loadX;
        float saveX;
        float delX;
        float iconBtn;
        float iconBoxX;
        float iconBoxY;

        private Row() {
        }
    }
}

