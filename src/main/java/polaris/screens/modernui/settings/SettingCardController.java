package polaris.screens.modernui.settings;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.Setting;
import polaris.api.settings.bind.KeyBind;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.screens.modernui.settings.SettingCardFactory;
import polaris.utils.math.MathUtils;
import polaris.utils.render.animation.modernfx.Decelerate;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class SettingCardController {
    private static final int MODULE_LIST_ANIMATION_MS = 220;
    private static final int CATEGORY_TRANSITION_MS = 150;
    private static final float CATEGORY_SWITCH_THRESHOLD = 0.08f;
    private static final float CATEGORY_RENDER_THRESHOLD = 0.04f;
    private static final Map<ModuleCategory, ScrollSnapshot> CATEGORY_SCROLLS = new EnumMap<ModuleCategory, ScrollSnapshot>(ModuleCategory.class);
    private static final ScrollSnapshot SEARCH_SCROLL = new ScrollSnapshot();
    private final Map<Module, ModuleState> moduleStates = new HashMap<Module, ModuleState>();
    private final Map<Setting<?>, SettingCardComponent<?>> settingComponents = new HashMap();
    private final SettingCardContext context = new SettingCardContext();
    private final Decelerate categoryTransition = MathUtils.createAnimation(150, Direction.FORWARDS);
    private float moduleScroll;
    private float moduleScrollTarget;
    private float moduleContentHeight;
    private boolean moduleClipReady;
    private boolean moduleListInitialized;
    private ModuleCategory activeCategory;
    private boolean activeSearchMode;
    private ModuleCategory pendingCategory;
    private boolean pendingSearchMode;
    private List<Module> displayedModules = List.of();
    private List<Module> pendingModules = List.of();
    private Module listeningModuleBind;
    private List<Module> lastRenderModules = List.of();

    public void render(DrawContext graphics, float x, float y, float panelWidth, float panelHeight, ModuleCategory category, boolean searchMode, List<Module> modules, int mouseX, int mouseY) {
        this.updateModuleScope(category, searchMode, modules == null ? List.of() : modules);
        float categoryProgress = this.context.clamp(this.categoryTransition.getOutput().floatValue(), 0.0f, 1.0f);
        if (categoryProgress < 0.04f) {
            categoryProgress = 0.0f;
        }
        this.renderModuleCards(graphics, x, y, panelWidth, panelHeight, this.displayedModules, categoryProgress, mouseX, mouseY);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        if (this.listeningModuleBind != null) {
            this.finishModuleBind(KeyBind.mouse(event.button()));
            return true;
        }
        if (this.context.listeningBind != null) {
            this.context.listeningBind.setValue(KeyBind.mouse(event.button()));
            this.context.listeningBind = null;
            return true;
        }
        if (event.button() == 2 && this.handleModuleBindClick(event)) {
            return true;
        }
        if (event.button() != 0 && event.button() != 1) {
            return false;
        }
        if (this.dispatchOverlayClick(event)) {
            return true;
        }
        if (this.dispatchSettingClick(event, doubled)) {
            return true;
        }
        if (this.handleModuleStarClick(event)) {
            return true;
        }
        if (this.handleModuleClick(event)) {
            return true;
        }
        if (this.context.focusedText != null) {
            this.context.focusedText = null;
        }
        return false;
    }

    public boolean mouseReleased(Click event) {
        boolean consumed = false;
        for (SettingCardComponent<?> component : this.settingComponents.values()) {
            consumed |= component.mouseReleased(event, this.context);
        }
        return consumed;
    }

    public boolean mouseDragged(Click event, double dragX, double dragY) {
        for (SettingCardComponent<?> component : this.settingComponents.values()) {
            if (!component.mouseDragged(event, dragX, dragY, this.context)) continue;
            return true;
        }
        return false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (!this.moduleClipReady || !this.context.inside(mouseX, mouseY, this.context.moduleClipX, this.context.moduleClipY, this.context.moduleClipWidth, this.context.moduleClipHeight)) {
            return false;
        }
        this.moduleScrollTarget = this.context.clamp(this.moduleScrollTarget - (float)scrollY * 20.0f, 0.0f, Math.max(0.0f, this.moduleContentHeight - this.context.moduleClipHeight));
        this.saveScrollScope();
        return true;
    }

    public boolean keyPressed(KeyInput event) {
        if (this.listeningModuleBind != null) {
            if (event.comp_4795() == 256 || event.comp_4795() == 259 || event.comp_4795() == 261) {
                this.finishModuleBind(KeyBind.NONE);
            } else {
                this.finishModuleBind(KeyBind.keyboard(event.comp_4795()));
            }
            return true;
        }
        if (this.context.listeningBind != null) {
            if (event.comp_4795() == 256 || event.comp_4795() == 259 || event.comp_4795() == 261) {
                this.context.listeningBind.setValue(KeyBind.NONE);
            } else {
                this.context.listeningBind.setValue(KeyBind.keyboard(event.comp_4795()));
            }
            this.context.listeningBind = null;
            return true;
        }
        if (this.context.focusedText != null) {
            SettingCardComponent<?> component = this.settingComponents.get(this.context.focusedText);
            return component != null && component.keyPressed(event, this.context);
        }
        return false;
    }

    public boolean charTyped(CharInput event) {
        if (this.context.focusedText == null) {
            return false;
        }
        SettingCardComponent<?> component = this.settingComponents.get(this.context.focusedText);
        return component != null && component.charTyped(event, this.context);
    }

    private void renderModuleCards(DrawContext graphics, float x, float y, float panelWidth, float panelHeight, List<Module> modules, float categoryProgress, int mouseX, int mouseY) {
        boolean firstListRender;
        boolean bl = firstListRender = !this.moduleListInitialized;
        if (this.modulesChanged(modules)) {
            this.lastRenderModules = new ArrayList<Module>(modules);
        }
        for (ModuleState moduleState : this.moduleStates.values()) {
            moduleState.visible = false;
            moduleState.includedThisFrame = false;
        }
        for (SettingCardComponent settingCardComponent : this.settingComponents.values()) {
            settingCardComponent.hide();
        }
        for (Module module : modules) {
            for (Setting<?> setting : module.getSettings()) {
                SettingCardComponent<?> component = this.componentFor(setting);
                if (component == null) continue;
                component.updateVisibility();
            }
        }
        this.context.moduleClipX = x + Math.min(55.0f, Math.max(40.0f, panelWidth * 0.1f)) + 5.5f;
        this.context.moduleClipY = y + 41.5f;
        this.context.moduleClipWidth = panelWidth - Math.min(55.0f, Math.max(40.0f, panelWidth * 0.1f)) - 13.0f;
        this.context.moduleClipHeight = panelHeight - 49.0f;
        this.moduleClipReady = true;
        float cardGap = 6.0f;
        List<ModuleLayoutEntry> list = this.layoutEntries(modules);
        this.moduleContentHeight = this.measureModuleLayoutHeight(list, cardGap) + 15.0f;
        this.moduleScrollTarget = this.context.clamp(this.moduleScrollTarget, 0.0f, Math.max(0.0f, this.moduleContentHeight - this.context.moduleClipHeight));
        this.moduleScroll += (this.moduleScrollTarget - this.moduleScroll) * 0.22f;
        this.saveScrollScope();
        Render2D.pushScissor(graphics, this.context.moduleClipX, this.context.moduleClipY, this.context.moduleClipWidth, this.context.moduleClipHeight);
        float sidebarWidth = Math.max(40.0f, x - (this.context.moduleClipX - 5.5f) + 40.0f);
        sidebarWidth = Math.min(sidebarWidth, 55.0f);
        float cardWidth = Math.max(170.0f, Math.min(200.0f, (this.context.moduleClipWidth - 21.0f) / 2.0f));
        float leftX = this.context.moduleClipX + 7.0f;
        float rightX = this.context.moduleClipX + 7.0f + cardWidth + 6.0f;
        float startY = y + 48.0f + (1.0f - categoryProgress) * 15.0f - this.moduleScroll;
        float leftOffset = 0.0f;
        float rightOffset = 0.0f;
        float leftLayoutOffset = 0.0f;
        float rightLayoutOffset = 0.0f;
        for (ModuleLayoutEntry entry : list) {
            ModuleState state = this.moduleState(entry.module);
            boolean leftColumn = state.column == 0 || state.column < 0 && leftLayoutOffset <= rightLayoutOffset;
            state.column = leftColumn ? 0 : 1;
            float cardX = leftColumn ? leftX : rightX;
            float cardY = startY + (leftColumn ? leftOffset : rightOffset);
            state.includedThisFrame = true;
            if (firstListRender && !state.includedLastFrame) {
                this.completeListAnimation(state.entryAnimation, Direction.FORWARDS);
            } else {
                state.entryAnimation.setDirection(Direction.FORWARDS);
            }
            float entryAnimation = this.context.clamp(state.entryAnimation.getOutput().floatValue(), 0.0f, 1.0f);
            float targetX = cardX;
            float targetY = cardY;
            if (!state.positionReady) {
                state.cardX = targetX;
                state.cardY = targetY;
                state.positionReady = true;
            } else {
                state.cardX = this.context.lerp(state.cardX, targetX, 0.24f);
                state.cardY = this.context.lerp(state.cardY, targetY, 0.24f);
            }
            state.cardWidth = cardWidth;
            state.cardHeight = entry.height;
            boolean bl2 = state.visible = state.cardY + entry.height >= this.context.moduleClipY && state.cardY <= this.context.moduleClipY + this.context.moduleClipHeight;
            if (state.visible) {
                this.renderModuleCard(graphics, entry.module, entry.settings, state, entryAnimation * categoryProgress, mouseX, mouseY);
            }
            if (leftColumn) {
                leftOffset += entry.height + cardGap;
                leftLayoutOffset += entry.layoutHeight + cardGap;
                continue;
            }
            rightOffset += entry.height + cardGap;
            rightLayoutOffset += entry.layoutHeight + cardGap;
        }
        this.renderExitingModules(graphics, categoryProgress, mouseX, mouseY);
        for (ModuleState state : this.moduleStates.values()) {
            float progress = this.context.clamp(state.entryAnimation.getOutput().floatValue(), 0.0f, 1.0f);
            boolean bl3 = state.includedLastFrame = state.includedThisFrame || progress > 0.01f;
            if (state.includedLastFrame) continue;
            state.column = -1;
        }
        this.moduleListInitialized = true;
        Render2D.popScissor(graphics);
        Render2D.flush();
        Render2D.beginFrame(graphics);
        this.renderFloatingOverlays(graphics, categoryProgress);
        Render2D.flush();
        Render2D.beginFrame(graphics);
    }

    private void renderModuleCard(DrawContext graphics, Module module, List<SettingCardComponent<?>> settings, ModuleState state, float alpha, int mouseX, int mouseY) {
        float cardX = state.cardX;
        float cardY = state.cardY;
        float previousAlpha = this.context.visualAlpha();
        this.context.setVisualAlpha(previousAlpha * alpha);
        this.renderInnerCard(cardX, cardY, state.cardWidth, state.cardHeight);
        this.renderModuleHeader(graphics, module, state);
        float settingY = cardY + 24.0f;
        for (SettingCardComponent<?> component : settings) {
            float height = component.animatedHeight(this.context);
            if (settingY + height >= this.context.moduleClipY - 5.0f && settingY <= this.context.moduleClipY + this.context.moduleClipHeight + 5.0f) {
                component.renderAnimated(graphics, this.context, cardX, settingY, mouseX, mouseY);
            }
            settingY += height;
        }
        for (SettingCardComponent<?> component : settings) {
            component.renderOverlay(graphics, this.context);
        }
        this.context.setVisualAlpha(previousAlpha);
    }

    private void renderExitingModules(DrawContext graphics, float categoryProgress, int mouseX, int mouseY) {
        for (ModuleState state : this.moduleStates.values()) {
            if (state.includedThisFrame || !state.includedLastFrame) continue;
            state.entryAnimation.setDirection(Direction.BACKWARDS);
            float progress = this.context.clamp(state.entryAnimation.getOutput().floatValue(), 0.0f, 1.0f);
            if (progress <= 0.01f) continue;
            boolean bl = state.visible = state.cardY + state.cardHeight >= this.context.moduleClipY && state.cardY <= this.context.moduleClipY + this.context.moduleClipHeight;
            if (!state.visible) continue;
            this.renderModuleCard(graphics, state.module, this.visibleComponents(state.module), state, progress * categoryProgress, mouseX, mouseY);
        }
    }

    private void renderFloatingOverlays(DrawContext graphics, float alpha) {
        if (alpha <= 0.04f) {
            return;
        }
        float previousAlpha = this.context.visualAlpha();
        this.context.setVisualAlpha(previousAlpha * alpha);
        for (SettingCardComponent<?> component : this.settingComponents.values()) {
            component.renderFloatingOverlay(graphics, this.context);
        }
        this.context.setVisualAlpha(previousAlpha);
    }

    private void renderModuleHeader(DrawContext graphics, Module module, ModuleState state) {
        float cardX = state.cardX;
        float cardY = state.cardY;
        state.toggleAnimation.setDirection(module.isEnabled() ? Direction.FORWARDS : Direction.BACKWARDS);
        float animation = this.context.clamp(state.toggleAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        Render2D.pushScissor(graphics, cardX + 5.0f, cardY + 4.0f, 91.0f, 15.0f);
        Render2D.text(FontType.HUD_ICONS, "o", cardX + 6.0f, cardY + 5.5f, 10.0f, this.context.color(128, 128, 128, 250));
        float moduleNameX = cardX + 18.0f;
        float moduleNameY = cardY + 7.0f;
        float moduleNameSize = 6.0f;
        Render2D.text(FontType.SEMIBOLD, module.getName(), moduleNameX, moduleNameY, moduleNameSize, this.context.color(255, 255, 255, 255));
        this.renderModuleBindIndicator(module, state, moduleNameX, moduleNameY, moduleNameSize);
        Render2D.popScissor(graphics);
        state.toggleX = cardX + 127.0f;
        state.toggleY = cardY + 5.0f;
        state.toggleWidth = 17.0f;
        state.toggleHeight = 11.0f;
        if (animation > 0.01f) {
            Render2D.rect(state.toggleX, state.toggleY, state.toggleWidth, state.toggleHeight, 4.0f, this.context.withAlpha(new Color(145, 115, 185, 250), animation), this.context.withAlpha(new Color(195, 135, 195, 250), animation), this.context.withAlpha(new Color(145, 115, 185, 250), animation), this.context.withAlpha(new Color(125, 105, 145, 250), animation));
        } else {
            Render2D.rect(state.toggleX, state.toggleY, state.toggleWidth, state.toggleHeight, 4.0f, this.context.color(185, 185, 185, 50), this.context.color(185, 185, 185, 50), this.context.color(185, 185, 185, 50), this.context.color(185, 185, 185, 50));
        }
        Render2D.outline(state.toggleX, state.toggleY, state.toggleWidth, state.toggleHeight, 4.0f, 0.25f, this.context.color(255, 255, 255, 100), this.context.color(255, 255, 255, 100), this.context.color(255, 255, 255, 100), this.context.color(255, 255, 255, 100));
        Render2D.rect(cardX + 128.0f + 6.0f * animation, cardY + 6.0f, 9.0f, 9.0f, 3.5f, this.context.color(255, 255, 255, 255));
        this.renderModuleStar(module, state, cardX + 112.0f, cardY + 6.0f);
    }

    private boolean dispatchOverlayClick(Click event) {
        for (SettingCardComponent<?> component : this.settingComponents.values()) {
            if (!component.mouseClickedOverlay(event, this.context)) continue;
            return true;
        }
        return false;
    }

    private boolean dispatchSettingClick(Click event, boolean doubled) {
        for (SettingCardComponent<?> component : this.settingComponents.values()) {
            if (!component.state().visible || !component.mouseClicked(event, doubled, this.context)) continue;
            return true;
        }
        return false;
    }

    private boolean handleModuleClick(Click event) {
        if (event.button() != 0) {
            return false;
        }
        for (ModuleState state : this.moduleStates.values()) {
            if (!state.visible || !this.context.inside(event.comp_4798(), event.comp_4799(), state.toggleX, state.toggleY, state.toggleWidth, state.toggleHeight)) continue;
            state.module.toggle();
            return true;
        }
        return false;
    }

    private boolean handleModuleStarClick(Click event) {
        if (event.button() != 0) {
            return false;
        }
        for (ModuleState state : this.moduleStates.values()) {
            if (!state.visible || !this.context.inside(event.comp_4798(), event.comp_4799(), state.starX, state.starY, state.starWidth, state.starHeight)) continue;
            state.module.setStarred(!state.module.isStarred());
            state.starAnimation.setDirection(state.module.isStarred() ? Direction.FORWARDS : Direction.BACKWARDS);
            return true;
        }
        return false;
    }

    private boolean handleModuleBindClick(Click event) {
        for (ModuleState state : this.moduleStates.values()) {
            if (!state.visible || !this.context.inside(event.comp_4798(), event.comp_4799(), state.cardX, state.cardY, state.cardWidth, Math.min(22.0f, state.cardHeight))) continue;
            this.listeningModuleBind = state.module;
            state.bindAnimation.setDirection(Direction.FORWARDS);
            this.context.listeningBind = null;
            this.context.focusedText = null;
            return true;
        }
        return false;
    }

    private void finishModuleBind(KeyBind bind) {
        Module module = this.listeningModuleBind;
        if (module == null) {
            return;
        }
        ModuleState state = this.moduleState(module);
        module.setBind(bind);
        state.bindAnimation.setDirection(bind != null && bind.isBound() ? Direction.FORWARDS : Direction.BACKWARDS);
        this.listeningModuleBind = null;
    }

    private void renderModuleBindIndicator(Module module, ModuleState state, float nameX, float nameY, float nameSize) {
        KeyBind bind = module.getBind();
        boolean listening = this.listeningModuleBind == module;
        boolean bound = bind != null && bind.isBound();
        boolean visible = listening || bound;
        state.bindAnimation.setDirection(visible ? Direction.FORWARDS : Direction.BACKWARDS);
        float progress = this.context.clamp(state.bindAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        if (progress <= 0.01f) {
            return;
        }
        float nameWidth = Render2D.textWidth(FontType.SEMIBOLD, module.getName(), nameSize);
        float offsetX = (1.0f - progress) * -4.0f;
        float dotX = nameX + nameWidth + 3.0f + offsetX;
        float dotY = nameY + (nameSize - 1.5f) * 0.5f;
        int alpha = Math.round(255.0f * progress);
        int color = this.context.color(255, 255, 255, alpha);
        Render2D.rect(dotX, dotY, 3.0f, 3.0f, 1.5f, color);
        String bindText = bound && !listening ? MathUtils.shortBind(bind) : "...";
        Render2D.text(FontType.SEMIBOLD, bindText, dotX + 6.0f, nameY, nameSize, color);
    }

    private void renderModuleStar(Module module, ModuleState state, float x, float y) {
        state.starX = x - 2.0f;
        state.starY = y - 2.0f;
        state.starWidth = 14.0f;
        state.starHeight = 14.0f;
        state.starAnimation.setDirection(module.isStarred() ? Direction.FORWARDS : Direction.BACKWARDS);
        float progress = this.context.clamp(state.starAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        int grey = this.context.color(128, 128, 128, 255);
        int topLeft = ColorUtil.lerpColor(grey, this.context.color(170, 118, 22, 255), progress);
        int topRight = ColorUtil.lerpColor(grey, this.context.color(255, 224, 92, 255), progress);
        int bottomRight = ColorUtil.lerpColor(grey, this.context.color(255, 181, 35, 255), progress);
        int bottomLeft = ColorUtil.lerpColor(grey, this.context.color(190, 132, 18, 255), progress);
        Render2D.text(FontType.MAINMENUSCREEN, "Y", x, y, 10.0f, topLeft, topRight, bottomRight, bottomLeft);
    }

    private void renderInnerCard(float x, float y, float width, float height) {
        Render2D.rect(x, y, width, height, 6.0f, this.context.color(125, 125, 125, 50), this.context.color(125, 125, 125, 50), this.context.color(125, 125, 125, 50), this.context.color(125, 125, 125, 50));
        Render2D.outline(x, y, width, height, 6.0f, 0.25f, this.context.color(255, 255, 255, 50), this.context.color(255, 255, 255, 50), this.context.color(255, 255, 255, 50), this.context.color(255, 255, 255, 50));
    }

    private void updateModuleScope(ModuleCategory category, boolean searchMode, List<Module> modules) {
        boolean scopeChanged;
        if (!this.moduleListInitialized && this.activeCategory == null) {
            this.activeCategory = category;
            this.activeSearchMode = searchMode;
            this.displayedModules = new ArrayList<Module>(modules);
            this.restoreScrollScope(category, searchMode);
            this.completeListAnimation(this.categoryTransition, Direction.FORWARDS, 150);
            return;
        }
        boolean bl = scopeChanged = this.activeSearchMode != searchMode || !searchMode && this.activeCategory != category;
        if (scopeChanged) {
            this.pendingCategory = category;
            this.pendingSearchMode = searchMode;
            this.pendingModules = new ArrayList<Module>(modules);
            this.categoryTransition.setDirection(Direction.BACKWARDS);
            if (this.context.clamp(this.categoryTransition.getOutput().floatValue(), 0.0f, 1.0f) <= 0.08f) {
                this.switchToPendingScope();
            }
            return;
        }
        this.displayedModules = new ArrayList<Module>(modules);
        this.categoryTransition.setDirection(Direction.FORWARDS);
    }

    private void switchToPendingScope() {
        this.saveScrollScope();
        this.context.activeColor = null;
        this.context.draggingColor = null;
        this.context.draggingColorPart = 0;
        this.context.draggingSlider = null;
        this.context.focusedText = null;
        this.context.listeningBind = null;
        this.listeningModuleBind = null;
        this.activeCategory = this.pendingCategory;
        this.activeSearchMode = this.pendingSearchMode;
        this.displayedModules = new ArrayList<Module>(this.pendingModules);
        this.pendingModules = List.of();
        this.lastRenderModules = List.of();
        this.restoreScrollScope(this.activeCategory, this.activeSearchMode);
        for (Module module : this.displayedModules) {
            ModuleState state = this.moduleState(module);
            this.completeListAnimation(state.entryAnimation, Direction.FORWARDS, 220);
            state.includedLastFrame = false;
            state.includedThisFrame = false;
            state.column = -1;
        }
        for (ModuleState state : this.moduleStates.values()) {
            if (this.displayedModules.contains(state.module)) continue;
            state.includedLastFrame = false;
            state.includedThisFrame = false;
            state.visible = false;
            state.column = -1;
        }
        this.categoryTransition.setDirection(Direction.FORWARDS);
    }

    private void restoreScrollScope(ModuleCategory category, boolean searchMode) {
        ScrollSnapshot snapshot = searchMode ? SEARCH_SCROLL : CATEGORY_SCROLLS.computeIfAbsent(category, ignored -> new ScrollSnapshot());
        this.moduleScroll = snapshot.current;
        this.moduleScrollTarget = snapshot.target;
    }

    private void saveScrollScope() {
        ScrollSnapshot snapshot;
        ScrollSnapshot scrollSnapshot = this.activeSearchMode ? SEARCH_SCROLL : (snapshot = this.activeCategory == null ? null : CATEGORY_SCROLLS.computeIfAbsent(this.activeCategory, ignored -> new ScrollSnapshot()));
        if (snapshot == null) {
            return;
        }
        snapshot.current = this.moduleScroll;
        snapshot.target = this.moduleScrollTarget;
    }

    private void completeListAnimation(Decelerate animation, Direction direction) {
        this.completeListAnimation(animation, direction, 220);
    }

    private void completeListAnimation(Decelerate animation, Direction direction, int ms) {
        animation.setDirection(direction);
        animation.counter.setTime(System.currentTimeMillis() - (long)ms - 1L);
    }

    private List<SettingCardComponent<?>> visibleComponents(Module module) {
        ArrayList components = new ArrayList();
        for (Setting<?> setting : module.getSettings()) {
            SettingCardComponent<?> component = this.componentFor(setting);
            if (component == null || !component.alive()) continue;
            components.add(component);
        }
        components.sort(Comparator.comparingInt(SettingCardComponent::order));
        return components;
    }

    private SettingCardComponent<?> componentFor(Setting<?> setting) {
        SettingCardComponent<?> component = this.settingComponents.get(setting);
        if (component != null) {
            return component;
        }
        component = SettingCardFactory.create(setting);
        if (component != null) {
            this.settingComponents.put(setting, component);
        }
        return component;
    }

    private float measureSettings(List<SettingCardComponent<?>> settings) {
        float height = 0.0f;
        for (SettingCardComponent<?> component : settings) {
            height += component.animatedHeight(this.context);
        }
        return height;
    }

    private float measureLayoutSettings(List<SettingCardComponent<?>> settings) {
        float height = 0.0f;
        for (SettingCardComponent<?> component : settings) {
            height += component.animatedLayoutHeight(this.context);
        }
        return height;
    }

    private List<ModuleLayoutEntry> layoutEntries(List<Module> modules) {
        ArrayList<ModuleLayoutEntry> entries = new ArrayList<ModuleLayoutEntry>();
        for (Module module : modules) {
            List<SettingCardComponent<?>> settings = this.visibleComponents(module);
            entries.add(new ModuleLayoutEntry(module, settings, this.moduleCardHeight(settings), this.moduleCardLayoutHeight(settings)));
        }
        entries.sort(Comparator.comparingInt(entry -> entry.module.isStarred() ? 0 : 1).thenComparing(entry -> entry.module.getName(), String.CASE_INSENSITIVE_ORDER));
        return entries;
    }

    private float measureModuleLayoutHeight(List<ModuleLayoutEntry> entries, float cardGap) {
        float leftHeight = 0.0f;
        float rightHeight = 0.0f;
        float leftLayoutHeight = 0.0f;
        float rightLayoutHeight = 0.0f;
        for (ModuleLayoutEntry entry : entries) {
            if (leftLayoutHeight <= rightLayoutHeight) {
                leftHeight += entry.height + cardGap;
                leftLayoutHeight += entry.layoutHeight + cardGap;
                continue;
            }
            rightHeight += entry.height + cardGap;
            rightLayoutHeight += entry.layoutHeight + cardGap;
        }
        float totalHeight = Math.max(leftHeight, rightHeight);
        return totalHeight <= 0.0f ? 0.0f : totalHeight - cardGap;
    }

    private float moduleCardHeight(List<SettingCardComponent<?>> settings) {
        if (settings.isEmpty()) {
            return 21.0f;
        }
        return Math.max(34.0f, 24.0f + this.measureSettings(settings) + 4.0f);
    }

    private float moduleCardLayoutHeight(List<SettingCardComponent<?>> settings) {
        if (settings.isEmpty()) {
            return 20.0f;
        }
        return Math.max(34.0f, 24.0f + this.measureLayoutSettings(settings) + 4.0f);
    }

    private ModuleState moduleState(Module module) {
        return this.moduleStates.computeIfAbsent(module, ModuleState::new);
    }

    private boolean modulesChanged(List<Module> modules) {
        if (modules.size() != this.lastRenderModules.size()) {
            return true;
        }
        for (int i = 0; i < modules.size(); ++i) {
            if (modules.get(i) == this.lastRenderModules.get(i)) continue;
            return true;
        }
        return false;
    }

    private static final class ModuleState {
        private final Module module;
        private final Decelerate toggleAnimation;
        private final Decelerate entryAnimation;
        private final Decelerate bindAnimation;
        private final Decelerate starAnimation;
        private boolean visible;
        private boolean includedLastFrame;
        private boolean includedThisFrame;
        private boolean positionReady;
        private float cardX;
        private float cardY;
        private float cardWidth;
        private float cardHeight;
        private int column = -1;
        private float starX;
        private float starY;
        private float starWidth;
        private float starHeight;
        private float toggleX;
        private float toggleY;
        private float toggleWidth;
        private float toggleHeight;

        private ModuleState(Module module) {
            this.module = module;
            this.toggleAnimation = MathUtils.createAnimation(180, module.isEnabled() ? Direction.FORWARDS : Direction.BACKWARDS);
            this.entryAnimation = MathUtils.createAnimation(220, Direction.BACKWARDS);
            this.bindAnimation = MathUtils.createAnimation(180, module.getBind() != null && module.getBind().isBound() ? Direction.FORWARDS : Direction.BACKWARDS);
            this.starAnimation = MathUtils.createAnimation(220, module.isStarred() ? Direction.FORWARDS : Direction.BACKWARDS);
        }
    }

    private record ModuleLayoutEntry(Module module, List<SettingCardComponent<?>> settings, float height, float layoutHeight) {
    }

    private static final class ScrollSnapshot {
        private float current;
        private float target;

        private ScrollSnapshot() {
        }
    }
}

