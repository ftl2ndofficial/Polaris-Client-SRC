package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.drag.core.ElementManager;
import polaris.api.drag.core.ElementScreen;
import polaris.api.drag.core.HudElement;
import polaris.api.drag.impl.AiStatusHud;
import polaris.api.drag.impl.Armor;
import polaris.api.drag.impl.Binds;
import polaris.api.drag.impl.Cooldowns;
import polaris.api.drag.impl.DynamicIsland;
import polaris.api.drag.impl.HotKeys;
import polaris.api.drag.impl.Hotbar;
import polaris.api.drag.impl.HudPanel;
import polaris.api.drag.impl.Info;
import polaris.api.drag.impl.Potions;
import polaris.api.drag.impl.Staff;
import polaris.api.drag.impl.TargetHud;
import polaris.api.events.impl.DrawEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.theme.ThemeManager;
import polaris.utils.render.LoadingVisualGuard;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.blur.BuiltBlur;

public class Hud
extends Module {
    private static final float NO_BLUR_RECT_ALPHA_SCALE = 0.78431374f;
    private static final String[] ELEMENTS = new String[]{"DynamicIsland", "Hotbar", "Armor", "HotKeys", "Binds", "Potions", "Cooldowns", "TargetHud", "Staff", "Info", "AI Status"};
    private static Hud instance;
    private final MultiModeSetting elements = this.register(new MultiModeSetting("Elements", "HUD elements to render.", ELEMENTS, ELEMENTS));
    private final BooleanSetting blur = this.register(new BooleanSetting("Blur", "Use blurred HUD backgrounds.", true));
    private final BooleanSetting glow = this.register(new BooleanSetting("Glow", "Use glow effects on HUD elements.", true));
    public static final String STYLE_BLUR = "Blur";
    public static final String STYLE_GLASS = "Liquid Glass";
    private final ModeSetting themeStyle = this.register(new ModeSetting("Style", "Interface background style.", "Blur", "Blur", "Liquid Glass"));
    private final ColorSetting themeAccent = this.register(new ColorSetting("Accent", "Client theme accent color.", new Color(120, 180, 255)));
    private final ColorSetting themeBackground = this.register(new ColorSetting("Background", "HUD background color.", new Color(7, 7, 9)));
    private final NumberSetting themeBlur = this.register(new NumberSetting("Blur Strength", "HUD background blur radius.", 26.0, 0.0, 60.0, 1.0));
    private final NumberSetting themeOpacity = this.register(new NumberSetting("Opacity", "HUD background opacity (%).", 94.0, 20.0, 100.0, 1.0));
    private final NumberSetting themeRounding = this.register(new NumberSetting("Rounding", "HUD corner rounding.", 7.0, 0.0, 16.0, 0.5));
    private final NumberSetting themeGlassStrength = this.register(new NumberSetting("Glass Strength", "Liquid glass corner smoothness / strength.", 25.0, 1.0, 100.0, 1.0));
    private final NumberSetting themeGlassDistortion = this.register(new NumberSetting("Glass Distortion", "Liquid glass refraction distortion.", 0.08, -0.2, 0.2, 0.01));
    private final BooleanSetting themeShine = this.register(new BooleanSetting("Shine", "Animated light streak across HUD elements.", true));
    private final NumberSetting themeShineIntensity = this.register(new NumberSetting("Shine Intensity", "Strength of the shine streak (%).", 32.0, 0.0, 100.0, 1.0));
    private final NumberSetting themeGlowSize = this.register(new NumberSetting("Glow Size", "Size of the glow effect around HUD elements.", 6.0, 0.0, 20.0, 0.5));
    private final NumberSetting themeGlowIntensity = this.register(new NumberSetting("Glow Intensity", "Brightness of the glow effect (%).", 50.0, 0.0, 100.0, 1.0));
    private final StringSetting themeCustomColors = this.register(new StringSetting("Custom Colors", "User-defined accent presets (CSV of hex).", "", 4096));
    private final List<HudElement> elementsList = List.of(new DynamicIsland(), new Hotbar(), new Armor(), new HotKeys(), new Binds(), new Potions(), new Cooldowns(), new TargetHud(), new Staff(), new Info(), new AiStatusHud());
    private static boolean hotbarDrawnThisFrame;

    public Hud() {
        super("HUD", "Renders draggable HUD elements.", ModuleCategory.VISUAL);
        instance = this;
        this.setEnabled(true);
        this.themeStyle.setVisible(false);
        this.themeAccent.setVisible(false);
        this.themeBackground.setVisible(false);
        this.themeBlur.setVisible(false);
        this.themeOpacity.setVisible(false);
        this.themeRounding.setVisible(false);
        this.themeGlassStrength.setVisible(false);
        this.themeGlassDistortion.setVisible(false);
        this.themeShine.setVisible(false);
        this.themeShineIntensity.setVisible(false);
        this.themeGlowSize.setVisible(false);
        this.themeGlowIntensity.setVisible(false);
        this.themeCustomColors.setVisible(false);
        try {
            ThemeManager.get().loadFromHud(this);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static Hud getInstance() {
        return instance;
    }

    public ColorSetting accentSetting() {
        return this.themeAccent;
    }

    public ColorSetting backgroundSetting() {
        return this.themeBackground;
    }

    public NumberSetting blurStrengthSetting() {
        return this.themeBlur;
    }

    public NumberSetting opacitySetting() {
        return this.themeOpacity;
    }

    public NumberSetting roundingSetting() {
        return this.themeRounding;
    }

    public ModeSetting styleSetting() {
        return this.themeStyle;
    }

    public NumberSetting glassStrengthSetting() {
        return this.themeGlassStrength;
    }

    public NumberSetting glassDistortionSetting() {
        return this.themeGlassDistortion;
    }

    public BooleanSetting shineSetting() {
        return this.themeShine;
    }

    public BooleanSetting glowSetting() {
        return this.glow;
    }

    public NumberSetting shineIntensitySetting() {
        return this.themeShineIntensity;
    }

    public NumberSetting glowSizeSetting() {
        return this.themeGlowSize;
    }

    public NumberSetting glowIntensitySetting() {
        return this.themeGlowIntensity;
    }

    public StringSetting customColorsSetting() {
        return this.themeCustomColors;
    }

    public static boolean isShineEnabled() {
        Hud hud = instance;
        return hud == null || (Boolean)hud.themeShine.getValue() != false;
    }

    public static float themeShineIntensity() {
        Hud hud = instance;
        return hud == null ? 0.32f : (float)((Double)hud.themeShineIntensity.getValue() / 100.0);
    }

    public static float themeGlowSize() {
        Hud hud = instance;
        return hud == null ? 6.0f : hud.themeGlowSize.getFloat();
    }

    public static float themeGlowIntensity() {
        Hud hud = instance;
        return hud == null ? 0.5f : (float)((Double)hud.themeGlowIntensity.getValue() / 100.0);
    }

    public static Color themeAccent() {
        Hud hud = instance;
        return hud == null ? new Color(120, 180, 255) : hud.themeAccent.getRawValue();
    }

    public static Color themeBackground() {
        Hud hud = instance;
        return hud == null ? new Color(7, 7, 9) : hud.themeBackground.getRawValue();
    }

    public static float themeBlurStrength() {
        Hud hud = instance;
        return hud == null ? 26.0f : hud.themeBlur.getFloat();
    }

    public static float themeOpacity() {
        Hud hud = instance;
        return hud == null ? 0.94f : (float)((Double)hud.themeOpacity.getValue() / 100.0);
    }

    public static float themeRounding() {
        Hud hud = instance;
        return hud == null ? 7.0f : hud.themeRounding.getFloat();
    }

    public static boolean isGlassMode() {
        Hud hud = instance;
        return hud != null && hud.themeStyle.is(STYLE_GLASS);
    }

    public static float themeGlassStrength() {
        Hud hud = instance;
        return hud == null ? 25.0f : hud.themeGlassStrength.getFloat();
    }

    public static float themeGlassDistortion() {
        Hud hud = instance;
        return hud == null ? 0.08f : hud.themeGlassDistortion.getFloat();
    }

    public static boolean shouldRenderCustomHotbar() {
        Hud hud = instance;
        return hud != null && hud.isEnabled() && hud.isElementEnabled("Hotbar");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void renderCustomHotbarNow(DrawContext graphics, float partialTick) {
        Hud hud;
        block23: {
            block22: {
                hud = instance;
                if (hud == null || !hud.isEnabled() || !hud.isElementEnabled("Hotbar")) {
                    return;
                }
                if (graphics == null) break block22;
                if (!LoadingVisualGuard.shouldSuppressHud(mc)) break block23;
            }
            return;
        }
        try {
            Render2D.beginFrame(graphics);
            RenderItem.beginFrame(graphics);
            for (HudElement element : hud.elementsList) {
                if (!(element instanceof Hotbar)) continue;
                Hotbar hotbar = (Hotbar)element;
                hotbar.render();
                hotbarDrawnThisFrame = true;
                break;
            }
        }
        catch (Throwable throwable) {
        }
        finally {
            try {
                RenderItem.flush();
            }
            catch (Throwable throwable) {}
            try {
                Render2D.flush();
            }
            catch (Throwable throwable) {}
        }
    }

    public boolean isElementEnabled(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        Set selected = (Set)this.elements.getValue();
        if (selected == null || selected.isEmpty()) {
            return true;
        }
        return this.elements.isSelected(name);
    }

    public void setElementEnabled(String name, boolean enabled) {
        if (name == null || name.isEmpty()) {
            return;
        }
        Set selected = (Set)this.elements.getValue();
        if (selected == null || selected.isEmpty()) {
            for (String element : ELEMENTS) {
                this.elements.setSelected(element, true);
            }
        }
        this.elements.setSelected(name, enabled);
    }

    public static boolean isBlurEnabled() {
        Hud hud = instance;
        return hud == null || (Boolean)hud.blur.getValue() != false;
    }

    public static boolean isGlowEnabled() {
        Hud hud = instance;
        return hud == null || (Boolean)hud.glow.getValue() != false;
    }

    public static void renderHudBackground(float x, float y, float width, float height, float radius, float blurRadius, float smoothness, int color) {
        if (Hud.isGlassMode()) {
            Hud.renderGlassBackground(x, y, width, height, radius, color);
            return;
        }
        if (Hud.isBlurEnabled()) {
            Render2D.blur(x, y, width, height, radius, blurRadius, smoothness, color);
            return;
        }
        Render2D.rect(x, y, width, height, radius, Hud.noBlurRectColor(color));
    }

    public static void renderHudBackground(BuiltBlur blur) {
        if (blur == null) {
            return;
        }
        if (Hud.isGlassMode()) {
            Hud.renderGlassBackground(blur.x(), blur.y(), blur.width(), blur.height(), blur.radiusTopLeft(), blur.color());
            return;
        }
        if (Hud.isBlurEnabled()) {
            Render2D.blur(blur);
            return;
        }
        Render2D.rect(blur.x(), blur.y(), blur.width(), blur.height(), blur.radiusTopLeft(), blur.radiusTopRight(), blur.radiusBottomRight(), blur.radiusBottomLeft(), Hud.noBlurRectColor(blur.color()));
    }

    private static void renderGlassBackground(float x, float y, float width, float height, float radius, int color) {
        float fresnelPower = Math.max(Hud.themeGlassStrength() * 2.0f, 1.0f);
        float distortion = Hud.themeGlassDistortion();
        float globalAlpha = (float)(color >>> 24 & 0xFF) / 255.0f;
        Render2D.glass(x, y, width, height, radius, color, globalAlpha, fresnelPower, color | 0xFF000000, 1.0f, true, 0.0f, distortion, 2.0f, 0.0f);
    }

    public static void renderHudGlow(String texture, float x, float y, float width, float height, float radius, int color) {
        if (Hud.isGlowEnabled()) {
            Render2D.image(texture, x, y, width, height, radius, color);
        }
    }

    private static int noBlurRectColor(int color) {
        int alpha = color >>> 24 & 0xFF;
        int scaledAlpha = Math.round((float)alpha * 0.78431374f);
        return color & 0xFFFFFF | scaledAlpha << 24;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void renderHudLayer(DrawEvent event) {
        boolean editLayer;
        if (Hud.mc.player == null || Hud.mc.world == null || mc.getWindow() == null || LoadingVisualGuard.shouldSuppressHud(mc)) {
            return;
        }
        ElementScreen screen = ElementScreen.current();
        ElementManager elementManager = ElementManager.getInstance();
        elementManager.frame(screen);
        if (event.getLayer() == DrawEvent.Layer.CHAT_OVERLAY) {
            elementManager.updateActiveElementFromMouse();
        }
        RenderItem.beginFrame(event.getGraphics());
        try {
            boolean skipHotbar = hotbarDrawnThisFrame && event.getLayer() == DrawEvent.Layer.GAME;
            for (HudElement element : this.elementsList) {
                String name = this.elementName(element);
                boolean selected = this.isElementEnabled(name);
                this.setElementVisible(element, selected);
                if (!selected || skipHotbar && element instanceof Hotbar) continue;
                element.render();
            }
        }
        finally {
            RenderItem.flush();
            if (event.getLayer() == DrawEvent.Layer.GAME || event.getLayer() == DrawEvent.Layer.CHAT_OVERLAY) {
                hotbarDrawnThisFrame = false;
            }
        }
        boolean bl = editLayer = event.getLayer() == DrawEvent.Layer.CHAT_OVERLAY && elementManager.canEditCurrentScreen();
        if (editLayer) {
            elementManager.renderEditorOverlay(event.getGraphics(), screen);
        }
    }

    public boolean handleMouseClicked(Click event, boolean doubled) {
        if (!this.isEnabled() || event == null || event.button() != 0) {
            return false;
        }
        for (int i = this.elementsList.size() - 1; i >= 0; --i) {
            HudElement element = this.elementsList.get(i);
            if (!this.elements.isSelected(this.elementName(element)) || !element.mouseClicked(event, doubled)) continue;
            return true;
        }
        return false;
    }

    private String elementName(HudElement element) {
        if (element instanceof HudPanel) {
            HudPanel panel = (HudPanel)element;
            return panel.elementName();
        }
        return element.getClass().getSimpleName();
    }

    private void setElementVisible(HudElement element, boolean visible) {
        if (element instanceof HudPanel) {
            HudPanel panel = (HudPanel)element;
            panel.setHudVisible(visible);
        }
    }
}

