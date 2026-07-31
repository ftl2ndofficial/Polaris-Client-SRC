package polaris.screens.clickgui;

import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import polaris.screens.clickgui.impl.ClickGuiController;

public final class ClickGui
extends Screen {
    public ClickGui() {
        super((Text)Text.literal((String)"Polaris ClickGui"));
    }

    protected void init() {
        ClickGuiController.init();
    }

    public void render(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    public boolean keyPressed(KeyInput event) {
        if (ClickGuiController.keyPressed(event)) {
            return true;
        }
        return super.keyPressed(event);
    }

    public boolean charTyped(CharInput event) {
        if (ClickGuiController.charTyped(event)) {
            return true;
        }
        return super.charTyped(event);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        return ClickGuiController.mouseClicked(event, doubled);
    }

    public boolean mouseReleased(Click event) {
        return ClickGuiController.mouseReleased(event);
    }

    public boolean mouseDragged(Click event, double dragX, double dragY) {
        return ClickGuiController.mouseDragged(event, dragX, dragY);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (ClickGuiController.mouseScrolled(mouseX, mouseY, scrollX, scrollY)) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    public void close() {
        ClickGuiController.startClosing();
    }

    public boolean shouldPause() {
        return false;
    }

    public static void renderPanels(DrawContext graphics, int screenWidth, int screenHeight) {
        ClickGuiController.renderPanels(graphics, screenWidth, screenHeight);
    }

    public static void warmupText() {
        ClickGuiController.warmupText();
    }

    public static void startClosing() {
        ClickGuiController.startClosing();
    }

    public static void resetOverlayState() {
        ClickGuiController.resetOverlayState();
    }

    public static boolean shouldRenderOverlay() {
        return ClickGuiController.shouldRenderOverlay();
    }

    public static void tickMovementKeys() {
        ClickGuiController.tickMovementKeys();
    }
}

