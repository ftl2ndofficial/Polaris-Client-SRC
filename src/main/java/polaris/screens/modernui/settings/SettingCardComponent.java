package polaris.screens.modernui.settings;

import java.awt.Color;
import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.Setting;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.screens.modernui.settings.SettingCardState;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

abstract class SettingCardComponent<T extends Setting<?>> {
    protected final T setting;
    protected final SettingCardState state;

    SettingCardComponent(T setting) {
        this.setting = setting;
        this.state = new SettingCardState((Setting<?>)setting);
    }

    T setting() {
        return this.setting;
    }

    SettingCardState state() {
        return this.state;
    }

    boolean visible() {
        return ((Setting)this.setting).isVisible();
    }

    void hide() {
        this.state.visible = false;
    }

    void updateVisibility() {
        this.state.visibilityAnimation.setDirection(((Setting)this.setting).isVisible() ? Direction.FORWARDS : Direction.BACKWARDS);
        this.state.visibilityProgress = Math.max(0.0f, Math.min(1.0f, this.state.visibilityAnimation.getOutput().floatValue()));
    }

    boolean alive() {
        return ((Setting)this.setting).isVisible() || this.state.visibilityProgress > 0.01f;
    }

    abstract int order();

    abstract float height(SettingCardContext var1);

    float layoutHeight(SettingCardContext context) {
        return this.height(context);
    }

    float animatedHeight(SettingCardContext context) {
        return this.height(context) * this.state.visibilityProgress;
    }

    float animatedLayoutHeight(SettingCardContext context) {
        return this.layoutHeight(context) * this.state.visibilityProgress;
    }

    void renderAnimated(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        float progress = this.state.visibilityProgress;
        if (progress <= 0.01f) {
            return;
        }
        float height = this.height(context);
        float visibleHeight = Math.max(0.0f, height * progress);
        float offsetY = (1.0f - progress) * -5.0f;
        Render2D.pushScissor(graphics, cardX, y - 4.0f, 180.0f, visibleHeight + 8.0f);
        float previousAlpha = context.visualAlpha();
        context.setVisualAlpha(previousAlpha * progress);
        this.render(graphics, context, cardX, y + offsetY, mouseX, mouseY);
        context.setVisualAlpha(previousAlpha);
        Render2D.popScissor(graphics);
        this.state.visible = ((Setting)this.setting).isVisible() && progress > 0.55f;
    }

    abstract void render(DrawContext var1, SettingCardContext var2, float var3, float var4, int var5, int var6);

    void renderOverlay(DrawContext graphics, SettingCardContext context) {
    }

    void renderFloatingOverlay(DrawContext graphics, SettingCardContext context) {
    }

    boolean mouseClickedOverlay(Click event, SettingCardContext context) {
        return false;
    }

    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        return false;
    }

    boolean mouseReleased(Click event, SettingCardContext context) {
        return false;
    }

    boolean mouseDragged(Click event, double dragX, double dragY, SettingCardContext context) {
        return false;
    }

    boolean keyPressed(KeyInput event, SettingCardContext context) {
        return false;
    }

    boolean charTyped(CharInput event, SettingCardContext context) {
        return false;
    }

    protected void markRow(float cardX, float y, float height) {
        this.state.row(cardX + 8.0f, y, 162.0f, height);
    }

    protected boolean hasDescription() {
        return !((Setting)this.setting).getDescription().isBlank();
    }

    protected List<String> descriptionLines(SettingCardContext context, float width) {
        return this.hasDescription() ? context.wrapText(FontType.SEMIBOLD, ((Setting)this.setting).getDescription(), 5.0f, width, 2) : List.of();
    }

    protected float descriptionOffset(SettingCardContext context, float width) {
        return this.descriptionOffset(this.descriptionLines(context, width).size());
    }

    protected float descriptionOffset(int lineCount) {
        return lineCount <= 0 ? 0.0f : 7.0f + (float)(lineCount - 1) * 5.5f;
    }

    protected void renderNameAndDescription(DrawContext graphics, SettingCardContext context, float x, float y, float titleWidth, float descriptionWidth) {
        context.renderClippedText(graphics, FontType.SEMIBOLD, ((Setting)this.setting).getName(), x, y, titleWidth, 6.0f, new Color(225, 225, 225, 255).getRGB());
        List<String> lines = this.descriptionLines(context, descriptionWidth);
        if (!lines.isEmpty()) {
            context.renderWrappedText(graphics, FontType.SEMIBOLD, lines, x, y + 8.5f, descriptionWidth, 5.0f, 5.5f, new Color(145, 145, 145, 190).getRGB());
        }
    }
}

