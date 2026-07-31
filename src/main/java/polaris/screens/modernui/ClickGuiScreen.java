package polaris.screens.modernui;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.ModuleManager;
import polaris.manager.Manager;
import polaris.screens.modernui.impl.CategoryPanel;
import polaris.screens.modernui.impl.Header;
import polaris.screens.modernui.impl.PanelBackground;
import polaris.screens.modernui.impl.SearchHandler;
import polaris.screens.modernui.impl.WorldAnimation;
import polaris.utils.math.MathUtils;
import polaris.utils.render.animation.modernfx.Decelerate;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.ui.Render2D;

public final class ClickGuiScreen
extends Screen
implements WorldAnimation.DetachedPanel {
    private static final int OPEN_ANIMATION_MS = 250;
    private static final float OPEN_SCALE_START = 0.96f;
    private static final float BACKGROUND_DIM_MAX_ALPHA = 100.0f;
    private static final float MIN_PANEL_WIDTH = 520.0f;
    private static final float MIN_PANEL_HEIGHT = 380.0f;
    private static final float MAX_PANEL_WIDTH = 900.0f;
    private static final float MAX_PANEL_HEIGHT = 650.0f;
    private final PanelBackground background = new PanelBackground();
    private final Header header = new Header();
    private final CategoryPanel categoryPanel = new CategoryPanel();
    private final SearchHandler searchHandler = new SearchHandler();
    private final Decelerate openAnimation = MathUtils.createAnimation(250, Direction.FORWARDS);
    private boolean closing;

    public ClickGuiScreen() {
        super((Text)Text.literal((String)"ClickGui"));
    }

    protected void init() {
        super.init();
        this.closing = false;
        WorldAnimation.stop();
        this.openAnimation.setDirection(Direction.FORWARDS);
        this.openAnimation.reset();
    }

    public void render(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        float progress = this.openProgress();
        Render2D.beginFrame(graphics);
        this.renderBackgroundDim(progress, this.width, this.height);
        Render2D.flush();
        graphics.createNewRootLayer();
        Render2D.beginFrame(graphics);
        float scale = 0.96f + 0.04000002f * progress;
        float centerX = (float)this.width * 0.5f;
        float centerY = (float)this.height * 0.5f;
        graphics.getMatrices().pushMatrix();
        graphics.getMatrices().translate(centerX, centerY);
        graphics.getMatrices().scale(scale, scale);
        graphics.getMatrices().translate(-centerX, -centerY);
        this.renderContent(graphics, mouseX, mouseY);
        Render2D.flush();
        graphics.getMatrices().popMatrix();
    }

    @Override
    public void renderDetachedBackground(DrawContext graphics, float progress, float screenWidth, float screenHeight) {
        Render2D.beginFrame(graphics);
        this.renderBackgroundDim(progress, screenWidth, screenHeight);
        Render2D.flush();
    }

    @Override
    public void renderDetached(DrawContext graphics, float partialTick) {
        graphics.createNewRootLayer();
        Render2D.beginFrame(graphics);
        this.renderContent(graphics, Integer.MIN_VALUE, Integer.MIN_VALUE);
        Render2D.flush();
    }

    private void renderBackgroundDim(float progress, float screenWidth, float screenHeight) {
        float alpha = 100.0f * this.clamp(progress, 0.0f, 1.0f);
        if (alpha <= 0.5f) {
            return;
        }
        Render2D.rect(-5.0f, -5.0f, screenWidth + 10.0f, screenHeight + 10.0f, 0.0f, new Color(0, 0, 0, Math.round(alpha)).getRGB());
    }

    private void renderContent(DrawContext graphics, int mouseX, int mouseY) {
        float panelWidth = Math.max(520.0f, (float)this.width * 0.65f);
        float panelHeight = Math.max(380.0f, (float)this.height * 0.7f);
        panelWidth = Math.min(panelWidth, 900.0f);
        panelHeight = Math.min(panelHeight, 650.0f);
        float x = ((float)this.width - panelWidth) * 0.5f;
        float y = ((float)this.height - panelHeight) * 0.5f;
        this.searchHandler.updateAnimations();
        this.background.render(graphics, x, y, panelWidth, panelHeight, this.categoryPanel.selectedCategory(), !this.normalizeSearch(this.searchHandler.getSearchText()).isEmpty(), this.currentModules(), mouseX, mouseY);
        Render2D.beginFrame(graphics);
        this.header.render(graphics, x, y, panelWidth, this.categoryPanel.previousCategory(), this.categoryPanel.selectedCategory(), this.categoryPanel.headerProgress(), this.searchHandler);
        this.categoryPanel.render(x, y);
    }

    public boolean keyPressed(KeyInput event) {
        if (this.closing) {
            return false;
        }
        if (this.searchHandler.isSearchActive() && this.searchHandler.handleSearchKey(event)) {
            return true;
        }
        if (this.background.keyPressed(event)) {
            return true;
        }
        if (event.comp_4795() == 345 || event.comp_4795() == 256) {
            this.close();
            return true;
        }
        return super.keyPressed(event);
    }

    public boolean charTyped(CharInput event) {
        if (this.closing) {
            return false;
        }
        if (this.searchHandler.isSearchActive() && this.searchHandler.handleSearchChar(event)) {
            return true;
        }
        if (this.background.charTyped(event)) {
            return true;
        }
        return super.charTyped(event);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        if (this.closing) {
            return false;
        }
        float panelWidth = Math.max(520.0f, (float)this.width * 0.65f);
        float panelHeight = Math.max(380.0f, (float)this.height * 0.7f);
        panelWidth = Math.min(panelWidth, 900.0f);
        panelHeight = Math.min(panelHeight, 650.0f);
        float x = ((float)this.width - panelWidth) * 0.5f;
        float y = ((float)this.height - panelHeight) * 0.5f;
        boolean searchHovered = this.header.isSearchBoxHovered(event.comp_4798(), event.comp_4799(), x, y);
        if (event.button() == 0 && searchHovered) {
            this.searchHandler.setSearchActive(true);
            return true;
        }
        if (this.searchHandler.isSearchActive() && !searchHovered) {
            this.searchHandler.setSearchActive(false);
        }
        if (this.background.mouseClicked(event, doubled)) {
            return true;
        }
        if (this.categoryPanel.mouseClicked(event, x, y)) {
            return true;
        }
        return super.mouseClicked(event, doubled);
    }

    public boolean mouseReleased(Click event) {
        if (this.closing) {
            return false;
        }
        if (this.background.mouseReleased(event)) {
            return true;
        }
        return super.mouseReleased(event);
    }

    public boolean mouseDragged(Click event, double dragX, double dragY) {
        if (this.closing) {
            return false;
        }
        if (this.background.mouseDragged(event, dragX, dragY)) {
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (this.closing) {
            return false;
        }
        if (this.background.mouseScrolled(mouseX, mouseY, scrollX, scrollY)) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    public boolean shouldPause() {
        return false;
    }

    public void close() {
        if (this.closing) {
            return;
        }
        this.closing = true;
        float progress = this.openProgress();
        WorldAnimation.start(this, progress, progress);
        this.client.setScreen(null);
    }

    private List<Module> currentModules() {
        String query = this.normalizeSearch(this.searchHandler.getSearchText());
        if (query.isEmpty()) {
            return this.modulesForCategory(this.categoryPanel.selectedCategory());
        }
        ModuleManager manager = Manager.getModules();
        if (manager == null) {
            return List.of();
        }
        ArrayList<Module> filtered = new ArrayList<Module>();
        for (Module module : manager.getModules()) {
            if (module.isHidden() || !this.normalizeSearch(module.getName()).contains(query)) continue;
            filtered.add(module);
        }
        return filtered;
    }

    private List<Module> modulesForCategory(ModuleCategory category) {
        ModuleManager manager = Manager.getModules();
        if (manager == null || category == null) {
            return List.of();
        }
        ArrayList<Module> result = new ArrayList<Module>();
        for (Module module : manager.getByCategory(category)) {
            if (module.isHidden()) continue;
            result.add(module);
        }
        return result;
    }

    private float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private String normalizeSearch(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
    }

    private float openProgress() {
        return this.clamp(this.openAnimation.getOutput().floatValue(), 0.0f, 1.0f);
    }
}

