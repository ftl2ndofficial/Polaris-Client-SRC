package polaris.screens.csgui;

import java.util.List;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import polaris.utils.cosmetics.CosmeticEntry;
import polaris.utils.cosmetics.CosmeticsRepository;
import polaris.utils.cosmetics.FiguraBridge;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsCosmeticsPanel {
    private static final FontType FONT = FontType.INTER_SEMI;
    private static final int COLUMNS = 3;
    private static final float CARD_H = 42.0f;
    private static final float GAP = 4.0f;
    private static final float TAB_H = 17.0f;
    private static final float HEADER_H = 44.0f;
    private static final float PREVIEW_GAP = 6.0f;
    private final CosmeticEntry.Kind[] tabs = CosmeticEntry.Kind.values();
    private CosmeticEntry.Kind tab = CosmeticEntry.Kind.MODEL;
    private float gridW;
    private CosmeticEntry hovered;
    private CosmeticEntry selected;
    private float scroll;
    private float maxScroll;
    private float viewX;
    private float viewY;
    private float viewW;
    private float viewH;
    private float listTop;
    private final float[] tabX = new float[CosmeticEntry.Kind.values().length];
    private final float[] tabW = new float[CosmeticEntry.Kind.values().length];
    private float tabY;
    private float clearX;
    private float clearY;
    private float clearW;
    private float clearH;
    private String status = "";
    private long statusUntil;
    private boolean statusOk;

    public float getScroll() {
        return this.scroll;
    }

    public void setScroll(float value) {
        this.scroll = Math.max(0.0f, value);
    }

    public void reset() {
        this.scroll = 0.0f;
        this.hovered = null;
        this.selected = null;
        CosmeticsRepository.rescan();
    }

    public boolean mouseScrolled(double amount) {
        if (this.maxScroll <= 0.0f) {
            return false;
        }
        this.scroll = Math.max(0.0f, Math.min(this.maxScroll, this.scroll - (float)amount * 18.0f));
        return true;
    }

    public void render(DrawContext g, float x, float y, float w, float h, float alpha, float scale, int accent, int mx, int my) {
        this.viewX = x;
        this.viewY = y;
        this.viewW = w;
        this.viewH = h;
        int a = Math.round(255.0f * alpha);
        int text = ColorUtil.rgba(210, 214, 222, a);
        int dim = ColorUtil.rgba(120, 124, 136, a);
        Render2D.text(FONT, "\u041a\u043e\u0441\u043c\u0435\u0442\u0438\u043a\u0430", x + 3.0f, y + 2.0f, 9.0f, text);
        String subtitle = FiguraBridge.isAvailable() ? "\u0410\u0432\u0430\u0442\u0430\u0440\u044b \u0438\u0437 Polaris/cosmetics" : "Figura \u043d\u0435 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u0430 \u2014 \u0430\u0432\u0430\u0442\u0430\u0440\u044b \u043d\u0435 \u043f\u0440\u0438\u043c\u0435\u043d\u044f\u0442\u0441\u044f";
        Render2D.text(FONT, subtitle, x + 3.0f, y + 14.0f, 9.0f, FiguraBridge.isAvailable() ? dim : ColorUtil.rgba(220, 150, 120, a));
        this.tabY = y + 26.0f;
        float tx = x + 3.0f;
        for (int i = 0; i < this.tabs.length; ++i) {
            String label = this.tabs[i].tabName();
            float labelW = Render2D.textWidth(FONT, label, 8.0f);
            this.tabW[i] = labelW + 16.0f;
            this.tabX[i] = tx;
            boolean active = this.tabs[i] == this.tab;
            boolean hover = CsCosmeticsPanel.hit(mx, my, tx, this.tabY, this.tabW[i], 17.0f);
            int fill = active ? ColorUtil.withAlpha(accent, Math.round(60.0f * alpha)) : ColorUtil.rgba(255, 255, 255, Math.round((float)(hover ? 16 : 8) * alpha));
            Render2D.rect(tx, this.tabY, this.tabW[i], 17.0f, 5.0f, fill);
            if (active) {
                Render2D.outline(tx, this.tabY, this.tabW[i], 17.0f, 5.0f, 0.9f, ColorUtil.withAlpha(accent, Math.round(150.0f * alpha)));
            }
            Render2D.text(FONT, label, tx + 8.0f, this.tabY + 4.5f, 8.0f, active ? text : dim);
            tx += this.tabW[i] + 4.0f;
        }
        String clearLabel = "\u0421\u043d\u044f\u0442\u044c";
        this.clearW = Render2D.textWidth(FONT, clearLabel, 8.0f) + 16.0f;
        this.clearH = 17.0f;
        this.clearX = x + w - this.clearW;
        this.clearY = this.tabY;
        boolean clearHover = CsCosmeticsPanel.hit(mx, my, this.clearX, this.clearY, this.clearW, this.clearH);
        Render2D.rect(this.clearX, this.clearY, this.clearW, this.clearH, 5.0f, ColorUtil.rgba(255, 255, 255, Math.round((float)(clearHover ? 18 : 9) * alpha)));
        Render2D.text(FONT, clearLabel, this.clearX + 8.0f, this.clearY + (this.clearH - 8.0f) * 0.5f, 8.0f, text);
        if (!this.status.isEmpty() && System.currentTimeMillis() < this.statusUntil) {
            int color = this.statusOk ? ColorUtil.rgba(140, 210, 160, a) : ColorUtil.rgba(220, 130, 130, a);
            Render2D.text(FONT, this.status, x + 3.0f, y + 44.0f - 6.0f, 7.5f, color);
        }
        this.listTop = y + 44.0f + 4.0f;
        float listH = Math.max(20.0f, h - (this.listTop - y));
        this.gridW = (w - 6.0f) * 0.5f;
        float previewX = x + this.gridW + 6.0f;
        float previewW = w - this.gridW - 6.0f;
        List<CosmeticEntry> list = CosmeticsRepository.of(this.tab);
        this.hovered = null;
        if (list.isEmpty()) {
            Render2D.text(FONT, this.emptyText(), x + 3.0f, this.listTop + 6.0f, 8.5f, dim);
            this.maxScroll = 0.0f;
            this.renderPreview(g, previewX, this.listTop, previewW, listH, alpha, accent, mx, my);
            return;
        }
        float cardW = (this.gridW - 8.0f) / 3.0f;
        int rows = (list.size() + 3 - 1) / 3;
        float contentH = (float)rows * 42.0f + (float)Math.max(0, rows - 1) * 4.0f;
        this.maxScroll = Math.max(0.0f, contentH - listH);
        this.scroll = Math.min(this.scroll, this.maxScroll);
        Render2D.pushScissor(null, x, this.listTop, this.gridW, listH);
        for (int i = 0; i < list.size(); ++i) {
            float cx = x + (float)(i % 3) * (cardW + 4.0f);
            float cy = this.listTop + (float)(i / 3) * 46.0f - this.scroll;
            if (cy + 42.0f < this.listTop || cy > this.listTop + listH) continue;
            this.drawCard(list.get(i), cx, cy, cardW, alpha, accent, mx, my);
        }
        Render2D.popScissor(null);
        this.renderPreview(g, previewX, this.listTop, previewW, listH, alpha, accent, mx, my);
    }

    private void renderPreview(DrawContext g, float x, float y, float w, float h, float alpha, int accent, int mx, int my) {
        int a = Math.round(255.0f * alpha);
        Render2D.rect(x, y, w, h, 8.0f, ColorUtil.rgba(14, 15, 20, Math.round(190.0f * alpha)));
        Render2D.outline(x, y, w, h, 8.0f, 0.9f, ColorUtil.rgba(255, 255, 255, Math.round(12.0f * alpha)));
        CosmeticEntry applied = CosmeticsRepository.byId(FiguraBridge.appliedId());
        CosmeticEntry shown = this.hovered != null ? this.hovered : (this.selected != null ? this.selected : applied);
        float pad = 8.0f;
        float captionH = 26.0f;
        float box = Math.min(w - pad * 2.0f, h - pad * 2.0f - captionH);
        float boxX = x + (w - box) * 0.5f;
        float boxY = y + pad;
        if (!this.renderPlayerModel(g, boxX, boxY, box, mx, my)) {
            this.drawThumb(shown, boxX, boxY, box, alpha, a);
        } else if (shown != null && shown != applied) {
            float inset = box * 0.3f;
            float insetX = boxX + box - inset - 4.0f;
            float insetY = boxY + 4.0f;
            this.drawThumb(shown, insetX, insetY, inset, alpha, a);
            Render2D.outline(insetX, insetY, inset, inset, 5.0f, 0.9f, ColorUtil.rgba(255, 255, 255, Math.round(22.0f * alpha)));
        }
        if (shown == null) {
            String hint = applied == null ? "\u0410\u0432\u0430\u0442\u0430\u0440 \u043d\u0435 \u043d\u0430\u0434\u0435\u0442" : "\u041d\u0430\u0432\u0435\u0434\u0438 \u043d\u0430 \u043c\u043e\u0434\u0435\u043b\u044c";
            float hintW = Render2D.textWidth(FONT, hint, 8.0f);
            Render2D.text(FONT, hint, x + (w - hintW) * 0.5f, boxY + box + 7.0f, 8.0f, ColorUtil.rgba(110, 114, 126, a));
            return;
        }
        String name = this.trim(shown.displayName(), w - pad * 2.0f, 8.5f);
        float nameW = Render2D.textWidth(FONT, name, 8.5f);
        Render2D.text(FONT, name, x + (w - nameW) * 0.5f, boxY + box + 7.0f, 8.5f, ColorUtil.rgba(215, 219, 228, a));
        boolean isApplied = FiguraBridge.isApplied(shown);
        String state = isApplied ? "\u043d\u0430\u0434\u0435\u0442\u043e" : shown.kind().tabName();
        float stateW = Render2D.textWidth(FONT, state, 7.5f);
        Render2D.text(FONT, state, x + (w - stateW) * 0.5f, boxY + box + 18.0f, 7.5f, isApplied ? ColorUtil.withAlpha(accent, a) : ColorUtil.rgba(110, 114, 126, a));
    }

    private boolean renderPlayerModel(DrawContext g, float x, float y, float box, int mx, int my) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (g == null || mc == null || mc.player == null || box < 8.0f) {
            return false;
        }
        int x1 = Math.round(x);
        int y1 = Math.round(y);
        int x2 = Math.round(x + box);
        int y2 = Math.round(y + box);
        int scale = Math.max(8, Math.round(box * 0.42f));
        try {
            InventoryScreen.drawEntity((DrawContext)g, (int)x1, (int)y1, (int)x2, (int)y2, (int)scale, (float)0.0625f, (float)mx, (float)my, (LivingEntity)mc.player);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private void drawThumb(CosmeticEntry entry, float x, float y, float size, float alpha, int a) {
        Identifier preview;
        Identifier identifier2 = preview = entry == null ? null : CosmeticsRepository.preview(entry);
        if (preview != null) {
            Render2D.image(preview.toString(), x, y, size, size, 5.0f, ColorUtil.rgba(255, 255, 255, a));
            return;
        }
        Render2D.rect(x, y, size, size, 5.0f, ColorUtil.rgba(255, 255, 255, Math.round(10.0f * alpha)));
        if (size > 40.0f) {
            String none = "\u043d\u0435\u0442 \u043f\u0440\u0435\u0432\u044c\u044e";
            float noneW = Render2D.textWidth(FONT, none, 7.5f);
            Render2D.text(FONT, none, x + (size - noneW) * 0.5f, y + size * 0.5f - 4.0f, 7.5f, ColorUtil.rgba(110, 114, 126, a));
        }
    }

    private void drawCard(CosmeticEntry entry, float x, float y, float w, float alpha, int accent, int mx, int my) {
        boolean applied;
        int a = Math.round(255.0f * alpha);
        boolean hover = CsCosmeticsPanel.hit(mx, my, x, y, w, 42.0f);
        if (hover) {
            this.hovered = entry;
        }
        boolean marked = (applied = FiguraBridge.isApplied(entry)) || entry == this.selected;
        Render2D.rect(x, y, w, 42.0f, 6.0f, ColorUtil.rgba(18, 19, 25, Math.round((float)(hover ? 235 : 210) * alpha)));
        Render2D.outline(x, y, w, 42.0f, 6.0f, 0.9f, marked ? ColorUtil.withAlpha(accent, Math.round((float)(applied ? 175 : 95) * alpha)) : ColorUtil.rgba(255, 255, 255, Math.round(14.0f * alpha)));
        float thumb = 28.0f;
        float thumbX = x + (w - thumb) * 0.5f;
        Identifier preview = CosmeticsRepository.preview(entry);
        if (preview != null) {
            Render2D.image(preview.toString(), thumbX, y + 3.0f, thumb, thumb, 4.0f, ColorUtil.rgba(255, 255, 255, a));
        } else {
            Render2D.rect(thumbX, y + 3.0f, thumb, thumb, 4.0f, ColorUtil.rgba(255, 255, 255, Math.round(10.0f * alpha)));
        }
        String name = this.trim(entry.displayName(), w - 4.0f, 6.5f);
        float nameW = Render2D.textWidth(FONT, name, 6.5f);
        Render2D.text(FONT, name, x + (w - nameW) * 0.5f, y + 42.0f - 9.0f, 6.5f, applied ? ColorUtil.withAlpha(accent, a) : ColorUtil.rgba(205, 209, 218, a));
    }

    public boolean mouseClicked(double mx, double my, int button) {
        if (button != 0) {
            return false;
        }
        for (int i = 0; i < this.tabs.length; ++i) {
            if (!CsCosmeticsPanel.hit(mx, my, this.tabX[i], this.tabY, this.tabW[i], 17.0f)) continue;
            if (this.tab != this.tabs[i]) {
                this.tab = this.tabs[i];
                this.scroll = 0.0f;
                this.selected = null;
            }
            return true;
        }
        if (CsCosmeticsPanel.hit(mx, my, this.clearX, this.clearY, this.clearW, this.clearH)) {
            boolean ok = FiguraBridge.clear();
            this.setStatus(ok ? "\u0410\u0432\u0430\u0442\u0430\u0440 \u0441\u043d\u044f\u0442" : "Figura \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430", ok);
            return true;
        }
        List<CosmeticEntry> list = CosmeticsRepository.of(this.tab);
        if (list.isEmpty()) {
            return false;
        }
        float cardW = (this.gridW - 8.0f) / 3.0f;
        float listH = Math.max(20.0f, this.viewH - (this.listTop - this.viewY));
        if (my < (double)this.listTop || my > (double)(this.listTop + listH) || mx > (double)(this.viewX + this.gridW)) {
            return false;
        }
        for (int i = 0; i < list.size(); ++i) {
            CosmeticEntry entry;
            float cx = this.viewX + (float)(i % 3) * (cardW + 4.0f);
            float cy = this.listTop + (float)(i / 3) * 46.0f - this.scroll;
            if (!CsCosmeticsPanel.hit(mx, my, cx, cy, cardW, 42.0f)) continue;
            this.selected = entry = list.get(i);
            if (FiguraBridge.isApplied(entry)) {
                boolean ok = FiguraBridge.clear();
                this.setStatus(ok ? "\u0410\u0432\u0430\u0442\u0430\u0440 \u0441\u043d\u044f\u0442" : "Figura \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430", ok);
            } else {
                boolean ok = FiguraBridge.apply(entry);
                this.setStatus((String)(ok ? entry.displayName() + " \u043d\u0430\u0434\u0435\u0442" : "Figura \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430"), ok);
            }
            return true;
        }
        return false;
    }

    private String emptyText() {
        if (!CosmeticsRepository.directory().toFile().isDirectory()) {
            return "\u041f\u0430\u043f\u043a\u0430 Polaris/cosmetics \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430";
        }
        return "\u041d\u0435\u0442 \u0430\u0432\u0430\u0442\u0430\u0440\u043e\u0432 \u0432 \u044d\u0442\u043e\u0439 \u0432\u043a\u043b\u0430\u0434\u043a\u0435";
    }

    private void setStatus(String message, boolean ok) {
        this.status = message;
        this.statusOk = ok;
        this.statusUntil = System.currentTimeMillis() + 2500L;
    }

    private String trim(String value, float maxWidth, float size) {
        if (Render2D.textWidth(FONT, value, size) <= maxWidth) {
            return value;
        }
        String cut = value;
        while (cut.length() > 1 && Render2D.textWidth(FONT, cut + "\u2026", size) > maxWidth) {
            cut = cut.substring(0, cut.length() - 1);
        }
        return cut + "\u2026";
    }

    private static boolean hit(double mx, double my, float x, float y, float w, float h) {
        return mx >= (double)x && mx <= (double)(x + w) && my >= (double)y && my <= (double)(y + h);
    }
}

