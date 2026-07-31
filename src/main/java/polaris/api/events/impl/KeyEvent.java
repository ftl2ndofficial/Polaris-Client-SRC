package polaris.api.events.impl;

import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.events.Event;

public record KeyEvent(Screen screen, InputUtil.Type type, int key, int action) implements Event
{
}

