package polaris.utils.modules.autobuy.catalog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.util.Formatting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemConvertible;
import net.minecraft.text.Text;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;
import polaris.utils.modules.autobuy.AutoBuyItem;
import polaris.utils.modules.autobuy.catalog.AutoBuyItemCategory;

public final class AutoBuyCatalog {
    private static final List<AutoBuyItem> ITEMS = new ArrayList<AutoBuyItem>();
    private static final Set<String> SEEN_IDS = new HashSet<String>();
    private static boolean built;

    private AutoBuyCatalog() {
    }

    public static List<AutoBuyItem> all() {
        AutoBuyCatalog.ensureBuilt();
        return Collections.unmodifiableList(ITEMS);
    }

    public static List<AutoBuyItem> forFunTimeFamily() {
        AutoBuyCatalog.ensureBuilt();
        ArrayList<AutoBuyItem> out = new ArrayList<AutoBuyItem>();
        for (AutoBuyItem item : ITEMS) {
            if (item.getCategory().isHolyWorld()) continue;
            out.add(item);
        }
        return out;
    }

    public static List<AutoBuyItem> forHolyWorld() {
        return AutoBuyCatalog.byCategory(AutoBuyItemCategory.HOLYWORLD);
    }

    public static List<AutoBuyItem> forServer(String serverMode) {
        if (serverMode != null && serverMode.equalsIgnoreCase("HolyWorld")) {
            return AutoBuyCatalog.forHolyWorld();
        }
        return AutoBuyCatalog.forFunTimeFamily();
    }

    public static List<AutoBuyItem> byCategory(AutoBuyItemCategory category) {
        AutoBuyCatalog.ensureBuilt();
        ArrayList<AutoBuyItem> out = new ArrayList<AutoBuyItem>();
        for (AutoBuyItem item : ITEMS) {
            if (item.getCategory() != category) continue;
            out.add(item);
        }
        return out;
    }

    public static List<AutoBuyItem> byCategoryForServer(AutoBuyItemCategory category, String serverMode) {
        if (category == null) {
            return AutoBuyCatalog.forServer(serverMode);
        }
        if (!category.matchesServer(serverMode)) {
            return List.of();
        }
        return AutoBuyCatalog.byCategory(category);
    }

    private static synchronized void ensureBuilt() {
        if (built) {
            return;
        }
        built = true;
        SEEN_IDS.clear();
        ITEMS.clear();
        AutoBuyCatalog.buildKrush();
        AutoBuyCatalog.buildSpheresNeverbuy();
        AutoBuyCatalog.buildTalismansNeverbuy();
        AutoBuyCatalog.buildPotions();
        AutoBuyCatalog.buildMisc();
        AutoBuyCatalog.buildHolyWorld();
    }

