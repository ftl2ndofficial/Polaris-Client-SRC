package polaris.api.drag.core;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import polaris.api.drag.core.ElementComponent;
import polaris.api.drag.core.ElementManager;
import polaris.api.drag.core.ElementScreen;
import polaris.api.drag.impl.HudTheme;
import polaris.api.module.impl.visual.Hud;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class ElementContextMenu {
    private static final float WIDTH = 118.0f;
    private static final float HEADER_H = 20.0f;
    private static final float ROW_H = 17.0f;
    private static final float PAD = 8.0f;
    private static final float ROUND = 7.0f;
    private static final float TEXT_SIZE = 7.0f;
    private static final float HEADER_TEXT_SIZE = 7.5f;
    private static final float MARK_W = 2.0f;
    private static final float SWITCH_W = 15.0f;
    private static final float SWITCH_H = 8.0f;
    private static final ElementContextMenu INSTANCE = new ElementContextMenu();
    private final List<Row> rows = new ArrayList<Row>();
    private ElementComponent target;
    private float x;
    private float y;

    private ElementContextMenu() {
    }

    public static ElementContextMenu getInstance() {
        return INSTANCE;
    }

    public boolean isOpen() {
        return this.target != null;
    }

    public ElementComponent target() {
        return this.target;
    }

    public void close() {
        this.target = null;
        this.rows.clear();
    }

    public void open(ElementComponent component, float mouseX, float mouseY, ElementScreen screen, Runnable onChanged) {
        if (component == null) {
            this.close();
            return;
        }
        this.target = component;
        this.buildRows(component, onChanged);
        float height = this.height();
        float maxX = screen != null && screen.valid() ? screen.width() - 118.0f - 2.0f : mouseX;
        float maxY = screen != null && screen.valid() ? screen.height() - height - 2.0f : mouseY;
        this.x = Math.max(2.0f, Math.min(mouseX, Math.max(2.0f, maxX)));
        this.y = Math.max(2.0f, Math.min(mouseY, Math.max(2.0f, maxY)));
    }

    private void buildRows(ElementComponent component, Runnable onChanged) {
        this.rows.clear();
        String name = component.title();
        this.rows.add(new Row("Visible", () -> ElementContextMenu.isElementVisible(name), () -> {
            ElementContextMenu.setElementVisible(name, !ElementContextMenu.isElementVisible(name));
            ElementContextMenu.run(onChanged);
        }));
        this.rows.add(new Row("Locked", component::locked, () -> {
            component.locked(!component.locked());
            ElementContextMenu.run(onChanged);
        }));
        this.rows.add(new Row("Bring to front", null, () -> {
            ElementManager.getInstance().bringToFront(component);
            ElementContextMenu.run(onChanged);
        }));
        this.rows.add(new Row("Reset position", null, () -> {
            component.resetPosition();
            ElementContextMenu.run(onChanged);
            this.close();
        }));
        this.rows.add(new Row("Reset all", null, () -> {
            ElementManager.getInstance().resetAllPositions();
            ElementContextMenu.run(onChanged);
            this.close();
        }));
    }

    private static void run(Runnable action) {
        if (action != null) {
            action.run();
        }
    }

    private float height() {
        return 20.0f + (float)this.rows.size() * 17.0f + 8.0f;
    }

    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        boolean inside;
        if (!this.isOpen()) {
            return false;
        }
        float height = this.height();
        boolean bl = inside = mouseX >= this.x && mouseX <= this.x + 118.0f && mouseY >= this.y && mouseY <= this.y + height;
        if (!inside) {
            this.close();
            return false;
        }
        if (button != 0) {
            return true;
        }
        float rowY = this.y + 20.0f;
        for (Row row : this.rows) {
            if (mouseY >= rowY && mouseY < rowY + 17.0f) {
                row.action.run();
                return true;
            }
            rowY += 17.0f;
        }
        return true;
    }

    public void render(float mouseX, float mouseY) {
        if (!this.isOpen()) {
            return;
        }
        float height = this.height();
        int accent = HudTheme.current().accentColor;
        Render2D.rect(this.x - 1.5f, this.y - 1.0f, 121.0f, height + 3.5f, 8.5f, ColorUtil.rgba(0, 0, 0, 70));
        Render2D.rect(this.x, this.y, 118.0f, height, 7.0f, ColorUtil.rgba(11, 11, 14, 247));
        Render2D.outline(this.x, this.y, 118.0f, height, 7.0f, 0.8f, ColorUtil.rgba(58, 58, 66, 240));
        Render2D.rect(this.x + 1.0f, this.y + 1.0f, 116.0f, 19.0f, 6.0f, 6.0f, 0.0f, 0.0f, ColorUtil.rgba(255, 255, 255, 10));
        Render2D.rect(this.x + 8.0f, this.y + 6.0f, 2.0f, 8.0f, 1.0f, accent);
        String title = ElementContextMenu.trim(this.target.title(), 95.0f);
        Render2D.text(FontType.BOLD, title, this.x + 8.0f + 2.0f + 5.0f, this.y + 6.25f + 0.5f, 7.5f, ColorUtil.rgba(240, 242, 248, 255));
        Render2D.rect(this.x + 8.0f, this.y + 20.0f - 0.6f, 102.0f, 0.6f, ColorUtil.rgba(58, 58, 66, 220));
        float rowY = this.y + 20.0f;
        for (Row row : this.rows) {
            boolean hovered;
            boolean bl = hovered = mouseX >= this.x && mouseX <= this.x + 118.0f && mouseY >= rowY && mouseY < rowY + 17.0f;
            if (hovered) {
                Render2D.rect(this.x + 2.0f, rowY + 1.0f, 114.0f, 15.0f, 4.0f, ColorUtil.rgba(255, 255, 255, 20));
                Render2D.rect(this.x + 2.0f, rowY + 3.5f, 2.0f, 10.0f, 1.0f, accent);
            }
            boolean toggle = row.state != null;
            boolean on = toggle && row.state.getAsBoolean();
            int textColor = hovered ? ColorUtil.rgba(242, 244, 250, 255) : ColorUtil.rgba(176, 179, 189, 255);
            Render2D.text(FontType.BOLD, row.label, this.x + 8.0f + 2.0f + 5.0f, rowY + 5.0f + 0.5f, 7.0f, textColor);
            if (toggle) {
                float switchX = this.x + 118.0f - 8.0f - 15.0f;
                float switchY = rowY + 4.5f;
                Render2D.rect(switchX, switchY, 15.0f, 8.0f, 4.0f, on ? ColorUtil.withAlpha(accent, 225) : ColorUtil.rgba(255, 255, 255, 22));
                float knob = 5.0f;
                float knobX = on ? switchX + 15.0f - knob - 1.5f : switchX + 1.5f;
                Render2D.rect(knobX, switchY + 1.5f, knob, knob, knob * 0.5f, on ? ColorUtil.rgba(250, 251, 255, 255) : ColorUtil.rgba(150, 152, 162, 255));
            }
            rowY += 17.0f;
        }
    }

    private static String trim(String text, float maxWidth) {
        if (text == null) {
            return "";
        }
        if (Render2D.textWidth(FontType.BOLD, text, 7.0f) <= maxWidth) {
            return text;
        }
        String value = text;
        while (value.length() > 1 && Render2D.textWidth(FontType.BOLD, value + "..", 7.0f) > maxWidth) {
            value = value.substring(0, value.length() - 1);
        }
        return value + "..";
    }

    private static boolean isElementVisible(String name) {
        Hud hud = Hud.getInstance();
        return hud == null || hud.isElementEnabled(name);
    }

    private static void setElementVisible(String name, boolean visible) {
        Hud hud = Hud.getInstance();
        if (hud != null) {
            hud.setElementEnabled(name, visible);
        }
    }

    private record Row(String label, BooleanSupplier state, Runnable action) {
    }
}

