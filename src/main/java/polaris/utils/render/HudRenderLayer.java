package polaris.utils.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import polaris.api.events.impl.DrawEvent;
import polaris.api.module.impl.visual.AfkCamera;
import polaris.api.module.impl.visual.Hud;
import polaris.manager.Manager;
import polaris.utils.render.LoadingVisualGuard;
import polaris.utils.render.ui.Render2D;

public final class HudRenderLayer {
    private HudRenderLayer() {
    }

    public static boolean shouldRender(MinecraftClient client) {
        if (AfkCamera.shouldHideAllHud()) {
            return false;
        }
        return client != null && client.player != null && client.world != null && client.getWindow() != null && !LoadingVisualGuard.shouldSuppressHud(client);
    }

    public static void renderGame(DrawContext graphics, float partialTick) {
        HudRenderLayer.renderGame(MinecraftClient.getInstance(), graphics, partialTick);
    }

    public static void renderGame(MinecraftClient client, DrawContext graphics, float partialTick) {
        HudRenderLayer.renderComposite(client, graphics, partialTick, DrawEvent.Layer.GAME);
    }

    public static void renderGameDrawEvents(DrawContext graphics, float partialTick) {
        HudRenderLayer.renderDrawEvent(graphics, partialTick, DrawEvent.Layer.GAME);
    }

    public static void renderGameHud(MinecraftClient client, DrawContext graphics, float partialTick) {
        HudRenderLayer.renderHudOnly(client, graphics, partialTick, DrawEvent.Layer.GAME);
    }

    public static void renderScreenBackground(MinecraftClient client, DrawContext graphics, float partialTick) {
        if (!HudRenderLayer.shouldRender(client) || client.currentScreen == null) {
            return;
        }
        HudRenderLayer.renderHudOnly(client, graphics, partialTick, DrawEvent.Layer.SCREEN_BACKGROUND);
    }

    public static void renderChatOverlay(MinecraftClient client, DrawContext graphics, float partialTick) {
        HudRenderLayer.renderHudOnly(client, graphics, partialTick, DrawEvent.Layer.CHAT_OVERLAY);
    }

    private static void renderComposite(MinecraftClient client, DrawContext graphics, float partialTick, DrawEvent.Layer hudLayer) {
        if (!HudRenderLayer.shouldRender(client)) {
            return;
        }
        HudRenderLayer.renderDrawEvent(graphics, partialTick, DrawEvent.Layer.GAME);
        HudRenderLayer.renderHudOnly(client, graphics, partialTick, hudLayer);
    }

    private static void renderHudOnly(MinecraftClient client, DrawContext graphics, float partialTick, DrawEvent.Layer layer) {
        if (!HudRenderLayer.shouldRender(client)) {
            return;
        }
        Hud hud = Hud.getInstance();
        if (hud == null || !hud.isEnabled()) {
            return;
        }
        Render2D.beginFrame(graphics);
        hud.renderHudLayer(new DrawEvent(graphics, partialTick, layer));
        Render2D.flush();
        graphics.createNewRootLayer();
    }

    private static void renderDrawEvent(DrawContext graphics, float partialTick, DrawEvent.Layer layer) {
        Render2D.beginFrame(graphics);
        Manager.postEvent(new DrawEvent(graphics, partialTick, layer));
        Render2D.flush();
        graphics.createNewRootLayer();
    }
}

