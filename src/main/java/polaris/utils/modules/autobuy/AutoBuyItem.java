package polaris.utils.modules.autobuy;

import java.util.Locale;
import java.util.function.Supplier;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ItemConvertible;
import polaris.utils.modules.autobuy.AuctionUtils;
import polaris.utils.modules.autobuy.catalog.AutoBuyItemCategory;

public final class AutoBuyItem {
    private final String id;
    private final String name;
    private final AutoBuyItemCategory category;
    private final Supplier<ItemStack> iconFactory;
    private final String[] matchAliases;
    private boolean enabled;
    private int buyPrice;
    private int minQty;

    public AutoBuyItem(String name, AutoBuyItemCategory category, int defaultPrice, Item iconItem) {
        this(name, category, defaultPrice, () -> new ItemStack((ItemConvertible)(iconItem != null ? iconItem : Items.BARRIER)), new String[0]);
    }

    public AutoBuyItem(String name, AutoBuyItemCategory category, int defaultPrice, Item iconItem, String ... aliases) {
        this(name, category, defaultPrice, () -> new ItemStack((ItemConvertible)(iconItem != null ? iconItem : Items.BARRIER)), aliases);
    }

    public AutoBuyItem(String name, AutoBuyItemCategory category, int defaultPrice, Supplier<ItemStack> iconFactory) {
        this(name, category, defaultPrice, iconFactory, new String[0]);
    }

    public AutoBuyItem(String name, AutoBuyItemCategory category, int defaultPrice, Supplier<ItemStack> iconFactory, String ... aliases) {
        this.name = name == null ? "" : name;
        this.id = AutoBuyItem.normalizeKey(this.name);
        this.category = category == null ? AutoBuyItemCategory.MISC : category;
        this.iconFactory = iconFactory != null ? iconFactory : () -> new ItemStack((ItemConvertible)Items.BARRIER);
        this.matchAliases = aliases == null ? new String[]{} : aliases;
        this.enabled = false;
        this.buyPrice = Math.max(1, defaultPrice);
        this.minQty = 1;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public AutoBuyItemCategory getCategory() {
        return this.category;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int getBuyPrice() {
        return this.buyPrice;
    }

    public void setBuyPrice(int buyPrice) {
        this.buyPrice = Math.max(1, buyPrice);
    }

    public int getMinQty() {
        return this.minQty;
    }

    public void setMinQty(int minQty) {
        this.minQty = Math.max(1, minQty);
    }

    public ItemStack createIcon() {
        try {
            ItemStack stack = this.iconFactory.get();
            return stack == null || stack.isEmpty() ? new ItemStack((ItemConvertible)Items.BARRIER) : stack.copy();
        }
        catch (Throwable t) {
            return new ItemStack((ItemConvertible)Items.BARRIER);
        }
    }

    public String[] getMatchAliases() {
        return this.matchAliases;
    }

    public boolean matchesName(String rawName) {
        String cleaned = AuctionUtils.cleanName(rawName);
        if (cleaned.isEmpty()) {
            return false;
        }
        String self = AuctionUtils.cleanName(this.name);
        if (!self.isEmpty() && AutoBuyItem.nameMatches(cleaned, self)) {
            return true;
        }
        for (String alias : this.matchAliases) {
            String a = AuctionUtils.cleanName(alias);
            if (a.isEmpty() || !AutoBuyItem.nameMatches(cleaned, a)) continue;
            return true;
        }
        return false;
    }

    private static boolean nameMatches(String auctionName, String catalogKey) {
        if (auctionName.isEmpty() || catalogKey.isEmpty()) {
            return false;
        }
        if (auctionName.equals(catalogKey)) {
            return true;
        }
        if (catalogKey.length() >= 8) {
            if (auctionName.contains(catalogKey)) {
                return true;
            }
            return catalogKey.contains(auctionName) && auctionName.length() >= 10;
        }
        return false;
    }

    public int matchScore(String rawName) {
        String self;
        if (!this.matchesName(rawName)) {
            return 0;
        }
        String cleaned = AuctionUtils.cleanName(rawName);
        if (cleaned.equals(self = AuctionUtils.cleanName(this.name))) {
            return 2000 + self.length();
        }
        int best = 0;
        if (!self.isEmpty() && cleaned.contains(self)) {
            best = 1000 + self.length();
        }
        for (String alias : this.matchAliases) {
            String a = AuctionUtils.cleanName(alias);
            if (a.isEmpty()) continue;
            if (cleaned.equals(a)) {
                best = Math.max(best, 2000 + a.length());
                continue;
            }
            if (!cleaned.contains(a)) continue;
            best = Math.max(best, 1000 + a.length());
        }
        return best;
    }

    public static String normalizeKey(String name) {
        if (name == null) {
            return "";
        }
        return name.replaceAll("\u00a7.", "").replaceAll("[\u2605\\[\\]\u2692\u2744\ud83c\udf79]", "").trim().toLowerCase(Locale.ROOT);
    }
}

