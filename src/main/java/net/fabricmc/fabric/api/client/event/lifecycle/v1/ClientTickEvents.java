package net.fabricmc.fabric.api.client.event.lifecycle.v1;

import net.minecraft.client.MinecraftClient;

public final class ClientTickEvents {
    @FunctionalInterface
    public interface StartTick {
        void onStartTick(MinecraftClient client);
    }

    @FunctionalInterface
    public interface EndTick {
        void onEndTick(MinecraftClient client);
    }

    public static final class SimpleEvent<T> {
        public void register(T listener) {}
    }

    public static final SimpleEvent<StartTick> START_CLIENT_TICK = new SimpleEvent<>();
    public static final SimpleEvent<EndTick> END_CLIENT_TICK = new SimpleEvent<>();
}
