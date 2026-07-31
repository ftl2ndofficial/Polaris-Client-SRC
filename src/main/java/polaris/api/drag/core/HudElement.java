package polaris.api.drag.core;

import net.minecraft.client.gui.Click;

public interface HudElement {
    public void render();

    default public boolean mouseClicked(Click event, boolean doubled) {
        return false;
    }
}

