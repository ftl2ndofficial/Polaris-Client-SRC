package polaris.api.module.impl.misc;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BooleanSupplier;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import polaris.api.drag.impl.DynamicIsland;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.RotationUpdateEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.mixin.accessor.ItemCooldownInstanceAccessor;
import polaris.mixin.accessor.ItemCooldownsAccessor;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;
import polaris.utils.inventory.lookup.InventoryUtils;
import polaris.utils.inventory.movement.MovementController;
import polaris.utils.inventory.script.Script;
import polaris.utils.math.MathUtils;
import polaris.utils.network.Network;
import polaris.utils.render.Render3D;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.repository.friend.FriendUtils;

public final class ServerHelper
extends Module {
    private static final long PRE_USE_STOP_DELAY_MS = 0L;
    private static final int FRIEND_COLOR = ColorUtil.rgba(85, 255, 85, 255);
    private static final int FRIEND_FILL_COLOR = ColorUtil.rgba(85, 255, 85, 55);
    private final ModeSetting mode = this.register(new ModeSetting("\u0422\u0438\u043f \u0441\u0435\u0440\u0432\u0435\u0440\u0430", "\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u0432\u044b\u0431\u0440\u0430\u0442\u044c \u0442\u0438\u043f \u0441\u0435\u0440\u0432\u0435\u0440\u0430.", "FunTime", "ReallyWorld", "HolyWorld", "FunTime"));
    private final ModeSetting swapMode = this.register(new ModeSetting("\u0420\u0435\u0436\u0438\u043c \u0441\u0432\u0430\u043f\u0430", "\u0421\u043f\u043e\u0441\u043e\u0431 \u0441\u0432\u0430\u043f\u0430 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u0432.", "Legit", "Instant", "Legit"));
    private final BooleanSetting autoLootSetting = this.register(new BooleanSetting("\u0410\u0432\u0442\u043e \u043b\u0443\u0442", "\u041a\u0440\u0430\u0436\u0430 \u043b\u0443\u0442\u0430 \u0441 \u0431\u043e\u0442\u043e\u0432 \u043d\u0430 \u0438\u0432\u0435\u043d\u0442\u0435.", true));
    private final BooleanSetting autoShulkerSetting = this.register(new BooleanSetting("\u0410\u0432\u0442\u043e \u0448\u0430\u043b\u043a\u0435\u0440", "\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u043a\u043b\u0430\u0434\u0435\u0442 \u043b\u0443\u0442 \u0432 \u0448\u0430\u043b\u043a\u0435\u0440.", true));
    private final BooleanSetting autoRepairSetting = this.register(new BooleanSetting("\u0410\u0432\u0442\u043e \u0440\u0435\u043c\u043e\u043d\u0442", "\u0410\u0432\u0442\u043e \u0440\u0435\u043c\u043e\u043d\u0442\u0438\u0440\u0443\u0435\u0442 \u0431\u0440\u043e\u043d\u044e \u043f\u0443\u0437\u044b\u0440\u0435\u043c \u043e\u043f\u044b\u0442\u0430.", true));
    private final BooleanSetting consumablesSetting = this.register(new BooleanSetting("\u0422\u0430\u0439\u043c\u0435\u0440 \u0440\u0430\u0441\u0445\u043e\u0434\u043d\u0438\u043a\u043e\u0432", "\u0422\u0430\u0439\u043c\u0435\u0440\u044b \u0442\u0440\u0430\u043f\u043e\u043a / \u0441\u0442\u0430\u043d\u0430 / \u0432\u0437\u0440\u044b\u0432\u043d\u044b\u0445 \u0448\u0442\u0443\u043a \u0432 \u043c\u0438\u0440\u0435.", true));
    private final BooleanSetting showRadiusOnHold = this.register(new BooleanSetting("\u0420\u0430\u0434\u0438\u0443\u0441 \u0432 \u0440\u0443\u043a\u0435", "\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u0440\u0430\u0434\u0438\u0443\u0441/\u043a\u0443\u0431 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430, \u0435\u0441\u043b\u0438 \u043e\u043d \u0432 \u0440\u0443\u043a\u0435 (\u043d\u0435 \u043f\u043e \u0431\u0438\u043d\u0434\u0443).", true));
    private final BindSetting funtimeAhSearchBind = this.register(new BindSetting("\u041f\u043e\u0438\u0441\u043a \u043d\u0430 \u0430\u0443\u043a\u0446\u0438\u043e\u043d\u0435", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0434\u043b\u044f /ah search \u043f\u043e \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0443 \u0432 \u0440\u0443\u043a\u0435.", KeyBind.NONE));
    private final BooleanSetting autoPointSetting = this.register(new BooleanSetting("\u0410\u0432\u0442\u043e \u043f\u043e\u0438\u043d\u0442", "\u041e\u0442\u043e\u0431\u0440\u0430\u0436\u0430\u0435\u0442 \u0438\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044e \u043e\u0431 \u0438\u0432\u0435\u043d\u0442\u0435.", true));
    private final ColorSetting boxFillColor = this.register(new ColorSetting("\u0426\u0432\u0435\u0442 \u0437\u0430\u043b\u0438\u0432\u043a\u0438", "\u0426\u0432\u0435\u0442 \u0437\u0430\u043b\u0438\u0432\u043a\u0438 \u0431\u043e\u043a\u0441\u0430.", new Color(130, 32, 16, 40)));
    private final ColorSetting boxLineColor = this.register(new ColorSetting("\u0426\u0432\u0435\u0442 \u043b\u0438\u043d\u0438\u0439", "\u0426\u0432\u0435\u0442 \u043b\u0438\u043d\u0438\u0439 \u0431\u043e\u043a\u0441\u0430.", new Color(130, 32, 16, 255)));
    private final List<KeyBindingEntry> keyBindings = new ArrayList<KeyBindingEntry>();
    private final Map<String, ItemInfo> itemConfig = new HashMap<String, ItemInfo>();
    private final Map<String, Boolean> lastKeyStates = new HashMap<String, Boolean>();
    private final ArrayDeque<String> itemQueue = new ArrayDeque();
    private final Map<Item, Integer> pendingLootItems = new HashMap<Item, Integer>();
    private static final int TRAP_MIN_UPDATES = 50;
    private static final int TRAP_MAX_UPDATES = 600;
    private final List<Structure> structures = new CopyOnWriteArrayList<Structure>();
    private final List<ServerEventData> serverEvents = new ArrayList<ServerEventData>();
    private final StopWatch itemTimer = new StopWatch();
    private final StopWatch ahSearchTimer = new StopWatch();
    private final StopWatch itemsWatch = new StopWatch();
    private final StopWatch shulkerWatch = new StopWatch();
    private final StopWatch repairWatch = new StopWatch();
    private final Script script = new Script();
    private final Script shulkerScript = new Script();
    private final MovementController movement = new MovementController();
    private ActionState actionState = ActionState.IDLE;
    private int originalSlot = -1;
    private int originalSourceSlot = -1;
    private Slot pendingInventorySlot;
    private int pendingHotbarSlot = -1;
    private long actionTimer;
    private long stopMovementUntil;
    private boolean keysOverridden;
    private boolean wasForwardPressed;
    private boolean wasBackPressed;
    private boolean wasLeftPressed;
    private boolean wasRightPressed;
    private boolean wasJumpPressed;
    private boolean ahSearchBindWasPressed;
    private UUID entityUUID;

    public ServerHelper() {
        super("Server Helper", "\u041f\u043e\u043c\u043e\u0449\u043d\u0438\u043a \u0434\u043b\u044f \u0441\u0435\u0440\u0432\u0435\u0440\u043e\u0432.", ModuleCategory.MISC);
        this.autoLootSetting.visibleWhen(() -> this.mode.is("HolyWorld"));
        this.autoShulkerSetting.visibleWhen(() -> this.mode.is("HolyWorld"));
        this.autoRepairSetting.visibleWhen(() -> this.mode.is("HolyWorld"));
        this.consumablesSetting.visibleWhen(() -> this.mode.is("FunTime") || this.mode.is("HolyWorld"));
        this.showRadiusOnHold.visibleWhen(() -> this.mode.is("FunTime") || this.mode.is("HolyWorld") || this.mode.is("ReallyWorld"));
        this.funtimeAhSearchBind.visibleWhen(() -> this.mode.is("FunTime"));
        this.autoPointSetting.visibleWhen(() -> this.mode.is("FunTime"));
        this.boxFillColor.visibleWhen(() -> this.mode.is("FunTime") || this.mode.is("HolyWorld"));
        this.boxLineColor.visibleWhen(() -> this.mode.is("FunTime") || this.mode.is("HolyWorld"));
        this.addBind("antiflight", Items.FIREWORK_STAR, "\u0410\u043d\u0442\u0438 \u043f\u043e\u043b\u0435\u0442", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0430\u043d\u0442\u0438 \u043f\u043e\u043b\u0435\u0442\u0430.", () -> this.mode.is("ReallyWorld"), 0.0f);
        this.addBind("expscroll", Items.FLOWER_BANNER_PATTERN, "\u0421\u0432\u0438\u0442\u043e\u043a \u043e\u043f\u044b\u0442\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0441\u0432\u0438\u0442\u043a\u0430 \u043e\u043f\u044b\u0442\u0430.", () -> this.mode.is("ReallyWorld"), 0.0f);
        this.addBind("dtrap", Items.PRISMARINE_SHARD, "\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0432\u0437\u0440\u044b\u0432\u043d\u043e\u0439 \u0442\u0440\u0430\u043f\u043a\u0438.", () -> this.mode.is("HolyWorld"), 5.0f);
        this.addBind("trap_holy", Items.POPPED_CHORUS_FRUIT, "\u041e\u0431\u044b\u0447\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u043e\u0431\u044b\u0447\u043d\u043e\u0439 \u0442\u0440\u0430\u043f\u043a\u0438.", () -> this.mode.is("HolyWorld"), 0.0f);
        this.addBind("stan", Items.NETHER_STAR, "\u0421\u0442\u0430\u043d", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0441\u0442\u0430\u043d\u0430.", () -> this.mode.is("HolyWorld"), 30.0f);
        this.addBind("ditem", Items.FIRE_CHARGE, "\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0448\u0442\u0443\u0447\u043a\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0432\u0437\u0440\u044b\u0432\u043d\u043e\u0439 \u0448\u0442\u0443\u0447\u043a\u0438.", () -> this.mode.is("HolyWorld"), 5.0f);
        this.addBind("snow", Items.SNOWBALL, "\u0421\u043d\u0435\u0436\u043e\u043a \u0437\u0430\u043c\u043e\u0440\u043e\u0437\u043a\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0441\u043d\u0435\u0436\u043a\u0430.", () -> this.mode.is("HolyWorld") || this.mode.is("FunTime"), 7.0f);
        this.addBind("bojaura", Items.PHANTOM_MEMBRANE, "\u0411\u043e\u0436\u044c\u044f \u0430\u0443\u0440\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0431\u043e\u0436\u044c\u0435\u0439 \u0430\u0443\u0440\u044b.", () -> this.mode.is("FunTime"), 2.0f);
        this.addBind("trap", Items.NETHERITE_SCRAP, "\u0422\u0440\u0430\u043f\u043a\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0442\u0440\u0430\u043f\u043a\u0438.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("plast", Items.DRIED_KELP, "\u041f\u043b\u0430\u0441\u0442", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u043f\u043b\u0430\u0441\u0442\u0430.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("sugar", Items.SUGAR, "\u042f\u0432\u043d\u0430\u044f \u043f\u044b\u043b\u044c", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u044f\u0432\u043d\u043e\u0439 \u043f\u044b\u043b\u0438.", () -> this.mode.is("FunTime"), 10.0f);
        this.addBind("fireSwirl", Items.FIRE_CHARGE, "\u041e\u0433\u043d\u0435\u043d\u043d\u044b\u0439 \u0441\u043c\u0435\u0440\u0447", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u043e\u0433\u043d\u0435\u043d\u043d\u043e\u0433\u043e \u0441\u043c\u0435\u0440\u0447\u0430.", () -> this.mode.is("FunTime"), 10.0f);
        this.addBind("disorientation", Items.ENDER_EYE, "\u0414\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u044f", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0434\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u0438.", () -> this.mode.is("FunTime"), 10.0f);
        this.addBind("windcharge", Items.WIND_CHARGE, "\u0417\u0430\u0440\u044f\u0434 \u0432\u0435\u0442\u0440\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0437\u0430\u0440\u044f\u0434\u0430 \u0432\u0435\u0442\u0440\u0430.", () -> this.mode.is("FunTime"), 10.0f);
        this.addBind("tikva", Items.JACK_O_LANTERN, "\u0421\u0432\u0435\u0442\u0438\u043b\u044c\u043d\u0438\u043a \u0414\u0436\u0435\u043a\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0441\u0432\u0435\u0442\u0438\u043b\u044c\u043d\u0438\u043a\u0430 \u0414\u0436\u0435\u043a\u0430.", () -> this.mode.is("HolyWorld"), 0.0f);
        this.addBind("exp", Items.EXPERIENCE_BOTTLE, "\u041f\u0443\u0437\u044b\u0440\u044c \u043e\u043f\u044b\u0442\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u043f\u0443\u0437\u044b\u0440\u044f \u043e\u043f\u044b\u0442\u0430.", () -> this.mode.is("HolyWorld"), 0.0f);
        this.addBind("shulker1", Items.PINK_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 1 \u0443\u0440\u043e\u0432\u043d\u044f", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0440\u044e\u043a\u0437\u0430\u043a\u0430 1 \u0443\u0440\u043e\u0432\u043d\u044f.", () -> this.mode.is("HolyWorld"), 0.0f);
        this.addBind("shulker2", Items.BLUE_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 2 \u0443\u0440\u043e\u0432\u043d\u044f", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0440\u044e\u043a\u0437\u0430\u043a\u0430 2 \u0443\u0440\u043e\u0432\u043d\u044f.", () -> this.mode.is("HolyWorld"), 0.0f);
        this.addBind("shulker3", Items.RED_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 3 \u0443\u0440\u043e\u0432\u043d\u044f", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0440\u044e\u043a\u0437\u0430\u043a\u0430 3 \u0443\u0440\u043e\u0432\u043d\u044f.", () -> this.mode.is("HolyWorld"), 0.0f);
        this.addBind("shulker4", Items.PINK_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 4 \u0443\u0440\u043e\u0432\u043d\u044f", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0440\u044e\u043a\u0437\u0430\u043a\u0430 4 \u0443\u0440\u043e\u0432\u043d\u044f.", () -> this.mode.is("HolyWorld"), 0.0f);
        this.addBind("hlopushka", Items.SPLASH_POTION, "\u0425\u043b\u043e\u043f\u0443\u0448\u043a\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0445\u043b\u043e\u043f\u0443\u0448\u043a\u0438.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("holywater", Items.SPLASH_POTION, "\u0421\u0432\u044f\u0442\u0430\u044f \u0432\u043e\u0434\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0441\u0432\u044f\u0442\u043e\u0439 \u0432\u043e\u0434\u044b.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("gnev", Items.SPLASH_POTION, "\u0417\u0435\u043b\u044c\u0435 \u0413\u043d\u0435\u0432\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0437\u0435\u043b\u044c\u044f \u0433\u043d\u0435\u0432\u0430.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("paladin", Items.SPLASH_POTION, "\u0417\u0435\u043b\u044c\u0435 \u041f\u0430\u043b\u043b\u0430\u0434\u0438\u043d\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0437\u0435\u043b\u044c\u044f \u043f\u0430\u043b\u043b\u0430\u0434\u0438\u043d\u0430.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("assassin", Items.SPLASH_POTION, "\u0417\u0435\u043b\u044c\u0435 \u0410\u0441\u0441\u0430\u0441\u0438\u043d\u0430", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0437\u0435\u043b\u044c\u044f \u0430\u0441\u0441\u0430\u0441\u0438\u043d\u0430.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("radiation", Items.SPLASH_POTION, "\u0417\u0435\u043b\u044c\u0435 \u0420\u0430\u0434\u0438\u0430\u0446\u0438\u0438", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0437\u0435\u043b\u044c\u044f \u0440\u0430\u0434\u0438\u0430\u0446\u0438\u0438.", () -> this.mode.is("FunTime"), 0.0f);
        this.addBind("snotvornoe", Items.SPLASH_POTION, "\u0421\u043d\u043e\u0442\u0432\u043e\u0440\u043d\u043e\u0435", "\u041a\u043b\u0430\u0432\u0438\u0448\u0430 \u0441\u043d\u043e\u0442\u0432\u043e\u0440\u043d\u043e\u0433\u043e.", () -> this.mode.is("FunTime"), 0.0f);
        this.addLoreItem("sugar", Items.SUGAR, "\u042f\u0432\u043d\u0430\u044f \u043f\u044b\u043b\u044c", "\u044f\u0432\u043d\u0430\u044f \u043f\u044b\u043b\u044c", List.of("\u0441\u0432\u0435\u0442\u043e\u0432\u0430\u044f \u0432\u0441\u043f\u044b\u0448\u043a\u0430", "\u0440\u0430\u0434\u0438\u0443\u0441: 10 \u0431\u043b\u043e\u043a\u043e\u0432", "\u0441\u0432\u0435\u0447\u0435\u043d\u0438\u0435", "\u0441\u043b\u0435\u043f\u043e\u0442\u0430"));
        this.addLoreItem("disorientation", Items.ENDER_EYE, "\u0414\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u044f", "\u0434\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u044f", List.of("\u0447\u0435\u043c \u0431\u043b\u0438\u0436\u0435 \u0446\u0435\u043b\u044c, \u0442\u0435\u043c \u0434\u043e\u043b\u044c\u0448\u0435 \u0434\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u044d\u0444\u0444\u0435\u043a\u0442\u043e\u0432"));
        this.addLoreItem("trap", Items.NETHERITE_SCRAP, "\u0422\u0440\u0430\u043f\u043a\u0430", "\u0442\u0440\u0430\u043f\u043a\u0430", List.of("\u043d\u0435\u0440\u0443\u0448\u0438\u043c\u0430\u044f \u043a\u043b\u0435\u0442\u043a\u0430", "\u0434\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c: 15 \u0441\u0435\u043a\u0443\u043d\u0434"));
        this.addLoreItem("plast", Items.DRIED_KELP, "\u041f\u043b\u0430\u0441\u0442", "\u043f\u043b\u0430\u0441\u0442", List.of("\u043d\u0435\u0440\u0443\u0448\u0438\u043c\u0430\u044f \u0441\u0442\u0435\u043d\u0430", "\u0432\u0435\u0440\u0442\u0438\u043a\u0430\u043b\u044c\u043d\u044b\u0439:", "\u0433\u043e\u0440\u0438\u0437\u043e\u043d\u0442\u0430\u043b\u044c\u043d\u044b\u0439:"));
        this.addLoreItem("fireSwirl", Items.FIRE_CHARGE, "\u041e\u0433\u043d\u0435\u043d\u043d\u044b\u0439 \u0441\u043c\u0435\u0440\u0447", "\u043e\u0433\u043d\u0435\u043d\u043d\u044b\u0439 \u0441\u043c\u0435\u0440\u0447", List.of("\u043e\u0433\u043d\u0435\u043d\u043d\u0430\u044f \u0432\u043e\u043b\u043d\u0430", "\u0440\u0430\u0434\u0438\u0443\u0441: 10 \u0431\u043b\u043e\u043a\u043e\u0432", "\u043f\u043e\u0434\u0436\u043e\u0433"));
        this.addSimpleItem("windcharge", Items.WIND_CHARGE, "\u0417\u0430\u0440\u044f\u0434 \u0432\u0435\u0442\u0440\u0430", "\u0437\u0430\u0440\u044f\u0434 \u0432\u0435\u0442\u0440\u0430");
        this.addLoreItem("snow", Items.SNOWBALL, "\u0421\u043d\u0435\u0436\u043e\u043a \u0437\u0430\u043c\u043e\u0440\u043e\u0437\u043a\u0430", "\u0441\u043d\u0435\u0436\u043e\u043a \u0437\u0430\u043c\u043e\u0440\u043e\u0437\u043a\u0430", List.of("\u043b\u0435\u0434\u044f\u043d\u0430\u044f \u0441\u0444\u0435\u0440\u0430", "\u0440\u0430\u0434\u0438\u0443\u0441: 7 \u0431\u043b\u043e\u043a\u043e\u0432", "\u0437\u0430\u043c\u043e\u0440\u043e\u0437\u043a\u0430", "\u0441\u043b\u0430\u0431\u043e\u0441\u0442\u044c"));
        this.addLoreItem("bojaura", Items.PHANTOM_MEMBRANE, "\u0411\u043e\u0436\u044c\u044f \u0430\u0443\u0440\u0430", "\u0431\u043e\u0436\u044c\u044f \u0430\u0443\u0440\u0430", List.of("\u0431\u043e\u0436\u0435\u0441\u0442\u0432\u0435\u043d\u043d\u0430\u044f \u0430\u0443\u0440\u0430", "\u0440\u0430\u0434\u0438\u0443\u0441: 2 \u0431\u043b\u043e\u043a\u0430", "\u0441\u043d\u044f\u0442\u0438\u0435 \u0432\u0441\u0435\u0445 \u044d\u0444\u0444\u0435\u043a\u0442\u043e\u0432", "\u043d\u0435\u0432\u0438\u0434\u0438\u043c\u043e\u0441\u0442\u044c"));
        this.addPotionItem("hlopushka", "\u0425\u043b\u043e\u043f\u0443\u0448\u043a\u0430", "\u0445\u043b\u043e\u043f\u0443\u0448\u043a\u0430", new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.SLOWNESS, 9), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.SPEED, 4), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.BLINDNESS, 9), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.GLOWING, 0));
        this.addPotionItem("holywater", "\u0421\u0432\u044f\u0442\u0430\u044f \u0432\u043e\u0434\u0430", "\u0441\u0432\u044f\u0442\u0430\u044f \u0432\u043e\u0434\u0430", new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.REGENERATION, 2), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.INVISIBILITY, 1), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.INSTANT_HEALTH, 1));
        this.addPotionItem("gnev", "\u0417\u0435\u043b\u044c\u0435 \u0413\u043d\u0435\u0432\u0430", "\u0437\u0435\u043b\u044c\u0435 \u0433\u043d\u0435\u0432\u0430", new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.STRENGTH, 4), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.SLOWNESS, 3));
        this.addPotionItem("paladin", "\u0417\u0435\u043b\u044c\u0435 \u041f\u0430\u043b\u043b\u0430\u0434\u0438\u043d\u0430", "\u0437\u0435\u043b\u044c\u0435 \u043f\u0430\u043b\u043b\u0430\u0434\u0438\u043d\u0430", new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.RESISTANCE, 0), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.FIRE_RESISTANCE, 0), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.INVISIBILITY, 0), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.HEALTH_BOOST, 2));
        this.addPotionItem("assassin", "\u0417\u0435\u043b\u044c\u0435 \u0410\u0441\u0441\u0430\u0441\u0438\u043d\u0430", "\u0437\u0435\u043b\u044c\u0435 \u0430\u0441\u0441\u0430\u0441\u0438\u043d\u0430", new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.STRENGTH, 3), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.SPEED, 2), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.HASTE, 0), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.INSTANT_DAMAGE, 1));
        this.addPotionItem("radiation", "\u0417\u0435\u043b\u044c\u0435 \u0420\u0430\u0434\u0438\u0430\u0446\u0438\u0438", "\u0437\u0435\u043b\u044c\u0435 \u0440\u0430\u0434\u0438\u0430\u0446\u0438\u0438", new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.POISON, 1), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.WITHER, 1), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.SLOWNESS, 2), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.HUNGER, 4), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.GLOWING, 0));
        this.addPotionItem("snotvornoe", "\u0421\u043d\u043e\u0442\u0432\u043e\u0440\u043d\u043e\u0435", "\u0441\u043d\u043e\u0442\u0432\u043e\u0440\u043d\u043e\u0435", new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.WEAKNESS, 1), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.MINING_FATIGUE, 1), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.WITHER, 2), new EffectRequirement((RegistryEntry<StatusEffect>)StatusEffects.BLINDNESS, 0));
        this.addSimpleItem("antiflight", Items.FIREWORK_STAR, "\u0410\u043d\u0442\u0438 \u043f\u043e\u043b\u0435\u0442", "\u0430\u043d\u0442\u0438 \u043f\u043e\u043b\u0435\u0442");
        this.addSimpleItem("expscroll", Items.FLOWER_BANNER_PATTERN, "\u0421\u0432\u0438\u0442\u043e\u043a \u043e\u043f\u044b\u0442\u0430", "\u0441\u0432\u0438\u0442\u043e\u043a \u043e\u043f\u044b\u0442\u0430");
        this.addSimpleItem("dtrap", Items.PRISMARINE_SHARD, "\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430", "\u0432\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430");
        this.addSimpleItem("trap_holy", Items.POPPED_CHORUS_FRUIT, "\u041e\u0431\u044b\u0447\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430", "\u0442\u0440\u0430\u043f\u043a\u0430");
        this.addSimpleItem("stan", Items.NETHER_STAR, "\u0421\u0442\u0430\u043d", "\u0441\u0442\u0430\u043d");
        this.addSimpleItem("ditem", Items.FIRE_CHARGE, "\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0448\u0442\u0443\u0447\u043a\u0430", "\u0432\u0437\u0440\u044b\u0432\u043d\u0430\u044f");
        this.addSimpleItem("tikva", Items.JACK_O_LANTERN, "\u0421\u0432\u0435\u0442\u0438\u043b\u044c\u043d\u0438\u043a \u0414\u0436\u0435\u043a\u0430", "\u0441\u0432\u0435\u0442\u0438\u043b\u044c\u043d\u0438\u043a \u0434\u0436\u0435\u043a\u0430");
        this.addSimpleItem("exp", Items.EXPERIENCE_BOTTLE, "\u041f\u0443\u0437\u044b\u0440\u044c \u043e\u043f\u044b\u0442\u0430", "\u043f\u0443\u0437\u044b\u0440\u044c \u043e\u043f\u044b\u0442\u0430");
        this.addSimpleItem("shulker1", Items.PINK_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 1 \u0443\u0440\u043e\u0432\u043d\u044f", "\u0440\u044e\u043a\u0437\u0430\u043a (i \u0443\u0440\u043e\u0432\u0435\u043d\u044c)");
        this.addSimpleItem("shulker2", Items.BLUE_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 2 \u0443\u0440\u043e\u0432\u043d\u044f", "\u0440\u044e\u043a\u0437\u0430\u043a (ii \u0443\u0440\u043e\u0432\u0435\u043d\u044c)");
        this.addSimpleItem("shulker3", Items.RED_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 3 \u0443\u0440\u043e\u0432\u043d\u044f", "\u0440\u044e\u043a\u0437\u0430\u043a (iii \u0443\u0440\u043e\u0432\u0435\u043d\u044c)");
        this.addSimpleItem("shulker4", Items.PINK_SHULKER_BOX, "\u0420\u044e\u043a\u0437\u0430\u043a 4 \u0443\u0440\u043e\u0432\u043d\u044f", "\u0440\u044e\u043a\u0437\u0430\u043a (iv \u0443\u0440\u043e\u0432\u0435\u043d\u044c)");
    }

    public List<HudBind> getHudBinds(float tickDelta) {
        if (ServerHelper.mc.player == null || ServerHelper.mc.world == null) {
            return List.of();
        }
        ArrayList<HudBind> binds = new ArrayList<HudBind>();
        for (KeyBindingEntry bind : this.keyBindings) {
            if (!bind.setting.isVisible() || !((KeyBind)bind.setting.getValue()).isBound()) continue;
            ItemInfo info = this.itemConfig.get(bind.key);
            Slot slot = this.findSlotByBinding(bind);
            ItemStack stack = slot == null ? bind.item.getDefaultStack() : slot.getStack().copy();
            int count = this.countMatchingBinding(bind, info);
            float cooldown = stack.isEmpty() || !ServerHelper.mc.player.getItemCooldownManager().isCoolingDown(stack) ? 0.0f : ServerHelper.mc.player.getItemCooldownManager().getCooldownProgress(stack, tickDelta);
            String displayName = info == null ? stack.getName().getString() : info.displayName;
            binds.add(new HudBind(bind.key, bind.item, bind.setting, stack, count, cooldown, displayName));
        }
        return binds;
    }

    public List<HudEvent> getHudEvents() {
        if (ServerHelper.mc.player == null || ServerHelper.mc.world == null) {
            return List.of();
        }
        ArrayList<HudEvent> events = new ArrayList<HudEvent>();
        for (ServerEventData event : this.serverEvents) {
            if (event.anarchy != Network.getAnarchyMode() || !this.matchesWorld(event.world)) continue;
            double open = (event.timeOpen - (double)System.currentTimeMillis()) / 1000.0;
            double end = (event.timeEnd - (double)System.currentTimeMillis()) / 1000.0;
            Object timer = open > 0.0 ? "Start " + this.formatSeconds(open) : (end > 0.0 ? "End " + this.formatSeconds(end) : "Done");
            double distance = Math.sqrt(ServerHelper.mc.player.squaredDistanceTo(event.vec.x, event.vec.y, event.vec.z));
            events.add(new HudEvent(event.name, event.lvl, event.owner, (String)timer, distance));
        }
        return events;
    }

    @Override
    protected void onEnable() {
        this.resetState();
    }

    @Override
    protected void onDisable() {
        if (this.keysOverridden) {
            ServerHelper.mc.options.forwardKey.setPressed(false);
            ServerHelper.mc.options.backKey.setPressed(false);
            ServerHelper.mc.options.leftKey.setPressed(false);
            ServerHelper.mc.options.rightKey.setPressed(false);
            ServerHelper.mc.options.jumpKey.setPressed(false);
        }
        this.resetState();
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        Object path2;
        HashMap blocks;
        Entity entity;
        ItemPickupAnimationS2CPacket packet;
        if (!event.isReceive() || ServerHelper.mc.player == null || ServerHelper.mc.world == null) {
            return;
        }
        Packet<?> packet2 = event.getPacket();
        if (packet2 instanceof ItemPickupAnimationS2CPacket) {
            ItemEntity itemEntity;
            ItemStack stack;
            packet = (ItemPickupAnimationS2CPacket)packet2;
            if (this.autoShulkerSetting.isVisible() && ((Boolean)this.autoShulkerSetting.getValue()).booleanValue() && packet.getCollectorEntityId() == ServerHelper.mc.player.getId() && (entity = ServerHelper.mc.world.getEntityById(packet.getEntityId())) instanceof ItemEntity && (stack = (itemEntity = (ItemEntity)entity).getStack()).get(DataComponentTypes.CONTAINER) == null) {
                this.pendingLootItems.merge(stack.getItem(), Math.max(1, stack.getCount()), Integer::sum);
                this.shulkerWatch.reset();
            }
        }
        if ((entity = event.getPacket()) instanceof ChunkDeltaUpdateS2CPacket) {
            packet = (ChunkDeltaUpdateS2CPacket)entity;
            if (this.consumablesSetting.isVisible() && ((Boolean)this.consumablesSetting.getValue()).booleanValue()) {
                blocks = new HashMap();
                packet.visitUpdates((pos, state) -> blocks.put(pos.toImmutable(), state));
                int updates = blocks.size();
                if (updates >= 50 && updates <= 600) {
                    packet.visitUpdates((pos, state) -> {
                        Vec3d vec = Vec3d.ofCenter((Vec3i)pos);
                        if (this.isTrap(blocks, pos.up(2))) {
                            this.addStructure(Items.NETHERITE_SCRAP, vec, System.currentTimeMillis() + 15000L);
                        } else if (this.isBigTrap(blocks, pos.up(3))) {
                            this.addStructure(Items.NETHERITE_SCRAP, vec, System.currentTimeMillis() + 30000L);
                        }
                    });
                }
            }
        }
        if (this.consumablesSetting.isVisible() && ((Boolean)this.consumablesSetting.getValue()).booleanValue() && this.mode.is("HolyWorld") && (blocks = event.getPacket()) instanceof PlaySoundS2CPacket) {
            PlaySoundS2CPacket soundPacket = (PlaySoundS2CPacket)blocks;
            try {
                path2 = ((SoundEvent)soundPacket.getSound().comp_349()).comp_3319().getPath();
                if ("block.beacon.deactivate".equals(path2) || soundPacket.getSound().comp_349() == SoundEvents.BLOCK_BEACON_DEACTIVATE) {
                    this.addStructure(Items.NETHER_STAR, new Vec3d(soundPacket.getX(), soundPacket.getY(), soundPacket.getZ()), System.currentTimeMillis() + 15000L);
                }
            }
            catch (Throwable path2) {
                // empty catch block
            }
        }
        if (this.consumablesSetting.isVisible() && ((Boolean)this.consumablesSetting.getValue()).booleanValue() && this.mode.is("HolyWorld") && (path2 = event.getPacket()) instanceof ParticleS2CPacket) {
            ParticleS2CPacket particles = (ParticleS2CPacket)path2;
            try {
                ParticleType type = particles.getParameters().getType();
                if (type == ParticleTypes.SOUL_FIRE_FLAME || type == ParticleTypes.FLAME || type == ParticleTypes.SMOKE) {
                    Vec3d pos2 = new Vec3d(Math.floor(particles.getX()) + 0.5, Math.floor(particles.getY()) + 0.5, Math.floor(particles.getZ()) + 0.5);
                    this.addStructure(Items.PRISMARINE_SHARD, pos2, System.currentTimeMillis() + 11000L);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if ((packet2 = event.getPacket()) instanceof GameMessageS2CPacket) {
            packet = (GameMessageS2CPacket)packet2;
            if (this.autoPointSetting.isVisible() && ((Boolean)this.autoPointSetting.getValue()).booleanValue()) {
                this.processServerPoint(packet.comp_763());
            }
            this.processExperienceCooldown(packet.comp_763().getString());
        }
        if ((packet2 = event.getPacket()) instanceof OpenScreenS2CPacket && (packet = (OpenScreenS2CPacket)packet2).getName().getString().contains("\u0420\u044e\u043a\u0437\u0430\u043a")) {
            this.shulkerWatch.reset();
        }
    }

    @SubscribeEvent
    private void onRotationUpdate(RotationUpdateEvent event) {
        if (!event.isPre() || ServerHelper.mc.player == null || ServerHelper.mc.world == null) {
            return;
        }
        if (ServerHelper.mc.currentScreen != null) {
            this.clearPressedBindState();
            return;
        }
        long now = System.currentTimeMillis();
        if (now < this.stopMovementUntil || this.keysOverridden && this.actionState != ActionState.IDLE) {
            this.blockMovement();
        }
        this.processKeyBindings();
        this.processFuntimeAhSearchCombo();
        if (this.actionState != ActionState.IDLE) {
            this.processItemAction();
        }
        this.processItemQueue();
        this.processServerAutomation();
    }

    @SubscribeEvent
    private void onWorldRender(WorldRenderEvent event) {
        if (ServerHelper.mc.player == null || ServerHelper.mc.world == null || mc.getWindow() == null || ServerHelper.mc.currentScreen != null) {
            return;
        }
        int lineColor = this.mode.is("FunTime") || this.mode.is("HolyWorld") ? this.boxLineColor.getValue().getRGB() : -8249328;
        int fillColor = this.mode.is("FunTime") || this.mode.is("HolyWorld") ? this.boxFillColor.getValue().getRGB() : 679616528;
        BlockPos playerPos = ServerHelper.mc.player.getBlockPos();
        Vec3d smooth = MathUtils.interpolate(new Vec3d(ServerHelper.mc.player.lastX, ServerHelper.mc.player.lastY, ServerHelper.mc.player.lastZ), ServerHelper.mc.player.getEntityPos()).subtract(Vec3d.of((Vec3i)playerPos));
        block23: for (KeyBindingEntry bind : this.keyBindings) {
            if (!bind.setting.isVisible() || !this.shouldPreviewRadius(bind)) continue;
            switch (bind.setting.getName()) {
                case "\u0422\u0440\u0430\u043f\u043a\u0430": 
                case "\u041e\u0431\u044b\u0447\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430": {
                    this.drawItemCube(playerPos, smooth, 1.99f, lineColor, fillColor);
                    continue block23;
                }
                case "\u0414\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u044f": 
                case "\u041e\u0433\u043d\u0435\u043d\u043d\u044b\u0439 \u0441\u043c\u0435\u0440\u0447": 
                case "\u042f\u0432\u043d\u0430\u044f \u043f\u044b\u043b\u044c": {
                    Render3D.drawRadiusCircle(MathUtils.interpolate((Entity)ServerHelper.mc.player), bind.distance, this.validDistance(bind.distance) ? FRIEND_COLOR : lineColor);
                    continue block23;
                }
                case "\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0448\u0442\u0443\u0447\u043a\u0430": {
                    Render3D.drawRadiusCircle(MathUtils.interpolate((Entity)ServerHelper.mc.player), 5.0f, this.validDistance(5.0f) ? FRIEND_COLOR : lineColor);
                    continue block23;
                }
                case "\u041f\u043b\u0430\u0441\u0442": {
                    Render3D.drawPlastShape(playerPos, smooth, lineColor, fillColor);
                    continue block23;
                }
                case "\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430": {
                    this.drawItemCube(playerPos, smooth, 3.99f, lineColor, fillColor);
                    continue block23;
                }
                case "\u0421\u0442\u0430\u043d": {
                    this.drawItemCube(playerPos, smooth, 15.01f, lineColor, fillColor);
                    continue block23;
                }
                case "\u0421\u043d\u0435\u0436\u043e\u043a \u0437\u0430\u043c\u043e\u0440\u043e\u0437\u043a\u0430": {
                    Render3D.drawRadiusCircle(MathUtils.interpolate((Entity)ServerHelper.mc.player), bind.distance > 0.0f ? bind.distance : 7.0f, this.validDistance(bind.distance > 0.0f ? bind.distance : 7.0f) ? FRIEND_COLOR : lineColor);
                    continue block23;
                }
                case "\u0411\u043e\u0436\u044c\u044f \u0430\u0443\u0440\u0430": {
                    Render3D.drawRadiusCircle(MathUtils.interpolate((Entity)ServerHelper.mc.player), 2.0f, this.validDistance(2.0f) ? FRIEND_COLOR : lineColor);
                    continue block23;
                }
            }
            if (!(bind.distance > 0.0f)) continue;
            Render3D.drawRadiusCircle(MathUtils.interpolate((Entity)ServerHelper.mc.player), bind.distance, this.validDistance(bind.distance) ? FRIEND_COLOR : lineColor);
        }
    }

    private boolean shouldPreviewRadius(KeyBindingEntry bind) {
        if (((Boolean)this.showRadiusOnHold.getValue()).booleanValue() && this.isHoldingForRadius(bind)) {
            return true;
        }
        long handle = mc.getWindow() != null ? mc.getWindow().getHandle() : 0L;
        return ((KeyBind)bind.setting.getValue()).isBound() && ((KeyBind)bind.setting.getValue()).isDown(handle) && this.findSlotByBinding(bind) != null;
    }

    private boolean isHoldingForRadius(KeyBindingEntry bind) {
        if (ServerHelper.mc.player == null) {
            return false;
        }
        ItemInfo info = this.itemConfig.get(bind.key);
        return this.isHeldPreviewStack(ServerHelper.mc.player.getMainHandStack(), bind, info) || this.isHeldPreviewStack(ServerHelper.mc.player.getOffHandStack(), bind, info);
    }

    private boolean isHeldPreviewStack(ItemStack stack, KeyBindingEntry bind, ItemInfo info) {
        Item expected;
        if (stack == null || stack.isEmpty() || bind == null) {
            return false;
        }
        if (this.matchesBindingStack(stack, bind, info)) {
            return true;
        }
        Item item2 = expected = info != null ? info.item : bind.item;
        if (stack.getItem() != expected) {
            return false;
        }
        return info == null || info.effectRequirements == null || info.effectRequirements.isEmpty();
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        Vec3d screen;
        if (ServerHelper.mc.player == null || ServerHelper.mc.world == null) {
            return;
        }
        if (event.getLayer() != DrawEvent.Layer.GAME) {
            return;
        }
        if (!this.consumablesSetting.isVisible() || !((Boolean)this.consumablesSetting.getValue()).booleanValue()) {
            // empty if block
        }
        DrawContext graphics = event.getGraphics();
        if (this.consumablesSetting.isVisible() && ((Boolean)this.consumablesSetting.getValue()).booleanValue()) {
            for (Structure structure : this.structures) {
                double remain;
                if (structure.anarchy != Network.getAnarchyMode() || !this.matchesWorld(structure.world) || (screen = this.projectWorldToScreen(structure.vec)) == null || (remain = (structure.time - (double)System.currentTimeMillis()) / 1000.0) <= 0.0) continue;
                double total = Math.max(1.0, (structure.time - structure.start) / 1000.0);
                this.drawItemTimer(graphics, structure.item, (float)screen.x, (float)screen.y, remain, remain / total);
            }
        }
        for (ServerEventData serverEvent : this.serverEvents) {
            if (serverEvent.anarchy != Network.getAnarchyMode() || !this.matchesWorld(serverEvent.world) || (screen = this.projectWorldToScreen(serverEvent.vec)) == null) continue;
            double open = (serverEvent.timeOpen - (double)System.currentTimeMillis()) / 1000.0;
            double end = (serverEvent.timeEnd - (double)System.currentTimeMillis()) / 1000.0;
            ArrayList<String> lines = new ArrayList<String>();
            lines.add(serverEvent.name + " [" + this.formatDecimal(ServerHelper.mc.player.squaredDistanceTo(serverEvent.vec.x, serverEvent.vec.y, serverEvent.vec.z) <= 0.0 ? 0.0 : Math.sqrt(ServerHelper.mc.player.squaredDistanceTo(serverEvent.vec.x, serverEvent.vec.y, serverEvent.vec.z))) + "m]");
            if (serverEvent.owner != null) {
                lines.add("\u041f\u0440\u0438\u0437\u0432\u0430\u043d: " + serverEvent.owner);
            }
            lines.add((String)(open > 0.0 ? "\u0414\u043e \u043d\u0430\u0447\u0430\u043b\u0430: " + this.formatSeconds(open) : (end > 0.0 ? "\u0414\u043e \u043a\u043e\u043d\u0446\u0430: " + this.formatSeconds(end) : "\u041a\u043e\u043d\u0435\u0446 \u0438\u0432\u0435\u043d\u0442\u0430")));
            if (serverEvent.lvl != null) {
                lines.add(serverEvent.lvl);
            }
            this.drawLines(graphics, lines, screen);
        }
        if (this.entityUUID != null) {
            PlayerInteractionHelper.streamEntities().filter(entity -> entity.getUuid().equals(this.entityUUID)).findFirst().ifPresent(entity -> {
                Vec3d screen = this.projectWorldToScreen(Vec3d.ofCenter((Vec3i)entity.getBlockPos().down()));
                if (screen == null) {
                    return;
                }
                String text = !this.itemsWatch.finished(200.0) ? "\u041c\u043e\u0436\u043d\u043e \u0437\u0430\u0431\u0440\u0430\u0442\u044c" : (!this.itemsWatch.finished(20000.0) ? this.formatSeconds(20.0 - (double)this.itemsWatch.elapsedTime() / 1000.0) : "\u0421\u043a\u043e\u0440\u043e");
                int color = ServerHelper.mc.player.distanceTo(entity) < 5.0f ? FRIEND_COLOR : -43691;
                graphics.drawText(ServerHelper.mc.textRenderer, text, (int)screen.x - ServerHelper.mc.textRenderer.getWidth(text) / 2, (int)screen.y, color, true);
            });
        }
    }

    private void addBind(String key, Item item, String name, String description, BooleanSupplier visible, float distance) {
        BindSetting setting = this.register(new BindSetting(name, description, KeyBind.NONE));
        setting.visibleWhen(visible);
        this.keyBindings.add(new KeyBindingEntry(key, item, setting, distance));
        this.lastKeyStates.put(key, false);
    }

    private void addSimpleItem(String key, Item item, String displayName, String fallbackName) {
        this.itemConfig.put(key, new ItemInfo(item, displayName, fallbackName, false, null, null));
    }

    private void addLoreItem(String key, Item item, String displayName, String fallbackName, List<String> loreKeywords) {
        this.itemConfig.put(key, new ItemInfo(item, displayName, fallbackName, true, loreKeywords, null));
    }

    private void addPotionItem(String key, String displayName, String fallbackName, EffectRequirement ... requirements) {
        this.itemConfig.put(key, new ItemInfo(Items.SPLASH_POTION, displayName, fallbackName, true, null, List.of(requirements)));
    }

    private void resetState() {
        this.itemQueue.clear();
        this.pendingLootItems.clear();
        this.lastKeyStates.replaceAll((k, v) -> false);
        this.structures.clear();
        this.serverEvents.clear();
        this.script.cleanup();
        this.shulkerScript.cleanup();
        this.itemTimer.reset();
        this.ahSearchTimer.reset();
        this.itemsWatch.reset();
        this.shulkerWatch.reset();
        this.repairWatch.reset();
        this.clearActionState();
        this.ahSearchBindWasPressed = false;
        this.entityUUID = null;
        this.movement.reset();
    }

    private void clearActionState() {
        this.actionState = ActionState.IDLE;
        this.originalSlot = -1;
        this.originalSourceSlot = -1;
        this.pendingInventorySlot = null;
        this.pendingHotbarSlot = -1;
        this.actionTimer = 0L;
        this.stopMovementUntil = 0L;
        this.keysOverridden = false;
    }

    private void clearPressedBindState() {
        this.lastKeyStates.replaceAll((k, v) -> false);
        this.itemQueue.clear();
        this.ahSearchBindWasPressed = false;
    }

    private void blockMovement() {
        ServerHelper.mc.options.forwardKey.setPressed(false);
        ServerHelper.mc.options.backKey.setPressed(false);
        ServerHelper.mc.options.leftKey.setPressed(false);
        ServerHelper.mc.options.rightKey.setPressed(false);
        ServerHelper.mc.options.jumpKey.setPressed(false);
        if (ServerHelper.mc.player.isSprinting()) {
            ServerHelper.mc.player.setSprinting(false);
        }
        ServerHelper.mc.options.sprintKey.setPressed(false);
    }

    private void processKeyBindings() {
        if (mc.getWindow() == null) {
            return;
        }
        long handle = mc.getWindow().getHandle();
        for (KeyBindingEntry bind : this.keyBindings) {
            if (!bind.setting.isVisible()) continue;
            boolean current = ((KeyBind)bind.setting.getValue()).isDown(handle);
            boolean previous = this.lastKeyStates.getOrDefault(bind.key, false);
            if (current && !previous) {
                ItemInfo info = this.itemConfig.get(bind.key);
                Slot slot = info == null ? null : this.findSlotByItem(info);
                this.handleBoundItemPress(bind.key, info, slot);
            }
            this.lastKeyStates.put(bind.key, current);
        }
    }

    private void handleBoundItemPress(String key, ItemInfo info, Slot slot) {
        if (info == null || ServerHelper.mc.player == null) {
            return;
        }
        if (slot == null) {
            this.notifyItemMissing(info);
            return;
        }
        ItemStack stack = slot.getStack();
        if (ServerHelper.mc.player.getItemCooldownManager().isCoolingDown(stack)) {
            this.notifyItemCooldown(info, stack);
            return;
        }
        if (!this.itemQueue.contains(key)) {
            this.itemQueue.add(key);
        }
    }

    private void processItemQueue() {
        if (this.actionState != ActionState.IDLE || this.itemQueue.isEmpty() || !this.itemTimer.finished(0.0)) {
            return;
        }
        String itemKey = this.itemQueue.poll();
        ItemInfo info = this.itemConfig.get(itemKey);
        if (info == null) {
            return;
        }
        Slot slot = this.findSlotByItem(info);
        if (slot == null) {
            this.notifyItemMissing(info);
            this.itemTimer.reset();
            return;
        }
        if (ServerHelper.mc.player.getItemCooldownManager().isCoolingDown(slot.getStack())) {
            this.notifyItemCooldown(info, slot.getStack());
            this.itemTimer.reset();
            return;
        }
        this.notifyItemUsed(info);
        this.startItemUse(slot);
        this.itemTimer.reset();
    }

    private void startItemUse(Slot slot) {
        if (slot == null) {
            return;
        }
        this.originalSlot = ServerHelper.mc.player.getInventory().getSelectedSlot();
        this.originalSourceSlot = InventoryTask.getMenuSlotId(slot);
        this.wasForwardPressed = ServerHelper.mc.options.forwardKey.isPressed();
        this.wasBackPressed = ServerHelper.mc.options.backKey.isPressed();
        this.wasLeftPressed = ServerHelper.mc.options.leftKey.isPressed();
        this.wasRightPressed = ServerHelper.mc.options.rightKey.isPressed();
        this.wasJumpPressed = ServerHelper.mc.options.jumpKey.isPressed();
        this.keysOverridden = true;
        this.movement.saveState();
        this.movement.block();
        this.blockMovement();
        this.actionState = ActionState.WAIT_BEFORE_USE;
        this.actionTimer = System.currentTimeMillis();
        this.stopMovementUntil = this.actionTimer + 0L;
    }

    private void processItemAction() {
        int safety = 0;
        while (this.actionState != ActionState.IDLE && safety++ < 4) {
            long now = System.currentTimeMillis();
            if (now - this.actionTimer < 0L) {
                return;
            }
            switch (this.actionState.ordinal()) {
                case 1: {
                    if (this.isHotbarSourceSlot(this.originalSourceSlot)) {
                        this.pendingHotbarSlot = this.toHotbarSlot(this.originalSourceSlot);
                        InventoryUtils.syncSelectedHotbarSlot(this.pendingHotbarSlot);
                    } else {
                        this.pendingInventorySlot = this.getSourceSlot(this.originalSourceSlot);
                        this.prepareInventoryUseSilent(this.pendingInventorySlot);
                    }
                    this.actionState = ActionState.WAIT_BEFORE_USE;
                    this.actionTimer = now;
                    this.stopMovementUntil = this.actionTimer + 0L;
                    break;
                }
                case 2: {
                    if (this.isHotbarSourceSlot(this.originalSourceSlot)) {
                        this.pendingHotbarSlot = this.toHotbarSlot(this.originalSourceSlot);
                        InventoryUtils.syncSelectedHotbarSlot(this.pendingHotbarSlot);
                    } else {
                        this.pendingInventorySlot = this.getSourceSlot(this.originalSourceSlot);
                        if (this.pendingInventorySlot == null) {
                            this.restoreKeyStates();
                            this.clearActionState();
                            return;
                        }
                        this.prepareInventoryUseSilent(this.pendingInventorySlot);
                    }
                    this.performUseItem();
                    this.actionState = ActionState.WAIT_BEFORE_RESTORE;
                    this.actionTimer = now;
                    this.stopMovementUntil = this.actionTimer + 0L;
                    break;
                }
                case 3: {
                    if (this.pendingInventorySlot != null) {
                        this.finishInventoryUseSilent(this.pendingInventorySlot);
                    } else if (this.pendingHotbarSlot != -1) {
                        this.finishHotbarUseSilent(this.pendingHotbarSlot);
                    }
                    this.restoreKeyStates();
                    this.clearActionState();
                    break;
                }
                default: {
                    return;
                }
            }
            if (this.swapMode.is("Instant")) continue;
            return;
        }
    }

    private boolean isHotbarSourceSlot(int slot) {
        return slot >= 0 && slot < 9 || slot >= 36 && slot < 45;
    }

    private int toHotbarSlot(int slot) {
        return slot >= 36 ? slot - 36 : slot;
    }

    private Slot getSourceSlot(int slot) {
        return slot >= 0 && ServerHelper.mc.player != null && ServerHelper.mc.player.currentScreenHandler != null && slot < ServerHelper.mc.player.currentScreenHandler.slots.size() ? ServerHelper.mc.player.currentScreenHandler.getSlot(slot) : null;
    }

    private void finishHotbarUseSilent(int hotbarSlot) {
        if (hotbarSlot != this.originalSlot) {
            InventoryUtils.syncSelectedHotbarSlot(this.originalSlot);
        }
    }

    private void prepareInventoryUseSilent(Slot slot) {
        if (slot == null || this.originalSlot == -1) {
            return;
        }
        InventoryUtils.click(InventoryTask.getMenuSlotId(slot), this.originalSlot, SlotActionType.SWAP);
    }

    private void finishInventoryUseSilent(Slot slot) {
        if (slot == null || this.originalSlot == -1) {
            return;
        }
        InventoryUtils.click(InventoryTask.getMenuSlotId(slot), this.originalSlot, SlotActionType.SWAP);
        InventoryUtils.syncSelectedHotbarSlot(this.originalSlot);
    }

    private void performUseItem() {
        if (ServerHelper.mc.player == null || ServerHelper.mc.interactionManager == null) {
            return;
        }
        ServerHelper.mc.interactionManager.interactItem((PlayerEntity)ServerHelper.mc.player, Hand.MAIN_HAND);
        ServerHelper.mc.player.swingHand(Hand.MAIN_HAND);
    }

    private void notifyItemUsed(ItemInfo info) {
        this.notifyServerHelper1(this.itemDisplayName(info) + " \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0430");
    }

    private void notifyItemMissing(ItemInfo info) {
        this.notifyServerHelper(this.itemDisplayName(info) + " \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d");
    }

    private void notifyItemCooldown(ItemInfo info, ItemStack stack) {
        this.notifyServerHelper(this.itemDisplayName(info) + " \u0431\u0443\u0434\u0435\u0442 \u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d \u0447\u0435\u0440\u0435\u0437 " + this.formatCooldownDurationTicks(this.cooldownRemainingTicks(stack)));
    }

    private void notifyServerHelper(String text) {
        DynamicIsland.addNotification(text, DynamicIsland.NotificationType.INFO);
    }

    private void notifyServerHelper1(String text) {
        DynamicIsland.addNotification(text, DynamicIsland.NotificationType.INFO);
    }

    private String itemDisplayName(ItemInfo info) {
        return info == null || info.displayName == null || info.displayName.isBlank() ? "Item" : info.displayName;
    }

    private int cooldownRemainingTicks(ItemStack stack) {
        if (ServerHelper.mc.player == null || stack == null || stack.isEmpty()) {
            return -1;
        }
        ItemCooldownManager cooldowns = ServerHelper.mc.player.getItemCooldownManager();
        try {
            Identifier group = cooldowns.getGroup(stack);
            Map<Identifier, ?> activeCooldowns = ((ItemCooldownsAccessor)cooldowns).cataclysm$getCooldowns();
            Object cooldown = activeCooldowns.get(group);
            if (cooldown instanceof ItemCooldownInstanceAccessor) {
                ItemCooldownInstanceAccessor accessor = (ItemCooldownInstanceAccessor)cooldown;
                return Math.max(0, accessor.cataclysm$getEndTime() - ((ItemCooldownsAccessor)cooldowns).cataclysm$getTickCount());
            }
        }
        catch (RuntimeException group) {
            // empty catch block
        }
        float progress = cooldowns.getCooldownProgress(stack, 0.0f);
        return progress <= 0.0f ? -1 : Math.max(1, Math.round(progress * 20.0f));
    }

    private String formatCooldownDurationTicks(int ticks) {
        if (ticks < 0) {
            return "?";
        }
        int totalSeconds = Math.max(1, (int)Math.ceil((double)ticks / 20.0));
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return minutes > 0 ? minutes + ":" + String.format(Locale.US, "%02d", seconds) : totalSeconds + "s";
    }

    private void restoreKeyStates() {
        if (!this.keysOverridden) {
            return;
        }
        ServerHelper.mc.options.forwardKey.setPressed(this.wasForwardPressed);
        ServerHelper.mc.options.backKey.setPressed(this.wasBackPressed);
        ServerHelper.mc.options.leftKey.setPressed(this.wasLeftPressed);
        ServerHelper.mc.options.rightKey.setPressed(this.wasRightPressed);
        ServerHelper.mc.options.jumpKey.setPressed(this.wasJumpPressed);
        this.keysOverridden = false;
        this.movement.reset();
    }

    private void processServerAutomation() {
        Slot shulker;
        if (this.autoRepairSetting.isVisible() && ((Boolean)this.autoRepairSetting.getValue()).booleanValue() && this.actionState == ActionState.IDLE && this.repairWatch.every(5000.0) && List.of(ServerHelper.mc.player.getEquippedStack(EquipmentSlot.FEET), ServerHelper.mc.player.getEquippedStack(EquipmentSlot.LEGS), ServerHelper.mc.player.getEquippedStack(EquipmentSlot.CHEST), ServerHelper.mc.player.getEquippedStack(EquipmentSlot.HEAD)).stream().anyMatch(this::needsMendingRepair)) {
            Slot slot2;
            ItemInfo exp = this.itemConfig.get("exp");
            Slot slot2 = slot2 = exp == null ? null : this.findSlotByItem(exp);
            if (slot2 != null && !ServerHelper.mc.player.getItemCooldownManager().isCoolingDown(slot2.getStack())) {
                this.startItemUse(slot2);
            }
        }
        if (this.autoShulkerSetting.isVisible() && ((Boolean)this.autoShulkerSetting.getValue()).booleanValue() && ServerHelper.mc.currentScreen == null && !this.pendingLootItems.isEmpty() && this.shulkerScript.isFinished() && this.shulkerWatch.finished(300.0) && (shulker = InventoryUtils.findSlot(slot -> slot.hasStack() && slot.getStack().get(DataComponentTypes.CONTAINER) != null)) != null) {
            this.openLootShulker(shulker);
        }
        if (this.autoLootSetting.isVisible() && ((Boolean)this.autoLootSetting.getValue()).booleanValue()) {
            PlayerInteractionHelper.streamEntities().filter(MerchantEntity.class::isInstance).map(MerchantEntity.class::cast).filter(villager -> !villager.getMainHandStack().isEmpty() || !villager.getOffHandStack().isEmpty()).filter(villager -> ServerHelper.mc.player.distanceTo((Entity)villager) <= 6.0f).findFirst().ifPresent(villager -> {
                this.itemsWatch.reset();
                this.entityUUID = villager.getUuid();
                PlayerInteractionHelper.interactEntity((Entity)villager);
            });
        }
        this.script.cleanupIfFinished().update();
        this.shulkerScript.cleanupIfFinished().update();
        this.structures.removeIf(structure -> structure.time <= (double)System.currentTimeMillis());
        this.serverEvents.removeIf(serverEvent -> serverEvent.timeEnd + 90000.0 <= (double)System.currentTimeMillis());
    }

    private boolean needsMendingRepair(ItemStack stack) {
        if (stack == null || stack.isEmpty() || !stack.isDamageable()) {
            return false;
        }
        if ((double)stack.getDamage() / (double)stack.getMaxDamage() < 0.94) {
            return false;
        }
        try {
            RegistryEntry.Reference mending = ServerHelper.mc.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.MENDING);
            return EnchantmentHelper.getLevel((RegistryEntry)mending, (ItemStack)stack) > 0;
        }
        catch (Throwable ignored) {
            return true;
        }
    }

    private void openLootShulker(Slot shulker) {
        boolean sourceInHotbar;
        int selected = ServerHelper.mc.player.getInventory().getSelectedSlot();
        int sourceSlot = InventoryTask.getMenuSlotId(shulker);
        boolean bl = sourceInHotbar = sourceSlot >= 36 && sourceSlot < 45;
        if (sourceInHotbar) {
            InventoryUtils.syncSelectedHotbarSlot(sourceSlot - 36);
        } else {
            InventoryUtils.click(sourceSlot, selected, SlotActionType.SWAP);
        }
        PlayerInteractionHelper.interactItem(Hand.MAIN_HAND);
        this.shulkerScript.cleanup().addTickStep(0, () -> this.moveLootIntoOpenedBackpack(sourceSlot, selected, sourceInHotbar), () -> ServerHelper.mc.player.currentScreenHandler instanceof GenericContainerScreenHandler && ServerHelper.mc.currentScreen != null);
    }

    private void moveLootIntoOpenedBackpack(int sourceSlot, int selectedSlot, boolean sourceInHotbar) {
        int start;
        ScreenHandler screenHandler2 = ServerHelper.mc.player.currentScreenHandler;
        if (!(screenHandler2 instanceof GenericContainerScreenHandler)) {
            return;
        }
        GenericContainerScreenHandler chestMenu = (GenericContainerScreenHandler)screenHandler2;
        HashMap<Item, Integer> moved = new HashMap<Item, Integer>();
        for (int slotId = start = chestMenu.getRows() * 9; slotId < chestMenu.slots.size(); ++slotId) {
            Item item;
            int remaining;
            Slot slot = (Slot)chestMenu.slots.get(slotId);
            if (!slot.hasStack() || (remaining = this.pendingLootItems.getOrDefault(item = slot.getStack().getItem(), 0) - moved.getOrDefault(item, 0)) <= 0) continue;
            int movedCount = Math.min(slot.getStack().getCount(), remaining);
            InventoryUtils.click(slotId, 0, SlotActionType.QUICK_MOVE);
            moved.merge(item, movedCount, Integer::sum);
        }
        for (Map.Entry entry : moved.entrySet()) {
            int remaining = this.pendingLootItems.getOrDefault(entry.getKey(), 0) - (Integer)entry.getValue();
            if (remaining <= 0) {
                this.pendingLootItems.remove(entry.getKey());
                continue;
            }
            this.pendingLootItems.put((Item)entry.getKey(), remaining);
        }
        InventoryUtils.closeScreen();
        if (!sourceInHotbar) {
            InventoryUtils.click(sourceSlot, selectedSlot, SlotActionType.SWAP);
        }
        InventoryUtils.syncSelectedHotbarSlot(selectedSlot);
        this.shulkerWatch.reset();
    }

    private List<String> getLore(ItemStack stack) {
        ArrayList<String> lore = new ArrayList<String>();
        if (stack == null || stack.isEmpty()) {
            return lore;
        }
        try {
            LoreComponent itemLore = (LoreComponent)stack.get(DataComponentTypes.LORE);
            if (itemLore != null) {
                for (Text line : itemLore.comp_2400()) {
                    String clean = this.cleanText(line);
                    if (clean.isEmpty()) continue;
                    lore.add(clean);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return lore;
    }

    private boolean matchesLore(ItemStack stack, List<String> keywords) {
        if (keywords == null || keywords.isEmpty()) {
            return false;
        }
        String lore = String.join((CharSequence)" ", this.getLore(stack));
        if (lore.isEmpty()) {
            return false;
        }
        int matches = 0;
        for (String keyword : keywords) {
            if (!lore.contains(keyword.toLowerCase(Locale.ROOT))) continue;
            ++matches;
        }
        return matches >= Math.min(2, keywords.size());
    }

    private boolean matchesPotionEffects(ItemStack stack, List<EffectRequirement> requirements) {
        if (requirements == null || requirements.isEmpty()) {
            return false;
        }
        if (stack.getItem() != Items.SPLASH_POTION && stack.getItem() != Items.LINGERING_POTION) {
            return false;
        }
        PotionContentsComponent contents = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
        if (contents == null) {
            return false;
        }
        int matches = 0;
        block0: for (EffectRequirement requirement : requirements) {
            for (StatusEffectInstance effect : contents.comp_2380()) {
                if (!effect.getEffectType().equals(requirement.effect) || effect.getAmplifier() < requirement.minAmplifier) continue;
                ++matches;
                break;
            }
            if (matches >= requirements.size()) continue;
            for (StatusEffectInstance effect : contents.getEffects()) {
                if (!effect.getEffectType().equals(requirement.effect) || effect.getAmplifier() < requirement.minAmplifier) continue;
                ++matches;
                continue block0;
            }
        }
        return matches >= Math.min(2, requirements.size());
    }

    private int countMatchingBinding(KeyBindingEntry bind, ItemInfo info) {
        if (bind == null || ServerHelper.mc.player == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < ServerHelper.mc.player.getInventory().size(); ++i) {
            ItemStack stack = ServerHelper.mc.player.getInventory().getStack(i);
            if (stack.isEmpty() || !this.matchesBindingStack(stack, bind, info)) continue;
            count += stack.getCount();
        }
        return count;
    }

    private boolean matchesBindingStack(ItemStack stack, KeyBindingEntry bind, ItemInfo info) {
        if (stack == null || stack.isEmpty() || bind == null) {
            return false;
        }
        if (info == null) {
            return stack.getItem() == bind.item;
        }
        if (stack.getItem() != info.item) {
            return false;
        }
        if (this.mode.is("FunTime") && info.funTimeOnly) {
            if (info.effectRequirements != null && !info.effectRequirements.isEmpty() && this.matchesPotionEffects(stack, info.effectRequirements)) {
                return true;
            }
            if (info.loreKeywords != null && !info.loreKeywords.isEmpty() && this.matchesLore(stack, info.loreKeywords)) {
                return true;
            }
        }
        return this.matchesFallbackName(stack, info.nameFallback);
    }

    private Slot findSlotByItem(ItemInfo info) {
        if (info == null) {
            return null;
        }
        if (this.mode.is("FunTime") && info.funTimeOnly) {
            Slot slot;
            if (info.effectRequirements != null && !info.effectRequirements.isEmpty() && (slot = InventoryUtils.findSlot(candidate -> candidate.hasStack() && candidate.getStack().getItem() == info.item && this.matchesPotionEffects(candidate.getStack(), info.effectRequirements))) != null) {
                return slot;
            }
            if (info.loreKeywords != null && !info.loreKeywords.isEmpty() && (slot = InventoryUtils.findSlot(candidate -> candidate.hasStack() && candidate.getStack().getItem() == info.item && this.matchesLore(candidate.getStack(), info.loreKeywords))) != null) {
                return slot;
            }
        }
        return InventoryUtils.findSlot(candidate -> candidate.hasStack() && candidate.getStack().getItem() == info.item && this.matchesFallbackName(candidate.getStack(), info.nameFallback));
    }

    private boolean matchesFallbackName(ItemStack stack, String fallbackName) {
        if (fallbackName == null || fallbackName.isEmpty()) {
            return false;
        }
        String cleanName = this.cleanText(stack.getName());
        if (cleanName.contains(fallbackName.toLowerCase(Locale.ROOT))) {
            return true;
        }
        List<String> lore = this.getLore(stack);
        if (lore.isEmpty()) {
            return false;
        }
        return String.join((CharSequence)" ", lore).contains(fallbackName.toLowerCase(Locale.ROOT));
    }

    private Slot findSlotByBinding(KeyBindingEntry bind) {
        Slot slot;
        ItemInfo info = this.itemConfig.get(bind.key);
        Slot slot2 = slot = info == null ? null : this.findSlotByItem(info);
        if (slot != null) {
            return slot;
        }
        return InventoryUtils.findSlot(candidate -> candidate.hasStack() && candidate.getStack().getItem() == bind.item);
    }

    private void processFuntimeAhSearchCombo() {
        String query;
        boolean pressed;
        if (ServerHelper.mc.player == null || ServerHelper.mc.currentScreen != null || !this.mode.is("FunTime")) {
            return;
        }
        KeyBind bind = (KeyBind)this.funtimeAhSearchBind.getValue();
        boolean bl = pressed = bind != null && mc.getWindow() != null && bind.isDown(mc.getWindow().getHandle());
        if (!pressed) {
            this.ahSearchBindWasPressed = false;
            return;
        }
        if (this.ahSearchBindWasPressed || !this.ahSearchTimer.finished(700.0)) {
            return;
        }
        ItemStack stack = ServerHelper.mc.player.getMainHandStack();
        if (!stack.isEmpty() && ServerHelper.mc.player.networkHandler != null && !(query = this.cleanText(stack.getName()).replaceAll("[^\\p{L}\\p{N}\\s]", " ").replaceAll("\\s+", " ").trim()).isEmpty()) {
            ServerHelper.mc.player.networkHandler.sendChatCommand("ah search " + query);
        }
        this.ahSearchBindWasPressed = true;
        this.ahSearchTimer.reset();
    }

    private boolean validDistance(float distance) {
        if (distance == 0.0f) {
            return true;
        }
        for (PlayerEntity player : ServerHelper.mc.world.getPlayers()) {
            if (player == ServerHelper.mc.player || FriendUtils.isFriend((Entity)player) || !(ServerHelper.mc.player.distanceTo((Entity)player) <= distance)) continue;
            return true;
        }
        return false;
    }

    private void drawItemCube(BlockPos playerPos, Vec3d smooth, float size, int lineColor, int fillColor) {
        Box box = new Box(playerPos.up()).offset(smooth).expand((double)size);
        boolean playerInside = ServerHelper.mc.world.getPlayers().stream().anyMatch(player -> player != ServerHelper.mc.player && !FriendUtils.isFriend((Entity)player) && box.intersects(player.getBoundingBox()));
        if (playerInside) {
            Render3D.drawBoxWithCrossFull(box, FRIEND_COLOR, FRIEND_FILL_COLOR, 2.0f);
        } else {
            Render3D.drawBoxWithCrossFull(box, lineColor, fillColor, 2.0f);
        }
    }

    private void processServerPoint(Text content) {
        String contentString = content.toString();
        String message = content.getString();
        String name = this.substringBetween(message, "||| [", "] ");
        if (name == null) {
            return;
        }
        String position = this.substringBetween(contentString, "value='/gps ", "'");
        String lvl = this.substringBetween(message, "\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u043b\u0443\u0442\u0430: ", "\\n \u2551");
        String owner = this.substringBetween(message, "\u041f\u0440\u0438\u0437\u0432\u0430\u043d \u0438\u0433\u0440\u043e\u043a\u043e\u043c: ", "\\n \u2551");
        if (position != null) {
            String[] parts = position.split(" ");
            if (parts.length >= 3) {
                try {
                    Vec3d center = Vec3d.ofCenter((Vec3i)new BlockPos(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2])));
                    switch (name) {
                        case "\u041c\u0438\u0441\u0442\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u0441\u0443\u043d\u0434\u0443\u043a": {
                            this.addEvent(name, lvl, owner, center, "overworld", 300, 0);
                            break;
                        }
                        case "\u0412\u0443\u043b\u043a\u0430\u043d": {
                            this.addEvent(name, lvl, owner, center, "overworld", 300, 120);
                            break;
                        }
                        case "\u041c\u0435\u0442\u0435\u043e\u0440\u0438\u0442\u043d\u044b\u0439 \u0434\u043e\u0436\u0434\u044c": 
                        case "\u041c\u0430\u044f\u043a \u0443\u0431\u0438\u0439\u0446\u0430": 
                        case "\u041c\u0438\u0441\u0442\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u0410\u043b\u0442\u0430\u0440\u044c": {
                            this.addEvent(name, lvl, owner, center, "overworld", 360, 0);
                            break;
                        }
                        case "\u0417\u0430\u0433\u0430\u0434\u043e\u0447\u043d\u044b\u0439 \u043c\u0430\u044f\u043a": {
                            this.addEvent(name, lvl, owner, center, "overworld", 60, 180);
                            break;
                        }
                    }
                }
                catch (NumberFormatException numberFormatException) {}
            }
        } else {
            switch (name) {
                case "\u0421\u0443\u043d\u0434\u0443\u043a \u0441\u043c\u0435\u0440\u0442\u0438": {
                    this.addEvent(name, lvl, owner, Vec3d.ofCenter((Vec3i)new BlockPos(-155, 64, 205)), "lobby", 300, 0);
                    break;
                }
                case "\u0410\u0434\u0441\u043a\u0430\u044f \u0440\u0435\u0437\u043d\u044f": {
                    this.addEvent(name, lvl, owner, Vec3d.ofCenter((Vec3i)new BlockPos(48, 87, 73)), "lobby", 180, 120);
                    break;
                }
            }
        }
    }

    private void processExperienceCooldown(String message) {
        if (message == null || !message.contains("\u041f\u043e\u0432\u0442\u043e\u0440\u043d\u043e \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u0442\u044c") || !message.contains("\u041f\u0443\u0437\u044b\u0440\u044c \u043e\u043f\u044b\u0442\u0430")) {
            return;
        }
        String seconds = this.substringBetween(message, "\u0447\u0435\u0440\u0435\u0437 ", " \u0441\u0435\u043a\u0443\u043d\u0434");
        if (seconds == null || seconds.isEmpty()) {
            return;
        }
        try {
            int duration = Integer.parseInt(seconds) * 20;
            ServerHelper.mc.player.getItemCooldownManager().set(Items.EXPERIENCE_BOTTLE.getDefaultStack(), duration);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }

    private void addEvent(String name, String lvl, String owner, Vec3d vec, String world, int timeOpen, int timeLoot) {
        for (ServerEventData event : this.serverEvents) {
            if (!event.vec.equals((Object)vec)) continue;
            return;
        }
        long open = System.currentTimeMillis() + (long)timeOpen * 1000L;
        long end = open + (long)timeLoot * 1000L;
        this.serverEvents.add(new ServerEventData(name, lvl, owner, vec, world, Network.getAnarchyMode(), open, end));
    }

    private void addStructure(Item item, Vec3d vec, double time) {
        for (Structure structure : this.structures) {
            if (structure.item == item && structure.vec.squaredDistanceTo(vec) < 1.0 && structure.time > (double)System.currentTimeMillis()) {
                return;
            }
            if (!structure.vec.equals((Object)vec)) continue;
            return;
        }
        if (this.structures.size() > 64) {
            this.structures.remove(0);
        }
        this.structures.add(new Structure(item, vec, this.currentWorldToken(), Network.getAnarchyMode(), time, System.currentTimeMillis()));
    }

    private boolean isTrap(Map<BlockPos, BlockState> blockStateMap, BlockPos center) {
        int inconsistencies = 0;
        for (BlockPos pos : PlayerInteractionHelper.getCube(center, 2.0f)) {
            BlockState state;
            if (Vec3d.ofCenter((Vec3i)pos).distanceTo(Vec3d.ofCenter((Vec3i)center)) < 2.0) {
                state = blockStateMap.get(pos);
                if (state != null && !state.isAir()) {
                    ++inconsistencies;
                }
            } else if (!(pos.equals((Object)center.up(2).north().east()) || pos.equals((Object)center.up(2).north().west()) || pos.equals((Object)center.up(2).south().east()) || pos.equals((Object)center.up(2).south().west()) || (state = blockStateMap.get(pos)) != null && !state.isAir())) {
                ++inconsistencies;
            }
            if (inconsistencies <= 1) continue;
            return false;
        }
        return true;
    }

    private boolean isBigTrap(Map<BlockPos, BlockState> blockStateMap, BlockPos center) {
        int inconsistencies = 0;
        for (BlockPos pos : PlayerInteractionHelper.getCube(center, 3.0f)) {
            BlockState state;
            if (Math.abs(pos.getX() - center.getX()) <= 2 && Math.abs(pos.getY() - center.getY()) <= 2 && Math.abs(pos.getZ() - center.getZ()) <= 2) {
                state = blockStateMap.get(pos);
                if (state != null && !state.isAir()) {
                    ++inconsistencies;
                }
            } else if (!pos.equals((Object)center.up(3)) && ((state = blockStateMap.get(pos)) == null || state.isAir())) {
                ++inconsistencies;
            }
            if (inconsistencies <= true) continue;
            return false;
        }
        return true;
    }

    private void drawLines(DrawContext graphics, List<String> lines, Vec3d screen) {
        int y = (int)screen.y;
        for (String line : lines) {
            graphics.drawText(ServerHelper.mc.textRenderer, line, (int)screen.x - ServerHelper.mc.textRenderer.getWidth(line) / 2, y, -1, true);
            y += 10;
        }
    }

    private void drawItemTimer(DrawContext graphics, Item item, float cx, float cy, double remain, double fraction) {
        int tint;
        String text = this.formatSeconds(remain);
        boolean urgent = remain < 3.0;
        Render2D.beginFrame(graphics);
        float iconSize = 12.0f;
        float padX = 5.0f;
        float gapX = 4.0f;
        float textSize = 8.5f;
        float textW = Render2D.textWidth(FontType.INTER_BOLD, text, textSize);
        float boxW = padX + iconSize + gapX + textW + padX;
        float boxH = 19.0f;
        float left = cx - boxW * 0.5f;
        float top = cy - boxH * 0.5f;
        float radius = boxH * 0.5f;
        int hot = ColorUtil.rgba(255, 96, 96, 255);
        int warm = ColorUtil.rgba(226, 170, 92, 255);
        int n = tint = urgent ? hot : warm;
        if (urgent) {
            float pulse = 0.55f + 0.45f * (float)Math.sin((double)System.currentTimeMillis() / 110.0);
            for (int i = 3; i >= 1; --i) {
                float spread = (float)i * 2.0f;
                Render2D.rect(left - spread, top - spread, boxW + spread * 2.0f, boxH + spread * 2.0f, radius + spread, ColorUtil.withAlpha(hot, Math.round(26.0f * pulse / (float)i)));
            }
        }
        Render2D.rect(left, top, boxW, boxH, radius, ColorUtil.rgba(26, 27, 34, 232), ColorUtil.rgba(26, 27, 34, 232), ColorUtil.rgba(12, 12, 17, 240), ColorUtil.rgba(12, 12, 17, 240));
        Render2D.outline(left, top, boxW, boxH, radius, 0.9f, ColorUtil.withAlpha(tint, 120));
        Render2D.rect(left + radius, top + 0.5f, boxW - radius * 2.0f, 1.0f, 0.0f, ColorUtil.rgba(255, 255, 255, 30));
        float barInset = radius * 0.55f;
        float barW = Math.max(0.0f, boxW - barInset * 2.0f);
        float fill = barW * (float)Math.max(0.0, Math.min(1.0, fraction));
        Render2D.rect(left + barInset, top + boxH - 2.6f, barW, 1.8f, 0.9f, ColorUtil.rgba(255, 255, 255, 22));
        if (fill > 0.5f) {
            Render2D.rect(left + barInset, top + boxH - 2.6f, fill, 1.8f, 0.9f, ColorUtil.withAlpha(tint, 245), ColorUtil.withAlpha(tint, 160), ColorUtil.withAlpha(tint, 160), ColorUtil.withAlpha(tint, 245));
        }
        Render2D.text(FontType.INTER_BOLD, text, left + padX + iconSize + gapX, top + (boxH - textSize) * 0.5f - 0.6f, textSize, urgent ? hot : ColorUtil.rgba(238, 240, 246, 255));
        Render2D.flush();
        graphics.drawItem(item.getDefaultStack(), Math.round(left + padX + (iconSize - 16.0f) * 0.5f), Math.round(top + (boxH - 16.0f) * 0.5f));
    }

    private Vec3d projectWorldToScreen(Vec3d worldPos) {
        if (mc.getWindow() == null) {
            return null;
        }
        Matrix4f combined = new Matrix4f((Matrix4fc)Render3D.lastProjMat).mul((Matrix4fc)Render3D.lastModMat);
        Vec3d camera = Render3D.lastCameraPos;
        Vector4f clip = combined.transform(new Vector4f((float)(worldPos.x - camera.x), (float)(worldPos.y - camera.y), (float)(worldPos.z - camera.z), 1.0f));
        if (!Float.isFinite(clip.w) || clip.w <= 0.01f) {
            return null;
        }
        float ndcX = clip.x / clip.w;
        float ndcY = clip.y / clip.w;
        float ndcZ = clip.z / clip.w;
        if (!(Float.isFinite(ndcX) && Float.isFinite(ndcY) && Float.isFinite(ndcZ))) {
            return null;
        }
        if (ndcZ < -1.0f || ndcZ > 1.0f) {
            return null;
        }
        int width = mc.getWindow().getScaledWidth();
        int height = mc.getWindow().getScaledHeight();
        double x = ((double)ndcX * 0.5 + 0.5) * (double)width;
        double y = (1.0 - ((double)ndcY * 0.5 + 0.5)) * (double)height;
        if (x < -32.0 || x > (double)width + 32.0 || y < -32.0 || y > (double)height + 32.0) {
            return null;
        }
        return new Vec3d(x, y, (double)ndcZ);
    }

    private boolean matchesWorld(String world) {
        String current = this.currentWorldToken();
        return world.equals(current) || "lobby".equals(world) && "overworld".equals(current);
    }

    private String currentWorldToken() {
        if (ServerHelper.mc.world == null) {
            return "unknown";
        }
        return ServerHelper.mc.world.getRegistryKey().getValue().getPath();
    }

    private String cleanText(Text component) {
        return component == null ? "" : this.cleanText(component.getString());
    }

    private String cleanText(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }
        StringBuilder out = new StringBuilder(value.length());
        boolean skip = false;
        for (int i = 0; i < value.length(); ++i) {
            char c = value.charAt(i);
            if (skip) {
                skip = false;
                continue;
            }
            if (c == '\u00a7') {
                skip = true;
                continue;
            }
            if (c == '\u00c2') continue;
            out.append(c == '\u00a0' ? (char)' ' : (char)Character.toLowerCase(c));
        }
        return out.toString().trim();
    }

    private String substringBetween(String value, String open, String close) {
        if (value == null || open == null || close == null) {
            return null;
        }
        int start = value.indexOf(open);
        if (start == -1) {
            return null;
        }
        int end = value.indexOf(close, start += open.length());
        if (end == -1) {
            return null;
        }
        return value.substring(start, end);
    }

    private String formatSeconds(double seconds) {
        return this.formatDecimal(Math.max(0.0, seconds)) + "\u0441";
    }

    private String formatDecimal(double value) {
        return String.format(Locale.US, "%.1f", value).replace(".0", "");
    }

    private static enum ActionState {
        IDLE,
        WAIT_BEFORE_SWAP,
        WAIT_BEFORE_USE,
        WAIT_BEFORE_RESTORE;

    }

    private record EffectRequirement(RegistryEntry<StatusEffect> effect, int minAmplifier) {
    }

    private record KeyBindingEntry(String key, Item item, BindSetting setting, float distance) {
    }

    private static final class ItemInfo {
        private final Item item;
        private final String displayName;
        private final String nameFallback;
        private final boolean funTimeOnly;
        private final List<String> loreKeywords;
        private final List<EffectRequirement> effectRequirements;

        private ItemInfo(Item item, String displayName, String nameFallback, boolean funTimeOnly, List<String> loreKeywords, List<EffectRequirement> effectRequirements) {
            this.item = item;
            this.displayName = displayName;
            this.nameFallback = nameFallback == null ? "" : nameFallback.toLowerCase(Locale.ROOT);
            this.funTimeOnly = funTimeOnly;
            this.loreKeywords = loreKeywords;
            this.effectRequirements = effectRequirements;
        }
    }

    public record HudBind(String key, Item item, BindSetting setting, ItemStack stack, int inventoryCount, float cooldownProgress, String displayName) {
    }

    private record ServerEventData(String name, String lvl, String owner, Vec3d vec, String world, int anarchy, double timeOpen, double timeEnd) {
    }

    public record HudEvent(String name, String level, String owner, String timer, double distance) {
    }

    private record Structure(Item item, Vec3d vec, String world, int anarchy, double time, double start) {
    }
}

