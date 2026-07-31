package polaris.utils.render.ui.gif;

import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourceReloader;
import polaris.utils.render.ui.gif.GifRenderer;

public final class MainMenuGifPreloader {
    public static final Identifier BACK_GIF = Identifier.of((String)"cataclysm", (String)"ui/back.gif");
    public static final float BACK_GIF_FPS = 30.0f;
    private static final Identifier RELOADER_ID = Identifier.of((String)"cataclysm", (String)"mainmenu_gif");
    private static final GifRenderer BACKGROUND = new GifRenderer(BACK_GIF, 30.0f);
    private static boolean registered;

    private MainMenuGifPreloader() {
    }

    public static void init() {
        if (registered) {
            return;
        }
        ResourceLoader.get((ResourceType)ResourceType.CLIENT_RESOURCES).registerReloader(RELOADER_ID, (ResourceReloader)new SimpleResourceReloader<GifRenderer.Decoded>(){

            protected GifRenderer.Decoded prepare(ResourceReloader.Store state) {
                try {
                    return BACKGROUND.decodeFrom(state.getResourceManager());
                }
                catch (Throwable t) {
                    return null;
                }
            }

            protected void apply(GifRenderer.Decoded prepared, ResourceReloader.Store state) {
                if (prepared == null) {
                    BACKGROUND.markFailed("Failed to decode main menu GIF during resource reload");
                    return;
                }
                BACKGROUND.applyDecoded(prepared);
            }
        });
        registered = true;
    }

    public static GifRenderer background() {
        return BACKGROUND;
    }
}

