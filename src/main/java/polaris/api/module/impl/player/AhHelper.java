package polaris.api.module.impl.player;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.StringHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;
import org.lwjgl.glfw.GLFW;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.HandledScreenEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.bind.InputType;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.chat.ChatMessage;
import polaris.utils.modules.auction.AuctionFilterUtil;
import polaris.utils.network.Network;

public final class AhHelper
extends Module {
    private static final Pattern CYRILLIC = Pattern.compile("[\u0410-\u042f\u0430-\u044f\u0401\u0451]+");
    private final ColorSetting cheapColor = this.register(new ColorSetting("Cheap Color", "Cheapest lot highlight.", new Color(64, 255, 64, 140)));
    private final ColorSetting goodColor = this.register(new ColorSetting("Good Color", "Second-best / good lot highlight.", new Color(255, 255, 64, 140)));
    private final ModeSetting serverMode = this.register(new ModeSetting("Server", "Auction server mode.", "Auto", "Auto", "HolyWorld", "FunTime"));
    private final BooleanSetting autoConfirm = this.register(new BooleanSetting("Auto Confirm", "Auto /ah sell auto confirm (FunTime).", true));
    private final ModeSetting priceFind = this.register(new ModeSetting("Price Find", "How to resolve sell price.", "Auto Sell", "Auto Sell", "Search"));
    private final NumberSetting discount = this.register(new NumberSetting("Discount", "Sell price multiplier from found lot.", 0.95, 0.1, 1.0, 0.01));
    private final BindSetting sellBind = this.register(new BindSetting("Sell Bind", "Find price and list held item.", KeyBind.NONE));
    private State state = State.IDLE;
    private ItemStack heldCopy = ItemStack.EMPTY;
    private String searchQuery = "";
    private long sellPrice = -1L;
    private int priceIndex = 1;
    private long phaseStartMs;
    private long lastActionMs;
    private boolean lastSellPressed;

    public AhHelper() {
        super("AH Helper", "Highlights cheap auction lots and helps sell.", ModuleCategory.PLAYER);
        this.autoConfirm.visibleWhen(this::isFunTimeLike);
        this.priceFind.visibleWhen(this::isFunTimeLike);
        this.sellBind.visibleWhen(() -> true);
    }

    @Override
    protected void onEnable() {
        this.resetFlow();
    }

    @Override
    protected void onDisable() {
        this.resetFlow();
    }

    @SubscribeEvent
    private void onTick(TickEvent.Pre event) {
        if (AhHelper.mc.player == null || mc.getNetworkHandler() == null) {
            return;
        }
        boolean pressed = this.isBindDown((KeyBind)this.sellBind.getValue());
        if (pressed && !this.lastSellPressed && this.state == State.IDLE) {
            this.startSellFlow();
        }
        this.lastSellPressed = pressed;
        switch (this.state.ordinal()) {
            case 1: {
                this.pollSearchPrice();
                break;
            }
            case 2: {
                this.pollSell();
                break;
            }
        }
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        Packet<?> packet2;
        if (!event.isReceive() || !((packet2 = event.getPacket()) instanceof GameMessageS2CPacket)) {
            return;
        }
        GameMessageS2CPacket packet = (GameMessageS2CPacket)packet2;
        if (!((Boolean)this.autoConfirm.getValue()).booleanValue() && this.state != State.WAIT_CONFIRM) {
            return;
        }
        if (!this.isFunTimeLike()) {
            return;
        }
        String msg = packet.comp_763().getString();
        if (msg != null && msg.startsWith("\u25b6 \u0412\u0432\u0435\u0434\u0438\u0442\u0435 /ah sell auto confirm,")) {
            if (mc.getNetworkHandler() != null) {
                mc.getNetworkHandler().sendChatCommand("ah sell auto confirm");
            }
            this.state = State.IDLE;
        }
    }

    @SubscribeEvent
    private void onHandledScreen(HandledScreenEvent event) {
        String lower;
        GenericContainerScreen screen;
        block9: {
            block8: {
                if (!event.isSlotsBackground() || event.getGraphics() == null) {
                    return;
                }
                Screen screen2 = AhHelper.mc.currentScreen;
                if (!(screen2 instanceof GenericContainerScreen)) break block8;
                screen = (GenericContainerScreen)screen2;
                if (AhHelper.mc.player != null) break block9;
            }
            return;
        }
        String title = screen.getTitle().getString();
        if (!AhHelper.isAuctionScreen(title, lower = title.toLowerCase(Locale.ROOT))) {
            return;
        }
        ArrayList<PricedSlot> lots = new ArrayList<PricedSlot>();
        int limit = Math.min(45, ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size());
        for (int i = 0; i < limit; ++i) {
            int price;
            Slot slot = ((GenericContainerScreenHandler)screen.getScreenHandler()).getSlot(i);
            if (!slot.hasStack() || (price = AuctionFilterUtil.getPrice(slot.getStack())) <= 0 || AhHelper.loreBlocksPartial(slot.getStack())) continue;
            lots.add(new PricedSlot(slot, price, price / Math.max(1, slot.getStack().getCount())));
        }
        if (lots.isEmpty()) {
            return;
        }
        lots.sort(Comparator.comparingInt(PricedSlot::unitPrice));
        PricedSlot cheap = (PricedSlot)lots.get(0);
        PricedSlot good = lots.size() > 1 ? (PricedSlot)lots.get(1) : null;
        DrawContext g = event.getGraphics();
        this.fillSlot(g, cheap.slot, this.cheapColor.getValue().getRGB());
        if (good != null && good.slot != cheap.slot) {
            this.fillSlot(g, good.slot, this.goodColor.getValue().getRGB());
        }
    }

    private void startSellFlow() {
        if (AhHelper.mc.player == null || mc.getNetworkHandler() == null) {
            return;
        }
        ItemStack hand = AhHelper.mc.player.getMainHandStack();
        if (hand.isEmpty()) {
            ChatMessage.brandmessage("\u0412\u043e\u0437\u044c\u043c\u0438 \u043f\u0440\u0435\u0434\u043c\u0435\u0442 \u0432 \u0440\u0443\u043a\u0443");
            return;
        }
        this.heldCopy = hand.copy();
        this.searchQuery = "";
        this.sellPrice = -1L;
        this.priceIndex = this.isHolyWorldLike() ? 2 : 1;
        this.phaseStartMs = System.currentTimeMillis();
        this.lastActionMs = 0L;
        if (this.isFunTimeLike()) {
            if (this.priceFind.is("Auto Sell")) {
                mc.getNetworkHandler().sendChatCommand("ah sell auto");
                this.state = State.WAIT_CONFIRM;
            } else {
                mc.getNetworkHandler().sendChatCommand("ah search");
                this.state = State.WAIT_SEARCH;
            }
        } else if (this.isHolyWorldLike()) {
            this.searchQuery = this.extractSearchName(this.heldCopy);
            if (this.searchQuery.isEmpty()) {
                ChatMessage.brandmessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0438\u043c\u044f \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430 \u0434\u043b\u044f \u043f\u043e\u0438\u0441\u043a\u0430");
                this.resetFlow();
                return;
            }
            mc.getNetworkHandler().sendChatCommand("ah search " + this.searchQuery);
            this.state = State.WAIT_SEARCH;
        } else {
            this.searchQuery = this.extractSearchName(this.heldCopy);
            if (this.searchQuery.isEmpty()) {
                ChatMessage.brandmessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0438\u043c\u044f \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430");
                this.resetFlow();
                return;
            }
            mc.getNetworkHandler().sendChatCommand("ah search " + this.searchQuery);
            this.state = State.WAIT_SEARCH;
        }
    }

    private void pollSearchPrice() {
        if (System.currentTimeMillis() - this.lastActionMs < 250L) {
            return;
        }
        this.lastActionMs = System.currentTimeMillis();
        Integer price = this.findPriceFromOpenAuction();
        if (price == null) {
            if (System.currentTimeMillis() - this.phaseStartMs > 5000L) {
                ChatMessage.brandmessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043d\u0430\u0439\u0442\u0438 \u0446\u0435\u043d\u0443 \u043d\u0430 \u0430\u0443\u043a\u0446\u0438\u043e\u043d\u0435");
                this.resetFlow();
            }
            return;
        }
        this.sellPrice = Math.max(1L, (long)Math.round((float)price.intValue() * this.discount.getFloat()));
        if (AhHelper.mc.player != null && AhHelper.mc.currentScreen != null) {
            AhHelper.mc.player.closeHandledScreen();
        }
        ChatMessage.brandmessage("\u041d\u0430\u0439\u0434\u0435\u043d\u0430 \u0446\u0435\u043d\u0430: " + this.sellPrice);
        this.state = State.WAIT_SELL;
        this.phaseStartMs = System.currentTimeMillis();
        this.lastActionMs = 0L;
    }

    private void pollSell() {
        if (this.sellPrice <= 0L || mc.getNetworkHandler() == null) {
            this.resetFlow();
            return;
        }
        if (AhHelper.mc.currentScreen != null && System.currentTimeMillis() - this.phaseStartMs < 1500L) {
            return;
        }
        if (System.currentTimeMillis() - this.lastActionMs < 250L) {
            return;
        }
        this.lastActionMs = System.currentTimeMillis();
        mc.getNetworkHandler().sendChatCommand("ah sell " + this.sellPrice);
        this.resetFlow();
    }

    private Integer findPriceFromOpenAuction() {
        if (AhHelper.mc.currentScreen == null || AhHelper.mc.player == null || AhHelper.mc.player.currentScreenHandler == null) {
            return null;
        }
        ArrayList<Integer> unitPrices = new ArrayList<Integer>();
        int limit = Math.min(45, AhHelper.mc.player.currentScreenHandler.slots.size());
        for (int i = 0; i < limit; ++i) {
            int price;
            Slot slot = AhHelper.mc.player.currentScreenHandler.getSlot(i);
            ItemStack stack = slot.getStack();
            if (stack.isEmpty() || (price = AuctionFilterUtil.getPrice(stack)) <= 0 || AhHelper.loreBlocksPartial(stack)) continue;
            unitPrices.add(price / Math.max(1, stack.getCount()));
        }
        if (unitPrices.isEmpty()) {
            return null;
        }
        unitPrices.sort(Comparator.naturalOrder());
        int idx = Math.min(Math.max(0, this.priceIndex - 1), unitPrices.size() - 1);
        return (Integer)unitPrices.get(idx) * Math.max(1, this.heldCopy.getCount());
    }

    private String extractSearchName(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return "";
        }
        String custom = StringHelper.stripTextFormat((String)stack.getName().getString());
        String fromCustom = AhHelper.onlyCyrillicWords(custom);
        if (!fromCustom.isEmpty()) {
            return fromCustom;
        }
        String key = stack.getItem().getTranslationKey();
        String translated = I18n.translate((String)key, (Object[])new Object[0]);
        return AhHelper.cleanSpaces(translated);
    }

    private static String onlyCyrillicWords(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        Matcher m = CYRILLIC.matcher(s);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(m.group());
        }
        return AhHelper.cleanSpaces(sb.toString());
    }

    private static String cleanSpaces(String s) {
        return s == null ? "" : s.trim().replaceAll("\\s+", " ");
    }

    private static boolean loreBlocksPartial(ItemStack stack) {
        LoreComponent lore = (LoreComponent)stack.get(DataComponentTypes.LORE);
        if (lore == null) {
            return false;
        }
        String joined = lore.comp_2400().stream().map(c -> c.getString()).reduce("", String::concat);
        return joined.contains("\u0442\u043e\u043b\u044c\u043a\u043e \u043f\u043e\u043b\u043d\u043e\u0441\u0442\u044c\u044e.");
    }

    private static boolean isAuctionScreen(String title, String lower) {
        return title.contains("1A0") || lower.contains("\u0430\u0443\u043a\u0446\u0438\u043e\u043d") || lower.contains("auction") || lower.contains("\u043f\u043e\u0438\u0441\u043a") || lower.contains("ah");
    }

    private boolean isFunTimeLike() {
        if (this.serverMode.is("FunTime")) {
            return true;
        }
        if (this.serverMode.is("HolyWorld")) {
            return false;
        }
        return Network.isFunTime() || "CopyTime".equals(Network.getServer());
    }

    private boolean isHolyWorldLike() {
        if (this.serverMode.is("HolyWorld")) {
            return true;
        }
        if (this.serverMode.is("FunTime")) {
            return false;
        }
        return Network.isHolyWorld();
    }

    private void fillSlot(DrawContext g, Slot slot, int argb) {
        int x = slot.x;
        int y = slot.y;
        g.fill(x, y, x + 16, y + 16, argb);
    }

    private boolean isBindDown(KeyBind bind) {
        if (bind == null || !bind.isBound() || mc.getWindow() == null) {
            return false;
        }
        long handle = mc.getWindow().getHandle();
        return switch (bind.getType()) {
            default -> throw new MatchException(null, null);
            case InputType.KEYBOARD -> {
                if (GLFW.glfwGetKey((long)handle, (int)bind.getCode()) == 1) {
                    yield true;
                }
                yield false;
            }
            case InputType.MOUSE -> {
                if (GLFW.glfwGetMouseButton((long)handle, (int)bind.getCode()) == 1) {
                    yield true;
                }
                yield false;
            }
            case InputType.NONE -> false;
        };
    }

    private void resetFlow() {
        this.state = State.IDLE;
        this.heldCopy = ItemStack.EMPTY;
        this.searchQuery = "";
        this.sellPrice = -1L;
        this.priceIndex = 1;
        this.phaseStartMs = 0L;
        this.lastActionMs = 0L;
        this.lastSellPressed = false;
    }

    private static enum State {
        IDLE,
        WAIT_SEARCH,
        WAIT_SELL,
        WAIT_CONFIRM;

    }

    private record PricedSlot(Slot slot, int price, int unitPrice) {
    }
}

