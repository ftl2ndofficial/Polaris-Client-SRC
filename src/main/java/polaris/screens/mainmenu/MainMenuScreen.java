package polaris.screens.mainmenu;

import com.mojang.authlib.GameProfile;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.entity.player.SkinTextures;
import polaris.screens.mainmenu.CustomMultiplayerScreen;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.render.ui.gif.GifRenderer;
import polaris.utils.render.ui.gif.MainMenuGifPreloader;

public final class MainMenuScreen
extends Screen {
    private static final float REF_W = 960.0f;
    private static final float REF_H = 540.0f;
    private static final float BASE_BTN_H = 26.0f;
    private static final float BASE_BTN_GAP = 6.0f;
    private static final float BASE_BTN_R = 7.0f;
    private static final float BASE_PRIMARY_W = 210.0f;
    private static final float BASE_ROW_BTN_W = 64.0f;
    private static final float MAX_PRIMARY_FRAC = 0.28f;
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private GifRenderer backgroundGif;
    private final List<MenuButton> buttons = new ArrayList<MenuButton>();
    private float contentX;
    private float contentY;
    private float uiScale = 1.0f;
    private float lastDw = -1.0f;
    private float lastDh = -1.0f;
    private Supplier<SkinTextures> skinLookup;
    private String cachedPlayerName = "Player";

    public MainMenuScreen() {
        super((Text)Text.literal((String)"Main Menu"));
    }

    protected void init() {
        super.init();
        this.backgroundGif = MainMenuGifPreloader.background();
        if (this.backgroundGif != null && !this.backgroundGif.isReady() && !this.backgroundGif.isFailed()) {
            this.backgroundGif.ensureLoaded();
        }
        this.ensureSkinLookup();
        this.rebuildButtons();
    }

    public void removed() {
        super.removed();
    }

    public void close() {
    }

    private float designW() {
        return Render2D.getFixedScaledWidth();
    }

    private float designH() {
        return Render2D.getFixedScaledHeight();
    }

    private float mx(double guiX) {
        return (float)Render2D.guiToFixed(guiX);
    }

    private float my(double guiY) {
        return (float)Render2D.guiToFixed(guiY);
    }

    private float computeUiScale(float dw, float dh) {
        float s = Math.min(dw / 960.0f, dh / 540.0f);
        return Math.max(0.7f, Math.min(s, 1.2f));
    }

    private void ensureSkinLookup() {
        this.cachedPlayerName = this.playerName();
        try {
            Session user = this.mc.getSession();
            if (user == null) {
                this.skinLookup = DefaultSkinHelper::getSteve;
                return;
            }
            UUID uuid = user.getUuidOrNull();
            String name = user.getUsername() != null ? user.getUsername() : "Player";
            GameProfile profile = new GameProfile(uuid, name);
            this.skinLookup = this.mc.getSkinProvider().supplySkinTextures(profile, true);
        }
        catch (Throwable t) {
            this.skinLookup = DefaultSkinHelper::getSteve;
        }
    }

    private void rebuildButtons() {
        this.buttons.clear();
        float dw = this.designW();
        float dh = this.designH();
        this.uiScale = this.computeUiScale(dw, dh);
        this.lastDw = dw;
        this.lastDh = dh;
        float s = this.uiScale;
        float btnH = 26.0f * s;
        float gap = 6.0f * s;
        float primaryW = Math.min(210.0f * s, dw * 0.28f);
        primaryW = Math.max(primaryW, 150.0f * s);
        this.contentX = Math.max(28.0f * s, dw * 0.065f);
        this.contentY = dh * 0.28f;
        float y = this.contentY + 66.0f * s;
        this.buttons.add(new MenuButton("multi", "\u041c\u043d\u043e\u0433\u043e\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u0435\u043b\u044c\u0441\u043a\u0430\u044f \u0438\u0433\u0440\u0430", this.contentX, y, primaryW, btnH, true, true, false));
        this.buttons.add(new MenuButton("single", "\u041e\u0434\u0438\u043d\u043e\u0447\u043d\u0430\u044f \u0438\u0433\u0440\u0430", this.contentX, y += btnH + gap, primaryW, btnH, false, true, false));
        this.buttons.add(new MenuButton("account", "\u0421\u043c\u0435\u043d\u0438\u0442\u044c \u0430\u043a\u043a\u0430\u0443\u043d\u0442", this.contentX, y += btnH + gap, primaryW, btnH, false, true, true));
        float smallW = 64.0f * s;
        float smallH = Math.max(18.0f, btnH - 2.0f * s);
        float rowGap = 5.0f * s;
        this.buttons.add(new MenuButton("options", "\u041e\u043f\u0446\u0438\u0438", this.contentX, y += btnH + gap + 2.0f * s, smallW + 8.0f * s, smallH, false, false, false));
        this.buttons.add(new MenuButton("quit", "\u0412\u044b\u0445\u043e\u0434", this.contentX + smallW + 8.0f * s + rowGap, y, smallW, smallH, false, false, false));
    }

    public void render(DrawContext g, int mouseX, int mouseY, float partialTick) {
        float dw = this.designW();
        float dh = this.designH();
        float fmx = this.mx(mouseX);
        float fmy = this.my(mouseY);
        if (this.buttons.isEmpty() || Math.abs(dw - this.lastDw) > 0.5f || Math.abs(dh - this.lastDh) > 0.5f) {
            this.rebuildButtons();
        }
        Render2D.beginFrame(g);
        Render2D.rect(0.0f, 0.0f, dw, dh, 0.0f, ColorUtil.rgba(6, 8, 12, 255));
        if (this.backgroundGif != null) {
            this.backgroundGif.renderCover(0.0f, 0.0f, dw, dh, ColorUtil.rgba(255, 255, 255, 255));
        }
        Render2D.rect(0.0f, 0.0f, dw * 0.52f, dh, 0.0f, ColorUtil.rgba(0, 0, 0, 125), ColorUtil.rgba(0, 0, 0, 0), ColorUtil.rgba(0, 0, 0, 0), ColorUtil.rgba(0, 0, 0, 135));
        Render2D.rect(0.0f, dh - 64.0f * this.uiScale, dw, 64.0f * this.uiScale, 0.0f, ColorUtil.rgba(0, 0, 0, 80));
        this.renderAccountChip();
        this.renderHero();
        this.renderButtons(fmx, fmy);
        this.renderFooter();
        Render2D.flush();
    }

    private void renderAccountChip() {
        String name = this.playerName();
        float s = this.uiScale;
        float pillX = 16.0f * s;
        float pillY = 12.0f * s;
        float pillH = 20.0f * s;
        float face = 14.0f * s;
        float nameSize = 7.5f * s;
        float nameW = Render2D.textWidth(FontType.SEMIBOLD, name, nameSize);
        float pillW = 7.0f * s + face + 6.0f * s + nameW + 10.0f * s;
        Render2D.rect(pillX, pillY, pillW, pillH, pillH * 0.5f, ColorUtil.rgba(0, 0, 0, 70));
        Render2D.outline(pillX, pillY, pillW, pillH, pillH * 0.5f, 0.5f, ColorUtil.rgba(255, 255, 255, 18));
        float faceX = pillX + 3.0f * s;
        float faceY = pillY + (pillH - face) * 0.5f;
        this.drawPlayerHead(faceX, faceY, face);
        Render2D.text(FontType.SEMIBOLD, name, faceX + face + 5.0f * s, pillY + (pillH - nameSize) * 0.48f, nameSize, ColorUtil.rgba(220, 222, 230, 240));
    }

    private void renderHero() {
        String name = this.playerName().toUpperCase(Locale.ROOT);
        float s = this.uiScale;
        float x = this.contentX;
        float y = this.contentY;
        Render2D.text(FontType.SEMIBOLD, "\u0414\u0410\u0412\u041d\u041e \u041d\u0415 \u0412\u0418\u0414\u0415\u041b\u0418\u0421\u042c, " + name + " !", x, y, 6.0f * s, ColorUtil.rgba(130, 160, 255, 210));
        Render2D.text(FontType.SEMIBOLD, "\u041f\u0440\u0438\u0432\u0435\u0442\u0441\u0442\u0432\u0443\u0435\u043c \u0442\u0435\u0431\u044f \u0432", x, y += 12.0f * s, 14.5f * s, ColorUtil.rgba(245, 246, 250, 255));
        Render2D.text(FontType.SEMIBOLD, "Polaris Client!", x, y += 17.0f * s, 16.0f * s, ColorUtil.rgba(255, 255, 255, 255));
        Render2D.text(FontType.REGULARNEW, "\u0415\u0441\u0442\u044c \u043f\u043b\u0430\u043d \u0438\u043b\u0438 \u0434\u043e\u0432\u0435\u0440\u0438\u043c\u0441\u044f \u0441\u043b\u0443\u0447\u0430\u0439\u043d\u043e\u043c\u0443 \u043d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u044e?", x, y += 20.0f * s, 7.5f * s, ColorUtil.rgba(175, 178, 188, 200));
    }

    private void renderButtons(float mx, float my) {
        float s = this.uiScale;
        float radius = 7.0f * s;
        for (MenuButton b : this.buttons) {
            float size;
            int tint;
            float blurR;
            boolean hov = b.contains(mx, my);
            float f = blurR = hov ? 22.0f : 18.0f;
            if (b.primary) {
                tint = hov ? ColorUtil.rgba(100, 120, 245, 95) : ColorUtil.rgba(90, 110, 230, 72);
                Render2D.blur(b.x, b.y, b.w, b.h, radius, blurR, 1.1f, tint);
                Render2D.rect(b.x, b.y, b.w, b.h, radius, hov ? ColorUtil.rgba(120, 140, 255, 38) : ColorUtil.rgba(100, 120, 240, 22));
                Render2D.outline(b.x, b.y, b.w, b.h, radius, 0.65f, ColorUtil.rgba(180, 195, 255, hov ? 90 : 55));
                size = 9.0f * s;
                Render2D.text(FontType.SEMIBOLD, b.label, b.x + 12.0f * s, b.y + (b.h - size) * 0.48f, size, ColorUtil.rgba(255, 255, 255, 255));
                float chevron = 11.0f * s;
                Render2D.rect(b.x + b.w - 20.0f * s, b.y + (b.h - chevron) * 0.5f, chevron, chevron, 3.5f * s, ColorUtil.rgba(255, 255, 255, 40));
                continue;
            }
            tint = hov ? ColorUtil.rgba(255, 255, 255, 48) : ColorUtil.rgba(0, 0, 0, 55);
            Render2D.blur(b.x, b.y, b.w, b.h, radius, blurR, 1.1f, tint);
            Render2D.rect(b.x, b.y, b.w, b.h, radius, hov ? ColorUtil.rgba(255, 255, 255, 18) : ColorUtil.rgba(0, 0, 0, 28));
            Render2D.outline(b.x, b.y, b.w, b.h, radius, 0.6f, ColorUtil.rgba(255, 255, 255, hov ? 55 : 28));
            size = (b.wide ? 9.0f : 8.0f) * s;
            float textPadLeft = 12.0f * s;
            if (b.showHead) {
                float face = Math.min(14.0f * s, b.h - 8.0f * s);
                float faceX = b.x + b.w - face - 8.0f * s;
                float faceY = b.y + (b.h - face) * 0.5f;
                this.drawPlayerHead(faceX, faceY, face);
            }
            float tw = Render2D.textWidth(FontType.SEMIBOLD, b.label, size);
            float tx = b.wide ? b.x + textPadLeft : b.x + (b.w - tw) * 0.5f;
            Render2D.text(FontType.SEMIBOLD, b.label, tx, b.y + (b.h - size) * 0.48f, size, ColorUtil.rgba(235, 237, 242, 245));
        }
    }

    private void renderFooter() {
        float dh = this.designH();
        float s = this.uiScale;
        float x = this.contentX;
        float y = dh - 52.0f * s;
        Render2D.rect(x, y, 6.0f * s, 6.0f * s, 3.0f * s, ColorUtil.rgba(70, 210, 120, 255));
        Render2D.text(FontType.SEMIBOLD, "ALL SYSTEMS OPERATIONAL", x + 10.0f * s, y - 0.5f * s, 6.5f * s, ColorUtil.rgba(90, 200, 130, 220));
        Render2D.text(FontType.REGULARNEW, "\u041f\u0440\u043e\u0434\u0443\u043a\u0442\u044b Polaris Client \u043d\u0435 \u0441\u0432\u044f\u0437\u0430\u043d\u044b \u0441 Mojang \u0438 Microsoft.", x, y += 12.0f * s, 6.5f * s, ColorUtil.rgba(140, 144, 155, 170));
        Render2D.text(FontType.REGULARNEW, "\u041d\u0435 \u044f\u0432\u043b\u044f\u0435\u0442\u0441\u044f \u043e\u0444\u0438\u0446\u0438\u0430\u043b\u044c\u043d\u044b\u043c \u043f\u0440\u043e\u0434\u0443\u043a\u0442\u043e\u043c Minecraft.", x, y += 10.0f * s, 6.5f * s, ColorUtil.rgba(140, 144, 155, 150));
        if (this.backgroundGif != null && this.backgroundGif.isLoading()) {
            Render2D.text(FontType.REGULARNEW, "Loading background\u2026", x, dh - 16.0f * s, 7.0f * s, ColorUtil.rgba(180, 184, 195, 170));
        } else if (this.backgroundGif != null && this.backgroundGif.isFailed()) {
            Render2D.text(FontType.REGULARNEW, "GIF: " + this.backgroundGif.failReason(), x, dh - 16.0f * s, 7.0f * s, ColorUtil.rgba(220, 120, 120, 200));
        }
    }

    private String playerName() {
        try {
            if (this.mc.getSession() != null && this.mc.getSession().getUsername() != null && !this.mc.getSession().getUsername().isBlank()) {
                return this.mc.getSession().getUsername();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return this.cachedPlayerName != null ? this.cachedPlayerName : "Player";
    }

    private void drawPlayerHead(float x, float y, float size) {
        float radius = Math.max(2.5f, size * 0.22f);
        try {
            Identifier path;
            SkinTextures skin;
            if (this.mc.player != null) {
                String texture = this.mc.player.getSkin().comp_1626().comp_3627().toString();
                this.drawSkinFace(texture, x, y, size, radius);
                return;
            }
            if (this.skinLookup == null) {
                this.ensureSkinLookup();
            }
            if (this.skinLookup != null && (skin = this.skinLookup.get()) != null && skin.comp_1626() != null && (path = skin.comp_1626().comp_3627()) != null) {
                this.drawSkinFace(path.toString(), x, y, size, radius);
                return;
            }
            try {
                SkinTextures def;
                UUID uuid = this.mc.getSession() != null ? this.mc.getSession().getUuidOrNull() : null;
                SkinTextures skinTextures2 = def = uuid != null ? DefaultSkinHelper.getSkinTextures((UUID)uuid) : DefaultSkinHelper.getSteve();
                if (def != null && def.comp_1626() != null) {
                    this.drawSkinFace(def.comp_1626().comp_3627().toString(), x, y, size, radius);
                    return;
                }
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Render2D.rect(x, y, size, size, radius, ColorUtil.rgba(50, 54, 64, 230));
    }

    private void drawSkinFace(String texture, float x, float y, float size, float radius) {
        int col = ColorUtil.rgba(255, 255, 255, 255);
        Render2D.imageUvNearest(texture, x, y, size, size, radius, 0.8f, 0.125f, 0.125f, 0.25f, 0.25f, col);
        Render2D.imageUvNearest(texture, x, y, size, size, radius, 0.8f, 0.625f, 0.125f, 0.75f, 0.25f, col);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        if (event.button() != 0) {
            return super.mouseClicked(event, doubled);
        }
        float mx = this.mx(event.comp_4798());
        float my = this.my(event.comp_4799());
        for (MenuButton b : this.buttons) {
            if (!b.contains(mx, my)) continue;
            this.onButton(b.id);
            return true;
        }
        return super.mouseClicked(event, doubled);
    }

    private void onButton(String id) {
        switch (id) {
            case "multi": {
                this.mc.setScreen((Screen)new CustomMultiplayerScreen(this));
                break;
            }
            case "single": {
                this.mc.setScreen((Screen)new SelectWorldScreen((Screen)this));
                break;
            }
            case "options": {
                this.mc.setScreen((Screen)new OptionsScreen((Screen)this, this.mc.options));
                break;
            }
            case "account": {
                this.openAccountSwitcher();
                break;
            }
            case "quit": {
                this.mc.scheduleStop();
                break;
            }
        }
    }

    private void openAccountSwitcher() {
        try {
            Class<?> cls = Class.forName("ru.vidtu.ias.screen.AccountScreen");
            Constructor<?> ctor = cls.getConstructor(Screen.class);
            Object screen = ctor.newInstance(new Object[]{this});
            if (screen instanceof Screen) {
                Screen s = (Screen)screen;
                this.mc.setScreen(s);
                return;
            }
        }
        catch (ClassNotFoundException cls) {
        }
        catch (Throwable t) {
            t.printStackTrace();
        }
        this.mc.setScreen((Screen)new CustomMultiplayerScreen(this));
    }

    public boolean shouldPause() {
        return false;
    }

    public boolean shouldCloseOnEsc() {
        return false;
    }

    private static final class MenuButton {
        final String id;
        final String label;
        final float x;
        final float y;
        final float w;
        final float h;
        final boolean primary;
        final boolean wide;
        final boolean showHead;

        MenuButton(String id, String label, float x, float y, float w, float h, boolean primary, boolean wide, boolean showHead) {
            this.id = id;
            this.label = label;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.primary = primary;
            this.wide = wide;
            this.showHead = showHead;
        }

        boolean contains(float mx, float my) {
            return mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + this.h;
        }
    }
}

