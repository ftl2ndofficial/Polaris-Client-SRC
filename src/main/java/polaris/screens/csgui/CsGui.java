package polaris.screens.csgui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.drag.impl.HudTheme;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.misc.ClickGuiModule;
import polaris.api.module.impl.visual.Hud;
import polaris.api.settings.Setting;
import polaris.api.settings.SettingType;
import polaris.api.settings.bind.KeyBind;
import polaris.manager.Manager;
import polaris.screens.clickgui.ClickGuiOpenEffects;
import polaris.screens.csgui.CsAutoBuyPanel;
import polaris.screens.csgui.CsConfigPanel;
import polaris.screens.csgui.CsCosmeticsPanel;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.CsThemeSettings;
import polaris.screens.csgui.elements.CsBindSetting;
import polaris.screens.csgui.elements.CsColorPicker;
import polaris.screens.csgui.elements.CsSettingComponent;
import polaris.screens.csgui.elements.CsStringSetting;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.screens.csgui.elements.TextInputField;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class CsGui
extends Screen {
    private static final float REF_DESIGN_W = 960.0f;
    private static final float REF_DESIGN_H = 540.0f;
    private static final float PANEL_W_BASE = 720.0f;
    private static final float PANEL_H_BASE = 380.0f;
    private static final float ROUNDING = 12.0f;
    private static final float MINI_W = 56.0f;
    private static final float HEADER_H = 44.0f;
    private static final int MODULE_COLUMNS = 3;
    private static final float SEPARATOR_A = 55.0f;
    private static final float CONTENT_PAD = 8.0f;
    private static final float SCROLLBAR_W = 4.0f;
    private static final float SCROLLBAR_GAP = 5.0f;
    private static final String[] CLIENT_CATS = new String[]{"Themes", "Config", "Cosmetics"};
    private static final String[] CLIENT_CAT_ICON_PATHS = new String[]{"cataclysm:icons/menu/new/tabs/themes.png", "cataclysm:icons/menu/new/tabs/configs.png", "cataclysm:icons/menu/new/tabs/render.png"};
    private static final int AUTOBUY_CAT_INDEX = ModuleCategory.AUTOBUY.ordinal();
    private static final int THEMES_CAT_INDEX = ModuleCategory.values().length;
    private static final int CONFIG_CAT_INDEX = ModuleCategory.values().length + 1;
    private static final int COSMETICS_CAT_INDEX = ModuleCategory.values().length + 2;
    private static final int TOTAL_CATS = ModuleCategory.values().length + CLIENT_CATS.length;
    private static int savedCategory = 0;
    private static final float[] savedModuleScrollByCat = new float[TOTAL_CATS];
    private static float savedThemesScroll = 0.0f;
    private static float savedConfigScroll = 0.0f;
    private static float savedCosmeticsScroll = 0.0f;
    private static float savedAutoBuyScroll = 0.0f;
    private static float savedAutoBuyRulesScroll = 0.0f;
    private final MinecraftClient mc;
    private final ModuleManager mm;
    private final ClickGuiModule cgm;
    private final Screen previous;
    private int selectedCategory = 0;
    private final List<float[]> catHitBoxes = new ArrayList<float[]>();
    private final List<Float> catRectPositions = new ArrayList<Float>();
    private final List<SimpleLinearAnimation> catColorAnims = new ArrayList<SimpleLinearAnimation>();
    private float fromRectY = 0.0f;
    private float toRectY = 0.0f;
    private boolean rectPositionInitialized = false;
    private final SimpleLinearAnimation rectSlideAnim = new SimpleLinearAnimation(200L);
    private final SimpleLinearAnimation guiScaleAnim = new SimpleLinearAnimation(400L);
    private final SimpleLinearAnimation guiOpenAnim = new SimpleLinearAnimation(240L);
    private float moduleScroll = 0.0f;
    private float moduleTargetScroll = 0.0f;
    private float pendingModuleScroll = -1.0f;
    private int pendingModuleScrollFrames = 0;
    private Module focusModule;
    private boolean focusScrollDone;
    private long focusFlashUntilMs;
    private Module bindingModule = null;
    private final Map<Module, SimpleLinearAnimation> moduleToggleAnims = new HashMap<Module, SimpleLinearAnimation>();
    private float themesScroll = 0.0f;
    private float themesTargetScroll = 0.0f;
    private float configScroll = 0.0f;
    private float configTargetScroll = 0.0f;
    private static final int SB_NONE = 0;
    private static final int SB_MODULES = 1;
    private static final int SB_THEMES = 2;
    private static final int SB_CONFIG = 3;
    private int draggingScrollbar = 0;
    private float sbDragOffset = 0.0f;
    private float sbDragTrackY = 0.0f;
    private float sbDragTrackH = 0.0f;
    private float sbDragThumbH = 0.0f;
    private double sbDragMaxScroll = 0.0;
    private final ScrollbarGeometry sbModules = new ScrollbarGeometry();
    private final ScrollbarGeometry sbThemes = new ScrollbarGeometry();
    private final ScrollbarGeometry sbConfig = new ScrollbarGeometry();
    private final TextInputField configNameInput;
    private final TextInputField searchInput;
    private final CsThemeSettings themeSettings = new CsThemeSettings();
    private final CsConfigPanel configPanel;
    private final CsAutoBuyPanel autoBuyPanel = new CsAutoBuyPanel();
    private final CsCosmeticsPanel cosmeticsPanel = new CsCosmeticsPanel();
    private final SimpleLinearAnimation contentAnim = new SimpleLinearAnimation(430L);
    private float contentEnterDir = 1.0f;
    private final SimpleLinearAnimation searchExpandAnim = new SimpleLinearAnimation(220L);
    private boolean searchOpen = false;
    private int lastContentCategory = -1;
    private String prevSearchQuery = "";
    private final Map<Module, Map<Setting<?>, CsSettingComponent<?>>> moduleSettingComps = new HashMap();
    private static final String SEARCH_HINT = "click to search";
    private static final float SEARCH_H = 24.0f;
    private static final float SEARCH_ICON = 9.5f;
    private static final float SEARCH_PAD = 5.0f;
    private static final float SEARCH_ROUND = 3.0f;
    private static final float SEARCH_MIN_W = 95.0f;
    private static final float SEARCH_WIDTH_RATIO = 0.23f;
    private static final float SEARCH_SIDE_RESERVE = 96.0f;
    private static final float TEXT_OPTICAL_NUDGE = 1.0f;
    private static final float CARD_PAD = 8.0f;
    private static final float APPEAR_COL_DELAY = 0.1f;
    private static final float APPEAR_ROW_DELAY = 0.085f;
    private static final float APPEAR_DELAY_CAP = 0.62f;
    private static final float APPEAR_SLIDE = 26.0f;
    private static final float APPEAR_UNFOLD_SPLIT = 0.45f;
    private static final float SETTINGS_GAP = 3.0f;
    private static final float HEADER_TO_SETTINGS_GAP = 1.0f;
    private static final float SETTINGS_BOTTOM_PADDING = 4.0f;
    private static final float SETTINGS_SIDE_INSET = 5.0f;
    private static final float BASE_MODULE_H = 28.0f;
    private static final float MODULE_GAP_X = 5.0f;
    private static final float MODULE_GAP_Y = 5.0f;
    private static final float TOGGLE_W = 22.0f;
    private static final float TOGGLE_H = 13.0f;
    private static final float ICON_NUDGE_Y = 1.4f;
    private static final float MODULE_ICON_NUDGE_Y = 3.2f;
    private float animProgress = 0.0f;
    private float openYaw;
    private float openPitch;
    private float openEffectScale = 1.0f;
    private float openCamX;
    private float openCamY;
    private int accentColor = ColorUtil.rgba(120, 180, 255, 255);

    public CsGui(Screen previous) {
        super((Text)Text.literal((String)"CsGui"));
        ModuleManager m;
        this.previous = previous;
        this.mc = MinecraftClient.getInstance();
        this.mm = m = Manager.getModules();
        this.cgm = m != null ? (ClickGuiModule)m.getByType(ClickGuiModule.class).orElse(null) : null;
        this.selectedCategory = CsGui.clampCategory(savedCategory);
        float[] look = ClickGuiOpenEffects.captureLook();
        this.openYaw = look[0];
        this.openPitch = look[1];
        ClickGuiOpenEffects.captureBackdropCenter();
        ClickGuiOpenEffects.onGuiOpening();
        this.guiScaleAnim.show();
        this.guiOpenAnim.show();
        this.initCategoryAnimations();
        this.searchInput = new TextInputField(0.0f, 0.0f, 140.0f, 18.0f, 8.0f);
        this.searchInput.setTextSize(8.0f);
        this.searchInput.setPlaceholder("Search\u2026");
        this.searchInput.setBackgroundColor(ColorUtil.rgba(0, 0, 0, 0));
        this.searchInput.setTextColor(ColorUtil.rgba(230, 232, 238, 255));
        this.searchInput.setPlaceholderColor(ColorUtil.rgba(120, 122, 132, 200));
        this.searchInput.setCursorColor(ColorUtil.rgba(230, 232, 238, 220));
        this.searchExpandAnim.setImmediate(false);
        this.configNameInput = new TextInputField(0.0f, 0.0f, 100.0f, 22.0f, 5.0f);
        this.configNameInput.setTextSize(8.5f);
        this.configNameInput.setPlaceholder("\u0418\u043c\u044f\u2026");
        this.configNameInput.setBackgroundColor(ColorUtil.rgba(0, 0, 0, 0));
        this.configNameInput.setTextColor(ColorUtil.rgba(230, 232, 238, 255));
        this.configNameInput.setPlaceholderColor(ColorUtil.rgba(120, 122, 132, 200));
        this.configNameInput.setCursorColor(ColorUtil.rgba(230, 232, 238, 220));
        this.configPanel = new CsConfigPanel(this.configNameInput);
        this.restoreScrollForCategory(this.selectedCategory);
        this.contentAnim.show();
        this.lastContentCategory = this.selectedCategory;
    }

    private static int clampCategory(int index) {
        if (index < 0) {
            return 0;
        }
        if (index >= TOTAL_CATS) {
            return TOTAL_CATS - 1;
        }
        return index;
    }

    private void persistUiState() {
        if (this.autoBuyPanel != null) {
            this.autoBuyPanel.onGuiClosed();
        }
        savedCategory = CsGui.clampCategory(this.selectedCategory);
        this.storeScrollForCategory(this.selectedCategory);
    }

    private void storeScrollForCategory(int category) {
        if ((category = CsGui.clampCategory(category)) == THEMES_CAT_INDEX) {
            if (this.themeSettings != null) {
                savedThemesScroll = this.themeSettings.getScroll();
            }
            return;
        }
        if (category == CONFIG_CAT_INDEX) {
            if (this.configPanel != null) {
                savedConfigScroll = this.configPanel.getScroll();
            }
            return;
        }
        if (category == COSMETICS_CAT_INDEX) {
            savedCosmeticsScroll = this.cosmeticsPanel.getScroll();
            return;
        }
        if (category == AUTOBUY_CAT_INDEX) {
            if (this.autoBuyPanel != null) {
                savedAutoBuyScroll = this.autoBuyPanel.getScroll();
                savedAutoBuyRulesScroll = this.autoBuyPanel.getRulesScroll();
            }
            return;
        }
        CsGui.savedModuleScrollByCat[category] = Math.max(this.moduleTargetScroll, this.moduleScroll);
    }

    private void restoreScrollForCategory(int category) {
        float scroll;
        if ((category = CsGui.clampCategory(category)) == THEMES_CAT_INDEX) {
            if (this.themeSettings != null) {
                this.themeSettings.setScroll(savedThemesScroll);
            }
            this.moduleTargetScroll = 0.0f;
            this.moduleScroll = 0.0f;
            return;
        }
        if (category == CONFIG_CAT_INDEX) {
            if (this.configPanel != null) {
                this.configPanel.setScroll(savedConfigScroll);
            }
            this.moduleTargetScroll = 0.0f;
            this.moduleScroll = 0.0f;
            return;
        }
        if (category == COSMETICS_CAT_INDEX) {
            this.cosmeticsPanel.setScroll(savedCosmeticsScroll);
            this.moduleTargetScroll = 0.0f;
            this.moduleScroll = 0.0f;
            return;
        }
        if (category == AUTOBUY_CAT_INDEX) {
            if (this.autoBuyPanel != null) {
                this.autoBuyPanel.setScroll(savedAutoBuyScroll);
                this.autoBuyPanel.setRulesScroll(savedAutoBuyRulesScroll);
            }
            this.moduleTargetScroll = 0.0f;
            this.moduleScroll = 0.0f;
            return;
        }
        this.moduleScroll = this.moduleTargetScroll = (scroll = Math.max(0.0f, savedModuleScrollByCat[category]));
        if (scroll > 0.0f) {
            this.pendingModuleScroll = scroll;
            this.pendingModuleScrollFrames = 12;
        } else {
            this.cancelPendingModuleScroll();
        }
    }

    private void onCategoryChanged(int from, int to) {
        this.storeScrollForCategory(from);
        this.restoreScrollForCategory(to);
        this.contentEnterDir = to >= from ? 1.0f : -1.0f;
        this.contentAnim.setImmediate(false);
        this.contentAnim.show();
        if (to == COSMETICS_CAT_INDEX) {
            this.cosmeticsPanel.reset();
            this.cosmeticsPanel.setScroll(savedCosmeticsScroll);
        }
        if (to == THEMES_CAT_INDEX && this.themeSettings != null) {
            this.themeSettings.mouseReleased();
        }
        CsColorPicker.get().close();
    }

    private float contentAnimProgress() {
        return this.contentAnim.getProgress();
    }

    private float contentSlideOffset() {
        float p = CsGui.easeOutCubic(this.contentAnimProgress());
        return (1.0f - p) * 10.0f * this.contentEnterDir;
    }

    private static float easeOutCubic(float t) {
        float x = Math.max(0.0f, Math.min(1.0f, t));
        float inv = 1.0f - x;
        return 1.0f - inv * inv * inv;
    }

    public boolean isAnyTextInputFocused() {
        return this.searchOpen || this.searchInput.isFocused() || this.configNameInput.isFocused() || this.autoBuyPanel.isSearchFocused() || CsStringSetting.editing != null || TextInputField.focusedField != null;
    }

    private void openSearch() {
        this.searchOpen = true;
        this.searchExpandAnim.show();
        this.searchInput.setFocused(true);
    }

    private void closeSearch() {
        this.searchOpen = false;
        this.searchExpandAnim.hide();
        this.searchInput.setFocused(false);
        this.searchInput.setText("");
        this.prevSearchQuery = "";
    }

    private float searchExpandProgress() {
        return this.searchExpandAnim.getProgress();
    }

    private void syncClientTheme() {
        try {
            HudTheme theme = HudTheme.current();
            CsSettingComponent.themeAccent = this.accentColor = theme.accentColor;
        }
        catch (Throwable ignored) {
            CsSettingComponent.themeAccent = this.accentColor = ColorUtil.rgba(120, 180, 255, 255);
        }
    }

    private void initCategoryAnimations() {
        for (int i = 0; i < TOTAL_CATS; ++i) {
            this.catColorAnims.add(new SimpleLinearAnimation(250L));
            this.catColorAnims.get(i).hide();
        }
        if (!this.catColorAnims.isEmpty()) {
            SimpleLinearAnimation first = this.catColorAnims.get(this.selectedCategory);
            first.show();
        }
    }

    private String getSelectedCategoryName() {
        if (this.selectedCategory < ModuleCategory.values().length) {
            return ModuleCategory.values()[this.selectedCategory].getDisplayName();
        }
        int ci = this.selectedCategory - ModuleCategory.values().length;
        return ci >= 0 && ci < CLIENT_CATS.length ? CLIENT_CATS[ci] : "";
    }

    private String getSelectedCategoryIcon() {
        if (this.selectedCategory < ModuleCategory.values().length) {
            return ModuleCategory.values()[this.selectedCategory].icon();
        }
        return "";
    }

    private String getSelectedClientIconPath() {
        int ci = this.selectedCategory - ModuleCategory.values().length;
        return ci >= 0 && ci < CLIENT_CAT_ICON_PATHS.length ? CLIENT_CAT_ICON_PATHS[ci] : null;
    }

    private int alpha(float ap) {
        return Math.round(255.0f * ap);
    }

    private float designW() {
        return Render2D.getFixedScaledWidth();
    }

    private float designH() {
        return Render2D.getFixedScaledHeight();
    }

    private float uiScale() {
        float user = 1.0f;
        if (this.cgm != null) {
            try {
                user = (float)((Double)this.cgm.scaleSetting().getValue() / 100.0);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        float fit = Math.min(this.designW() / 960.0f, this.designH() / 540.0f);
        fit = Math.max(0.62f, Math.min(1.55f, fit));
        return fit * user;
    }

    private float panelW() {
        float w = 720.0f * this.uiScale();
        float max = Math.max(280.0f, this.designW() - 32.0f);
        return Math.min(w, max);
    }

    private float panelH() {
        float h = 380.0f * this.uiScale();
        float max = Math.max(220.0f, this.designH() - 32.0f);
        return Math.min(h, max);
    }

    private float miniW() {
        float w = 64.8f * this.uiScale();
        return Math.max(48.0f * this.uiScale(), Math.min(w, 64.0f * this.uiScale()));
    }

    private static int pickColumn(float[] colYs) {
        int best = 0;
        for (int i = 1; i < colYs.length; ++i) {
            if (!(colYs[i] < colYs[best])) continue;
            best = i;
        }
        return best;
    }

    private static float maxColumnY(float[] colYs) {
        float m = colYs[0];
        for (int i = 1; i < colYs.length; ++i) {
            m = Math.max(m, colYs[i]);
        }
        return m;
    }

    private float headerH() {
        return 44.0f * this.uiScale();
    }

    private float rounding() {
        return 12.0f * Math.max(0.85f, Math.min(1.2f, this.uiScale()));
    }

    private float panelX() {
        return (this.designW() - this.panelW()) * 0.5f;
    }

    private float panelY() {
        return (this.designH() - this.panelH()) * 0.5f;
    }

    private float fixedMouseX(double guiX) {
        return this.mapMouseX(Render2D.guiToFixed(guiX));
    }

    private float fixedMouseY(double guiY) {
        return this.mapMouseY(Render2D.guiToFixed(guiY));
    }

    private float[] contentArea(float sx, float sy) {
        float miniW = this.miniW();
        float headerH = this.headerH();
        float pw = this.panelW();
        float ph = this.panelH();
        float pad = 8.0f * this.uiScale();
        float cornerInset = this.rounding() * 0.45f;
        float areaX = sx + miniW + 1.5f;
        float areaY = sy + headerH + 1.5f;
        float areaW = pw - miniW - 1.5f - cornerInset;
        float areaH = ph - headerH - 1.5f - cornerInset;
        float contentX = areaX + pad;
        float contentY = areaY + pad;
        float contentW = areaW - pad * 2.0f - 4.0f - 5.0f;
        float contentH = areaH - pad * 2.0f;
        return new float[]{contentX, contentY, contentW, contentH, areaX, areaY, areaW, areaH};
    }

    private void smoothScrollToward(float target, boolean modules) {
        if (modules) {
            this.moduleScroll = Math.abs(target - this.moduleScroll) < 0.15f ? target : (this.moduleScroll += (target - this.moduleScroll) * 0.22f);
        }
    }

    private void smoothThemesScroll(float target) {
        this.themesScroll = Math.abs(target - this.themesScroll) < 0.15f ? target : (this.themesScroll += (target - this.themesScroll) * 0.22f);
    }

    private void smoothConfigScroll(float target) {
        this.configScroll = Math.abs(target - this.configScroll) < 0.15f ? target : (this.configScroll += (target - this.configScroll) * 0.22f);
    }

    public void render(DrawContext g, int mx, int my, float pt) {
        this.animProgress = this.guiOpenAnim.getProgress();
        ClickGuiOpenEffects.reportBackdrop(this.animProgress);
        this.syncClientTheme();
        float dw = this.designW();
        float dh = this.designH();
        float cx = dw * 0.5f;
        float cy = dh * 0.5f;
        this.openEffectScale = ClickGuiOpenEffects.openScale(this.animProgress);
        this.openCamX = ClickGuiOpenEffects.cameraOffsetX(this.openYaw);
        this.openCamY = ClickGuiOpenEffects.cameraOffsetY(this.openPitch);
        Render2D.beginFrame(g);
        ClickGuiOpenEffects.renderDarkness(this.animProgress, dw, dh);
        Render2D.flush();
        float x = this.panelX();
        float y = this.panelY();
        CsColorPicker.get().setClampBounds(x + 4.0f, y + 4.0f, x + this.panelW() - 4.0f, y + this.panelH() - 4.0f);
        g.getMatrices().pushMatrix();
        g.getMatrices().translate(this.openCamX, this.openCamY);
        g.getMatrices().translate(cx, cy);
        g.getMatrices().scale(this.openEffectScale, this.openEffectScale);
        g.getMatrices().translate(-cx, -cy);
        Render2D.beginFrame(g);
        this.renderBackground(g, x, y);
        this.renderMiniRects(x, y);
        this.renderCategoryTitle(x, y);
        this.renderSearchWidget(g, x, y);
        this.renderCategoryList(x, y);
        this.renderUserCard(x, y);
        this.renderModules(g, x, y);
        if (CsColorPicker.get().isOpen()) {
            float smx = this.fixedMouseX(this.mc.mouse.getX() * (double)this.mc.getWindow().getScaledWidth() / (double)this.mc.getWindow().getWidth());
            float smy = this.fixedMouseY(this.mc.mouse.getY() * (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight());
            CsColorPicker.get().render(g, (int)smx, (int)smy);
        }
        Render2D.flush();
        g.getMatrices().popMatrix();
        CsSettingComponent.tickSuppressVisibility();
    }

    private float mapMouseX(double fixedX) {
        return (float)ClickGuiOpenEffects.unprojectX(fixedX, this.openCamX, this.designW() * 0.5f, this.openEffectScale);
    }

    private float mapMouseY(double fixedY) {
        return (float)ClickGuiOpenEffects.unprojectY(fixedY, this.openCamY, this.designH() * 0.5f, this.openEffectScale);
    }

    private void renderBackground(DrawContext g, float x, float y) {
        float a = this.animProgress;
        float pw = this.panelW();
        float ph = this.panelH();
        float r = this.rounding();
        float blurR = 32.0f;
        try {
            blurR = Math.max(28.0f, HudTheme.BLUR_RADIUS);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int bg = ColorUtil.rgba(3, 3, 5, Math.round(248.0f * a));
        if (Hud.isGlassMode()) {
            Hud.renderHudBackground(x, y, pw, ph, r, blurR, 1.2f, bg);
        } else {
            Render2D.blur(x, y, pw, ph, r, blurR, 1.25f, bg);
        }
        Render2D.rect(x, y, pw, ph, r, ColorUtil.rgba(4, 4, 7, Math.round(190.0f * a)));
    }

    private void renderMiniRects(float x, float y) {
        float a = this.animProgress;
        float miniW = this.miniW();
        float headerH = this.headerH();
        float pw = this.panelW();
        float ph = this.panelH();
        float r = this.rounding();
        float inset = 0.85f;
        float ri = Math.max(0.0f, r - inset);
        int sideBg = ColorUtil.rgba(0, 0, 0, Math.round(110.0f * a));
        Render2D.rect(x + inset, y + inset, miniW - inset, ph - inset * 2.0f, ri, 0.0f, 0.0f, ri, sideBg);
        int headerBg = ColorUtil.rgba(0, 0, 0, Math.round(85.0f * a));
        Render2D.rect(x + miniW, y + inset, pw - miniW - inset, headerH - inset, 0.0f, ri, 0.0f, 0.0f, headerBg);
        float bodyY = y + headerH;
        float bodyH = ph - headerH;
        int bodyBg = ColorUtil.rgba(0, 0, 0, Math.round(48.0f * a));
        Render2D.rect(x + miniW, bodyY, pw - miniW - inset, bodyH - inset, 0.0f, 0.0f, ri, 0.0f, bodyBg);
        float vPad = Math.max(r * 0.7f, 7.0f);
        float hPad = Math.max(r * 0.55f, 5.0f);
        int sep = ColorUtil.rgba(95, 97, 105, Math.round(55.0f * a));
        Render2D.rect(x + miniW, y + vPad, 1.0f, Math.max(1.0f, ph - vPad * 2.0f), sep);
        Render2D.rect(x + miniW + 1.0f, y + headerH, Math.max(1.0f, pw - miniW - 1.0f - hPad), 1.0f, sep);
    }

    private void renderCategoryTitle(float x, float y) {
        float headerH = this.headerH();
        float s = this.uiScale();
        String name = this.getSelectedCategoryName();
        float titleP = CsGui.easeOutCubic(this.contentAnimProgress());
        float iconX = this.contentArea(x, y)[0] + (1.0f - titleP) * 10.0f * s;
        float iconSize = 11.0f * s;
        float midY = y + headerH * 0.5f + (1.0f - titleP) * 4.0f * s * this.contentEnterDir;
        float iconW = iconSize;
        String clientIcon = this.getSelectedClientIconPath();
        if (clientIcon == null && this.selectedCategory == AUTOBUY_CAT_INDEX) {
            clientIcon = "cataclysm:icons/menu/new/grab.png";
        }
        float titleAlpha = this.animProgress * titleP;
        if (clientIcon != null) {
            CsMenuAssets.icon(clientIcon, iconX, midY - iconSize * 0.5f, iconSize, CsGui.withAlpha(this.accentColor, this.alpha(titleAlpha)));
        } else {
            String icon = this.getSelectedCategoryIcon();
            iconW = Render2D.textWidth(FontType.MAINMENUSCREEN, icon, 9.0f * s);
            float iconNudge = 1.4f * s;
            Render2D.text(FontType.MAINMENUSCREEN, icon, iconX, midY - 9.0f * s * 0.5f + iconNudge, 9.0f * s, CsGui.withAlpha(this.accentColor, this.alpha(titleAlpha)));
        }
        float textX = iconX + iconW + 6.0f * s;
        float nameSize = 11.5f * s;
        Render2D.text(FontType.INTER_SEMI, name, textX, this.centerTextY(midY, nameSize), nameSize, ColorUtil.rgba(240, 240, 245, this.alpha(titleAlpha)));
    }

    private float centerTextY(float middleY, float textSize) {
        return middleY - textSize * 0.5f + 1.0f * this.uiScale();
    }

    private float userCardHeight() {
        return 36.0f * this.uiScale();
    }

    private void renderCategoryList(float sx, float sy) {
        this.catHitBoxes.clear();
        this.catRectPositions.clear();
        float s = this.uiScale();
        float y = sy + 10.0f * s;
        float itemStep = 28.0f * s;
        float fontSize = 10.0f * s;
        float cardH = this.userCardHeight();
        float clipBottomPad = this.rounding() + cardH + 8.0f * s;
        float clipH = Math.max(20.0f, this.panelH() - clipBottomPad - 4.0f * s);
        Render2D.pushScissor(null, sx + 1.0f, sy + 4.0f * s, this.miniW() - 2.0f, clipH);
        while (this.catColorAnims.size() < TOTAL_CATS) {
            this.catColorAnims.add(new SimpleLinearAnimation(250L));
        }
        int idx = 0;
        for (ModuleCategory cat : ModuleCategory.values()) {
            if (cat == ModuleCategory.AUTOBUY) {
                this.renderClientCategoryItem(sx, y, idx, cat.getDisplayName(), "cataclysm:icons/menu/new/grab.png", fontSize, s);
            } else {
                this.renderCategoryItem(sx, y, idx, cat.getDisplayName(), cat.icon(), fontSize, s);
            }
            y += itemStep;
            ++idx;
        }
        y += 8.0f * s;
        for (int i = 0; i < CLIENT_CATS.length; ++i) {
            this.renderClientCategoryItem(sx, y, idx, CLIENT_CATS[i], CLIENT_CAT_ICON_PATHS[i], fontSize, s);
            y += itemStep;
            ++idx;
        }
        Render2D.popScissor(null);
        if (!this.catRectPositions.isEmpty() && this.selectedCategory >= 0 && this.selectedCategory < this.catRectPositions.size()) {
            float targetY = this.catRectPositions.get(this.selectedCategory).floatValue();
            if (!this.rectPositionInitialized) {
                this.fromRectY = this.toRectY = targetY;
                this.rectPositionInitialized = true;
            } else if (Math.abs(this.toRectY - targetY) > 0.5f) {
                this.fromRectY += (this.toRectY - this.fromRectY) * this.rectSlideAnim.getProgress();
                this.toRectY = targetY;
                this.rectSlideAnim.show();
            }
        }
    }

    private void renderUserCard(float sx, float sy) {
        float s = this.uiScale();
        float a = this.animProgress;
        float pad = 6.0f * s;
        float cardH = this.userCardHeight();
        float cardW = this.miniW() - pad * 2.0f;
        float cardX = sx + pad;
        float cardY = sy + this.panelH() - cardH - pad - 2.0f * s;
        float r = 7.0f * s;
        Render2D.rect(cardX, cardY, cardW, cardH, r, ColorUtil.rgba(255, 255, 255, Math.round(10.0f * a)));
        Render2D.outline(cardX, cardY, cardW, cardH, r, 0.65f, ColorUtil.rgba(255, 255, 255, Math.round(16.0f * a)));
        float face = Math.min(22.0f * s, Math.min(cardW, cardH) - 8.0f * s);
        float faceX = cardX + (cardW - face) * 0.5f;
        float faceY = cardY + (cardH - face) * 0.5f;
        int faceCol = ColorUtil.rgba(255, 255, 255, this.alpha(a));
        String nick = "Player";
        try {
            if (this.mc.player != null) {
                nick = this.mc.player.getGameProfile().name();
                if (nick == null || nick.isEmpty()) {
                    nick = this.mc.player.getName().getString();
                }
                String texture = this.mc.player.getSkin().comp_1626().comp_3627().toString();
                Render2D.imageUvNearest(texture, faceX, faceY, face, face, 3.5f * s, 1.0f, 0.125f, 0.125f, 0.25f, 0.25f, faceCol);
                Render2D.imageUvNearest(texture, faceX, faceY, face, face, 3.5f * s, 1.0f, 0.625f, 0.125f, 0.75f, 0.25f, faceCol);
            } else {
                Render2D.rect(faceX, faceY, face, face, 3.5f * s, ColorUtil.rgba(60, 62, 70, Math.round(200.0f * a)));
                String letter = nick.isEmpty() ? "?" : nick.substring(0, 1).toUpperCase(Locale.US);
                float letterSize = 9.0f * s;
                float lw = Render2D.textWidth(FontType.INTER_SEMI, letter, letterSize);
                Render2D.text(FontType.INTER_SEMI, letter, faceX + (face - lw) * 0.5f, faceY + face * 0.28f, letterSize, ColorUtil.rgba(220, 222, 230, this.alpha(a)));
            }
        }
        catch (Throwable t) {
            Render2D.rect(faceX, faceY, face, face, 3.5f * s, ColorUtil.rgba(60, 62, 70, Math.round(200.0f * a)));
        }
    }

    private void drawClippedText(FontType font, String text, float x, float y, float size, int color, float maxW) {
        if (text == null || text.isEmpty() || maxW <= 4.0f) {
            return;
        }
        float tw = Render2D.textWidth(font, text, size);
        if (tw <= maxW) {
            Render2D.text(font, text, x, y, size, color);
            return;
        }
        String ell = "...";
        float ew = Render2D.textWidth(font, ell, size);
        String cut = text;
        while (cut.length() > 1 && Render2D.textWidth(font, cut, size) + ew > maxW) {
            cut = cut.substring(0, cut.length() - 1);
        }
        Render2D.text(font, cut + ell, x, y, size, color);
    }

    private void renderCategoryItem(float sx, float y, int idx, String name, String icon, float fontSize, float s) {
        float itemH = 26.0f * s;
        float padX = 6.0f * s;
        float itemW = this.miniW() - padX * 2.0f;
        float rectY = y;
        this.catRectPositions.add(Float.valueOf(rectY));
        this.catHitBoxes.add(new float[]{sx + padX, rectY, itemW, itemH});
        if (this.selectedCategory == idx) {
            float progress = this.rectSlideAnim.getProgress();
            float animY = this.fromRectY + (this.toRectY - this.fromRectY) * progress;
            Render2D.rect(sx + padX, animY, itemW, itemH, 7.0f, ColorUtil.rgba(255, 255, 255, Math.round(12.0f * this.animProgress)));
            float barH = 12.0f * s;
            Render2D.rect(sx + padX + 1.5f, animY + (itemH - barH) * 0.5f, 2.0f, barH, 0.0f, 2.5f, 2.5f, 0.0f, CsGui.withAlpha(this.accentColor, this.alpha(this.animProgress)));
        }
        float animP = this.catColorAnims.get(idx).getProgress();
        int grayColor = ColorUtil.rgba(130, 132, 140, this.alpha(this.animProgress));
        int iconColor = ColorUtil.lerpColor(grayColor, CsGui.withAlpha(this.accentColor, this.alpha(this.animProgress)), animP);
        float iconSize = 13.0f * s;
        float iconW = Render2D.textWidth(FontType.MAINMENUSCREEN, icon, iconSize);
        float mid = rectY + itemH * 0.5f;
        float iconX = sx + padX + (itemW - iconW) * 0.5f;
        float iconNudge = 1.4f * s;
        Render2D.text(FontType.MAINMENUSCREEN, icon, iconX, mid - iconSize * 0.5f + iconNudge, iconSize, iconColor);
    }

    private void renderClientCategoryItem(float sx, float y, int idx, String name, String iconPath, float fontSize, float s) {
        float itemH = 26.0f * s;
        float padX = 6.0f * s;
        float itemW = this.miniW() - padX * 2.0f;
        float rectY = y;
        this.catRectPositions.add(Float.valueOf(rectY));
        this.catHitBoxes.add(new float[]{sx + padX, rectY, itemW, itemH});
        if (this.selectedCategory == idx) {
            float progress = this.rectSlideAnim.getProgress();
            float animY = this.fromRectY + (this.toRectY - this.fromRectY) * progress;
            Render2D.rect(sx + padX, animY, itemW, itemH, 7.0f, ColorUtil.rgba(255, 255, 255, Math.round(12.0f * this.animProgress)));
            float barH = 12.0f * s;
            Render2D.rect(sx + padX + 1.5f, animY + (itemH - barH) * 0.5f, 2.0f, barH, 0.0f, 2.5f, 2.5f, 0.0f, CsGui.withAlpha(this.accentColor, this.alpha(this.animProgress)));
        }
        float animP = this.catColorAnims.get(idx).getProgress();
        int grayColor = ColorUtil.rgba(130, 132, 140, this.alpha(this.animProgress));
        int iconColor = ColorUtil.lerpColor(grayColor, CsGui.withAlpha(this.accentColor, this.alpha(this.animProgress)), animP);
        float iconSize = 14.0f * s;
        float mid = rectY + itemH * 0.5f;
        float iconX = sx + padX + (itemW - iconSize) * 0.5f;
        CsMenuAssets.icon(iconPath, iconX, mid - iconSize * 0.5f, iconSize, iconColor);
    }

    private float[] searchRect(float sx, float sy) {
        float s = this.uiScale();
        float h = 24.0f * s;
        float pad = 10.0f * s;
        float miniW = this.miniW();
        float contentW = this.panelW() - miniW;
        float maxW = Math.max(120.0f * s, contentW - 96.0f * s * 2.0f - pad * 2.0f);
        float w = Math.min(maxW, Math.max(95.0f * s, contentW * 0.23f));
        float x = sx + miniW + (contentW - w) * 0.5f;
        float y = sy + (this.headerH() - h) * 0.5f;
        return new float[]{x, y, w, h, 9.5f * s};
    }

    private void renderSearchWidget(DrawContext g, float sx, float sy) {
        float s = this.uiScale();
        float[] r = this.searchRect(sx, sy);
        float x = r[0];
        float y = r[1];
        float w = r[2];
        float h = r[3];
        float iconSize = r[4];
        float a = this.animProgress;
        float ep = this.searchExpandProgress();
        if (this.searchOpen) {
            this.searchExpandAnim.show();
        } else {
            this.searchExpandAnim.hide();
        }
        boolean focused = this.searchInput.isFocused();
        int fill = ColorUtil.rgba(255, 255, 255, Math.round((9.0f + 6.0f * ep) * a));
        int border = focused ? CsGui.withAlpha(this.accentColor, Math.round(150.0f * a)) : ColorUtil.rgba(255, 255, 255, Math.round((18.0f + 10.0f * ep) * a));
        Render2D.rect(x, y, w, h, 3.0f, fill);
        Render2D.outline(x, y, w, h, 3.0f, 0.85f, border);
        float iconX = x + 5.0f * s;
        float iconY = y + (h - iconSize) * 0.5f;
        CsMenuAssets.icon("cataclysm:icons/menu/new/search.png", iconX, iconY, iconSize, CsGui.withAlpha(focused ? this.accentColor : ColorUtil.rgba(150, 154, 165, 255), Math.round(255.0f * a)));
        float textPadL = 5.0f * s + iconSize + 4.0f * s;
        float textX = x + textPadL;
        float textSize = 8.0f * s;
        if (!this.searchOpen) {
            float ty = y + (h - textSize) * 0.5f;
            float hintW = Render2D.textWidth(FontType.INTER_MEDIUM, SEARCH_HINT, textSize);
            float hintX = x + (w - hintW) * 0.5f;
            Render2D.text(FontType.INTER_MEDIUM, SEARCH_HINT, hintX, ty, textSize, ColorUtil.rgba(128, 132, 143, Math.round(215.0f * a)));
            return;
        }
        float closeSz = 8.0f * s;
        float closeX = x + w - closeSz - 5.0f * s;
        CsMenuAssets.icon("cataclysm:icons/menu/new/cross.png", closeX, y + (h - closeSz) * 0.5f, closeSz, ColorUtil.rgba(170, 100, 100, Math.round(220.0f * a)));
        float textPadR = closeSz + 5.0f * s * 2.0f;
        this.searchInput.setTextSize(textSize);
        this.searchInput.setPlaceholder("");
        this.searchInput.setPosition(textX, y);
        this.searchInput.setSize(Math.max(12.0f, w - textPadL - textPadR), h);
        this.searchInput.render(g);
    }

    private String settingTypeIcon(Setting<?> s) {
        if (s == null) {
            return "cataclysm:icons/menu/new/frame.png";
        }
        return switch (s.getType()) {
            default -> throw new MatchException(null, null);
            case SettingType.BOOLEAN -> "cataclysm:icons/menu/new/checkmark.png";
            case SettingType.NUMBER -> "cataclysm:icons/menu/new/slider.png";
            case SettingType.MODE -> "cataclysm:icons/menu/new/enum.png";
            case SettingType.MULTI_MODE -> "cataclysm:icons/menu/new/multienum.png";
            case SettingType.BIND -> "cataclysm:icons/menu/new/keyboard.png";
            case SettingType.STRING -> "cataclysm:icons/menu/new/text.png";
            case SettingType.COLOR -> "cataclysm:icons/menu/new/brush.png";
            case SettingType.BUTTON -> "cataclysm:icons/menu/new/click.png";
        };
    }

    private boolean handleSearchClicked(double mx, double my, int btn) {
        boolean inside;
        float sx = this.panelX();
        float sy = this.panelY();
        float s = this.uiScale();
        float[] r = this.searchRect(sx, sy);
        float x = r[0];
        float y = r[1];
        float w = r[2];
        float h = r[3];
        float iconSize = r[4];
        boolean bl = inside = mx >= (double)x && mx <= (double)(x + w) && my >= (double)y && my <= (double)(y + h);
        if (!this.searchOpen) {
            if (btn == 0 && inside) {
                this.openSearch();
                return true;
            }
            return false;
        }
        float closeSz = 7.0f * s;
        float closeX = x + w - closeSz - 5.0f * s;
        if (btn == 0 && inside && mx >= (double)(closeX - 4.0f * s)) {
            this.closeSearch();
            return true;
        }
        String query = this.searchInput.getText();
        if (query != null && !query.isBlank() && btn == 0) {
            float[] area = this.contentArea(sx, sy);
            float contentX = area[0];
            float contentY = area[1];
            float contentW = area[2];
            float contentH = area[3];
            float rowH = 30.0f * s;
            float listY = contentY + 18.0f * s;
            List<SearchHit> hits = this.searchAll(query);
            int max = Math.min(hits.size(), (int)((contentH - 20.0f * s) / rowH) + 2);
            for (int i = 0; i < max && i < hits.size(); ++i) {
                float ry = listY + (float)i * rowH;
                if (!(mx >= (double)contentX) || !(mx <= (double)(contentX + contentW)) || !(my >= (double)ry) || !(my <= (double)(ry + rowH - 2.0f * s))) continue;
                this.navigateToHit(hits.get(i));
                return true;
            }
        }
        if (inside) {
            float textPadL = 5.0f * s + iconSize + 4.0f * s;
            float textPadR = closeSz + 5.0f * s * 2.0f;
            this.searchInput.setPosition(x + textPadL, y);
            this.searchInput.setSize(Math.max(12.0f, w - textPadL - textPadR), h);
            boolean handled = this.searchInput.mouseClicked(mx, my, btn);
            if (!handled) {
                this.searchInput.setFocused(true);
            }
            return true;
        }
        if (btn == 0) {
            this.closeSearch();
            return false;
        }
        return false;
    }

    private void navigateToHit(SearchHit hit) {
        Module m = hit.module;
        ModuleCategory cat = m.getCategory();
        if (cat != null) {
            ModuleCategory[] cats = ModuleCategory.values();
            int idx = -1;
            for (int c = 0; c < cats.length; ++c) {
                if (cats[c] != cat) continue;
                idx = c;
                break;
            }
            if (idx >= 0) {
                int prev = this.selectedCategory;
                this.selectedCategory = idx;
                if (prev != idx) {
                    this.onCategoryChanged(prev, idx);
                    for (int j = 0; j < this.catColorAnims.size(); ++j) {
                        if (j == idx) {
                            this.catColorAnims.get(j).show();
                            continue;
                        }
                        this.catColorAnims.get(j).hide();
                    }
                }
            }
        }
        this.focusModule = m;
        this.focusScrollDone = false;
        this.focusFlashUntilMs = System.currentTimeMillis() + 1600L;
        this.cancelPendingModuleScroll();
        this.closeSearch();
    }

    private List<SearchHit> searchAll(String query) {
        if (this.mm == null || query == null || query.isBlank()) {
            return Collections.emptyList();
        }
        String lq = query.toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
        ArrayList<SearchHit> out = new ArrayList<SearchHit>();
        for (Module m : this.mm.getModules()) {
            String n = m.getName().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
            boolean exact = n.equals(lq);
            boolean starts = n.startsWith(lq);
            boolean contains = n.contains(lq);
            if (exact || starts || contains) {
                out.add(new SearchHit(m, null, exact, starts));
            }
            for (Setting<?> s : m.getSettings()) {
                boolean sc;
                if (s.getName() == null) continue;
                String sn = s.getName().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
                String sd = s.getDescription() == null ? "" : s.getDescription().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
                boolean se = sn.equals(lq);
                boolean ss = sn.startsWith(lq);
                boolean bl = sc = sn.contains(lq) || sd.contains(lq);
                if (!se && !ss && !sc) continue;
                out.add(new SearchHit(m, s, se, ss));
            }
        }
        out.sort((a, b) -> {
            if (a.exact != b.exact) {
                return a.exact ? -1 : 1;
            }
            if (a.startsWith != b.startsWith) {
                return a.startsWith ? -1 : 1;
            }
            if (a.isSetting() != b.isSetting()) {
                return a.isSetting() ? 1 : -1;
            }
            String an = a.isSetting() ? a.setting.getName() : a.module.getName();
            String bn = b.isSetting() ? b.setting.getName() : b.module.getName();
            return an.compareToIgnoreCase(bn);
        });
        return out;
    }

    private List<Module> searchModules(String query) {
        return this.searchAll(query).stream().map(h -> h.module).distinct().collect(Collectors.toList());
    }

    private List<Module> getModulesToRender() {
        if (this.searchOpen) {
            return Collections.emptyList();
        }
        if (this.selectedCategory >= ModuleCategory.values().length) {
            return Collections.emptyList();
        }
        ModuleCategory cat = ModuleCategory.values()[this.selectedCategory];
        return this.mm != null ? this.mm.getByCategory(cat) : Collections.emptyList();
    }

    private void renderSearchTab(DrawContext g, float sx, float sy) {
        String hint;
        float s = this.uiScale();
        float[] area = this.contentArea(sx, sy);
        float fade = this.contentAnimProgress() * this.searchExpandProgress();
        float a = this.animProgress * Math.max(0.2f, fade);
        float contentX = area[0];
        float contentY = area[1];
        float contentW = area[2];
        float contentH = area[3];
        Render2D.rect(contentX, contentY, contentW, contentH, 8.0f, ColorUtil.rgba(255, 255, 255, Math.round(5.0f * a)));
        String q = this.searchInput.getText();
        float titleSz = 10.0f * s;
        Render2D.text(FontType.INTER_SEMI, "Search", contentX + 4.0f * s, contentY + 2.0f * s, titleSz, ColorUtil.rgba(200, 204, 214, Math.round(255.0f * a)));
        String string = hint = q == null || q.isBlank() ? "Type to search modules & settings\u2026" : "";
        if (!hint.isEmpty()) {
            Render2D.text(FontType.INTER_MEDIUM, hint, contentX + 4.0f * s, contentY + 16.0f * s, 8.0f * s, ColorUtil.rgba(110, 114, 124, Math.round(220.0f * a)));
            return;
        }
        List<SearchHit> hits = this.searchAll(q);
        if (hits.isEmpty()) {
            Render2D.text(FontType.INTER_SEMI, "No results", contentX + 4.0f * s, contentY + 22.0f * s, 9.0f * s, ColorUtil.rgba(140, 144, 155, Math.round(255.0f * a)));
            return;
        }
        float rowH = 30.0f * s;
        float listY = contentY + 18.0f * s;
        float listH = contentH - 20.0f * s;
        Render2D.pushScissor(g, contentX, listY, contentW, listH);
        int max = Math.min(hits.size(), (int)(listH / rowH) + 2);
        for (int i = 0; i < max && i < hits.size(); ++i) {
            SearchHit hit = hits.get(i);
            float ry = listY + (float)i * rowH;
            if (ry + rowH < listY || ry > listY + listH) continue;
            boolean settingHit = hit.isSetting();
            Render2D.rect(contentX, ry, contentW, rowH - 2.0f * s, 6.0f, ColorUtil.rgba(255, 255, 255, Math.round(6.0f * a)));
            String icon = settingHit ? this.settingTypeIcon(hit.setting) : "cataclysm:icons/menu/new/frame.png";
            CsMenuAssets.icon(icon, contentX + 6.0f * s, ry + (rowH - 12.0f * s) * 0.45f, 12.0f * s, CsGui.withAlpha(ColorUtil.rgba(160, 164, 175, 255), Math.round(255.0f * a)));
            String name = settingHit ? hit.setting.getName() : hit.module.getName();
            float nameSz = 9.5f * s;
            float nameX = contentX + 24.0f * s;
            this.drawClippedText(FontType.INTER_SEMI, name, nameX, ry + 4.0f * s, nameSz, ColorUtil.rgba(232, 234, 240, Math.round(255.0f * a)), contentW - 90.0f * s);
            String badge = settingHit ? "Setting" : "Module";
            float badgeSz = 7.0f * s;
            float badgeW = Render2D.textWidth(FontType.INTER_SEMI, badge, badgeSz) + 8.0f * s;
            float badgeH = 12.0f * s;
            float badgeX = contentX + contentW - badgeW - 6.0f * s;
            Render2D.rect(badgeX, ry + 4.0f * s, badgeW, badgeH, 4.0f, CsGui.withAlpha(this.accentColor, Math.round(45.0f * a)));
            float bw = Render2D.textWidth(FontType.INTER_SEMI, badge, badgeSz);
            Render2D.text(FontType.INTER_SEMI, badge, badgeX + (badgeW - bw) * 0.5f, ry + 5.5f * s, badgeSz, CsGui.withAlpha(this.accentColor, Math.round(230.0f * a)));
            String path = settingHit ? hit.module.getCategory().getDisplayName() + "  \u203a  " + hit.module.getName() : hit.module.getCategory().getDisplayName();
            this.drawClippedText(FontType.INTER_MEDIUM, path, nameX, ry + 16.0f * s, 7.5f * s, ColorUtil.rgba(120, 124, 135, Math.round(255.0f * a)), contentW - 40.0f * s);
        }
        Render2D.popScissor(g);
    }

    private void drawToggleSwitch(float x, float y, float w, float h, float progress, float alphaMul) {
        int a = this.alpha(alphaMul);
        int fillOff = ColorUtil.rgba(255, 255, 255, Math.round(12.0f * alphaMul));
        int fillOn = CsGui.withAlpha(this.accentColor, Math.round(220.0f * alphaMul));
        int fill = ColorUtil.lerpColor(fillOff, fillOn, progress);
        int outlineOff = ColorUtil.rgba(255, 255, 255, Math.round(18.0f * alphaMul));
        int outlineOn = CsGui.withAlpha(this.accentColor, Math.round(160.0f * alphaMul));
        int outline = ColorUtil.lerpColor(outlineOff, outlineOn, progress);
        float r = h * 0.5f;
        Render2D.rect(x, y, w, h, r, fill);
        Render2D.outline(x, y, w, h, r, 0.85f, outline);
        float pad = 2.0f;
        float kn = h - pad * 2.0f;
        float travel = Math.max(0.0f, w - pad * 2.0f - kn);
        float kx = x + pad + travel * progress;
        float ky = y + pad;
        int knOff = ColorUtil.rgba(175, 178, 188, a);
        int knOn = ColorUtil.rgba(255, 255, 255, a);
        int knCol = ColorUtil.lerpColor(knOff, knOn, progress);
        Render2D.rect(kx, ky, kn, kn, kn * 0.5f, knCol);
    }

    private CsSettingComponent<?> getOrCreateSettingComp(Module mod, Setting<?> set, float width) {
        Map comps = this.moduleSettingComps.computeIfAbsent(mod, k -> new HashMap());
        CsSettingComponent<?> comp = (CsSettingComponent<?>)comps.get(set);
        if (comp == null) {
            comp = CsSettingComponent.create(set, width);
            comps.put(set, comp);
        } else {
            comp.setWidth(width);
        }
        return comp;
    }

    private void updateSettingVisibility(Module mod) {
        for (Setting<?> s : mod.getSettings()) {
            CsSettingComponent<?> comp = this.getOrCreateSettingComp(mod, s, 100.0f);
            comp.updateVisibility(s.isVisible());
        }
    }

    private boolean hasRenderableSettings(Module mod) {
        for (Setting<?> s : mod.getSettings()) {
            CsSettingComponent<?> comp = this.getOrCreateSettingComp(mod, s, 100.0f);
            if (!(comp.getVisibilityAlpha() > 0.01f)) continue;
            return true;
        }
        return false;
    }

    private float getSettingsHeight(Module mod, float width) {
        float s = this.uiScale();
        float innerW = width - 5.0f * s * 2.0f;
        float total = 0.0f;
        for (Setting<?> setting : mod.getSettings()) {
            float h;
            CsSettingComponent<?> comp = this.getOrCreateSettingComp(mod, setting, innerW);
            float va = comp.getVisibilityAlpha();
            if (va <= 0.01f || (h = comp.getHeight() * va) <= 0.01f) continue;
            total += h + 3.0f * s * va;
        }
        if (total > 0.0f) {
            total += 4.0f * s;
        }
        return total;
    }

    private void renderSettingComps(DrawContext g, Module mod, float mx, float my, float width, int mouseX, int mouseY, int alpha) {
        float s = this.uiScale();
        float sy = my;
        float innerW = width - 5.0f * s * 2.0f;
        float innerX = mx + 5.0f * s;
        for (Setting<?> setting : mod.getSettings()) {
            CsSettingComponent<?> comp = this.getOrCreateSettingComp(mod, setting, innerW);
            float va = comp.getVisibilityAlpha();
            if (va <= 0.001f) continue;
            int compAlpha = (int)((float)alpha * va);
            comp.draw(innerX, sy, mouseX, mouseY, compAlpha);
            sy += comp.getHeight() * va + 3.0f * s * va;
        }
    }

    private boolean handleSettingClicked(Module mod, double mouseX, double mouseY, int button, float mx, float my, float width) {
        float s = this.uiScale();
        float sy = my;
        float innerW = width - 5.0f * s * 2.0f;
        float innerX = mx + 5.0f * s;
        for (Setting<?> setting : mod.getSettings()) {
            CsSettingComponent<?> comp = this.getOrCreateSettingComp(mod, setting, innerW);
            float va = comp.getVisibilityAlpha();
            if (va <= 0.01f) continue;
            float sh = comp.getHeight() * va;
            if (va >= 0.35f && mouseX >= (double)innerX && mouseX <= (double)(innerX + innerW) && mouseY >= (double)sy && mouseY <= (double)(sy + sh)) {
                comp.mouseClicked(mouseX, mouseY, button, innerX, sy);
                return true;
            }
            sy += sh + 3.0f * s * va;
        }
        return false;
    }

    private void renderModules(DrawContext g, float sx, float sy) {
        float s = this.uiScale();
        CsSettingComponent.setLayoutScale(s);
        if (this.searchOpen || this.selectedCategory >= ModuleCategory.values().length || this.selectedCategory == AUTOBUY_CAT_INDEX) {
            this.sbModules.clear();
        }
        if (this.searchOpen) {
            this.renderSearchTab(g, sx, sy);
            return;
        }
        String q = "";
        if (!q.equals(this.prevSearchQuery)) {
            this.moduleTargetScroll = 0.0f;
            this.moduleScroll = 0.0f;
            this.prevSearchQuery = q;
        }
        List<Module> mods = this.getModulesToRender();
        if (this.selectedCategory == THEMES_CAT_INDEX) {
            this.renderThemesPanel(g, sx, sy);
            return;
        }
        if (this.selectedCategory == CONFIG_CAT_INDEX) {
            this.renderConfigsPanel(g, sx, sy);
            return;
        }
        if (this.selectedCategory == COSMETICS_CAT_INDEX) {
            this.renderCosmeticsPanel(g, sx, sy);
            return;
        }
        if (this.selectedCategory == AUTOBUY_CAT_INDEX) {
            this.renderAutoBuyPanel(g, sx, sy);
            return;
        }
        if (mods.isEmpty()) {
            return;
        }
        float[] area = this.contentArea(sx, sy);
        float slide = this.contentSlideOffset();
        float fade = this.contentAnimProgress();
        float contentX = area[0];
        float contentY = area[1] + slide;
        float contentW = area[2];
        float contentH = area[3];
        float moduleGap = 5.0f * s;
        float moduleW = (contentW - moduleGap * 2.0f) / 3.0f;
        float baseModuleH = 28.0f * s;
        float moduleGapY = 5.0f * s;
        float headerToSettings = 1.0f * s;
        float[] heights = new float[mods.size()];
        for (int i = 0; i < mods.size(); ++i) {
            this.updateSettingVisibility(mods.get(i));
            float sh = this.getSettingsHeight(mods.get(i), moduleW);
            heights[i] = sh > 0.0f ? baseModuleH + headerToSettings + sh : baseModuleH;
        }
        float[] colYs = new float[3];
        Arrays.fill(colYs, contentY);
        float focusOffset = -1.0f;
        for (int i = 0; i < mods.size(); ++i) {
            int col = CsGui.pickColumn(colYs);
            if (mods.get(i) == this.focusModule) {
                focusOffset = colYs[col] - contentY;
            }
            int n = col;
            colYs[n] = colYs[n] + (heights[i] + moduleGapY);
        }
        float totalContentH = CsGui.maxColumnY(colYs) - contentY;
        if (mods.size() > 0) {
            totalContentH = Math.max(0.0f, totalContentH - moduleGapY);
        }
        float maxScroll = Math.max(0.0f, totalContentH - contentH);
        if (this.focusModule != null && !this.focusScrollDone) {
            if (focusOffset < 0.0f) {
                this.focusModule = null;
            } else {
                this.moduleTargetScroll = this.moduleScroll = Math.max(0.0f, Math.min(maxScroll, focusOffset - 10.0f * s));
                this.focusScrollDone = true;
            }
        }
        if (this.pendingModuleScrollFrames > 0) {
            --this.pendingModuleScrollFrames;
            this.moduleTargetScroll = this.moduleScroll = Math.max(0.0f, Math.min(this.pendingModuleScroll, maxScroll));
            if (this.pendingModuleScrollFrames == 0) {
                this.pendingModuleScroll = -1.0f;
            }
        }
        this.moduleTargetScroll = Math.max(0.0f, Math.min(this.moduleTargetScroll, maxScroll));
        this.smoothScrollToward(this.moduleTargetScroll, true);
        boolean appearEnabled = ClickGuiOpenEffects.moduleAppearEnabled();
        int[] rowInColumn = new int[3];
        if (this.draggingScrollbar == 1 && maxScroll > 0.0f) {
            this.cancelPendingModuleScroll();
            float fmy = this.fixedMouseY(this.mc.mouse.getY() * (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight());
            float rel = (fmy - this.sbDragTrackY - this.sbDragOffset) / Math.max(1.0f, this.sbDragTrackH - this.sbDragThumbH);
            this.moduleTargetScroll = this.moduleScroll = Math.max(0.0f, Math.min(maxScroll, rel * maxScroll));
        }
        Render2D.pushScissor(g, contentX, contentY, contentW, contentH);
        this.renderScrollbar(this.sbModules, contentX + contentW + 5.0f, contentY, 4.0f, contentH, this.moduleScroll, maxScroll);
        float baseMa = this.animProgress * Math.max(0.15f, fade);
        float smx = this.fixedMouseX(this.mc.mouse.getX() * (double)this.mc.getWindow().getScaledWidth() / (double)this.mc.getWindow().getWidth());
        float smy = this.fixedMouseY(this.mc.mouse.getY() * (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight());
        float nameSize = 9.5f * s;
        float packBaseY = area[1] + slide;
        Arrays.fill(colYs, packBaseY - this.moduleScroll);
        for (int i = 0; i < mods.size(); ++i) {
            float drawH;
            int col;
            Module mod = mods.get(i);
            int n = col = CsGui.pickColumn(colYs);
            rowInColumn[n] = rowInColumn[n] + 1;
            float h = heights[i];
            float mx = contentX + (float)col * (moduleW + moduleGap);
            float my = colYs[col];
            int n2 = col;
            colYs[n2] = colYs[n2] + (h + moduleGapY);
            if (my + h < contentY - 24.0f || my > contentY + contentH + 24.0f) continue;
            float appear = 1.0f;
            float unfold = 1.0f;
            if (appearEnabled) {
                int row;
                float delay = Math.min(0.62f, (float)col * 0.1f + (float)row * 0.085f);
                float local = Math.max(0.0f, Math.min(1.0f, (fade - delay) / Math.max(0.12f, 1.0f - delay)));
                if (local <= 0.001f) continue;
                float headerPhase = Math.min(1.0f, local / 0.45f);
                appear = CsGui.easeOutCubic(headerPhase);
                unfold = local <= 0.45f ? 0.0f : CsGui.easeOutCubic((local - 0.45f) / 0.55f);
                my += (1.0f - appear) * 26.0f * s * this.contentEnterDir;
                mx += (1.0f - appear) * 6.0f * s;
            }
            float ma = baseMa * appear;
            float f = drawH = h <= baseModuleH ? h : baseModuleH + (h - baseModuleH) * unfold;
            if (mod == this.focusModule) {
                long left = this.focusFlashUntilMs - System.currentTimeMillis();
                if (left <= 0L) {
                    this.focusModule = null;
                } else {
                    float life = Math.min(1.0f, (float)left / 1600.0f);
                    float pulse = 0.55f + 0.45f * (float)Math.sin((double)System.currentTimeMillis() / 130.0);
                    float strength = life * pulse * ma;
                    for (int ring = 3; ring >= 1; --ring) {
                        float spread = (float)ring * 2.0f * s;
                        Render2D.rect(mx - spread, my - spread, moduleW + spread * 2.0f, drawH + spread * 2.0f, 7.0f + spread, CsGui.withAlpha(this.accentColor, Math.round(20.0f * strength / (float)ring)));
                    }
                    Render2D.rect(mx, my, moduleW, drawH, 7.0f, CsGui.withAlpha(this.accentColor, Math.round(26.0f * strength)));
                    Render2D.outline(mx, my, moduleW, drawH, 7.0f, 1.2f, CsGui.withAlpha(this.accentColor, Math.round(220.0f * strength)));
                }
            }
            SimpleLinearAnimation toggleAnim = this.moduleToggleAnims.computeIfAbsent(mod, k -> new SimpleLinearAnimation(220L));
            if (mod.isEnabled()) {
                toggleAnim.show();
            } else {
                toggleAnim.hide();
            }
            float toggleP = toggleAnim.getProgress();
            int nameColor = ColorUtil.lerpColor(ColorUtil.rgba(155, 158, 168, this.alpha(ma)), ColorUtil.rgba(240, 242, 248, this.alpha(ma)), 0.2f + 0.8f * toggleP);
            int cardFill = ColorUtil.rgba(255, 255, 255, Math.round((7.0f + 5.0f * toggleP) * ma));
            Render2D.rect(mx, my, moduleW, drawH, 7.0f, cardFill);
            Render2D.outline(mx, my, moduleW, drawH, 7.0f, 1.0f, ColorUtil.lerpColor(ColorUtil.rgba(255, 255, 255, Math.round(12.0f * ma)), CsGui.withAlpha(this.accentColor, Math.round(50.0f * ma)), toggleP * 0.4f));
            float headerMid = my + baseModuleH * 0.5f;
            float nameX = mx + 8.0f * s;
            float tw = 22.0f * s * 0.92f;
            float th = 13.0f * s * 0.92f;
            float toggleX = mx + moduleW - tw - 8.0f * s;
            float toggleY = headerMid - th * 0.5f;
            this.drawToggleSwitch(toggleX, toggleY, tw, th, toggleP, ma);
            boolean binding = this.bindingModule == mod;
            String bindRaw = mod.getBind() != null ? mod.getBind().getDisplayName() : "";
            boolean hasBind = bindRaw != null && !bindRaw.isEmpty() && !bindRaw.equalsIgnoreCase("NONE");
            float bindReserve = tw + 16.0f * s;
            if (binding || hasBind) {
                String bind = binding ? "..." : bindRaw;
                float keySize = 8.0f * s;
                float boxH = 14.0f * s;
                float btw = Render2D.textWidth(FontType.INTER_SEMI, bind, keySize);
                float boxW = Math.max(boxH, btw + 8.0f * s);
                float bindX = toggleX - boxW - 6.0f * s;
                float bindY = headerMid - boxH * 0.5f;
                bindReserve = mx + moduleW - bindX + 8.0f * s;
                int keyBg = binding ? CsGui.withAlpha(this.accentColor, this.alpha(ma)) : ColorUtil.rgba(255, 255, 255, Math.round(12.0f * ma));
                Render2D.rect(bindX, bindY, boxW, boxH, 4.0f * s, keyBg);
                Render2D.outline(bindX, bindY, boxW, boxH, 4.0f * s, 0.9f, ColorUtil.rgba(255, 255, 255, Math.round((float)(binding ? 45 : 18) * ma)));
                Render2D.text(FontType.INTER_SEMI, bind, bindX + (boxW - btw) * 0.5f, bindY + (boxH - keySize) * 0.5f, keySize, ColorUtil.rgba(240, 242, 248, this.alpha(ma)));
            }
            float nameMaxW = Math.max(8.0f * s, moduleW - (nameX - mx) - bindReserve);
            this.drawClippedText(FontType.INTER_SEMI, mod.getName(), nameX, this.centerTextY(headerMid, nameSize), nameSize, nameColor, nameMaxW);
            if (h > baseModuleH + 2.0f && unfold > 0.02f) {
                Render2D.rect(mx + 8.0f * s, my + baseModuleH - 0.5f, moduleW - 8.0f * s * 2.0f, 0.8f, ColorUtil.rgba(255, 255, 255, Math.round(10.0f * ma * unfold)));
            }
            if (!this.hasRenderableSettings(mod) || !(unfold >= 0.999f)) continue;
            float settingsStartY = my + baseModuleH + headerToSettings;
            this.renderSettingComps(g, mod, mx, settingsStartY, moduleW, (int)smx, (int)smy, this.alpha(ma));
        }
        Render2D.popScissor(g);
        if (this.sbModules.visible) {
            int trackCol = ColorUtil.rgba(255, 255, 255, Math.round(10.0f * this.animProgress));
            int thumbCol = ColorUtil.rgba(255, 255, 255, Math.round(45.0f * this.animProgress));
            Render2D.rect(this.sbModules.trackX, this.sbModules.trackY, this.sbModules.trackW, this.sbModules.trackH, this.sbModules.trackW / 2.0f, trackCol);
            Render2D.rect(this.sbModules.trackX, this.sbModules.thumbY, this.sbModules.trackW, this.sbModules.thumbH, this.sbModules.trackW / 2.0f, thumbCol);
        }
    }

    private void renderScrollbar(ScrollbarGeometry sb, float tx, float ty, float tw, float th, float scroll, float maxScroll) {
        if (maxScroll <= 0.5f) {
            sb.clear();
            return;
        }
        float thumbH = Math.max(24.0f, th * (th / (th + maxScroll)));
        float travel = Math.max(1.0f, th - thumbH);
        float thumbY = ty + scroll / maxScroll * travel;
        sb.set(tx, ty, tw, th, thumbY, thumbH, th + maxScroll, th);
        int trackCol = ColorUtil.rgba(255, 255, 255, Math.round(10.0f * this.animProgress));
        int thumbCol = ColorUtil.rgba(255, 255, 255, Math.round(40.0f * this.animProgress));
        Render2D.rect(tx, ty, tw, th, tw / 2.0f, trackCol);
        Render2D.rect(tx, thumbY, tw, thumbH, tw / 2.0f, thumbCol);
    }

    private void renderThemesPanel(DrawContext g, float sx, float sy) {
        float[] area = this.contentArea(sx, sy);
        float slide = this.contentSlideOffset();
        float fade = this.contentAnimProgress();
        float contentX = area[0];
        float contentY = area[1] + slide;
        float contentW = area[2];
        float contentH = area[3];
        int mx = (int)this.fixedMouseX(this.mc.mouse.getX() * (double)this.mc.getWindow().getScaledWidth() / (double)this.mc.getWindow().getWidth());
        int my = (int)this.fixedMouseY(this.mc.mouse.getY() * (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight());
        this.themeSettings.render(g, contentX, contentY, contentW, contentH, this.animProgress * Math.max(0.2f, fade), this.uiScale(), mx, my);
    }

    private void renderConfigsPanel(DrawContext g, float sx, float sy) {
        float[] area = this.contentArea(sx, sy);
        float slide = this.contentSlideOffset();
        float fade = this.contentAnimProgress();
        float contentX = area[0];
        float contentY = area[1] + slide;
        float contentW = area[2];
        float contentH = area[3];
        int mx = (int)this.fixedMouseX(this.mc.mouse.getX() * (double)this.mc.getWindow().getScaledWidth() / (double)this.mc.getWindow().getWidth());
        int my = (int)this.fixedMouseY(this.mc.mouse.getY() * (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight());
        this.configPanel.render(contentX, contentY, contentW, contentH, this.animProgress * Math.max(0.2f, fade), this.uiScale(), this.accentColor, mx, my);
    }

    private void renderCosmeticsPanel(DrawContext g, float sx, float sy) {
        float[] area = this.contentArea(sx, sy);
        float slide = this.contentSlideOffset();
        float fade = this.contentAnimProgress();
        int mx = (int)this.fixedMouseX(this.mc.mouse.getX() * (double)this.mc.getWindow().getScaledWidth() / (double)this.mc.getWindow().getWidth());
        int my = (int)this.fixedMouseY(this.mc.mouse.getY() * (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight());
        this.cosmeticsPanel.render(g, area[0], area[1] + slide, area[2], area[3], this.animProgress * Math.max(0.2f, fade), this.uiScale(), this.accentColor, mx, my);
    }

    private void renderAutoBuyPanel(DrawContext g, float sx, float sy) {
        float[] area = this.contentArea(sx, sy);
        float slide = this.contentSlideOffset();
        float fade = this.contentAnimProgress();
        float contentX = area[0];
        float contentY = area[1] + slide;
        float contentW = area[2] + 4.0f + 5.0f;
        float contentH = area[3];
        int mx = (int)this.fixedMouseX(this.mc.mouse.getX() * (double)this.mc.getWindow().getScaledWidth() / (double)this.mc.getWindow().getWidth());
        int my = (int)this.fixedMouseY(this.mc.mouse.getY() * (double)this.mc.getWindow().getScaledHeight() / (double)this.mc.getWindow().getHeight());
        try {
            RenderItem.beginGuiFrame();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        this.autoBuyPanel.render(g, contentX, contentY, contentW, contentH, this.animProgress * Math.max(0.2f, fade), this.uiScale(), this.accentColor, mx, my);
    }

    private void saveNewConfig() {
        this.configPanel.savePreset();
    }

    private float getMarqueeOffset(float overflow) {
        long elapsed = System.currentTimeMillis() - 0L;
        long pause = 3000L;
        float speed = 28.0f;
        float gap = 24.0f;
        if (elapsed < pause) {
            return 0.0f;
        }
        float scrollTime = (float)(elapsed - pause) / 1000.0f;
        float totalScroll = overflow + gap;
        float offset = scrollTime * speed;
        return offset % totalScroll;
    }

    public boolean keyPressed(KeyInput event) {
        int key = event.comp_4795();
        int scan = event.comp_4796();
        int mods = event.comp_4797();
        if (this.bindingModule != null) {
            if (key == 256 || key == 261 || key == 259) {
                this.bindingModule.setBind(KeyBind.NONE);
            } else {
                this.bindingModule.setBind(KeyBind.keyboard(key));
            }
            this.bindingModule = null;
            return true;
        }
        CsSettingComponent<?> csSettingComponent = CsSettingComponent.listeningBindComp;
        if (csSettingComponent instanceof CsBindSetting) {
            CsBindSetting bindSetting = (CsBindSetting)csSettingComponent;
            if (key == 256 || key == 261 || key == 259) {
                bindSetting.applyBind(KeyBind.NONE);
            } else {
                bindSetting.applyBind(KeyBind.keyboard(key));
            }
            return true;
        }
        if (key == 256) {
            if (this.searchOpen) {
                this.closeSearch();
                return true;
            }
            if (this.configNameInput.isFocused()) {
                this.configNameInput.setFocused(false);
                return true;
            }
            if (this.autoBuyPanel.isSearchFocused()) {
                this.autoBuyPanel.keyPressed(256, 0, 0);
                return true;
            }
            this.mc.setScreen(null);
            return true;
        }
        if (this.searchOpen && this.searchInput.isFocused()) {
            return this.searchInput.keyPressed(key, scan, mods);
        }
        if (this.configNameInput.isFocused()) {
            if (key == 257) {
                this.saveNewConfig();
                return true;
            }
            return this.configNameInput.keyPressed(key, scan, mods);
        }
        if (this.selectedCategory == AUTOBUY_CAT_INDEX && this.autoBuyPanel.keyPressed(key, scan, mods)) {
            return true;
        }
        if (CsColorPicker.get().isOpen()) {
            CsColorPicker.get().keyPressed(key, scan, mods);
            return true;
        }
        if (CsStringSetting.editing != null && CsStringSetting.editing.keyPressed(key, scan, mods)) {
            return true;
        }
        return super.keyPressed(event);
    }

    public boolean charTyped(CharInput event) {
        char code = (char)event.comp_4793();
        if (this.searchOpen && this.searchInput.isFocused()) {
            return this.searchInput.charTyped(code, 0);
        }
        if (this.configNameInput.isFocused()) {
            return this.configNameInput.charTyped(code, 0);
        }
        if (this.selectedCategory == AUTOBUY_CAT_INDEX && this.autoBuyPanel.charTyped(code, 0)) {
            return true;
        }
        if (CsColorPicker.get().isOpen()) {
            CsColorPicker.get().charTyped(code, 0);
            return true;
        }
        if (CsStringSetting.editing != null && CsStringSetting.editing.charTyped(code, 0)) {
            return true;
        }
        return super.charTyped(event);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        double mx = this.fixedMouseX(event.comp_4798());
        double my = this.fixedMouseY(event.comp_4799());
        int btn = event.button();
        boolean wasSearchOpen = this.searchOpen;
        if (this.bindingModule != null) {
            if (btn == 0) {
                this.bindingModule = null;
            } else {
                this.bindingModule.setBind(KeyBind.mouse(btn));
                this.bindingModule = null;
            }
            return true;
        }
        CsSettingComponent<?> csSettingComponent = CsSettingComponent.listeningBindComp;
        if (csSettingComponent instanceof CsBindSetting) {
            CsBindSetting bindSetting = (CsBindSetting)csSettingComponent;
            bindSetting.mouseClicked(mx, my, btn, 0.0f, 0.0f);
            return true;
        }
        if (CsColorPicker.get().isOpen() && CsColorPicker.get().mouseClicked(mx, my, btn)) {
            return true;
        }
        if (this.handleSearchClicked(mx, my, btn)) {
            return true;
        }
        float sx = this.panelX();
        float sy = this.panelY();
        if (btn == 0 && (this.sbModules.hitThumb(mx, my) || this.sbModules.hitTrack(mx, my))) {
            this.draggingScrollbar = 1;
            this.sbDragTrackY = this.sbModules.trackY;
            this.sbDragTrackH = this.sbModules.trackH;
            this.sbDragThumbH = this.sbModules.thumbH;
            this.sbDragOffset = (float)(my - (double)this.sbModules.thumbY);
            if (this.sbModules.hitTrack(mx, my) && !this.sbModules.hitThumb(mx, my)) {
                float rel = ((float)my - this.sbModules.trackY - this.sbModules.thumbH / 2.0f) / Math.max(1.0f, this.sbModules.trackH - this.sbModules.thumbH);
                float maxScroll = Math.max(0.0f, this.sbModules.totalContentH - this.sbModules.viewportH);
                this.moduleTargetScroll = this.moduleScroll = Math.max(0.0f, Math.min(maxScroll, rel * maxScroll));
                this.sbDragOffset = this.sbModules.thumbH / 2.0f;
            }
            return true;
        }
        if (btn == 0) {
            for (int i = 0; i < this.catHitBoxes.size(); ++i) {
                float[] b = this.catHitBoxes.get(i);
                if (!(mx >= (double)b[0]) || !(mx <= (double)(b[0] + b[2])) || !(my >= (double)b[1]) || !(my <= (double)(b[1] + b[3]))) continue;
                if (this.selectedCategory != i) {
                    int prev = this.selectedCategory;
                    this.selectedCategory = i;
                    this.fromRectY = this.toRectY;
                    if (i < this.catRectPositions.size()) {
                        this.toRectY = this.catRectPositions.get(i).floatValue();
                    }
                    this.rectSlideAnim.show();
                    this.onCategoryChanged(prev, i);
                    for (int j = 0; j < this.catColorAnims.size(); ++j) {
                        if (j == i) {
                            this.catColorAnims.get(j).show();
                            continue;
                        }
                        this.catColorAnims.get(j).hide();
                    }
                }
                return true;
            }
        }
        if (!(this.selectedCategory != THEMES_CAT_INDEX || wasSearchOpen || this.searchOpen && !this.searchInput.getText().isEmpty())) {
            this.themeSettings.mouseClicked(mx, my, btn);
            return true;
        }
        if (!(this.selectedCategory != CONFIG_CAT_INDEX || wasSearchOpen || this.searchOpen && !this.searchInput.getText().isEmpty())) {
            this.configPanel.mouseClicked(mx, my, btn);
            return true;
        }
        if (!(this.selectedCategory != COSMETICS_CAT_INDEX || wasSearchOpen || this.searchOpen && !this.searchInput.getText().isEmpty())) {
            this.cosmeticsPanel.mouseClicked(mx, my, btn);
            return true;
        }
        if (!(this.selectedCategory != AUTOBUY_CAT_INDEX || wasSearchOpen || this.searchOpen && !this.searchInput.getText().isEmpty())) {
            this.autoBuyPanel.mouseClicked(mx, my, btn);
            return true;
        }
        this.handleModulesClick(mx, my, btn, sx, sy);
        return super.mouseClicked(event, doubled);
    }

    private void handleModulesClick(double mx, double my, int btn, float sx, float sy) {
        if (this.searchOpen) {
            return;
        }
        float s = this.uiScale();
        CsSettingComponent.setLayoutScale(s);
        float[] area = this.contentArea(sx, sy);
        float contentX = area[0];
        float contentY = area[1] + this.contentSlideOffset();
        float contentW = area[2];
        float contentH = area[3];
        float moduleGap = 5.0f * s;
        float moduleW = (contentW - moduleGap * 2.0f) / 3.0f;
        float baseModuleH = 28.0f * s;
        float moduleGapY = 5.0f * s;
        float headerToSettings = 1.0f * s;
        List<Module> mods = this.getModulesToRender();
        if (mods.isEmpty()) {
            return;
        }
        float viewY = area[1];
        if (mx < (double)contentX || mx > (double)(contentX + contentW) || my < (double)viewY || my > (double)(viewY + contentH)) {
            return;
        }
        float[] colYs = new float[3];
        Arrays.fill(colYs, contentY - this.moduleScroll);
        for (int i = 0; i < mods.size(); ++i) {
            float settingsStartY;
            boolean isBinding;
            boolean inCard;
            Module mod = mods.get(i);
            int col = CsGui.pickColumn(colYs);
            float sh = this.getSettingsHeight(mod, moduleW);
            float h = sh > 0.0f ? baseModuleH + headerToSettings + sh : baseModuleH;
            float modX = contentX + (float)col * (moduleW + moduleGap);
            float modY = colYs[col];
            int n = col;
            colYs[n] = colYs[n] + (h + moduleGapY);
            boolean bl = inCard = mx >= (double)modX && mx <= (double)(modX + moduleW) && my >= (double)modY && my <= (double)(modY + h);
            if (!inCard) continue;
            float headerMid = modY + baseModuleH * 0.5f;
            float tw = 22.0f * s * 0.92f;
            float th = 13.0f * s * 0.92f;
            float toggleX = modX + moduleW - tw - 8.0f * s;
            float toggleY = headerMid - th * 0.5f;
            if (btn == 0 && mx >= (double)(toggleX - 2.0f) && mx <= (double)(toggleX + tw + 2.0f) && my >= (double)(toggleY - 2.0f) && my <= (double)(toggleY + th + 2.0f)) {
                mod.toggle();
                return;
            }
            String bind = mod.getBind() != null ? mod.getBind().getDisplayName() : "";
            boolean hasBind = bind != null && !bind.isEmpty() && !bind.equalsIgnoreCase("NONE");
            boolean bl2 = isBinding = this.bindingModule == mod;
            if (hasBind || isBinding) {
                String shown = isBinding ? "..." : bind;
                float keySize = 8.0f * s;
                float boxH = 14.0f * s;
                float btw = Render2D.textWidth(FontType.INTER_SEMI, shown, keySize);
                float boxW = Math.max(boxH, btw + 8.0f * s);
                float bindX = toggleX - boxW - 6.0f * s;
                float bindY = headerMid - boxH * 0.5f;
                if (mx >= (double)bindX && mx <= (double)(bindX + boxW) && my >= (double)bindY && my <= (double)(bindY + boxH)) {
                    if (btn == 0 || btn == 2) {
                        this.bindingModule = mod;
                    } else if (btn == 1) {
                        mod.setBind(KeyBind.NONE);
                    }
                    return;
                }
            }
            if (btn != 2 && this.hasRenderableSettings(mod) && my >= (double)(settingsStartY = modY + baseModuleH + headerToSettings) && this.handleSettingClicked(mod, mx, my, btn, modX, settingsStartY, moduleW)) {
                return;
            }
            if (!(my >= (double)modY) || !(my <= (double)(modY + baseModuleH))) continue;
            if (btn == 0) {
                mod.toggle();
            } else if (btn == 2) {
                this.bindingModule = mod;
                CsSettingComponent.listeningBindComp = null;
            } else if (btn == 1) {
                mod.setBind(KeyBind.NONE);
            }
            return;
        }
    }

    public boolean mouseReleased(Click event) {
        this.draggingScrollbar = 0;
        this.themeSettings.mouseReleased();
        CsColorPicker.get().mouseReleased(this.fixedMouseX(event.comp_4798()), this.fixedMouseY(event.comp_4799()), event.button());
        if (this.selectedCategory == AUTOBUY_CAT_INDEX) {
            this.autoBuyPanel.mouseReleased(this.fixedMouseX(event.comp_4798()), this.fixedMouseY(event.comp_4799()), event.button());
        }
        return super.mouseReleased(event);
    }

    public boolean mouseDragged(Click event, double deltaX, double deltaY) {
        if (this.selectedCategory == AUTOBUY_CAT_INDEX && this.autoBuyPanel.mouseDragged(this.fixedMouseX(event.comp_4798()), this.fixedMouseY(event.comp_4799()))) {
            return true;
        }
        return super.mouseDragged(event, deltaX, deltaY);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horiz, double vert) {
        if (CsColorPicker.get().isOpen()) {
            return true;
        }
        float mx = this.fixedMouseX(mouseX);
        float my = this.fixedMouseY(mouseY);
        float sx = this.panelX();
        float sy = this.panelY();
        float[] area = this.contentArea(sx, sy);
        float scrollAreaX = area[4];
        float scrollAreaY = area[5];
        float scrollAreaW = area[6];
        float scrollAreaH = area[7];
        if (mx < scrollAreaX || mx > scrollAreaX + scrollAreaW || my < scrollAreaY || my > scrollAreaY + scrollAreaH) {
            return false;
        }
        float step = 42.0f;
        if (this.selectedCategory == THEMES_CAT_INDEX && this.searchInput.getText().isEmpty()) {
            return this.themeSettings.mouseScrolled(vert);
        }
        if (this.selectedCategory == CONFIG_CAT_INDEX && this.searchInput.getText().isEmpty()) {
            return this.configPanel.mouseScrolled(vert);
        }
        if (this.selectedCategory == COSMETICS_CAT_INDEX && this.searchInput.getText().isEmpty()) {
            return this.cosmeticsPanel.mouseScrolled(vert);
        }
        if (this.selectedCategory == AUTOBUY_CAT_INDEX && this.searchInput.getText().isEmpty()) {
            return this.autoBuyPanel.mouseScrolled(this.fixedMouseX(mouseX), this.fixedMouseY(mouseY), vert);
        }
        this.cancelPendingModuleScroll();
        this.moduleTargetScroll = Math.max(0.0f, this.moduleTargetScroll - (float)vert * step);
        return true;
    }

    private void cancelPendingModuleScroll() {
        this.pendingModuleScroll = -1.0f;
        this.pendingModuleScrollFrames = 0;
    }

    public boolean shouldPause() {
        return false;
    }

    public void close() {
        this.persistUiState();
        super.close();
        ClickGuiOpenEffects.onGuiClosing();
        CsColorPicker.get().close();
        CsColorPicker.get().clearClamp();
        if (CsStringSetting.editing != null) {
            CsStringSetting.editing = null;
        }
        CsSettingComponent.suppressVisibilityAnim = false;
        CsSettingComponent.tickSuppressVisibility();
    }

    public void removed() {
        this.persistUiState();
        super.removed();
    }

    private static int withAlpha(int c, int a) {
        return ColorUtil.withAlpha(c, a);
    }

    private static class ScrollbarGeometry {
        float trackX;
        float trackY;
        float trackW;
        float trackH;
        float thumbY;
        float thumbH;
        float totalContentH;
        float viewportH;
        boolean visible;

        private ScrollbarGeometry() {
        }

        void clear() {
            this.visible = false;
        }

        void set(float tx, float ty, float tw, float th, float thY, float thH, float total, float view) {
            this.trackX = tx;
            this.trackY = ty;
            this.trackW = tw;
            this.trackH = th;
            this.thumbY = thY;
            this.thumbH = thH;
            this.totalContentH = total;
            this.viewportH = view;
            this.visible = true;
        }

        boolean hitThumb(double mx, double my) {
            return this.visible && mx >= (double)(this.trackX - 8.0f) && mx <= (double)(this.trackX + this.trackW + 8.0f) && my >= (double)this.thumbY && my <= (double)(this.thumbY + this.thumbH);
        }

        boolean hitTrack(double mx, double my) {
            return this.visible && mx >= (double)(this.trackX - 8.0f) && mx <= (double)(this.trackX + this.trackW + 8.0f) && my >= (double)this.trackY && my <= (double)(this.trackY + this.trackH);
        }
    }

    private static final class SearchHit {
        final Module module;
        final Setting<?> setting;
        final boolean exact;
        final boolean startsWith;

        SearchHit(Module module, Setting<?> setting, boolean exact, boolean startsWith) {
            this.module = module;
            this.setting = setting;
            this.exact = exact;
            this.startsWith = startsWith;
        }

        boolean isSetting() {
            return this.setting != null;
        }
    }
}

