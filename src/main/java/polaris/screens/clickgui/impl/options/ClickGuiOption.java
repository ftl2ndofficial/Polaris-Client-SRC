package polaris.screens.clickgui.impl.options;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.Setting;
import polaris.screens.clickgui.impl.ClickGuiController;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public abstract class ClickGuiOption {
    protected static final float HEIGHT = 22.0f;
    private final String name;
    protected float x;
    protected float y;
    protected float width;
    protected float height;
    protected float scale;
    protected float alpha;
    protected float animationAlpha;
    private final SmoothAnimation visibilityAnimation = new SmoothAnimation();
    private final Map<String, SmoothAnimation> textScrollAnimations = new HashMap<String, SmoothAnimation>();
    private BooleanSupplier visibleSupplier = () -> true;
    private float fadeMultiplier = 1.0f;
    private boolean interactiveThisFrame;

    protected ClickGuiOption(String name) {
        this.name = name;
        this.visibilityAnimation.set(1.0);
    }

    public float getHeight() {
        return 22.0f;
    }

    public final void render(DrawContext graphics, float x, float y, float width, float scale, float alpha) {
        float sw = width * scale;
        float sh = 22.0f * scale;
        this.x = x;
        this.y = y;
        this.width = sw;
        this.height = sh;
        this.scale = scale;
        this.animationAlpha = alpha;
        this.alpha = alpha * this.fadeMultiplier;
        this.interactiveThisFrame = this.alpha > 0.01f && sw > 0.0f && sh > 0.0f;
        this.renderControl(graphics, x, y, sw, sh, scale, this.alpha);
    }

    public void resetInteractionFrame() {
        this.interactiveThisFrame = false;
    }

    public void setSetting(Setting<?> setting) {
        if (setting == null) {
            this.setVisibleSupplier(null);
            return;
        }
        this.setVisibleSupplier(setting::isVisible);
    }

    public void setVisibleSupplier(BooleanSupplier visibleSupplier) {
        this.visibleSupplier = visibleSupplier == null ? () -> true : visibleSupplier;
        this.visibilityAnimation.set(this.visibleSupplier.getAsBoolean() ? 1.0 : 0.0);
    }

    public void updateVisibility() {
        boolean visible = this.visibleSupplier.getAsBoolean();
        this.visibilityAnimation.run(visible ? 1.0 : 0.0, 0.2, Easings.CUBIC_OUT, true);
        this.visibilityAnimation.update();
        if (!visible) {
            this.closePopup();
        }
    }

    public float visibilityProgress() {
        return this.clamp(this.visibilityAnimation.get(), 0.0f, 1.0f);
    }

    public boolean isVisibleForRender() {
        return this.visibilityProgress() > 0.01f;
    }

    public boolean isVisibleForInteraction() {
        return this.interactiveThisFrame && this.visibleSupplier.getAsBoolean() && this.visibilityProgress() > 0.85f;
    }

    public void renderOverlay(DrawContext graphics) {
    }

    public void setFadeMultiplier(float fadeMultiplier) {
        this.fadeMultiplier = this.clamp(fadeMultiplier, 0.0f, 1.0f);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        return false;
    }

    public boolean wantsMousePriority(Click event) {
        return false;
    }

    public boolean hasOpenPopup() {
        return false;
    }

    public boolean mouseReleased(Click event) {
        return false;
    }

    public boolean mouseDragged(Click event, double dragX, double dragY) {
        return false;
    }

    public boolean keyPressed(KeyInput event) {
        return false;
    }

    public boolean charTyped(CharInput event) {
        return false;
    }

    public void closePopup() {
    }

    protected abstract void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7);

    protected String name() {
        return this.name;
    }

    protected boolean hovered(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= (double)x && mouseX <= (double)(x + width) && mouseY >= (double)y && mouseY <= (double)(y + height);
    }

    protected float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    protected int mixColor(int fromRed, int fromGreen, int fromBlue, int toRed, int toGreen, int toBlue, float progress, float alphaMultiplier) {
        float clamped = this.clamp(progress, 0.0f, 1.0f);
        int red = Math.round((float)fromRed + (float)(toRed - fromRed) * clamped);
        int green = Math.round((float)fromGreen + (float)(toGreen - fromGreen) * clamped);
        int blue = Math.round((float)fromBlue + (float)(toBlue - fromBlue) * clamped);
        return this.color(red, green, blue, 255, alphaMultiplier);
    }

    protected float textWidth(String text, float size) {
        return Render2D.textWidth(FontType.SEMIBOLD, text, size);
    }

    protected int labelColor() {
        float visibleAlpha = this.alpha >= 0.98f ? 1.0f : this.alpha;
        return ColorUtil.rgba(255, 255, 255, Math.round(255.0f * visibleAlpha));
    }

    protected int iconColor() {
        float visibleAlpha = this.alpha >= 0.98f ? 1.0f : this.alpha;
        return ColorUtil.rgba(175, 175, 175, Math.round(255.0f * visibleAlpha));
    }

    protected void renderGuiIcon(String icon, float x, float y, float size, float scale) {
        Render2D.text(FontType.GUI_ICONS, icon, x, y, size * scale, this.iconColor());
    }

    protected void renderOptionLabel(DrawContext graphics, String key, float textX, float textY, float textSize, float clipRight, float rowY, float rowHeight) {
        float clipWidth = Math.max(0.0f, clipRight - textX);
        this.renderScrollingText(graphics, "label:" + key, this.name(), textX, textY, textSize, this.labelColor(), textX, rowY, clipWidth, rowHeight, textX, rowY, clipWidth, rowHeight);
    }

    protected void renderScrollingText(DrawContext graphics, String key, String text, float textX, float textY, float textSize, int textColor, float clipX, float clipY, float clipWidth, float clipHeight, float hoverX, float hoverY, float hoverWidth, float hoverHeight) {
        if (text == null || text.isEmpty() || clipWidth <= 0.25f || clipHeight <= 0.25f) {
            return;
        }
        float textWidth = this.textWidth(text, textSize);
        float overflow = Math.max(0.0f, textWidth - clipWidth + 3.0f * this.scale);
        SmoothAnimation scrollAnimation = this.textScrollAnimations.computeIfAbsent(key, ignored -> {
            SmoothAnimation animation = new SmoothAnimation();
            animation.set(0.0);
            return animation;
        });
        boolean hover = overflow > 0.25f && this.hovered(ClickGuiController.mouseX(), ClickGuiController.mouseY(), hoverX, hoverY, hoverWidth, hoverHeight);
        float target = 0.0f;
        if (hover) {
            long segment = Math.max(950L, 1200L + (long)Math.round(overflow * 18.0f));
            target = (System.currentTimeMillis() / segment & 1L) == 0L ? -overflow : 0.0f;
        }
        scrollAnimation.run(target, hover ? 0.55 : 0.22, Easings.CUBIC_OUT, true);
        scrollAnimation.update();
        float scroll = scrollAnimation.get();
        float fadeWidth = Math.min(10.0f * this.scale, Math.max(2.0f, clipWidth * 0.35f));
        float leftFade = overflow > 0.25f && scroll < -0.4f ? 0.78f : 0.0f;
        float rightFade = overflow > 0.25f && scroll > -overflow + 0.4f ? 0.88f : 0.0f;
        Render2D.pushScissor(graphics, clipX, clipY, clipWidth, clipHeight);
        if (leftFade > 0.0f || rightFade > 0.0f) {
            Render2D.textFade(FontType.SEMIBOLD, text, textX + scroll, textY, textSize, textColor, clipX, clipX + clipWidth, fadeWidth, leftFade, rightFade);
        } else {
            Render2D.text(FontType.SEMIBOLD, text, textX + scroll, textY, textSize, textColor);
        }
        Render2D.popScissor(graphics);
    }

    protected void renderGlassControl(float x, float y, float width, float height, float radius, float alphaMultiplier) {
        Render2D.glass(x, y, width, height, radius, this.color(255, 255, 255, 72, alphaMultiplier), 0.64f * alphaMultiplier, 42.0f, this.color(255, 255, 255, 150, alphaMultiplier), 0.16f * alphaMultiplier, true, 0.22f, 0.003f, 1.0f, 0.0f);
        Render2D.glassOutline(x, y, width, height, radius, 0.5f, this.color(255, 255, 255, 176, alphaMultiplier), 1.0f, 35.0f, this.color(168, 168, 174, 118, alphaMultiplier), 0.42f * alphaMultiplier, false, 0.45f, 0.0015f, 1.0f, 0.0f);
    }

    protected int color(int red, int green, int blue, int alpha, float alphaMultiplier) {
        return ColorUtil.rgba(red, green, blue, (int)((float)alpha * alphaMultiplier));
    }
}

