package polaris.api.module.impl.combat;

import com.adl.nativeprotect.Native;
import com.mojang.authlib.GameProfile;
import java.lang.runtime.SwitchBootstraps;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.component.DataComponentTypes;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;

public class AntiBot
extends Module {
    private static final MinecraftClient MC = MinecraftClient.getInstance();
    private static final Set<UUID> BOT_SET = new HashSet<UUID>();
    private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static AntiBot instance;
    private final Set<UUID> suspectSet = new HashSet<UUID>();
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Bot detection mode.", "ReallyWorld", "Matrix", "ReallyWorld"));

    public AntiBot() {
        super("Anti Bot", "Filters fake server-side entities.", ModuleCategory.COMBAT);
        instance = this;
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            this.reset();
            return;
        }
        if (this.mode.is("Matrix")) {
            this.matrixMode();
        } else {
            this.reallyWorldMode();
        }
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (!event.isReceive()) {
            return;
        }
        Packet<?> packet2 = event.getPacket();
        Objects.requireNonNull(packet2);
        Packet<?> packet3 = packet2;
        int n = 0;
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{PlayerListS2CPacket.class, PlayerRemoveS2CPacket.class}, packet3, n)) {
            case 0: {
                PlayerListS2CPacket packet = (PlayerListS2CPacket)packet3;
                packet.getPlayerAdditionEntries().forEach(this::checkPlayerAfterSpawn);
                break;
            }
            case 1: {
                PlayerRemoveS2CPacket packet = (PlayerRemoveS2CPacket)packet3;
                packet.comp_1105().forEach(uuid -> {
                    this.suspectSet.remove(uuid);
                    BOT_SET.remove(uuid);
                });
                break;
            }
        }
    }

    private void checkPlayerAfterSpawn(PlayerListS2CPacket.Entry entry) {
        GameProfile profile = entry.comp_1107();
        if (profile == null || entry.comp_1109() < 2 || profile.properties() != null && !profile.properties().isEmpty()) {
            return;
        }
        if (this.isDuplicateProfile(profile)) {
            BOT_SET.add(profile.id());
        } else {
            this.suspectSet.add(profile.id());
        }
    }

    @Native
    private void matrixMode() {
        if (AntiBot.MC.world == null) {
            return;
        }
        for (UUID uuid2 : Set.copyOf(this.suspectSet)) {
            PlayerEntity player = AntiBot.MC.world.getPlayerByUuid(uuid2);
            if (player != null && (this.isFullyEquipped(player) || AntiBot.hasForeignUuid(player) || this.isNameBot(player))) {
                BOT_SET.add(uuid2);
            }
            this.suspectSet.remove(uuid2);
        }
        if (AntiBot.MC.player != null && AntiBot.MC.player.age % 100 == 0) {
            BOT_SET.removeIf(uuid -> AntiBot.MC.world.getPlayerByUuid(uuid) == null);
        }
    }

    @Native
    private void reallyWorldMode() {
        if (AntiBot.MC.world == null) {
            return;
        }
        for (PlayerEntity player : AntiBot.MC.world.getPlayers()) {
            if (player == AntiBot.MC.player || !AntiBot.hasForeignUuid(player)) continue;
            BOT_SET.add(player.getUuid());
        }
    }

    private boolean isDuplicateProfile(GameProfile profile) {
        return MC.getNetworkHandler() != null && MC.getNetworkHandler().getPlayerList().stream().filter(player -> player.getProfile().name().equals(profile.name()) && !player.getProfile().id().equals(profile.id())).count() >= 1L;
    }

    private boolean isFullyEquipped(PlayerEntity player) {
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = player.getEquippedStack(slot);
            EquippableComponent equippable = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
            if (!stack.isEmpty() && equippable != null && !stack.hasEnchantments()) continue;
            return false;
        }
        return true;
    }

    public boolean isBot(PlayerEntity player) {
        return player != null && (BOT_SET.contains(player.getUuid()) || this.isNameBot(player) || this.isBotU((Entity)player) || AntiBot.hasForeignUuid(player));
    }

    public static boolean shouldIgnore(PlayerEntity player) {
        return instance != null && instance.isEnabled() && instance.isBot(player);
    }

    public static boolean isKnownBot(UUID uuid) {
        return BOT_SET.contains(uuid);
    }

    public static boolean hasForeignUuid(PlayerEntity player) {
        if (player == null || !AntiBot.isOfflineModeServer()) {
            return false;
        }
        String name = player.getName().getString();
        if (name.contains("NPC") || name.startsWith("[ZNPC]")) {
            return false;
        }
        return !player.getUuid().equals(AntiBot.offlineUuidFor(name));
    }

    private static boolean isOfflineModeServer() {
        if (AntiBot.MC.player == null) {
            return false;
        }
        return AntiBot.MC.player.getUuid().equals(AntiBot.offlineUuidFor(AntiBot.MC.player.getName().getString()));
    }

    private static UUID offlineUuidFor(String name) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
    }

    private boolean isNameBot(PlayerEntity player) {
        String name = player.getName().getString();
        return name.startsWith("CIT-") && !name.contains("NPC") && !name.startsWith("[ZNPC]");
    }

    private boolean isBotU(Entity entity) {
        String name = entity.getName().getString();
        return entity.isInvisible() && !name.contains("NPC") && !name.startsWith("[ZNPC]") && !entity.getUuid().equals(UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8)));
    }

    private void reset() {
        this.suspectSet.clear();
        BOT_SET.clear();
    }

    @Override
    protected void onDisable() {
        this.reset();
    }
}

