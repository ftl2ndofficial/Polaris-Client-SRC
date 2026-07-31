package polaris.screens.modernui.impl;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import polaris.api.module.ModuleCategory;
import polaris.screens.modernui.impl.SearchHandler;
import polaris.utils.math.MathUtils;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class Header {
    public void render(DrawContext graphics, float x, float y, float panelWidth, ModuleCategory previousCategory, ModuleCategory selectedCategory, float transition, SearchHandler searchHandler) {
        this.renderSearch(graphics, x, y, panelWidth, searchHandler);
        this.renderHeaderCategory(x, y, previousCategory, selectedCategory, transition);
    }

    private void renderSearch(DrawContext graphics, float x, float y, float panelWidth, SearchHandler searchHandler) {
        Render2D.rect(x + 287.0f, y + 29.0f, 70.0f, 0.5f, 3.0f, new Color(159, 159, 159, 75).getRGB());
        Render2D.text(FontType.ICONS, "U", x + 344.0f, y + 14.0f, 15.0f, new Color(255, 255, 255, 255).getRGB());
        this.renderSearchText(graphics, x + 289.0f, y + 16.0f, 52.0f, 18.0f, searchHandler);
    }

    private void renderSearchText(DrawContext graphics, float boxX, float boxY, float boxWidth, float boxHeight, SearchHandler searchHandler) {
        float textX = boxX;
        float textY = boxY + 3.0f;
        float textSize = 7.0f;
        String text = searchHandler.getSearchText();
        float focus = MathUtils.clamp(searchHandler.getSearchFocusAnimation(), 0.0f, 1.0f);
        if (text.isEmpty()) {
            if (searchHandler.isSearchActive()) {
                this.renderSearchCursor(textX, boxY, boxHeight, searchHandler);
            } else {
                int alpha = Math.round(255.0f * (1.0f - focus));
                if (alpha > 0) {
                    Render2D.text(FontType.SEMIBOLD, "Search", textX, textY, textSize, new Color(128, 128, 128, alpha).getRGB());
                }
            }
            return;
        }
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, text, textSize);
        searchHandler.updateSearchTextScroll(boxWidth, textWidth);
        Render2D.pushScissor(graphics, boxX, boxY, boxWidth, boxHeight);
        Render2D.text(FontType.SEMIBOLD, text, textX - searchHandler.getSearchTextScrollOffset(), textY, textSize, new Color(255, 255, 255, 255).getRGB());
        if (searchHandler.isSearchActive()) {
            this.renderSearchCursor(textX - searchHandler.getSearchTextScrollOffset() + this.cursorTextWidth(searchHandler, textSize), boxY, boxHeight, searchHandler);
        }
        Render2D.popScissor(graphics);
    }

    private void renderSearchCursor(float textAreaX, float boxY, float boxHeight, SearchHandler searchHandler) {
        float cursorAlpha = (float)(Math.sin((double)searchHandler.getSearchCursorBlink() * Math.PI * 2.0) * 0.5 + 0.5);
        if (cursorAlpha <= 0.3f) {
            return;
        }
        Render2D.rect(textAreaX, boxY + 2.0f, 0.5f, boxHeight - 8.0f, 0.0f, new Color(255, 255, 255, Math.round(255.0f * cursorAlpha)).getRGB());
    }

    private void renderHeaderCategory(float x, float y, ModuleCategory previousCategory, ModuleCategory selectedCategory, float transition) {
        float headerSlideDistance = 8.0f;
        float normalAlpha = 1.0f;
        if (previousCategory != null && transition < 1.0f && normalAlpha > 0.01f) {
            float alpha = (1.0f - transition) * normalAlpha;
            float offsetY = transition * headerSlideDistance;
            this.renderHeaderCategoryLabel(previousCategory, x + 100.0f, y + 16.0f + offsetY, alpha);
        }
        if (normalAlpha > 0.01f) {
            float currentAlpha = (previousCategory == null ? 1.0f : transition) * normalAlpha;
            float currentOffsetY = previousCategory == null ? 0.0f : (1.0f - transition) * -headerSlideDistance;
            this.renderHeaderCategoryLabel(selectedCategory, x + 100.0f, y + 16.0f + currentOffsetY, currentAlpha);
        }
    }

    private void renderHeaderCategoryLabel(ModuleCategory category, float x, float y, float alphaMultiplier) {
        if (category == null) {
            return;
        }
        int alpha = Math.round(255.0f * MathUtils.clamp(alphaMultiplier, 0.0f, 1.0f));
        if (alpha <= 0) {
            return;
        }
        int color = new Color(255, 255, 255, alpha).getRGB();
        float iconSize = 8.5f;
        float iconWidth = Render2D.textWidth(FontType.MAINMENUSCREEN, category.icon(), iconSize);
        float iconOffsetX = -37.0f;
        float iconOffsetY = 4.5f;
        Render2D.text(FontType.MAINMENUSCREEN, category.icon(), x + iconOffsetX, y + 7.5f - iconOffsetY, iconSize, color);
        Render2D.rect(x + iconWidth + 2.5f + iconOffsetX, y + 10.0f - iconOffsetY, 4.0f, 4.0f, 1.5f, color);
        Render2D.text(FontType.BOLD, category.getDisplayName(), x + iconWidth + 10.0f + iconOffsetX, y + 7.5f - iconOffsetY, 7.0f, color);
    }

    public boolean isSearchBoxHovered(double mouseX, double mouseY, float x, float y) {
        return mouseX >= (double)(x + 287.0f) && mouseX <= (double)(x + 357.0f) && mouseY >= (double)(y + 16.0f) && mouseY <= (double)(y + 34.0f);
    }

    private float cursorTextWidth(SearchHandler searchHandler, float textSize) {
        String text = searchHandler.getSearchText();
        int cursor = Math.max(0, Math.min(searchHandler.getSearchCursorPosition(), text.length()));
        return Render2D.textWidth(FontType.SEMIBOLD, text.substring(0, cursor), textSize) + 1.0f;
    }
}

