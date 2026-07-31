package polaris.screens.mainmenu.loading;

import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import polaris.screens.mainmenu.MainMenuScreen;
import polaris.screens.mainmenu.loading.AssetsLoader;
import polaris.screens.mainmenu.loading.ForwardAnim;
import polaris.screens.mainmenu.loading.LoadingStage;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;

public final class LoadingScreen
extends Screen {
    public static boolean LOADED;
    public static boolean FINISH;
    public static boolean COMPLETED;
    private static final int FIRST;
    private static final int SECOND;
    private static final int TEXT;
    private static final int TEXT_SECOND;
    private static final int THIRD;
    private final ForwardAnim bgAnim = new ForwardAnim().duration(700).ease(ForwardAnim.Ease.BOTH_SINE);
    private final ForwardAnim showBgAnim = new ForwardAnim().duration(650).ease(ForwardAnim.Ease.BOTH_SINE);
    private final ForwardAnim showingAnim = new ForwardAnim().duration(420).ease(ForwardAnim.Ease.OUT_CIRC);
    private final ForwardAnim logoAnim = new ForwardAnim().duration(420).ease(ForwardAnim.Ease.OUT_CIRC);
    private final AssetsLoader assetsLoader = new AssetsLoader();
    private final SmoothScroll yAnim = new SmoothScroll();
    private boolean start;
    private boolean hello;
    private boolean finishHold;
    private long finishAtMs;
    private float spinTicks;

    public LoadingScreen() {
        super((Text)Text.literal((String)"\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430"));
        FINISH = false;
        LoadingStage.resetAll();
    }

    protected void init() {
        super.init();
        LOADED = true;
    }

    public void tick() {
        super.tick();
        this.spinTicks += 1.0f;
        if (this.start && !this.assetsLoader.isFinished()) {
            this.assetsLoader.tick();
        }
    }

    public void render(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
        float dw = Render2D.getFixedScaledWidth();
        float dh = Render2D.getFixedScaledHeight();
        boolean fadingOut = false;
        if (FINISH) {
            if (!this.finishHold) {
                this.finishHold = true;
                this.finishAtMs = System.currentTimeMillis();
            }
            fadingOut = System.currentTimeMillis() - this.finishAtMs > 650L;
        }
        this.bgAnim.setForward(!fadingOut);
        this.showBgAnim.setForward(this.bgAnim.get() > 0.7f && !fadingOut);
        this.showingAnim.setForward(this.showBgAnim.isForward() && this.showBgAnim.get() > 0.8f && !fadingOut);
        this.logoAnim.setForward(this.showingAnim.finished() && !fadingOut);
        if (this.start && !this.assetsLoader.isFinished()) {
            this.assetsLoader.tick();
        }
        Render2D.beginFrame(graphics);
        float bg = this.bgAnim.get();
        Render2D.rect(0.0f, 0.0f, dw, dh, 0.0f, ColorUtil.withAlpha(FIRST, Math.round(255.0f * Math.max(bg, FINISH ? bg : 1.0f))));
        if (bg > 0.7f) {
            float left;
            if (!this.start && this.logoAnim.finished()) {
                this.assetsLoader.start();
                this.start = true;
            }
            int i = 0;
            for (LoadingStage stage : LoadingStage.values()) {
                if (stage == LoadingStage.current && LoadingStage.afterReady.finished(300.0)) {
                    this.yAnim.animateTo((float)i * 60.0f);
                }
                ++i;
            }
            this.yAnim.update();
            float summ = this.yAnim.get();
            float logo = this.logoAnim.get();
            float offY = LoadingScreen.lerp((float)(-LoadingStage.values().length) * 50.0f - 20.0f, dh / 2.0f, logo);
            float iconX = left = dw / 2.0f - dw / 7.0f;
            float textX = left + 18.0f;
            float titleSize = 13.5f;
            float detailSize = 9.5f;
            for (LoadingStage stage : LoadingStage.values()) {
                float readyA;
                float waitA;
                float active = stage.getActiveAnim().get();
                float ready = stage.getReadyAnim().get();
                float rowY = offY - summ;
                LoadingScreen.text(stage.getTitle(), textX, rowY, titleSize, ColorUtil.withAlpha(TEXT, Math.round(255.0f * logo)));
                String detail = stage.getStage();
                if (detail != null && !detail.isEmpty()) {
                    LoadingScreen.text(detail, textX, rowY + 12.0f, detailSize, ColorUtil.withAlpha(TEXT_SECOND, Math.round(255.0f * logo * active)));
                }
                float iconY = rowY + 1.0f;
                float idleA = logo * (1.0f - active);
                if (idleA > 0.02f) {
                    Render2D.rect(iconX + 2.0f, iconY + 2.0f, 10.0f, 10.0f, 5.0f, ColorUtil.withAlpha(SECOND, Math.round(255.0f * idleA)));
                }
                if ((waitA = logo * active * (1.0f - ready)) > 0.02f) {
                    this.drawWaitIcon(iconX, iconY - 1.0f, waitA);
                }
                if ((readyA = logo * ready) > 0.02f) {
                    this.drawSuccessIcon(iconX, iconY - 1.0f, readyA);
                }
                offY += 30.0f + 30.0f * active;
            }
            int c = ColorUtil.withAlpha(FIRST, Math.round(255.0f * logo));
            int c0 = ColorUtil.withAlpha(FIRST, 0);
            float q = dh / 4.0f;
            Render2D.rect(0.0f, 0.0f, dw, q, 0.0f, c);
            Render2D.rect(0.0f, dh - q, dw, q, 0.0f, c);
            Render2D.rect(0.0f, q - 1.0f, dw, q, 0.0f, c, c, c0, c0);
            Render2D.rect(0.0f, dh / 2.0f + 1.0f, dw, q, 0.0f, c0, c0, c, c);
            this.drawGrid(dw, dh, bg * 0.1f);
        }
        Render2D.flush();
        if (this.bgAnim.finished(false)) {
            MinecraftClient mc;
            if (!this.hello) {
                this.hello = true;
                COMPLETED = true;
            }
            if ((mc = MinecraftClient.getInstance()) != null) {
                mc.setScreen((Screen)new MainMenuScreen());
            }
        }
    }

    private void drawWaitIcon(float x, float y, float anim) {
        float size = 9.0f;
        float ox = x + 3.0f;
        float oy = y + 3.5f;
        float thickness = 1.4f;
        float rot = this.spinTicks * 8.0f % 360.0f;
        Render2D.arc(ox, oy, size, thickness, 360.0f, 0.0f, ColorUtil.rgba(220, 220, 220, Math.round(255.0f * anim * 0.3f)));
        Render2D.arc(ox, oy, size, thickness, 110.0f, rot, ColorUtil.rgba(255, 255, 255, Math.round(255.0f * anim)));
    }

    private void drawSuccessIcon(float x, float y, float anim) {
        float ox = x + 3.0f;
        float oy = y + 3.0f;
        Render2D.rect(ox, oy, 9.0f, 9.0f, 4.5f, ColorUtil.rgba(0, 200, 90, Math.round(255.0f * anim)));
        Render2D.rect(ox + 1.6f, oy + 4.2f, 2.6f, 1.3f, 0.6f, ColorUtil.rgba(255, 255, 255, Math.round(255.0f * anim)));
        Render2D.rect(ox + 3.2f, oy + 2.2f, 1.3f, 4.2f, 0.6f, ColorUtil.rgba(255, 255, 255, Math.round(255.0f * anim)));
    }

    private void drawGrid(float dw, float dh, float alpha) {
        float step = Math.max(1.0f, dw / 15.0f);
        int col = ColorUtil.withAlpha(THIRD, Math.round(255.0f * alpha));
        for (float x = 0.0f; x < dw; x += step) {
            Render2D.rect(x, 0.0f, 1.0f, dh, 0.0f, col);
        }
        for (float y = 0.0f; y < dh; y += step) {
            Render2D.rect(0.0f, y, dw, 1.0f, 0.0f, col);
        }
    }

    private static void text(String value, float x, float y, float size, int color) {
        Render2D.text("semibold", value, x, y, size, color);
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    public boolean shouldCloseOnEsc() {
        return false;
    }

    public void close() {
    }

    static {
        FIRST = ColorUtil.rgba(14, 17, 21, 255);
        SECOND = ColorUtil.rgba(24, 28, 36, 255);
        TEXT = ColorUtil.rgba(235, 237, 242, 255);
        TEXT_SECOND = ColorUtil.rgba(140, 146, 160, 255);
        THIRD = ColorUtil.rgba(90, 110, 160, 255);
    }

    private static final class SmoothScroll {
        private float value;
        private float target;

        private SmoothScroll() {
        }

        void animateTo(float target) {
            this.target = target;
        }

        void update() {
            this.value += (this.target - this.value) * 0.18f;
            if (Math.abs(this.target - this.value) < 0.05f) {
                this.value = this.target;
            }
        }

        float get() {
            return this.value;
        }
    }
}

