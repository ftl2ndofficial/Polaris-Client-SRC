package polaris.api.module.impl.misc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.inventory.Inventory;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.text.Text;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.block.enums.TrialSpawnerState;
import net.minecraft.component.DataComponentTypes;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.utils.inventory.lookup.InventoryUtils;
import polaris.utils.player.BaritoneMovementHelper;
import polaris.utils.render.Render3D;
import polaris.utils.repository.way.Way;
import polaris.utils.repository.way.WayRepository;
import polaris.utils.string.chat.ChatMessage;

public final class BaseFinder
extends Module {
    private static final String SIGN_VILLAGER = "\u0416\u0438\u0442\u0435\u043b\u0438";
    private static final String SIGN_SHULKER = "\u0428\u0430\u043b\u043a\u0435\u0440\u044b";
    private static final String SIGN_CHEST = "\u0421\u0443\u043d\u0434\u0443\u043a\u0438";
    private static final String SIGN_SPAWNER = "\u0421\u043f\u0430\u0432\u043d\u0435\u0440\u044b";
    private static final String SIGN_BEACON = "\u041c\u0430\u044f\u043a\u0438";
    private static final String SIGN_PORTAL = "\u041f\u043e\u0440\u0442\u0430\u043b-\u0440\u0430\u043c\u043a\u0438";
    private static final String SIGN_HOPPER = "\u0412\u043e\u0440\u043e\u043d\u043a\u0438";
    private static final String SIGN_BOOKSHELF = "\u041a\u043d\u0438\u0436\u043d\u044b\u0435 \u043f\u043e\u043b\u043a\u0438";
    private static final String SIGN_ENCHANT = "\u0421\u0442\u043e\u043b \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u044f";
    private static final String SIGN_BREWING = "\u0417\u0435\u043b\u044c\u0435\u0432\u0430\u0440\u043a\u0438";
    private static final String SIGN_FURNACE = "\u041f\u0435\u0447\u0438";
    private static final String SIGN_CRAFT = "\u0412\u0435\u0440\u0441\u0442\u0430\u043a\u0438";
    private static final String SIGN_ANVIL = "\u041d\u0430\u043a\u043e\u0432\u0430\u043b\u044c\u043d\u0438";
    private static final String SIGN_UTILITY = "\u0422\u043e\u0447\u0438\u043b\u043e/\u043a\u0443\u0437\u043d\u044f/\u0441\u0442\u0430\u043d\u043e\u043a";
    private static final String SIGN_LECTERN = "\u041a\u0430\u0444\u0435\u0434\u0440\u044b";
    private static final String[] ALL_SIGNS = new String[]{"\u0416\u0438\u0442\u0435\u043b\u0438", "\u0428\u0430\u043b\u043a\u0435\u0440\u044b", "\u0421\u0443\u043d\u0434\u0443\u043a\u0438", "\u0421\u043f\u0430\u0432\u043d\u0435\u0440\u044b", "\u041c\u0430\u044f\u043a\u0438", "\u041f\u043e\u0440\u0442\u0430\u043b-\u0440\u0430\u043c\u043a\u0438", "\u0412\u043e\u0440\u043e\u043d\u043a\u0438", "\u041a\u043d\u0438\u0436\u043d\u044b\u0435 \u043f\u043e\u043b\u043a\u0438", "\u0421\u0442\u043e\u043b \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u044f", "\u0417\u0435\u043b\u044c\u0435\u0432\u0430\u0440\u043a\u0438", "\u041f\u0435\u0447\u0438", "\u0412\u0435\u0440\u0441\u0442\u0430\u043a\u0438", "\u041d\u0430\u043a\u043e\u0432\u0430\u043b\u044c\u043d\u0438", "\u0422\u043e\u0447\u0438\u043b\u043e/\u043a\u0443\u0437\u043d\u044f/\u0441\u0442\u0430\u043d\u043e\u043a", "\u041a\u0430\u0444\u0435\u0434\u0440\u044b"};
    private final ModeSetting digMode = this.register(new ModeSetting("\u0420\u0435\u0436\u0438\u043c dig", "1 = GoalXZ path \u00b7 2 = Baritone #tunnel (\u043f\u0440\u044f\u043c\u043e\u0439 \u0442\u043e\u043d\u043d\u0435\u043b\u044c).", "1 GoalXZ", "1 GoalXZ", "2 Tunnel"));
    private final NumberSetting digDistance = this.register(new NumberSetting("\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f \u043a\u043e\u043f\u0430", "GoalXZ / \u0433\u043b\u0443\u0431\u0438\u043d\u0430 tunnel (0 = \u0431\u0435\u0441\u043a\u043e\u043d\u0435\u0447\u043d\u044b\u0439 tunnel).", 5000.0, 0.0, 30000.0, 100.0));
    private final NumberSetting repathEvery = this.register(new NumberSetting("Repath (\u0431)", "\u0420\u0435\u0436\u0438\u043c 1: \u043f\u0440\u043e\u0434\u043b\u0438\u0442\u044c GoalXZ. \u0420\u0435\u0436\u0438\u043c 2: \u043f\u0435\u0440\u0435\u0437\u0430\u043f\u0443\u0441\u043a tunnel.", 120.0, 40.0, 400.0, 5.0));
    private final NumberSetting tunnelHeight = this.register(new NumberSetting("Tunnel \u0432\u044b\u0441\u043e\u0442\u0430", "\u0412\u044b\u0441\u043e\u0442\u0430 #tunnel (\u043e\u0431\u044b\u0447\u043d\u043e 2).", 2.0, 1.0, 6.0, 1.0));
    private final NumberSetting tunnelWidth = this.register(new NumberSetting("Tunnel \u0448\u0438\u0440\u0438\u043d\u0430", "\u0428\u0438\u0440\u0438\u043d\u0430 #tunnel (\u043e\u0431\u044b\u0447\u043d\u043e 1).", 1.0, 1.0, 5.0, 1.0));
    private final BooleanSetting snapCardinal = this.register(new BooleanSetting("\u0422\u043e\u043b\u044c\u043a\u043e 90\u00b0", "\u041f\u0440\u0438 \u0441\u0442\u0430\u0440\u0442\u0435 \u043f\u0440\u0438\u0432\u044f\u0437\u0430\u0442\u044c dig \u043a N/E/S/W \u2014 \u0440\u043e\u0432\u043d\u044b\u0439 \u0442\u043e\u043d\u043d\u0435\u043b\u044c.", true));
    private final BooleanSetting turnEnabled = this.register(new BooleanSetting("\u0421\u043c\u0435\u043d\u0430 \u043d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u044f", "\u041f\u043e\u0432\u043e\u0440\u0430\u0447\u0438\u0432\u0430\u0442\u044c dig \u043a\u0430\u0436\u0434\u044b\u0435 N \u0431\u043b\u043e\u043a\u043e\u0432.", false));
    private final NumberSetting turnEvery = this.register(new NumberSetting("\u041f\u043e\u0432\u043e\u0440\u043e\u0442 \u043a\u0430\u0436\u0434\u044b\u0435", "\u0411\u043b\u043e\u043a\u043e\u0432 \u0434\u043e \u0441\u043c\u0435\u043d\u044b \u043d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u044f.", 500.0, 50.0, 5000.0, 10.0));
    private final ModeSetting turnMode = this.register(new ModeSetting("\u0422\u0438\u043f \u043f\u043e\u0432\u043e\u0440\u043e\u0442\u0430", "\u041a\u0443\u0434\u0430 \u043a\u0440\u0443\u0442\u0438\u0442\u044c dig-yaw.", "\u0412\u043f\u0440\u0430\u0432\u043e 90", "\u0412\u043f\u0440\u0430\u0432\u043e 90", "\u0412\u043b\u0435\u0432\u043e 90", "\u0420\u0430\u0437\u0432\u043e\u0440\u043e\u0442 180", "\u0417\u043c\u0435\u0439\u043a\u0430"));
    private final NumberSetting markerEvery = this.register(new NumberSetting("\u041c\u0430\u0440\u043a\u0435\u0440 \u043a\u0430\u0436\u0434\u044b\u0435", "\u0421\u0442\u0430\u0432\u0438\u0442\u044c \u0438\u0437\u0443\u043c\u0440\u0443\u0434\u043d\u0443\u044e \u0440\u0443\u0434\u0443 \u043a\u0430\u0436\u0434\u044b\u0435 N \u0431\u043b\u043e\u043a\u043e\u0432.", 50.0, 10.0, 500.0, 5.0));
    private final BooleanSetting placeEmerald = this.register(new BooleanSetting("\u0421\u0442\u0430\u0432\u0438\u0442\u044c \u0438\u0437\u0443\u043c\u0440\u0443\u0434", "\u0422\u0440\u0435\u0439\u043b \u0438\u0437 emerald ore \u043f\u043e \u043f\u0443\u0442\u0438.", true));
    private final BooleanSetting digBreak = this.register(new BooleanSetting("Baritone break", "\u0420\u0430\u0437\u0440\u0435\u0448\u0438\u0442\u044c \u043b\u043e\u043c\u0430\u0442\u044c \u0431\u043b\u043e\u043a\u0438.", true));
    private final BooleanSetting digPlace = this.register(new BooleanSetting("Baritone place", "\u0420\u0430\u0437\u0440\u0435\u0448\u0438\u0442\u044c \u0441\u0442\u0430\u0432\u0438\u0442\u044c \u0431\u043b\u043e\u043a\u0438 (\u043c\u043e\u0441\u0442\u044b).", true));
    private final BooleanSetting smoothBaritone = this.register(new BooleanSetting("\u041f\u043b\u0430\u0432\u043d\u044b\u0439 Baritone", "\u0411\u0435\u0437 parkour, \u0441\u043f\u043e\u043a\u043e\u0439\u043d\u044b\u0439 repath, freeLook.", true));
    private final BooleanSetting avoidSoft = this.register(new BooleanSetting("\u041e\u0431\u0445\u043e\u0434 \u0437\u0435\u043c\u043b\u0438/\u0433\u0440\u0430\u0432\u0438\u044f", "\u041d\u0435 \u043a\u043e\u043f\u0430\u0442\u044c dirt/gravel/sand \u2014 \u043e\u0431\u0445\u043e\u0434\u0438\u0442\u044c.", true));
    private final BooleanSetting alwaysSprint = this.register(new BooleanSetting("\u0412\u0441\u0435\u0433\u0434\u0430 \u0441\u043f\u0440\u0438\u043d\u0442", "\u0414\u0435\u0440\u0436\u0430\u0442\u044c \u0441\u043f\u0440\u0438\u043d\u0442 \u043f\u043e\u043a\u0430 \u043c\u043e\u0436\u043d\u043e \u0431\u0435\u0436\u0430\u0442\u044c.", true));
    private final BooleanSetting autoEat = this.register(new BooleanSetting("\u0410\u0432\u0442\u043e-\u0435\u0434\u0430", "\u0415\u0434\u0430 \u0432 \u043b\u0435\u0432\u043e\u0439 \u0440\u0443\u043a\u0435; \u0435\u0441\u0442\u044c \u043a\u043e\u0433\u0434\u0430 \u043d\u0435\u043b\u044c\u0437\u044f \u0441\u043f\u0440\u0438\u043d\u0442 (hunger \u2264 6).", true));
    private final NumberSetting eatUntil = this.register(new NumberSetting("\u0415\u0441\u0442\u044c \u0434\u043e", "\u041f\u0440\u0435\u043a\u0440\u0430\u0442\u0438\u0442\u044c \u0435\u0441\u0442\u044c \u043f\u0440\u0438 hunger \u2265 N.", 14.0, 8.0, 20.0, 1.0));
    private final BooleanSetting claimWay = this.register(new BooleanSetting("Way \u043f\u043e \u0447\u0430\u0442\u0443", "\u041c\u0435\u0442\u043a\u0430 \u043f\u0440\u0438 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u044f\u0445 \u043e \u0442\u0435\u0440\u0440\u0438\u0442\u043e\u0440\u0438\u0438/\u043f\u0440\u0438\u0432\u0430\u0442\u0435.", true));
    private final StringSetting claimKeywords = this.register(new StringSetting("\u041a\u043b\u044e\u0447\u0435\u0432\u044b\u0435 \u0441\u043b\u043e\u0432\u0430", "\u0427\u0435\u0440\u0435\u0437 | \u2014 \u043f\u043e\u0434\u0441\u0442\u0440\u043e\u043a\u0438 \u0447\u0430\u0442\u0430 (lowercase).", "\u0442\u0435\u0440\u0440\u0438\u0442\u043e\u0440\u0438\u044f|\u0437\u0430\u043d\u044f\u0442|\u043f\u0435\u0440\u0435\u0441\u0435\u0447|\u043f\u0440\u0438\u0432\u0430\u0442|claim|protected|\u0432\u043b\u0430\u0434\u0435|\u043d\u0435\u043b\u044c\u0437\u044f \u0441\u0442\u0440\u043e\u0438\u0442\u044c|\u043d\u0435\u043b\u044c\u0437\u044f \u043b\u043e\u043c\u0430\u0442\u044c|\u0440\u0435\u0433\u0438\u043e\u043d|rg |this land|already claimed|belongs to", 512));
    private final StringSetting claimWayPrefix = this.register(new StringSetting("\u041f\u0440\u0435\u0444\u0438\u043a\u0441 \u043f\u0440\u0438\u0432\u0430\u0442", "\u0418\u043c\u0435\u043d\u0430: \u043f\u0440\u0438\u0432\u0430\u0442, \u043f\u0440\u0438\u0432\u0430\u04421, \u043f\u0440\u0438\u0432\u0430\u04422\u2026", "\u043f\u0440\u0438\u0432\u0430\u0442", 32));
    private final BooleanSetting scanSigns = this.register(new BooleanSetting("\u0421\u043a\u0430\u043d \u043f\u0440\u0438\u0437\u043d\u0430\u043a\u043e\u0432", "\u0411\u043b\u043e\u043a\u0438/\u043c\u043e\u0431\u044b \u0431\u0430\u0437 \u2192 way (\u0441\u0443\u043d\u0434\u0443\u043a, \u0432\u043e\u0440\u043e\u043d\u043a\u0430, \u0437\u0435\u043b\u044c\u0435\u0432\u0430\u0440\u043a\u0430\u2026)", true));
    private final MultiModeSetting signTypes = this.register(new MultiModeSetting("\u041f\u0440\u0438\u0437\u043d\u0430\u043a\u0438", "\u0427\u0442\u043e \u0438\u0441\u043a\u0430\u0442\u044c \u043d\u0430 \u0431\u0430\u0437\u0430\u0445.", ALL_SIGNS, "\u0416\u0438\u0442\u0435\u043b\u0438", "\u0428\u0430\u043b\u043a\u0435\u0440\u044b", "\u0421\u0443\u043d\u0434\u0443\u043a\u0438", "\u0421\u043f\u0430\u0432\u043d\u0435\u0440\u044b", "\u041c\u0430\u044f\u043a\u0438", "\u0412\u043e\u0440\u043e\u043d\u043a\u0438", "\u041a\u043d\u0438\u0436\u043d\u044b\u0435 \u043f\u043e\u043b\u043a\u0438", "\u0421\u0442\u043e\u043b \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u044f", "\u0417\u0435\u043b\u044c\u0435\u0432\u0430\u0440\u043a\u0438", "\u041f\u0435\u0447\u0438", "\u0412\u0435\u0440\u0441\u0442\u0430\u043a\u0438", "\u041d\u0430\u043a\u043e\u0432\u0430\u043b\u044c\u043d\u0438", "\u0422\u043e\u0447\u0438\u043b\u043e/\u043a\u0443\u0437\u043d\u044f/\u0441\u0442\u0430\u043d\u043e\u043a", "\u041a\u0430\u0444\u0435\u0434\u0440\u044b"));
    private final NumberSetting scanRange = this.register(new NumberSetting("\u0421\u043a\u0430\u043d range", "\u0420\u0430\u0434\u0438\u0443\u0441 \u043f\u043e\u0438\u0441\u043a\u0430 \u043f\u0440\u0438\u0437\u043d\u0430\u043a\u043e\u0432 (\u0447\u0430\u043d\u043a\u0438/BE + \u043b\u0451\u0433\u043a\u0438\u0439 \u0441\u043a\u0430\u043d).", 32.0, 12.0, 64.0, 4.0));
    private final NumberSetting scanInterval = this.register(new NumberSetting("\u0421\u043a\u0430\u043d \u0438\u043d\u0442\u0435\u0440\u0432\u0430\u043b (\u0442)", "\u0420\u0430\u0437 \u0432 N \u0442\u0438\u043a\u043e\u0432 \u0441\u043a\u0430\u043d\u0438\u0440\u043e\u0432\u0430\u0442\u044c (\u0432\u044b\u0448\u0435 = \u043c\u0435\u043d\u044c\u0448\u0435 \u043b\u0430\u0433\u043e\u0432).", 40.0, 10.0, 200.0, 5.0));
    private final BooleanSetting heavyScan = this.register(new BooleanSetting("\u0422\u044f\u0436\u0451\u043b\u044b\u0439 \u0441\u043a\u0430\u043d", "\u041f\u043e\u043b\u043d\u044b\u0439 voxel (\u043f\u043e\u043b\u043a\u0438/\u0432\u0435\u0440\u0441\u0442\u0430\u043a). \u041b\u0430\u0433\u0430\u0435\u0442 \u2014 \u0432\u044b\u043a\u043b. \u0435\u0441\u043b\u0438 FPS \u043f\u0430\u0434\u0430\u0435\u0442.", false));
    private final NumberSetting wayCooldown = this.register(new NumberSetting("Way CD (\u0441)", "\u041c\u0438\u043d. \u0434\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f/\u0432\u0440\u0435\u043c\u044f \u043c\u0435\u0436\u0434\u0443 \u043f\u043e\u0445\u043e\u0436\u0438\u043c\u0438 \u043c\u0435\u0442\u043a\u0430\u043c\u0438.", 8.0, 2.0, 60.0, 1.0));
    private final NumberSetting wayMinDist = this.register(new NumberSetting("Way min dist", "\u041d\u0435 \u0441\u0442\u0430\u0432\u0438\u0442\u044c way \u0431\u043b\u0438\u0436\u0435 N \u0431\u043b\u043e\u043a\u043e\u0432 \u043a \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u044e\u0449\u0435\u0439.", 40.0, 10.0, 200.0, 5.0));
    private final BooleanSetting notify = this.register(new BooleanSetting("\u0427\u0430\u0442", "\u041b\u043e\u0433\u0438 \u043c\u043e\u0434\u0443\u043b\u044f.", true));
    private final BooleanSetting renderTrail = this.register(new BooleanSetting("ESP \u043c\u0430\u0440\u043a\u0435\u0440\u044b", "\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u043f\u043e\u0441\u043b\u0435\u0434\u043d\u0438\u0435 emerald-\u0442\u043e\u0447\u043a\u0438.", true));
    private final BooleanSetting stopOnClaim = this.register(new BooleanSetting("\u0421\u0442\u043e\u043f \u043d\u0430 claim", "\u041e\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c dig \u043f\u0440\u0438 \u0441\u0440\u0430\u0431\u0430\u0442\u044b\u0432\u0430\u043d\u0438\u0438 claim-\u0447\u0430\u0442\u0430.", false));
    private float digYaw;
    private double lastSampleX;
    private double lastSampleZ;
    private double traveledSinceRepath;
    private double traveledSinceMarker;
    private double traveledSinceTurn;
    private double totalTraveled;
    private int tickCounter;
    private int selectedSlotBackup = -1;
    private long lastPlaceMs;
    private boolean wasPathing;
    private boolean snakeNextLeft = true;
    private boolean eating;
    private boolean pausedForFood;
    private long lastFoodSwapMs;
    private final List<BlockPos> recentMarkers = new ArrayList<BlockPos>();
    private final Set<BlockPos> protectedMarkers = ConcurrentHashMap.newKeySet();
    private final Set<String> claimedWayKeys = ConcurrentHashMap.newKeySet();
    private final Set<Long> signedChunks = ConcurrentHashMap.newKeySet();
    private final Map<String, Integer> wayNameCounters = new HashMap<String, Integer>();
    private long lastClaimWayMs;
    private long lastSignWayMs;
    private int busyStuckTicks;
    private double busyStuckTravelSnapshot;

    public BaseFinder() {
        super("BaseFinder", "Dig: GoalXZ \u0438\u043b\u0438 #tunnel \u00b7 emerald/way \u00b7 claim\u2192\u043f\u0440\u0438\u0432\u0430\u04421 \u00b7 \u0441\u043a\u0430\u043d \u0441\u0443\u043d\u0434\u0443\u043a1\u2026", ModuleCategory.MISC);
        this.repathEvery.visibleWhen(() -> this.digMode.is("1 GoalXZ"));
        this.digDistance.visibleWhen(() -> this.digMode.is("1 GoalXZ") || this.digMode.is("2 Tunnel"));
        this.tunnelHeight.visibleWhen(() -> this.digMode.is("2 Tunnel"));
        this.tunnelWidth.visibleWhen(() -> this.digMode.is("2 Tunnel"));
        this.turnEvery.visibleWhen(this.turnEnabled::getValue);
        this.turnMode.visibleWhen(this.turnEnabled::getValue);
        this.eatUntil.visibleWhen(this.autoEat::getValue);
        this.claimKeywords.visibleWhen(this.claimWay::getValue);
        this.claimWayPrefix.visibleWhen(this.claimWay::getValue);
        this.signTypes.visibleWhen(this.scanSigns::getValue);
        this.scanRange.visibleWhen(this.scanSigns::getValue);
        this.scanInterval.visibleWhen(this.scanSigns::getValue);
        this.heavyScan.visibleWhen(this.scanSigns::getValue);
    }

    private boolean isTunnelMode() {
        return this.digMode.is("2 Tunnel");
    }

    @Override
    protected void onEnable() {
        if (BaseFinder.mc.player == null || BaseFinder.mc.world == null) {
            this.setEnabled(false);
            return;
        }
        if (!BaritoneMovementHelper.isAvailable()) {
            BaseFinder.msg("\u00a7cBaritone \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d (libs/mods).");
            this.setEnabled(false);
            return;
        }
        this.digYaw = BaseFinder.mc.player.getYaw();
        if (((Boolean)this.snapCardinal.getValue()).booleanValue()) {
            this.digYaw = BaseFinder.snapToCardinal(this.digYaw);
        }
        this.lastSampleX = BaseFinder.mc.player.getX();
        this.lastSampleZ = BaseFinder.mc.player.getZ();
        this.traveledSinceRepath = 0.0;
        this.traveledSinceMarker = 0.0;
        this.traveledSinceTurn = 0.0;
        this.totalTraveled = 0.0;
        this.tickCounter = 0;
        this.wasPathing = false;
        this.snakeNextLeft = true;
        this.recentMarkers.clear();
        this.protectedMarkers.clear();
        this.signedChunks.clear();
        this.wayNameCounters.clear();
        if (((Boolean)this.smoothBaritone.getValue()).booleanValue()) {
            BaritoneMovementHelper.applySmoothDigProfile((Boolean)this.digBreak.getValue(), (Boolean)this.digPlace.getValue());
        }
        BaritoneMovementHelper.setAllowSprint(true);
        BaritoneMovementHelper.avoidBreakingEmeraldOre();
        if (((Boolean)this.avoidSoft.getValue()).booleanValue()) {
            BaritoneMovementHelper.avoidSoftTerrain();
        }
        this.eating = false;
        this.pausedForFood = false;
        this.busyStuckTicks = 0;
        this.busyStuckTravelSnapshot = 0.0;
        this.issueDigGoal(true);
        String modeLabel = this.isTunnelMode() ? "\u00a7d#tunnel" : "\u00a7bGoalXZ";
        BaseFinder.msg("\u00a7aDig " + modeLabel + " \u00a7f" + BaseFinder.cardinalName(this.digYaw) + " \u00a77(" + String.format(Locale.ROOT, "%.0f\u00b0", Float.valueOf(this.digYaw)) + ")" + (String)(this.isTunnelMode() ? " \u00a77\u00b7 " + ((Double)this.tunnelHeight.getValue()).intValue() + "x" + ((Double)this.tunnelWidth.getValue()).intValue() : "") + " \u00a77\u00b7 marker \u00a7f" + ((Double)this.markerEvery.getValue()).intValue() + "b" + (String)((Boolean)this.turnEnabled.getValue() != false ? " \u00a77\u00b7 turn \u00a7f" + ((Double)this.turnEvery.getValue()).intValue() + "b" : ""));
    }

    @Override
    protected void onDisable() {
        BaritoneMovementHelper.cancel();
        this.stopEating(MinecraftClient.getInstance());
        if (mc != null && BaseFinder.mc.options != null) {
            BaseFinder.mc.options.sprintKey.setPressed(false);
            BaseFinder.mc.options.useKey.setPressed(false);
        }
        this.restoreHotbar();
        this.recentMarkers.clear();
        this.eating = false;
        this.pausedForFood = false;
    }

    @SubscribeEvent
    private void onTick(TickEvent.Pre event) {
        boolean busy;
        MinecraftClient client = event.getClient();
        if (client == null || client.player == null || client.world == null) {
            return;
        }
        if (!BaritoneMovementHelper.isAvailable()) {
            BaseFinder.msg("\u00a7cBaritone \u043f\u0440\u043e\u043f\u0430\u043b \u2014 \u0432\u044b\u043a\u043b.");
            this.setEnabled(false);
            return;
        }
        this.tickCounter = (this.tickCounter + 1) % 1000000;
        this.updateTravel(client);
        if (((Boolean)this.autoEat.getValue()).booleanValue()) {
            this.handleAutoEat(client);
        }
        if (((Boolean)this.alwaysSprint.getValue()).booleanValue() && !this.eating) {
            this.forceSprint(client);
        }
        if (((Boolean)this.scanSigns.getValue()).booleanValue() && this.tickCounter % Math.max(1, ((Double)this.scanInterval.getValue()).intValue()) == 0) {
            this.scanBaseSigns(client);
        }
        if (this.eating || this.pausedForFood) {
            return;
        }
        if (((Boolean)this.turnEnabled.getValue()).booleanValue() && this.traveledSinceTurn >= (Double)this.turnEvery.getValue()) {
            this.applyTurn();
            this.traveledSinceTurn = 0.0;
            this.traveledSinceRepath = 0.0;
            this.issueDigGoal(true);
        }
        if (busy = BaritoneMovementHelper.isBusy()) {
            if (Math.abs(this.traveledSinceRepath - this.busyStuckTravelSnapshot) < 0.05) {
                ++this.busyStuckTicks;
            } else {
                this.busyStuckTicks = 0;
                this.busyStuckTravelSnapshot = this.traveledSinceRepath;
            }
            if (this.busyStuckTicks >= 100) {
                this.issueDigGoal(true);
                this.busyStuckTicks = 0;
                this.traveledSinceRepath = 0.0;
            }
        } else {
            this.busyStuckTicks = 0;
            this.busyStuckTravelSnapshot = this.traveledSinceRepath;
        }
        if (!busy && this.wasPathing) {
            this.issueDigGoal(false);
        } else if (!this.isTunnelMode() && this.traveledSinceRepath >= (Double)this.repathEvery.getValue()) {
            this.issueDigGoal(false);
            this.traveledSinceRepath = 0.0;
        } else if (this.tickCounter % 40 == 0 && !busy) {
            this.issueDigGoal(false);
        } else if (this.tickCounter % 100 == 0 && busy) {
            this.issueDigGoal(false);
        }
        this.wasPathing = busy;
        if (this.traveledSinceMarker >= (Double)this.markerEvery.getValue()) {
            this.doTrailMarker(client);
            this.traveledSinceMarker = 0.0;
        }
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (!(this.isEnabled() && event.isReceive() && ((Boolean)this.claimWay.getValue()).booleanValue())) {
            return;
        }
        Packet<?> packet2 = event.getPacket();
        if (!(packet2 instanceof GameMessageS2CPacket)) {
            return;
        }
        GameMessageS2CPacket packet = (GameMessageS2CPacket)packet2;
        try {
            String raw;
            Text content = packet.comp_763();
            String string = raw = content == null ? "" : content.getString();
            if (raw.isBlank()) {
                return;
            }
            String low = BaseFinder.stripFormatting(raw).toLowerCase(Locale.ROOT);
            if (this.matchesClaim(low)) {
                this.onClaimDetected(raw);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @SubscribeEvent
    private void onRender(WorldRenderEvent event) {
        if (!((Boolean)this.renderTrail.getValue()).booleanValue() || this.recentMarkers.isEmpty()) {
            return;
        }
        for (BlockPos p : this.recentMarkers) {
            Render3D.drawBox(new Box(p).expand(0.02), -2013200538, 1.2f);
        }
        if (BaseFinder.mc.player != null) {
            double rad = Math.toRadians(this.digYaw);
            Vec3d from = BaseFinder.mc.player.getEntityPos().add(0.0, 0.1, 0.0);
            Vec3d to = from.add(-Math.sin(rad) * 3.0, 0.0, Math.cos(rad) * 3.0);
            Render3D.drawLine(from, to, -1437217537, 2.0f, false);
        }
    }

    private void issueDigGoal(boolean forceProfile) {
        if (forceProfile && ((Boolean)this.smoothBaritone.getValue()).booleanValue()) {
            BaritoneMovementHelper.applySmoothDigProfile((Boolean)this.digBreak.getValue(), (Boolean)this.digPlace.getValue());
            BaritoneMovementHelper.setAllowSprint(true);
        }
        if (this.isTunnelMode()) {
            int depth;
            int w;
            int h = ((Double)this.tunnelHeight.getValue()).intValue();
            boolean ok = BaritoneMovementHelper.startTunnel(this.digYaw, h, w = ((Double)this.tunnelWidth.getValue()).intValue(), depth = ((Double)this.digDistance.getValue()).intValue());
            if (!ok && ((Boolean)this.notify.getValue()).booleanValue() && forceProfile) {
                BaseFinder.msg("\u00a7c#tunnel \u043d\u0435 \u0437\u0430\u043f\u0443\u0441\u0442\u0438\u043b\u0441\u044f \u2014 \u043f\u0440\u043e\u0432\u0435\u0440\u044c Baritone / prefix");
            }
            return;
        }
        int dist = Math.max(200, ((Double)this.digDistance.getValue()).intValue());
        BaritoneMovementHelper.goForwardXZ(this.digYaw, dist);
    }

    private void applyTurn() {
        float before = this.digYaw;
        String mode = (String)this.turnMode.getValue();
        if ("\u0412\u043b\u0435\u0432\u043e 90".equals(mode)) {
            this.digYaw -= 90.0f;
        } else if ("\u0420\u0430\u0437\u0432\u043e\u0440\u043e\u0442 180".equals(mode)) {
            this.digYaw += 180.0f;
        } else if ("\u0417\u043c\u0435\u0439\u043a\u0430".equals(mode)) {
            this.digYaw += this.snakeNextLeft ? -90.0f : 90.0f;
            this.snakeNextLeft = !this.snakeNextLeft;
        } else {
            this.digYaw += 90.0f;
        }
        this.digYaw = BaseFinder.normalizeYaw(this.digYaw);
        if (((Boolean)this.snapCardinal.getValue()).booleanValue()) {
            this.digYaw = BaseFinder.snapToCardinal(this.digYaw);
        }
        if (((Boolean)this.notify.getValue()).booleanValue()) {
            BaseFinder.msg("\u00a7b\u041f\u043e\u0432\u043e\u0440\u043e\u0442 \u00a77" + String.format(Locale.ROOT, "%.0f\u00b0", Float.valueOf(before)) + " \u2192 \u00a7f" + BaseFinder.cardinalName(this.digYaw) + " \u00a77(" + String.format(Locale.ROOT, "%.0f\u00b0", Float.valueOf(this.digYaw)) + ")");
        }
    }

    private static float snapToCardinal(float yaw) {
        float n = BaseFinder.normalizeYaw(yaw);
        int q = Math.round(n / 90.0f);
        return BaseFinder.normalizeYaw((float)q * 90.0f);
    }

    private static float normalizeYaw(float yaw) {
        if ((yaw %= 360.0f) >= 180.0f) {
            yaw -= 360.0f;
        }
        if (yaw < -180.0f) {
            yaw += 360.0f;
        }
        return yaw;
    }

    private static String cardinalName(float yaw) {
        float n = BaseFinder.normalizeYaw(yaw);
        int q = Math.floorMod(Math.round(n / 90.0f), 4);
        return switch (q) {
            case 0 -> "\u042e\u0433 (+Z)";
            case 1 -> "\u0417\u0430\u043f\u0430\u0434 (-X)";
            case 2 -> "\u0421\u0435\u0432\u0435\u0440 (-Z)";
            default -> "\u0412\u043e\u0441\u0442\u043e\u043a (+X)";
        };
    }

    private void updateTravel(MinecraftClient client) {
        double z;
        double x = client.player.getX();
        double step = BaseFinder.horizontal(x, z = client.player.getZ(), this.lastSampleX, this.lastSampleZ);
        if (step < 0.12) {
            return;
        }
        this.lastSampleX = x;
        this.lastSampleZ = z;
        this.traveledSinceRepath += step;
        this.traveledSinceMarker += step;
        this.traveledSinceTurn += step;
        this.totalTraveled += step;
    }

    private static double horizontal(double x1, double z1, double x0, double z0) {
        double dx = x1 - x0;
        double dz = z1 - z0;
        return Math.sqrt(dx * dx + dz * dz);
    }

    private void doTrailMarker(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            return;
        }
        BlockPos here = client.player.getBlockPos();
        boolean placed = false;
        if (((Boolean)this.placeEmerald.getValue()).booleanValue()) {
            placed = this.tryPlaceEmeraldOffPath(client);
        }
        if (placed) {
            BaritoneMovementHelper.avoidBreakingEmeraldOre();
            return;
        }
        String name = this.nextWayName("trail");
        if (this.addWayUnique(name, here, "trail")) {
            if (((Boolean)this.notify.getValue()).booleanValue()) {
                BaseFinder.msg("\u00a7e\u041c\u0435\u0442\u043a\u0430 \u00a7f" + name + " \u00a77(\u0440\u0443\u0434\u0430 \u043d\u0435 \u043f\u043e\u0441\u0442\u0430\u0432\u0438\u043b\u0430\u0441\u044c)");
            }
        } else if (((Boolean)this.notify.getValue()).booleanValue()) {
            BaseFinder.msg("\u00a78\u041c\u0435\u0442\u043a\u0430 \u043f\u0440\u043e\u043f\u0443\u0449\u0435\u043d\u0430 (\u0443\u0436\u0435 \u0435\u0441\u0442\u044c \u0440\u044f\u0434\u043e\u043c)");
        }
    }

    private boolean tryPlaceEmeraldOffPath(MinecraftClient client) {
        boolean ok;
        int prev;
        if (client.interactionManager == null) {
            return false;
        }
        if (System.currentTimeMillis() - this.lastPlaceMs < 350L) {
            return false;
        }
        int slot = InventoryUtils.findItemInHotbar(Items.EMERALD_ORE);
        if (slot < 0) {
            slot = InventoryUtils.findItemInHotbar(Items.DEEPSLATE_EMERALD_ORE);
        }
        if (slot < 0) {
            return false;
        }
        BlockPos feet = client.player.getBlockPos();
        BlockPos target = this.findOffPathPlaceTarget(client, feet);
        if (target == null) {
            return false;
        }
        if (this.isOnDigPath(target, feet) && ((target = this.offsetToSide(client, feet, 2)) == null || this.isOnDigPath(target, feet))) {
            return false;
        }
        this.selectedSlotBackup = prev = client.player.getInventory().getSelectedSlot();
        client.player.getInventory().setSelectedSlot(slot);
        BlockPos against = target.down();
        Direction face = Direction.UP;
        if (client.world.getBlockState(against).isAir() || client.world.getBlockState(against).isReplaceable()) {
            boolean found = false;
            for (Direction d : Direction.values()) {
                BlockPos n = target.offset(d);
                BlockState ns = client.world.getBlockState(n);
                if (ns.isAir() || ns.isReplaceable()) continue;
                against = n;
                face = d.getOpposite();
                found = true;
                break;
            }
            if (!found) {
                client.player.getInventory().setSelectedSlot(prev);
                this.selectedSlotBackup = -1;
                return false;
            }
        }
        Vec3d hitVec = Vec3d.ofCenter((Vec3i)against).add((double)face.getOffsetX() * 0.5, (double)face.getOffsetY() * 0.5, (double)face.getOffsetZ() * 0.5);
        BlockHitResult bhr = new BlockHitResult(hitVec, face, against, false);
        ActionResult result = client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, bhr);
        client.player.getInventory().setSelectedSlot(prev);
        this.selectedSlotBackup = -1;
        if (!result.isAccepted()) {
            return false;
        }
        BlockState after = client.world.getBlockState(target);
        boolean bl = ok = after.isOf(Blocks.EMERALD_ORE) || after.isOf(Blocks.DEEPSLATE_EMERALD_ORE) || after.getBlock().getTranslationKey().contains("emerald_ore");
        if (after.isAir()) {
            return false;
        }
        this.lastPlaceMs = System.currentTimeMillis();
        BlockPos imm = target.toImmutable();
        this.recentMarkers.add(imm);
        if (this.recentMarkers.size() > 40) {
            this.recentMarkers.removeFirst();
        }
        this.protectedMarkers.add(imm);
        if (((Boolean)this.notify.getValue()).booleanValue()) {
            BaseFinder.msg("\u00a7aEmerald \u00a77@ \u00a7f" + imm.getX() + " " + imm.getY() + " " + imm.getZ() + (ok ? "" : " \u00a78(placed block)"));
        }
        return true;
    }

    private BlockPos findOffPathPlaceTarget(MinecraftClient client, BlockPos feet) {
        for (int side : new int[]{2, 3, -2, -3, 1, -1}) {
            BlockPos p = this.offsetToSide(client, feet, side);
            if (p == null || !this.canPlaceAt(client, p) || this.isOnDigPath(p, feet)) continue;
            return p;
        }
        double rad = Math.toRadians(this.digYaw);
        int backX = feet.getX() - (int)Math.round(-Math.sin(rad) * 2.0);
        int backZ = feet.getZ() - (int)Math.round(Math.cos(rad) * 2.0);
        for (int side : new int[]{2, -2, 3, -3}) {
            double sideRad = rad + 1.5707963267948966;
            int sx = backX + (int)Math.round(-Math.sin(sideRad) * (double)side);
            int sz = backZ + (int)Math.round(Math.cos(sideRad) * (double)side);
            for (int dy = 0; dy >= -2; --dy) {
                BlockPos p = new BlockPos(sx, feet.getY() + dy, sz);
                if (!this.canPlaceAt(client, p) || this.isOnDigPath(p, feet)) continue;
                return p;
            }
        }
        return null;
    }

    private BlockPos offsetToSide(MinecraftClient client, BlockPos feet, int sideBlocks) {
        double rad = Math.toRadians(this.digYaw);
        double sideRad = rad + 1.5707963267948966;
        int sx = feet.getX() + (int)Math.round(-Math.sin(sideRad) * (double)sideBlocks);
        int sz = feet.getZ() + (int)Math.round(Math.cos(sideRad) * (double)sideBlocks);
        for (int dy = 0; dy >= -2; --dy) {
            BlockPos p = new BlockPos(sx, feet.getY() + dy, sz);
            if (!this.canPlaceAt(client, p)) continue;
            return p;
        }
        return null;
    }

    private boolean canPlaceAt(MinecraftClient client, BlockPos p) {
        BlockState st = client.world.getBlockState(p);
        BlockState under = client.world.getBlockState(p.down());
        return (st.isAir() || st.isReplaceable()) && !under.isAir() && !under.isReplaceable();
    }

    private boolean isOnDigPath(BlockPos p, BlockPos feet) {
        double rad = Math.toRadians(this.digYaw);
        int fx = (int)Math.round(-Math.sin(rad));
        int fz = (int)Math.round(Math.cos(rad));
        if (p.getX() == feet.getX() && p.getZ() == feet.getZ()) {
            return true;
        }
        if (p.getX() == feet.getX() + fx && p.getZ() == feet.getZ() + fz) {
            return true;
        }
        return p.getX() == feet.getX() + fx * 2 && p.getZ() == feet.getZ() + fz * 2;
    }

    private void restoreHotbar() {
        if (this.selectedSlotBackup >= 0 && BaseFinder.mc.player != null) {
            try {
                BaseFinder.mc.player.getInventory().setSelectedSlot(this.selectedSlotBackup);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.selectedSlotBackup = -1;
        }
    }

    private void forceSprint(MinecraftClient client) {
        boolean moving;
        if (client.player == null || client.options == null) {
            return;
        }
        int food = client.player.getHungerManager().getFoodLevel();
        if (food <= 6 || client.player.isUsingItem()) {
            return;
        }
        boolean bl = moving = client.player.input != null && (client.player.input.getMovementInput().x != 0.0f || client.player.input.getMovementInput().y != 0.0f);
        if (!moving && !BaritoneMovementHelper.isBusy()) {
            return;
        }
        client.options.sprintKey.setPressed(true);
        if (!client.player.isSprinting() && client.player.isOnGround()) {
            client.player.setSprinting(true);
        }
    }

    private void handleAutoEat(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null) {
            return;
        }
        int food = client.player.getHungerManager().getFoodLevel();
        int stopAt = ((Double)this.eatUntil.getValue()).intValue();
        if (this.eating) {
            if (food >= stopAt || client.player.isDead()) {
                this.stopEating(client);
                if (this.pausedForFood) {
                    this.pausedForFood = false;
                    this.issueDigGoal(true);
                }
            } else if (!client.player.isUsingItem()) {
                this.startEatingOffhand(client);
            }
            return;
        }
        if (food > 6) {
            return;
        }
        this.ensureFoodInOffhand(client);
        if (!BaseFinder.isFood(client.player.getOffHandStack())) {
            if (((Boolean)this.notify.getValue()).booleanValue() && this.tickCounter % 80 == 0) {
                BaseFinder.msg("\u00a7e\u041d\u0435\u0442 \u0435\u0434\u044b \u0434\u043b\u044f offhand");
            }
            return;
        }
        if (!this.pausedForFood) {
            BaritoneMovementHelper.cancel();
            this.pausedForFood = true;
        }
        this.startEatingOffhand(client);
    }

    private void startEatingOffhand(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null) {
            return;
        }
        if (!BaseFinder.isFood(client.player.getOffHandStack())) {
            return;
        }
        try {
            client.interactionManager.interactItem((PlayerEntity)client.player, Hand.OFF_HAND);
            client.options.useKey.setPressed(true);
            this.eating = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private void stopEating(MinecraftClient client) {
        if (client != null && client.options != null) {
            client.options.useKey.setPressed(false);
        }
        if (client != null && client.player != null && client.player.isUsingItem()) {
            try {
                client.player.stopUsingItem();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        this.eating = false;
    }

    private void ensureFoodInOffhand(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        if (BaseFinder.isFood(client.player.getOffHandStack())) {
            return;
        }
        if (System.currentTimeMillis() - this.lastFoodSwapMs < 400L) {
            return;
        }
        int hotbar = BaseFinder.findFoodHotbar(client);
        if (hotbar >= 0) {
            int prev = client.player.getInventory().getSelectedSlot();
            client.player.getInventory().setSelectedSlot(hotbar);
            try {
                if (client.getNetworkHandler() != null) {
                    client.getNetworkHandler().sendPacket((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            client.player.getInventory().setSelectedSlot(prev);
            this.lastFoodSwapMs = System.currentTimeMillis();
            return;
        }
        int inv = BaseFinder.findFoodInventory(client);
        if (inv >= 0 && client.interactionManager != null) {
            try {
                int containerSlot = inv < 9 ? inv + 36 : inv;
                client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, containerSlot, 40, SlotActionType.SWAP, (PlayerEntity)client.player);
                this.lastFoodSwapMs = System.currentTimeMillis();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static int findFoodHotbar(MinecraftClient client) {
        for (int i = 0; i < 9; ++i) {
            if (!BaseFinder.isFood(client.player.getInventory().getStack(i))) continue;
            return i;
        }
        return -1;
    }

    private static int findFoodInventory(MinecraftClient client) {
        for (int i = 9; i < 36; ++i) {
            if (!BaseFinder.isFood(client.player.getInventory().getStack(i))) continue;
            return i;
        }
        return -1;
    }

    private static boolean isFood(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        try {
            if (stack.get(DataComponentTypes.FOOD) != null) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            ConsumableComponent c = (ConsumableComponent)stack.get(DataComponentTypes.CONSUMABLE);
            if (c != null) {
                return true;
            }
        }
        catch (Throwable c) {
            // empty catch block
        }
        Item item = stack.getItem();
        return item == Items.COOKED_BEEF || item == Items.COOKED_PORKCHOP || item == Items.COOKED_CHICKEN || item == Items.COOKED_MUTTON || item == Items.COOKED_RABBIT || item == Items.COOKED_SALMON || item == Items.COOKED_COD || item == Items.BREAD || item == Items.GOLDEN_CARROT || item == Items.GOLDEN_APPLE || item == Items.BAKED_POTATO || item == Items.APPLE || item == Items.DRIED_KELP || item == Items.COOKED_COD;
    }

    private boolean matchesClaim(String low) {
        String raw = (String)this.claimKeywords.getValue();
        if (raw == null || raw.isBlank()) {
            return false;
        }
        for (String part : raw.split("\\|")) {
            String k = part.trim().toLowerCase(Locale.ROOT);
            if (k.isEmpty() || !low.contains(k)) continue;
            return true;
        }
        return false;
    }

    private void onClaimDetected(String original) {
        if (BaseFinder.mc.player == null) {
            return;
        }
        long now = System.currentTimeMillis();
        if ((double)(now - this.lastClaimWayMs) < (Double)this.wayCooldown.getValue() * 1000.0) {
            return;
        }
        BlockPos pos = BaseFinder.mc.player.getBlockPos();
        String prefix = BaseFinder.safeName((String)this.claimWayPrefix.getValue(), "\u043f\u0440\u0438\u0432\u0430\u0442");
        String name = this.nextWayName(prefix);
        if (!this.addWayUnique(name, pos, "\u043f\u0440\u0438\u0432\u0430\u0442")) {
            return;
        }
        this.lastClaimWayMs = now;
        BaseFinder.msg("\u00a7c" + name + " \u00a77@ \u00a7f" + pos.getX() + " " + pos.getY() + " " + pos.getZ() + " \u00a78\u2192 dig \u0434\u0430\u043b\u044c\u0448\u0435");
        if (((Boolean)this.notify.getValue()).booleanValue()) {
            String shortMsg = original.length() > 80 ? original.substring(0, 80) + "\u2026" : original;
            BaseFinder.msg("\u00a78\u00ab" + BaseFinder.stripFormatting(shortMsg) + "\u00bb");
        }
        if (((Boolean)this.stopOnClaim.getValue()).booleanValue()) {
            BaritoneMovementHelper.cancel();
            this.setEnabled(false);
            BaseFinder.msg("\u00a7eDig \u043e\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d (\u0421\u0442\u043e\u043f \u043d\u0430 claim)");
        }
    }

    private void scanBaseSigns(MinecraftClient client) {
        double r = (Double)this.scanRange.getValue();
        BlockPos origin = client.player.getBlockPos();
        Box box = client.player.getBoundingBox().expand(r);
        double r2 = r * r;
        if (this.signTypes.isSelected(SIGN_VILLAGER)) {
            for (Entity e : client.world.getOtherEntities((Entity)client.player, box, ent -> ent instanceof MerchantEntity)) {
                this.markSign("\u0436\u0438\u0442\u0435\u043b\u044c", e.getBlockPos());
            }
        }
        int chunkR = Math.max(1, (int)Math.ceil(r / 16.0));
        int cx0 = origin.getX() >> 4;
        int cz0 = origin.getZ() >> 4;
        for (int dx = -chunkR; dx <= chunkR; ++dx) {
            for (int dz = -chunkR; dz <= chunkR; ++dz) {
                WorldChunk chunk;
                int cx = cx0 + dx;
                int cz = cz0 + dz;
                if (!client.world.getChunkManager().isChunkLoaded(cx, cz) || (chunk = client.world.getChunkManager().getWorldChunk(cx, cz)) == null) continue;
                try {
                    for (Map.Entry entry : chunk.getBlockEntities().entrySet()) {
                        BlockPos pos = (BlockPos)entry.getKey();
                        if (pos.getSquaredDistance((Vec3i)origin) > r2) continue;
                        BlockEntity be = (BlockEntity)entry.getValue();
                        Block b = chunk.getBlockState(pos).getBlock();
                        this.tryMarkBaseBlock(b, be, pos);
                    }
                    continue;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        if (((Boolean)this.heavyScan.getValue()).booleanValue()) {
            this.scanNonBeBlocksCheap(client, origin, r, r2);
        }
    }

    private void scanNonBeBlocksCheap(MinecraftClient client, BlockPos origin, double r, double r2) {
        int step = 2;
        int yPad = 16;
        int budget = 12000;
        int ri = (int)Math.ceil(r);
        BlockPos.Mutable mut = new BlockPos.Mutable();
        int phase = this.tickCounter % step;
        for (int x = -ri + phase; x <= ri && budget > 0; x += step) {
            for (int z = -ri; z <= ri && budget > 0; z += step) {
                if ((double)(x * x + z * z) > r2) continue;
                int wx = origin.getX() + x;
                int wz = origin.getZ() + z;
                mut.set(wx, origin.getY(), wz);
                if (!client.world.isChunkLoaded((BlockPos)mut)) continue;
                for (int y = -yPad; y <= yPad && budget > 0; y += step) {
                    Block b;
                    --budget;
                    mut.set(wx, origin.getY() + y, wz);
                    BlockState st = client.world.getBlockState((BlockPos)mut);
                    if (st.isAir() || (b = st.getBlock()) != Blocks.BOOKSHELF && b != Blocks.CHISELED_BOOKSHELF && b != Blocks.ENCHANTING_TABLE && b != Blocks.CRAFTING_TABLE && b != Blocks.ANVIL && b != Blocks.CHIPPED_ANVIL && b != Blocks.DAMAGED_ANVIL && b != Blocks.GRINDSTONE && b != Blocks.SMITHING_TABLE && b != Blocks.STONECUTTER && b != Blocks.LOOM && b != Blocks.CARTOGRAPHY_TABLE && b != Blocks.FLETCHING_TABLE && b != Blocks.COMPOSTER && b != Blocks.BELL && b != Blocks.END_PORTAL_FRAME) continue;
                    this.tryMarkBaseBlock(b, null, mut.toImmutable());
                }
            }
        }
    }

    private void tryMarkBaseBlock(Block b, BlockEntity be, BlockPos pos) {
        if (b == null || pos == null) {
            return;
        }
        if (this.signTypes.isSelected(SIGN_SHULKER) && (b instanceof ShulkerBoxBlock || be instanceof ShulkerBoxBlockEntity)) {
            if (BaseFinder.isEmptyContainer(be)) {
                return;
            }
            this.markSign("\u0448\u0430\u043b\u043a\u0435\u0440", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_CHEST) && (be instanceof ChestBlockEntity || be instanceof BarrelBlockEntity || b == Blocks.CHEST || b == Blocks.TRAPPED_CHEST || b == Blocks.ENDER_CHEST || b == Blocks.BARREL)) {
            if (b != Blocks.ENDER_CHEST && BaseFinder.isEmptyContainer(be)) {
                return;
            }
            this.markSign(b == Blocks.ENDER_CHEST ? "\u044d\u043d\u0434\u0435\u0440" : "\u0441\u0443\u043d\u0434\u0443\u043a", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_HOPPER) && (b == Blocks.HOPPER || b == Blocks.DROPPER || b == Blocks.DISPENSER || b == Blocks.CRAFTER)) {
            String lab = b == Blocks.HOPPER ? "\u0432\u043e\u0440\u043e\u043d\u043a\u0430" : (b == Blocks.DROPPER ? "\u0434\u0440\u043e\u043f\u043f\u0435\u0440" : (b == Blocks.DISPENSER ? "\u0440\u0430\u0437\u0434\u0430\u0442\u0447\u0438\u043a" : "\u043a\u0440\u0430\u0444\u0442\u0435\u0440"));
            this.markSign(lab, pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_BREWING) && b == Blocks.BREWING_STAND) {
            this.markSign("\u0437\u0435\u043b\u044c\u0435\u0432\u0430\u0440\u043a\u0430", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_ENCHANT) && b == Blocks.ENCHANTING_TABLE) {
            this.markSign("\u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u0435", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_BOOKSHELF) && (b == Blocks.BOOKSHELF || b == Blocks.CHISELED_BOOKSHELF)) {
            this.markSign("\u043f\u043e\u043b\u043a\u0430", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_FURNACE) && (b == Blocks.FURNACE || b == Blocks.BLAST_FURNACE || b == Blocks.SMOKER)) {
            String lab = b == Blocks.BLAST_FURNACE ? "\u043f\u043b\u0430\u0432\u0438\u043b\u044c\u043d\u044f" : (b == Blocks.SMOKER ? "\u043a\u043e\u043f\u0442\u0438\u043b\u044c\u043d\u044f" : "\u043f\u0435\u0447\u044c");
            this.markSign(lab, pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_CRAFT) && b == Blocks.CRAFTING_TABLE) {
            this.markSign("\u0432\u0435\u0440\u0441\u0442\u0430\u043a", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_ANVIL) && (b == Blocks.ANVIL || b == Blocks.CHIPPED_ANVIL || b == Blocks.DAMAGED_ANVIL)) {
            this.markSign("\u043d\u0430\u043a\u043e\u0432\u0430\u043b\u044c\u043d\u044f", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_UTILITY) && (b == Blocks.GRINDSTONE || b == Blocks.SMITHING_TABLE || b == Blocks.STONECUTTER || b == Blocks.LOOM || b == Blocks.CARTOGRAPHY_TABLE || b == Blocks.FLETCHING_TABLE || b == Blocks.COMPOSTER || b == Blocks.CAULDRON || b == Blocks.WATER_CAULDRON || b == Blocks.LAVA_CAULDRON || b == Blocks.POWDER_SNOW_CAULDRON || b == Blocks.BELL)) {
            String lab = b == Blocks.GRINDSTONE ? "\u0442\u043e\u0447\u0438\u043b\u043e" : (b == Blocks.SMITHING_TABLE ? "\u043a\u0443\u0437\u043d\u044f" : (b == Blocks.STONECUTTER ? "\u043a\u0430\u043c\u043d\u0435\u0440\u0435\u0437" : (b == Blocks.LOOM ? "\u0442\u043a\u0430\u0446\u043a\u0438\u0439" : (b == Blocks.CARTOGRAPHY_TABLE ? "\u043a\u0430\u0440\u0442\u043e\u0433\u0440\u0430\u0444" : (b == Blocks.FLETCHING_TABLE ? "\u043b\u0443\u0447\u043d\u0438\u043a" : (b == Blocks.BELL ? "\u043a\u043e\u043b\u043e\u043a\u043e\u043b" : (b == Blocks.COMPOSTER ? "\u043a\u043e\u043c\u043f\u043e\u0441\u0442\u0435\u0440" : "\u043a\u043e\u0442\u0451\u043b")))))));
            this.markSign(lab, pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_LECTERN) && b == Blocks.LECTERN) {
            this.markSign("\u043a\u0430\u0444\u0435\u0434\u0440\u0430", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_BEACON) && b == Blocks.BEACON) {
            this.markSign("\u043c\u0430\u044f\u043a", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_SPAWNER) && (b == Blocks.SPAWNER || b == Blocks.TRIAL_SPAWNER)) {
            if (b == Blocks.TRIAL_SPAWNER && BaseFinder.isEmptyTrialSpawner(be)) {
                return;
            }
            this.markSign(b == Blocks.TRIAL_SPAWNER ? "trial" : "\u0441\u043f\u0430\u0432\u043d\u0435\u0440", pos);
            return;
        }
        if (this.signTypes.isSelected(SIGN_PORTAL) && b == Blocks.END_PORTAL_FRAME) {
            this.markSign("\u043f\u043e\u0440\u0442\u0430\u043b", pos);
        }
    }

    private static boolean isEmptyContainer(BlockEntity be) {
        if (!(be instanceof Inventory)) {
            return false;
        }
        Inventory container = (Inventory)be;
        return container.isEmpty();
    }

    private static boolean isEmptyTrialSpawner(BlockEntity be) {
        if (!(be instanceof TrialSpawnerBlockEntity)) {
            return false;
        }
        TrialSpawnerBlockEntity trial = (TrialSpawnerBlockEntity)be;
        TrialSpawnerState state = trial.getSpawnerState();
        return state == TrialSpawnerState.COOLDOWN || state == TrialSpawnerState.EJECTING_REWARD;
    }

    private void markSign(String kindLabel, BlockPos pos) {
        long ckey = (long)(pos.getX() >> 4) << 32 ^ (long)(pos.getZ() >> 4) ^ (long)kindLabel.hashCode() << 16;
        if (!this.signedChunks.add(ckey)) {
            return;
        }
        String name = this.nextWayName(kindLabel);
        if (this.addWayUnique(name, pos, kindLabel)) {
            this.lastSignWayMs = System.currentTimeMillis();
            BaseFinder.msg("\u00a7d" + name + " \u00a77@ \u00a7f" + pos.getX() + " " + pos.getY() + " " + pos.getZ() + " \u00a78\u2192 dig \u0434\u0430\u043b\u044c\u0448\u0435");
        }
    }

    private String nextWayName(String base) {
        String key;
        String string = key = base == null ? "\u043c\u0435\u0442\u043a\u0430" : base.trim();
        if (key.isEmpty()) {
            key = "\u043c\u0435\u0442\u043a\u0430";
        }
        int n = this.wayNameCounters.getOrDefault(key, 0);
        this.wayNameCounters.put(key, n + 1);
        return n == 0 ? key : key + n;
    }

    private boolean addWayUnique(String name, BlockPos pos, String kind) {
        String cellKey;
        WayRepository repo = WayRepository.getInstance();
        String server = repo.getCurrentServer();
        if (server == null || server.isBlank()) {
            server = "local";
        }
        if (!this.claimedWayKeys.add(cellKey = server + "|" + pos.getX() / Math.max(1, ((Double)this.wayMinDist.getValue()).intValue()) + "|" + pos.getZ() / Math.max(1, ((Double)this.wayMinDist.getValue()).intValue()) + "|" + kind)) {
            return false;
        }
        double minD = (Double)this.wayMinDist.getValue();
        double minD2 = minD * minD;
        for (Way way : repo.getWaysForServer(server)) {
            if (!(way.pos().getSquaredDistance((Vec3i)pos) < minD2)) continue;
            return false;
        }
        String finalName = name;
        int guard = 0;
        while (repo.hasWay(finalName, server) && guard++ < 200) {
            finalName = this.nextWayName(kind);
        }
        if (repo.hasWay(finalName, server)) {
            return false;
        }
        try {
            repo.addWayAndSave(finalName, pos.toImmutable(), server);
            return true;
        }
        catch (Throwable t) {
            return false;
        }
    }

    private static String safeName(String s, String fallback) {
        if (s == null || s.isBlank()) {
            return fallback;
        }
        return s.trim().replaceAll("[^\\w\\-\u0430-\u044f\u0410-\u042f\u0451\u0401]+", "_");
    }

    private static String stripFormatting(String s) {
        if (s == null) {
            return "";
        }
        return s.replaceAll("\u00a7.", "").replaceAll("\\u00a7.", "");
    }

    private static void msg(String text) {
        ChatMessage.brandmessage(text);
    }
}

