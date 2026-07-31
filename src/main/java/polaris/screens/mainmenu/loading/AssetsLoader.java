package polaris.screens.mainmenu.loading;

import java.util.ArrayList;
import java.util.List;
import polaris.screens.clickgui.ClickGui;
import polaris.screens.mainmenu.loading.LoadingScreen;
import polaris.screens.mainmenu.loading.LoadingStage;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.render.ui.gif.GifRenderer;
import polaris.utils.render.ui.gif.MainMenuGifPreloader;

public final class AssetsLoader {
    private static final int[] BOLD_SIZES = new int[]{17, 15, 14, 12, 11, 13, 10, 16, 20, 24, 18};
    private static final int[] SEMI_SIZES = new int[]{16, 14, 15, 13, 12, 10, 17};
    private static final String[] IMAGES = new String[]{"icons/menu/setting", "icons/info", "icons/yes", "icons/hud/logo", "icons/hud/coords", "icons/hud/server", "icons/hud/speed", "icons/hud/bind", "masks/wheel_element", "masks/glow", "masks/circle", "ui/check", "ui/close", "emotions/hello", "emotions/happy", "menu/backmenu"};
    private final List<Runnable> steps = new ArrayList<Runnable>();
    private int index;
    private boolean started;
    private boolean finished;
    private long nextAt;

    public AssetsLoader() {
        this.build();
    }

    private void build() {
        int s;
        int size;
        int n;
        this.steps.add(() -> {
            LoadingStage.CLIENT.activate();
            LoadingStage.stage("\u0417\u0430\u0433\u0440\u0443\u0436\u0430\u044e \u043c\u0435\u043d\u0435\u0434\u0436\u0435\u0440\u044b\u2026");
        });
        this.steps.add(() -> LoadingStage.stage("\u0417\u0430\u0433\u0440\u0443\u0436\u0430\u044e \u043c\u043e\u0434\u0443\u043b\u0438\u2026"));
        this.steps.add(() -> LoadingStage.stage("\u0417\u0430\u0433\u0440\u0443\u0436\u0430\u044e \u043a\u043e\u043d\u0444\u0438\u0433\u0438\u2026"));
        this.steps.add(() -> LoadingStage.stage("\u0417\u0430\u0433\u0440\u0443\u0436\u0430\u044e \u043a\u043e\u043c\u0430\u043d\u0434\u044b\u2026"));
        this.steps.add(LoadingStage.FONTS::activate);
        Object[] objectArray = BOLD_SIZES;
        int n2 = objectArray.length;
        for (n = 0; n < n2; ++n) {
            s = size = objectArray[n];
            this.steps.add(() -> {
                LoadingStage.stage("\u0428\u0440\u0438\u0444\u0442 " + s + " \u0441 \u043d\u0430\u0447\u0435\u0440\u0442\u0430\u043d\u0438\u0435\u043c Bold");
                AssetsLoader.warmup(FontType.BOLD, s);
            });
        }
        objectArray = SEMI_SIZES;
        n2 = objectArray.length;
        for (n = 0; n < n2; ++n) {
            s = size = objectArray[n];
            this.steps.add(() -> {
                LoadingStage.stage("\u0428\u0440\u0438\u0444\u0442 " + s + " \u0441 \u043d\u0430\u0447\u0435\u0440\u0442\u0430\u043d\u0438\u0435\u043c Semibold");
                AssetsLoader.warmup(FontType.SEMIBOLD, s);
            });
        }
        this.steps.add(LoadingStage.IMAGES::activate);
        objectArray = IMAGES;
        n2 = objectArray.length;
        for (n = 0; n < n2; ++n) {
            int path;
            int p = path = objectArray[n];
            this.steps.add(() -> AssetsLoader.lambda$build$6((String)p));
        }
        this.steps.add(() -> {
            LoadingStage.stage("\u041a\u0430\u0440\u0442\u0438\u043d\u043a\u0430 ui -> back.gif");
            GifRenderer gif = MainMenuGifPreloader.background();
            if (gif != null && !gif.isReady() && !gif.isFailed()) {
                gif.ensureLoaded();
            }
        });
        this.steps.add(() -> {
            LoadingStage.stage("\u041f\u0440\u043e\u0433\u0440\u0435\u0432 Click GUI\u2026");
            try {
                ClickGui.warmupText();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        });
        this.steps.add(() -> {
            LoadingStage.IMAGES.getReadyAnim().setForward(true);
            LoadingStage.IMAGES.setStage("\u0413\u043e\u0442\u043e\u0432\u043e!");
            LoadingScreen.FINISH = true;
            this.finished = true;
        });
    }

    public void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        this.index = 0;
        this.nextAt = System.currentTimeMillis();
    }

    public void tick() {
        if (!this.started || this.finished) {
            return;
        }
        long now = System.currentTimeMillis();
        while (this.index < this.steps.size() && now >= this.nextAt) {
            try {
                this.steps.get(this.index++).run();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.nextAt = now + 95L;
            now = System.currentTimeMillis();
        }
        if (this.index >= this.steps.size()) {
            this.finished = true;
            LoadingScreen.FINISH = true;
        }
    }

    public boolean isFinished() {
        return this.finished;
    }

    private static void warmup(FontType font, float size) {
        try {
            Render2D.warmupText(font, "\u0410\u0411\u0412\u0413\u0414\u0415\u0416\u0417\u0418\u0419\u041a\u041b\u041c\u041d\u041e\u041f\u0420\u0421\u0422\u0423\u0424\u0425\u0426\u0427\u0428\u0429abcABC0123456789", size);
            Render2D.warmupText(font, "\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430", size);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static /* synthetic */ void lambda$build$6(String p) {
        LoadingStage.stage("\u041a\u0430\u0440\u0442\u0438\u043d\u043a\u0430 " + p.replace("/", " -> "));
        try {
            Render2D.warmupText(FontType.SEMIBOLD, p, 10.0f);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

