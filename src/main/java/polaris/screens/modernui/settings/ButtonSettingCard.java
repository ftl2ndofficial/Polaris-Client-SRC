package polaris.screens.modernui.settings;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.ButtonSetting;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class ButtonSettingCard
extends SettingCardComponent<ButtonSetting> {
    ButtonSettingCard(ButtonSetting setting) {
        super(setting);
    }

    @Override
    int order() {
        return 7;
    }

    @Override
    float height(SettingCardContext context) {
        return 15.5f + this.descriptionOffset(context, 126.0f);
    }

    @Override
    void render(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        this.markRow(cardX, y, this.height(context));
        float boxX = cardX + 141.0f;
        float boxY = y - 2.5f;
        float boxWidth = 28.5f;
        float boxHeight = 12.5f;
        this.state.box(boxX, boxY, boxWidth, boxHeight);
        this.renderNameAndDescription(graphics, context, cardX + 10.0f, y, 126.0f, 126.0f);
        Render2D.rect(boxX, boxY, boxWidth, boxHeight, 2.0f, context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50));
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, "Click", 6.0f);
        Render2D.text(FontType.SEMIBOLD, "Click", boxX + (boxWidth - textWidth) * 0.5f, y + 2.5f, 6.0f, context.color(225, 225, 225, 255));
    }

    @Override
    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        if (event.button() != 0 || !context.inside(event.comp_4798(), event.comp_4799(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
            return false;
        }
        ((ButtonSetting)this.setting).press();
        context.activeColor = null;
        return true;
    }
}

