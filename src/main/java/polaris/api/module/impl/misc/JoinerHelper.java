package polaris.api.module.impl.misc;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.network.packet.Packet;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import org.lwjgl.glfw.GLFW;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.chat.ChatMessage;
import polaris.utils.inventory.lookup.InventoryUtils;
import polaris.utils.network.Network;

public final class JoinerHelper
extends Module {
    private static final Pattern PAGE_PATTERN = Pattern.compile("(\\d+)\\s*/\\s*(\\d+)");
    private static JoinerHelper instance;
    private final ModeSetting serverSelection = this.register(new ModeSetting("Server", "Target server.", "ReallyWorld", "ReallyWorld", "SpookyTime Duels"));
    private final NumberSetting griefSelection = this.register(new NumberSetting("Grief Number", "ReallyWorld grief number.", 1.0, 1.0, 70.0, 1.0));
    private final NumberSetting clickDelay = this.register(new NumberSetting("Delay", "Delay between actions in seconds.", 0.35, 0.1, 2.0, 0.05));
    private long lastActionTime;
    private long lastScreenChangeTime;
    private long lastJoinAttemptTime;
    private boolean retryQueued;
    private boolean successNotified;
    private String lastScreenSignature = "";

    public JoinerHelper() {
        super("Joiner Helper", "Automatically joins the selected server.", ModuleCategory.MISC);
        instance = this;
        this.griefSelection.visibleWhen(() -> this.serverSelection.is("ReallyWorld"));
    }

    public static JoinerHelper getInstance() {
        return instance;
    }

    @Override
    protected void onEnable() {
        this.resetState(true);
    }

    @Override
    protected void onDisable() {
        this.resetState(false);
    }

    @SubscribeEvent
    private void onTick(TickEvent event) {
        GenericContainerScreen container;
        block19: {
            block18: {
                if (JoinerHelper.mc.player == null || JoinerHelper.mc.interactionManager == null || mc.getNetworkHandler() == null) {
                    return;
                }
                if (GLFW.glfwGetKey((long)mc.getWindow().getHandle(), (int)260) == 1) {
                    this.setEnabled(false);
                    return;
                }
                if (!this.isCurrentServerSupported()) {
                    return;
                }
                this.updateScreenSignature();
                if (this.isAlreadyOnTarget()) {
                    this.retryQueued = false;
                    this.lastJoinAttemptTime = 0L;
                    if (!this.successNotified) {
                        this.successNotified = true;
                        if (this.serverSelection.is("ReallyWorld")) {
                            ChatMessage.brandmessage("Joined Grief #" + this.targetGrief());
                        } else {
                            ChatMessage.brandmessage("Joined SpookyTime Duels");
                        }
                    }
                    if (this.serverSelection.is("SpookyTime Duels")) {
                        this.setEnabled(false);
                    }
                    return;
                }
                if (JoinerHelper.mc.currentScreen == null) {
                    if (!this.retryQueued) {
                        return;
                    }
                    if (this.lastJoinAttemptTime > 0L && System.currentTimeMillis() - this.lastJoinAttemptTime < 5000L) {
                        return;
                    }
                    if (this.canAct(this.baseDelayMs() + 120L)) {
                        this.openSelector();
                    }
                    return;
                }
                Screen screen2 = JoinerHelper.mc.currentScreen;
                if (!(screen2 instanceof GenericContainerScreen)) break block18;
                container = (GenericContainerScreen)screen2;
                if (this.screenSettled()) break block19;
            }
            return;
        }
        if (this.serverSelection.is("ReallyWorld")) {
            this.handleReallyWorld(container);
        } else if (this.serverSelection.is("SpookyTime Duels")) {
            this.handleSpookyTime(container);
        }
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        Packet<?> packet2;
        if (!event.isReceive() || !((packet2 = event.getPacket()) instanceof DisconnectS2CPacket)) {
            return;
        }
        DisconnectS2CPacket packet = (DisconnectS2CPacket)packet2;
        String message = JoinerHelper.clean(packet.comp_2325() == null ? "" : packet.comp_2325().getString());
        if (!JoinerHelper.containsAny(message, "\u043a \u0441\u043e\u0436\u0430\u043b\u0435\u043d\u0438\u044e \u0441\u0435\u0440\u0432\u0435\u0440 \u043f\u0435\u0440\u0435\u043f\u043e\u043b\u043d\u0435\u043d", "\u0441\u0435\u0440\u0432\u0435\u0440 \u043f\u0435\u0440\u0435\u043f\u043e\u043b\u043d\u0435\u043d", "\u0441\u0435\u0440\u0432\u0435\u0440 \u0437\u0430\u043f\u043e\u043b\u043d\u0435\u043d", "\u043f\u043e\u0434\u043e\u0436\u0434\u0438\u0442\u0435 20 \u0441\u0435\u043a\u0443\u043d\u0434", "\u043f\u043e\u0434\u043e\u0436\u0434\u0438\u0442\u0435 \u043d\u0435\u0441\u043a\u043e\u043b\u044c\u043a\u043e \u0441\u0435\u043a\u0443\u043d\u0434 \u043f\u0435\u0440\u0435\u0434 \u043f\u043e\u0432\u0442\u043e\u0440\u043d\u044b\u043c \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u0435\u043c", "\u0432\u044b \u0443\u0436\u0435 \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u044b \u043d\u0430 \u044d\u0442\u043e\u0442 \u0441\u0435\u0440\u0432\u0435\u0440", "\u0432\u044b \u0431\u044b\u043b\u0438 \u043a\u0438\u043a\u043d\u0443\u0442\u044b", "\u0431\u043e\u043b\u044c\u0448\u043e\u0439 \u043f\u043e\u0442\u043e\u043a \u0438\u0433\u0440\u043e\u043a\u043e\u0432")) {
            return;
        }
        this.retryQueued = true;
        this.successNotified = false;
        this.lastJoinAttemptTime = 0L;
        this.lastActionTime = 0L;
        this.lastScreenChangeTime = System.currentTimeMillis();
    }

    private void handleReallyWorld(GenericContainerScreen container) {
        String title = JoinerHelper.clean(container.getTitle().getString());
        ScreenHandler menu = container.getScreenHandler();
        int targetGrief = this.targetGrief();
        if (title.contains("\u0432\u044b\u0431\u043e\u0440 \u043c\u0438\u0440\u0430 \u0433\u0440\u0438\u0444\u0430")) {
            int currentPage = this.parseCurrentPage(title);
            int targetPage = this.getTargetPage(targetGrief);
            if (currentPage != -1 && currentPage != targetPage) {
                if (currentPage < targetPage) {
                    int nextPageSlot = this.findSlotByName(menu, "\u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0430\u044f \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0430");
                    if (nextPageSlot != -1 && this.canAct(this.pageDelayMs())) {
                        this.clickContainerSlot(menu.syncId, nextPageSlot);
                    }
                } else {
                    int previousPageSlot = this.findSlotByName(menu, "\u043f\u0440\u0435\u0434\u044b\u0434\u0443\u0449\u0430\u044f \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0430");
                    if (previousPageSlot != -1 && this.canAct(this.pageDelayMs())) {
                        this.clickContainerSlot(menu.syncId, previousPageSlot);
                    }
                }
                return;
            }
            int griefSlot = this.findSlotByName(menu, "\u0433\u0440\u0438\u0444 #" + targetGrief);
            if (griefSlot != -1 && this.canAct(this.targetDelayMs())) {
                this.clickContainerSlot(menu.syncId, griefSlot);
                this.lastJoinAttemptTime = System.currentTimeMillis();
            }
            return;
        }
        int survivalSlot = this.findSlotByName(menu, "\u0433\u0440\u0438\u0444\u0435\u0440\u0441\u043a\u043e\u0435 \u0432\u044b\u0436\u0438\u0432\u0430\u043d\u0438\u0435");
        if (survivalSlot != -1 && this.canAct(this.menuDelayMs())) {
            this.clickContainerSlot(menu.syncId, survivalSlot);
        }
    }

    private void handleSpookyTime(GenericContainerScreen container) {
        String title = JoinerHelper.clean(container.getTitle().getString());
        ScreenHandler menu = container.getScreenHandler();
        if (title.contains("\u0432\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0440\u0435\u0436\u0438\u043c")) {
            int duelsModeSlot = this.findSlotByName(menu, "\u0434\u0443\u044d\u043b\u0438 1.16.5");
            if (duelsModeSlot == -1) {
                duelsModeSlot = this.findSlotByItem(menu, Items.RESPAWN_ANCHOR);
            }
            if (duelsModeSlot == -1) {
                duelsModeSlot = this.findNonEmptySlot(menu, 14);
            }
            if (duelsModeSlot == -1) {
                duelsModeSlot = this.findSlotByName(menu, "\u0434\u0443\u044d\u043b\u0438");
            }
            if (duelsModeSlot != -1 && this.canAct(this.menuDelayMs())) {
                this.clickContainerSlot(menu.syncId, duelsModeSlot);
            }
            return;
        }
        int duelServerSlot = this.findSlotByName(menu, "1duels");
        if (duelServerSlot == -1) {
            duelServerSlot = this.findSlotByName(menu, "1 \u0434\u0443\u044d\u043b");
        }
        if (duelServerSlot == -1) {
            duelServerSlot = this.findSlotByItem(menu, Items.STICKY_PISTON);
        }
        if (duelServerSlot != -1 && this.canAct(this.targetDelayMs())) {
            this.clickContainerSlot(menu.syncId, duelServerSlot);
            this.lastJoinAttemptTime = System.currentTimeMillis();
            return;
        }
        int duelsSlot = this.findSlotByName(menu, "\u0434\u0443\u044d\u043b\u0438");
        if (duelsSlot != -1 && this.canAct(this.menuDelayMs())) {
            this.clickContainerSlot(menu.syncId, duelsSlot);
        }
    }

    private boolean isAlreadyOnTarget() {
        return this.serverSelection.is("SpookyTime Duels") ? this.isOnSpookyDuels() : this.isOnSelectedReallyWorldGrief();
    }

    private boolean isOnSelectedReallyWorldGrief() {
        if (JoinerHelper.mc.world == null) {
            return false;
        }
        String targetName = "\u0433\u0440\u0438\u0444 #" + this.targetGrief();
        Scoreboard scoreboard = JoinerHelper.mc.world.getScoreboard();
        ScoreboardObjective objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (objective == null) {
            return false;
        }
        if (JoinerHelper.clean(objective.getDisplayName().getString()).contains(targetName)) {
            return true;
        }
        for (ScoreboardEntry entry : scoreboard.getScoreboardEntries(objective)) {
            String row = JoinerHelper.clean(Team.decorateName((AbstractTeam)scoreboard.getScoreHolderTeam(entry.comp_2127()), (Text)entry.name()).getString());
            if (!row.contains(targetName)) continue;
            return true;
        }
        return false;
    }

    private boolean isOnSpookyDuels() {
        if (JoinerHelper.mc.world == null) {
            return false;
        }
        if (this.hasSpookySidebarWithDuelsMarker()) {
            return true;
        }
        if (this.lastJoinAttemptTime > 0L) {
            return this.hasSpookySidebarLoaded() || this.hasSpookyJoinHologram();
        }
        return false;
    }

    private boolean hasSpookySidebarWithDuelsMarker() {
        Scoreboard scoreboard = JoinerHelper.mc.world.getScoreboard();
        ScoreboardObjective objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (objective == null) {
            return false;
        }
        String header = JoinerHelper.clean(objective.getDisplayName().getString());
        if (!header.contains("spookytime.net")) {
            return false;
        }
        for (ScoreboardEntry entry : scoreboard.getScoreboardEntries(objective)) {
            String row = JoinerHelper.clean(Team.decorateName((AbstractTeam)scoreboard.getScoreHolderTeam(entry.comp_2127()), (Text)entry.name()).getString());
            if (!row.contains("\u0434\u0443\u044d\u043b") && !row.contains("duels") && !row.contains("1duels")) continue;
            return true;
        }
        return false;
    }

    private boolean hasSpookySidebarLoaded() {
        Scoreboard scoreboard = JoinerHelper.mc.world.getScoreboard();
        ScoreboardObjective objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (objective == null) {
            return false;
        }
        String header = JoinerHelper.clean(objective.getDisplayName().getString());
        int nonEmptyRows = 0;
        if (!header.isEmpty()) {
            ++nonEmptyRows;
            if (header.contains("spooky")) {
                return true;
            }
        }
        for (ScoreboardEntry entry : scoreboard.getScoreboardEntries(objective)) {
            String row = JoinerHelper.clean(Team.decorateName((AbstractTeam)scoreboard.getScoreHolderTeam(entry.comp_2127()), (Text)entry.name()).getString());
            if (row.isEmpty()) continue;
            ++nonEmptyRows;
            if (!row.contains("spooky") && !row.contains("\u0434\u043e\u043d\u0430\u0442") && !row.contains("donate") && !row.contains("\u043e\u043d\u043b\u0430\u0439\u043d") && !row.contains("online")) continue;
            return true;
        }
        return nonEmptyRows >= 3;
    }

    private boolean hasSpookyJoinHologram() {
        if (JoinerHelper.mc.player == null || JoinerHelper.mc.world == null) {
            return false;
        }
        for (Entity entity : JoinerHelper.mc.world.getEntities()) {
            String name;
            if (!entity.hasCustomName() || JoinerHelper.mc.player.squaredDistanceTo(entity) > 4096.0 || !(name = JoinerHelper.clean(entity.getDisplayName().getString())).contains("\u0434\u043e\u043d\u0430\u0442 \u0441\u0435\u0440\u0432\u0435\u0440\u0430") && (!name.contains("\u0434\u043e\u043d\u0430\u0442") || !name.contains("\u0441\u0435\u0440\u0432\u0435\u0440")) && !name.contains("donate server")) continue;
            return true;
        }
        return false;
    }

    private void openSelector() {
        int selectorSlot = this.findSelectorSlot();
        if (selectorSlot == -1) {
            return;
        }
        if (JoinerHelper.mc.player.getInventory().getSelectedSlot() != selectorSlot) {
            mc.getNetworkHandler().sendPacket((Packet)new UpdateSelectedSlotC2SPacket(selectorSlot));
            JoinerHelper.mc.player.getInventory().setSelectedSlot(selectorSlot);
        }
        InventoryUtils.use(Hand.MAIN_HAND);
        this.lastScreenChangeTime = this.lastActionTime = System.currentTimeMillis();
        this.successNotified = false;
    }

    private boolean isCurrentServerSupported() {
        if (this.serverSelection.is("ReallyWorld")) {
            return Network.isReallyWorld();
        }
        if (!this.serverSelection.is("SpookyTime Duels")) {
            return false;
        }
        if (Network.isSpookyTime()) {
            return true;
        }
        String address = mc.getNetworkHandler().getServerInfo() == null || JoinerHelper.mc.getNetworkHandler().getServerInfo().address == null ? "" : JoinerHelper.clean(JoinerHelper.mc.getNetworkHandler().getServerInfo().address);
        return address.contains("spooky") || JoinerHelper.clean(mc.getNetworkHandler().getBrand()).contains("spooky");
    }

    private int findSelectorSlot() {
        int preferredCompassSlot = this.findPreferredCompassSlot(0, 4);
        if (preferredCompassSlot != -1) {
            return preferredCompassSlot;
        }
        int compassSlot = InventoryUtils.findItemInHotbar(Items.COMPASS);
        if (compassSlot != -1) {
            return compassSlot;
        }
        for (int i = 0; i < 9; ++i) {
            ItemStack stack = JoinerHelper.mc.player.getInventory().getStack(i);
            String name = JoinerHelper.clean(stack.getName().getString());
            if (!name.contains("\u043a\u043e\u043c\u043f\u0430\u0441") && !name.contains("\u043c\u0435\u043d\u044e")) continue;
            return i;
        }
        return -1;
    }

    private int findPreferredCompassSlot(int ... hotbarSlots) {
        for (int hotbarSlot : hotbarSlots) {
            ItemStack stack;
            if (hotbarSlot < 0 || hotbarSlot > 8 || (stack = JoinerHelper.mc.player.getInventory().getStack(hotbarSlot)).isEmpty()) continue;
            if (stack.getItem() == Items.COMPASS) {
                return hotbarSlot;
            }
            String name = JoinerHelper.clean(stack.getName().getString());
            if (!name.contains("\u043a\u043e\u043c\u043f\u0430\u0441") && !name.contains("\u043c\u0435\u043d\u044e")) continue;
            return hotbarSlot;
        }
        return -1;
    }

    private int findSlotByName(ScreenHandler menu, String target) {
        String cleanTarget = JoinerHelper.clean(target);
        for (Slot slot : menu.slots) {
            String name;
            if (slot == null || slot.getStack().isEmpty() || !(name = JoinerHelper.clean(slot.getStack().getName().getString())).contains(cleanTarget)) continue;
            return slot.id;
        }
        return -1;
    }

    private int findSlotByItem(ScreenHandler menu, Item item) {
        for (Slot slot : menu.slots) {
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != item) continue;
            return slot.id;
        }
        return -1;
    }

    private int findNonEmptySlot(ScreenHandler menu, int slotId) {
        for (Slot slot : menu.slots) {
            if (slot == null || slot.id != slotId || slot.getStack().isEmpty()) continue;
            return slot.id;
        }
        return -1;
    }

    private void clickContainerSlot(int syncId, int slotId) {
        JoinerHelper.mc.interactionManager.clickSlot(syncId, slotId, 0, SlotActionType.PICKUP, (PlayerEntity)JoinerHelper.mc.player);
        this.lastActionTime = System.currentTimeMillis();
    }

    private int getTargetPage(int griefNumber) {
        return (Math.max(1, griefNumber) - 1) / 32 + 1;
    }

    private int parseCurrentPage(String title) {
        Matcher matcher = PAGE_PATTERN.matcher(title);
        if (!matcher.find()) {
            return -1;
        }
        try {
            return Integer.parseInt(matcher.group(1));
        }
        catch (NumberFormatException ignored) {
            return -1;
        }
    }

    private void updateScreenSignature() {
        Object currentSignature;
        Screen screen2 = JoinerHelper.mc.currentScreen;
        if (screen2 instanceof GenericContainerScreen) {
            GenericContainerScreen container = (GenericContainerScreen)screen2;
            currentSignature = container.getClass().getName() + "|" + JoinerHelper.clean(container.getTitle().getString());
        } else {
            currentSignature = JoinerHelper.mc.currentScreen != null ? JoinerHelper.mc.currentScreen.getClass().getName() : "";
        }
        if (!((String)currentSignature).equals(this.lastScreenSignature)) {
            this.lastScreenSignature = currentSignature;
            this.lastScreenChangeTime = System.currentTimeMillis();
        }
    }

    private boolean canAct(long delayMs) {
        return System.currentTimeMillis() - this.lastActionTime >= delayMs;
    }

    private boolean screenSettled() {
        return System.currentTimeMillis() - this.lastScreenChangeTime >= 180L;
    }

    private long baseDelayMs() {
        return (long)Math.max(100.0, (Double)this.clickDelay.getValue() * 1000.0);
    }

    private long menuDelayMs() {
        return this.baseDelayMs() + 60L;
    }

    private long pageDelayMs() {
        return this.baseDelayMs() + 110L;
    }

    private long targetDelayMs() {
        return this.baseDelayMs() + 90L;
    }

    private void resetState(boolean queueRetry) {
        this.lastActionTime = 0L;
        this.lastScreenChangeTime = 0L;
        this.lastJoinAttemptTime = 0L;
        this.retryQueued = queueRetry;
        this.successNotified = false;
        this.lastScreenSignature = "";
    }

    private int targetGrief() {
        return ((Double)this.griefSelection.getValue()).intValue();
    }

    private static String clean(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }
        StringBuilder out = new StringBuilder(value.length());
        boolean skipFormatting = false;
        for (int i = 0; i < value.length(); ++i) {
            char c = value.charAt(i);
            if (skipFormatting) {
                skipFormatting = false;
                continue;
            }
            if (c == '\u00a7') {
                skipFormatting = true;
                continue;
            }
            if (c == '\u00c2') continue;
            out.append(c == '\u00a0' ? (char)' ' : (char)c);
        }
        return out.toString().toLowerCase(Locale.ROOT).trim();
    }

    private static boolean containsAny(String value, String ... patterns) {
        for (String pattern : patterns) {
            if (!value.contains(pattern)) continue;
            return true;
        }
        return false;
    }
}

