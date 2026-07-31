package polaris.utils.string.chat;

import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import polaris.utils.string.chat.helper.TextHelper;

public final class ChatMessage {
    private ChatMessage() {
    }

    public static MutableText brandmessage() {
        return (MutableText)TextHelper.applyPredefinedGradient("Polaris", "black_light_purple", true);
    }

    public static MutableText blockesp() {
        return (MutableText)TextHelper.applyPredefinedGradient("Block Esp", "black_light_purple", true);
    }

    public static MutableText autobuy() {
        return (MutableText)TextHelper.applyPredefinedGradient("Auto Buy", "black_light_purple", true);
    }

    public static MutableText autobuiparcer() {
        return (MutableText)TextHelper.applyPredefinedGradient("Parce price", "black_light_purple", true);
    }

    public static void brandmessage(String message) {
        ChatMessage.brandmessage((Text)Text.literal((String)(message == null ? "" : message)));
    }

    public static void brandmessage(Text message) {
        ChatMessage.prefixed("Polaris -> ", (Text)(message == null ? Text.empty() : message));
    }

    public static void trackerMessage(Text message) {
        ChatMessage.brandmessage(message);
    }

    public static void autobuymessage(String message) {
        ChatMessage.prefixed("AutoBuy -> ", (Text)Text.literal((String)(message == null ? "" : message)));
    }

    public static void autobuymessageSuccess(String message) {
        ChatMessage.prefixed("AutoBuy -> ", (Text)Text.literal((String)(message == null ? "" : message)).setStyle(Style.EMPTY.withColor(Formatting.GREEN)));
    }

    public static void autobuymessageError(String message) {
        ChatMessage.prefixed("AutoBuy -> ", (Text)Text.literal((String)(message == null ? "" : message)).setStyle(Style.EMPTY.withColor(Formatting.RED)));
    }

    public static void autobuymessageWarning(String message) {
        ChatMessage.prefixed("AutoBuy -> ", (Text)Text.literal((String)(message == null ? "" : message)).setStyle(Style.EMPTY.withColor(Formatting.YELLOW)));
    }

    public static void ancientmessage(String message) {
        ChatMessage.prefixed("Ancient Xray -> ", (Text)Text.literal((String)(message == null ? "" : message)));
    }

    public static void helpmessage(String message) {
        ChatMessage.prefixed("Help -> ", (Text)Text.literal((String)(message == null ? "" : message)));
    }

    public static void swapmessage(String message) {
        ChatMessage.prefixed("AutoSwap -> ", (Text)Text.literal((String)(message == null ? "" : message)));
    }

    private static void prefixed(String prefixText, Text message) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null) {
            return;
        }
        if (!mc.isOnThread()) {
            mc.execute(() -> ChatMessage.prefixed(prefixText, message));
            return;
        }
        if (mc.player != null) {
            Text prefix = TextHelper.applyPredefinedGradient(prefixText, "black_light_purple", true);
            mc.player.sendMessage((Text)prefix.copy().append(message), false);
        }
    }
}

