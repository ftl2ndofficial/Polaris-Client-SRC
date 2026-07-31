package polaris.screens.modernui.settings;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.utils.math.MathUtils;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class BindSettingCard
extends SettingCardComponent<BindSetting> {
    BindSettingCard(BindSetting setting) {
        super(setting);
    }

    @Override
    int order() {
        return 5;
    }

    @Override
    float height(SettingCardContext context) {
        return 15.5f + this.descriptionOffset(context, 122.0f);
    }

    @Override
    void render(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        boolean bound;
        this.markRow(cardX, y, this.height(context));
        float boxX = cardX + 147.0f;
        float boxY = y + 1.5f;
        float boxWidth = 22.5f;
        float boxHeight = 12.5f;
        this.state.box(boxX, boxY, boxWidth, boxHeight);
        this.renderNameAndDescription(graphics, context, cardX + 10.0f, y, 122.0f, 122.0f);
        Render2D.rect(boxX, boxY, boxWidth, boxHeight, 2.0f, context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50));
        Render2D.outline(boxX, boxY, boxWidth, boxHeight, 2.0f, 0.15f, context.color(255, 255, 255, 255), context.color(255, 255, 255, 50), context.color(255, 255, 255, 255), context.color(255, 255, 255, 50));
        boolean bl = bound = ((BindSetting)this.setting).getValue() != null && ((KeyBind)((BindSetting)this.setting).getValue()).isBound();
        String text = context.listeningBind == this.setting ? "..." : (bound ? MathUtils.shortBind((KeyBind)((BindSetting)this.setting).getValue()) : "n/a");
        int textColor = bound || context.listeningBind == this.setting ? context.color(225, 225, 225, 255) : context.color(128, 128, 128, 255);
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, text, 6.0f);
        Render2D.text(FontType.SEMIBOLD, text, boxX + (boxWidth - textWidth) * 0.5f, y + 4.5f, 6.0f, textColor);
        Render2D.text(FontType.GUI_ICONS, "L", boxX - 10.0f, y + 4.0f, 9.0f, context.color(128, 128, 128, 255));
    }

    @Override
    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        if (!context.inside(event.comp_4798(), event.comp_4799(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
            return false;
        }
        if (event.button() == 1) {
            ((BindSetting)this.setting).setValue(KeyBind.NONE);
        } else {
            context.listeningBind = (BindSetting)this.setting;
        }
        context.activeColor = null;
        return true;
    }
}

