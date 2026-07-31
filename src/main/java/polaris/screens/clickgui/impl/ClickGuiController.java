package polaris.screens.clickgui.impl;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.screens.clickgui.ClickGui;
import polaris.screens.clickgui.ClickGuiOpenEffects;
import polaris.screens.clickgui.impl.panel.ClickGuiPanel;
import polaris.screens.clickgui.impl.panel.ClickGuiPanelSlot;
import polaris.screens.clickgui.impl.search.ClickGuiSearchBar;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.Render2DCoordinateSpace;

public final class ClickGuiController {
    private static final SmoothAnimation OPEN_ANIMATION = new SmoothAnimation();
    private static final float OPEN_OFFSET = 18.0f;
    private static final float PANEL_WIDTH = 130.0f;
    private static final float PANEL_HEIGHT = 280.0f;
    private static final float MARGIN = 22.0f;
    private static final float GAP = 7.0f;
    private static final ClickGuiSearchBar SEARCH_BAR = new ClickGuiSearchBar();
    private static final List<ClickGuiPanel> PANELS = new ArrayList<ClickGuiPanel>(List.of(new ClickGuiPanel(ModuleCategory.COMBAT), new ClickGuiPanel(ModuleCategory.MOVEMENT), new ClickGuiPanel(ModuleCategory.VISUAL), new ClickGuiPanel(ModuleCategory.PLAYER), new ClickGuiPanel(ModuleCategory.MISC)));
    private static final List<ClickGuiPanelSlot> PANEL_SLOTS = new ArrayList<ClickGuiPanelSlot>(5);
    private static final List<ClickGuiPanelSlot> PANEL_SLOT_POOL = new ArrayList<ClickGuiPanelSlot>(5);
    private static boolean closing;
    private static boolean overlayActive;
    private static boolean textWarmed;
    private static boolean pendingOpenAnimation;
    private static boolean sprintStateCaptured;
    private static boolean sprintKeyWasDown;
    private static boolean playerWasSprinting;
    private static double mouseX;
    private static double mouseY;
    private static float openYaw;
    private static float openPitch;
    private static float openCamX;
    private static float openCamY;
    private static float openEffectScale;
    private static float designCenterX;
    private static float designCenterY;

    private ClickGuiController() {
    }

    public static void init() {
        closing = false;
        overlayActive = true;
        pendingOpenAnimation = true;
        OPEN_ANIMATION.set(0.0);
        float[] look = ClickGuiOpenEffects.captureLook();
        openYaw = look[0];
        openPitch = look[1];
        ClickGuiOpenEffects.onGuiOpening();
        ClickGuiController.captureSprintState();
        ClickGuiController.stopGuiMovement(MinecraftClient.getInstance());
    }

    public static void renderPanels(DrawContext graphics, int screenWidth, int screenHeight) {
        float panelBreath;
        ClickGuiController.updateMousePosition();
        float coordinateScale = ClickGuiController.coordinateScale();
        int designScreenWidth = Math.max(1, Math.round((float)screenWidth / coordinateScale));
        int designScreenHeight = Math.max(1, Math.round((float)screenHeight / coordinateScale));
        designCenterX = (float)designScreenWidth * 0.5f;
        designCenterY = (float)designScreenHeight * 0.5f;
        if (pendingOpenAnimation) {
            pendingOpenAnimation = false;
            OPEN_ANIMATION.set(0.0);
            OPEN_ANIMATION.run(1.0, 0.28, Easings.CUBIC_OUT);
        }
        OPEN_ANIMATION.update();
        float openProgress = ClickGuiController.clamp(OPEN_ANIMATION.get(), 0.0f, 1.0f);
        if (closing && !OPEN_ANIMATION.isAlive() && openProgress <= 0.01f) {
            closing = false;
            overlayActive = false;
            return;
        }
        if (openProgress <= 0.01f && !closing) {
            return;
        }
        float rockstarScale = ClickGuiOpenEffects.openScale(openProgress);
        openEffectScale = panelBreath = ClickGuiOpenEffects.openScaleEnabled() ? rockstarScale : 1.08f - 0.08f * openProgress;
        openCamX = ClickGuiOpenEffects.cameraOffsetX(openYaw);
        openCamY = ClickGuiOpenEffects.cameraOffsetY(openPitch);
        float panelWidth = 130.0f;
        float scale = panelBreath;
        float scaledPanelWidth = panelWidth * scale;
        float scaledPanelHeight = 280.0f * scale;
        float guiWidth = scaledPanelWidth * (float)PANELS.size() + 7.0f * (float)(PANELS.size() - 1);
        float startX = ((float)designScreenWidth - guiWidth) / 2.0f + openCamX;
        float centeredY = ((float)designScreenHeight - scaledPanelHeight) / 2.0f;
        float baseY = Math.max(22.0f, centeredY) - (1.0f - openProgress) * 18.0f + openCamY;
        List<ClickGuiPanelSlot> slots = ClickGuiController.panelSlots(designScreenHeight, startX, baseY, panelWidth, scaledPanelWidth, scale, openProgress);
        Render2D.beginFrame(graphics);
        if (ClickGuiOpenEffects.openDarknessEnabled()) {
            ClickGuiOpenEffects.renderDarkness(openProgress, designScreenWidth, designScreenHeight);
            ClickGuiController.renderCornerDimming(designScreenWidth, designScreenHeight, openProgress);
        }
        graphics.createNewRootLayer();
        for (ClickGuiPanelSlot slot : slots) {
            slot.panel().renderShell(graphics, slot.x(), slot.y(), slot.width(), slot.height(), slot.scale(), slot.alpha());
            graphics.createNewRootLayer();
            slot.panel().renderContent(graphics, slot.x(), slot.y(), slot.width(), slot.height(), slot.scale(), slot.alpha());
            graphics.createNewRootLayer();
        }
        for (ClickGuiPanelSlot slot : slots) {
            slot.panel().renderOverlays(graphics);
            graphics.createNewRootLayer();
        }
        SEARCH_BAR.render(graphics, designScreenWidth, openProgress, openCamX, openCamY);
        Render2D.flush();
    }

