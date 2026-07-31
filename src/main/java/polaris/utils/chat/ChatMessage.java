package polaris.utils.chat;

import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;

public final class ChatMessage {
    private ChatMessage() {
    }

    public static MutableText brandmessage() {
        return Text.literal((String)"[Polaris] ");
    }

    public static void brandmessage(String message) {
        ChatMessage.brandmessage((Text)Text.literal((String)message));
    }

    public static void brandmessage(Text message) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && message != null) {
            mc.player.sendMessage((Text)ChatMessage.brandmessage().append(message), false);
        }
    }
}

