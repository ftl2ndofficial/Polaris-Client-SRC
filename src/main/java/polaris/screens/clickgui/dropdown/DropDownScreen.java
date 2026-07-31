package polaris.screens.clickgui.dropdown;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;
import polaris.IMinecraft;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.ModuleManager;
import polaris.manager.Manager;
import polaris.screens.clickgui.ClickGuiOpenEffects;
import polaris.screens.clickgui.dropdown.DropDownCategoryPanel;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.sounds.SoundManager;

public class DropDownScreen
extends Screen
implements IMinecraft {
    public static final DropDownScreen INSTANCE = new DropDownScreen();
    private static final float PANEL_WIDTH = 80.0f;
    private static final float PANEL_HEIGHT = 200.0f;
    private static final float PANEL_SPACING = 5.0f;
    private final List<DropDownCategoryPanel> panels = new ArrayList<DropDownCategoryPanel>();
    private static final long ANIM_DURATION_MS = 280L;
    private long animStartMs = 0L;
    private boolean wasClosing = false;
    private final StringBuilder searchBuffer = new StringBuilder();
    private boolean searchFocused = true;
    private float searchAnim = 0.0f;
    private static final float SEARCH_BAR_WIDTH = 110.0f;
    private static final float SEARCH_BAR_HEIGHT = 16.0f;
    private boolean closing;
    private float autoScale = 1.0f;
    private int lastMouseX;
    private int lastMouseY;
    private float lastDelta;
    private float openYaw;
    private float openPitch;
    private float contentScale = 1.0f;
    private float openCamX;
    private float openCamY;

    public DropDownScreen() {
        super((Text)Text.literal((String)"DropDown"));
    }

    public void openGui() {
        this.closing = false;
        this.wasClosing = false;
        this.animStartMs = System.currentTimeMillis();
        float[] look = ClickGuiOpenEffects.captureLook();
        this.openYaw = look[0];
        this.openPitch = look[1];
        ClickGuiOpenEffects.onGuiOpening();
        for (DropDownCategoryPanel panel : this.panels) {
            panel.resetForOpen();
        }
        this.searchBuffer.setLength(0);
        this.searchFocused = false;
        this.searchAnim = 0.0f;
        if (mc != null) {
            mc.setScreen((Screen)this);
        }
        SoundManager.playSoundDirect(SoundManager.SLIDER, 1.0f, 1.0f);
    }

    public boolean isClosing() {
        return this.closing;
    }

    protected void init() {
        super.init();
        this.rebuildPanelLayout();
    }

    private void rebuildPanelLayout() {
        List<ModuleCategory> categories = this.getDropdownCategories();
        int vw = Render2D.getFixedScaledWidth();
        int vh = Render2D.getFixedScaledHeight();
        float totalWidth = (float)categories.size() * 80.0f + (float)Math.max(0, categories.size() - 1) * 5.0f;
        float widthScale = (float)vw * 0.95f / Math.max(totalWidth, 1.0f);
        float heightScale = (float)vh * 0.92f / Math.max(200.0f, 1.0f);
        this.autoScale = Math.min(1.0f, Math.min(widthScale, heightScale));
        this.autoScale = Math.max(0.5f, this.autoScale);
        float startX = ((float)vw - totalWidth) / 2.0f;
        float y = ((float)vh - 200.0f) / 2.0f;
        if (this.panels.size() == categories.size()) {
            for (int i = 0; i < categories.size(); ++i) {
                DropDownCategoryPanel panel = this.panels.get(i);
                if (panel.getCategory() != categories.get(i)) {
                    this.rebuildPanelsFromScratch(categories, startX, y);
                    return;
                }
                float x = startX + (float)i * 85.0f;
                panel.updateLayout(x, y);
            }
            return;
        }
        this.rebuildPanelsFromScratch(categories, startX, y);
    }

    private void rebuildPanelsFromScratch(List<ModuleCategory> categories, float startX, float y) {
        this.panels.clear();
        for (int i = 0; i < categories.size(); ++i) {
            float x = startX + (float)i * 85.0f;
            DropDownCategoryPanel panel = new DropDownCategoryPanel(this, categories.get(i), i, x, y, 80.0f, 200.0f);
            this.panels.add(panel);
        }
    }

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        float anim;
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;
        this.lastDelta = delta;
        long now = System.currentTimeMillis();
        if (this.closing != this.wasClosing) {
            this.animStartMs = now;
            this.wasClosing = this.closing;
        }
        long elapsed = now - this.animStartMs;
        float t = MathHelper.clamp((float)((float)elapsed / 280.0f), (float)0.0f, (float)1.0f);
        float eased = 1.0f - (1.0f - t) * (1.0f - t);
        if (this.closing) {
            anim = 1.0f - eased;
            if (t >= 1.0f) {
                this.closing = false;
                if (DropDownScreen.mc.currentScreen == this) {
                    mc.setScreen(null);
                }
                return;
            }
        } else {
            anim = eased;
        }
        int vw = Render2D.getFixedScaledWidth();
        int vh = Render2D.getFixedScaledHeight();
        float openScale = ClickGuiOpenEffects.openScale(anim);
        this.contentScale = this.autoScale * openScale;
        this.openCamX = ClickGuiOpenEffects.cameraOffsetX(this.openYaw);
        this.openCamY = ClickGuiOpenEffects.cameraOffsetY(this.openPitch);
        Render2D.beginFrame(context);
        this.renderBackgroundBlur(context, vw, vh, anim);
        Render2D.flush();
        float cx = (float)vw / 2.0f;
        float cy = (float)vh / 2.0f;
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(this.openCamX, this.openCamY);
        context.getMatrices().translate(cx, cy);
        context.getMatrices().scale(this.contentScale, this.contentScale);
        context.getMatrices().translate(-cx, -cy);
        Render2D.beginFrame(context);
        float pmx = (float)ClickGuiOpenEffects.unprojectX(mouseX, this.openCamX, cx, this.contentScale);
        float pmy = (float)ClickGuiOpenEffects.unprojectY(mouseY, this.openCamY, cy, this.contentScale);
        String query = this.searchBuffer.toString();
        for (DropDownCategoryPanel panel : this.panels) {
            panel.setSearchQuery(query);
            panel.render(context, (int)pmx, (int)pmy, this.lastDelta, anim);
        }
        Render2D.flush();
        context.getMatrices().popMatrix();
        Render2D.beginFrame(context);
        this.renderSearchBar(context, mouseX, mouseY, anim);
        Render2D.flush();
    }

    private void renderBackgroundBlur(DrawContext context, int vw, int vh, float anim) {
        if (ClickGuiOpenEffects.openDarknessEnabled()) {
            ClickGuiOpenEffects.renderDarkness(anim, vw, vh);
            Render2D.blur(0.0f, 0.0f, vw, vh, 0.0f, 18.0f, 1.0f, new Color(255, 255, 255, Math.round(35.0f * anim)).getRGB());
        } else {
            float intensity = 0.35f * anim;
            if (intensity > 0.01f) {
                Render2D.blur(0.0f, 0.0f, vw, vh, 0.0f, 12.0f, 1.0f, new Color(255, 255, 255, Math.round(22.0f * intensity)).getRGB());
            }
        }
    }

    private double panelMouseX(double screenX) {
        int vw = Render2D.getFixedScaledWidth();
        return ClickGuiOpenEffects.unprojectX(screenX, this.openCamX, (float)vw / 2.0f, this.contentScale);
    }

    private double panelMouseY(double screenY) {
        int vh = Render2D.getFixedScaledHeight();
        return ClickGuiOpenEffects.unprojectY(screenY, this.openCamY, (float)vh / 2.0f, this.contentScale);
    }

    private void renderSearchBar(DrawContext context, float pmx, float pmy, float anim) {
        this.searchAnim = MathHelper.lerp((float)0.18f, (float)this.searchAnim, (float)anim);
        int vw = Render2D.getFixedScaledWidth();
        int vh = Render2D.getFixedScaledHeight();
        float barX = ((float)vw - 110.0f) / 2.0f;
        float barY = (float)vh - 16.0f - 20.0f;
        float yOffset = (1.0f - this.searchAnim) * 12.0f;
        float bx = barX;
        float by = barY + yOffset;
        int bgAlpha = (int)(220.0f * this.searchAnim);
        Render2D.blur(bx, by, 110.0f, 16.0f, 5.0f, 22.0f, 1.2f, new Color(15, 15, 18, bgAlpha).getRGB());
        Render2D.outline(bx, by, 110.0f, 16.0f, 5.0f, 0.5f, new Color(60, 70, 90, (int)(180.0f * this.searchAnim)).getRGB());
        float iconSize = 7.0f;
        float iconX = bx + 6.0f;
        float iconY = by + (16.0f - iconSize) / 2.0f;
        Render2D.text(FontType.GUI_ICONS, "Q", iconX, iconY, iconSize, new Color(170, 170, 180, (int)(255.0f * this.searchAnim)).getRGB());
        Object shown = this.searchBuffer.toString();
        boolean empty = ((String)shown).isEmpty();
        if (empty) {
            shown = "\u041f\u043e\u0438\u0441\u043a...";
        }
        if (this.searchFocused && !empty && System.currentTimeMillis() % 1000L < 500L) {
            shown = this.searchBuffer.toString() + "|";
        }
        int textColor = empty ? new Color(140, 140, 150, (int)(255.0f * this.searchAnim)).getRGB() : new Color(225, 225, 230, (int)(255.0f * this.searchAnim)).getRGB();
        float textSize = 6.0f;
        float textY = by + (16.0f - textSize) / 2.0f - 0.5f;
        Render2D.text(FontType.SEMIBOLD, (String)shown, iconX + iconSize + 4.0f, textY, textSize, textColor);
        if (!this.searchBuffer.isEmpty()) {
            float clearW = 10.0f;
            float clearX = bx + 110.0f - clearW - 4.0f;
            float clearY = by + (16.0f - clearW) / 2.0f;
            Render2D.text(FontType.SEMIBOLD, "x", clearX + 3.0f, clearY + 1.0f, 7.0f, new Color(170, 170, 180, (int)(255.0f * this.searchAnim)).getRGB());
        }
    }

    private boolean searchBarHit(double mx, double my) {
        int vw = Render2D.getFixedScaledWidth();
        int vh = Render2D.getFixedScaledHeight();
        float barX = ((float)vw - 110.0f) / 2.0f;
        float barY = (float)vh - 16.0f - 20.0f;
        return mx >= (double)barX && mx <= (double)(barX + 110.0f) && my >= (double)barY && my <= (double)(barY + 16.0f);
    }

    private boolean clearButtonHit(double mx, double my) {
        if (this.searchBuffer.isEmpty()) {
            return false;
        }
        int vw = Render2D.getFixedScaledWidth();
        int vh = Render2D.getFixedScaledHeight();
        float barX = ((float)vw - 110.0f) / 2.0f;
        float barY = (float)vh - 16.0f - 20.0f;
        float clearW = 10.0f;
        float clearX = barX + 110.0f - clearW - 4.0f;
        float clearY = barY + (16.0f - clearW) / 2.0f;
        return mx >= (double)clearX && mx <= (double)(clearX + clearW) && my >= (double)clearY && my <= (double)(clearY + clearW);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        if (this.closing) {
            return false;
        }
        if (event.button() == 0) {
            if (this.clearButtonHit(event.comp_4798(), event.comp_4799())) {
                this.searchBuffer.setLength(0);
                this.searchFocused = true;
                return true;
            }
            if (this.searchBarHit(event.comp_4798(), event.comp_4799())) {
                this.searchFocused = true;
                return true;
            }
            this.searchFocused = false;
        }
        double mx = this.panelMouseX(event.comp_4798());
        double my = this.panelMouseY(event.comp_4799());
        for (DropDownCategoryPanel panel : this.panels) {
            if (!panel.mouseClicked(mx, my, event.button())) continue;
            return true;
        }
        return super.mouseClicked(event, doubled);
    }

    public boolean mouseReleased(Click event) {
        double mx = this.panelMouseX(event.comp_4798());
        double my = this.panelMouseY(event.comp_4799());
        for (DropDownCategoryPanel panel : this.panels) {
            panel.mouseReleased(mx, my, event.button());
        }
        return super.mouseReleased(event);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        double mx = this.panelMouseX(mouseX);
        double my = this.panelMouseY(mouseY);
        for (DropDownCategoryPanel panel : this.panels) {
            if (!panel.mouseScrolled(mx, my, verticalAmount)) continue;
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    public boolean keyPressed(KeyInput event) {
        boolean anyBinding = false;
        for (DropDownCategoryPanel panel : this.panels) {
            if (!panel.isBinding()) continue;
            anyBinding = true;
            break;
        }
        if (anyBinding) {
            for (DropDownCategoryPanel panel : this.panels) {
                if (!panel.keyPressed(event.comp_4795(), event.comp_4796(), event.comp_4797())) continue;
                return true;
            }
            return true;
        }
        if (event.comp_4795() == 256) {
            if (this.searchFocused && !this.searchBuffer.isEmpty()) {
                this.searchBuffer.setLength(0);
                return true;
            }
            if (this.closing) {
                if (mc != null) {
                    mc.setScreen(null);
                }
                return true;
            }
            this.close();
            return true;
        }
        if (this.searchFocused && event.comp_4795() == 259) {
            if (this.searchBuffer.length() > 0) {
                this.searchBuffer.deleteCharAt(this.searchBuffer.length() - 1);
                this.playTypingSound();
            }
            return true;
        }
        for (DropDownCategoryPanel panel : this.panels) {
            if (!panel.keyPressed(event.comp_4795(), event.comp_4796(), event.comp_4797())) continue;
            return true;
        }
        return super.keyPressed(event);
    }

    public boolean charTyped(CharInput event) {
        char c;
        for (DropDownCategoryPanel panel : this.panels) {
            if (!panel.charTyped((char)event.comp_4793())) continue;
            return true;
        }
        if (this.searchFocused && ((c = (char)event.comp_4793()) >= ' ' && c < '\u007f' || c >= '\u0400' && c <= '\u04ff')) {
            if (this.searchBuffer.length() < 32) {
                this.searchBuffer.append(c);
                this.playTypingSound();
            }
            return true;
        }
        return super.charTyped(event);
    }

    private void playTypingSound() {
        float pitch = 0.92f + (float)Math.random() * 0.16f;
        SoundManager.playSoundDirect(SoundManager.SEARCH_TYPING, 0.6f, pitch);
    }

    public boolean shouldPause() {
        return false;
    }

    public void close() {
        if (!this.closing) {
            this.close();
        }
    }

    public void close() {
        if (!this.closing) {
            this.closing = true;
            this.animStartMs = System.currentTimeMillis();
            ClickGuiOpenEffects.onGuiClosing();
            SoundManager.playSoundDirect(SoundManager.SLIDER, 0.7f, 0.7f);
            for (DropDownCategoryPanel panel : this.panels) {
                panel.persistState();
            }
        }
    }

    public List<Module> getModulesForCategory(ModuleCategory category) {
        ModuleManager manager = Manager.getModules();
        if (manager == null) {
            return List.of();
        }
        ArrayList<Module> result = new ArrayList<Module>();
        for (Module module : manager.getByCategory(category)) {
            if (module.isHidden()) continue;
            result.add(module);
        }
        return result;
    }

    private List<ModuleCategory> getDropdownCategories() {
        ArrayList<ModuleCategory> result = new ArrayList<ModuleCategory>();
        for (ModuleCategory category : ModuleCategory.values()) {
            result.add(category);
        }
        return result;
    }

    public String getCategoryIcon(ModuleCategory category) {
        return category.icon();
    }

    public String getCategoryLabel(ModuleCategory category) {
        return category.getDisplayName();
    }
}

