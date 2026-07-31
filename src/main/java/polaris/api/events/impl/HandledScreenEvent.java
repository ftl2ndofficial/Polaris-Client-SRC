package polaris.api.events.impl;

import net.minecraft.screen.slot.Slot;
import net.minecraft.client.gui.DrawContext;
import polaris.api.events.Event;

public final class HandledScreenEvent
implements Event {
    private final Phase phase;
    private final DrawContext graphics;
    private final Slot slotHover;
    private final int imageWidth;
    private final int imageHeight;

    public HandledScreenEvent(Slot slotHover, int imageWidth, int imageHeight) {
        this(Phase.POST, null, slotHover, imageWidth, imageHeight);
    }

    public HandledScreenEvent(DrawContext graphics, Slot slotHover, int imageWidth, int imageHeight) {
        this(Phase.POST, graphics, slotHover, imageWidth, imageHeight);
    }

    public HandledScreenEvent(Phase phase, DrawContext graphics, Slot slotHover, int imageWidth, int imageHeight) {
        this.phase = phase == null ? Phase.POST : phase;
        this.graphics = graphics;
        this.slotHover = slotHover;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
    }

    public Phase getPhase() {
        return this.phase;
    }

    public boolean isSlotsBackground() {
        return this.phase == Phase.SLOTS_BACKGROUND;
    }

    public boolean isPost() {
        return this.phase == Phase.POST;
    }

    public DrawContext getGraphics() {
        return this.graphics;
    }

    public Slot getSlotHover() {
        return this.slotHover;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public static enum Phase {
        SLOTS_BACKGROUND,
        POST;

    }
}