    private static void buildKrush() {
        AutoBuyCatalog.krush("\u0428\u043b\u0435\u043c \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 150000, Items.NETHERITE_HELMET, new String[0]);
        AutoBuyCatalog.krush("\u041d\u0430\u0433\u0440\u0443\u0434\u043d\u0438\u043a \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 250000, Items.NETHERITE_CHESTPLATE, new String[0]);
        AutoBuyCatalog.krush("\u041f\u043e\u043d\u043e\u0436\u0438 \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 200000, Items.NETHERITE_LEGGINGS, new String[0]);
        AutoBuyCatalog.krush("\u0411\u043e\u0442\u0438\u043d\u043a\u0438 \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 150000, Items.NETHERITE_BOOTS, new String[0]);
        AutoBuyCatalog.krush("\u041c\u0435\u0447 \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 300000, Items.NETHERITE_SWORD, new String[0]);
        AutoBuyCatalog.krush("\u0411\u0443\u043b\u0430\u0432\u0430 \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 280000, Items.MACE, "\u0411\u0443\u043b\u0430\u0432\u0430");
        AutoBuyCatalog.krush("\u041a\u0438\u0440\u043a\u0430 \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 200000, Items.NETHERITE_PICKAXE, new String[0]);
    }

    private static void buildSpheresNeverbuy() {
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0410\u0444\u0438\u043d\u044b", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0425\u0430\u043e\u0441\u0430", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0421\u0430\u0442\u0438\u0440\u0430", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0411\u0435\u0441\u0442\u0438\u0438", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0410\u0440\u0435\u0441\u0430", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0413\u0438\u0434\u0440\u044b", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0418\u043a\u0430\u0440\u0430", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u0422\u0438\u0442\u0430\u043d\u0430", 80000);
        AutoBuyCatalog.sphere("\u0421\u0444\u0435\u0440\u0430 \u042d\u0440\u0438\u0434\u0430", 80000);
    }

    private static void buildTalismansNeverbuy() {
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f", 150000, new String[0]);
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0420\u0430\u0437\u0434\u043e\u0440\u0430", 100000, new String[0]);
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0422\u0438\u0440\u0430\u043d\u0430", 100000, new String[0]);
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u042f\u0440\u043e\u0441\u0442\u0438", 100000, new String[0]);
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0412\u0438\u0445\u0440\u044f", 100000, new String[0]);
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u041c\u0440\u0430\u043a\u0430", 100000, new String[0]);
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0414\u0435\u043c\u043e\u043d\u0430", 100000, new String[0]);
        AutoBuyCatalog.talisman("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u041a\u0430\u0440\u0430\u0442\u0435\u043b\u044f", 100000, new String[0]);
    }

    private static void buildPotions() {
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u0410\u0441\u0441\u0430\u0441\u0438\u043d\u0430", 25000, 0x333333, new String[0]);
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u0413\u043d\u0435\u0432\u0430", 25000, 0x993333, new String[0]);
        AutoBuyCatalog.potion("\u0425\u043b\u043e\u043f\u0443\u0448\u043a\u0430", 20000, 16738740, new String[0]);
        AutoBuyCatalog.potion("\u0421\u0432\u044f\u0442\u0430\u044f \u0412\u043e\u0434\u0430", 20000, 0xFFFFFF, "\u0421\u0432\u044f\u0442\u0430\u044f \u0432\u043e\u0434\u0430");
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u041f\u0430\u043b\u043b\u0430\u0434\u0438\u043d\u0430", 30000, 65535, new String[0]);
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u0420\u0430\u0434\u0438\u0430\u0446\u0438\u0438", 25000, 3329330, new String[0]);
        AutoBuyCatalog.potion("\u0421\u043d\u043e\u0442\u0432\u043e\u0440\u043d\u043e\u0435", 20000, 0x484848, new String[0]);
        AutoBuyCatalog.potion("\u041c\u0430\u043d\u0434\u0430\u0440\u0438\u043d\u043e\u0432\u044b\u0439 \u0441\u043e\u043a", 15000, 14077507, new String[0]);
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u0410\u0433\u0435\u043d\u0442\u0430", 20000, 0x55FF55, new String[0]);
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u041a\u0438\u043b\u043b\u0435\u0440\u0430", 25000, 0xAA0000, new String[0]);
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u041c\u0435\u0434\u0438\u043a\u0430", 20000, 0x55FF55, new String[0]);
        AutoBuyCatalog.potion("\u0417\u0435\u043b\u044c\u0435 \u041f\u043e\u0431\u0435\u0434\u0438\u0442\u0435\u043b\u044f", 25000, 0xFFAA00, "\u0417\u0435\u043b\u044c\u0435 \u043f\u043e\u0431\u0435\u0434\u0438\u0442\u0435\u043b\u044f");
    }

    private static void buildMisc() {
        AutoBuyCatalog.item("\u041e\u0442\u043c\u044b\u0447\u043a\u0430 \u043a \u0441\u0444\u0435\u0440\u0430\u043c", AutoBuyItemCategory.MISC, 50000, Items.TRIPWIRE_HOOK, "\u041e\u0442\u043c\u044b\u0447\u043a\u0430 \u043a \u0421\u0444\u0435\u0440\u0430\u043c", "\u041e\u0442\u043c\u044b\u0447\u043a\u0430");
        AutoBuyCatalog.item("\u0427\u0430\u0440\u043a\u0430", AutoBuyItemCategory.MISC, 25000, Items.ENCHANTED_GOLDEN_APPLE, "\u0417\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u043d\u043e\u0435 \u0437\u043e\u043b\u043e\u0442\u043e\u0435 \u044f\u0431\u043b\u043e\u043a\u043e");
        AutoBuyCatalog.item("\u041c\u0430\u044f\u043a", AutoBuyItemCategory.MISC, 80000, Items.BEACON, "\u0417\u0430\u0433\u0430\u0434\u043e\u0447\u043d\u044b\u0439 \u043c\u0430\u044f\u043a");
        AutoBuyCatalog.item("\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u043f\u043e\u043b\u0451\u0442\u0430", AutoBuyItemCategory.MISC, 60000, Items.FEATHER, "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u043f\u043e\u043b\u0435\u0442\u0430");
        AutoBuyCatalog.item("\u041d\u0435\u0437\u0435\u0440\u0438\u0442\u043e\u0432\u044b\u0439 \u0441\u043b\u0438\u0442\u043e\u043a", AutoBuyItemCategory.MISC, 3000, Items.NETHERITE_INGOT, new String[0]);
        AutoBuyCatalog.item("\u0428\u0430\u043b\u043a\u0435\u0440", AutoBuyItemCategory.MISC, 20000, Items.SHULKER_BOX, "\u0428\u0430\u043b\u043a\u0435\u0440\u043e\u0432\u044b\u0439 \u044f\u0449\u0438\u043a");
        AutoBuyCatalog.item("\u042f\u0432\u043d\u0430\u044f \u041f\u044b\u043b\u044c", AutoBuyItemCategory.MISC, 15000, Items.SUGAR, "\u042f\u0432\u043d\u0430\u044f \u043f\u044b\u043b\u044c");
        AutoBuyCatalog.item("\u0414\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u044f", AutoBuyItemCategory.MISC, 15000, Items.ENDER_EYE, new String[0]);
        AutoBuyCatalog.item("\u0422\u0440\u0430\u043f\u043a\u0430", AutoBuyItemCategory.MISC, 40000, Items.NETHERITE_SCRAP, new String[0]);
        AutoBuyCatalog.item("\u041f\u043b\u0430\u0441\u0442", AutoBuyItemCategory.MISC, 30000, Items.DRIED_KELP, new String[0]);
        AutoBuyCatalog.item("\u041e\u043f\u044b\u0442 15", AutoBuyItemCategory.MISC, 5000, Items.EXPERIENCE_BOTTLE, "\u041f\u0443\u0437\u044b\u0440\u0435\u043a \u043e\u043f\u044b\u0442\u0430 [15 \u0443\u0440]", "\u041f\u0443\u0437\u044b\u0440\u0451\u043a \u043e\u043f\u044b\u0442\u0430 [15 \u0443\u0440]");
        AutoBuyCatalog.item("\u041e\u043f\u044b\u0442 30", AutoBuyItemCategory.MISC, 10000, Items.EXPERIENCE_BOTTLE, "\u041f\u0443\u0437\u044b\u0440\u0435\u043a \u043e\u043f\u044b\u0442\u0430 [30 \u0443\u0440]", "\u041f\u0443\u0437\u044b\u0440\u0451\u043a \u043e\u043f\u044b\u0442\u0430 [30 \u0423\u0440.]");
        AutoBuyCatalog.item("\u041e\u043f\u044b\u0442 50", AutoBuyItemCategory.MISC, 20000, Items.EXPERIENCE_BOTTLE, "\u041f\u0443\u0437\u044b\u0440\u0435\u043a \u043e\u043f\u044b\u0442\u0430 [50 \u0443\u0440]");
        AutoBuyCatalog.item("\u0412\u0430\u0439\u0442", AutoBuyItemCategory.MISC, 25000, Items.TNT, "TNT - TIER WHITE", "TNT WHITE");
        AutoBuyCatalog.item("\u0411\u043b\u0435\u043a", AutoBuyItemCategory.MISC, 40000, Items.TNT, "TNT - TIER BLACK", "TNT BLACK");
        AutoBuyCatalog.item("\u0422\u043e\u0442\u0435\u043c \u0431\u0435\u0441\u0441\u043c\u0435\u0440\u0442\u0438\u044f", AutoBuyItemCategory.MISC, 5000, Items.TOTEM_OF_UNDYING, new String[0]);
        AutoBuyCatalog.item("\u042d\u043b\u0438\u0442\u0440\u044b", AutoBuyItemCategory.MISC, 50000, Items.ELYTRA, new String[0]);
        AutoBuyCatalog.item("\u042d\u043d\u0434\u0435\u0440 \u0436\u0435\u043c\u0447\u0443\u0433", AutoBuyItemCategory.MISC, 500, Items.ENDER_PEARL, "\u042d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u0443\u0433");
        AutoBuyCatalog.item("\u0417\u043e\u043b\u043e\u0442\u043e\u0435 \u044f\u0431\u043b\u043e\u043a\u043e", AutoBuyItemCategory.MISC, 1000, Items.GOLDEN_APPLE, new String[0]);
        AutoBuyCatalog.item("\u0421\u043f\u0430\u0432\u043d\u0435\u0440", AutoBuyItemCategory.MISC, 100000, Items.SPAWNER, new String[0]);
        AutoBuyCatalog.item("\u041d\u0435\u0437\u0435\u0440\u0438\u0442\u043e\u0432\u044b\u0439 \u0431\u043b\u043e\u043a", AutoBuyItemCategory.MISC, 25000, Items.NETHERITE_BLOCK, new String[0]);
        AutoBuyCatalog.item("\u0417\u0430\u0440\u044f\u0434 \u0432\u0435\u0442\u0440\u0430", AutoBuyItemCategory.MISC, 5000, Items.WIND_CHARGE, new String[0]);
    }

    private static void buildHolyWorld() {
        AutoBuyCatalog.hw("\u0428\u043b\u0435\u043c Infinity", 200000, Items.NETHERITE_HELMET, new String[0]);
        AutoBuyCatalog.hw("\u041d\u0430\u0433\u0440\u0443\u0434\u043d\u0438\u043a Infinity", 300000, Items.NETHERITE_CHESTPLATE, new String[0]);
        AutoBuyCatalog.hw("\u041f\u043e\u043d\u043e\u0436\u0438 Infinity", 250000, Items.NETHERITE_LEGGINGS, new String[0]);
        AutoBuyCatalog.hw("\u0411\u043e\u0442\u0438\u043d\u043a\u0438 Infinity", 200000, Items.NETHERITE_BOOTS, new String[0]);
        AutoBuyCatalog.hw("\u0428\u043b\u0435\u043c Eternity", 120000, Items.NETHERITE_HELMET, new String[0]);
        AutoBuyCatalog.hw("\u041d\u0430\u0433\u0440\u0443\u0434\u043d\u0438\u043a Eternity", 180000, Items.NETHERITE_CHESTPLATE, new String[0]);
        AutoBuyCatalog.hw("\u0428\u0442\u0430\u043d\u044b Eternity", 150000, Items.NETHERITE_LEGGINGS, "\u041f\u043e\u043d\u043e\u0436\u0438 Eternity");
        AutoBuyCatalog.hw("\u0411\u043e\u0442\u0438\u043d\u043a\u0438 Eternity", 120000, Items.NETHERITE_BOOTS, new String[0]);
        AutoBuyCatalog.hw("\u0428\u043b\u0435\u043c \u0441\u043e\u043b\u043d\u0446\u0430", 100000, Items.GOLDEN_HELMET, new String[0]);
        AutoBuyCatalog.hw("\u0411\u0440\u043e\u043d\u0435\u0432\u0430\u044f \u044d\u043b\u0438\u0442\u0440\u0430", 250000, Items.ELYTRA, new String[0]);
        AutoBuyCatalog.hw("\u041c\u0435\u0447 Eternity", 200000, Items.NETHERITE_SWORD, new String[0]);
        AutoBuyCatalog.hw("\u041a\u0438\u0440\u043a\u0430 Eternity", 150000, Items.NETHERITE_PICKAXE, new String[0]);
        AutoBuyCatalog.hw("\u0410\u0440\u0431\u0430\u043b\u0435\u0442 Eternity", 100000, Items.CROSSBOW, new String[0]);
        AutoBuyCatalog.hw("\u0413\u0440\u043e\u043c\u043e\u0432\u0435\u0440\u0436\u0435\u0446", 150000, Items.TRIDENT, new String[0]);
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u0426\u0435\u0440\u0431\u0435\u0440\u0430", 100000, "Cerber");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u0424\u043b\u0435\u0448\u0430", 100000, "Flash");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u0418\u043c\u043c\u043e\u0440\u0442\u0430\u043b\u0438\u0442\u0438", 100000, "\u0421\u0444\u0435\u0440\u0430 \u026a\u1d0d\u1d0d\u1d0f\u0280\u1d1b\u1d00\u029f\u026a\u1d1b\u028f", "Immortal");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u0410\u0440\u043c\u043e\u0440\u0442\u0430\u043b\u0438\u0442\u0438", 100000, "\u0421\u0444\u0435\u0440\u0430 \u1d00\u0280\u1d0d\u1d0f\u0280\u1d1b\u1d00\u029f\u026a\u1d1b\u028f", "Armortality");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u043d\u0430 \u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c III", 80000, "\u0421\u0444\u0435\u0440\u0430 \u043d\u0430 \u0441\u043a\u043e\u0440\u043e\u0441\u0442\u044c 3", "Speed3");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 Eternity", 100000, "Eternity");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 Stinger", 100000, "Stinger");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u043d\u0430 \u0431\u0440\u043e\u043d\u044f III \u0441\u043a\u043e\u0440\u043e\u0441\u0442\u044c II", 90000, "\u0421\u0444\u0435\u0440\u0430 \u043d\u0430 \u0431\u0440\u043e\u043d\u044f 3", "Mythical3");
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u043d\u0430 \u0443\u0440\u043e\u043d II \u0431\u0440\u043e\u043d\u044f III", 90000, new String[0]);
        AutoBuyCatalog.hwSphere("\u0421\u0444\u0435\u0440\u0430 \u043d\u0430 \u0431\u0440\u043e\u043d\u044f II \u0443\u0440\u043e\u043d III", 90000, new String[0]);
        AutoBuyCatalog.hw("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d Stinger", 120000, Items.TOTEM_OF_UNDYING, new String[0]);
        AutoBuyCatalog.hw("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d Infinity", 150000, Items.TOTEM_OF_UNDYING, new String[0]);
        AutoBuyCatalog.hw("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d Eternity", 130000, Items.TOTEM_OF_UNDYING, new String[0]);
        AutoBuyCatalog.hw("\u041b\u0435\u0433\u0435\u043d\u0434\u0430\u0440\u043d\u044b\u0439 \u0442\u0430\u043b\u0438\u0441\u043c\u0430\u043d", 100000, Items.TOTEM_OF_UNDYING, new String[0]);
        AutoBuyCatalog.hw("\u041f\u0443\u0437\u044b\u0440\u0435\u043a \u0441 15 \u0443\u0440\u043e\u0432\u043d\u0435\u043c", 5000, Items.EXPERIENCE_BOTTLE, "15");
        AutoBuyCatalog.hw("\u041f\u0443\u0437\u044b\u0440\u0435\u043a \u0441 50 \u0443\u0440\u043e\u0432\u043d\u0435\u043c", 25000, Items.EXPERIENCE_BOTTLE, "50");
        AutoBuyCatalog.hw("\u041f\u0443\u0437\u044b\u0440\u0435\u043a \u0441 100 \u0443\u0440\u043e\u0432\u043d\u0435\u043c", 80000, Items.EXPERIENCE_BOTTLE, "100");
        AutoBuyCatalog.hw("\u041e\u0431\u044b\u0447\u043d\u044b\u0439 \u043f\u0443\u0437\u044b\u0440\u0435\u043a \u043e\u043f\u044b\u0442\u0430", 1000, Items.EXPERIENCE_BOTTLE, "\u043e\u043f\u044b\u0442");
        AutoBuyCatalog.hw("\u0420\u044e\u043a\u0437\u0430\u043a I \u0443\u0440\u043e\u0432\u0435\u043d\u044c", 30000, Items.PINK_SHULKER_BOX, "\u0440\u044e\u043a\u0437\u0430\u043a 1 \u0443\u0440\u043e\u0432\u0435\u043d\u044c");
        AutoBuyCatalog.hw("\u0420\u044e\u043a\u0437\u0430\u043a II \u0443\u0440\u043e\u0432\u0435\u043d\u044c", 50000, Items.LIGHT_BLUE_SHULKER_BOX, "\u0440\u044e\u043a\u0437\u0430\u043a 2 \u0443\u0440\u043e\u0432\u0435\u043d\u044c");
        AutoBuyCatalog.hw("\u0420\u044e\u043a\u0437\u0430\u043a III \u0443\u0440\u043e\u0432\u0435\u043d\u044c", 80000, Items.RED_SHULKER_BOX, "\u0440\u044e\u043a\u0437\u0430\u043a 3 \u0443\u0440\u043e\u0432\u0435\u043d\u044c");
        AutoBuyCatalog.hw("\u0420\u044e\u043a\u0437\u0430\u043a IV \u0443\u0440\u043e\u0432\u0435\u043d\u044c", 120000, Items.MAGENTA_SHULKER_BOX, "\u0440\u044e\u043a\u0437\u0430\u043a 4 \u0443\u0440\u043e\u0432\u0435\u043d\u044c");
        AutoBuyCatalog.hw("\u0420\u044e\u043a\u0437\u0430\u043a Infinity", 200000, Items.LIME_SHULKER_BOX, "\u0440\u044e\u043a\u0437\u0430\u043a infinity");
        AutoBuyCatalog.hw("\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0442\u0440\u0430\u043f\u043a\u0430", 40000, Items.PRISMARINE_SHARD, new String[0]);
        AutoBuyCatalog.hw("\u0421\u0442\u0430\u043d", 35000, Items.NETHER_STAR, new String[0]);
        AutoBuyCatalog.hw("\u0412\u0437\u0440\u044b\u0432\u043d\u0430\u044f \u0448\u0442\u0443\u0447\u043a\u0430", 20000, Items.FIRE_CHARGE, new String[0]);
        AutoBuyCatalog.hw("\u041a\u043e\u043c \u0441\u043d\u0435\u0433\u0430", 15000, Items.SNOWBALL, new String[0]);
        AutoBuyCatalog.hw("\u0420\u0443\u043d\u0430 \u00ab\u0411\u0435\u0441\u0441\u043c\u0435\u0440\u0442\u0438\u0435\u00bb", 50000, Items.ORANGE_DYE, "\u0411\u0435\u0441\u0441\u043c\u0435\u0440\u0442\u0438\u0435", "\u0420\u0443\u043d\u0430 \u0411\u0435\u0441\u0441\u043c\u0435\u0440\u0442\u0438\u0435");
        AutoBuyCatalog.hwPotion("\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u043d\u043e\u0435 \u0437\u0435\u043b\u044c\u0435 \u0441\u0438\u043b\u044b", 20000, 0xFF5500, new String[0]);
        AutoBuyCatalog.hwPotion("\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u043d\u043e\u0435 \u0437\u0435\u043b\u044c\u0435 \u0441\u043a\u043e\u0440\u043e\u0441\u0442\u0438", 20000, 0x33AAFF, new String[0]);
        AutoBuyCatalog.hwPotion("\u0417\u0435\u043b\u044c\u0435 \u0438\u0441\u0446\u0435\u043b\u0435\u043d\u0438\u044f", 15000, 0xFF0000, "\u0417\u0435\u043b\u044c\u0435 \u0438\u0441\u0446\u0435\u043b\u0435\u043d\u0438\u0435");
        AutoBuyCatalog.hwPotion("\u0417\u0435\u043b\u044c\u0435 \u0447\u0435\u0440\u0435\u043f\u0430\u0448\u044c\u0435\u0439 \u043c\u043e\u0449\u0438", 18000, 8369336, new String[0]);
        AutoBuyCatalog.hwPotion("\u0417\u0435\u043b\u044c\u0435 \u0447\u0435\u0440\u0435\u043f\u0430\u0448\u044c\u0435\u0439 \u043c\u043e\u0449\u0438 II", 25000, 8369336, new String[0]);
        AutoBuyCatalog.hw("\u041e\u0445\u043e\u0442\u043d\u0438\u043a", 40000, Items.NETHERITE_SWORD, new String[0]);
        AutoBuyCatalog.hw("\u0421\u043d\u0435\u0433\u043e\u0432\u0438\u043a", 30000, Items.SNOW_BLOCK, new String[0]);
        AutoBuyCatalog.hw("\u0418\u043b\u043b\u044e\u043c\u0438\u043d\u0430\u0442\u043e\u0440", 30000, Items.SEA_LANTERN, new String[0]);
        AutoBuyCatalog.hw("\u042d\u043d\u0434\u0435\u0440\u043c\u0435\u043d", 35000, Items.ENDER_PEARL, new String[0]);
        AutoBuyCatalog.hw("\u0410\u043d\u0442\u0438 \u0424\u0430\u043d\u0442\u043e\u043c", 25000, Items.PHANTOM_MEMBRANE, new String[0]);
        AutoBuyCatalog.hw("\u0422\u0435\u043b\u0435\u043a\u0438\u043d\u0435\u0437", 30000, Items.HONEY_BLOCK, new String[0]);
        AutoBuyCatalog.hw("\u0413\u0440\u0430\u0432\u0438\u0442\u0430\u0446\u0438\u044f", 30000, Items.FEATHER, new String[0]);
        AutoBuyCatalog.hw("\u0412\u0430\u043c\u043f\u0438\u0440\u0438\u0437\u043c", 40000, Items.WITHER_SKELETON_SKULL, new String[0]);
        AutoBuyCatalog.hw("\u0421\u043f\u0440\u0430\u0432\u0435\u0434\u043b\u0438\u0432\u043e\u0441\u0442\u044c", 35000, Items.POTION, new String[0]);
        AutoBuyCatalog.hw("\u0423\u043d\u0438\u0432\u0435\u0440\u0441\u0430\u043b\u044c\u043d\u044b\u0439 \u043a\u043b\u044e\u0447", 50000, Items.TRIPWIRE_HOOK, new String[0]);
        AutoBuyCatalog.hw("\u0424\u0430\u0440\u043c\u0435\u0440", 40000, Items.DIAMOND_SWORD, new String[0]);
        AutoBuyCatalog.hw("\u0417\u043e\u043b\u043e\u0442\u0430\u044f \u043c\u043e\u0440\u043a\u043e\u0432\u044c", 500, Items.GOLDEN_CARROT, new String[0]);
        AutoBuyCatalog.hw("\u041f\u043b\u043e\u0434 \u0445\u043e\u0440\u0443\u0441\u0430", 300, Items.CHORUS_FRUIT, new String[0]);
        AutoBuyCatalog.hw("\u0410\u0440\u0442\u0435\u0444\u0430\u043a\u0442", 80000, Items.CONDUIT, new String[0]);
        AutoBuyCatalog.hw("\u0424\u0435\u0439\u0435\u0440\u0432\u0435\u0440\u043a", 200, Items.FIREWORK_ROCKET, new String[0]);
        AutoBuyCatalog.hw("\u041f\u043e\u0440\u043e\u0445", 100, Items.GUNPOWDER, new String[0]);
        AutoBuyCatalog.hw("\u0411\u043e\u0435\u0432\u043e\u0439 \u0444\u0440\u0430\u0433\u043c\u0435\u043d\u0442", 15000, Items.PRISMARINE_CRYSTALS, new String[0]);
        AutoBuyCatalog.hw("\u0412\u0437\u0440\u044b\u0432\u0447\u0430\u0442\u043e\u0435 \u0432\u0435\u0449\u0435\u0441\u0442\u0432\u043e", 20000, Items.CLAY, new String[0]);
        AutoBuyCatalog.hw("\u0414\u0438\u043d\u0430\u043c\u0438\u0442 \u0410", 25000, Items.TNT, "\u0414\u0438\u043d\u0430\u043c\u0438\u0442 A");
        AutoBuyCatalog.hw("\u0414\u0438\u043d\u0430\u043c\u0438\u0442 B", 30000, Items.TNT, "\u0434\u0438\u043d\u0430\u043c\u0438\u0442 \u0431");
        AutoBuyCatalog.hw("\u0414\u0438\u043d\u0430\u043c\u0438\u0442 B2", 35000, Items.TNT, "\u0434\u0438\u043d\u0430\u043c\u0438\u0442 \u04312");
        AutoBuyCatalog.hw("C4 \u0412\u0437\u0420\u044b\u0412\u0447\u0410\u0442\u041a\u0430", 50000, Items.TNT, "\u04414 \u0432\u0437\u0440\u044b\u0432\u0447\u0430\u0442\u043a\u0430", "C4");
        AutoBuyCatalog.hw("\u0417\u043e\u043b\u043e\u0442\u0430\u044f \u043a\u0438\u0440\u043a\u0430 \u0414\u0436\u0435\u0439\u043a\u0430", 60000, Items.GOLDEN_PICKAXE, new String[0]);
        AutoBuyCatalog.hw("\u041e\u0441\u043a\u043e\u043b\u043e\u043a \u0441\u0444\u0435\u0440\u044b", 20000, Items.PLAYER_HEAD, new String[0]);
    }

    private static void krush(String name, int price, Item icon, String ... aliases) {
        AutoBuyCatalog.item(name, AutoBuyItemCategory.KRUSH, price, AutoBuyCatalog.namedIcon(icon, name), aliases);
    }

    private static void sphere(String name, int price) {
        AutoBuyCatalog.item(name, AutoBuyItemCategory.SPHERES, price, Items.PLAYER_HEAD, "[\u2605] " + name);
    }

    private static void talisman(String name, int price, String ... aliases) {
        AutoBuyCatalog.item(name, AutoBuyItemCategory.TALISMANS, price, Items.TOTEM_OF_UNDYING, aliases);
    }

    private static void hw(String name, int price, Item icon, String ... aliases) {
        AutoBuyCatalog.item(name, AutoBuyItemCategory.HOLYWORLD, price, icon, aliases);
    }

    private static void hwSphere(String name, int price, String ... aliases) {
        AutoBuyCatalog.item(name, AutoBuyItemCategory.HOLYWORLD, price, Items.PLAYER_HEAD, aliases);
    }

    private static void hwPotion(String name, int price, int color, String ... aliases) {
        Supplier<ItemStack> factory = () -> {
            ItemStack stack = new ItemStack((ItemConvertible)Items.POTION);
            stack.set(DataComponentTypes.CUSTOM_NAME, (Object)Text.literal((String)name).formatted(Formatting.AQUA));
            stack.set(DataComponentTypes.POTION_CONTENTS, (Object)new PotionContentsComponent(Optional.empty(), Optional.of(color), List.of(), Optional.empty()));
            return stack;
        };
        AutoBuyCatalog.addUnique(new AutoBuyItem(name, AutoBuyItemCategory.HOLYWORLD, price, factory, aliases));
    }

    private static void potion(String name, int price, int color, String ... aliases) {
        Supplier<ItemStack> factory = () -> {
            ItemStack stack = new ItemStack((ItemConvertible)Items.SPLASH_POTION);
            stack.set(DataComponentTypes.CUSTOM_NAME, (Object)Text.literal((String)name).formatted(Formatting.AQUA));
            stack.set(DataComponentTypes.POTION_CONTENTS, (Object)new PotionContentsComponent(Optional.empty(), Optional.of(color), List.of(), Optional.empty()));
            stack.set(DataComponentTypes.LORE, (Object)new LoreComponent(List.of(Text.literal((String)name))));
            return stack;
        };
        AutoBuyCatalog.addUnique(new AutoBuyItem(name, AutoBuyItemCategory.POTIONS, price, factory, aliases));
    }

    private static void item(String name, AutoBuyItemCategory cat, int price, Item icon, String ... aliases) {
        AutoBuyCatalog.addUnique(new AutoBuyItem(name, cat, price, icon, aliases));
    }

    private static void item(String name, AutoBuyItemCategory cat, int price, Supplier<ItemStack> icon, String ... aliases) {
        AutoBuyCatalog.addUnique(new AutoBuyItem(name, cat, price, icon, aliases));
    }

    private static void addUnique(AutoBuyItem item) {
        if (item == null || item.getId().isEmpty()) {
            return;
        }
        if (!SEEN_IDS.add(item.getId())) {
            return;
        }
        ITEMS.add(item);
    }

    private static Supplier<ItemStack> namedIcon(Item item, String name) {
        return () -> {
            ItemStack stack = new ItemStack((ItemConvertible)item);
            stack.set(DataComponentTypes.CUSTOM_NAME, (Object)Text.literal((String)name).formatted(new Formatting[]{Formatting.BOLD, Formatting.DARK_RED}));
            stack.set(DataComponentTypes.LORE, (Object)new LoreComponent(List.of(Text.literal((String)"[\u2605] \u041e\u0440\u0438\u0433\u0438\u043d\u0430\u043b\u044c\u043d\u044b\u0439 \u043f\u0440\u0435\u0434\u043c\u0435\u0442").formatted(Formatting.GRAY))));
            return stack;
        };
    }
}

