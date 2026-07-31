package polaris.screens.modernui.impl;

import java.awt.Color;
import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.screens.modernui.settings.SettingCardController;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class PanelBackground {
    private final SettingCardController settings = new SettingCardController();

    public void render(DrawContext graphics, float x, float y, float panelWidth, float panelHeight, ModuleCategory category, boolean searchMode, List<Module> modules, int mouseX, int mouseY) {
        this.renderShell(x, y, panelWidth, panelHeight);
        this.settings.render(graphics, x, y, panelWidth, panelHeight, category, searchMode, modules, mouseX, mouseY);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        return this.settings.mouseClicked(event, doubled);
    }

    public boolean mouseReleased(Click event) {
        return this.settings.mouseReleased(event);
    }

    public boolean mouseDragged(Click event, double dragX, double dragY) {
        return this.settings.mouseDragged(event, dragX, dragY);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        return this.settings.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    public boolean keyPressed(KeyInput event) {
        return this.settings.keyPressed(event);
    }

    public boolean charTyped(CharInput event) {
        return this.settings.charTyped(event);
    }

    private void renderShell(float x, float y, float panelWidth, float panelHeight) {
        Render2D.blur(x, y - 0.5f, panelWidth, panelHeight, 11.0f, 50.0f, 1.5f, new Color(255, 255, 255, 255).getRGB(), new Color(255, 255, 255, 255).getRGB(), new Color(255, 255, 255, 255).getRGB(), new Color(255, 255, 255, 255).getRGB());
        Render2D.liquidGlass(x, y - 0.5f, panelWidth, panelHeight, 2.0f, 0.075f, 11.0f, new Color(255, 255, 255, 255).getRGB());
        Render2D.rect(x, y - 0.5f, panelWidth, panelHeight, 11.0f, new Color(0, 0, 0, 75).getRGB());
        float sidebarWidth = Math.max(40.0f, panelWidth * 0.1f);
        sidebarWidth = Math.min(sidebarWidth, 55.0f);
        Render2D.rect(x + 7.5f, y + 7.5f, sidebarWidth, panelHeight - 15.0f, 8.0f, new Color(255, 255, 255, 50).getRGB(), new Color(255, 255, 255, 50).getRGB(), new Color(85, 85, 85, 50).getRGB(), new Color(85, 85, 85, 50).getRGB());
        Render2D.outline(x + 7.5f, y + 7.5f, sidebarWidth, panelHeight - 15.0f, 8.0f, 0.25f, new Color(255, 255, 255, 100).getRGB(), new Color(255, 255, 255, 100).getRGB(), new Color(85, 85, 85, 150).getRGB(), new Color(85, 85, 85, 150).getRGB());
        Render2D.rect(x + 15.0f, y + 15.0f, 25.0f, 25.0f, 5.0f, new Color(128, 128, 128, 64).getRGB());
        Render2D.outline(x + 15.0f, y + 15.0f, 25.0f, 25.0f, 5.0f, 0.15f, new Color(255, 255, 255, 255).getRGB(), new Color(255, 255, 255, 5).getRGB(), new Color(255, 255, 255, 255).getRGB(), new Color(255, 255, 255, 5).getRGB());
        float logoSize = 18.0f;
        float logoWidth = Render2D.textWidth(FontType.MAINMENUSCREEN, "f", logoSize);
        Render2D.text(FontType.MAINMENUSCREEN, "f", x + 15.0f + (25.0f - logoWidth) * 0.5f, y + 16.0f + (25.0f - logoSize) * 0.5f, logoSize, new Color(255, 255, 255, 255).getRGB());
        float contentX = x + sidebarWidth + 5.5f;
        float contentWidth = panelWidth - sidebarWidth - 13.0f;
        Render2D.rect(contentX, y + 41.5f, contentWidth, panelHeight - 49.0f, 6.0f, new Color(185, 185, 185, 50).getRGB(), new Color(185, 185, 185, 50).getRGB(), new Color(85, 85, 85, 50).getRGB(), new Color(85, 85, 85, 50).getRGB());
        Render2D.outline(contentX, y + 41.5f, contentWidth, panelHeight - 49.0f, 6.0f, 0.25f, new Color(255, 255, 255, 100).getRGB(), new Color(255, 255, 255, 100).getRGB(), new Color(85, 85, 85, 150).getRGB(), new Color(85, 85, 85, 150).getRGB());
        Render2D.rect(contentX, y + 7.5f, contentWidth, 30.0f, 6.0f, new Color(185, 185, 185, 50).getRGB(), new Color(185, 185, 185, 50).getRGB(), new Color(185, 185, 185, 50).getRGB(), new Color(185, 185, 185, 50).getRGB());
        Render2D.outline(contentX, y + 7.5f, contentWidth, 30.0f, 6.0f, 0.25f, new Color(255, 255, 255, 100).getRGB(), new Color(255, 255, 255, 100).getRGB(), new Color(255, 255, 255, 100).getRGB(), new Color(255, 255, 255, 100).getRGB());
    }
}

