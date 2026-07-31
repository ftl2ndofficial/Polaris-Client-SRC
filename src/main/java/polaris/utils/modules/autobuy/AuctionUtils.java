package polaris.utils.modules.autobuy;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

public final class AuctionUtils {
    private static final Pattern PRICE_DOLLAR = Pattern.compile("\\$\\s*([\\d][\\d\\s,.]*)");
    private static final Pattern PRICE_LABELED = Pattern.compile("(?iu)(?:\u0446\u0435\u043d\u0430|price|\u0441\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c|\u043a\u0443\u043f\u0438\u0442\u044c\\s+\u0437\u0430)\\s*[:\uff1a]?\\s*\\$?\\s*([\\d][\\d\\s,.]*)");
    private static final Pattern PRICE_CURRENCY = Pattern.compile("([\\d][\\d\\s,.]*)\\s*[\u00a4$]");
    private static final Pattern DIGITS = Pattern.compile("([\\d][\\d\\s,.]{1,})");

    private AuctionUtils() {
    }

    public static boolean isAuctionTitle(String title) {
        if (title == null || title.isEmpty()) {
            return false;
        }
        String t = AuctionUtils.stripColors(title).toLowerCase(Locale.ROOT);
        return t.contains("\u0430\u0443\u043a\u0446\u0438\u043e\u043d") || t.contains("auction") || t.contains("\u043f\u043e\u0438\u0441\u043a") || t.contains("search") || t.contains("ah ") || t.startsWith("ah") || t.contains("ah-") || t.contains("ah:") || t.contains("market") || t.contains("\u0440\u044b\u043d\u043e\u043a") || t.contains("\u043b\u043e\u0442") || t.contains("listings");
    }

    public static boolean isSearchTitle(String title) {
        if (title == null || title.isEmpty()) {
            return false;
        }
        String t = AuctionUtils.stripColors(title).toLowerCase(Locale.ROOT);
        return t.contains("\u043f\u043e\u0438\u0441\u043a") || t.contains("search") || t.contains("\u0440\u0435\u0437\u0443\u043b\u044c\u0442\u0430\u0442") || t.contains("result") || t.contains("\u043d\u0430\u0439\u0442\u0438") || t.contains("filter");
    }

    public static boolean isConfirmTitle(String title) {
        if (title == null || title.isEmpty()) {
            return false;
        }
        String t = AuctionUtils.stripColors(title).toLowerCase(Locale.ROOT);
        return t.contains("\u043f\u043e\u0434\u043e\u0437\u0440\u0438\u0442\u0435\u043b\u044c\u043d") || t.contains("\u043f\u043e\u0434\u0442\u0432\u0435\u0440") || t.contains("suspicious") || t.contains("confirm") || t.contains("\u043f\u043e\u043a\u0443\u043f\u043a");
    }

    public static int getPrice(ItemStack stack) {
        String name;
        if (stack == null || stack.isEmpty()) {
            return -1;
        }
        LoreComponent lore = (LoreComponent)stack.get(DataComponentTypes.LORE);
        if (lore != null) {
            int v;
            String found;
            String s;
            for (Text line : lore.comp_2400()) {
                s = line.getString();
                if (s == null || s.isEmpty() || !s.contains("$") && !s.contains("\u00a4") && s.indexOf(164) < 0) continue;
                int p = AuctionUtils.parseDigitsOnly(s);
                if (p > 0) {
                    return p;
                }
                found = AuctionUtils.extractPriceString(s);
                v = AuctionUtils.parsePrice(found);
                if (v <= 0) continue;
                return v;
            }
            for (Text line : lore.comp_2400()) {
                String lower;
                s = line.getString();
                if (s == null || s.isEmpty() || !(lower = s.toLowerCase(Locale.ROOT)).contains("\u0446\u0435\u043d\u0430") && !lower.contains("price") && !lower.contains("\u0441\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c") && !lower.contains("\u043a\u0443\u043f\u0438\u0442\u044c")) continue;
                found = AuctionUtils.extractPriceString(s);
                v = AuctionUtils.parsePrice(found);
                if (v > 0) {
                    return v;
                }
                int p = AuctionUtils.parseDigitsOnly(s);
                if (p <= 0) continue;
                return p;
            }
        }
        if ((name = stack.getName().getString()) != null && (name.contains("$") || name.contains("\u00a4"))) {
            int p = AuctionUtils.parseDigitsOnly(name);
            if (p > 0) {
                return p;
            }
            return AuctionUtils.parsePrice(AuctionUtils.extractPriceString(name));
        }
        return -1;
    }

