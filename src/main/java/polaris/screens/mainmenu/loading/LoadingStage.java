package polaris.screens.mainmenu.loading;

import polaris.screens.mainmenu.loading.ForwardAnim;
import polaris.utils.timer.StopWatch;

public enum LoadingStage {
    CLIENT("\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430 \u043a\u043b\u0438\u0435\u043d\u0442\u0430"),
    FONTS("\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430 \u0448\u0440\u0438\u0444\u0442\u043e\u0432"),
    IMAGES("\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430 \u043a\u0430\u0440\u0442\u0438\u043d\u043e\u043a");

    public static LoadingStage current;
    public static final StopWatch afterReady;
    private final String title;
    private volatile String stage = "";
    private final ForwardAnim activeAnim = new ForwardAnim().duration(420).finishAt(false);
    private final ForwardAnim readyAnim = new ForwardAnim().duration(420).finishAt(false);

    private LoadingStage(String title) {
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }

    public String getStage() {
        return this.stage == null ? "" : this.stage;
    }

    public void setStage(String stage) {
        this.stage = stage == null ? "" : stage;
    }

    public ForwardAnim getActiveAnim() {
        return this.activeAnim;
    }

    public ForwardAnim getReadyAnim() {
        return this.readyAnim;
    }

    public void activate() {
        if (current != null) {
            LoadingStage.current.stage = "\u0413\u043e\u0442\u043e\u0432\u043e!";
            LoadingStage.current.readyAnim.setForward(true);
            afterReady.reset();
        }
        this.activeAnim.setForward(true);
        current = this;
    }

    public static void stage(String message) {
        if (current != null) {
            LoadingStage.current.stage = message;
        }
    }

    public static void resetAll() {
        current = null;
        afterReady.reset();
        for (LoadingStage s : LoadingStage.values()) {
            s.stage = "";
            s.activeAnim.finishAt(false);
            s.readyAnim.finishAt(false);
        }
    }

    static {
        afterReady = new StopWatch();
    }
}

