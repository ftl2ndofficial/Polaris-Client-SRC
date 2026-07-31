package polaris.screens.csgui;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import polaris.api.module.impl.player.AutoBuy;
import polaris.api.settings.impl.NumberSetting;
import polaris.manager.Manager;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.CsStyle;
import polaris.utils.modules.autobuy.AutoBuyItem;
import polaris.utils.modules.autobuy.AutoBuyManager;
import polaris.utils.modules.autobuy.catalog.AutoBuyItemCategory;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsAutoBuyPanel {
    private static final FontType FONT = FontType.INTER_SEMI;
    private static final FontType FONT_BOLD = FontType.INTER_BOLD;
    private static final String[] SERVERS = new String[]{"FunTime", "SpookyTime", "HolyWorld"};
    private static final String[] SERVER_SHORT = new String[]{"FT", "SP", "HW"};
    private static final AutoBuyItemCategory[] CATS_FT = new AutoBuyItemCategory[]{null, AutoBuyItemCategory.KRUSH, AutoBuyItemCategory.SPHERES, AutoBuyItemCategory.TALISMANS, AutoBuyItemCategory.POTIONS, AutoBuyItemCategory.MISC};
    private static final String[] CAT_LABELS_FT = new String[]{"\u0412\u0441\u0435", "\u041a\u0440\u0443\u0448", "\u0421\u0444\u0435\u0440\u044b", "\u0422\u0430\u043b\u0438\u0441", "\u0417\u0435\u043b\u044c\u044f", "\u0420\u0430\u0437\u043d"};
    private static final AutoBuyItemCategory[] CATS_HW = new AutoBuyItemCategory[]{null, AutoBuyItemCategory.HOLYWORLD};
    private static final String[] CAT_LABELS_HW = new String[]{"\u0412\u0441\u0435", "HW"};
    private String lastServerMode = "";
    private static final float CELL_BASE = 30.0f;
    private static final float CELL_GAP_BASE = 5.0f;
    private static final float RULE_H_BASE = 42.0f;
    private static final float RULE_GAP_BASE = 5.0f;
    private static final float ICON_BOX_BASE = 30.0f;
    private static final float R_BASE = 7.0f;
    private float s = 1.0f;
    private float viewX;
    private float viewY;
    private float viewW;
    private float viewH;
    private float scrollCat;
    private float targetScrollCat;
    private float scrollRules;
    private float targetScrollRules;
    private float scrollParse;
    private float targetScrollParse;
    private float catX;
    private float catY;
    private float catW;
    private float catH;
    private float rulesX;
    private float rulesY;
    private float rulesW;
    private float rulesH;
    private float parseX;
    private float parseY;
    private float parseW;
    private float parseH;
    private final List<float[]> serverHits = new ArrayList<float[]>();
    private final List<float[]> catTabHits = new ArrayList<float[]>();
    private final List<AutoBuyItem> catalogItems = new ArrayList<AutoBuyItem>();
    private final List<float[]> catalogBoxes = new ArrayList<float[]>();
    private final List<AutoBuyItem> ruleItems = new ArrayList<AutoBuyItem>();
    private final List<float[]> ruleBoxes = new ArrayList<float[]>();
    private float[] parseNowHit;
    private float[] autoParseHit;
    private float[] clearHit;
    private final List<float[]> settingHits = new ArrayList<float[]>();
    private int selectedCatIndex = 0;
    private AutoBuyItem editingPriceItem;
    private String priceDraft = "";
    private float lastMx;
    private float lastMy;
    private float parseContentH = 320.0f;
    private float[] catBar;
    private float[] rulesBar;
    private float[] parseBar;
    private static final int BAR_NONE = 0;
    private static final int BAR_CAT = 1;
    private static final int BAR_RULES = 2;
    private static final int BAR_PARSE = 3;
    private int draggingBar = 0;
    private float barGrabOffset;
    private final List<float[]> stepperHits = new ArrayList<float[]>();
    private static final int PRICE_MAX_DIGITS = 10;
    private List<AutoBuyItem> cachedCatalog;
    private String cachedCatalogKey = "";

    private float u(float v) {
        return v * this.s;
    }

    private float cell() {
        return this.u(30.0f);
    }

    private float cellGap() {
        return this.u(5.0f);
    }

    private float ruleH() {
        return this.u(42.0f);
    }

    private float ruleGap() {
        return this.u(5.0f);
    }

    private float iconBox() {
        return this.u(30.0f);
    }

    private float r() {
        return this.u(7.0f);
    }

    public void reset() {
        this.targetScrollCat = 0.0f;
        this.scrollCat = 0.0f;
        this.targetScrollRules = 0.0f;
        this.scrollRules = 0.0f;
        this.targetScrollParse = 0.0f;
        this.scrollParse = 0.0f;
        this.editingPriceItem = null;
        this.priceDraft = "";
        this.draggingBar = 0;
        this.selectedCatIndex = 0;
    }

    public void onGuiClosed() {
        this.commitPriceEdit();
        this.draggingBar = 0;
    }

    public float getScroll() {
        return this.targetScrollCat;
    }

    public void setScroll(float value) {
        this.scrollCat = this.targetScrollCat = Math.max(0.0f, value);
    }

    public float getRulesScroll() {
        return this.targetScrollRules;
    }

    public void setRulesScroll(float value) {
        this.scrollRules = this.targetScrollRules = Math.max(0.0f, value);
    }

    public boolean mouseScrolled(double mx, double my, double amount) {
        float step = (float)amount * this.u(30.0f);
        if (CsAutoBuyPanel.hit(mx, my, this.catX, this.catY, this.catW, this.catH)) {
            this.targetScrollCat = Math.max(0.0f, this.targetScrollCat - step);
            return true;
        }
        if (CsAutoBuyPanel.hit(mx, my, this.rulesX, this.rulesY, this.rulesW, this.rulesH)) {
            this.targetScrollRules = Math.max(0.0f, this.targetScrollRules - step);
            return true;
        }
        if (CsAutoBuyPanel.hit(mx, my, this.parseX, this.parseY, this.parseW, this.parseH)) {
            this.targetScrollParse = Math.max(0.0f, this.targetScrollParse - step);
            return true;
        }
        return true;
    }

    public boolean isSearchFocused() {
        return this.editingPriceItem != null;
    }

    public void render(DrawContext g, float x, float y, float w, float h, float alpha, float scale, int accent, int mx, int my) {
        String pLabel;
        float tw;
        String status;
        boolean parseRun;
        this.s = Math.max(0.5f, Math.min(2.0f, scale));
        this.viewX = x;
        this.viewY = y;
        this.viewW = w;
        this.viewH = h;
        this.lastMx = mx;
        this.lastMy = my;
        AutoBuyManager.get().ensureLoaded();
        int a = Math.round(255.0f * alpha);
        int text = CsStyle.text(alpha);
        int dim = CsStyle.faint(alpha);
        int dim2 = CsStyle.muted(alpha);
        int iconBg = ColorUtil.rgba(0, 0, 0, Math.round(110.0f * alpha));
        int fieldBg = ColorUtil.rgba(0, 0, 0, Math.round(140.0f * alpha));
        int accentSoft = CsStyle.accentAlpha(accent, 55, alpha);
        int accentMid = CsStyle.accentAlpha(accent, 120, alpha);
        int accentHard = CsStyle.accentAlpha(accent, 200, alpha);
        AutoBuy mod = CsAutoBuyPanel.module();
        String currentServer = mod != null ? (String)mod.getServerMode().getValue() : "FunTime";
        boolean parseOn = mod != null && mod.isAutoParseEnabled();
        boolean bl = parseRun = mod != null && mod.isParseRunning();
        if (!currentServer.equalsIgnoreCase(this.lastServerMode)) {
            boolean wasHw = this.lastServerMode.equalsIgnoreCase("HolyWorld");
            boolean isHw = currentServer.equalsIgnoreCase("HolyWorld");
            if (!this.lastServerMode.isEmpty() && wasHw != isHw) {
                this.selectedCatIndex = 0;
                this.targetScrollCat = 0.0f;
                this.scrollCat = 0.0f;
                this.targetScrollRules = 0.0f;
                this.scrollRules = 0.0f;
            }
            this.editingPriceItem = null;
            this.priceDraft = "";
            this.lastServerMode = currentServer;
        }
        AutoBuyItemCategory[] cats = CsAutoBuyPanel.catsFor(currentServer);
        String[] catLabels = CsAutoBuyPanel.catLabelsFor(currentServer);
        if (this.selectedCatIndex >= cats.length) {
            this.selectedCatIndex = 0;
        }
        float pad = this.u(8.0f);
        float gap = this.u(7.0f);
        Render2D.rect(x, y, w, h, 10.0f, ColorUtil.rgba(13, 13, 18, Math.round(226.0f * alpha)), ColorUtil.rgba(13, 13, 18, Math.round(226.0f * alpha)), ColorUtil.rgba(6, 6, 9, Math.round(234.0f * alpha)), ColorUtil.rgba(6, 6, 9, Math.round(234.0f * alpha)));
        CsStyle.topHighlight(x, y, w, 10.0f, Math.round(26.0f * alpha));
        float topH = this.u(30.0f);
        float topY = y + pad;
        float topX = x + pad;
        float topW = w - pad * 2.0f;
        CsStyle.card(topX, topY, topW, topH, 8.0f, alpha, true);
        float tSz = this.u(10.5f);
        Render2D.rect(topX + this.u(10.0f), topY + (topH - this.u(12.0f)) * 0.5f, this.u(2.5f), this.u(12.0f), this.u(1.2f), accentHard, accentHard, accentSoft, accentSoft);
        Render2D.text(FONT_BOLD, "AutoBuy", topX + this.u(18.0f), topY + (topH - tSz) * 0.5f, tSz, text);
        this.serverHits.clear();
        float pillX = topX + this.u(18.0f) + Render2D.textWidth(FONT_BOLD, "AutoBuy", tSz) + this.u(14.0f);
        float pillH = this.u(19.0f);
        float pillY = topY + (topH - pillH) * 0.5f;
        for (int i = 0; i < SERVERS.length; ++i) {
            float pw = Render2D.textWidth(FONT_BOLD, SERVER_SHORT[i], this.u(9.5f)) + this.u(16.0f);
            boolean sel = SERVERS[i].equalsIgnoreCase(currentServer);
            boolean hov = CsAutoBuyPanel.hit(mx, my, pillX, pillY, pw, pillH);
            CsStyle.pill(pillX, pillY, pw, pillH, sel, hov, accent, alpha);
            int pcol = sel ? -1 : (hov ? text : dim2);
            float tw2 = Render2D.textWidth(FONT_BOLD, SERVER_SHORT[i], this.u(9.5f));
            Render2D.text(FONT_BOLD, SERVER_SHORT[i], pillX + (pw - tw2) * 0.5f, pillY + (pillH - this.u(9.5f)) * 0.5f, this.u(9.5f), pcol);
            this.serverHits.add(new float[]{pillX, pillY, pw, pillH, i});
            pillX += pw + this.u(5.0f);
        }
        String string = parseRun ? "\u041f\u0430\u0440\u0441\u0438\u043d\u0433\u2026" : (status = parseOn ? "AutoParse ON" : "\u0413\u043e\u0442\u043e\u0432");
        int stCol = parseRun ? ColorUtil.rgba(240, 200, 90, a) : (parseOn ? ColorUtil.rgba(100, 220, 140, a) : dim2);
        float stW = Render2D.textWidth(FONT, status, this.u(9.0f)) + this.u(26.0f);
        float stX = topX + topW - stW - this.u(9.0f);
        Render2D.rect(stX, pillY, stW, pillH, pillH * 0.32f, ColorUtil.rgba(255, 255, 255, Math.round(14.0f * alpha)), ColorUtil.rgba(255, 255, 255, Math.round(14.0f * alpha)), ColorUtil.rgba(255, 255, 255, Math.round(6.0f * alpha)), ColorUtil.rgba(255, 255, 255, Math.round(6.0f * alpha)));
        CsStyle.statusDot(stX + this.u(10.0f), pillY + pillH * 0.5f, this.u(2.4f), stCol, alpha);
        Render2D.text(FONT, status, stX + this.u(17.0f), pillY + (pillH - this.u(9.0f)) * 0.5f, this.u(9.0f), stCol);
        float bodyY = topY + topH + this.u(7.0f);
        float bodyH = h - (bodyY - y) - pad;
        float bodyX = x + pad;
        float bodyW = w - pad * 2.0f;
        float col1 = bodyW * 0.34f;
        float col3 = bodyW * 0.28f;
        float col2 = bodyW - col1 - col3 - gap * 2.0f;
        CsStyle.inset(bodyX, bodyY, col1, bodyH, this.r(), alpha);
        CsStyle.inset(bodyX + col1 + gap, bodyY, col2, bodyH, this.r(), alpha);
        CsStyle.inset(bodyX + col1 + gap + col2 + gap, bodyY, col3, bodyH, this.r(), alpha);
        float hdrH = this.u(22.0f);
        int enCount = AutoBuyManager.get().enabledCount(currentServer);
        this.drawColHeader("\u041a\u0430\u0442\u0430\u043b\u043e\u0433", CsAutoBuyPanel.serverShort(currentServer), bodyX, bodyY, col1, hdrH, accent, alpha);
        this.drawColHeader("\u0421\u043f\u0438\u0441\u043e\u043a", String.valueOf(enCount), bodyX + col1 + gap, bodyY, col2, hdrH, accent, alpha);
        this.drawColHeader("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438", null, bodyX + col1 + gap + col2 + gap, bodyY, col3, hdrH, accent, alpha);
        float tabY = bodyY + hdrH + this.u(2.0f);
        float tabH = this.u(16.0f);
        this.catTabHits.clear();
        float tabX = bodyX + this.u(8.0f);
        boolean selectedTabVisible = false;
        for (int i = 0; i < catLabels.length && !(tabX + (tw = Render2D.textWidth(FONT, catLabels[i], this.u(8.5f)) + this.u(10.0f)) > bodyX + col1 - this.u(8.0f)); ++i) {
            if (this.selectedCatIndex == i) {
                selectedTabVisible = true;
            }
            boolean sel = this.selectedCatIndex == i;
            boolean hov = CsAutoBuyPanel.hit(mx, my, tabX, tabY, tw, tabH);
            Render2D.rect(tabX, tabY, tw, tabH, this.u(4.0f), sel ? accentSoft : (hov ? ColorUtil.rgba(255, 255, 255, Math.round(12.0f * alpha)) : ColorUtil.rgba(0, 0, 0, 0)));
            if (sel) {
                Render2D.outline(tabX, tabY, tw, tabH, this.u(4.0f), 1.0f, accentMid);
            }
            Render2D.text(FONT, catLabels[i], tabX + this.u(5.0f), tabY + (tabH - this.u(8.5f)) * 0.5f, this.u(8.5f), sel ? text : dim);
            this.catTabHits.add(new float[]{tabX, tabY, tw, tabH, i});
            tabX += tw + this.u(3.0f);
        }
        if (!selectedTabVisible && this.selectedCatIndex != 0) {
            this.selectedCatIndex = 0;
            this.scrollCat = 0.0f;
            this.targetScrollCat = 0.0f;
        }
        this.catX = bodyX;
        this.catY = tabY + tabH + this.u(4.0f);
        this.catW = col1;
        this.catH = bodyY + bodyH - this.catY - this.u(4.0f);
        this.rulesX = bodyX + col1 + gap;
        this.rulesY = bodyY + hdrH + this.u(4.0f);
        this.rulesW = col2;
        this.rulesH = bodyY + bodyH - this.rulesY - this.u(4.0f);
        this.parseX = bodyX + col1 + gap + col2 + gap;
        this.parseY = bodyY + hdrH + this.u(4.0f);
        this.parseW = col3;
        this.parseH = bodyY + bodyH - this.parseY - this.u(4.0f);
        this.catalogItems.clear();
        this.catalogBoxes.clear();
        List<AutoBuyItem> catalog = this.filteredCatalog(currentServer);
        float barReserve = this.u(9.0f);
        float gridAvail = this.catW - this.u(8.0f) * 2.0f - barReserve;
        int cols = Math.max(1, (int)((gridAvail + this.cellGap()) / (this.cell() + this.cellGap())));
        float cellW = Math.max(this.u(16.0f), (gridAvail - this.cellGap() * (float)(cols - 1)) / (float)cols);
        int rows = (catalog.size() + cols - 1) / Math.max(1, cols);
        float contentCat = rows <= 0 ? 0.0f : (float)rows * cellW + (float)(rows - 1) * this.cellGap() + this.u(4.0f);
        float maxCat = Math.max(0.0f, contentCat - this.catH);
        this.targetScrollCat = Math.max(0.0f, Math.min(this.targetScrollCat, maxCat));
        this.scrollCat += (this.targetScrollCat - this.scrollCat) * 0.28f;
        Render2D.pushScissor(g, this.catX + 1.0f, this.catY, this.catW - 2.0f, this.catH);
        float cellStartX = this.catX + this.u(8.0f);
        float cellStartY = this.catY + this.u(2.0f) - this.scrollCat;
        float iconSize = Math.max(8.0f, cellW * 0.55f);
        for (int i = 0; i < catalog.size(); ++i) {
            AutoBuyItem item = catalog.get(i);
            int col = i % cols;
            int row = i / cols;
            float cx = cellStartX + (float)col * (cellW + this.cellGap());
            float cy = cellStartY + (float)row * (cellW + this.cellGap());
            if (cy + cellW < this.catY - 2.0f || cy > this.catY + this.catH + 2.0f) continue;
            boolean en = item.isEnabled();
            boolean hov = CsAutoBuyPanel.hit(mx, my, cx, cy, cellW, cellW);
            if (en) {
                CsStyle.glow(cx, cy, cellW, cellW, 6.0f, accent, hov ? 1.2f : 0.9f, alpha);
                Render2D.rect(cx, cy, cellW, cellW, 6.0f, CsStyle.accentAlpha(accent, hov ? 110 : 82, alpha), CsStyle.accentAlpha(accent, hov ? 110 : 82, alpha), CsStyle.accentAlpha(accent, hov ? 52 : 34, alpha), CsStyle.accentAlpha(accent, hov ? 52 : 34, alpha));
                Render2D.outline(cx, cy, cellW, cellW, 6.0f, 1.1f, accentHard);
            } else {
                int top = ColorUtil.rgba(255, 255, 255, Math.round((float)(hov ? 20 : 9) * alpha));
                int bottom = ColorUtil.rgba(255, 255, 255, Math.round((float)(hov ? 9 : 3) * alpha));
                Render2D.rect(cx, cy, cellW, cellW, 6.0f, top, top, bottom, bottom);
                if (hov) {
                    Render2D.outline(cx, cy, cellW, cellW, 6.0f, 1.0f, ColorUtil.rgba(255, 255, 255, Math.round(40.0f * alpha)));
                }
            }
            CsStyle.topHighlight(cx, cy, cellW, 6.0f, Math.round((float)(en ? 40 : 22) * alpha));
            this.drawIcon(g, item, cx + (cellW - iconSize) * 0.5f, cy + (cellW - iconSize) * 0.5f, iconSize, alpha);
            if (en) {
                float tick = this.u(7.5f);
                Render2D.rect(cx + cellW - tick - this.u(1.5f), cy + this.u(1.5f), tick, tick, tick * 0.5f, accentHard);
                CsMenuAssets.iconCentered("cataclysm:icons/menu/new/checkmark.png", cx + cellW - tick * 0.5f - this.u(1.5f), cy + this.u(1.5f) + tick * 0.5f, tick * 0.73f, ColorUtil.rgba(255, 255, 255, Math.round(240.0f * alpha)));
            }
            if (!(cy >= this.catY - 1.0f) || !(cy + cellW <= this.catY + this.catH + 1.0f)) continue;
            this.catalogItems.add(item);
            this.catalogBoxes.add(new float[]{cx, cy, cellW, cellW});
        }
        Render2D.popScissor(g);
        this.catBar = CsStyle.scrollbar(this.catX, this.catY, this.catW, this.catH, contentCat, this.scrollCat, accent, alpha);
        if (catalog.isEmpty()) {
            CsStyle.emptyState(this.catX, this.catY, this.catW, this.catH, "\u041f\u0443\u0441\u0442\u043e", "\u0421\u043c\u0435\u043d\u0438 \u0432\u043a\u043b\u0430\u0434\u043a\u0443 \u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u0438", alpha);
        }
        this.ruleItems.clear();
        this.ruleBoxes.clear();
        List<AutoBuyItem> enabled = AutoBuyManager.get().enabledItems(currentServer);
        float contentRules = enabled.isEmpty() ? 0.0f : (float)enabled.size() * this.ruleH() + (float)(enabled.size() - 1) * this.ruleGap() + this.u(4.0f);
        float maxRules = Math.max(0.0f, contentRules - this.rulesH);
        this.targetScrollRules = Math.max(0.0f, Math.min(this.targetScrollRules, maxRules));
        this.scrollRules += (this.targetScrollRules - this.scrollRules) * 0.28f;
        Render2D.pushScissor(g, this.rulesX + 1.0f, this.rulesY, this.rulesW - 2.0f, this.rulesH);
        float ry = this.rulesY + this.u(2.0f) - this.scrollRules;
        for (AutoBuyItem item : enabled) {
            if (ry + this.ruleH() >= this.rulesY - 2.0f && ry <= this.rulesY + this.rulesH + 2.0f) {
                boolean editing;
                float rx = this.rulesX + this.u(6.0f);
                float rw = this.rulesW - this.u(6.0f) * 2.0f - this.u(9.0f);
                boolean hov = CsAutoBuyPanel.hit(mx, my, rx, ry, rw, this.ruleH());
                boolean bl2 = editing = this.editingPriceItem == item;
                if (editing) {
                    CsStyle.glow(rx, ry, rw, this.ruleH(), 7.0f, accent, 0.8f, alpha);
                }
                CsStyle.card(rx, ry, rw, this.ruleH(), 7.0f, alpha, hov || editing);
                Render2D.rect(rx + this.u(1.5f), ry + this.u(6.0f), this.u(2.0f), this.ruleH() - this.u(12.0f), this.u(1.0f), CsStyle.accentAlpha(accent, editing ? 255 : (hov ? 190 : 110), alpha));
                float ibx = rx + this.u(8.0f);
                float iby = ry + (this.ruleH() - this.iconBox()) * 0.5f;
                CsStyle.inset(ibx, iby, this.iconBox(), this.iconBox(), 5.0f, alpha);
                float ruleIcon = Math.max(8.0f, this.iconBox() * 0.55f);
                this.drawIcon(g, item, ibx + (this.iconBox() - ruleIcon) * 0.5f, iby + (this.iconBox() - ruleIcon) * 0.5f, ruleIcon, alpha);
                float tx = ibx + this.iconBox() + this.u(7.0f);
                Render2D.text(FONT_BOLD, CsAutoBuyPanel.clip(item.getName(), rx + rw - tx - this.u(8.0f), this.u(10.0f)), tx, ry + this.u(7.0f), this.u(10.0f), text);
                String label = "\u0426\u0435\u043d\u0430";
                float fieldH = this.u(15.0f);
                float fieldY = ry + this.u(21.0f);
                Render2D.text(FONT, label, tx, fieldY + (fieldH - this.u(8.5f)) * 0.5f, this.u(8.5f), dim);
                float labelW = Render2D.textWidth(FONT, label, this.u(8.5f)) + this.u(6.0f);
                float fieldX = tx + labelW;
                float fieldW = Math.min(this.u(76.0f), rx + rw - fieldX - this.u(8.0f));
                CsStyle.inset(fieldX, fieldY, fieldW, fieldH, 4.0f, alpha);
                if (editing) {
                    Render2D.outline(fieldX, fieldY, fieldW, fieldH, 4.0f, 1.1f, accentHard);
                    float caretX = fieldX + this.u(5.0f) + Render2D.textWidth(FONT_BOLD, this.priceDraft, this.u(9.5f)) + this.u(1.0f);
                    if (System.currentTimeMillis() % 1000L > 500L && caretX < fieldX + fieldW - this.u(3.0f)) {
                        Render2D.rect(caretX, fieldY + this.u(3.0f), this.u(1.0f), fieldH - this.u(6.0f), 0.5f, accentHard);
                    }
                }
                String shown = editing ? this.priceDraft : CsAutoBuyPanel.formatPrice(item.getBuyPrice());
                Render2D.text(FONT_BOLD, shown, fieldX + this.u(5.0f), fieldY + (fieldH - this.u(9.5f)) * 0.5f, this.u(9.5f), editing ? text : CsStyle.accentAlpha(accent, 235, alpha));
                if (ry >= this.rulesY - 1.0f && ry + this.ruleH() <= this.rulesY + this.rulesH + 1.0f) {
                    this.ruleItems.add(item);
                    this.ruleBoxes.add(new float[]{rx, ry, rw, this.ruleH(), fieldX, fieldY, fieldW, fieldH});
                }
            }
            ry += this.ruleH() + this.ruleGap();
        }
        Render2D.popScissor(g);
        this.rulesBar = CsStyle.scrollbar(this.rulesX, this.rulesY, this.rulesW, this.rulesH, contentRules, this.scrollRules, accent, alpha);
        if (enabled.isEmpty()) {
            CsStyle.emptyState(this.rulesX, this.rulesY, this.rulesW, this.rulesH, "\u0421\u043f\u0438\u0441\u043e\u043a \u043f\u0443\u0441\u0442", "\u041b\u041a\u041c \u043f\u043e \u0438\u043a\u043e\u043d\u043a\u0435 \u0441\u043b\u0435\u0432\u0430 \u2014 \u0434\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u00b7 \u041f\u041a\u041c \u2014 \u0443\u0431\u0440\u0430\u0442\u044c", alpha);
        }
        this.settingHits.clear();
        this.stepperHits.clear();
        this.parseNowHit = null;
        this.autoParseHit = null;
        this.clearHit = null;
        float contentParseH = this.parseContentH;
        float maxParse = Math.max(0.0f, contentParseH - this.parseH);
        this.targetScrollParse = Math.max(0.0f, Math.min(this.targetScrollParse, maxParse));
        this.scrollParse += (this.targetScrollParse - this.scrollParse) * 0.28f;
        Render2D.pushScissor(g, this.parseX + 1.0f, this.parseY, this.parseW - 2.0f, this.parseH);
        float btnH = this.u(18.0f);
        float btnGap = this.u(4.0f);
        float btnX = this.parseX + this.u(8.0f);
        float btnW = this.parseW - this.u(8.0f) * 2.0f - this.u(9.0f);
        float by = this.parseY + this.u(2.0f) - this.scrollParse;
        boolean hovP = CsAutoBuyPanel.hit(mx, my, btnX, by, btnW, btnH);
        String string2 = pLabel = parseRun ? "\u041f\u0430\u0440\u0441\u0438\u043d\u0433\u2026" : "\u041f\u0430\u0440\u0441 \u0441\u0435\u0439\u0447\u0430\u0441";
        if (parseRun) {
            int warm = ColorUtil.rgba(210, 168, 50, Math.round(200.0f * alpha));
            CsAutoBuyPanel.drawGradientButton(btnX, by, btnW, btnH, warm, ColorUtil.rgba(140, 108, 26, Math.round(200.0f * alpha)), alpha);
        } else {
            if (hovP) {
                CsStyle.glow(btnX, by, btnW, btnH, 6.0f, accent, 1.0f, alpha);
            }
            CsAutoBuyPanel.drawGradientButton(btnX, by, btnW, btnH, CsStyle.accentAlpha(accent, hovP ? 165 : 125, alpha), CsStyle.accentAlpha(accent, hovP ? 90 : 62, alpha), alpha);
            Render2D.outline(btnX, by, btnW, btnH, 6.0f, 0.9f, accentHard);
        }
        float plw = Render2D.textWidth(FONT_BOLD, pLabel, this.u(9.0f));
        Render2D.text(FONT_BOLD, pLabel, btnX + (btnW - plw) * 0.5f, this.btnTextY(by, btnH), this.u(9.0f), -1);
        this.parseNowHit = this.clipToParse(new float[]{btnX, by, btnW, btnH});
        boolean hovA = CsAutoBuyPanel.hit(mx, my, btnX, by += btnH + btnGap, btnW, btnH);
        String aLabel = "AutoParse";
        int okTop = ColorUtil.rgba(52, 168, 100, Math.round((float)(hovA ? 235 : 205) * alpha));
        int okBottom = ColorUtil.rgba(28, 108, 64, Math.round((float)(hovA ? 235 : 205) * alpha));
        int offTop = ColorUtil.rgba(255, 255, 255, Math.round((float)(hovA ? 20 : 10) * alpha));
        int offBottom = ColorUtil.rgba(255, 255, 255, Math.round((float)(hovA ? 10 : 4) * alpha));
        CsAutoBuyPanel.drawGradientButton(btnX, by, btnW, btnH, parseOn ? okTop : offTop, parseOn ? okBottom : offBottom, alpha);
        Render2D.text(FONT_BOLD, aLabel, btnX + this.u(9.0f), this.btnTextY(by, btnH), this.u(9.0f), parseOn ? -1 : dim2);
        CsStyle.switchTrack(btnX + btnW - this.u(29.0f), by + (btnH - this.u(11.0f)) * 0.5f, this.u(20.0f), this.u(11.0f), parseOn, hovA, accent, alpha);
        this.autoParseHit = this.clipToParse(new float[]{btnX, by, btnW, btnH});
        boolean hovC = CsAutoBuyPanel.hit(mx, my, btnX, by += btnH + btnGap, btnW, btnH);
        CsAutoBuyPanel.drawGradientButton(btnX, by, btnW, btnH, ColorUtil.rgba(255, 255, 255, Math.round((float)(hovC ? 20 : 9) * alpha)), ColorUtil.rgba(255, 255, 255, Math.round((float)(hovC ? 9 : 3) * alpha)), alpha);
        String cLabel = "\u041e\u0447\u0438\u0441\u0442\u0438\u0442\u044c \u0441\u043f\u0438\u0441\u043e\u043a";
        float clw = Render2D.textWidth(FONT, cLabel, this.u(9.0f));
        float cIconX = btnX + (btnW - clw - this.u(12.0f)) * 0.5f;
        CsMenuAssets.icon("cataclysm:icons/menu/new/trash.png", cIconX, by + (btnH - this.u(9.0f)) * 0.5f, this.u(9.0f), hovC ? ColorUtil.rgba(240, 120, 120, Math.round(240.0f * alpha)) : dim2);
        Render2D.text(FONT, cLabel, cIconX + this.u(12.0f), this.btnTextY(by, btnH), this.u(9.0f), hovC ? text : dim2);
        this.clearHit = this.clipToParse(new float[]{btnX, by, btnW, btnH});
        CsStyle.divider(btnX, by += btnH + this.u(8.0f), btnW, alpha);
        by += this.u(6.0f);
        if (mod != null) {
            by = this.drawSettingRow(btnX, by, btnW, "\u041e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u0435", ((Double)mod.getUpdateDelaySetting().getValue()).intValue() + " \u043c\u0441", "upd", CsAutoBuyPanel.frac(mod.getUpdateDelaySetting()), mx, my, alpha, text, dim, accent);
            by = this.drawSettingRow(btnX, by, btnW, "\u0421\u043a\u0438\u0434\u043a\u0430 \u043f\u0430\u0440\u0441\u0430", ((Double)mod.getParseDiscountSetting().getValue()).intValue() + "%", "disc", CsAutoBuyPanel.frac(mod.getParseDiscountSetting()), mx, my, alpha, text, dim, accent);
            by = this.drawSettingRow(btnX, by, btnW, "\u041f\u043e\u043a\u0443\u043f\u043a\u0430 \u043a\u0434", ((Double)mod.getBuyDelaySetting().getValue()).intValue() + " \u043c\u0441", "buy", CsAutoBuyPanel.frac(mod.getBuyDelaySetting()), mx, my, alpha, text, dim, accent);
            if (currentServer.equalsIgnoreCase("FunTime")) {
                by = this.drawSettingRow(btnX, by, btnW, "FT \u0430\u043d\u0430\u0440\u0445\u0438\u044f", ((Double)mod.getAnarchyMinSecSetting().getValue()).intValue() + "\u2013" + ((Double)mod.getAnarchyMaxSecSetting().getValue()).intValue() + "\u0441", "an", CsAutoBuyPanel.frac(mod.getAnarchyMinSecSetting()), mx, my, alpha, text, dim, accent);
                by = this.drawSettingRow(btnX, by, btnW, "\u0421\u0432\u0430\u043f /an", (Boolean)mod.getAnarchySwapSetting().getValue() != false ? "ON" : "OFF", "answap", -1.0f, mx, my, alpha, text, dim, accent);
            }
            if (currentServer.equalsIgnoreCase("SpookyTime")) {
                by = this.drawSettingRow(btnX, by, btnW, "SP \u0445\u043e\u0434\u044c\u0431\u0430", ((Boolean)mod.getSpWalkSetting().getValue() != false ? "ON " : "OFF ") + ((Double)mod.getSpWalkBlocksSetting().getValue()).intValue() + "\u0431 / " + ((Double)mod.getSpWalkIntervalSetting().getValue()).intValue() + "\u0441", "walk", CsAutoBuyPanel.frac(mod.getSpWalkBlocksSetting()), mx, my, alpha, text, dim, accent);
            }
            if (currentServer.equalsIgnoreCase("HolyWorld")) {
                by = this.drawSettingRow(btnX, by, btnW, "HW refresh", Math.min(450, ((Double)mod.getUpdateDelaySetting().getValue()).intValue()) + " \u043c\u0441", "upd", CsAutoBuyPanel.frac(mod.getUpdateDelaySetting()), mx, my, alpha, text, dim, accent);
            }
            by = this.drawSettingRow(btnX, by, btnW, "\u0410\u0432\u0442\u043e /ah", (Boolean)mod.getAutoOpenAhSetting().getValue() != false ? "ON" : "OFF", "ah", -1.0f, mx, my, alpha, text, dim, accent);
            by = this.drawSettingRow(btnX, by, btnW, "ReParse", ((Double)mod.getReparseMinutesSetting().getValue()).intValue() + " \u043c\u0438\u043d", "rep", CsAutoBuyPanel.frac(mod.getReparseMinutesSetting()), mx, my, alpha, text, dim, accent);
        }
        if (parseRun && mod != null) {
            String prog = "\u041f\u0430\u0440\u0441 " + (mod.getParseIndex() + 1) + "/" + Math.max(1, mod.getParseQueueSize());
            float pw = Render2D.textWidth(FONT_BOLD, prog, this.u(9.0f));
            Render2D.text(FONT_BOLD, prog, btnX + (btnW - pw) * 0.5f, by += this.u(4.0f), this.u(9.0f), ColorUtil.rgba(240, 210, 100, a));
            String cur = CsAutoBuyPanel.clip(mod.getParseCurrentName(), btnW, this.u(8.0f));
            float cw = Render2D.textWidth(FONT, cur, this.u(8.0f));
            Render2D.text(FONT, cur, btnX + (btnW - cw) * 0.5f, by += this.u(12.0f), this.u(8.0f), dim2);
            by += this.u(10.0f);
        }
        if (enabled.isEmpty()) {
            String tip = CsAutoBuyPanel.clip("\u0412\u043a\u043b\u044e\u0447\u0438 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u0441\u043b\u0435\u0432\u0430", btnW, this.u(8.5f));
            float tw3 = Render2D.textWidth(FONT, tip, this.u(8.5f));
            Render2D.text(FONT, tip, btnX + (btnW - tw3) * 0.5f, by += this.u(10.0f), this.u(8.5f), dim);
            by += this.u(10.0f);
        }
        this.parseContentH = by + this.scrollParse - this.parseY + this.u(4.0f);
        maxParse = Math.max(0.0f, this.parseContentH - this.parseH);
        this.targetScrollParse = Math.max(0.0f, Math.min(this.targetScrollParse, maxParse));
        Render2D.popScissor(g);
        this.parseBar = CsStyle.scrollbar(this.parseX, this.parseY, this.parseW, this.parseH, this.parseContentH, this.scrollParse, accent, alpha);
    }

    private float btnTextY(float y, float h) {
        return y + (h - this.u(9.0f)) * 0.5f + this.u(0.5f);
    }

    private float[] clipToParse(float[] box) {
        float top = Math.max(box[1], this.parseY);
        float bottom = Math.min(box[1] + box[3], this.parseY + this.parseH);
        if (bottom - top <= 1.0f) {
            return null;
        }
        box[1] = top;
        box[3] = bottom - top;
        return box;
    }

    private void drawColHeader(String title, String badge, float x, float y, float w, float h, int accent, float alpha) {
        float tick = this.u(10.0f);
        Render2D.rect(x + this.u(8.0f), y + (h - tick) * 0.5f, this.u(2.0f), tick, this.u(1.0f), CsStyle.accentAlpha(accent, 235, alpha), CsStyle.accentAlpha(accent, 235, alpha), CsStyle.accentAlpha(accent, 80, alpha), CsStyle.accentAlpha(accent, 80, alpha));
        float tSize = this.u(9.5f);
        Render2D.text(FONT_BOLD, title, x + this.u(15.0f), y + (h - tSize) * 0.5f + this.u(0.5f), tSize, CsStyle.text(alpha));
        if (badge != null && !badge.isEmpty()) {
            float bSize = this.u(8.0f);
            float bt = Render2D.textWidth(FONT_BOLD, badge, bSize);
            float bw = bt + this.u(10.0f);
            float bh = this.u(13.0f);
            float bx = x + w - bw - this.u(8.0f);
            float by = y + (h - bh) * 0.5f;
            Render2D.rect(bx, by, bw, bh, bh * 0.5f, CsStyle.accentAlpha(accent, 34, alpha));
            Render2D.outline(bx, by, bw, bh, bh * 0.5f, 0.7f, CsStyle.accentAlpha(accent, 95, alpha));
            Render2D.text(FONT_BOLD, badge, bx + (bw - bt) * 0.5f, by + (bh - bSize) * 0.5f + this.u(0.5f), bSize, CsStyle.accentAlpha(accent, 250, alpha));
        }
        CsStyle.divider(x + this.u(8.0f), y + h - 1.0f, w - this.u(16.0f), alpha);
    }

    private float drawSettingRow(float x, float y, float w, String label, String value, String id, float fraction, float mx, float my, float alpha, int text, int dim, int accent) {
        float[] box;
        float h = this.u(30.0f);
        boolean hov = CsAutoBuyPanel.hit(mx, my, x, y, w, h) && my >= this.parseY && my <= this.parseY + this.parseH;
        int top = ColorUtil.rgba(255, 255, 255, Math.round((float)(hov ? 17 : 8) * alpha));
        int bottom = ColorUtil.rgba(255, 255, 255, Math.round((float)(hov ? 8 : 3) * alpha));
        Render2D.rect(x, y, w, h, 6.0f, top, top, bottom, bottom);
        if (hov) {
            Render2D.outline(x, y, w, h, 6.0f, 0.9f, CsStyle.accentAlpha(accent, 110, alpha));
        }
        CsStyle.topHighlight(x, y, w, 6.0f, Math.round((float)(hov ? 30 : 18) * alpha));
        float labelSize = this.u(8.5f);
        float valueSize = this.u(9.5f);
        float textY = y + this.u(5.0f);
        Render2D.text(FONT, label, x + this.u(8.0f), textY + (valueSize - labelSize) * 0.5f, labelSize, dim);
        float vw = Render2D.textWidth(FONT_BOLD, value, valueSize);
        Render2D.text(FONT_BOLD, value, x + w - vw - this.u(8.0f), textY, valueSize, hov ? CsStyle.accentAlpha(accent, 250, alpha) : text);
        if (fraction >= 0.0f) {
            CsStyle.valueBar(x + this.u(8.0f), y + h - this.u(9.0f), w - this.u(16.0f), this.u(3.0f), fraction, accent, alpha);
        }
        if (hov) {
            float chip = this.u(9.0f);
            float chipY = y + this.u(3.0f);
            float minusX = x + w - this.u(8.0f) - vw - chip * 2.0f - this.u(6.0f);
            CsStyle.chip(minusX, chipY, chip, "\u2212", true, accent, alpha);
            CsStyle.chip(minusX + chip + this.u(3.0f), chipY, chip, "+", true, accent, alpha);
            this.stepperHits.add(new float[]{minusX, chipY, chip, chip, CsAutoBuyPanel.settingId(id), -1.0f});
            this.stepperHits.add(new float[]{minusX + chip + this.u(3.0f), chipY, chip, chip, CsAutoBuyPanel.settingId(id), 1.0f});
        }
        if ((box = this.clipToParse(new float[]{x, y, w, h})) != null) {
            this.settingHits.add(new float[]{box[0], box[1], box[2], box[3], CsAutoBuyPanel.settingId(id)});
        }
        return y + h + this.u(4.0f);
    }

    private static float frac(NumberSetting setting) {
        if (setting == null) {
            return -1.0f;
        }
        double min = setting.getMin();
        double max = setting.getMax();
        if (max <= min) {
            return -1.0f;
        }
        return (float)Math.max(0.0, Math.min(1.0, ((Double)setting.getValue() - min) / (max - min)));
    }

    private static void drawGradientButton(float x, float y, float w, float h, int top, int bottom, float alpha) {
        Render2D.rect(x, y, w, h, 6.0f, top, top, bottom, bottom);
        CsStyle.topHighlight(x, y, w, 6.0f, Math.round(34.0f * alpha));
    }

    private static float settingId(String id) {
        return switch (id) {
            case "upd" -> 1.0f;
            case "disc" -> 2.0f;
            case "buy" -> 3.0f;
            case "an" -> 4.0f;
            case "walk" -> 5.0f;
            case "ah" -> 6.0f;
            case "rep" -> 7.0f;
            case "answap" -> 8.0f;
            default -> 0.0f;
        };
    }

    private List<AutoBuyItem> filteredCatalog(String serverMode) {
        AutoBuyItemCategory[] cats = CsAutoBuyPanel.catsFor(serverMode);
        int idx = Math.max(0, Math.min(this.selectedCatIndex, cats.length - 1));
        String key = serverMode + "#" + idx;
        if (this.cachedCatalog != null && key.equals(this.cachedCatalogKey)) {
            return this.cachedCatalog;
        }
        AutoBuyItemCategory cat = cats[idx];
        this.cachedCatalog = cat == null ? AutoBuyManager.get().itemsForServer(serverMode) : AutoBuyManager.get().byCategoryForServer(cat, serverMode);
        this.cachedCatalogKey = key;
        return this.cachedCatalog;
    }

    private static AutoBuyItemCategory[] catsFor(String serverMode) {
        return CsAutoBuyPanel.isHolyWorld(serverMode) ? CATS_HW : CATS_FT;
    }

    private static String[] catLabelsFor(String serverMode) {
        return CsAutoBuyPanel.isHolyWorld(serverMode) ? CAT_LABELS_HW : CAT_LABELS_FT;
    }

    private static boolean isHolyWorld(String serverMode) {
        return serverMode != null && serverMode.equalsIgnoreCase("HolyWorld");
    }

    private static String serverShort(String serverMode) {
        if (serverMode == null) {
            return "FT";
        }
        if (serverMode.equalsIgnoreCase("HolyWorld")) {
            return "HW";
        }
        if (serverMode.equalsIgnoreCase("SpookyTime")) {
            return "SP";
        }
        return "FT";
    }

    private static String formatPrice(int price) {
        if (price >= 1000000) {
            return String.format(Locale.ROOT, "%.1fM", (double)price / 1000000.0);
        }
        if (price >= 10000) {
            return String.format(Locale.ROOT, "%.1fK", (double)price / 1000.0);
        }
        return String.valueOf(price);
    }

    private void drawIcon(DrawContext g, AutoBuyItem item, float x, float y, float size, float alpha) {
        try {
            ItemStack stack = item.createIcon();
            if (g != null) {
                try {
                    g.drawItem(stack, (int)x, (int)y);
                    return;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            RenderItem.item(stack, x, y, size, alpha);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public boolean mouseClicked(double mx, double my, int btn) {
        float[] b;
        if (mx < (double)this.viewX || mx > (double)(this.viewX + this.viewW) || my < (double)this.viewY || my > (double)(this.viewY + this.viewH)) {
            return false;
        }
        AutoBuy mod = CsAutoBuyPanel.module();
        if (btn == 0 && (this.grabBar(mx, my, this.catBar, 1) || this.grabBar(mx, my, this.rulesBar, 2) || this.grabBar(mx, my, this.parseBar, 3))) {
            return true;
        }
        boolean inCat = CsAutoBuyPanel.hit(mx, my, this.catX, this.catY, this.catW, this.catH);
        boolean inRules = CsAutoBuyPanel.hit(mx, my, this.rulesX, this.rulesY, this.rulesW, this.rulesH);
        boolean inParse = CsAutoBuyPanel.hit(mx, my, this.parseX, this.parseY, this.parseW, this.parseH);
        for (float[] t : this.serverHits) {
            if (btn != 0 || !CsAutoBuyPanel.hit(mx, my, t[0], t[1], t[2], t[3]) || mod == null) continue;
            String next = SERVERS[(int)t[4]];
            String prev = (String)mod.getServerMode().getValue();
            if (!next.equalsIgnoreCase(prev)) {
                boolean familyChanged;
                mod.getServerMode().setValue(next);
                boolean bl = familyChanged = CsAutoBuyPanel.isHolyWorld(prev) != CsAutoBuyPanel.isHolyWorld(next);
                if (familyChanged) {
                    this.selectedCatIndex = 0;
                    this.targetScrollCat = 0.0f;
                    this.scrollCat = 0.0f;
                    this.targetScrollRules = 0.0f;
                    this.scrollRules = 0.0f;
                }
                this.lastServerMode = next;
            }
            return true;
        }
        for (float[] t : this.catTabHits) {
            if (btn != 0 || !CsAutoBuyPanel.hit(mx, my, t[0], t[1], t[2], t[3])) continue;
            this.selectedCatIndex = (int)t[4];
            this.scrollCat = 0.0f;
            this.targetScrollCat = 0.0f;
            return true;
        }
        if (inParse && this.parseNowHit != null && btn == 0 && CsAutoBuyPanel.hit(mx, my, this.parseNowHit[0], this.parseNowHit[1], this.parseNowHit[2], this.parseNowHit[3])) {
            if (mod != null && CsAutoBuyPanel.hasWorld()) {
                mod.startParseNow();
            }
            return true;
        }
        if (inParse && this.autoParseHit != null && btn == 0 && CsAutoBuyPanel.hit(mx, my, this.autoParseHit[0], this.autoParseHit[1], this.autoParseHit[2], this.autoParseHit[3])) {
            if (mod != null) {
                mod.toggleAutoParse();
            }
            return true;
        }
        if (inParse && this.clearHit != null && btn == 0 && CsAutoBuyPanel.hit(mx, my, this.clearHit[0], this.clearHit[1], this.clearHit[2], this.clearHit[3])) {
            String mode = mod != null ? (String)mod.getServerMode().getValue() : "FunTime";
            AutoBuyManager.get().disableAll(mode);
            this.editingPriceItem = null;
            this.priceDraft = "";
            return true;
        }
        if (mod != null && inParse) {
            for (float[] t : this.stepperHits) {
                if (btn != 0 || !CsAutoBuyPanel.hit(mx, my, t[0], t[1], t[2], t[3])) continue;
                this.applySettingStep(mod, (int)t[4], (int)t[5]);
                return true;
            }
            for (float[] t : this.settingHits) {
                int dir;
                if (!CsAutoBuyPanel.hit(mx, my, t[0], t[1], t[2], t[3])) continue;
                int n = btn == 0 ? 1 : (dir = btn == 1 ? -1 : 0);
                if (dir == 0) {
                    return true;
                }
                this.applySettingStep(mod, (int)t[4], dir);
                return true;
            }
        }
        if (inCat) {
            for (int i = 0; i < this.catalogItems.size(); ++i) {
                b = this.catalogBoxes.get(i);
                if (!CsAutoBuyPanel.hit(mx, my, b[0], b[1], b[2], b[3])) continue;
                AutoBuyItem item = this.catalogItems.get(i);
                if (btn == 0) {
                    if (!item.isEnabled()) {
                        AutoBuyManager.get().setEnabled(item, true);
                    }
                    return true;
                }
                if (btn == 1 && item.isEnabled()) {
                    AutoBuyManager.get().setEnabled(item, false);
                    if (this.editingPriceItem == item) {
                        this.editingPriceItem = null;
                        this.priceDraft = "";
                    }
                }
                return true;
            }
        }
        if (inRules) {
            for (int i = 0; i < this.ruleItems.size(); ++i) {
                b = this.ruleBoxes.get(i);
                AutoBuyItem item = this.ruleItems.get(i);
                if (CsAutoBuyPanel.hit(mx, my, b[4], b[5], b[6], b[7])) {
                    if (btn == 0) {
                        this.commitPriceEdit();
                        this.editingPriceItem = item;
                        this.priceDraft = String.valueOf(item.getBuyPrice());
                    }
                    return true;
                }
                if (!CsAutoBuyPanel.hit(mx, my, b[0], b[1], b[2], b[3])) continue;
                if (btn == 1) {
                    AutoBuyManager.get().setEnabled(item, false);
                    if (this.editingPriceItem == item) {
                        this.editingPriceItem = null;
                        this.priceDraft = "";
                    }
                    return true;
                }
                if (btn != 0) continue;
                this.commitPriceEdit();
                this.editingPriceItem = item;
                this.priceDraft = String.valueOf(item.getBuyPrice());
                return true;
            }
        }
        if (btn == 0 && this.editingPriceItem != null) {
            this.commitPriceEdit();
            return true;
        }
        return false;
    }

    private boolean grabBar(double mx, double my, float[] bar, int id) {
        if (bar == null || !CsAutoBuyPanel.hit(mx, my, bar[0] - 3.0f, bar[4], bar[2] + 6.0f, bar[5])) {
            return false;
        }
        this.draggingBar = id;
        this.barGrabOffset = (float)my - bar[4];
        return true;
    }

    public boolean mouseDragged(double mx, double my) {
        float[] bar;
        if (this.draggingBar == 0) {
            return false;
        }
        switch (this.draggingBar) {
            case 1: {
                float[] fArray = this.catBar;
                break;
            }
            case 2: {
                float[] fArray = this.rulesBar;
                break;
            }
            case 3: {
                float[] fArray = this.parseBar;
                break;
            }
            default: {
                float[] fArray = bar = null;
            }
        }
        if (bar == null) {
            this.draggingBar = 0;
            return false;
        }
        float travel = Math.max(1.0f, bar[3] - bar[5]);
        float progress = Math.max(0.0f, Math.min(1.0f, ((float)my - this.barGrabOffset - bar[1]) / travel));
        switch (this.draggingBar) {
            case 1: {
                float max = Math.max(0.0f, this.contentFor(1) - this.catH);
                this.targetScrollCat = this.scrollCat = progress * max;
                break;
            }
            case 2: {
                float max = Math.max(0.0f, this.contentFor(2) - this.rulesH);
                this.targetScrollRules = this.scrollRules = progress * max;
                break;
            }
            case 3: {
                float max = Math.max(0.0f, this.parseContentH - this.parseH);
                this.targetScrollParse = this.scrollParse = progress * max;
                break;
            }
        }
        return true;
    }

    private float contentFor(int id) {
        float view;
        float[] bar = id == 1 ? this.catBar : this.rulesBar;
        float f = view = id == 1 ? this.catH : this.rulesH;
        if (bar == null || bar[5] <= 0.0f) {
            return view;
        }
        return view * view / bar[5];
    }

    private void applySettingStep(AutoBuy mod, int sid, int dir) {
        switch (sid) {
            case 1: {
                mod.adjustUpdateDelay(dir * 50);
                break;
            }
            case 2: {
                mod.adjustParseDiscount(dir);
                break;
            }
            case 3: {
                int v = ((Double)mod.getBuyDelaySetting().getValue()).intValue() + dir * 10;
                mod.getBuyDelaySetting().setValue(Double.valueOf(Math.max(50, Math.min(5000, v))));
                break;
            }
            case 4: {
                int min = ((Double)mod.getAnarchyMinSecSetting().getValue()).intValue() + dir * 5;
                int max = ((Double)mod.getAnarchyMaxSecSetting().getValue()).intValue() + dir * 5;
                mod.getAnarchyMinSecSetting().setValue(Double.valueOf(Math.max(30, Math.min(600, min))));
                mod.getAnarchyMaxSecSetting().setValue(Double.valueOf(Math.max(((Double)mod.getAnarchyMinSecSetting().getValue()).intValue() + 5, Math.min(900, max))));
                break;
            }
            case 5: {
                if (dir > 0) {
                    mod.getSpWalkSetting().setValue((Boolean)mod.getSpWalkSetting().getValue() == false);
                    break;
                }
                int b = ((Double)mod.getSpWalkBlocksSetting().getValue()).intValue() - 1;
                if (b < 2) {
                    b = 15;
                }
                mod.getSpWalkBlocksSetting().setValue(Double.valueOf(b));
                break;
            }
            case 6: {
                mod.getAutoOpenAhSetting().setValue((Boolean)mod.getAutoOpenAhSetting().getValue() == false);
                break;
            }
            case 7: {
                int r = ((Double)mod.getReparseMinutesSetting().getValue()).intValue() + dir * 5;
                mod.getReparseMinutesSetting().setValue(Double.valueOf(Math.max(0, Math.min(240, r))));
                break;
            }
            case 8: {
                mod.getAnarchySwapSetting().setValue((Boolean)mod.getAnarchySwapSetting().getValue() == false);
                break;
            }
        }
    }

    public void mouseReleased(double mx, double my, int btn) {
        this.draggingBar = 0;
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.editingPriceItem == null) {
            return false;
        }
        if (keyCode == 256) {
            this.editingPriceItem = null;
            this.priceDraft = "";
            return true;
        }
        if (keyCode == 257 || keyCode == 335) {
            this.commitPriceEdit();
            return true;
        }
        if (keyCode == 259) {
            if (!this.priceDraft.isEmpty()) {
                this.priceDraft = this.priceDraft.substring(0, this.priceDraft.length() - 1);
            }
            return true;
        }
        if (keyCode == 86 && (modifiers & 2) != 0) {
            this.appendDigits(CsAutoBuyPanel.clipboard());
            return true;
        }
        return true;
    }

    private static String clipboard() {
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            return client == null || client.keyboard == null ? "" : client.keyboard.getClipboard();
        }
        catch (Throwable ignored) {
            return "";
        }
    }

    private void appendDigits(String source) {
        if (source == null) {
            return;
        }
        for (int i = 0; i < source.length() && this.priceDraft.length() < 10; ++i) {
            char c = source.charAt(i);
            if (c < '0' || c > '9') continue;
            this.priceDraft = this.priceDraft + c;
        }
    }

    public boolean charTyped(char codePoint, int modifiers) {
        if (this.editingPriceItem == null) {
            return false;
        }
        if (codePoint >= '0' && codePoint <= '9' && this.priceDraft.length() < 10) {
            this.priceDraft = this.priceDraft + codePoint;
        }
        return true;
    }

    private void commitPriceEdit() {
        if (this.editingPriceItem == null) {
            return;
        }
        String draft = this.priceDraft.trim();
        if (!draft.isEmpty()) {
            try {
                long parsed = Long.parseLong(draft);
                AutoBuyManager.get().setBuyPrice(this.editingPriceItem, (int)Math.max(0L, Math.min(Integer.MAX_VALUE, parsed)));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        this.editingPriceItem = null;
        this.priceDraft = "";
    }

    private static String clip(String text, float maxW, float size) {
        if (text == null) {
            return "";
        }
        if (Render2D.textWidth(FONT, text, size) <= maxW) {
            return text;
        }
        String s = text;
        while (s.length() > 1 && Render2D.textWidth(FONT, s + "\u2026", size) > maxW) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "\u2026";
    }

    private static boolean hasWorld() {
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            return client != null && client.world != null && client.player != null;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    private static boolean hit(double mx, double my, float x, float y, float w, float h) {
        return mx >= (double)x && mx <= (double)(x + w) && my >= (double)y && my <= (double)(y + h);
    }

    private static AutoBuy module() {
        try {
            AutoBuy direct = AutoBuy.getInstance();
            if (direct != null) {
                return direct;
            }
            if (Manager.getModules() == null) {
                return null;
            }
            return Manager.getModules().getByType(AutoBuy.class).orElse(null);
        }
        catch (Throwable t) {
            return null;
        }
    }
}

