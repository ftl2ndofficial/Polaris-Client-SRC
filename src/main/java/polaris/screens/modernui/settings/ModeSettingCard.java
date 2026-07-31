package polaris.screens.modernui.settings;

import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.ModeSetting;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class ModeSettingCard
extends SettingCardComponent<ModeSetting> {
    ModeSettingCard(ModeSetting setting) {
        super(setting);
    }

    @Override
    int order() {
        return 0;
    }

    @Override
    float height(SettingCardContext context) {
        this.state.expandAnimation.setDirection(this.state.expanded ? Direction.FORWARDS : Direction.BACKWARDS);
        return 33.0f + this.descriptionOffset(context, 158.0f) + (float)((ModeSetting)this.setting).getModes().size() * 15.0f * context.clamp(this.state.expandAnimation.getOutput().floatValue(), 0.0f, 1.0f);
    }

    @Override
    float layoutHeight(SettingCardContext context) {
        return 33.0f + this.descriptionOffset(context, 158.0f);
    }

    @Override
    void render(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        this.markRow(cardX, y, this.height(context));
        this.state.expandAnimation.setDirection(this.state.expanded ? Direction.FORWARDS : Direction.BACKWARDS);
        List<String> descriptionLines = this.descriptionLines(context, 158.0f);
        float descriptionOffset = this.descriptionOffset(descriptionLines.size());
        float boxX = cardX + 8.0f;
        float boxY = y + 10.0f + descriptionOffset;
        float boxWidth = 162.0f;
        float boxHeight = 17.0f;
        this.state.box(boxX, boxY, boxWidth, boxHeight);
        Render2D.text(FontType.SEMIBOLD, ((ModeSetting)this.setting).getName(), cardX + 10.0f, y + 1.5f, 6.0f, context.color(225, 225, 225, 255));
        if (!descriptionLines.isEmpty()) {
            context.renderWrappedText(graphics, FontType.SEMIBOLD, descriptionLines, cardX + 10.0f, y + 8.5f, 158.0f, 5.0f, 5.5f, new Color(145, 145, 145, 190).getRGB());
        }
        Render2D.rect(boxX, boxY, boxWidth, boxHeight, 4.0f, context.color(125, 126, 123, 50), context.color(115, 116, 113, 50), context.color(115, 116, 113, 50), context.color(125, 126, 123, 50));
        Render2D.outline(boxX, boxY, boxWidth, boxHeight, 4.0f, 0.15f, context.color(255, 255, 255, 255), context.color(255, 255, 255, 50), context.color(255, 255, 255, 255), context.color(255, 255, 255, 50));
        context.renderClippedText(graphics, FontType.SEMIBOLD, (String)((ModeSetting)this.setting).getValue(), boxX + 14.0f, boxY + 5.5f, boxWidth - 31.0f, 5.5f, new Color(255, 255, 255, 255).getRGB());
        float arrowAnimation = context.clamp(this.state.expandAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        float arrowX = boxX + boxWidth - 12.0f;
        float arrowY = boxY + 6.0f;
        float arrowSize = 6.0f;
        float arrowWidth = Render2D.textWidth(FontType.MAINMENUSCREEN, "0", arrowSize);
        Render2D.text(FontType.MAINMENUSCREEN, "0", arrowX, arrowY, arrowSize, context.color(161, 162, 167, 255), 180.0f * arrowAnimation, arrowX + arrowWidth * 0.5f, arrowY + arrowSize * 0.5f);
        Render2D.text(FontType.CATEGORY_ICONS, "l", boxX + 4.0f, boxY + 4.5f, 8.0f, context.color(161, 162, 167, 255));
    }

    @Override
    void renderOverlay(DrawContext graphics, SettingCardContext context) {
        float animation = context.clamp(this.state.expandAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        if (!this.state.visible || animation <= 0.01f) {
            return;
        }
        float optionHeight = 15.0f;
        float popupHeight = (float)((ModeSetting)this.setting).getModes().size() * optionHeight * animation;
        float popupY = this.state.boxY + this.state.boxHeight + 1.0f;
        this.state.options(this.state.boxX, popupY, this.state.boxWidth, optionHeight, ((ModeSetting)this.setting).getModes().size());
        Render2D.rect(this.state.boxX, popupY, this.state.boxWidth, popupHeight, 5.0f, context.color(125, 126, 123, 50), context.color(115, 116, 113, 50), context.color(115, 116, 113, 50), context.color(125, 126, 123, 50));
        Render2D.outline(this.state.boxX, popupY, this.state.boxWidth, popupHeight, 5.0f, 0.15f, context.color(255, 255, 255, 255), context.color(255, 255, 255, 50), context.color(255, 255, 255, 255), context.color(255, 255, 255, 50));
        Render2D.pushScissor(graphics, this.state.boxX, popupY, this.state.boxWidth, popupHeight);
        float y = popupY;
        for (String mode : ((ModeSetting)this.setting).getModes()) {
            boolean selected = ((ModeSetting)this.setting).isSelected(mode);
            int alpha = Math.round((selected ? 255.0f : 155.0f) * animation);
            context.renderClippedText(graphics, FontType.SEMIBOLD, mode, this.state.boxX + 14.0f, y + 5.5f, this.state.boxWidth - 23.0f, 5.5f, new Color(245, 245, 245, alpha).getRGB());
            Render2D.text(FontType.CATEGORY_ICONS, "l", this.state.boxX + 4.0f, y + 4.5f, 8.0f, context.color(245, 245, 245, alpha));
            if (((ModeSetting)this.setting).isSelected(mode)) {
                Render2D.text(FontType.MAINMENUSCREEN, "F", this.state.boxX + this.state.boxWidth - 12.0f, y + 4.5f, 6.0f, context.color(245, 245, 245, alpha));
            }
            y += optionHeight;
        }
        Render2D.popScissor(graphics);
    }

    @Override
    boolean mouseClickedOverlay(Click event, SettingCardContext context) {
        if (event.button() != 0 || !this.state.visible || !this.state.expanded) {
            return false;
        }
        if (!context.inside(event.comp_4798(), event.comp_4799(), this.state.optionX, this.state.optionY, this.state.optionWidth, this.state.optionHeight * (float)this.state.optionCount)) {
            return false;
        }
        int index = (int)((event.comp_4799() - (double)this.state.optionY) / (double)this.state.optionHeight);
        if (index >= 0 && index < ((ModeSetting)this.setting).getModes().size()) {
            ((ModeSetting)this.setting).setValue(((ModeSetting)this.setting).getModes().get(index));
            this.state.expanded = false;
            return true;
        }
        return false;
    }

    @Override
    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        if (context.inside(event.comp_4798(), event.comp_4799(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
            this.state.expanded = !this.state.expanded;
            context.activeColor = null;
            return true;
        }
        return false;
    }

    @Override
    protected boolean hasDescription() {
        return ((ModeSetting)this.setting).shouldRenderDescription() && super.hasDescription();
    }
}

