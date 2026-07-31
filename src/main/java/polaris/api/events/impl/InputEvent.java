package polaris.api.events.impl;

import net.minecraft.util.PlayerInput;
import polaris.api.events.CancellableEvent;

public class InputEvent
extends CancellableEvent {
    private PlayerInput input;

    public InputEvent(PlayerInput input) {
        this.input = input;
    }

    public PlayerInput getInput() {
        return this.input;
    }

    public void setInput(PlayerInput input) {
        this.input = input;
    }

    public void setJumping(boolean jump) {
        this.input = new PlayerInput(this.input.comp_3159(), this.input.comp_3160(), this.input.comp_3161(), this.input.comp_3162(), jump, this.input.comp_3164(), this.input.comp_3165());
    }

    public void setSprinting(boolean sprint) {
        this.input = new PlayerInput(this.input.comp_3159(), this.input.comp_3160(), this.input.comp_3161(), this.input.comp_3162(), this.input.comp_3163(), this.input.comp_3164(), sprint);
    }

    public void setDirectional(boolean forward, boolean backward, boolean left, boolean right, boolean sneak, boolean sprint, boolean jump) {
        this.input = new PlayerInput(forward, backward, left, right, jump, sneak, sprint);
    }

    public void setDirectionalLow(boolean forward, boolean backward, boolean left, boolean right) {
        this.input = new PlayerInput(forward, backward, left, right, this.input.comp_3163(), this.input.comp_3164(), this.input.comp_3165());
    }

    public void inputNone() {
        this.input = new PlayerInput(false, false, false, false, false, false, false);
    }

    public int forward() {
        return this.input.comp_3159() ? 1 : (this.input.comp_3160() ? -1 : 0);
    }

    public float sideways() {
        return this.input.comp_3161() ? 1.0f : (this.input.comp_3162() ? -1.0f : 0.0f);
    }
}

