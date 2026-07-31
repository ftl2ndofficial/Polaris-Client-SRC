package polaris.api.module.impl.misc;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.utils.network.Network;
import polaris.utils.player.BaritoneMovementHelper;
import polaris.utils.string.chat.ChatMessage;

public final class AutoEnd
extends Module {
    private final StringSetting stageCmd = this.register(new StringSetting("\u041a\u043e\u043c\u0430\u043d\u0434\u0430 stash", "\u0422\u0435\u043b\u0435\u043f\u043e\u0440\u0442 \u043d\u0430 stash/stage.", "clan home stage", 64));
    private final StringSetting endCmd = this.register(new StringSetting("\u041a\u043e\u043c\u0430\u043d\u0434\u0430 end", "\u0422\u0435\u043b\u0435\u043f\u043e\u0440\u0442 \u0432 \u044d\u043d\u0434.", "home end", 64));
    private final StringSetting consumableSign = this.register(new StringSetting("\u0422\u0430\u0431\u043b\u0438\u0447\u043a\u0430 \u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u0438", "\u0422\u0435\u043a\u0441\u0442 \u043d\u0430 \u0442\u0430\u0431\u043b\u0438\u0447\u043a\u0435 \u0443 \u0441\u0443\u043d\u0434\u0443\u043a\u0430 \u0441 \u0435\u0434\u043e\u0439/\u0438\u043d\u0432\u0438\u0437\u043e\u043c.", "\u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u0438", 48));
    private final StringSetting storageSign = this.register(new StringSetting("\u0422\u0430\u0431\u043b\u0438\u0447\u043a\u0430 \u0441\u043a\u043b\u0430\u0434", "\u0422\u0435\u043a\u0441\u0442 \u043d\u0430 \u0442\u0430\u0431\u043b\u0438\u0447\u043a\u0435 \u0443 \u0441\u0443\u043d\u0434\u0443\u043a\u0430 \u0434\u043b\u044f \u0441\u0434\u0430\u0447\u0438 \u043b\u0443\u0442\u0430.", "\u0441\u043a\u043b\u0430\u0434", 48));
    private final NumberSetting tpDelay = this.register(new NumberSetting("TP delay (\u0441)", "\u041e\u0436\u0438\u0434\u0430\u043d\u0438\u0435 \u043f\u043e\u0441\u043b\u0435 /\u043a\u043e\u043c\u0430\u043d\u0434\u044b (8\u0441).", 8.0, 3.0, 20.0, 0.5));
    private final NumberSetting foodCount = this.register(new NumberSetting("\u0415\u0434\u0430 (\u0448\u0442)", "\u0421\u043a\u043e\u043b\u044c\u043a\u043e \u0435\u0434\u044b \u0431\u0440\u0430\u0442\u044c \u0438\u0437 \u00ab\u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u0438\u00bb.", 16.0, 0.0, 64.0, 1.0));
    private final NumberSetting invisCount = this.register(new NumberSetting("\u0418\u043d\u0432\u0438\u0437 (\u0448\u0442)", "\u0421\u043a\u043e\u043b\u044c\u043a\u043e \u0437\u0435\u043b\u0438\u0439 \u043d\u0435\u0432\u0438\u0434\u0438\u043c\u043e\u0441\u0442\u0438 \u0431\u0440\u0430\u0442\u044c (\u043f\u043e\u0442\u043e\u043c \u0432\u044b\u043f\u0438\u0442\u044c 1).", 2.0, 1.0, 16.0, 1.0));
    private final NumberSetting scanRange = this.register(new NumberSetting("\u0421\u043a\u0430\u043d range", "\u041f\u043e\u0438\u0441\u043a \u0432\u0430\u0437 / suspicious sand.", 48.0, 16.0, 96.0, 4.0));
    private final NumberSetting fullRows = this.register(new NumberSetting("\u0421\u0442\u0440\u043e\u043a \u043b\u0443\u0442\u0430", "\u0415\u0441\u043b\u0438 \u0437\u0430\u043f\u043e\u043b\u043d\u0435\u043d\u043e > N*9 \u0441\u043b\u043e\u0442\u043e\u0432 \u0440\u0435\u0441\u0443\u0440\u0441\u0430\u043c\u0438 \u2192 deposit.", 2.0, 1.0, 4.0, 1.0));
    private final NumberSetting pvpWalk = this.register(new NumberSetting("\u041e\u0442\u0445\u043e\u0434 PVP (\u0431)", "\u041e\u0442\u043e\u0439\u0442\u0438 \u043d\u0430 N \u0431\u043b\u043e\u043a\u043e\u0432 \u043f\u043e\u043a\u0430 \u0432\u0438\u0441\u0438\u0442 \u041f\u0412\u041f.", 40.0, 10.0, 80.0, 5.0));
    private final NumberSetting actionDelay = this.register(new NumberSetting("\u041a\u043b\u0438\u043a delay (\u043c\u0441)", "\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u043a\u043b\u0438\u043a\u043e\u0432 \u043f\u043e \u0441\u0443\u043d\u0434\u0443\u043a\u0443.", 120.0, 40.0, 400.0, 10.0));
    private final BooleanSetting useBaritone = this.register(new BooleanSetting("Baritone", "\u0425\u043e\u0434\u044c\u0431\u0430 \u043a \u0432\u0430\u0437\u0430\u043c / sand / \u043e\u0442\u0445\u043e\u0434.", true));
    private final BooleanSetting hotbarToInv = this.register(new BooleanSetting("\u0425\u043e\u0442\u0431\u0430\u0440 \u2192 \u0438\u043d\u0432", "\u0421\u0440\u0430\u0437\u0443 \u043f\u0435\u0440\u0435\u043a\u043b\u0430\u0434\u044b\u0432\u0430\u0442\u044c \u0440\u0435\u0441\u0443\u0440\u0441\u044b \u0441 \u0445\u043e\u0442\u0431\u0430\u0440\u0430 \u0432 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c.", true));
    private final BooleanSetting notify = this.register(new BooleanSetting("\u0427\u0430\u0442", "\u041b\u043e\u0433\u0438 AutoEnd.", true));
    private State state = State.BOOT;
    private long stateEnterMs;
    private long lastActionMs;
    private long lastHotbarTidyMs;
    private long tpSentMs;
    private BlockPos targetPos;
    private BlockPos chestPos;
    private int takenFood;
    private int takenInvis;
    private boolean hadBrush;
    private boolean brushedThisCycle;
    private boolean sawPvpAfterBrush;
    private int breakTicks;
    private int stallTicks;
    private double walkAwayX;
    private double walkAwayZ;
    private boolean drinkingInvis;
    private long drinkStartMs;
    private boolean deathPending;
    private boolean tidyingHotbar;
    private State resumeAfterTidy;
    private long lastWanderMs;

    public AutoEnd() {
        super("AutoEnd", "Stash \u00ab\u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u0438\u00bb\u2192\u0438\u043d\u0432\u0438\u0437\u2192end\u2192\u043b\u0443\u0442\u2192stash \u00ab\u0441\u043a\u043b\u0430\u0434\u00bb.", ModuleCategory.MISC);
    }

    @Override
    protected void onEnable() {
        if (!BaritoneMovementHelper.isAvailable() && ((Boolean)this.useBaritone.getValue()).booleanValue()) {
            this.log("\u00a7eBaritone \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d \u2014 \u0445\u043e\u0434\u044c\u0431\u0430 \u043a \u0441\u0443\u043d\u0434\u0443\u043a\u0430\u043c/\u0432\u0430\u0437\u0430\u043c \u0445\u0443\u0436\u0435.");
        }
        this.resetCycle(true);
        this.setState(State.TP_STAGE_CMD);
        this.log("\u00a7aAutoEnd ON \u00a77\u00b7 \u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u0438=\u00ab" + (String)this.consumableSign.getValue() + "\u00bb \u00b7 \u0441\u043a\u043b\u0430\u0434=\u00ab" + (String)this.storageSign.getValue() + "\u00bb");
    }

    @Override
    protected void onDisable() {
        BaritoneMovementHelper.cancel();
        this.closeScreen();
        if (mc != null && AutoEnd.mc.options != null) {
            AutoEnd.mc.options.useKey.setPressed(false);
        }
        this.drinkingInvis = false;
        this.state = State.BOOT;
        this.log("\u00a7cAutoEnd OFF");
    }

    private void resetCycle(boolean full) {
        BaritoneMovementHelper.cancel();
        this.targetPos = null;
        this.chestPos = null;
        this.takenFood = 0;
        this.takenInvis = 0;
        this.hadBrush = false;
        this.brushedThisCycle = false;
        this.sawPvpAfterBrush = false;
        this.breakTicks = 0;
        this.stallTicks = 0;
        this.drinkingInvis = false;
        this.drinkStartMs = 0L;
        if (full) {
            this.lastActionMs = 0L;
        }
    }

    private void setState(State next) {
        if (this.state != next && ((Boolean)this.notify.getValue()).booleanValue() && (next == State.TP_STAGE_CMD || next == State.TP_END_CMD || next == State.TP_DEPOSIT_CMD || next == State.DEATH_RECOVER || next == State.WAIT_PVP || next == State.DEPOSIT || next == State.FIND_CONSUMABLES || next == State.FIND_STORAGE || next == State.FARM_LOOP || next == State.TP_END_WAIT)) {
            this.log("\u00a77\u2192 \u00a7f" + next.name());
        }
        this.state = next;
        this.stateEnterMs = System.currentTimeMillis();
        this.stallTicks = 0;
    }

    @SubscribeEvent
    private void onTick(TickEvent.Pre event) {
        MinecraftClient mc = event.getClient();
        if (mc == null || mc.player == null || mc.world == null) {
            return;
        }
        if (mc.player.isDead() || mc.currentScreen instanceof DeathScreen) {
            this.deathPending = true;
            if (this.state != State.DEATH_RECOVER) {
                BaritoneMovementHelper.cancel();
                this.setState(State.DEATH_RECOVER);
            }
        }
        Network.tick();
        if (this.state == State.TP_END_WAIT) {
            this.tickDrinkDuringEndTp(mc);
        }
        if (((Boolean)this.hotbarToInv.getValue()).booleanValue() && AutoEnd.shouldTidyHotbar(this.state)) {
            if (this.hotbarHasLoot(mc)) {
                boolean done;
                if (!this.tidyingHotbar) {
                    this.tidyingHotbar = true;
                    this.resumeAfterTidy = this.state;
                    BaritoneMovementHelper.cancel();
                }
                if (!(done = this.tidyHotbarToInventoryAll(mc))) {
                    this.holdEmptyHandWhileFarming(mc);
                    return;
                }
                this.tidyingHotbar = false;
                if (this.resumeAfterTidy == State.GO_POT || this.resumeAfterTidy == State.GO_SUSPICIOUS) {
                    this.setState(this.resumeAfterTidy);
                } else if (AutoEnd.isFarmState(this.resumeAfterTidy)) {
                    this.setState(State.FARM_LOOP);
                }
                this.resumeAfterTidy = null;
            } else {
                this.tidyingHotbar = false;
            }
        }
        if (this.state != State.TP_END_WAIT && this.state != State.BRUSH_SUSPICIOUS) {
            this.holdEmptyHandWhileFarming(mc);
        }
        switch (this.state.ordinal()) {
            case 0: {
                this.setState(State.TP_STAGE_CMD);
                break;
            }
            case 22: {
                this.tickDeath(mc);
                break;
            }
            case 1: {
                this.sendTp(mc, (String)this.stageCmd.getValue(), State.TP_STAGE_WAIT);
                break;
            }
            case 2: {
                this.waitTp(State.FIND_CONSUMABLES);
                break;
            }
            case 3: {
                this.findLabeledChest(mc, (String)this.consumableSign.getValue(), State.OPEN_CONSUMABLES, true);
                break;
            }
            case 4: {
                this.openChest(mc, State.LOOT_CONSUMABLES, true);
                break;
            }
            case 5: {
                this.lootConsumables(mc);
                break;
            }
            case 6: {
                this.drinkingInvis = false;
                this.drinkStartMs = 0L;
                this.sendTp(mc, (String)this.endCmd.getValue(), State.TP_END_WAIT);
                break;
            }
            case 7: {
                this.waitTpEnd(mc);
                break;
            }
            case 8: {
                this.farmLoop(mc);
                break;
            }
            case 9: {
                this.goToTarget(mc, State.BREAK_POT);
                break;
            }
            case 10: {
                this.breakPot(mc);
                break;
            }
            case 11: {
                this.pickupWait(mc);
                break;
            }
            case 12: {
                this.goToTarget(mc, State.BRUSH_SUSPICIOUS);
                break;
            }
            case 13: {
                this.brushSuspicious(mc);
                break;
            }
            case 14: {
                this.checkLoot(mc);
                break;
            }
            case 15: {
                this.walkAway(mc);
                break;
            }
            case 16: {
                this.waitPvp(mc);
                break;
            }
            case 17: {
                this.sendTp(mc, (String)this.stageCmd.getValue(), State.TP_DEPOSIT_WAIT);
                break;
            }
            case 18: {
                this.waitTp(State.FIND_STORAGE);
                break;
            }
            case 19: {
                this.findLabeledChest(mc, (String)this.storageSign.getValue(), State.OPEN_STORAGE, false);
                break;
            }
            case 20: {
                this.openChest(mc, State.DEPOSIT, false);
                break;
            }
            case 21: {
                this.deposit(mc);
                break;
            }
            default: {
                this.setState(State.TP_STAGE_CMD);
            }
        }
    }

    private static boolean shouldTidyHotbar(State s) {
        return s == State.FARM_LOOP || s == State.GO_POT || s == State.BREAK_POT || s == State.PICKUP_WAIT || s == State.GO_SUSPICIOUS || s == State.WALK_AWAY || s == State.WAIT_PVP || s == State.CHECK_LOOT;
    }

    private static boolean isFarmState(State s) {
        return s == State.FARM_LOOP || s == State.GO_POT || s == State.BREAK_POT || s == State.PICKUP_WAIT || s == State.GO_SUSPICIOUS || s == State.BRUSH_SUSPICIOUS;
    }

    private void tickDeath(MinecraftClient mc) {
        if (mc.player.isDead() || mc.currentScreen instanceof DeathScreen) {
            try {
                mc.player.requestRespawn();
                mc.setScreen(null);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                if (mc.getNetworkHandler() != null) {
                    mc.getNetworkHandler().sendPacket((Packet)new ClientStatusC2SPacket(ClientStatusC2SPacket.Mode.PERFORM_RESPAWN));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.deathPending = true;
            return;
        }
        if (this.deathPending || this.state == State.DEATH_RECOVER) {
            this.deathPending = false;
            this.resetCycle(true);
            this.log("\u00a7c\u0421\u043c\u0435\u0440\u0442\u044c \u2192 \u0441\u0440\u0430\u0437\u0443 /" + (String)this.stageCmd.getValue());
            this.sendTp(mc, (String)this.stageCmd.getValue(), State.TP_STAGE_WAIT);
        }
    }

    private void sendTp(MinecraftClient mc, String cmd, State waitState) {
        String c;
        if (mc.player.networkHandler == null) {
            return;
        }
        this.closeScreen();
        BaritoneMovementHelper.cancel();
        String string = c = cmd == null ? "" : cmd.trim();
        if (c.startsWith("/")) {
            c = c.substring(1);
        }
        try {
            mc.player.networkHandler.sendChatCommand(c);
        }
        catch (Throwable t) {
            try {
                mc.player.networkHandler.sendChatMessage("/" + c);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        this.tpSentMs = System.currentTimeMillis();
        this.setState(waitState);
        this.log("\u00a7b/" + c + " \u00a77\u2026 +" + ((Double)this.tpDelay.getValue()).intValue() + "s");
    }

    private void waitTp(State next) {
        long need = (long)((Double)this.tpDelay.getValue() * 1000.0);
        if (System.currentTimeMillis() - this.tpSentMs >= need) {
            this.setState(next);
        }
    }

    private void findLabeledChest(MinecraftClient mc, String signKey, State openState, boolean consumables) {
        BlockPos found = this.findChestWithSign(mc, signKey);
        if (found != null) {
            this.chestPos = found;
            this.targetPos = found;
            if (((Boolean)this.useBaritone.getValue()).booleanValue() && mc.player.squaredDistanceTo(Vec3d.ofCenter((Vec3i)found)) > 9.0) {
                BaritoneMovementHelper.goNear(found, 2);
            }
            this.setState(openState);
            this.log("\u00a7a\u0421\u0443\u043d\u0434\u0443\u043a \u00ab" + signKey + "\u00bb \u00a77@ \u00a7f" + found.getX() + " " + found.getY() + " " + found.getZ());
            return;
        }
        ++this.stallTicks;
        if (((Boolean)this.useBaritone.getValue()).booleanValue() && this.stallTicks % 50 == 20) {
            BlockPos o = mc.player.getBlockPos();
            BaritoneMovementHelper.goXZ(o.getX() + ThreadLocalRandom.current().nextInt(-8, 9), o.getZ() + ThreadLocalRandom.current().nextInt(-8, 9));
        }
        if (this.stallTicks > 160) {
            this.log("\u00a7c\u0421\u0443\u043d\u0434\u0443\u043a \u0441 \u0442\u0430\u0431\u043b\u0438\u0447\u043a\u043e\u0439 \u00ab" + signKey + "\u00bb \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d \u2014 \u0441\u043d\u043e\u0432\u0430 /" + (String)this.stageCmd.getValue());
            this.setState(State.TP_STAGE_CMD);
        }
    }

    private BlockPos findChestWithSign(MinecraftClient mc, String key) {
        if (key == null || key.isBlank()) {
            return null;
        }
        String k = AutoEnd.normalizeSign(key);
        BlockPos origin = mc.player.getBlockPos();
        int r = 32;
        BlockPos best = null;
        double bestD = Double.MAX_VALUE;
        for (int dx = -r; dx <= r; ++dx) {
            for (int dz = -r; dz <= r; ++dz) {
                for (int dy = -6; dy <= 8; ++dy) {
                    double d;
                    String sign;
                    boolean isChest;
                    BlockPos p = origin.add(dx, dy, dz);
                    if (!mc.world.isChunkLoaded(p)) continue;
                    Block block = mc.world.getBlockState(p).getBlock();
                    boolean bl = isChest = block == Blocks.CHEST || block == Blocks.TRAPPED_CHEST || block == Blocks.BARREL || mc.world.getBlockEntity(p) instanceof ChestBlockEntity;
                    if (!isChest || !(sign = AutoEnd.normalizeSign(this.nearbySignText(mc, p))).contains(k) && !AutoEnd.matchesSignVariants(sign, k) || !((d = p.getSquaredDistance((Vec3i)origin)) < bestD)) continue;
                    bestD = d;
                    best = p.toImmutable();
                }
            }
        }
        return best;
    }

    private static String normalizeSign(String s) {
        if (s == null) {
            return "";
        }
        return s.replaceAll("\u00a7.", "").toLowerCase(Locale.ROOT).replace('\u0451', '\u0435').replaceAll("\\s+", " ").trim();
    }

    private static boolean matchesSignVariants(String sign, String key) {
        if (sign.contains(key)) {
            return true;
        }
        if (key.startsWith("\u0440\u0430\u0441\u0445\u043e\u0434") && (sign.contains("\u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a") || sign.contains("\u0440\u0430\u0441\u0445\u043e\u0434\u043d"))) {
            return true;
        }
        return key.startsWith("\u0441\u043a\u043b\u0430\u0434") && (sign.contains("\u0441\u043a\u043b\u0430\u0434") || sign.contains("\u0440\u0435\u0441\u0443\u0440\u0441"));
    }

    private String nearbySignText(MinecraftClient mc, BlockPos chest) {
        StringBuilder sb = new StringBuilder();
        for (BlockPos p : BlockPos.iterate((BlockPos)chest.add(-2, -2, -2), (BlockPos)chest.add(2, 2, 2))) {
            BlockEntity blockEntity2 = mc.world.getBlockEntity(p);
            if (!(blockEntity2 instanceof SignBlockEntity)) continue;
            SignBlockEntity sign = (SignBlockEntity)blockEntity2;
            sb.append(AutoEnd.readSign(sign)).append(' ');
        }
        return sb.toString().replaceAll("\u00a7.", "");
    }

    private static String readSign(SignBlockEntity sign) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Text line : sign.getFrontText().getMessages(false)) {
                sb.append(line.getString()).append(' ');
            }
            for (Text line : sign.getBackText().getMessages(false)) {
                sb.append(line.getString()).append(' ');
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return sb.toString();
    }

    private void openChest(MinecraftClient mc, State next, boolean consumables) {
        if (this.chestPos == null) {
            this.setState(consumables ? State.FIND_CONSUMABLES : State.FIND_STORAGE);
            return;
        }
        if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
            BaritoneMovementHelper.cancel();
            this.setState(next);
            return;
        }
        double dist = mc.player.squaredDistanceTo(Vec3d.ofCenter((Vec3i)this.chestPos));
        if (((Boolean)this.useBaritone.getValue()).booleanValue() && dist > 12.0) {
            if (!BaritoneMovementHelper.isBusy() || this.stallTicks % 30 == 0) {
                BaritoneMovementHelper.goNear(this.chestPos, 2);
            }
            ++this.stallTicks;
            return;
        }
        if (!this.actionReady()) {
            return;
        }
        BaritoneMovementHelper.cancel();
        this.interactBlock(mc, this.chestPos);
        this.lastActionMs = System.currentTimeMillis();
        if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
            this.setState(next);
            return;
        }
        if (System.currentTimeMillis() - this.stateEnterMs > 10000L) {
            this.log("\u00a7e\u041d\u0435 \u043e\u0442\u043a\u0440\u044b\u043b\u0441\u044f \u0441\u0443\u043d\u0434\u0443\u043a \u00ab" + (consumables ? (String)this.consumableSign.getValue() : (String)this.storageSign.getValue()) + "\u00bb \u2014 \u0438\u0449\u0435\u043c \u0441\u043d\u043e\u0432\u0430");
            this.setState(consumables ? State.FIND_CONSUMABLES : State.FIND_STORAGE);
        }
    }

    private void lootConsumables(MinecraftClient mc) {
        ScreenHandler menu = mc.player.currentScreenHandler;
        if (menu == null || menu.slots.size() <= 36 || mc.currentScreen == null) {
            this.setState(State.OPEN_CONSUMABLES);
            return;
        }
        int needFood = ((Double)this.foodCount.getValue()).intValue();
        int needInvis = ((Double)this.invisCount.getValue()).intValue();
        int haveFood = this.countInPlayer(mc, this::isFoodItem);
        int haveInvis = this.countInPlayer(mc, this::isInvisPotion);
        int wantFood = Math.max(0, needFood - haveFood);
        int wantInvis = Math.max(0, needInvis - haveInvis);
        if (wantFood <= 0 && wantInvis <= 0) {
            this.closeScreen();
            this.log("\u00a7a\u0420\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u0438 \u0432\u0437\u044f\u0442\u044b \u2192 TP end (\u0438\u043d\u0432\u0438\u0437 \u043f\u044c\u0451\u043c \u0432\u043e \u0432\u0440\u0435\u043c\u044f TP)");
            this.drinkingInvis = false;
            this.setState(State.TP_END_CMD);
            return;
        }
        if (!this.actionReady()) {
            return;
        }
        int chestSlots = menu.slots.size() - 36;
        if (chestSlots < 1) {
            int n;
            if (menu instanceof GenericContainerScreenHandler) {
                GenericContainerScreenHandler cm = (GenericContainerScreenHandler)menu;
                n = cm.getRows() * 9;
            } else {
                n = 27;
            }
            chestSlots = n;
        }
        for (int i = 0; i < chestSlots; ++i) {
            Slot slot = menu.getSlot(i);
            if (slot == null || !slot.hasStack()) continue;
            ItemStack st = slot.getStack();
            boolean take = false;
            if (wantInvis > 0 && this.isInvisPotion(st)) {
                take = true;
            } else if (wantFood > 0 && this.isFoodItem(st)) {
                take = true;
            }
            if (!take) continue;
            mc.interactionManager.clickSlot(menu.syncId, i, 0, SlotActionType.QUICK_MOVE, (PlayerEntity)mc.player);
            this.lastActionMs = System.currentTimeMillis();
            if (((Boolean)this.notify.getValue()).booleanValue()) {
                this.log("\u00a77+ \u00a7f" + st.getName().getString());
            }
            return;
        }
        this.closeScreen();
        this.log("\u00a7e\u0412 \u00ab\u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u0438\u00bb \u043f\u0443\u0441\u0442\u043e/\u043d\u0435 \u0440\u0430\u0441\u043f\u043e\u0437\u043d\u0430\u043d\u043e \u2192 TP end");
        this.drinkingInvis = false;
        this.setState(State.TP_END_CMD);
    }

    private void waitTpEnd(MinecraftClient mc) {
        boolean timeUp;
        long need = (long)((Double)this.tpDelay.getValue() * 1000.0);
        boolean bl = timeUp = System.currentTimeMillis() - this.tpSentMs >= need;
        if (timeUp) {
            if (mc.options != null) {
                mc.options.useKey.setPressed(false);
            }
            this.drinkingInvis = false;
            this.setState(State.FARM_LOOP);
            this.log("\u00a7a\u0412 \u044d\u043d\u0434\u0435 \u2192 \u043f\u043e\u0441\u0442\u043e\u044f\u043d\u043d\u044b\u0439 \u043e\u0431\u0445\u043e\u0434 + \u0441\u043a\u0430\u043d");
        }
    }

    private void tickDrinkDuringEndTp(MinecraftClient mc) {
        if (mc.player == null || mc.interactionManager == null) {
            return;
        }
        try {
            if (mc.player.hasStatusEffect(StatusEffects.INVISIBILITY)) {
                if (mc.options != null) {
                    mc.options.useKey.setPressed(false);
                }
                this.drinkingInvis = false;
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (this.drinkingInvis) {
            if (mc.player.isUsingItem()) {
                mc.options.useKey.setPressed(true);
                return;
            }
            if (System.currentTimeMillis() - this.drinkStartMs < 1800L) {
                this.startDrinkUse(mc);
            } else {
                mc.options.useKey.setPressed(false);
                this.drinkingInvis = false;
            }
            return;
        }
        int slot = this.findInvisHotbar(mc);
        if (slot < 0) {
            int inv = this.findInvisInventory(mc);
            if (inv >= 0) {
                int containerFrom = inv < 9 ? inv + 36 : inv;
                int emptyHot = AutoEnd.findEmptyHotbarSlot(mc);
                int hotBtn = emptyHot >= 0 ? emptyHot : 0;
                try {
                    mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, containerFrom, hotBtn, SlotActionType.SWAP, (PlayerEntity)mc.player);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            return;
        }
        this.startDrinkUse(mc);
    }

    private void startDrinkUse(MinecraftClient mc) {
        int slot = this.findInvisHotbar(mc);
        if (slot < 0 || mc.interactionManager == null) {
            return;
        }
        mc.player.getInventory().setSelectedSlot(slot);
        mc.interactionManager.interactItem((PlayerEntity)mc.player, Hand.MAIN_HAND);
        mc.options.useKey.setPressed(true);
        this.drinkingInvis = true;
        this.drinkStartMs = System.currentTimeMillis();
        this.lastActionMs = System.currentTimeMillis();
        if (!this.drinkingInvis || System.currentTimeMillis() - this.stateEnterMs < 500L) {
            this.log("\u00a7d\u041f\u044c\u0451\u043c \u0438\u043d\u0432\u0438\u0437 \u0432\u043e \u0432\u0440\u0435\u043c\u044f TP\u2026");
        }
    }

    private int findInvisHotbar(MinecraftClient mc) {
        for (int i = 0; i < 9; ++i) {
            if (!this.isInvisPotion(mc.player.getInventory().getStack(i))) continue;
            return i;
        }
        return -1;
    }

    private int findInvisInventory(MinecraftClient mc) {
        for (int i = 9; i < 36; ++i) {
            if (!this.isInvisPotion(mc.player.getInventory().getStack(i))) continue;
            return i;
        }
        return -1;
    }

    private void farmLoop(MinecraftClient mc) {
        BlockPos pot;
        if (this.resourceFilledSlots(mc) > ((Double)this.fullRows.getValue()).intValue() * 9) {
            BaritoneMovementHelper.cancel();
            this.setState(State.TP_DEPOSIT_CMD);
            return;
        }
        if (this.hasBrush(mc)) {
            this.hadBrush = true;
            BlockPos sand = this.findNearest(mc, this::isSuspicious);
            if (sand != null) {
                this.targetPos = sand;
                this.setState(State.GO_SUSPICIOUS);
                return;
            }
        }
        if ((pot = this.findNearest(mc, this::isDecoratedPot)) != null) {
            this.targetPos = pot;
            this.setState(State.GO_POT);
            return;
        }
        this.ensureWandering(mc);
        ++this.stallTicks;
    }

    private void ensureWandering(MinecraftClient mc) {
        if (!((Boolean)this.useBaritone.getValue()).booleanValue()) {
            return;
        }
        long now = System.currentTimeMillis();
        boolean busy = BaritoneMovementHelper.isBusy();
        if (!busy || now - this.lastWanderMs > 12000L) {
            BlockPos o = mc.player.getBlockPos();
            int dx = ThreadLocalRandom.current().nextInt(-80, 81);
            int dz = ThreadLocalRandom.current().nextInt(-80, 81);
            if (Math.abs(dx) < 20 && Math.abs(dz) < 20) {
                dx = 30 + ThreadLocalRandom.current().nextInt(40);
                dz = ThreadLocalRandom.current().nextBoolean() ? dz : -dz;
            }
            BaritoneMovementHelper.goXZ(o.getX() + dx, o.getZ() + dz);
            this.lastWanderMs = now;
        }
    }

    private void goToTarget(MinecraftClient mc, State arrived) {
        boolean arrivedOk;
        if (this.targetPos == null) {
            this.setState(State.FARM_LOOP);
            return;
        }
        if (mc.world.getBlockState(this.targetPos).isAir()) {
            if (arrived == State.BREAK_POT) {
                this.setState(State.PICKUP_WAIT);
            } else {
                this.setState(State.FARM_LOOP);
            }
            return;
        }
        boolean onPot = this.isStandingOn(mc, this.targetPos);
        double dist = mc.player.squaredDistanceTo(Vec3d.ofCenter((Vec3i)this.targetPos));
        boolean bl = arrived == State.BREAK_POT ? onPot : (arrivedOk = dist <= 9.0);
        if (arrivedOk) {
            BaritoneMovementHelper.cancel();
            this.setState(arrived);
            return;
        }
        if (((Boolean)this.useBaritone.getValue()).booleanValue()) {
            int near;
            int n = near = arrived == State.BREAK_POT ? 0 : 1;
            if (!BaritoneMovementHelper.isBusy() || this.stallTicks % 25 == 0) {
                BaritoneMovementHelper.goNear(this.targetPos, near);
            }
        } else {
            this.faceBlock(mc, this.targetPos);
        }
        ++this.stallTicks;
        if (this.stallTicks > 350) {
            this.targetPos = null;
            this.setState(State.FARM_LOOP);
        }
    }

    private boolean isStandingOn(MinecraftClient mc, BlockPos pot) {
        BlockPos feet = mc.player.getBlockPos();
        if (feet.getX() == pot.getX() && feet.getZ() == pot.getZ()) {
            return Math.abs(feet.getY() - pot.getY()) <= 1;
        }
        return feet.getX() == pot.getX() && feet.getZ() == pot.getZ() && feet.getY() == pot.getY() + 1;
    }

    private void breakPot(MinecraftClient mc) {
        if (this.targetPos == null || mc.world.getBlockState(this.targetPos).isAir()) {
            this.setState(State.PICKUP_WAIT);
            return;
        }
        if (!this.isStandingOn(mc, this.targetPos)) {
            this.setState(State.GO_POT);
            return;
        }
        BaritoneMovementHelper.cancel();
        this.faceBlock(mc, this.targetPos);
        if (mc.interactionManager != null) {
            Direction face = Direction.UP;
            if (this.breakTicks == 0) {
                mc.interactionManager.attackBlock(this.targetPos, face);
            }
            mc.interactionManager.updateBlockBreakingProgress(this.targetPos, face);
            mc.player.swingHand(Hand.MAIN_HAND);
        }
        ++this.breakTicks;
        if (mc.world.getBlockState(this.targetPos).isAir()) {
            this.breakTicks = 0;
            this.setState(State.PICKUP_WAIT);
            return;
        }
        if (this.breakTicks > 0 && this.breakTicks % 40 == 0 && mc.interactionManager != null) {
            mc.interactionManager.attackBlock(this.targetPos, Direction.UP);
        }
        if (this.breakTicks > 120) {
            this.breakTicks = 0;
            this.setState(State.PICKUP_WAIT);
        }
    }

    private void pickupWait(MinecraftClient mc) {
        if (System.currentTimeMillis() - this.stateEnterMs < 600L) {
            return;
        }
        boolean brushNow = this.hasBrush(mc);
        if (brushNow) {
            this.hadBrush = true;
            BlockPos sand = this.findNearest(mc, this::isSuspicious);
            if (sand != null) {
                this.targetPos = sand;
                this.setState(State.GO_SUSPICIOUS);
                return;
            }
        }
        this.setState(State.FARM_LOOP);
    }

    private void brushSuspicious(MinecraftClient mc) {
        if (!this.hasBrush(mc)) {
            this.brushedThisCycle = true;
            if (Network.isPvp()) {
                this.sawPvpAfterBrush = true;
            }
            this.targetPos = null;
            this.setState(State.CHECK_LOOT);
            return;
        }
        if (this.targetPos == null || !this.isSuspicious(mc.world.getBlockState(this.targetPos))) {
            BlockPos sand = this.findNearest(mc, this::isSuspicious);
            if (sand == null) {
                this.setState(State.CHECK_LOOT);
                return;
            }
            this.targetPos = sand;
            this.setState(State.GO_SUSPICIOUS);
            return;
        }
        if (mc.player.squaredDistanceTo(Vec3d.ofCenter((Vec3i)this.targetPos)) > 16.0) {
            this.setState(State.GO_SUSPICIOUS);
            return;
        }
        BaritoneMovementHelper.cancel();
        int brushSlot = this.findBrushHotbar(mc);
        if (brushSlot >= 0) {
            mc.player.getInventory().setSelectedSlot(brushSlot);
        }
        this.faceBlock(mc, this.targetPos);
        if (mc.interactionManager != null && this.actionReady()) {
            Vec3d hit = Vec3d.ofCenter((Vec3i)this.targetPos).add(0.0, 0.5, 0.0);
            BlockHitResult bhr = new BlockHitResult(hit, Direction.UP, this.targetPos, false);
            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, bhr);
            mc.player.swingHand(Hand.MAIN_HAND);
            this.lastActionMs = System.currentTimeMillis();
            this.brushedThisCycle = true;
        }
        if (mc.interactionManager != null && this.breakTicks % 5 == 0) {
            mc.interactionManager.attackBlock(this.targetPos, Direction.UP);
            mc.interactionManager.updateBlockBreakingProgress(this.targetPos, Direction.UP);
        }
        ++this.breakTicks;
        if (Network.isPvp()) {
            this.sawPvpAfterBrush = true;
        }
        if (mc.world.getBlockState(this.targetPos).isAir()) {
            BlockPos next = this.findNearest(mc, this::isSuspicious);
            if (next != null && this.hasBrush(mc)) {
                this.targetPos = next;
                this.breakTicks = 0;
                this.setState(State.GO_SUSPICIOUS);
            } else {
                this.setState(State.CHECK_LOOT);
            }
        }
        if (this.breakTicks > 600) {
            this.setState(State.CHECK_LOOT);
        }
    }

    private void checkLoot(MinecraftClient mc) {
        boolean afterBrush;
        if (Network.isPvp()) {
            this.sawPvpAfterBrush = true;
        }
        boolean full = this.resourceFilledSlots(mc) > ((Double)this.fullRows.getValue()).intValue() * 9;
        boolean bl = afterBrush = this.brushedThisCycle || this.hadBrush && !this.hasBrush(mc);
        if (afterBrush && (Network.isPvp() || this.sawPvpAfterBrush)) {
            this.prepareWalkAway(mc);
            this.setState(State.WALK_AWAY);
            return;
        }
        if (full) {
            this.setState(State.TP_DEPOSIT_CMD);
            return;
        }
        this.setState(State.FARM_LOOP);
    }

    private void prepareWalkAway(MinecraftClient mc) {
        double yaw = Math.toRadians(mc.player.getYaw() + (float)ThreadLocalRandom.current().nextInt(-90, 91));
        double dist = (Double)this.pvpWalk.getValue();
        this.walkAwayX = mc.player.getX() + -Math.sin(yaw) * dist;
        this.walkAwayZ = mc.player.getZ() + Math.cos(yaw) * dist;
        if (((Boolean)this.useBaritone.getValue()).booleanValue()) {
            BaritoneMovementHelper.goXZ((int)this.walkAwayX, (int)this.walkAwayZ);
        }
    }

    private void walkAway(MinecraftClient mc) {
        double dz;
        double dx;
        if (((Boolean)this.useBaritone.getValue()).booleanValue() && !BaritoneMovementHelper.isBusy()) {
            BaritoneMovementHelper.goXZ((int)this.walkAwayX, (int)this.walkAwayZ);
        }
        if ((dx = mc.player.getX() - this.walkAwayX) * dx + (dz = mc.player.getZ() - this.walkAwayZ) * dz < 36.0 || System.currentTimeMillis() - this.stateEnterMs > 15000L) {
            BaritoneMovementHelper.cancel();
            this.setState(State.WAIT_PVP);
        }
    }

    private void waitPvp(MinecraftClient mc) {
        Network.tick();
        if (!Network.isPvp()) {
            if (this.resourceFilledSlots(mc) > 0) {
                this.setState(State.TP_DEPOSIT_CMD);
            } else {
                this.setState(State.FARM_LOOP);
            }
            return;
        }
        if (System.currentTimeMillis() - this.stateEnterMs > 180000L) {
            this.setState(State.TP_DEPOSIT_CMD);
        }
    }

    private void deposit(MinecraftClient mc) {
        ScreenHandler screenHandler2 = mc.player.currentScreenHandler;
        if (!(screenHandler2 instanceof GenericContainerScreenHandler)) {
            this.setState(State.OPEN_STORAGE);
            return;
        }
        GenericContainerScreenHandler menu = (GenericContainerScreenHandler)screenHandler2;
        if (!this.actionReady()) {
            return;
        }
        int chestSize = menu.getRows() * 9;
        boolean moved = false;
        for (int i = chestSize; i < menu.slots.size(); ++i) {
            ItemStack st;
            Slot slot = menu.getSlot(i);
            if (slot == null || !slot.hasStack() || this.isKeepItem(st = slot.getStack()) || !this.isResourceLoot(st)) continue;
            mc.interactionManager.clickSlot(menu.syncId, i, 0, SlotActionType.QUICK_MOVE, (PlayerEntity)mc.player);
            this.lastActionMs = System.currentTimeMillis();
            moved = true;
            break;
        }
        if (!moved) {
            this.closeScreen();
            if (mc.options != null) {
                mc.options.useKey.setPressed(false);
            }
            this.resetCycle(false);
            this.log("\u00a7a\u0421\u043a\u043b\u0430\u0434: \u043b\u0443\u0442 \u0441\u0434\u0430\u043d \u2192 \u0441\u043d\u043e\u0432\u0430 end");
            this.setState(State.FIND_CONSUMABLES);
        }
    }

    private boolean actionReady() {
        return System.currentTimeMillis() - this.lastActionMs >= ((Double)this.actionDelay.getValue()).longValue();
    }

    private void holdEmptyHandWhileFarming(MinecraftClient mc) {
        if (mc.player == null) {
            return;
        }
        if (this.state == State.BRUSH_SUSPICIOUS || this.state == State.TP_END_WAIT) {
            return;
        }
        if (!AutoEnd.isFarmState(this.state) && this.state != State.WALK_AWAY && this.state != State.WAIT_PVP && this.state != State.CHECK_LOOT) {
            return;
        }
        if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
            return;
        }
        int empty = AutoEnd.findEmptyHotbarSlot(mc);
        if (empty < 0) {
            return;
        }
        if (mc.player.getInventory().getSelectedSlot() != empty) {
            mc.player.getInventory().setSelectedSlot(empty);
        }
    }

    private static int findEmptyHotbarSlot(MinecraftClient mc) {
        for (int i = 0; i < 9; ++i) {
            if (!mc.player.getInventory().getStack(i).isEmpty()) continue;
            return i;
        }
        return -1;
    }

    private boolean hotbarHasLoot(MinecraftClient mc) {
        if (mc.player == null) {
            return false;
        }
        for (int h = 0; h < 9; ++h) {
            ItemStack stack = mc.player.getInventory().getStack(h);
            if (stack.isEmpty() || this.isKeepItem(stack) || !this.isResourceLoot(stack)) continue;
            return true;
        }
        return false;
    }

    private boolean tidyHotbarToInventoryAll(MinecraftClient mc) {
        if (mc.player == null || mc.interactionManager == null) {
            return true;
        }
        if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
            return true;
        }
        if (System.currentTimeMillis() - this.lastHotbarTidyMs < 50L) {
            return false;
        }
        PlayerInventory inv = mc.player.getInventory();
        boolean moved = false;
        for (int h = 0; h < 9; ++h) {
            ItemStack stack = inv.getStack(h);
            if (stack.isEmpty() || this.isKeepItem(stack) || !this.isResourceLoot(stack)) continue;
            int dest = this.findInventoryDest(mc, stack);
            if (dest < 0) {
                return true;
            }
            int fromMenu = 36 + h;
            int toMenu = dest;
            int sync = mc.player.playerScreenHandler.syncId;
            try {
                mc.interactionManager.clickSlot(sync, fromMenu, 0, SlotActionType.PICKUP, (PlayerEntity)mc.player);
                mc.interactionManager.clickSlot(sync, toMenu, 0, SlotActionType.PICKUP, (PlayerEntity)mc.player);
                if (!mc.player.currentScreenHandler.getCursorStack().isEmpty()) {
                    mc.interactionManager.clickSlot(sync, fromMenu, 0, SlotActionType.PICKUP, (PlayerEntity)mc.player);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.lastHotbarTidyMs = System.currentTimeMillis();
            moved = true;
            break;
        }
        if (!moved) {
            return !this.hotbarHasLoot(mc);
        }
        return !this.hotbarHasLoot(mc);
    }

    private int findInventoryDest(MinecraftClient mc, ItemStack stack) {
        int i;
        PlayerInventory inv = mc.player.getInventory();
        for (i = 9; i < 36; ++i) {
            ItemStack cur = inv.getStack(i);
            if (cur.isEmpty() || !ItemStack.areItemsAndComponentsEqual((ItemStack)cur, (ItemStack)stack) || cur.getCount() >= cur.getMaxCount()) continue;
            return i;
        }
        for (i = 9; i < 36; ++i) {
            if (!inv.getStack(i).isEmpty()) continue;
            return i;
        }
        return -1;
    }

    private void interactBlock(MinecraftClient mc, BlockPos pos) {
        if (mc.interactionManager == null) {
            return;
        }
        this.faceBlock(mc, pos);
        Vec3d hit = Vec3d.ofCenter((Vec3i)pos);
        BlockHitResult bhr = new BlockHitResult(hit, Direction.UP, pos, false);
        ActionResult r = mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, bhr);
        if (!r.isAccepted()) {
            mc.interactionManager.interactBlock(mc.player, Hand.OFF_HAND, bhr);
        }
        mc.player.swingHand(Hand.MAIN_HAND);
    }

    private void faceBlock(MinecraftClient mc, BlockPos pos) {
        Vec3d eye = mc.player.getEyePos();
        Vec3d center = Vec3d.ofCenter((Vec3i)pos);
        double dx = center.x - eye.x;
        double dy = center.y - eye.y;
        double dz = center.z - eye.z;
        double dist = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float pitch = (float)(-Math.toDegrees(Math.atan2(dy, dist)));
        mc.player.setYaw(yaw);
        mc.player.setPitch(pitch);
        mc.player.setHeadYaw(yaw);
    }

    private void closeScreen() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.currentScreen instanceof HandledScreen) {
            mc.player.closeHandledScreen();
        }
    }

    private BlockPos findNearest(MinecraftClient mc, Predicate<BlockState> pred) {
        BlockPos origin = mc.player.getBlockPos();
        int r = ((Double)this.scanRange.getValue()).intValue();
        BlockPos best = null;
        double bestD = Double.MAX_VALUE;
        int yMin = Math.max(mc.world.getBottomY(), origin.getY() - 16);
        int yMax = Math.min(origin.getY() + 24, origin.getY() + 48);
        for (int x = -r; x <= r; ++x) {
            for (int z = -r; z <= r; ++z) {
                if (x * x + z * z > r * r) continue;
                int wx = origin.getX() + x;
                int wz = origin.getZ() + z;
                if (!mc.world.getChunkManager().isChunkLoaded(wx >> 4, wz >> 4)) continue;
                for (int y = yMin; y <= yMax; ++y) {
                    double d;
                    BlockPos p = new BlockPos(wx, y, wz);
                    BlockState st = mc.world.getBlockState(p);
                    if (!pred.test(st) || !((d = p.getSquaredDistance((Vec3i)origin)) < bestD)) continue;
                    bestD = d;
                    best = p.toImmutable();
                }
            }
        }
        return best;
    }

    private boolean isDecoratedPot(BlockState st) {
        return st.isOf(Blocks.DECORATED_POT);
    }

    private boolean isSuspicious(BlockState st) {
        Block b = st.getBlock();
        return b == Blocks.SUSPICIOUS_SAND || b == Blocks.SUSPICIOUS_GRAVEL;
    }

    private boolean hasBrush(MinecraftClient mc) {
        return this.findBrushHotbar(mc) >= 0 || this.countInPlayer(mc, s -> s.isOf(Items.BRUSH)) > 0;
    }

    private int findBrushHotbar(MinecraftClient mc) {
        for (int i = 0; i < 9; ++i) {
            if (!mc.player.getInventory().getStack(i).isOf(Items.BRUSH)) continue;
            return i;
        }
        return -1;
    }

    private int countInPlayer(MinecraftClient mc, Predicate<ItemStack> pred) {
        int n = 0;
        for (int i = 0; i < 36; ++i) {
            ItemStack s = mc.player.getInventory().getStack(i);
            if (!pred.test(s)) continue;
            n += s.getCount();
        }
        ItemStack off = mc.player.getOffHandStack();
        if (pred.test(off)) {
            n += off.getCount();
        }
        return n;
    }

    private int resourceFilledSlots(MinecraftClient mc) {
        int n = 0;
        for (int i = 0; i < 36; ++i) {
            ItemStack s = mc.player.getInventory().getStack(i);
            if (s.isEmpty() || this.isKeepItem(s) || !this.isResourceLoot(s)) continue;
            ++n;
        }
        return n;
    }

    private boolean isKeepItem(ItemStack s) {
        if (s.isEmpty()) {
            return true;
        }
        if (s.isOf(Items.BRUSH)) {
            return true;
        }
        if (this.isFoodItem(s) || this.isInvisPotion(s)) {
            return true;
        }
        Item it = s.getItem();
        return it == Items.NETHERITE_PICKAXE || it == Items.DIAMOND_PICKAXE || it == Items.IRON_PICKAXE || it == Items.TOTEM_OF_UNDYING || it == Items.ELYTRA || it == Items.FIREWORK_ROCKET;
    }

    private boolean isResourceLoot(ItemStack s) {
        if (s.isEmpty() || this.isKeepItem(s)) {
            return false;
        }
        String id = s.getItem().toString().toLowerCase(Locale.ROOT);
        String name = s.getName().getString().toLowerCase(Locale.ROOT);
        return id.contains("sherd") || id.contains("pottery") || id.contains("template") || id.contains("sniffer") || id.contains("torchflower") || id.contains("pitcher") || name.contains("\u0447\u0435\u0440\u0435\u043f") || name.contains("\u0448\u0430\u0440\u0434") || name.contains("\u0444\u0440\u0430\u0433\u043c\u0435\u043d\u0442") || name.contains("\u0430\u0440\u0442\u0435\u0444\u0430\u043a\u0442") || name.contains("\u043a\u0438\u0441\u0442");
    }

    private boolean isFoodItem(ItemStack s) {
        if (s.isEmpty()) {
            return false;
        }
        try {
            if (s.get(DataComponentTypes.FOOD) != null) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Item it = s.getItem();
        return it == Items.COOKED_BEEF || it == Items.COOKED_PORKCHOP || it == Items.BREAD || it == Items.GOLDEN_CARROT || it == Items.COOKED_CHICKEN || it == Items.APPLE || it == Items.BAKED_POTATO || it == Items.COOKED_MUTTON;
    }

    private boolean isInvisPotion(ItemStack s) {
        boolean potionLike;
        if (s.isEmpty()) {
            return false;
        }
        String name = s.getName().getString().toLowerCase(Locale.ROOT).replace('\u0451', '\u0435').replaceAll("\u00a7.", "");
        String id = s.getItem().toString().toLowerCase(Locale.ROOT);
        if (name.contains("\u043d\u0435\u0432\u0438\u0434") || name.contains("invis") || name.contains("hide") || name.contains("stealth") || name.contains("ghost") || name.contains("\u043d\u0435\u0432\u0438\u0434\u0438\u043c") || name.contains("inviz")) {
            return true;
        }
        if (id.contains("potion") && (name.contains("\u043d\u0435\u0432\u0438\u0434") || name.contains("invis"))) {
            return true;
        }
        Item it = s.getItem();
        boolean bl = potionLike = it == Items.POTION || it == Items.SPLASH_POTION || it == Items.LINGERING_POTION;
        if (!potionLike) {
            return name.contains("\u0437\u0435\u043b") && name.contains("\u043d\u0435\u0432\u0438\u0434");
        }
        if (name.contains("water") || name.contains("\u0432\u043e\u0434") || name.contains("mundane") || name.contains("thick") || name.contains("awkward")) {
            return false;
        }
        try {
            String desc;
            PotionContentsComponent pc = (PotionContentsComponent)s.get(DataComponentTypes.POTION_CONTENTS);
            if (pc != null && (desc = pc.toString().toLowerCase(Locale.ROOT)).contains("invis")) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return potionLike && it == Items.POTION;
    }

    private void log(String msg) {
        if (((Boolean)this.notify.getValue()).booleanValue()) {
            ChatMessage.brandmessage(msg);
        }
    }

    private static enum State {
        BOOT,
        TP_STAGE_CMD,
        TP_STAGE_WAIT,
        FIND_CONSUMABLES,
        OPEN_CONSUMABLES,
        LOOT_CONSUMABLES,
        TP_END_CMD,
        TP_END_WAIT,
        FARM_LOOP,
        GO_POT,
        BREAK_POT,
        PICKUP_WAIT,
        GO_SUSPICIOUS,
        BRUSH_SUSPICIOUS,
        CHECK_LOOT,
        WALK_AWAY,
        WAIT_PVP,
        TP_DEPOSIT_CMD,
        TP_DEPOSIT_WAIT,
        FIND_STORAGE,
        OPEN_STORAGE,
        DEPOSIT,
        DEATH_RECOVER;

    }
}

