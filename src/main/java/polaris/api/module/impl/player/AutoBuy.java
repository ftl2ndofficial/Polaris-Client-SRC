package polaris.api.module.impl.player;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.modules.autobuy.AuctionUtils;
import polaris.utils.modules.autobuy.AutoBuyItem;
import polaris.utils.modules.autobuy.AutoBuyManager;
import polaris.utils.string.chat.ChatMessage;
import polaris.utils.timer.TimerUtil;

public final class AutoBuy
extends Module {
    private static AutoBuy instance;
    private static final boolean TEMPORARILY_UNAVAILABLE = true;
    private boolean suppressingDisableMessage;
    private final ModeSetting serverMode = this.register(new ModeSetting("\u0420\u0435\u0436\u0438\u043c \u0441\u0435\u0440\u0432\u0435\u0440\u0430", "FunTime / SpookyTime / HolyWorld", "FunTime", "FunTime", "SpookyTime", "HolyWorld"));
    private final BooleanSetting autoParse = this.register(new BooleanSetting("Auto Parse", "\u041f\u0435\u0440\u0438\u043e\u0434\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u043f\u0430\u0440\u0441\u0438\u043d\u0433 \u0446\u0435\u043d \u0447\u0435\u0440\u0435\u0437 /ah search.", false));
    private final NumberSetting parseDiscount = this.register(new NumberSetting("\u041f\u0430\u0440\u0441 \u0441\u043a\u0438\u0434\u043a\u0430 %", "\u0421\u043a\u0438\u0434\u043a\u0430 \u043e\u0442 \u043c\u0438\u043d. \u0446\u0435\u043d\u044b \u043f\u0440\u0438 \u043f\u0430\u0440\u0441\u0435.", 20.0, 1.0, 100.0, 1.0));
    private final NumberSetting reparseMinutes = this.register(new NumberSetting("ReParse (\u043c\u0438\u043d)", "\u041f\u043e\u0432\u0442\u043e\u0440\u043d\u044b\u0439 \u043f\u043e\u043b\u043d\u044b\u0439 \u043f\u0430\u0440\u0441\u0438\u043d\u0433 (0 = \u0442\u043e\u043b\u044c\u043a\u043e \u0432\u0440\u0443\u0447\u043d\u0443\u044e).", 0.0, 0.0, 240.0, 5.0));
    private final NumberSetting updateDelay = this.register(new NumberSetting("\u041a\u0434 \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u044f (\u043c\u0441)", "\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u044f \u0430\u0443\u043a\u0446\u0438\u043e\u043d\u0430.", 350.0, 100.0, 5000.0, 50.0));
    private final NumberSetting buyDelay = this.register(new NumberSetting("\u041a\u0434 \u043f\u043e\u043a\u0443\u043f\u043a\u0438 (\u043c\u0441)", "\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u043c\u0435\u0436\u0434\u0443 \u043f\u043e\u043a\u0443\u043f\u043a\u0430\u043c\u0438.", 120.0, 50.0, 5000.0, 10.0));
    private final NumberSetting buyHoldMs = this.register(new NumberSetting("\u041f\u0430\u0443\u0437\u0430 \u043f\u0435\u0440\u0435\u0434 \u043f\u043e\u043a\u0443\u043f\u043a\u043e\u0439 (\u043c\u0441)", "\u0421\u043a\u043e\u043b\u044c\u043a\u043e \u0434\u0435\u0440\u0436\u0430\u0442\u044c \u0446\u0435\u043b\u044c \u043f\u0435\u0440\u0435\u0434 shift-\u043a\u043b\u0438\u043a\u043e\u043c (\u043c\u0435\u043d\u044c\u0448\u0435 \u043b\u043e\u0436\u043d\u044b\u0445 \u043f\u0435\u0440\u0435\u043d\u043e\u0441\u043e\u0432 \u0432 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c).", 100.0, 40.0, 400.0, 10.0));
    private final NumberSetting postBuyPauseMs = this.register(new NumberSetting("\u041f\u0430\u0443\u0437\u0430 \u043f\u043e\u0441\u043b\u0435 \u043f\u043e\u043a\u0443\u043f\u043a\u0438 (\u043c\u0441)", "\u041d\u0435 \u043a\u043b\u0438\u043a\u0430\u0442\u044c/\u043d\u0435 \u043e\u0431\u043d\u043e\u0432\u043b\u044f\u0442\u044c AH \u0441\u0440\u0430\u0437\u0443 \u043f\u043e\u0441\u043b\u0435 shift-\u043f\u043e\u043a\u0443\u043f\u043a\u0438.", 250.0, 50.0, 1500.0, 25.0));
    private final NumberSetting confirmDelay = this.register(new NumberSetting("\u041a\u0434 \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u044f (\u043c\u0441)", "\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u043a\u043b\u0438\u043a\u0430 \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u044f.", 50.0, 0.0, 1000.0, 10.0));
    private final BooleanSetting anarchySwap = this.register(new BooleanSetting("\u0421\u0432\u0430\u043f \u0430\u043d\u0430\u0440\u0445\u0438\u0438", "\u0421\u043b\u0443\u0447\u0430\u0439\u043d\u044b\u0439 /anN (FT 90\u2013120\u0441 \u00b7 SP/HW 5\u201310 \u043c\u0438\u043d).", true));
    private final NumberSetting anarchyMinSec = this.register(new NumberSetting("\u0410\u043d\u0430\u0440\u0445\u0438\u044f \u043c\u0438\u043d (\u0441)", "\u041c\u0438\u043d. \u0438\u043d\u0442\u0435\u0440\u0432\u0430\u043b /an (FunTime).", 90.0, 30.0, 600.0, 5.0));
    private final NumberSetting anarchyMaxSec = this.register(new NumberSetting("\u0410\u043d\u0430\u0440\u0445\u0438\u044f \u043c\u0430\u043a\u0441 (\u0441)", "\u041c\u0430\u043a\u0441. \u0438\u043d\u0442\u0435\u0440\u0432\u0430\u043b /an (FunTime).", 120.0, 40.0, 900.0, 5.0));
    private final BooleanSetting spWalk = this.register(new BooleanSetting("SP \u0445\u043e\u0434\u044c\u0431\u0430", "SpookyTime: \u043e\u0442\u043e\u0439\u0442\u0438 ~N \u0431\u043b\u043e\u043a\u043e\u0432 \u0438 \u0441\u043d\u043e\u0432\u0430 /ah.", true));
    private final NumberSetting spWalkBlocks = this.register(new NumberSetting("SP \u0431\u043b\u043e\u043a\u043e\u0432", "\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f \u0443\u0445\u043e\u0434\u0430 \u043f\u0435\u0440\u0435\u0434 \u0441\u043a\u0443\u043f\u043a\u043e\u0439.", 5.0, 2.0, 15.0, 0.5));
    private final NumberSetting spWalkIntervalSec = this.register(new NumberSetting("SP \u0438\u043d\u0442\u0435\u0440\u0432\u0430\u043b (\u0441)", "\u041a\u0430\u043a \u0447\u0430\u0441\u0442\u043e \u043e\u0442\u0445\u043e\u0434\u0438\u0442\u044c (\u0441\u0435\u043a).", 60.0, 15.0, 300.0, 5.0));
    private final BooleanSetting autoOpenAh = this.register(new BooleanSetting("\u0410\u0432\u0442\u043e /ah", "\u041e\u0442\u043a\u0440\u044b\u0432\u0430\u0442\u044c \u0430\u0443\u043a\u0446\u0438\u043e\u043d \u0435\u0441\u043b\u0438 \u0437\u0430\u043a\u0440\u044b\u0442.", true));
    private final NumberSetting ahReopenMs = this.register(new NumberSetting("\u041a\u0434 /ah (\u043c\u0441)", "\u041a\u0430\u043a \u0447\u0430\u0441\u0442\u043e \u043f\u044b\u0442\u0430\u0442\u044c\u0441\u044f \u043e\u0442\u043a\u0440\u044b\u0442\u044c /ah.", 1500.0, 500.0, 30000.0, 100.0));
    private final NumberSetting shulkerProfitPct = this.register(new NumberSetting("Shulker Profit %", "\u041c\u0438\u043d. \u043f\u0440\u043e\u0444\u0438\u0442 % \u0434\u043b\u044f \u0448\u0430\u043b\u043a\u0435\u0440\u0430 (\u0437\u0430\u0440\u0435\u0437\u0435\u0440\u0432.).", 18.0, 0.0, 200.0, 1.0));
    private final NumberSetting shulkerProfitAbs = this.register(new NumberSetting("Shulker Profit $", "\u041c\u0438\u043d. \u043f\u0440\u043e\u0444\u0438\u0442 $ \u0434\u043b\u044f \u0448\u0430\u043b\u043a\u0435\u0440\u0430 (\u0437\u0430\u0440\u0435\u0437\u0435\u0440\u0432.).", 50000.0, 0.0, 1.0E9, 10000.0));
    private final NumberSetting shulkerValue = this.register(new NumberSetting("Shulker Value $", "\u041c\u0438\u043d. \u0446\u0435\u043d\u043d\u043e\u0441\u0442\u044c \u0441\u043e\u0434\u0435\u0440\u0436\u0438\u043c\u043e\u0433\u043e (\u0437\u0430\u0440\u0435\u0437\u0435\u0440\u0432.).", 100000.0, 0.0, 1.0E9, 10000.0));
    private final BooleanSetting notifications = this.register(new BooleanSetting("\u0423\u0432\u0435\u0434\u043e\u043c\u043b\u0435\u043d\u0438\u044f", "\u0421\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u044f \u043e \u043f\u043e\u043a\u0443\u043f\u043a\u0430\u0445 \u0432 \u0447\u0430\u0442.", true));
    private final BindSetting menuBind = this.register(new BindSetting("\u0411\u0438\u043d\u0434 \u043c\u0435\u043d\u044e", "\u041e\u0442\u043a\u0440\u044b\u0442\u044c ClickGUI (\u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f AutoBuy).", KeyBind.NONE));
    private final TimerUtil updateTimer = TimerUtil.create();
    private final TimerUtil buyTimer = TimerUtil.create();
    private final TimerUtil confirmTimer = TimerUtil.create();
    private final TimerUtil ahTimer = TimerUtil.create();
    private final TimerUtil anarchyTimer = TimerUtil.create();
    private final TimerUtil parseCmdTimer = TimerUtil.create();
    private final TimerUtil parseWaitTimer = TimerUtil.create();
    private final TimerUtil reparseTimer = TimerUtil.create();
    private final Set<String> boughtKeys = new HashSet<String>();
    private long nextAnarchyMs = 0L;
    private boolean inAuction;
    private WalkState walkState = WalkState.IDLE;
    private long nextWalkAtMs;
    private long walkCloseAtMs;
    private boolean walkForward = true;
    private double walkStartX;
    private double walkStartZ;
    private FtSwitch ftSwitch = FtSwitch.IDLE;
    private long ftPhaseAtMs;
    private int pendingAnarchy = -1;
    private static final int[] FT_ANARCHIES;
    private int pendingSlot = -1;
    private String pendingKey = "";
    private String pendingName = "";
    private int pendingPrice = -1;
    private int pendingCount = -1;
    private long pendingSinceMs = 0L;
    private long postBuyUntilMs = 0L;
    private long lastBuyClickMs = 0L;
    private boolean parseRunning;
    private boolean parseWaitingResult;
    private int parseIndex;
    private int parseRetries;
    private String parseCurrentName = "";
    private final List<String> parseQueue = new ArrayList<String>();
    private int parseUpdatedCount;

    public AutoBuy() {
        super("AutoBuy", "\u0410\u0432\u0442\u043e\u043f\u043e\u043a\u0443\u043f\u043a\u0430 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u0432 \u043d\u0430 \u0430\u0443\u043a\u0446\u0438\u043e\u043d\u0435", ModuleCategory.AUTOBUY);
        instance = this;
        this.parseDiscount.visibleWhen(this.autoParse::getValue);
        this.reparseMinutes.visibleWhen(this.autoParse::getValue);
        this.anarchyMinSec.visibleWhen(() -> (Boolean)this.anarchySwap.getValue() != false && this.serverMode.is("FunTime"));
        this.anarchyMaxSec.visibleWhen(() -> (Boolean)this.anarchySwap.getValue() != false && this.serverMode.is("FunTime"));
        this.spWalk.visibleWhen(() -> this.serverMode.is("SpookyTime"));
        this.spWalkBlocks.visibleWhen(() -> this.serverMode.is("SpookyTime") && (Boolean)this.spWalk.getValue() != false);
        this.spWalkIntervalSec.visibleWhen(() -> this.serverMode.is("SpookyTime") && (Boolean)this.spWalk.getValue() != false);
        this.ahReopenMs.visibleWhen(this.autoOpenAh::getValue);
    }

    public NumberSetting getUpdateDelaySetting() {
        return this.updateDelay;
    }

    public NumberSetting getBuyDelaySetting() {
        return this.buyDelay;
    }

    public BooleanSetting getAnarchySwapSetting() {
        return this.anarchySwap;
    }

    public NumberSetting getAnarchyMinSecSetting() {
        return this.anarchyMinSec;
    }

    public NumberSetting getAnarchyMaxSecSetting() {
        return this.anarchyMaxSec;
    }

    public BooleanSetting getSpWalkSetting() {
        return this.spWalk;
    }

    public NumberSetting getSpWalkBlocksSetting() {
        return this.spWalkBlocks;
    }

    public NumberSetting getSpWalkIntervalSetting() {
        return this.spWalkIntervalSec;
    }

    public NumberSetting getAhReopenSetting() {
        return this.ahReopenMs;
    }

    public BooleanSetting getAutoOpenAhSetting() {
        return this.autoOpenAh;
    }

    public NumberSetting getReparseMinutesSetting() {
        return this.reparseMinutes;
    }

    public void cycleServerMode() {
        String[] modes = new String[]{"FunTime", "SpookyTime", "HolyWorld"};
        String cur = (String)this.serverMode.getValue();
        int idx = 0;
        for (int i = 0; i < modes.length; ++i) {
            if (!modes[i].equalsIgnoreCase(cur)) continue;
            idx = i;
            break;
        }
        this.serverMode.setValue(modes[(idx + 1) % modes.length]);
        this.msg("\u00a7e\u0420\u0435\u0436\u0438\u043c: \u00a7f" + (String)this.serverMode.getValue());
    }

    public void adjustParseDiscount(int delta) {
        int v = ((Double)this.parseDiscount.getValue()).intValue() + delta;
        this.parseDiscount.setValue(Double.valueOf(Math.max(1, Math.min(100, v))));
    }

    public void adjustUpdateDelay(int deltaMs) {
        int v = ((Double)this.updateDelay.getValue()).intValue() + deltaMs;
        this.updateDelay.setValue(Double.valueOf(Math.max(100, Math.min(5000, v))));
    }

    public static AutoBuy getInstance() {
        return instance;
    }

    public ModeSetting getServerMode() {
        return this.serverMode;
    }

    public BooleanSetting getAutoParseSetting() {
        return this.autoParse;
    }

    public NumberSetting getParseDiscountSetting() {
        return this.parseDiscount;
    }

    public boolean isAutoParseEnabled() {
        return (Boolean)this.autoParse.getValue();
    }

    public boolean isParseRunning() {
        return this.parseRunning;
    }

    public int getParseIndex() {
        return this.parseIndex;
    }

    public int getParseQueueSize() {
        return this.parseQueue.size();
    }

    public String getParseCurrentName() {
        return this.parseCurrentName == null ? "" : this.parseCurrentName;
    }

    public void toggleAutoParse() {
        this.ensureModuleOn();
        this.autoParse.setValue((Boolean)this.autoParse.getValue() == false);
        if (((Boolean)this.autoParse.getValue()).booleanValue()) {
            this.msg("\u00a7d[AutoParse] \u00a7a\u0432\u043a\u043b\u044e\u0447\u0451\u043d (\u0441\u043a\u0438\u0434\u043a\u0430 " + ((Double)this.parseDiscount.getValue()).intValue() + "%)");
            this.startParse(false);
        } else {
            this.stopParse(false);
            this.msg("\u00a7d[AutoParse] \u00a7c\u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d");
        }
    }

    public void startParseNow() {
        this.ensureModuleOn();
        if (!((Boolean)this.autoParse.getValue()).booleanValue()) {
            this.autoParse.setValue(true);
        }
        this.startParse(false);
    }

    private void ensureModuleOn() {
        if (!this.isEnabled()) {
            this.setEnabled(true);
        }
    }

    @Override
    protected void onEnable() {
        this.msg("\u00a7cAutoBuy \u0432\u0440\u0435\u043c\u0435\u043d\u043d\u043e \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d");
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) {
            client.execute(() -> {
                if (!this.isEnabled()) {
                    return;
                }
                this.suppressingDisableMessage = true;
                this.setEnabled(false);
                this.suppressingDisableMessage = false;
            });
        }
    }

    @Override
    protected void onDisable() {
        if (this.suppressingDisableMessage) {
            return;
        }
        this.stopParse(false);
        this.resetBuyRuntime();
        this.stopWalkKeys();
        this.walkState = WalkState.IDLE;
        this.ftSwitch = FtSwitch.IDLE;
        this.msg("\u00a7cAutoBuy \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d");
    }

    private void resetBuyRuntime() {
        this.boughtKeys.clear();
        this.inAuction = false;
        this.clearPendingBuy();
        this.postBuyUntilMs = 0L;
        this.lastBuyClickMs = 0L;
        this.updateTimer.resetCounter();
        this.buyTimer.resetCounter();
        this.confirmTimer.resetCounter();
        this.ahTimer.resetCounter();
        this.anarchyTimer.resetCounter();
    }

    private void scheduleNextWalk() {
        long sec = Math.max(5L, ((Double)this.spWalkIntervalSec.getValue()).longValue());
        this.nextWalkAtMs = System.currentTimeMillis() + sec * 1000L;
    }

    private void stopWalkKeys() {
        if (mc == null || AutoBuy.mc.options == null) {
            return;
        }
        AutoBuy.mc.options.forwardKey.setPressed(false);
        AutoBuy.mc.options.backKey.setPressed(false);
    }

    private void clearPendingBuy() {
        this.pendingSlot = -1;
        this.pendingKey = "";
        this.pendingName = "";
        this.pendingPrice = -1;
        this.pendingCount = -1;
        this.pendingSinceMs = 0L;
    }

    private void stopParse(boolean completedMsg) {
        this.parseRunning = false;
        this.parseWaitingResult = false;
        this.parseIndex = 0;
        this.parseRetries = 0;
        this.parseCurrentName = "";
        this.parseQueue.clear();
        this.parseUpdatedCount = 0;
        this.parseCmdTimer.resetCounter();
        this.parseWaitTimer.resetCounter();
        if (completedMsg) {
            this.msg("\u00a7d[AutoParse] \u00a7a\u0413\u043e\u0442\u043e\u0432\u043e \u00b7 \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u043e " + this.parseUpdatedCount + " \u043f\u043e\u0437.");
        }
    }

    @SubscribeEvent
    public void onTick(TickEvent.Pre event) {
        boolean aiming;
        long now;
        Screen screen2;
        long reparseMs;
        if (AutoBuy.mc.player == null || AutoBuy.mc.world == null || AutoBuy.mc.interactionManager == null) {
            return;
        }
        if (!this.isEnabled()) {
            return;
        }
        this.handleMenuBind();
        if (this.parseRunning) {
            this.tickParse();
            return;
        }
        if (this.handleFunTimeAnarchy()) {
            return;
        }
        if (this.handleSpookyWalk()) {
            return;
        }
        if (((Boolean)this.autoParse.getValue()).booleanValue() && (reparseMs = ((Double)this.reparseMinutes.getValue()).longValue() * 60000L) > 0L && this.reparseTimer.hasTimeElapsed(reparseMs)) {
            this.startParse(true);
            return;
        }
        if (!this.serverMode.is("FunTime")) {
            this.handleAnarchySwap();
        }
        if (!((screen2 = AutoBuy.mc.currentScreen) instanceof GenericContainerScreen)) {
            this.inAuction = false;
            this.boughtKeys.clear();
            this.clearPendingBuy();
            if (((Boolean)this.autoOpenAh.getValue()).booleanValue() && this.ahTimer.hasTimeElapsed(((Double)this.ahReopenMs.getValue()).longValue())) {
                AutoBuy.mc.player.networkHandler.sendChatCommand("ah");
                this.ahTimer.resetCounter();
            }
            return;
        }
        GenericContainerScreen screen = (GenericContainerScreen)screen2;
        String title = screen.getTitle().getString();
        int slotCount = ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size();
        if (AuctionUtils.isConfirmTitle(title) || this.isLikelyConfirm(title, slotCount)) {
            this.clearPendingBuy();
            if (this.confirmTimer.hasTimeElapsed(((Double)this.confirmDelay.getValue()).longValue())) {
                this.clickConfirm(screen);
                this.confirmTimer.resetCounter();
                this.postBuyUntilMs = System.currentTimeMillis() + 120L;
            }
            return;
        }
        if (!AuctionUtils.isAuctionTitle(title) && !AuctionUtils.isSearchTitle(title)) {
            this.inAuction = false;
            this.clearPendingBuy();
            return;
        }
        if (!this.inAuction) {
            this.inAuction = true;
            this.boughtKeys.clear();
            this.clearPendingBuy();
            this.msg("\u00a7a\u0410\u0443\u043a\u0446\u0438\u043e\u043d. \u0412\u043a\u043b\u044e\u0447\u0435\u043d\u043e: \u00a7b" + AutoBuyManager.get().enabledCount((String)this.serverMode.getValue()));
        }
        boolean postBuyFreeze = (now = System.currentTimeMillis()) < this.postBuyUntilMs;
        boolean bl = aiming = this.pendingSlot >= 0;
        if (!postBuyFreeze && !aiming && this.updateTimer.hasTimeElapsed(this.effectiveUpdateDelay())) {
            this.refreshAuction(screen);
            this.updateTimer.resetCounter();
            if (this.boughtKeys.size() > 200) {
                this.boughtKeys.clear();
            }
        }
        if (postBuyFreeze) {
            return;
        }
        if (this.buyTimer.hasTimeElapsed(this.effectiveBuyDelay()) && this.scanAndBuy(screen)) {
            this.buyTimer.resetCounter();
        }
    }

    private void startParse(boolean isReparse) {
        AutoBuyManager.get().ensureLoaded();
        this.parseQueue.clear();
        List<AutoBuyItem> source = AutoBuyManager.get().enabledItems((String)this.serverMode.getValue());
        if (source.isEmpty()) {
            this.msg("\u00a7c[AutoParse] \u041d\u0435\u0442 \u0432\u043a\u043b\u044e\u0447\u0451\u043d\u043d\u044b\u0445 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u0432 \u0434\u043b\u044f " + (String)this.serverMode.getValue() + " \u2014 \u043a\u043b\u0438\u043a\u043d\u0438 \u0438\u043a\u043e\u043d\u043a\u0438 \u0432 AutoBuy GUI");
            this.parseRunning = false;
            return;
        }
        for (AutoBuyItem item : source) {
            this.parseQueue.add(item.getName());
        }
        this.parseRunning = true;
        this.parseWaitingResult = false;
        this.parseIndex = 0;
        this.parseRetries = 0;
        this.parseUpdatedCount = 0;
        this.parseCurrentName = this.parseQueue.get(0);
        this.parseCmdTimer.resetCounter();
        this.parseWaitTimer.resetCounter();
        this.reparseTimer.resetCounter();
        if (AutoBuy.mc.player != null && AutoBuy.mc.currentScreen != null) {
            AutoBuy.mc.player.closeHandledScreen();
        }
        this.msg((isReparse ? "\u00a7e[AutoParse] ReParse \u00b7 " : "\u00a7d[AutoParse] \u00a7f\u0421\u0442\u0430\u0440\u0442 \u00b7 ") + this.parseQueue.size() + " \u043f\u0440\u0435\u0434\u043c. \u00b7 \u0441\u043a\u0438\u0434\u043a\u0430 " + ((Double)this.parseDiscount.getValue()).intValue() + "%");
    }

    private void tickParse() {
        boolean okGui;
        if (this.parseQueue.isEmpty()) {
            this.finishParse();
            return;
        }
        if (this.parseIndex >= this.parseQueue.size()) {
            this.finishParse();
            return;
        }
        this.parseCurrentName = this.parseQueue.get(this.parseIndex);
        if (!this.parseWaitingResult) {
            if (!this.parseCmdTimer.hasTimeElapsed(1100L)) {
                return;
            }
            if (AutoBuy.mc.player == null) {
                return;
            }
            if (AutoBuy.mc.currentScreen != null) {
                AutoBuy.mc.player.closeHandledScreen();
                this.parseCmdTimer.resetCounter();
                return;
            }
            String search = AutoBuy.toSearchQuery(this.parseCurrentName);
            if (this.serverMode.is("HolyWorld")) {
                AutoBuy.mc.player.networkHandler.sendChatCommand("ah " + search);
            } else {
                AutoBuy.mc.player.networkHandler.sendChatCommand("ah search " + search);
            }
            this.parseWaitingResult = true;
            this.parseWaitTimer.resetCounter();
            return;
        }
        Screen screen2 = AutoBuy.mc.currentScreen;
        if (!(screen2 instanceof GenericContainerScreen)) {
            if (this.parseWaitTimer.hasTimeElapsed(4500L)) {
                if (++this.parseRetries >= 3) {
                    this.msg("\u00a7c[AutoParse] \u00a7f" + AutoBuy.shortName(this.parseCurrentName) + " \u00a77\u043f\u0440\u043e\u043f\u0443\u0449\u0435\u043d: GUI \u043d\u0435 \u043e\u0442\u043a\u0440\u044b\u043b\u0441\u044f (3 \u043f\u043e\u043f\u044b\u0442\u043a\u0438)");
                    this.advanceParse();
                } else {
                    this.msg("\u00a7e[AutoParse] \u00a7f" + AutoBuy.shortName(this.parseCurrentName) + " \u00a77GUI \u043d\u0435 \u043e\u0442\u043a\u0440\u044b\u043b\u0441\u044f, \u043f\u043e\u0432\u0442\u043e\u0440 " + this.parseRetries + "/3");
                    this.parseWaitingResult = false;
                    this.parseCmdTimer.resetCounter();
                }
            }
            return;
        }
        GenericContainerScreen screen = (GenericContainerScreen)screen2;
        if (!this.parseWaitTimer.hasTimeElapsed(700L)) {
            return;
        }
        String title = screen.getTitle().getString();
        if (AuctionUtils.isConfirmTitle(title)) {
            this.clickConfirm(screen);
            this.parseWaitTimer.resetCounter();
            return;
        }
        boolean bl = okGui = AuctionUtils.isAuctionTitle(title) || AuctionUtils.isSearchTitle(title) || this.titleLooksLikeSearchFor(title, this.parseCurrentName) || this.hasPricedLots(screen);
        if (!okGui) {
            if (this.parseWaitTimer.hasTimeElapsed(5000L)) {
                if (++this.parseRetries >= 3) {
                    this.msg("\u00a7c[AutoParse] \u00a7f" + AutoBuy.shortName(this.parseCurrentName) + " \u00a77\u043f\u0440\u043e\u043f\u0443\u0449\u0435\u043d: \u043d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 GUI");
                    this.advanceParse();
                } else {
                    this.parseWaitingResult = false;
                    this.parseCmdTimer.resetCounter();
                    if (AutoBuy.mc.player != null) {
                        AutoBuy.mc.player.closeHandledScreen();
                    }
                }
            }
            return;
        }
        ParsePrice result = this.findLowestUnitPrice(screen, this.parseCurrentName);
        if (result == null) {
            if (!this.parseWaitTimer.hasTimeElapsed(2500L)) {
                return;
            }
            if (++this.parseRetries >= 3) {
                this.msg("\u00a7e[AutoParse] \u00a7f" + AutoBuy.shortName(this.parseCurrentName) + " \u00a77\u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d \u043d\u0430 AH");
                this.advanceParse();
            } else {
                this.msg("\u00a7e[AutoParse] \u00a7f" + AutoBuy.shortName(this.parseCurrentName) + " \u00a77\u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d, \u043f\u043e\u0432\u0442\u043e\u0440 " + this.parseRetries + "/3");
                this.parseWaitingResult = false;
                this.parseCmdTimer.resetCounter();
                if (AutoBuy.mc.player != null) {
                    AutoBuy.mc.player.closeHandledScreen();
                }
            }
            return;
        }
        int discount = ((Double)this.parseDiscount.getValue()).intValue();
        long discounted = Math.max(1L, (long)result.unitPrice * (100L - (long)discount) / 100L);
        AutoBuyItem item = AutoBuyManager.get().findByName(this.parseCurrentName, (String)this.serverMode.getValue());
        if (item != null) {
            item.setBuyPrice((int)Math.min(Integer.MAX_VALUE, discounted));
            AutoBuyManager.get().scheduleSave();
            ++this.parseUpdatedCount;
            this.msg("\u00a7d[AutoParse] \u00a7f" + AutoBuy.shortName(this.parseCurrentName) + " \u00a77\u2192 \u00a7a" + discounted + "$ \u00a78(-" + discount + "% \u043e\u0442 " + result.unitPrice + "$/\u0448\u0442, \u043b\u043e\u0442 " + result.lotPrice + "$ x" + result.count + ")");
        }
        this.advanceParse();
    }

    private void advanceParse() {
        ++this.parseIndex;
        this.parseRetries = 0;
        this.parseWaitingResult = false;
        this.parseCmdTimer.resetCounter();
        this.parseWaitTimer.resetCounter();
        if (AutoBuy.mc.player != null && AutoBuy.mc.currentScreen != null) {
            AutoBuy.mc.player.closeHandledScreen();
        }
        if (this.parseIndex < this.parseQueue.size()) {
            this.parseCurrentName = this.parseQueue.get(this.parseIndex);
        } else {
            this.finishParse();
        }
    }

    private void finishParse() {
        int updated = this.parseUpdatedCount;
        this.parseRunning = false;
        this.parseWaitingResult = false;
        this.parseIndex = 0;
        this.parseRetries = 0;
        this.parseCurrentName = "";
        this.parseQueue.clear();
        this.parseUpdatedCount = 0;
        this.reparseTimer.resetCounter();
        if (((Double)this.reparseMinutes.getValue()).intValue() <= 0) {
            this.autoParse.setValue(false);
        }
        this.msg("\u00a7d[AutoParse] \u00a7a\u0413\u043e\u0442\u043e\u0432\u043e \u00b7 \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u043e " + updated + " \u043f\u043e\u0437.");
    }

    private ParsePrice findLowestUnitPrice(GenericContainerScreen screen, String targetName) {
        int price;
        ItemStack stack;
        Slot slot;
        int i;
        int lowestUnit = -1;
        int bestLot = -1;
        int bestCount = 1;
        int limit = Math.min(45, ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size());
        int matched = 0;
        for (i = 0; i < limit; ++i) {
            boolean nameOk;
            slot = (Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(i);
            stack = slot.getStack();
            if (stack.isEmpty() || (price = AuctionUtils.getPrice(stack)) <= 0 || !(nameOk = this.matchName(stack, targetName)) && !this.titleLooksLikeSearchFor(screen.getTitle().getString(), targetName) || !nameOk && !this.looseMatch(stack, targetName)) continue;
            ++matched;
            int count = Math.max(1, stack.getCount());
            int unit = AuctionUtils.unitPrice(price, count);
            if (lowestUnit >= 0 && unit >= lowestUnit && (unit != lowestUnit || price >= bestLot)) continue;
            lowestUnit = unit;
            bestLot = price;
            bestCount = count;
        }
        if (lowestUnit < 0 && this.titleLooksLikeSearchFor(screen.getTitle().getString(), targetName)) {
            for (i = 0; i < limit; ++i) {
                slot = (Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(i);
                stack = slot.getStack();
                if (stack.isEmpty() || (price = AuctionUtils.getPrice(stack)) <= 0) continue;
                int count = Math.max(1, stack.getCount());
                int unit = AuctionUtils.unitPrice(price, count);
                if (lowestUnit >= 0 && unit >= lowestUnit) continue;
                lowestUnit = unit;
                bestLot = price;
                bestCount = count;
                ++matched;
            }
        }
        if (lowestUnit <= 0 || matched == 0 && bestLot <= 0) {
            return null;
        }
        return new ParsePrice(lowestUnit, bestLot, bestCount);
    }

    private boolean hasPricedLots(GenericContainerScreen screen) {
        int limit = Math.min(45, ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size());
        for (int i = 0; i < limit; ++i) {
            ItemStack stack = ((Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(i)).getStack();
            if (stack.isEmpty() || AuctionUtils.getPrice(stack) <= 0) continue;
            return true;
        }
        return false;
    }

    private boolean titleLooksLikeSearchFor(String title, String itemName) {
        if (title == null || itemName == null) {
            return false;
        }
        String t = AuctionUtils.cleanName(title);
        String n = AuctionUtils.cleanName(itemName);
        if (t.isEmpty() || n.isEmpty()) {
            return false;
        }
        if (t.contains(n) || n.contains(t)) {
            return true;
        }
        String[] parts = n.split(" ");
        if (parts.length > 0 && parts[0].length() >= 4 && t.contains(parts[0])) {
            return true;
        }
        String search = AuctionUtils.cleanName(AutoBuy.toSearchQuery(itemName));
        return !search.isEmpty() && t.contains(search);
    }

    private static String toSearchQuery(String name) {
        if (name == null) {
            return "";
        }
        return switch (name) {
            case "\u041e\u043f\u044b\u0442 15" -> "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 15";
            case "\u041e\u043f\u044b\u0442 30" -> "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 30";
            case "\u041e\u043f\u044b\u0442 45" -> "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 45";
            case "\u041e\u043f\u044b\u0442 50" -> "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 50";
            default -> name.replaceAll("[\u2605\\[\\]\u2692\u2744\ud83c\udf79]", "").trim();
        };
    }

    private static String shortName(String name) {
        if (name == null) {
            return "?";
        }
        return name.length() > 28 ? name.substring(0, 28) + "\u2026" : name;
    }

    private boolean matchName(ItemStack stack, String target) {
        if (stack == null || stack.isEmpty() || target == null) {
            return false;
        }
        AutoBuyItem item = AutoBuyManager.get().findByName(target, (String)this.serverMode.getValue());
        if (item != null) {
            return item.matchesName(stack.getName().getString());
        }
        String a = AuctionUtils.cleanName(stack.getName().getString());
        String b = AuctionUtils.cleanName(target);
        return !a.isEmpty() && !b.isEmpty() && (a.contains(b) || b.contains(a));
    }

    private boolean looseMatch(ItemStack stack, String target) {
        String a = AuctionUtils.cleanName(stack.getName().getString());
        String b = AuctionUtils.cleanName(target);
        if (a.isEmpty() || b.isEmpty()) {
            return false;
        }
        if (a.contains(b) || b.contains(a)) {
            return true;
        }
        for (String token : b.split(" ")) {
            if (token.length() < 4 || !a.contains(token)) continue;
            return true;
        }
        return false;
    }

    private void handleMenuBind() {
    }

    private void handleAnarchySwap() {
        if (!((Boolean)this.anarchySwap.getValue()).booleanValue() || this.parseRunning) {
            return;
        }
        if (this.nextAnarchyMs <= 0L) {
            this.nextAnarchyMs = this.randomAnarchyDelay();
        }
        if (!this.anarchyTimer.hasTimeElapsed(this.nextAnarchyMs)) {
            return;
        }
        int n = ThreadLocalRandom.current().nextInt(1, 101);
        if (AutoBuy.mc.currentScreen != null && AutoBuy.mc.player != null) {
            AutoBuy.mc.player.closeHandledScreen();
        }
        AutoBuy.mc.player.networkHandler.sendChatCommand("an" + n);
        this.msg("\u00a7e\u0421\u0432\u0430\u043f \u0430\u043d\u0430\u0440\u0445\u0438\u0438 \u2192 /an" + n);
        this.nextAnarchyMs = this.randomAnarchyDelay();
        this.anarchyTimer.resetCounter();
        this.inAuction = false;
        this.boughtKeys.clear();
        this.ahTimer.resetCounter();
    }

    private boolean handleFunTimeAnarchy() {
        if (!((Boolean)this.anarchySwap.getValue()).booleanValue() || !this.serverMode.is("FunTime") || this.parseRunning || AutoBuy.mc.player == null) {
            return false;
        }
        long now = System.currentTimeMillis();
        switch (this.ftSwitch.ordinal()) {
            case 0: {
                if (this.nextAnarchyMs <= 0L) {
                    this.nextAnarchyMs = this.randomAnarchyDelay();
                    this.anarchyTimer.resetCounter();
                    return false;
                }
                if (!this.anarchyTimer.hasTimeElapsed(this.nextAnarchyMs)) {
                    return false;
                }
                this.pendingAnarchy = FT_ANARCHIES[ThreadLocalRandom.current().nextInt(FT_ANARCHIES.length)];
                this.stopWalkKeys();
                if (AutoBuy.mc.currentScreen != null) {
                    AutoBuy.mc.player.closeHandledScreen();
                }
                this.ftSwitch = FtSwitch.SEND;
                this.ftPhaseAtMs = now;
                return true;
            }
            case 1: {
                if (AutoBuy.mc.currentScreen != null) {
                    AutoBuy.mc.player.closeHandledScreen();
                    return true;
                }
                AutoBuy.mc.player.networkHandler.sendChatCommand("an" + this.pendingAnarchy);
                this.msg("\u00a7e[FT] \u0410\u043d\u0430\u0440\u0445\u0438\u044f \u2192 /an" + this.pendingAnarchy);
                this.ftPhaseAtMs = now;
                this.ftSwitch = FtSwitch.WAIT;
                return true;
            }
            case 2: {
                if (AutoBuy.mc.currentScreen != null) {
                    AutoBuy.mc.player.closeHandledScreen();
                }
                if (now - this.ftPhaseAtMs < 12000L) {
                    return true;
                }
                this.ftSwitch = FtSwitch.OPEN_AH;
                return true;
            }
            case 3: {
                if (AutoBuy.mc.currentScreen != null) {
                    AutoBuy.mc.player.closeHandledScreen();
                    return true;
                }
                if (((Boolean)this.autoOpenAh.getValue()).booleanValue()) {
                    AutoBuy.mc.player.networkHandler.sendChatCommand("ah");
                }
                this.nextAnarchyMs = this.randomAnarchyDelay();
                this.anarchyTimer.resetCounter();
                this.ftSwitch = FtSwitch.IDLE;
                this.pendingAnarchy = -1;
                this.inAuction = false;
                this.boughtKeys.clear();
                this.clearPendingBuy();
                return true;
            }
        }
        this.ftSwitch = FtSwitch.IDLE;
        return false;
    }

    private boolean handleSpookyWalk() {
        if (!((Boolean)this.spWalk.getValue()).booleanValue() || !this.serverMode.is("SpookyTime") || this.parseRunning || AutoBuy.mc.player == null) {
            if (this.walkState != WalkState.IDLE) {
                this.stopWalkKeys();
                this.walkState = WalkState.IDLE;
            }
            return false;
        }
        long now = System.currentTimeMillis();
        double need = Math.max(1.0, (Double)this.spWalkBlocks.getValue());
        double needSq = need * need;
        switch (this.walkState.ordinal()) {
            case 0: {
                if (now < this.nextWalkAtMs) {
                    return false;
                }
                if (!(AutoBuy.mc.currentScreen instanceof GenericContainerScreen)) {
                    this.scheduleNextWalk();
                    return false;
                }
                this.walkForward = !this.walkForward;
                AutoBuy.mc.player.closeHandledScreen();
                this.walkCloseAtMs = now;
                this.walkState = WalkState.CLOSING;
                return true;
            }
            case 1: {
                if (AutoBuy.mc.currentScreen != null) {
                    if (now - this.walkCloseAtMs > 2000L) {
                        this.stopWalkKeys();
                        this.walkState = WalkState.IDLE;
                        this.scheduleNextWalk();
                    } else {
                        AutoBuy.mc.player.closeHandledScreen();
                    }
                    return true;
                }
                this.walkStartX = AutoBuy.mc.player.getX();
                this.walkStartZ = AutoBuy.mc.player.getZ();
                if (this.walkForward) {
                    AutoBuy.mc.options.forwardKey.setPressed(true);
                } else {
                    AutoBuy.mc.options.backKey.setPressed(true);
                }
                this.walkState = WalkState.MOVING;
                return true;
            }
            case 2: {
                double dx = AutoBuy.mc.player.getX() - this.walkStartX;
                double dz = AutoBuy.mc.player.getZ() - this.walkStartZ;
                if (dx * dx + dz * dz < needSq) {
                    if (this.walkForward) {
                        AutoBuy.mc.options.forwardKey.setPressed(true);
                    } else {
                        AutoBuy.mc.options.backKey.setPressed(true);
                    }
                    return true;
                }
                this.stopWalkKeys();
                this.walkState = WalkState.OPENING;
                return true;
            }
            case 3: {
                if (AutoBuy.mc.currentScreen != null) {
                    return true;
                }
                if (((Boolean)this.autoOpenAh.getValue()).booleanValue()) {
                    AutoBuy.mc.player.networkHandler.sendChatCommand("ah");
                }
                this.scheduleNextWalk();
                this.walkState = WalkState.IDLE;
                return true;
            }
        }
        this.walkState = WalkState.IDLE;
        return false;
    }

    private long randomAnarchyDelay() {
        if (this.serverMode.is("FunTime")) {
            long min = Math.max(10L, ((Double)this.anarchyMinSec.getValue()).longValue()) * 1000L;
            long max = Math.max(min + 1000L, ((Double)this.anarchyMaxSec.getValue()).longValue() * 1000L);
            return ThreadLocalRandom.current().nextLong(min, max + 1L);
        }
        return ThreadLocalRandom.current().nextLong(300000L, 600001L);
    }

    private boolean isLikelyConfirm(String title, int slots) {
        String t;
        if (AuctionUtils.isAuctionTitle(title) || AuctionUtils.isSearchTitle(title)) {
            return false;
        }
        String string = t = title == null ? "" : title.toLowerCase(Locale.ROOT);
        if (t.contains("\u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c") || t.contains("inventory")) {
            return false;
        }
        return slots == 27 || slots == 36 || slots == 45 || slots == 54 || slots == 63;
    }

    private void clickConfirm(GenericContainerScreen screen) {
        int[] candidates;
        int syncId = ((GenericContainerScreenHandler)screen.getScreenHandler()).syncId;
        int confirmSlot = this.findConfirmSlot(screen);
        if (confirmSlot >= 0) {
            AutoBuy.mc.interactionManager.clickSlot(syncId, confirmSlot, 0, SlotActionType.PICKUP, (PlayerEntity)AutoBuy.mc.player);
            this.msg("\u00a7a\u2713 \u041f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u0435 \u043f\u043e\u043a\u0443\u043f\u043a\u0438");
            return;
        }
        for (int slot : candidates = new int[]{11, 13, 15, 1, 2, 3, 20, 21, 22, 24}) {
            ItemStack stack;
            if (slot >= ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size() || (stack = ((Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(slot)).getStack()).isEmpty()) continue;
            AutoBuy.mc.interactionManager.clickSlot(syncId, slot, 0, SlotActionType.PICKUP, (PlayerEntity)AutoBuy.mc.player);
            this.msg("\u00a7a\u2713 \u041f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u0435 \u043f\u043e\u043a\u0443\u043f\u043a\u0438");
            return;
        }
        if (((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size() > 1) {
            AutoBuy.mc.interactionManager.clickSlot(syncId, 1, 0, SlotActionType.PICKUP, (PlayerEntity)AutoBuy.mc.player);
            this.msg("\u00a7a\u2713 \u041f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u0435 (fallback)");
        }
    }

    private int findConfirmSlot(GenericContainerScreen screen) {
        int limit = Math.min(((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size(), 54);
        for (int i = 0; i < limit; ++i) {
            ItemStack stack = ((Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(i)).getStack();
            if (stack.isEmpty()) continue;
            String n = AuctionUtils.cleanName(stack.getName().getString());
            if (n.contains("\u043a\u0443\u043f\u0438\u0442\u044c") || n.contains("\u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0434") || n.contains("accept") || n.contains("buy")) {
                return i;
            }
            if (stack.getItem() != Items.LIME_STAINED_GLASS_PANE && stack.getItem() != Items.GREEN_STAINED_GLASS_PANE && stack.getItem() != Items.LIME_CONCRETE && stack.getItem() != Items.GREEN_CONCRETE) continue;
            return i;
        }
        return -1;
    }

    private void refreshAuction(GenericContainerScreen screen) {
        int syncId = ((GenericContainerScreenHandler)screen.getScreenHandler()).syncId;
        int slots = ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size();
        int refreshSlot = 49;
        if (this.serverMode.is("HolyWorld")) {
            int containerSize = Math.max(9, slots - 36);
            refreshSlot = Math.max(0, containerSize - 7);
            this.boughtKeys.clear();
        }
        if (refreshSlot < slots) {
            AutoBuy.mc.interactionManager.clickSlot(syncId, refreshSlot, 0, SlotActionType.PICKUP, (PlayerEntity)AutoBuy.mc.player);
        }
    }

    private boolean scanAndBuy(GenericContainerScreen screen) {
        long hold;
        List<AutoBuyItem> enabled = AutoBuyManager.get().enabledItems((String)this.serverMode.getValue());
        if (enabled.isEmpty()) {
            this.clearPendingBuy();
            return false;
        }
        if (AutoBuy.mc.player != null && !AutoBuy.mc.player.currentScreenHandler.getCursorStack().isEmpty()) {
            this.clearPendingBuy();
            return false;
        }
        int syncId = ((GenericContainerScreenHandler)screen.getScreenHandler()).syncId;
        int containerSlots = Math.max(0, ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size() - 36);
        int limit = Math.min(45, containerSlots > 0 ? containerSlots : 45);
        limit = Math.min(limit, ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size());
        BuyCandidate best = null;
        for (int i = 0; i < limit; ++i) {
            int price;
            ItemStack stack;
            Slot slot = (Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(i);
            if (slot.inventory == AutoBuy.mc.player.getInventory() || (stack = slot.getStack()).isEmpty() || (price = AuctionUtils.getPrice(stack)) <= 0) continue;
            int count = Math.max(1, stack.getCount());
            int unit = AuctionUtils.unitPrice(price, count);
            String name = stack.getName().getString();
            String key = i + "|" + price + "|" + count + "|" + name.hashCode();
            if (this.boughtKeys.contains(key)) continue;
            AutoBuyItem bestItem = null;
            int bestScore = 0;
            for (AutoBuyItem item : enabled) {
                int maxUnit;
                int score = item.matchScore(name);
                if (score <= 0 || count < item.getMinQty() || unit > (maxUnit = item.getBuyPrice()) || score <= bestScore) continue;
                bestScore = score;
                bestItem = item;
            }
            if (bestItem == null || best != null && unit >= best.unit && (unit != best.unit || bestScore <= best.matchScore) && (unit != best.unit || bestScore != best.matchScore || price >= best.price)) continue;
            best = new BuyCandidate(i, key, bestItem.getName(), price, count, unit, name, bestScore);
        }
        long now = System.currentTimeMillis();
        if (best == null) {
            this.clearPendingBuy();
            return false;
        }
        if (this.pendingSlot != best.slot || !this.pendingKey.equals(best.key)) {
            this.pendingSlot = best.slot;
            this.pendingKey = best.key;
            this.pendingName = best.ruleName;
            this.pendingPrice = best.price;
            this.pendingCount = best.count;
            this.pendingSinceMs = now;
            return false;
        }
        if (this.pendingSlot < 0 || this.pendingSlot >= ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size()) {
            this.clearPendingBuy();
            return false;
        }
        Slot live = (Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(this.pendingSlot);
        ItemStack liveStack = live.getStack();
        if (liveStack.isEmpty()) {
            this.clearPendingBuy();
            return false;
        }
        int livePrice = AuctionUtils.getPrice(liveStack);
        int liveCount = Math.max(1, liveStack.getCount());
        if (livePrice != this.pendingPrice || liveCount != this.pendingCount) {
            this.pendingKey = this.pendingSlot + "|" + livePrice + "|" + liveCount + "|" + liveStack.getName().getString().hashCode();
            this.pendingPrice = livePrice;
            this.pendingCount = liveCount;
            this.pendingSinceMs = now;
            return false;
        }
        if (livePrice <= 0) {
            this.clearPendingBuy();
            return false;
        }
        long l = hold = this.serverMode.is("HolyWorld") ? Math.min(60L, ((Double)this.buyHoldMs.getValue()).longValue()) : ((Double)this.buyHoldMs.getValue()).longValue();
        if (now - this.pendingSinceMs < hold) {
            return false;
        }
        if (now - this.lastBuyClickMs < 40L) {
            return false;
        }
        boolean holy = this.serverMode.is("HolyWorld");
        SlotActionType click = holy ? SlotActionType.PICKUP : SlotActionType.QUICK_MOVE;
        int clickSlot = this.pendingSlot;
        AutoBuy.mc.interactionManager.clickSlot(syncId, clickSlot, 0, click, (PlayerEntity)AutoBuy.mc.player);
        this.boughtKeys.add(this.pendingKey);
        this.lastBuyClickMs = now;
        long pause = holy ? Math.max(((Double)this.postBuyPauseMs.getValue()).longValue(), 650L) : ((Double)this.postBuyPauseMs.getValue()).longValue();
        this.postBuyUntilMs = now + pause;
        this.msg("\u00a7a\u26a1 \u041f\u043e\u043a\u0443\u043f\u043a\u0430: \u00a7f" + this.pendingName + " \u00a77x" + this.pendingCount + " \u00a7a\u0437\u0430 \u00a7e" + this.pendingPrice + "$ \u00a78(" + best.unit + "$/\u0448\u0442 \u00b7 " + (holy ? "click" : "shift") + ")");
        this.clearPendingBuy();
        this.updateTimer.resetCounter();
        return true;
    }

    private long effectiveUpdateDelay() {
        long base = ((Double)this.updateDelay.getValue()).longValue();
        if (this.serverMode.is("HolyWorld")) {
            return Math.max(50L, Math.min(base, 450L));
        }
        if (this.serverMode.is("FunTime")) {
            return Math.max(base, ThreadLocalRandom.current().nextLong(180L, 320L));
        }
        if (this.serverMode.is("SpookyTime")) {
            return Math.max(base, ThreadLocalRandom.current().nextLong(220L, 400L));
        }
        return base;
    }

    private long effectiveBuyDelay() {
        long base = ((Double)this.buyDelay.getValue()).longValue();
        if (this.serverMode.is("FunTime")) {
            return Math.max(50L, base);
        }
        if (this.serverMode.is("SpookyTime")) {
            return Math.max(50L, base);
        }
        if (this.serverMode.is("HolyWorld")) {
            return Math.max(40L, base);
        }
        return base;
    }

    private void msg(String message) {
        if (!((Boolean)this.notifications.getValue()).booleanValue()) {
            return;
        }
        ChatMessage.autobuymessage(message);
    }

    static {
        FT_ANARCHIES = new int[]{101, 102, 103, 104, 105, 201, 202, 203, 204, 205, 301, 302, 303};
    }

    private static enum WalkState {
        IDLE,
        CLOSING,
        MOVING,
        OPENING;

    }

    private static enum FtSwitch {
        IDLE,
        SEND,
        WAIT,
        OPEN_AH;

    }

    private record ParsePrice(int unitPrice, int lotPrice, int count) {
    }

    private record BuyCandidate(int slot, String key, String ruleName, int price, int count, int unit, String rawName, int matchScore) {
    }
}