    public static void warmupText() {
        if (textWarmed) {
            return;
        }
        textWarmed = true;
        for (ClickGuiPanel panel : PANELS) {
            panel.warmupText();
        }
    }

    public static boolean keyPressed(KeyInput event) {
        if (SEARCH_BAR.keyPressed(event, ClickGuiController::selectSearchResult)) {
            return true;
        }
        if (event.comp_4795() == 256 || event.comp_4795() == 344) {
            ClickGuiController.startClosing();
            return true;
        }
        return !closing && ClickGuiController.handlePanelKeyPressed(event);
    }

    public static boolean charTyped(CharInput event) {
        if (SEARCH_BAR.charTyped(event)) {
            return true;
        }
        return !closing && ClickGuiController.handlePanelCharTyped(event);
    }

    public static boolean mouseClicked(Click event, boolean doubled) {
        event = ClickGuiController.toDesignEvent(event);
        mouseX = event.comp_4798();
        mouseY = event.comp_4799();
        if (!closing && SEARCH_BAR.mouseClicked(event, doubled, ClickGuiController::selectSearchResult)) {
            return true;
        }
        if (!closing && ClickGuiController.handlePanelMouseClicked(event, doubled)) {
            return true;
        }
        return true;
    }

    public static boolean mouseReleased(Click event) {
        event = ClickGuiController.toDesignEvent(event);
        mouseX = event.comp_4798();
        mouseY = event.comp_4799();
        if (ClickGuiController.handlePanelMouseReleased(event)) {
            return true;
        }
        return true;
    }

    public static boolean mouseDragged(Click event, double dragX, double dragY) {
        event = ClickGuiController.toDesignEvent(event);
        mouseX = event.comp_4798();
        mouseY = event.comp_4799();
        if (ClickGuiController.handlePanelMouseDragged(event, dragX /= (double)ClickGuiController.coordinateScale(), dragY /= (double)ClickGuiController.coordinateScale())) {
            return true;
        }
        return true;
    }

