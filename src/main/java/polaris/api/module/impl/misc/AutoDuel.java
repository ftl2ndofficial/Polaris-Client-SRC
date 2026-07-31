package polaris.api.module.impl.misc;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.network.packet.Packet;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;

public final class AutoDuel
extends Module {
    private static final Pattern NICK_PATTERN = Pattern.compile("^\\w{3,16}$");
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Duel kit mode.", "Spheres", "Spheres", "Shield", "Spikes 3", "Netherite", "Cheater Paradise", "Bow", "Classic", "Totems", "NoDebuff"));
    private final NumberSetting slowTime = this.register(new NumberSetting("Send Speed", "Delay between duel requests.", 500.0, 300.0, 1000.0, 10.0));
    private final BooleanSetting moneyMode = this.register(new BooleanSetting("Play For Money", "Adds money amount to duel request.", false));
    private final StringSetting money = this.register(new StringSetting("Money", "Money amount for duel request.", "10000", 16));
    private final List<String> sent = new ArrayList<String>();
    private final StopWatch counter = new StopWatch();
    private final StopWatch clearCounter = new StopWatch();
    private final StopWatch choiceCounter = new StopWatch();
    private final StopWatch confirmCounter = new StopWatch();
    private double lastPosX;
    private double lastPosY;
    private double lastPosZ;

    public AutoDuel() {
        super("Auto Duel", "Automates duel requests.", ModuleCategory.MISC);
        this.money.visibleWhen(this.moneyMode::getValue);
    }

    @Override
    protected void onEnable() {
        this.counter.reset();
        this.clearCounter.reset();
        this.choiceCounter.reset();
        this.confirmCounter.reset();
        this.sent.clear();
        if (AutoDuel.mc.player != null) {
            this.lastPosX = AutoDuel.mc.player.getX();
            this.lastPosY = AutoDuel.mc.player.getY();
            this.lastPosZ = AutoDuel.mc.player.getZ();
        }
    }

    @SubscribeEvent
    private void onTick(TickEvent event) {
        if (AutoDuel.mc.player == null || AutoDuel.mc.world == null || AutoDuel.mc.player.networkHandler == null || AutoDuel.mc.interactionManager == null) {
            return;
        }
        this.handleDuelLogic();
        this.handleScreenInteraction();
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        Packet<?> packet2;
        if (!event.isReceive() || !((packet2 = event.getPacket()) instanceof GameMessageS2CPacket)) {
            return;
        }
        GameMessageS2CPacket chat = (GameMessageS2CPacket)packet2;
        String text = chat.comp_763().getString().toLowerCase(Locale.ROOT);
        if (text.contains("\u043d\u0430\u0447\u0430\u043b\u043e") && text.contains("\u0447\u0435\u0440\u0435\u0437") && text.contains("\u0441\u0435\u043a\u0443\u043d\u0434") || text.contains("\u0434\u0443\u044d\u043b\u0438") && text.contains("\u0437\u0430\u043f\u0440\u0435\u0449\u0435\u043d\u043e") && text.contains("\u043a\u043e\u043c\u0430\u043d\u0434")) {
            this.setEnabled(false);
        }
    }

    private void handleDuelLogic() {
        List<String> players = this.getOnlinePlayers();
        double distance = Math.sqrt(Math.pow(this.lastPosX - AutoDuel.mc.player.getX(), 2.0) + Math.pow(this.lastPosY - AutoDuel.mc.player.getY(), 2.0) + Math.pow(this.lastPosZ - AutoDuel.mc.player.getZ(), 2.0));
        if (distance > 500.0) {
            this.setEnabled(false);
            return;
        }
        this.lastPosX = AutoDuel.mc.player.getX();
        this.lastPosY = AutoDuel.mc.player.getY();
        this.lastPosZ = AutoDuel.mc.player.getZ();
        if (this.clearCounter.finished(800L * (long)Math.max(1, players.size()))) {
            this.sent.clear();
            this.clearCounter.reset();
        }
        String ownName = AutoDuel.mc.player.getGameProfile().name();
        for (String player : players) {
            if (this.sent.contains(player) || player.equals(ownName) || !this.counter.finished((Double)this.slowTime.getValue())) continue;
            this.sendDuelRequest(player);
            this.sent.add(player);
            this.counter.reset();
        }
    }

    private void sendDuelRequest(String player) {
        if (((Boolean)this.moneyMode.getValue()).booleanValue()) {
            AutoDuel.mc.player.networkHandler.sendChatCommand("duel " + player + " " + (String)this.money.getValue());
        } else {
            AutoDuel.mc.player.networkHandler.sendChatCommand("duel " + player);
        }
    }

    private void handleScreenInteraction() {
        ScreenHandler screenHandler2;
        if (AutoDuel.mc.currentScreen == null || !((screenHandler2 = AutoDuel.mc.player.currentScreenHandler) instanceof ScreenHandler)) {
            return;
        }
        ScreenHandler menu = screenHandler2;
        String title = AutoDuel.mc.currentScreen.getTitle().getString().toLowerCase(Locale.ROOT);
        if (title.contains("\u0432\u044b\u0431\u043e\u0440 \u043d\u0430\u0431\u043e\u0440\u0430") && this.choiceCounter.finished(150.0)) {
            int slotId = this.getKitSlot();
            if (slotId >= 0) {
                AutoDuel.mc.interactionManager.clickSlot(AutoDuel.mc.player.currentScreenHandler.syncId, slotId, 0, SlotActionType.QUICK_MOVE, (PlayerEntity)AutoDuel.mc.player);
            }
            this.choiceCounter.reset();
            return;
        }
        if (title.contains("\u043d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430 \u043f\u043e\u0435\u0434\u0438\u043d\u043a\u0430") && this.confirmCounter.finished(150.0)) {
            AutoDuel.mc.interactionManager.clickSlot(menu.syncId, 0, 0, SlotActionType.QUICK_MOVE, (PlayerEntity)AutoDuel.mc.player);
            this.confirmCounter.reset();
        }
    }

    private int getKitSlot() {
        return switch ((String)this.mode.getValue()) {
            case "Shield" -> 0;
            case "Spikes 3" -> 1;
            case "Bow" -> 2;
            case "Totems" -> 3;
            case "NoDebuff" -> 4;
            case "Spheres" -> 5;
            case "Classic" -> 6;
            case "Cheater Paradise" -> 7;
            case "Netherite" -> 8;
            default -> -1;
        };
    }

    private List<String> getOnlinePlayers() {
        ArrayList<String> players = new ArrayList<String>();
        if (AutoDuel.mc.player == null || AutoDuel.mc.player.networkHandler == null) {
            return players;
        }
        for (PlayerListEntry info : AutoDuel.mc.player.networkHandler.getPlayerList()) {
            GameProfile profile = info.getProfile();
            String name = profile.name();
            if (!NICK_PATTERN.matcher(name).matches()) continue;
            players.add(name);
        }
        return players;
    }
}

