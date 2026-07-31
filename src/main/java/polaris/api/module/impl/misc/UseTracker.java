package polaris.api.module.impl.misc;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import net.minecraft.util.Formatting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.world.World;
import net.minecraft.util.math.Box;
import net.minecraft.text.Text;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;

public final class UseTracker
extends Module {
    private final BooleanSetting trackTotem = this.register(new BooleanSetting("\u0421\u043d\u043e\u0441 \u0442\u043e\u0442\u0435\u043c\u0430", "\u0422\u0440\u0435\u043a\u0430\u0442\u044c \u0441\u043d\u043e\u0441 \u0442\u043e\u0442\u0435\u043c\u0430 \u0443 \u0438\u0433\u0440\u043e\u043a\u043e\u0432.", true));
    private final BooleanSetting trackPotions = this.register(new BooleanSetting("\u041f\u043e\u043b\u0443\u0447\u0435\u043d\u043d\u044b\u0435 \u0437\u0435\u043b\u044c\u044f", "\u0422\u0440\u0435\u043a\u0430\u0442\u044c \u043f\u043e\u043f\u0430\u0434\u0430\u043d\u0438\u044f \u0431\u0440\u043e\u0448\u0435\u043d\u043d\u044b\u0445 \u0437\u0435\u043b\u0438\u0439.", true));
    private final BooleanSetting trackConsume = this.register(new BooleanSetting("\u0421\u044a\u0435\u0434\u0435\u043d\u043d\u044b\u0439 \u043f\u0440\u0435\u0434\u043c\u0435\u0442", "\u0422\u0440\u0435\u043a\u0430\u0442\u044c \u0435\u0434\u0443 \u0438 \u0432\u044b\u043f\u0438\u0442\u044b\u0435 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u0438\u0433\u0440\u043e\u043a\u043e\u0432.", true));
    private final NumberSetting radius = this.register(new NumberSetting("\u0420\u0430\u0434\u0438\u0443\u0441 \u0437\u0435\u043b\u0438\u0439", "\u0420\u0430\u0434\u0438\u0443\u0441 \u043e\u0442\u0441\u043b\u0435\u0436\u0438\u0432\u0430\u043d\u0438\u044f \u0431\u0440\u043e\u0448\u0435\u043d\u043d\u044b\u0445 \u0437\u0435\u043b\u0438\u0439.", 100.0, 10.0, 100.0, 1.0));
    private final Map<Integer, PotionData> trackedPotions = new HashMap<Integer, PotionData>();
    private final Map<UUID, ItemStack> activeUseItem = new HashMap<UUID, ItemStack>();
    private final Map<UUID, Integer> useStartTick = new HashMap<UUID, Integer>();

    public UseTracker() {
        super("UseTracker", "Tracks player totems, potions and consumed items.", ModuleCategory.MISC);
        this.radius.setVisible(false);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            return;
        }
        if (((Boolean)this.trackConsume.getValue()).booleanValue()) {
            this.trackConsumedItems(client);
        }
        if (((Boolean)this.trackPotions.getValue()).booleanValue()) {
            this.trackThrownPotions(client);
        }
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        PlayerEntity player;
        EntityStatusS2CPacket packet;
        Packet<?> packet2;
        if (!event.isReceive() || UseTracker.mc.world == null || UseTracker.mc.player == null) {
            return;
        }
        if (!((Boolean)this.trackTotem.getValue()).booleanValue() || !((packet2 = event.getPacket()) instanceof EntityStatusS2CPacket) || (packet = (EntityStatusS2CPacket)packet2).getStatus() != 35) {
            return;
        }
        Entity entity = packet.getEntity((World)UseTracker.mc.world);
        if (!(entity instanceof PlayerEntity) || (player = (PlayerEntity)entity).getUuid().equals(UseTracker.mc.player.getUuid())) {
            return;
        }
        ItemStack totemStack = player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) ? player.getOffHandStack() : (player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING) ? player.getMainHandStack() : player.getOffHandStack());
        MutableText totemName = totemStack.isEmpty() ? Text.literal((String)"\u0422\u043e\u0442\u0435\u043c \u0431\u0435\u0441\u0441\u043c\u0435\u0440\u0442\u0438\u044f") : totemStack.getName();
        boolean enchanted = player.getOffHandStack().hasEnchantments() || player.getMainHandStack().hasEnchantments();
        MutableText enchantPart = Text.literal((String)(enchanted ? "\u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u043d\u044b\u0439" : "\u043d\u0435\u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u043d\u044b\u0439")).formatted(enchanted ? Formatting.GREEN : Formatting.RED);
        this.sendPrefixed((Text)Text.empty().append((Text)Text.literal((String)player.getName().getString()).formatted(Formatting.WHITE)).append((Text)Text.literal((String)" \u043f\u043e\u0442\u0435\u0440\u044f\u043b ").formatted(Formatting.GRAY)).append((Text)totemName).append((Text)Text.literal((String)" (").formatted(Formatting.GRAY)).append((Text)enchantPart).append((Text)Text.literal((String)")").formatted(Formatting.GRAY)));
    }

    @Override
    protected void onDisable() {
        this.trackedPotions.clear();
        this.activeUseItem.clear();
        this.useStartTick.clear();
    }

    private void trackConsumedItems(MinecraftClient client) {
        for (PlayerEntity player : client.world.getPlayers()) {
            String verb;
            if (player.getUuid().equals(client.player.getUuid())) continue;
            UUID id = player.getUuid();
            if (player.isUsingItem()) {
                this.activeUseItem.computeIfAbsent(id, ignored -> player.getActiveItem().copy());
                this.useStartTick.putIfAbsent(id, player.age);
                continue;
            }
            ItemStack used = this.activeUseItem.remove(id);
            Integer startTick = this.useStartTick.remove(id);
            if (used == null || used.isEmpty() || startTick == null || player.age - startTick < 31) continue;
            UseAction action = used.getUseAction();
            switch (action) {
                case DRINK: {
                    String string = "\u0432\u044b\u043f\u0438\u043b";
                    break;
                }
                case EAT: {
                    String string = "\u0441\u044a\u0435\u043b";
                    break;
                }
                default: {
                    String string = verb = null;
                }
            }
            if (verb == null) continue;
            String itemName = UseTracker.stripFormatting(used.getName().getString());
            this.chat(String.valueOf(Formatting.WHITE) + player.getName().getString() + String.valueOf(Formatting.GRAY) + " " + verb + " " + String.valueOf(Formatting.WHITE) + itemName);
        }
    }

    private void trackThrownPotions(MinecraftClient client) {
        HashSet<Integer> current = new HashSet<Integer>();
        float maxDistance = this.radius.getFloat();
        for (Entity entity : client.world.getEntities()) {
            PotionEntity potion;
            if (!(entity instanceof PotionEntity) || client.player.distanceTo((Entity)(potion = (PotionEntity)entity)) > maxDistance) continue;
            int entityId = potion.getId();
            current.add(entityId);
            PotionData data = this.trackedPotions.get(entityId);
            if (data == null) {
                this.trackedPotions.put(entityId, new PotionData(potion.getStack().copy(), potion.getX(), potion.getY(), potion.getZ()));
                continue;
            }
            data.lastX = potion.getX();
            data.lastY = potion.getY();
            data.lastZ = potion.getZ();
        }
        HashSet<Integer> removed = new HashSet<Integer>(this.trackedPotions.keySet());
        removed.removeAll(current);
        Iterator iterator = removed.iterator();
        while (iterator.hasNext()) {
            int entityId = (Integer)iterator.next();
            PotionData data = this.trackedPotions.remove(entityId);
            if (data == null) continue;
            this.notifyPotionHits(client, data);
        }
    }

    private void notifyPotionHits(MinecraftClient client, PotionData data) {
        Box hitBox = new Box(data.lastX - 4.0, data.lastY - 2.0, data.lastZ - 4.0, data.lastX + 4.0, data.lastY + 2.0, data.lastZ + 4.0);
        for (LivingEntity hit : client.world.getEntitiesByClass(LivingEntity.class, hitBox, ignored -> true)) {
            double dz;
            PlayerEntity player;
            double dx;
            double distance;
            if (!(hit instanceof PlayerEntity) || (distance = Math.sqrt((dx = (player = (PlayerEntity)hit).getX() - data.lastX) * dx + (dz = player.getZ() - data.lastZ) * dz)) > 4.0) continue;
            double hitChance = Math.max(0.0, 1.0 - distance / 4.0) * 100.0;
            Formatting hitColor = hitChance >= 65.0 ? Formatting.GREEN : (hitChance >= 35.0 ? Formatting.YELLOW : Formatting.RED);
            this.sendPrefixed((Text)Text.empty().append((Text)Text.literal((String)player.getName().getString()).formatted(Formatting.WHITE)).append((Text)Text.literal((String)" \u043f\u043e\u043b\u0443\u0447\u0438\u043b ").formatted(Formatting.GRAY)).append(data.stack.getName()).append((Text)Text.literal((String)" (").formatted(Formatting.GRAY)).append((Text)Text.literal((String)String.format("%.0f%%", hitChance)).formatted(hitColor)).append((Text)Text.literal((String)")").formatted(Formatting.GRAY)));
        }
    }

    private void chat(String message) {
        if (UseTracker.mc.player == null) {
            return;
        }
        this.sendPrefixed((Text)UseTracker.parseLegacy(message));
    }

    private void sendPrefixed(Text message) {
        if (UseTracker.mc.player == null) {
            return;
        }
        MutableText text = Text.empty().append((Text)Text.literal((String)"Polaris").styled(style -> style.withBold(Boolean.valueOf(true)).withColor(0x7FF2FF))).append((Text)Text.literal((String)" \u0412\u00bb ").formatted(Formatting.DARK_GRAY)).append(message);
        UseTracker.mc.player.sendMessage((Text)text, false);
    }

    private static String stripFormatting(String text) {
        String stripped = Formatting.strip((String)text);
        return stripped == null ? text : stripped;
    }

    private static MutableText parseLegacy(String message) {
        MutableText result = Text.empty();
        Formatting currentColor = null;
        boolean bold = false;
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < message.length(); ++i) {
            char c = message.charAt(i);
            if (c == '\u00a7' && i + 1 < message.length()) {
                UseTracker.appendLegacyPart(result, current, currentColor, bold);
                current.setLength(0);
                Formatting formatting = Formatting.byCode((char)message.charAt(++i));
                if (formatting == null) continue;
                if (formatting == Formatting.BOLD) {
                    bold = true;
                    continue;
                }
                if (formatting == Formatting.RESET) {
                    currentColor = null;
                    bold = false;
                    continue;
                }
                if (!formatting.isColor()) continue;
                currentColor = formatting;
                continue;
            }
            current.append(c);
        }
        UseTracker.appendLegacyPart(result, current, currentColor, bold);
        return result;
    }

    private static void appendLegacyPart(MutableText result, StringBuilder current, Formatting color, boolean bold) {
        if (current.isEmpty()) {
            return;
        }
        MutableText part = Text.literal((String)current.toString());
        if (color != null) {
            part.formatted(color);
        }
        if (bold) {
            part.formatted(Formatting.BOLD);
        }
        result.append((Text)part);
    }

    private static final class PotionData {
        private final ItemStack stack;
        private double lastX;
        private double lastY;
        private double lastZ;

        private PotionData(ItemStack stack, double x, double y, double z) {
            this.stack = stack;
            this.lastX = x;
            this.lastY = y;
            this.lastZ = z;
        }
    }
}