    public static boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (closing) {
            return true;
        }
        ClickGuiController.mouseX = mouseX /= (double)ClickGuiController.coordinateScale();
        ClickGuiController.mouseY = mouseY /= (double)ClickGuiController.coordinateScale();
        return ClickGuiController.handlePanelMouseScrolled(mouseX, mouseY, scrollY);
    }

    public static double mouseX() {
        return mouseX;
    }

    public static double mouseY() {
        return mouseY;
    }

    public static void startClosing() {
        if (closing) {
            return;
        }
        closing = true;
        overlayActive = true;
        OPEN_ANIMATION.run(0.0, 0.22, Easings.CUBIC_OUT);
        ClickGuiOpenEffects.onGuiClosing();
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen instanceof ClickGui) {
            client.setScreen(null);
        }
        ClickGuiController.restoreSprintState();
    }

    public static void resetOverlayState() {
        ClickGuiController.restoreSprintState();
        closing = false;
        overlayActive = false;
        pendingOpenAnimation = false;
        OPEN_ANIMATION.set(0.0);
    }

    public static boolean shouldRenderOverlay() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen != null && !(client.currentScreen instanceof ClickGui)) {
            ClickGuiController.resetOverlayState();
            return false;
        }
        return overlayActive || client.currentScreen instanceof ClickGui;
    }

    public static void tickMovementKeys() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!(client.currentScreen instanceof ClickGui)) {
            ClickGuiController.restoreSprintState();
            return;
        }
        if (client.player == null || client.getWindow() == null) {
            return;
        }
        long handle = client.getWindow().getHandle();
        if (SEARCH_BAR.isFocused()) {
            ClickGuiController.stopGuiMovement(client);
            return;
        }
        boolean forward = ClickGuiController.updateKey(client.options.forwardKey, handle);
        boolean left = ClickGuiController.updateKey(client.options.leftKey, handle);
        boolean back = ClickGuiController.updateKey(client.options.backKey, handle);
        boolean right = ClickGuiController.updateKey(client.options.rightKey, handle);
        ClickGuiController.updateKey(client.options.jumpKey, handle);
        ClickGuiController.updateKey(client.options.sneakKey, handle);
        ClickGuiController.setGuiSprint(client, forward || left || back || right);
    }

    private static List<ClickGuiPanelSlot> panelSlots(int screenHeight, float startX, float baseY, float panelWidth, float scaledPanelWidth, float scale, float openProgress) {
        List<ClickGuiPanelSlot> slots = PANEL_SLOTS;
        slots.clear();
        int slotIndex = 0;
        for (int i = 0; i < PANELS.size(); ++i) {
            ClickGuiPanel panel = PANELS.get(i);
            panel.updateAnimations();
            float targetX = startX + (float)i * (scaledPanelWidth + 7.0f);
            panel.snapX(targetX);
            float panelX = targetX;
            slots.add(ClickGuiController.slot(slotIndex++).set(panel, panelX, baseY, panelWidth, 280.0f, scale, openProgress));
        }
        return slots;
    }

    private static ClickGuiPanelSlot slot(int index) {
        while (PANEL_SLOT_POOL.size() <= index) {
            PANEL_SLOT_POOL.add(new ClickGuiPanelSlot());
        }
        return PANEL_SLOT_POOL.get(index);
    }

    private static boolean updateKey(KeyBinding keyMapping, long windowHandle) {
        InputUtil.Key key = InputUtil.fromTranslationKey((String)keyMapping.getBoundKeyTranslationKey());
        if (key.getCategory() != InputUtil.Type.KEYSYM) {
            return false;
        }
        boolean down = GLFW.glfwGetKey((long)windowHandle, (int)key.getCode()) == 1;
        KeyBinding.setKeyPressed((InputUtil.Key)key, (boolean)down);
        return down;
    }

    private static void captureSprintState() {
        if (sprintStateCaptured) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        sprintStateCaptured = true;
        sprintKeyWasDown = client.options != null && client.options.sprintKey.isPressed();
        playerWasSprinting = client.player != null && client.player.isSprinting();
    }

    private static void stopGuiMovement(MinecraftClient client) {
        ClickGuiController.releaseMovementKeys(client);
        ClickGuiController.setGuiSprint(client, false);
    }

    private static void setGuiSprint(MinecraftClient client, boolean sprint) {
        if (client.options != null) {
            client.options.sprintKey.setPressed(sprint);
        }
        if (client.player != null) {
            client.player.setSprinting(sprint);
        }
    }

    private static void restoreSprintState() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!sprintStateCaptured) {
            return;
        }
        if (client.options != null) {
            client.options.sprintKey.setPressed(false);
        }
        if (client.player != null) {
            client.player.setSprinting(false);
        }
        sprintStateCaptured = false;
    }

    private static void releaseMovementKeys(MinecraftClient client) {
        ClickGuiController.releaseKey(client.options.forwardKey);
        ClickGuiController.releaseKey(client.options.leftKey);
        ClickGuiController.releaseKey(client.options.backKey);
        ClickGuiController.releaseKey(client.options.rightKey);
        ClickGuiController.releaseKey(client.options.jumpKey);
        ClickGuiController.releaseKey(client.options.sneakKey);
        ClickGuiController.releaseKey(client.options.sprintKey);
    }

    private static void releaseKey(KeyBinding keyMapping) {
        InputUtil.Key key = InputUtil.fromTranslationKey((String)keyMapping.getBoundKeyTranslationKey());
        if (key.getCategory() == InputUtil.Type.KEYSYM) {
            KeyBinding.setKeyPressed((InputUtil.Key)key, (boolean)false);
        }
    }

    private static boolean handlePanelMouseClicked(Click event, boolean doubled) {
        int i;
        for (i = PANELS.size() - 1; i >= 0; --i) {
            if (!PANELS.get(i).mouseClickedPopup(event, doubled)) continue;
            return true;
        }
        for (i = PANELS.size() - 1; i >= 0; --i) {
            if (!PANELS.get(i).mouseClickedControls(event, doubled)) continue;
            return true;
        }
        return false;
    }

    private static boolean handlePanelMouseReleased(Click event) {
        for (int i = PANELS.size() - 1; i >= 0; --i) {
            if (!PANELS.get(i).mouseReleased(event)) continue;
            return true;
        }
        return false;
    }

    private static boolean handlePanelMouseDragged(Click event, double dragX, double dragY) {
        for (int i = PANELS.size() - 1; i >= 0; --i) {
            if (!PANELS.get(i).mouseDragged(event, dragX, dragY)) continue;
            return true;
        }
        return false;
    }

    private static boolean handlePanelMouseScrolled(double mouseX, double mouseY, double scrollY) {
        for (int i = PANELS.size() - 1; i >= 0; --i) {
            if (!PANELS.get(i).mouseScrolled(mouseX, mouseY, scrollY)) continue;
            return true;
        }
        return true;
    }

    private static boolean handlePanelKeyPressed(KeyInput event) {
        for (int i = PANELS.size() - 1; i >= 0; --i) {
            if (!PANELS.get(i).keyPressed(event)) continue;
            return true;
        }
        return false;
    }

    private static boolean handlePanelCharTyped(CharInput event) {
        for (int i = PANELS.size() - 1; i >= 0; --i) {
            if (!PANELS.get(i).charTyped(event)) continue;
            return true;
        }
        return false;
    }

    private static void selectSearchResult(ClickGuiSearchBar.Result result) {
        if (result == null) {
            return;
        }
        Module module = result.module();
        for (ClickGuiPanel panel : PANELS) {
            if (panel.category() != module.getCategory()) continue;
            panel.reveal(module);
            return;
        }
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static Click toDesignEvent(Click event) {
        float scale = ClickGuiController.coordinateScale();
        if (Math.abs(scale - 1.0f) <= 1.0E-4f) {
            return event;
        }
        MouseInput info = new MouseInput(event.button(), event.comp_4797());
        return new Click(event.comp_4798() / (double)scale, event.comp_4799() / (double)scale, info);
    }

    private static float coordinateScale() {
        return Render2DCoordinateSpace.guiIndependentScale();
    }

    private static void updateMousePosition() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.mouse == null || client.getWindow() == null) {
            return;
        }
        float scale = ClickGuiController.coordinateScale();
        mouseX = client.mouse.getScaledX(client.getWindow()) / (double)scale;
        mouseY = client.mouse.getScaledY(client.getWindow()) / (double)scale;
    }

    private static void renderCornerDimming(int screenWidth, int screenHeight, float alpha) {
        float overscan = 5.0f;
        float topHeight = 92.0f;
        float leftWidth = 122.0f;
        float fadeAlpha = alpha * alpha * (3.0f - 2.0f * alpha);
        Render2D.rect(-overscan, -overscan, (float)screenWidth + overscan * 2.0f, topHeight + overscan, 0.0f, ClickGuiController.color(0, 0, 0, 112, fadeAlpha), ClickGuiController.color(0, 0, 0, 112, fadeAlpha), ClickGuiController.color(0, 0, 0, 0, fadeAlpha), ClickGuiController.color(0, 0, 0, 0, fadeAlpha));
        Render2D.rect(-overscan, -overscan, leftWidth + overscan, (float)screenHeight + overscan * 2.0f, 0.0f, ClickGuiController.color(0, 0, 0, 96, fadeAlpha), ClickGuiController.color(0, 0, 0, 0, fadeAlpha), ClickGuiController.color(0, 0, 0, 0, fadeAlpha), ClickGuiController.color(0, 0, 0, 96, fadeAlpha));
    }

    private static int color(int red, int green, int blue, int alpha, float alphaMultiplier) {
        return ColorUtil.rgba(red, green, blue, Math.round((float)alpha * alphaMultiplier));
    }

    static {
        openEffectScale = 1.0f;
    }
}

