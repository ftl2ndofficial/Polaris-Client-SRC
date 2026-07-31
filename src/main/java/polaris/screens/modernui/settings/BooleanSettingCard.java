package polaris.screens.modernui.settings;

import java.awt.Color;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.BooleanSetting;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class BooleanSettingCard
extends SettingCardComponent<BooleanSetting> {
    BooleanSettingCard(BooleanSetting setting) {
        super(setting);
    }

    @Override
    int order() {
        return 3;
    }

    @Override
    float height(SettingCardContext context) {
        return 14.0f + this.descriptionOffset(context, 132.0f);
    }

    @Override
    void render(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        this.markRow(cardX, y, this.height(context));
        this.state.booleanAnimation.setDirection((Boolean)((BooleanSetting)this.setting).getValue() != false ? Direction.FORWARDS : Direction.BACKWARDS);
        float animation = context.clamp(this.state.booleanAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        float boxX = cardX + 157.0f;
        float boxY = y + 1.0f;
        this.state.box(boxX, boxY, 12.5f, 12.5f);
        this.renderNameAndDescription(graphics, context, cardX + 10.0f, y, 132.0f, 132.0f);
        Render2D.rect(boxX, boxY, 12.5f, 12.5f, 2.0f, context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50));
        if (animation > 0.01f) {
            Render2D.rect(boxX, boxY, 12.5f, 12.5f, 2.0f, context.withAlpha(new Color(145, 115, 185, 250), animation), context.withAlpha(new Color(195, 135, 195, 250), animation), context.withAlpha(new Color(145, 115, 185, 250), animation), context.withAlpha(new Color(125, 105, 145, 250), animation));
        }
        int iconColor = Math.round(128.0f + 127.0f * animation);
        Render2D.text(FontType.MAINMENUSCREEN, "Z", boxX - 10.0f, boxY + 3.0f, 8.0f, context.color(128, 128, 128, 255));
        Render2D.text(FontType.MAINMENUSCREEN, "F", boxX + 2.5f, boxY + 3.0f, 8.0f, context.color(iconColor, iconColor, iconColor, 255));
    }

    @Override
    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        if (event.button() != 0 || !context.inside(event.comp_4798(), event.comp_4799(), this.state.rowX, this.state.rowY - 4.0f, this.state.rowWidth, this.state.rowHeight + 4.0f)) {
            return false;
        }
        ((BooleanSetting)this.setting).setValue((Boolean)((BooleanSetting)this.setting).getValue() == false);
        context.activeColor = null;
        return true;
    }
}