    private static int parseDigitsOnly(String text) {
        if (text == null || text.isEmpty()) {
            return -1;
        }
        String digits = text.replaceAll("[^0-9]", "");
        if (digits.isEmpty() || digits.length() > 12) {
            return -1;
        }
        try {
            long v = Long.parseLong(digits);
            if (v <= 0L || v > Integer.MAX_VALUE) {
                return v > Integer.MAX_VALUE ? Integer.MAX_VALUE : -1;
            }
            return (int)v;
        }
        catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String extractPriceString(String text) {
        String d;
        if (text == null || text.isEmpty()) {
            return null;
        }
        Matcher m = PRICE_DOLLAR.matcher(text);
        if (m.find()) {
            return m.group(1);
        }
        m = PRICE_LABELED.matcher(text);
        if (m.find()) {
            return m.group(1);
        }
        m = PRICE_CURRENCY.matcher(text);
        if (m.find()) {
            return m.group(1);
        }
        if ((text.contains("$") || text.contains("\u00a4") || text.toLowerCase(Locale.ROOT).contains("\u0446\u0435\u043d\u0430")) && (m = DIGITS.matcher(text)).find() && (d = m.group(1).replaceAll("[\\s,.]", "")).length() >= 2) {
            return m.group(1);
        }
        return null;
    }

    public static int parsePrice(String raw) {
        if (raw == null || raw.isEmpty()) {
            return -1;
        }
        try {
            String clean = raw.replaceAll("[\\s,.$\u00a4]", "").trim();
            if (clean.isEmpty()) {
                return -1;
            }
            long v = Long.parseLong(clean);
            if (v > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (v <= 0L) {
                return -1;
            }
            return (int)v;
        }
        catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String cleanName(String raw) {
        if (raw == null) {
            return "";
        }
        String s = AuctionUtils.stripColors(raw).replace('\u00a0', ' ').replaceAll("\\$[\\d\\s,.]+", "").replaceAll("[\u2605\u2692\u2744\ud83c\udf79\\[\\]]", "").trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
        if (s.startsWith("+")) {
            s = s.substring(1).trim();
        }
        return s;
    }

    public static String stripColors(String raw) {
        if (raw == null) {
            return "";
        }
        return raw.replaceAll("\u00a7.", "").replaceAll("\\u00a7.", "");
    }

    public static int unitPrice(int lotPrice, int count) {
        if (lotPrice <= 0) {
            return -1;
        }
        int c = Math.max(1, count);
        return lotPrice / c;
    }

    public static boolean isArmorItem(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        if (stack.isOf(Items.ELYTRA)) {
            return false;
        }
        if (stack.isIn(ItemTags.HEAD_ARMOR) || stack.isIn(ItemTags.CHEST_ARMOR) || stack.isIn(ItemTags.LEG_ARMOR) || stack.isIn(ItemTags.FOOT_ARMOR)) {
            return true;
        }
        EquippableComponent equippable = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
        return equippable != null && stack.getItem() != Items.ELYTRA && (stack.isOf(Items.NETHERITE_HELMET) || stack.isOf(Items.NETHERITE_CHESTPLATE) || stack.isOf(Items.NETHERITE_LEGGINGS) || stack.isOf(Items.NETHERITE_BOOTS) || stack.isOf(Items.DIAMOND_HELMET) || stack.isOf(Items.DIAMOND_CHESTPLATE) || stack.isOf(Items.DIAMOND_LEGGINGS) || stack.isOf(Items.DIAMOND_BOOTS) || stack.isOf(Items.IRON_HELMET) || stack.isOf(Items.IRON_CHESTPLATE) || stack.isOf(Items.IRON_LEGGINGS) || stack.isOf(Items.IRON_BOOTS) || stack.isOf(Items.GOLDEN_HELMET) || stack.isOf(Items.GOLDEN_CHESTPLATE) || stack.isOf(Items.GOLDEN_LEGGINGS) || stack.isOf(Items.GOLDEN_BOOTS) || stack.isOf(Items.CHAINMAIL_HELMET) || stack.isOf(Items.CHAINMAIL_CHESTPLATE) || stack.isOf(Items.CHAINMAIL_LEGGINGS) || stack.isOf(Items.CHAINMAIL_BOOTS) || stack.isOf(Items.LEATHER_HELMET) || stack.isOf(Items.LEATHER_CHESTPLATE) || stack.isOf(Items.LEATHER_LEGGINGS) || stack.isOf(Items.LEATHER_BOOTS) || stack.isOf(Items.TURTLE_HELMET));
    }
}

