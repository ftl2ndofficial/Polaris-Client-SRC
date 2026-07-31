package polaris.screens;

import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import polaris.emotions.EmotionWheelManager;

public class EmotionWheelScreen
extends Screen {
    public EmotionWheelScreen(EmotionWheelManager manager) {
        super((Text)Text.empty());
        if (manager != null) {
            manager.openFromModule();
        }
    }

    public void render(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
        if (this.client != null) {
            this.client.setScreen(null);
        }
    }

    public boolean shouldPause() {
        return false;
    }
}

