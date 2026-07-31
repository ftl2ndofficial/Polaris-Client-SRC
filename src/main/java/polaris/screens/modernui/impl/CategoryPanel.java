package polaris.screens.modernui.impl;

import java.awt.Color;
import net.minecraft.client.gui.Click;
import polaris.api.module.ModuleCategory;
import polaris.utils.math.MathUtils;
import polaris.utils.render.animation.modernfx.Decelerate;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CategoryPanel {
    private final Decelerate[] categoryAnimations = new Decelerate[ModuleCategory.values().length];
    private final Decelerate headerTransition = MathUtils.createAnimation(333, Direction.FORWARDS);
    private static ModuleCategory persistedCategory = ModuleCategory.COMBAT;
    private ModuleCategory previousCategory;
    private ModuleCategory selectedCategory = persistedCategory;

    public CategoryPanel() {
        int categoryAnimationMs = 220;
        for (ModuleCategory category : ModuleCategory.values()) {
            Direction direction = category == this.selectedCategory ? Direction.FORWARDS : Direction.BACKWARDS;
            this.categoryAnimations[category.ordinal()] = MathUtils.createAnimation(categoryAnimationMs, direction);
        }
    }

    public void render(float x, float y) {
        float categoryStartY = 70.0f;
        float categoryStepY = 22.5f;
        ModuleCategory[] categories = ModuleCategory.values();
        for (int i = 0; i < categories.length; ++i) {
            ModuleCategory category = categories[i];
            this.renderCategoryItem(x, y + categoryStartY + (float)i * categoryStepY, category, this.categoryProgress(category));
        }
    }

    public boolean mouseClicked(Click event, float x, float y) {
        if (event.button() != 0) {
            return false;
        }
        ModuleCategory category = this.categoryAt(event.comp_4798(), event.comp_4799(), x, y);
        if (category == null) {
            return false;
        }
        this.selectCategory(category);
        return true;
    }

    public ModuleCategory previousCategory() {
        return this.previousCategory;
    }

    public ModuleCategory selectedCategory() {
        return this.selectedCategory;
    }

    public float headerProgress() {
        return MathUtils.clamp(this.headerTransition.getOutput().floatValue(), 0.0f, 1.0f);
    }

    private void renderCategoryItem(float x, float itemY, ModuleCategory category, float animation) {
        int colorValue = Math.round(200.0f + 55.0f * animation);
        int alpha = Math.round(200.0f + 55.0f * animation);
        int color = new Color(colorValue, colorValue, colorValue, alpha).getRGB();
        float iconX = x + 22.5f;
        Render2D.text(FontType.MAINMENUSCREEN, category.icon(), iconX, itemY, 10.0f, color);
    }

    private float categoryProgress(ModuleCategory category) {
        return MathUtils.clamp(this.categoryAnimations[category.ordinal()].getOutput().floatValue(), 0.0f, 1.0f);
    }

    public boolean selectCategory(ModuleCategory category) {
        if (category == null || category == this.selectedCategory) {
            return false;
        }
        this.previousCategory = this.selectedCategory;
        this.selectedCategory = category;
        persistedCategory = category;
        this.headerTransition.setDirection(Direction.FORWARDS);
        this.headerTransition.reset();
        for (ModuleCategory entry : ModuleCategory.values()) {
            this.categoryAnimations[entry.ordinal()].setDirection(entry == this.selectedCategory ? Direction.FORWARDS : Direction.BACKWARDS);
        }
        return true;
    }

    private ModuleCategory categoryAt(double mouseX, double mouseY, float x, float y) {
        float categoryPanelX = 7.5f;
        float categoryPanelWidth = 83.0f;
        float categoryStartY = 70.0f;
        float categoryStepY = 22.5f;
        float categoryHitHeight = 14.0f;
        if (mouseX < (double)(x + categoryPanelX) || mouseX > (double)(x + categoryPanelX + categoryPanelWidth)) {
            return null;
        }
        ModuleCategory[] categories = ModuleCategory.values();
        for (int i = 0; i < categories.length; ++i) {
            float categoryY = y + categoryStartY + (float)i * categoryStepY;
            if (!(mouseY >= (double)categoryY) || !(mouseY <= (double)(categoryY + categoryHitHeight))) continue;
            return categories[i];
        }
        return null;
    }
}

