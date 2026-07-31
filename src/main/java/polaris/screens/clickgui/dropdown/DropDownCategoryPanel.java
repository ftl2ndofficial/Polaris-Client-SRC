package polaris.screens.clickgui.dropdown;

import java.awt.Color;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import polaris.IMinecraft;
import polaris.api.drag.impl.HudTheme;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.Setting;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ButtonSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.screens.clickgui.dropdown.DropDownScreen;
import polaris.screens.clickgui.dropdown.KeyDisplayHelper;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.blur.BuiltBlur;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.sounds.SoundManager;

public class DropDownCategoryPanel
implements IMinecraft {
    private static final float HEADER_HEIGHT = 18.0f;
    private static final float MODULE_HEIGHT = 14.0f;
    private static final float SETTING_PADDING = 5.0f;
    private static final float FONT_HEADER = 7.0f;
    private static final float FONT_MODULE = 6.0f;
    private static final float FONT_SETTING = 5.5f;
    private static final float FONT_SMALL = 5.0f;
    private static final float FONT_ICON = 6.0f;
    private static final int ACCENT_FALLBACK = new Color(123, 92, 250).getRGB();
    private static final int BG_PANEL = new Color(22, 22, 26, 235).getRGB();
    private static final int BG_HEADER = new Color(28, 28, 33, 250).getRGB();
    private static final int BG_ROW = new Color(30, 30, 35).getRGB();
    private static final int BG_SETTING = new Color(38, 38, 44).getRGB();
    private static final int OUTLINE = new Color(48, 48, 56, 180).getRGB();
    private static final int TEXT = new Color(225, 225, 230).getRGB();
    private static final int TEXT_DIM = new Color(140, 140, 150).getRGB();
    private static final int BG_PANEL_BLUR = new Color(10, 10, 12, 250).getRGB();
    private static final int BG_HEADER_BLUR = new Color(12, 12, 15, 255).getRGB();
    private final DropDownScreen screen;
    private final ModuleCategory category;
    private final int panelIndex;
    private final List<ModuleData> moduleComponents = new ArrayList<ModuleData>();
    private float x;
    private float y;
    private float animatedX;
    private float animatedY;
    private final float width;
    private final float height;
    private float modulesScroll;
    private float modulesScrollTarget;
    private float modulesMaxScroll;
    private float settingsScroll;
    private float settingsScrollTarget;
    private float settingsMaxScroll;
    private float swapAnim;
    private int panelMouseX;
    private int panelMouseY;
    private ModuleData lastSelected;
    private ModuleData selectedModule;
    private Module bindingModule;
    private BindSetting bindingSetting;
    private StringSetting focusedText;
    private NumberSetting draggingSlider;
    private ColorSetting expandedColor;
    private boolean draggingPalette;
    private boolean draggingHue;
    private boolean draggingAlpha;
    private final Map<String, Float> animMap = new HashMap<String, Float>();
    private float panelOpenAnim = 0.0f;
    private long lastRenderMs;
    private float currentDt = 0.016666668f;
    private String searchQuery = "";
    private ModuleData hoveredModule;
    private float hoveredX;
    private float hoveredY;
    private static final Map<ModuleCategory, String> PERSISTED_SELECTED_MODULE = new HashMap<ModuleCategory, String>();
    private static final Map<ModuleCategory, Float> PERSISTED_MODULES_SCROLL = new HashMap<ModuleCategory, Float>();
    private static final Map<ModuleCategory, Float> PERSISTED_SETTINGS_SCROLL = new HashMap<ModuleCategory, Float>();
    private static final Map<String, String> PERSISTED_EXPANDED_COLOR = new HashMap<String, String>();
    private long lastSliderSoundMs = 0L;

    private static int getAccent() {
        try {
            return HudTheme.current().accentColor;
        }
        catch (Throwable throwable) {
            return ACCENT_FALLBACK;
        }
    }

    private static float smooth(float current, float target, float speed, float dt) {
        float t = 1.0f - (float)Math.exp(-speed * dt);
        return current + (target - current) * t;
    }

    public DropDownCategoryPanel(DropDownScreen screen, ModuleCategory category, int panelIndex, float x, float y, float width, float height) {
        this.screen = screen;
        this.category = category;
        this.panelIndex = panelIndex;
        this.x = x;
        this.y = y;
        this.animatedX = x;
        this.animatedY = y;
        this.width = width;
        this.height = height;
        this.rebuildModules();
    }

    public ModuleCategory getCategory() {
        return this.category;
    }

    public void setSearchQuery(String query) {
        this.searchQuery = query == null ? "" : query.toLowerCase();
    }

    public ModuleData getHoveredModule() {
        return this.hoveredModule;
    }

    public float getHoveredX() {
        return this.hoveredX;
    }

    public float getHoveredY() {
        return this.hoveredY;
    }

    public String getHoveredDescription() {
        if (this.hoveredModule == null) {
            return null;
        }
        String desc = this.hoveredModule.module.getDescription();
        return desc == null || desc.isEmpty() ? null : desc;
    }

    public String getHoveredName() {
        return this.hoveredModule == null ? null : this.hoveredModule.module.getName();
    }

    private boolean moduleMatches(ModuleData data) {
        if (this.searchQuery.isEmpty()) {
            return true;
        }
        return data.module.getName().toLowerCase().contains(this.searchQuery);
    }

    public void updateLayout(float newX, float newY) {
        this.x = newX;
        this.y = newY;
    }

    public void resetForOpen() {
        String expandedKey;
        this.panelOpenAnim = 0.0f;
        this.lastRenderMs = 0L;
        this.animatedX = this.x;
        this.animatedY = this.y + 8.0f;
        String selectedName = PERSISTED_SELECTED_MODULE.get((Object)this.category);
        ModuleData restored = null;
        if (selectedName != null) {
            for (ModuleData md : this.moduleComponents) {
                if (!md.module.getName().equals(selectedName)) continue;
                restored = md;
                break;
            }
        }
        this.selectedModule = restored;
        this.lastSelected = restored;
        this.swapAnim = restored != null ? 1.0f : 0.0f;
        this.modulesScrollTarget = this.modulesScroll = PERSISTED_MODULES_SCROLL.getOrDefault((Object)this.category, Float.valueOf(0.0f)).floatValue();
        this.settingsScrollTarget = this.settingsScroll = PERSISTED_SETTINGS_SCROLL.getOrDefault((Object)this.category, Float.valueOf(0.0f)).floatValue();
        this.expandedColor = null;
        if (restored != null && (expandedKey = PERSISTED_EXPANDED_COLOR.get(this.persistKey(restored.module.getName()))) != null) {
            for (Setting<?> s : restored.module.getSettings()) {
                ColorSetting cs;
                if (!(s instanceof ColorSetting) || !(cs = (ColorSetting)s).getName().equals(expandedKey)) continue;
                this.expandedColor = cs;
                break;
            }
        }
        this.focusedText = null;
        this.bindingModule = null;
        this.bindingSetting = null;
    }

    private String persistKey(String moduleName) {
        return this.category.name() + "::" + moduleName;
    }

    public void persistState() {
        if (this.selectedModule != null) {
            PERSISTED_SELECTED_MODULE.put(this.category, this.selectedModule.module.getName());
        } else {
            PERSISTED_SELECTED_MODULE.remove((Object)this.category);
        }
        PERSISTED_MODULES_SCROLL.put(this.category, Float.valueOf(this.modulesScroll));
        PERSISTED_SETTINGS_SCROLL.put(this.category, Float.valueOf(this.settingsScroll));
        if (this.selectedModule != null) {
            String key = this.persistKey(this.selectedModule.module.getName());
            if (this.expandedColor != null) {
                PERSISTED_EXPANDED_COLOR.put(key, this.expandedColor.getName());
            } else {
                PERSISTED_EXPANDED_COLOR.remove(key);
            }
        }
    }

    private void rebuildModules() {
        this.moduleComponents.clear();
        ArrayList<Module> modules = new ArrayList<Module>(this.screen.getModulesForCategory(this.category));
        modules.sort(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER));
        for (Module module : modules) {
            this.moduleComponents.add(new ModuleData(module));
        }
    }

    public void render(DrawContext context, int mouseX, int mouseY, float delta, float alpha) {
        float swapEased;
        float dt;
        this.panelMouseX = mouseX;
        this.panelMouseY = mouseY;
        long now = System.currentTimeMillis();
        if (this.lastRenderMs == 0L) {
            dt = 0.016666668f;
            this.panelOpenAnim = 0.0f;
        } else {
            dt = (float)(now - this.lastRenderMs) / 1000.0f;
        }
        this.lastRenderMs = now;
        this.currentDt = dt = MathHelper.clamp((float)dt, (float)0.001f, (float)0.1f);
        float SLIDE_SPEED = 12.0f;
        float SCROLL_SPEED = 14.0f;
        float SWAP_SPEED = 11.0f;
        float OPEN_SPEED = 10.0f;
        this.panelOpenAnim = DropDownCategoryPanel.smooth(this.panelOpenAnim, 1.0f, 10.0f, dt);
        this.animatedX = DropDownCategoryPanel.smooth(this.animatedX, this.x, 12.0f, dt);
        this.animatedY = DropDownCategoryPanel.smooth(this.animatedY, this.y + (1.0f - alpha) * 8.0f, 12.0f, dt);
        this.modulesScroll = DropDownCategoryPanel.smooth(this.modulesScroll, this.modulesScrollTarget, 14.0f, dt);
        this.settingsScroll = DropDownCategoryPanel.smooth(this.settingsScroll, this.settingsScrollTarget, 14.0f, dt);
        this.swapAnim = DropDownCategoryPanel.smooth(this.swapAnim, this.selectedModule != null ? 1.0f : 0.0f, 11.0f, dt);
        float delay = Math.min(0.24f, (float)this.panelIndex * 0.045f);
        float reveal = MathHelper.clamp((float)((alpha - delay) / Math.max(0.001f, 1.0f - delay)), (float)0.0f, (float)1.0f);
        float openEase = 1.0f - (float)Math.pow(1.0f - reveal, 3.0);
        float appear = MathHelper.clamp((float)(openEase * this.panelOpenAnim), (float)0.0f, (float)1.0f);
        float slideY = (1.0f - appear) * 12.0f;
        float rx = this.animatedX;
        float ry = this.animatedY + slideY;
        int aA = (int)(255.0f * appear);
        Render2D.blur(rx, ry, this.width, this.height, 6.0f, 16.0f, 1.0f, DropDownCategoryPanel.applyAlpha(BG_PANEL_BLUR, appear));
        Render2D.outline(rx, ry, this.width, this.height, 6.0f, 0.5f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear));
        Render2D.blur(new BuiltBlur(rx, ry, this.width, 18.0f, 6.0f, 6.0f, 0.0f, 0.0f, 1.0f, 16.0f, DropDownCategoryPanel.applyAlpha(BG_HEADER_BLUR, appear)));
        Render2D.text(FontType.SEMIBOLD, this.screen.getCategoryLabel(this.category), rx + 7.0f, ry + 6.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        String icon = this.screen.getCategoryIcon(this.category);
        float iconW = Render2D.textWidth(FontType.MAINMENUSCREEN, icon, 6.0f);
        Render2D.text(FontType.MAINMENUSCREEN, icon, rx + this.width - iconW - 7.0f, ry + 6.0f, 6.0f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), appear));
        Render2D.rect(rx + 1.0f, ry + 18.0f, this.width - 2.0f, 0.5f, 0.0f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear));
        if (this.selectedModule != null) {
            this.lastSelected = this.selectedModule;
        }
        if (this.swapAnim < 0.5f) {
            swapEased = 4.0f * this.swapAnim * this.swapAnim * this.swapAnim;
        } else {
            float f = 2.0f * this.swapAnim - 2.0f;
            swapEased = 1.0f + f * f * f / 2.0f;
        }
        float contentY = ry + 18.0f + 2.0f;
        float contentH = this.height - 18.0f - 4.0f;
        Render2D.pushScissor(context, rx + 1.0f, contentY, this.width - 2.0f, contentH);
        if (this.swapAnim < 0.99f) {
            this.renderModulesPage(context, rx + this.width * swapEased, ry, mouseX, mouseY, appear);
        }
        if (this.swapAnim > 0.01f && this.lastSelected != null) {
            this.renderSettingsPage(context, rx + this.width * (1.0f - swapEased), ry, this.lastSelected, appear);
        }
        Render2D.popScissor(context);
        if (this.draggingSlider != null) {
            this.updateSlider(mouseX, this.draggingSlider);
        }
        if (this.expandedColor != null) {
            this.updateColorDrag(mouseX, mouseY);
        }
    }

    private void renderModulesPage(DrawContext context, float pageX, float pageY, int mouseX, int mouseY, float appear) {
        float contentY = pageY + 18.0f + 2.0f;
        float contentH = this.height - 18.0f - 4.0f;
        this.hoveredModule = null;
        float rowY = contentY + this.modulesScroll;
        float total = 0.0f;
        for (ModuleData data : this.moduleComponents) {
            float visTarget = this.moduleMatches(data) ? 1.0f : 0.0f;
            data.filterAnim = DropDownCategoryPanel.smooth(data.filterAnim, visTarget, 14.0f, this.currentDt);
            float effectiveH = 14.0f * data.filterAnim;
            if (data.filterAnim > 0.01f && rowY + effectiveH >= contentY && rowY <= contentY + contentH) {
                this.renderModuleRow(data, pageX, rowY, mouseX, mouseY, appear * data.filterAnim);
            }
            rowY += effectiveH;
            total += effectiveH;
        }
        this.modulesMaxScroll = Math.max(0.0f, total - contentH);
    }

    private void renderModuleRow(ModuleData data, float pageX, float rowY, int mouseX, int mouseY, float appear) {
        Module module = data.module;
        boolean hovered = DropDownCategoryPanel.isHover(mouseX, mouseY, pageX, rowY, this.width, 14.0f);
        if (hovered && data.filterAnim > 0.5f) {
            this.hoveredModule = data;
            this.hoveredX = pageX + this.width;
            this.hoveredY = rowY;
        }
        data.hoverAnim = DropDownCategoryPanel.smooth(data.hoverAnim, hovered ? 1.0f : 0.0f, 14.0f, this.currentDt);
        data.enableAnim = DropDownCategoryPanel.smooth(data.enableAnim, module.isEnabled() ? 1.0f : 0.0f, 14.0f, this.currentDt);
        if (data.hoverAnim > 0.01f) {
            Render2D.rect(pageX + 3.0f, rowY + 1.0f, this.width - 6.0f, 12.0f, 3.0f, DropDownCategoryPanel.applyAlpha(BG_ROW, data.hoverAnim * 0.6f * appear));
        }
        if (data.enableAnim > 0.01f) {
            Render2D.rect(pageX + 3.0f, rowY + 3.0f, 1.5f, 8.0f, 1.0f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), data.enableAnim * appear));
        }
        String text = module.getName();
        int textColor = DropDownCategoryPanel.blendColor(TEXT_DIM, TEXT, data.enableAnim);
        Render2D.text(FontType.SEMIBOLD, text, pageX + 8.0f, rowY + 4.0f, 6.0f, DropDownCategoryPanel.applyAlpha(textColor, appear));
        float rightX = pageX + this.width - 6.0f;
        if (!module.getSettings().isEmpty()) {
            Render2D.text(FontType.SEMIBOLD, "...", rightX - 5.0f, rowY + 1.0f, 6.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, 0.6f * appear));
            rightX -= 9.0f;
        }
        if (this.bindingModule == module) {
            String display = "[...]";
            float bindW = Render2D.textWidth(FontType.SEMIBOLD, display, 5.0f);
            Render2D.text(FontType.SEMIBOLD, display, rightX - bindW, rowY + 4.5f, 5.0f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), appear));
        } else if (module.getBind() != null && module.getBind().isBound()) {
            String bindText = "[" + KeyDisplayHelper.getShortKeyName(module.getBind()) + "]";
            float bindW = Render2D.textWidth(FontType.SEMIBOLD, bindText, 5.0f);
            Render2D.text(FontType.SEMIBOLD, bindText, rightX - bindW, rowY + 4.5f, 5.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        }
    }

    private void renderSettingsPage(DrawContext context, float pageX, float pageY, ModuleData data, float appear) {
        float sy;
        float topY = pageY + 18.0f + 2.0f;
        Render2D.text(FontType.GUI_ICONS, "M", pageX + 5.0f, topY + 1.0f, 8.0f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        Render2D.text(FontType.SEMIBOLD, data.module.getName(), pageX + 16.0f, topY + 3.0f, 6.0f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        Render2D.rect(pageX + 1.0f, topY + 12.0f, this.width - 2.0f, 0.5f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear));
        float contentY = topY + 14.0f;
        float contentH = this.height - (contentY - pageY) - 2.0f;
        float startY = sy = contentY + this.settingsScroll;
        for (Setting<?> setting : data.module.getSettings()) {
            if (!setting.isVisible()) continue;
            sy = this.renderSetting(setting, pageX + 4.0f, sy, this.width - 8.0f, appear);
        }
        this.settingsMaxScroll = Math.max(0.0f, sy - startY - contentH + 4.0f);
    }

    private float renderSetting(Setting<?> setting, float sx, float sy, float sw, float appear) {
        if (setting instanceof BooleanSetting) {
            BooleanSetting b = (BooleanSetting)setting;
            return this.renderBoolean(b, sx, sy, sw, appear);
        }
        if (setting instanceof NumberSetting) {
            NumberSetting s = (NumberSetting)setting;
            return this.renderSlider(s, sx, sy, sw, appear);
        }
        if (setting instanceof ModeSetting) {
            ModeSetting s = (ModeSetting)setting;
            return this.renderSelect(s.getName(), (String)s.getValue(), s.getModes(), s, null, sx, sy, sw, appear);
        }
        if (setting instanceof MultiModeSetting) {
            MultiModeSetting m = (MultiModeSetting)setting;
            return this.renderMultiSelect(m, sx, sy, sw, appear);
        }
        if (setting instanceof BindSetting) {
            BindSetting b = (BindSetting)setting;
            return this.renderBind(b, sx, sy, sw, appear);
        }
        if (setting instanceof StringSetting) {
            StringSetting t = (StringSetting)setting;
            return this.renderText(t, sx, sy, sw, appear);
        }
        if (setting instanceof ColorSetting) {
            ColorSetting c = (ColorSetting)setting;
            return this.renderColor(c, sx, sy, sw, appear);
        }
        if (setting instanceof ButtonSetting) {
            ButtonSetting b = (ButtonSetting)setting;
            return this.renderButton(b, sx, sy, sw, appear);
        }
        return sy + 12.0f;
    }

    private float renderBoolean(BooleanSetting setting, float sx, float sy, float sw, float appear) {
        Render2D.text(FontType.GUI_ICONS, "T", sx + 2.0f, sy + 2.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        Render2D.text(FontType.SEMIBOLD, setting.getName(), sx + 11.0f, sy + 3.0f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        String key = "bool:" + setting.getName();
        float anim = this.animate(key, (Boolean)setting.getValue() != false ? 1.0f : 0.0f);
        float toggleW = 14.0f;
        float toggleH = 7.0f;
        float toggleX = sx + sw - toggleW - 3.0f;
        float toggleY = sy + 2.5f;
        int bg = (Boolean)setting.getValue() != false ? DropDownCategoryPanel.blendColor(BG_SETTING, DropDownCategoryPanel.getAccent(), anim) : DropDownCategoryPanel.applyAlpha(BG_SETTING, 0.7f);
        Render2D.rect(toggleX, toggleY, toggleW, toggleH, toggleH / 2.0f, DropDownCategoryPanel.applyAlpha(bg, appear));
        float knob = toggleH - 2.0f;
        float knobX = toggleX + 1.0f + (toggleW - knob - 2.0f) * anim;
        Render2D.rect(knobX, toggleY + 1.0f, knob, knob, knob / 2.0f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        return sy + 13.0f;
    }

    private float renderSlider(NumberSetting setting, float sx, float sy, float sw, float appear) {
        Render2D.text(FontType.GUI_ICONS, "H", sx + 2.0f, sy + 2.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        Render2D.text(FontType.SEMIBOLD, setting.getName(), sx + 11.0f, sy + 3.0f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        String value = this.formatSliderValue(setting);
        float vw = Render2D.textWidth(FontType.SEMIBOLD, value, 5.0f);
        Render2D.text(FontType.SEMIBOLD, value, sx + sw - vw - 3.0f, sy + 3.0f, 5.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        float barX = sx + 3.0f;
        float barY = sy + 10.0f;
        float barW = sw - 6.0f;
        float barH = 2.5f;
        double range = setting.getMax() - setting.getMin();
        float pct = MathHelper.clamp((float)((float)(((Double)setting.getValue() - setting.getMin()) / Math.max(1.0E-4, range))), (float)0.0f, (float)1.0f);
        Render2D.rect(barX, barY, barW, barH, 1.25f, DropDownCategoryPanel.applyAlpha(BG_SETTING, appear));
        Render2D.rect(barX, barY, barW * pct, barH, 1.25f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), appear));
        float knobS = 5.0f;
        float knobX = barX + barW * pct - knobS / 2.0f;
        float knobY = barY + barH / 2.0f - knobS / 2.0f;
        Render2D.rect(knobX, knobY, knobS, knobS, knobS / 2.0f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        return sy + 16.0f;
    }

    private float renderSelect(String name, String selected, List<String> values, ModeSetting selectRef, BindSetting radioRef, float sx, float sy, float sw, float appear) {
        Render2D.text(FontType.GUI_ICONS, "J", sx + 2.0f, sy + 2.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        Render2D.text(FontType.SEMIBOLD, name, sx + 11.0f, sy + 3.0f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        float panelY = sy + 11.0f;
        float panelH = (float)values.size() * 8.0f + 4.0f;
        Render2D.rect(sx + 3.0f, panelY, sw - 6.0f, panelH, 3.0f, DropDownCategoryPanel.applyAlpha(BG_SETTING, appear * 0.8f));
        float oy = panelY + 2.0f;
        for (String value : values) {
            boolean active = value.equals(selected);
            String key = "sel:" + name + ":" + value;
            float a = this.animate(key, active ? 1.0f : 0.0f);
            int color = DropDownCategoryPanel.blendColor(TEXT_DIM, TEXT, a);
            if (a > 0.01f) {
                Render2D.rect(sx + 4.0f, oy, 1.0f, 7.0f, 0.5f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), a * appear));
            }
            Render2D.text(FontType.SEMIBOLD, value, sx + 7.0f, oy + 1.5f, 5.0f, DropDownCategoryPanel.applyAlpha(color, appear));
            if (a > 0.5f) {
                Render2D.text(FontType.GUI_ICONS, "o", sx + sw - 14.0f, oy - 1.0f, 9.0f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), a * appear));
            }
            oy += 8.0f;
        }
        return sy + 12.0f + panelH + 2.0f;
    }

    private float renderMultiSelect(MultiModeSetting setting, float sx, float sy, float sw, float appear) {
        Render2D.text(FontType.GUI_ICONS, "I", sx + 2.0f, sy + 2.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        String label = setting.getName() + " (" + setting.selectedCount() + "/" + setting.getModes().size() + ")";
        Render2D.text(FontType.SEMIBOLD, label, sx + 11.0f, sy + 3.0f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        float panelY = sy + 11.0f;
        float panelH = (float)setting.getModes().size() * 8.0f + 4.0f;
        Render2D.rect(sx + 3.0f, panelY, sw - 6.0f, panelH, 3.0f, DropDownCategoryPanel.applyAlpha(BG_SETTING, appear * 0.8f));
        float oy = panelY + 2.0f;
        for (String value : setting.getModes()) {
            boolean active = setting.isSelected(value);
            String key = "ms:" + setting.getName() + ":" + value;
            float a = this.animate(key, active ? 1.0f : 0.0f);
            int color = DropDownCategoryPanel.blendColor(TEXT_DIM, TEXT, a);
            if (a > 0.01f) {
                Render2D.rect(sx + 4.0f, oy, 1.0f, 7.0f, 0.5f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), a * appear));
            }
            Render2D.text(FontType.SEMIBOLD, value, sx + 7.0f, oy + 1.5f, 5.0f, DropDownCategoryPanel.applyAlpha(color, appear));
            if (a > 0.5f) {
                Render2D.text(FontType.GUI_ICONS, "o", sx + sw - 14.0f, oy - 1.0f, 9.0f, DropDownCategoryPanel.applyAlpha(DropDownCategoryPanel.getAccent(), a * appear));
            }
            oy += 8.0f;
        }
        return sy + 12.0f + panelH + 2.0f;
    }

    private float renderBind(BindSetting setting, float sx, float sy, float sw, float appear) {
        Render2D.text(FontType.GUI_ICONS, "L", sx + 2.0f, sy + 2.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        Render2D.text(FontType.SEMIBOLD, setting.getName(), sx + 11.0f, sy + 3.0f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        String key = this.bindingSetting == setting ? "..." : KeyDisplayHelper.getShortKeyName((KeyBind)setting.getValue());
        String display = "[" + key + "]";
        float kw = Render2D.textWidth(FontType.SEMIBOLD, display, 5.0f);
        Render2D.rect(sx + sw - kw - 8.0f, sy + 2.5f, kw + 5.0f, 7.0f, 2.0f, DropDownCategoryPanel.applyAlpha(BG_SETTING, appear));
        Render2D.text(FontType.SEMIBOLD, display, sx + sw - kw - 5.5f, sy + 4.0f, 5.0f, DropDownCategoryPanel.applyAlpha(this.bindingSetting == setting ? DropDownCategoryPanel.getAccent() : TEXT, appear));
        return sy + 12.0f;
    }

    private float renderText(StringSetting setting, float sx, float sy, float sw, float appear) {
        Object value;
        Render2D.text(FontType.GUI_ICONS, "S", sx + 2.0f, sy + 2.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        Render2D.text(FontType.SEMIBOLD, setting.getName(), sx + 11.0f, sy + 3.0f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        Render2D.rect(sx + 3.0f, sy + 9.0f, sw - 6.0f, 8.0f, 2.0f, DropDownCategoryPanel.applyAlpha(BG_SETTING, appear));
        Object object = value = setting.getValue() == null ? "" : (String)setting.getValue();
        if (this.focusedText == setting && System.currentTimeMillis() % 1000L < 500L) {
            value = (String)value + "|";
        }
        String shown = ((String)value).isEmpty() ? "Type..." : value;
        int color = ((String)value).isEmpty() ? TEXT_DIM : TEXT;
        Render2D.text(FontType.SEMIBOLD, shown, sx + 5.0f, sy + 11.0f, 5.0f, DropDownCategoryPanel.applyAlpha(color, appear));
        return sy + 19.0f;
    }

    private float renderColor(ColorSetting setting, float sx, float sy, float sw, float appear) {
        Render2D.text(FontType.GUI_ICONS, "R", sx + 2.0f, sy + 2.0f, 7.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        Render2D.text(FontType.SEMIBOLD, setting.getName(), sx + 11.0f, sy + 3.0f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        float pw = 9.0f;
        float ph = 9.0f;
        float px = sx + sw - pw - 3.0f;
        float py = sy + 1.5f;
        boolean previewHover = DropDownCategoryPanel.isHover(this.panelMouseX, this.panelMouseY, px, py, pw, ph);
        String previewKey = "colorpreview:" + setting.getName();
        float prevAnim = this.animate(previewKey, previewHover ? 1.0f : 0.0f);
        Render2D.rect(px - 0.5f, py - 0.5f, pw + 1.0f, ph + 1.0f, pw / 2.0f, DropDownCategoryPanel.applyAlpha(-8553091, appear));
        Render2D.rect(px, py, pw, ph, pw / 2.0f, DropDownCategoryPanel.applyAlpha(setting.getValue().getRGB(), appear));
        float baseH = 12.0f;
        if (this.expandedColor != setting) {
            return sy + baseH;
        }
        float pkX = sx + 1.0f;
        float pkY = sy + baseH + 1.0f;
        float pkW = sw - 2.0f;
        float spacing = 3.0f;
        float sliderW = 6.0f;
        float palH = 60.0f;
        float slidersW = sliderW * 2.0f + spacing;
        float palW = pkW - slidersW - spacing * 3.0f;
        float pickerH = palH + spacing * 2.0f + 14.0f + 12.0f;
        Render2D.rect(pkX, pkY, pkW, pickerH, 4.0f, DropDownCategoryPanel.applyAlpha(BG_SETTING, appear));
        Render2D.outline(pkX, pkY, pkW, pickerH, 4.0f, 0.5f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear));
        float contentX = pkX + spacing;
        float contentY = pkY + spacing;
        this.renderHueSlider(contentX, contentY, sliderW, palH, appear);
        this.renderHueHandle(contentX, contentY, sliderW, palH, this.getHue(setting), appear);
        float alphaX = contentX + sliderW + spacing;
        this.renderAlphaSlider(alphaX, contentY, sliderW, palH, setting, appear);
        this.renderAlphaHandle(alphaX, contentY, sliderW, palH, (float)setting.getValue().getAlpha() / 255.0f, appear);
        float palX = alphaX + sliderW + spacing;
        this.renderColorPalette(palX, contentY, palW, palH, this.getHue(setting), appear);
        this.renderPaletteHandle(palX, contentY, palW, palH, this.getSaturation(setting), this.getBrightness(setting), appear);
        float hexY = contentY + palH + spacing;
        Render2D.rect(contentX, hexY, pkW - spacing * 2.0f, 12.0f, 2.5f, DropDownCategoryPanel.applyAlpha(-15066593, appear));
        Render2D.text(FontType.GUI_ICONS, "V", contentX + 2.0f, hexY + 1.5f, 9.0f, DropDownCategoryPanel.applyAlpha(TEXT_DIM, appear));
        int color = setting.getValue().getRGB();
        String hex = String.format("#%02X%02X%02X%02X", color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, color >> 24 & 0xFF);
        Render2D.text(FontType.SEMIBOLD, hex, contentX + 12.0f, hexY + 3.5f, 5.0f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        float miniSize = 8.0f;
        float miniX = contentX + (pkW - spacing * 2.0f) - miniSize - 3.0f;
        float miniY = hexY + (12.0f - miniSize) / 2.0f;
        Render2D.rect(miniX - 0.5f, miniY - 0.5f, miniSize + 1.0f, miniSize + 1.0f, miniSize / 2.0f, DropDownCategoryPanel.applyAlpha(-7829368, appear));
        Render2D.rect(miniX, miniY, miniSize, miniSize, miniSize / 2.0f, DropDownCategoryPanel.applyAlpha(setting.getValue().getRGB(), appear));
        float syncY = hexY + 12.0f + 1.0f;
        float boxSize = 8.0f;
        boolean syncOn = setting.isSyncTheme();
        Render2D.rect(contentX, syncY, boxSize, boxSize, 2.0f, DropDownCategoryPanel.applyAlpha(syncOn ? DropDownCategoryPanel.getAccent() : -15066593, appear));
        Render2D.outline(contentX, syncY, boxSize, boxSize, 2.0f, 0.5f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear));
        if (syncOn) {
            Render2D.text(FontType.GUI_ICONS, "o", contentX + 0.5f, syncY - 1.5f, 9.0f, DropDownCategoryPanel.applyAlpha(-1, appear));
        }
        Render2D.text(FontType.SEMIBOLD, "Sync theme", contentX + boxSize + 4.0f, syncY + 1.5f, 5.0f, DropDownCategoryPanel.applyAlpha(syncOn ? TEXT : TEXT_DIM, appear));
        return sy + baseH + pickerH + 2.0f;
    }

    private void renderColorPalette(float x, float y, float w, float h, float hue, float appear) {
        int pureHue = Color.HSBtoRGB(hue, 1.0f, 1.0f) | 0xFF000000;
        int white = DropDownCategoryPanel.applyAlpha(-1, appear);
        int black = DropDownCategoryPanel.applyAlpha(-16777216, appear);
        int hueA = DropDownCategoryPanel.applyAlpha(pureHue, appear);
        Render2D.rect(x, y, w, h, 2.0f, white, hueA, black, black);
        Render2D.outline(x, y, w, h, 2.0f, 0.4f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear * 0.6f));
    }

    private void renderPaletteHandle(float px, float py, float pw, float ph, float sat, float bri, float appear) {
        float hx = px + pw * sat;
        float hy = py + ph * (1.0f - bri);
        float hs = 5.0f;
        Render2D.rect(hx - hs / 2.0f, hy - hs / 2.0f, hs, hs, hs / 2.0f, DropDownCategoryPanel.applyAlpha(-1, appear));
    }

    private void renderHueSlider(float x, float y, float w, float h, float appear) {
        int red = DropDownCategoryPanel.applyAlpha(-65536, appear);
        int yellow = DropDownCategoryPanel.applyAlpha(-256, appear);
        int green = DropDownCategoryPanel.applyAlpha(-16711936, appear);
        int cyan = DropDownCategoryPanel.applyAlpha(-16711681, appear);
        int blue = DropDownCategoryPanel.applyAlpha(-16776961, appear);
        int magenta = DropDownCategoryPanel.applyAlpha(-65281, appear);
        int[] hues = new int[]{red, yellow, green, cyan, blue, magenta, red};
        float segH = h / 6.0f;
        for (int i = 0; i < 6; ++i) {
            int top = hues[i];
            int bot = hues[i + 1];
            float ry = y + (float)i * segH;
            float rTL = i == 0 ? 2.0f : 0.0f;
            float rTR = i == 0 ? 2.0f : 0.0f;
            float rBR = i == 5 ? 2.0f : 0.0f;
            float rBL = i == 5 ? 2.0f : 0.0f;
            Render2D.rect(x, ry, w, segH + 0.5f, rTL, rTR, rBR, rBL, top, top, bot, bot);
        }
        Render2D.outline(x, y, w, h, 2.0f, 0.4f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear * 0.6f));
    }

    private void renderHueHandle(float x, float y, float w, float h, float hue, float appear) {
        float hY = y + h * hue;
        float hH = 2.5f;
        Render2D.rect(x - 1.0f, hY - hH / 2.0f, w + 2.0f, hH, hH / 2.0f, DropDownCategoryPanel.applyAlpha(-1, appear));
    }

    private void renderAlphaSlider(float x, float y, float w, float h, ColorSetting setting, float appear) {
        int dark = DropDownCategoryPanel.applyAlpha(-13421773, appear);
        int light = DropDownCategoryPanel.applyAlpha(-11184811, appear);
        Render2D.rect(x, y, w, h, 2.0f, dark);
        float cell = 3.0f;
        int rows = (int)Math.ceil(h / cell);
        int cols = (int)Math.ceil(w / cell);
        for (int r = 0; r < rows; ++r) {
            for (int c = 0; c < cols; ++c) {
                if ((r + c & 1) == 0) continue;
                float cx = x + (float)c * cell;
                float cy = y + (float)r * cell;
                float cw = Math.min(cell, x + w - cx);
                float ch = Math.min(cell, y + h - cy);
                if (!(cw > 0.0f) || !(ch > 0.0f)) continue;
                Render2D.rect(cx, cy, cw, ch, 0.0f, light);
            }
        }
        int solid = DropDownCategoryPanel.applyAlpha(setting.getValue().getRGB() | 0xFF000000, appear);
        int transparent = setting.getValue().getRGB() & 0xFFFFFF;
        Render2D.rect(x, y, w, h, 2.0f, solid, solid, transparent, transparent);
        Render2D.outline(x, y, w, h, 2.0f, 0.4f, DropDownCategoryPanel.applyAlpha(OUTLINE, appear * 0.6f));
    }

    private void renderAlphaHandle(float x, float y, float w, float h, float alpha, float appear) {
        float hY = y + h * (1.0f - alpha);
        float hH = 2.5f;
        Render2D.rect(x - 1.0f, hY - hH / 2.0f, w + 2.0f, hH, hH / 2.0f, DropDownCategoryPanel.applyAlpha(-1, appear));
    }

    private float renderButton(ButtonSetting setting, float sx, float sy, float sw, float appear) {
        String name = setting.getName();
        boolean hovered = DropDownCategoryPanel.isHover(this.panelMouseX, this.panelMouseY, sx + 3.0f, sy + 1.0f, sw - 6.0f, 11.0f);
        String key = "btn:" + name;
        float ha = this.animate(key, hovered ? 1.0f : 0.0f);
        int bg = DropDownCategoryPanel.blendColor(BG_SETTING, DropDownCategoryPanel.getAccent(), ha * 0.5f);
        Render2D.rect(sx + 3.0f, sy + 1.0f, sw - 6.0f, 11.0f, 2.5f, DropDownCategoryPanel.applyAlpha(bg, appear));
        float iconW = 7.0f;
        float textW = Render2D.textWidth(FontType.SEMIBOLD, name, 5.5f);
        float totalW = iconW + 2.0f + textW;
        float startX = sx + (sw - totalW) / 2.0f;
        Render2D.text(FontType.GUI_ICONS, "U", startX, sy + 0.5f, 8.0f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        Render2D.text(FontType.SEMIBOLD, name, startX + iconW + 2.0f, sy + 3.5f, 5.5f, DropDownCategoryPanel.applyAlpha(TEXT, appear));
        return sy + 14.0f;
    }

    public boolean isBinding() {
        return this.bindingModule != null || this.bindingSetting != null;
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.bindingModule != null) {
            if (button == 1) {
                this.bindingModule.setBind(KeyBind.NONE);
            } else {
                this.bindingModule.setBind(KeyBind.mouse(button));
            }
            this.bindingModule = null;
            return true;
        }
        if (this.bindingSetting != null) {
            if (button == 1) {
                this.bindingSetting.setValue(KeyBind.NONE);
            } else {
                this.bindingSetting.setValue(KeyBind.mouse(button));
            }
            this.bindingSetting = null;
            return true;
        }
        if (!DropDownCategoryPanel.isHover(mouseX, mouseY, this.animatedX, this.animatedY, this.width, this.height)) {
            this.focusedText = null;
            this.expandedColor = null;
            return false;
        }
        if (this.selectedModule == null) {
            float contentY = this.animatedY + 18.0f + 2.0f;
            float rowY = contentY + this.modulesScroll;
            for (ModuleData data : this.moduleComponents) {
                float effectiveH = 14.0f * data.filterAnim;
                if (data.filterAnim > 0.5f && DropDownCategoryPanel.isHover(mouseX, mouseY, this.animatedX, rowY, this.width, 14.0f)) {
                    if (button == 0) {
                        if (DropDownCategoryPanel.isCtrlDown()) {
                            data.module.setStarred(!data.module.isStarred());
                            this.playSliderTick();
                            return true;
                        }
                        data.module.toggle();
                        return true;
                    }
                    if (button == 1) {
                        if (!data.module.getSettings().isEmpty()) {
                            this.selectedModule = data;
                            this.settingsScroll = 0.0f;
                            this.settingsScrollTarget = 0.0f;
                            this.playClickSound();
                        }
                        return true;
                    }
                    if (button == 2) {
                        this.bindingModule = data.module;
                        this.playClickSound();
                        return true;
                    }
                }
                rowY += effectiveH;
            }
            return false;
        }
        float topY = this.animatedY + 18.0f + 2.0f;
        if (button == 0 && DropDownCategoryPanel.isHover(mouseX, mouseY, this.animatedX, topY, this.width, 12.0f)) {
            this.selectedModule = null;
            this.expandedColor = null;
            this.settingsScroll = 0.0f;
            this.settingsScrollTarget = 0.0f;
            this.playClickSound();
            return true;
        }
        float sx = this.animatedX + 4.0f;
        float sw = this.width - 8.0f;
        float sy = topY + 14.0f + this.settingsScroll;
        for (Setting<?> setting : this.selectedModule.module.getSettings()) {
            if (!setting.isVisible()) continue;
            float next = this.settingNextY(setting, sy);
            if (this.handleSettingClick(setting, sx, sy, sw, mouseX, mouseY, button)) {
                return true;
            }
            sy = next;
        }
        this.focusedText = null;
        return false;
    }

    private boolean handleSettingClick(Setting<?> setting, float sx, float sy, float sw, double mx, double my, int button) {
        float oy;
        float py;
        Setting s;
        Setting b;
        if (setting instanceof BooleanSetting) {
            b = (BooleanSetting)setting;
            if (button == 0 && DropDownCategoryPanel.isHover(mx, my, sx, sy, sw, 13.0f)) {
                b.setValue((Boolean)b.getValue() == false);
                return true;
            }
        }
        if (setting instanceof NumberSetting) {
            s = (NumberSetting)setting;
            if (button == 0 && DropDownCategoryPanel.isHover(mx, my, sx, sy + 8.0f, sw, 8.0f)) {
                this.draggingSlider = s;
                this.updateSlider(mx, (NumberSetting)s);
                return true;
            }
        }
        if (setting instanceof ModeSetting) {
            s = (ModeSetting)setting;
            if (button == 0) {
                py = sy + 11.0f;
                oy = py + 2.0f;
                for (String value : ((ModeSetting)s).getModes()) {
                    if (DropDownCategoryPanel.isHover(mx, my, sx + 3.0f, oy, sw - 6.0f, 8.0f)) {
                        s.setValue(value);
                        return true;
                    }
                    oy += 8.0f;
                }
            }
        }
        if (setting instanceof MultiModeSetting) {
            MultiModeSetting m = (MultiModeSetting)setting;
            if (button == 0) {
                py = sy + 11.0f;
                oy = py + 2.0f;
                for (String value : m.getModes()) {
                    if (DropDownCategoryPanel.isHover(mx, my, sx + 3.0f, oy, sw - 6.0f, 8.0f)) {
                        m.setSelected(value, !m.isSelected(value));
                        return true;
                    }
                    oy += 8.0f;
                }
            }
        }
        if (setting instanceof BindSetting) {
            b = (BindSetting)setting;
            if (button == 0 && DropDownCategoryPanel.isHover(mx, my, sx, sy, sw, 12.0f)) {
                this.bindingSetting = b;
                return true;
            }
        }
        if (setting instanceof StringSetting) {
            StringSetting t = (StringSetting)setting;
            if (button == 0 && DropDownCategoryPanel.isHover(mx, my, sx + 3.0f, sy + 9.0f, sw - 6.0f, 8.0f)) {
                this.focusedText = t;
                return true;
            }
        }
        if (setting instanceof ColorSetting) {
            ColorSetting c = (ColorSetting)setting;
            if (button == 0) {
                if (DropDownCategoryPanel.isHover(mx, my, sx + sw - 12.0f, sy + 1.5f, 9.0f, 9.0f)) {
                    this.expandedColor = this.expandedColor == c ? null : c;
                    return true;
                }
                if (this.expandedColor == c) {
                    float pkX = sx + 1.0f;
                    float pkY = sy + 12.0f + 1.0f;
                    float pkW = sw - 2.0f;
                    float spacing = 3.0f;
                    float sliderW = 6.0f;
                    float palH = 60.0f;
                    float slidersW = sliderW * 2.0f + spacing;
                    float palW = pkW - slidersW - spacing * 3.0f;
                    float contentX = pkX + spacing;
                    float contentY = pkY + spacing;
                    if (DropDownCategoryPanel.isHover(mx, my, contentX, contentY, sliderW, palH)) {
                        this.draggingHue = true;
                        this.updateHue(c, my, contentY, palH);
                        return true;
                    }
                    float alphaX = contentX + sliderW + spacing;
                    if (DropDownCategoryPanel.isHover(mx, my, alphaX, contentY, sliderW, palH)) {
                        this.draggingAlpha = true;
                        this.updateAlpha(c, my, contentY, palH);
                        return true;
                    }
                    float palX = alphaX + sliderW + spacing;
                    if (DropDownCategoryPanel.isHover(mx, my, palX, contentY, palW, palH)) {
                        this.draggingPalette = true;
                        this.updatePalette(c, mx, my, palX, contentY, palW, palH);
                        return true;
                    }
                    float hexY = contentY + palH + spacing;
                    float syncY = hexY + 12.0f + 1.0f;
                    if (DropDownCategoryPanel.isHover(mx, my, contentX, syncY - 1.0f, pkW - spacing * 2.0f, 10.0f)) {
                        c.setSyncTheme(!c.isSyncTheme());
                        return true;
                    }
                }
            }
        }
        if (setting instanceof ButtonSetting) {
            b = (ButtonSetting)setting;
            if (button == 0 && DropDownCategoryPanel.isHover(mx, my, sx + 3.0f, sy + 1.0f, sw - 6.0f, 11.0f)) {
                ((ButtonSetting)b).press();
                return true;
            }
        }
        return false;
    }

    public void mouseReleased(double mouseX, double mouseY, int button) {
        this.draggingSlider = null;
        this.draggingPalette = false;
        this.draggingHue = false;
        this.draggingAlpha = false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (!DropDownCategoryPanel.isHover(mouseX, mouseY, this.animatedX, this.animatedY, this.width, this.height)) {
            return false;
        }
        float step = (float)amount * 14.0f;
        if (this.selectedModule != null) {
            this.settingsScrollTarget = MathHelper.clamp((float)(this.settingsScrollTarget + step), (float)(-this.settingsMaxScroll), (float)0.0f);
        } else {
            this.modulesScrollTarget = MathHelper.clamp((float)(this.modulesScrollTarget + step), (float)(-this.modulesMaxScroll), (float)0.0f);
        }
        return true;
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.bindingModule != null) {
            this.bindingModule.setBind(keyCode == 256 || keyCode == 261 ? KeyBind.NONE : KeyBind.keyboard(keyCode));
            this.bindingModule = null;
            return true;
        }
        if (this.bindingSetting != null) {
            this.bindingSetting.setValue(keyCode == 256 || keyCode == 261 ? KeyBind.NONE : KeyBind.keyboard(keyCode));
            this.bindingSetting = null;
            return true;
        }
        if (this.focusedText != null) {
            String value;
            String string = value = this.focusedText.getValue() == null ? "" : (String)this.focusedText.getValue();
            if (keyCode == 256 || keyCode == 257 || keyCode == 335) {
                this.focusedText = null;
                return true;
            }
            if (keyCode == 259 && !value.isEmpty()) {
                this.focusedText.setValue(value.substring(0, value.length() - 1));
                this.playTypingSound();
                return true;
            }
            if ((modifiers & 2) != 0 && keyCode == 86) {
                try {
                    long handle = 0L;
                    try {
                        Method method = mc.getWindow().getClass().getMethod("getHandle", new Class[0]);
                        handle = (Long)method.invoke((Object)mc.getWindow(), new Object[0]);
                    }
                    catch (Exception e1) {
                        try {
                            Method method = mc.getWindow().getClass().getMethod("getWindow", new Class[0]);
                            handle = (Long)method.invoke((Object)mc.getWindow(), new Object[0]);
                        }
                        catch (Exception e2) {
                            try {
                                Field field = mc.getWindow().getClass().getDeclaredField("window");
                                field.setAccessible(true);
                                handle = (Long)field.get(mc.getWindow());
                            }
                            catch (Exception e3) {
                                return true;
                            }
                        }
                    }
                    String clipboard = GLFW.glfwGetClipboardString((long)handle);
                    if (clipboard != null) {
                        this.focusedText.setValue(value + clipboard);
                        this.playTypingSound();
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public boolean charTyped(char chr) {
        if (this.focusedText == null || Character.isISOControl(chr)) {
            return false;
        }
        String value = this.focusedText.getValue() == null ? "" : (String)this.focusedText.getValue();
        this.focusedText.setValue(value + chr);
        this.playTypingSound();
        return true;
    }

    private void playTypingSound() {
        float pitch = 0.92f + (float)Math.random() * 0.16f;
        SoundManager.playSoundDirect(SoundManager.SEARCH_TYPING, 0.6f, pitch);
    }

    private void playClickSound() {
        SoundManager.playSoundDirect(SoundManager.SLIDER, 0.45f, 1.4f);
    }

    private float settingNextY(Setting<?> setting, float sy) {
        if (setting instanceof BooleanSetting) {
            return sy + 13.0f;
        }
        if (setting instanceof NumberSetting) {
            return sy + 16.0f;
        }
        if (setting instanceof ModeSetting) {
            ModeSetting s = (ModeSetting)setting;
            float panelH = (float)s.getModes().size() * 8.0f + 4.0f;
            return sy + 12.0f + panelH + 2.0f;
        }
        if (setting instanceof MultiModeSetting) {
            MultiModeSetting m = (MultiModeSetting)setting;
            float panelH = (float)m.getModes().size() * 8.0f + 4.0f;
            return sy + 12.0f + panelH + 2.0f;
        }
        if (setting instanceof BindSetting) {
            return sy + 12.0f;
        }
        if (setting instanceof StringSetting) {
            return sy + 19.0f;
        }
        if (setting instanceof ColorSetting) {
            if (this.expandedColor == setting) {
                float baseH = 12.0f;
                float palH = 60.0f;
                float pickerH = palH + 6.0f + 14.0f + 12.0f;
                return sy + baseH + pickerH + 2.0f;
            }
            return sy + 12.0f;
        }
        if (setting instanceof ButtonSetting) {
            return sy + 14.0f;
        }
        return sy + 12.0f;
    }

    private void updateSlider(double mx, NumberSetting setting) {
        Module module;
        Module module2 = this.selectedModule != null ? this.selectedModule.module : (module = this.lastSelected != null ? this.lastSelected.module : null);
        if (module == null) {
            return;
        }
        float sx = this.animatedX + 4.0f;
        float sw = this.width - 8.0f;
        float sy = this.animatedY + 18.0f + 2.0f + 14.0f + this.settingsScroll;
        for (Setting<?> cur : module.getSettings()) {
            if (!cur.isVisible()) continue;
            if (cur == setting) {
                float barX = sx + 3.0f;
                float barW = sw - 6.0f;
                float pct = MathHelper.clamp((float)((float)((mx - (double)barX) / (double)barW)), (float)0.0f, (float)1.0f);
                double raw = setting.getMin() + (setting.getMax() - setting.getMin()) * (double)pct;
                double clamped = Math.max(setting.getMin(), Math.min(setting.getMax(), raw));
                double stepped = (double)Math.round(clamped / setting.getStep()) * setting.getStep();
                if (stepped != (Double)setting.getValue()) {
                    setting.setValue(stepped);
                    this.playSliderTick();
                }
                return;
            }
            sy = this.settingNextY(cur, sy);
        }
    }

    private void playSliderTick() {
        long now = System.currentTimeMillis();
        if (now - this.lastSliderSoundMs < 35L) {
            return;
        }
        this.lastSliderSoundMs = now;
        float pitch = 1.4f + (float)Math.random() * 0.3f;
        SoundManager.playSoundDirect(SoundManager.SLIDER, 0.35f, pitch);
    }

    private void updateColorDrag(int mx, int my) {
        Module module;
        if (this.expandedColor == null) {
            return;
        }
        if (!(this.draggingPalette || this.draggingHue || this.draggingAlpha)) {
            return;
        }
        Module module2 = this.selectedModule != null ? this.selectedModule.module : (module = this.lastSelected != null ? this.lastSelected.module : null);
        if (module == null) {
            return;
        }
        float sx = this.animatedX + 4.0f;
        float sw = this.width - 8.0f;
        float sy = this.animatedY + 18.0f + 2.0f + 14.0f + this.settingsScroll;
        for (Setting<?> cur : module.getSettings()) {
            if (!cur.isVisible()) continue;
            if (cur == this.expandedColor) {
                float pkX = sx + 1.0f;
                float pkY = sy + 12.0f + 1.0f;
                float pkW = sw - 2.0f;
                float spacing = 3.0f;
                float sliderW = 6.0f;
                float palH = 60.0f;
                float slidersW = sliderW * 2.0f + spacing;
                float palW = pkW - slidersW - spacing * 3.0f;
                float contentX = pkX + spacing;
                float contentY = pkY + spacing;
                if (this.draggingHue) {
                    this.updateHue(this.expandedColor, my, contentY, palH);
                } else if (this.draggingAlpha) {
                    this.updateAlpha(this.expandedColor, my, contentY, palH);
                } else if (this.draggingPalette) {
                    float palX = contentX + sliderW + spacing + sliderW + spacing;
                    this.updatePalette(this.expandedColor, mx, my, palX, contentY, palW, palH);
                }
                return;
            }
            sy = this.settingNextY(cur, sy);
        }
    }

    private void updateHue(ColorSetting setting, double my, float contentY, float palH) {
        float h = MathHelper.clamp((float)((float)((my - (double)contentY) / (double)palH)), (float)0.0f, (float)1.0f);
        Color current = setting.getValue();
        float[] hsb = Color.RGBtoHSB(current.getRed(), current.getGreen(), current.getBlue(), null);
        int rgb = Color.HSBtoRGB(h, hsb[1], hsb[2]);
        setting.setValue(new Color(rgb >> 16 & 0xFF, rgb >> 8 & 0xFF, rgb & 0xFF, current.getAlpha()));
    }

    private void updateAlpha(ColorSetting setting, double my, float contentY, float palH) {
        float a = MathHelper.clamp((float)(1.0f - (float)((my - (double)contentY) / (double)palH)), (float)0.0f, (float)1.0f);
        Color current = setting.getValue();
        setting.setValue(new Color(current.getRed(), current.getGreen(), current.getBlue(), Math.round(a * 255.0f)));
    }

    private void updatePalette(ColorSetting setting, double mx, double my, float palX, float palY, float palW, float palH) {
        float sat = MathHelper.clamp((float)((float)((mx - (double)palX) / (double)palW)), (float)0.0f, (float)1.0f);
        float bri = 1.0f - MathHelper.clamp((float)((float)((my - (double)palY) / (double)palH)), (float)0.0f, (float)1.0f);
        Color current = setting.getValue();
        float[] hsb = Color.RGBtoHSB(current.getRed(), current.getGreen(), current.getBlue(), null);
        int rgb = Color.HSBtoRGB(hsb[0], sat, bri);
        setting.setValue(new Color(rgb >> 16 & 0xFF, rgb >> 8 & 0xFF, rgb & 0xFF, current.getAlpha()));
    }

    private float getHue(ColorSetting setting) {
        Color c = setting.getValue();
        float[] hsb = Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), null);
        return hsb[0];
    }

    private float getSaturation(ColorSetting setting) {
        Color c = setting.getValue();
        float[] hsb = Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), null);
        return hsb[1];
    }

    private float getBrightness(ColorSetting setting) {
        Color c = setting.getValue();
        float[] hsb = Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), null);
        return hsb[2];
    }

    private String formatSliderValue(NumberSetting setting) {
        double v = (Double)setting.getValue();
        if (setting.getStep() >= 1.0) {
            return String.valueOf((long)v);
        }
        return String.format("%.2f", v);
    }

    private float animate(String key, float target) {
        Float current = this.animMap.get(key);
        float cur = current == null ? target : current.floatValue();
        float next = DropDownCategoryPanel.smooth(cur, target, 14.0f, this.currentDt);
        this.animMap.put(key, Float.valueOf(next));
        return next;
    }

    private static int applyAlpha(int color, float alphaMultiplier) {
        return ColorUtil.scaleAlpha(color, alphaMultiplier);
    }

    private static int blendColor(int first, int second, float factor) {
        return ColorUtil.lerpColor(first, second, factor);
    }

    private static boolean isHover(double mx, double my, float x, float y, float w, float h) {
        return mx >= (double)x && mx <= (double)(x + w) && my >= (double)y && my <= (double)(y + h);
    }

    private static boolean isCtrlDown() {
        try {
            long handle = 0L;
            try {
                Method method = mc.getWindow().getClass().getMethod("getHandle", new Class[0]);
                handle = (Long)method.invoke((Object)mc.getWindow(), new Object[0]);
            }
            catch (Exception e1) {
                try {
                    Method method = mc.getWindow().getClass().getMethod("getWindow", new Class[0]);
                    handle = (Long)method.invoke((Object)mc.getWindow(), new Object[0]);
                }
                catch (Exception e2) {
                    try {
                        Field field = mc.getWindow().getClass().getDeclaredField("window");
                        field.setAccessible(true);
                        handle = (Long)field.get(mc.getWindow());
                    }
                    catch (Exception e3) {
                        return false;
                    }
                }
            }
            return GLFW.glfwGetKey((long)handle, (int)341) == 1 || GLFW.glfwGetKey((long)handle, (int)345) == 1;
        }
        catch (Exception e) {
            return false;
        }
    }

    public static class ModuleData {
        public final Module module;
        public float filterAnim = 0.0f;
        public float hoverAnim = 0.0f;
        public float enableAnim = 0.0f;

        public ModuleData(Module module) {
            this.module = module;
        }
    }
}

