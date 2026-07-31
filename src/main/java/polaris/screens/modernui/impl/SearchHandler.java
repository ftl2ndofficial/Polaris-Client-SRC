package polaris.screens.modernui.impl;

import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import polaris.api.module.impl.misc.ClientSounds;
import polaris.utils.math.MathUtils;
import polaris.utils.render.animation.modernfx.Decelerate;
import polaris.utils.render.animation.modernfx.Direction;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.sounds.SoundManager;

public final class SearchHandler {
    private static final float TEXT_SIZE = 7.0f;
    private final Decelerate focusAnimation = MathUtils.createAnimation(180, Direction.BACKWARDS);
    private boolean active;
    private String text = "";
    private int cursor;
    private float cursorBlink;
    private float focus;
    private float textScroll;
    private float targetTextScroll;
    private long lastUpdateMs = System.currentTimeMillis();

    public void setSearchActive(boolean active) {
        this.active = active;
        this.cursor = Math.max(0, Math.min(this.cursor, this.text.length()));
    }

    public void updateAnimations() {
        long now = System.currentTimeMillis();
        float delta = Math.min((float)(now - this.lastUpdateMs) / 1000.0f, 0.1f);
        this.lastUpdateMs = now;
        this.focusAnimation.setDirection(this.active ? Direction.FORWARDS : Direction.BACKWARDS);
        this.focus = MathUtils.clamp(this.focusAnimation.getOutput().floatValue(), 0.0f, 1.0f);
        if (this.active) {
            this.cursorBlink += delta * 2.0f;
            if (this.cursorBlink > 1.0f) {
                this.cursorBlink -= 1.0f;
            }
        } else {
            this.targetTextScroll = 0.0f;
        }
        this.textScroll += (this.targetTextScroll - this.textScroll) * MathUtils.clamp(delta * 12.0f, 0.0f, 1.0f);
    }

    public boolean handleSearchChar(CharInput event) {
        if (!this.active || !event.isValidChar()) {
            return false;
        }
        this.insert(event.asString());
        return true;
    }

    public boolean handleSearchKey(KeyInput event) {
        boolean control;
        if (!this.active) {
            return false;
        }
        boolean bl = control = (event.comp_4797() & 2) != 0;
        if (control && event.comp_4795() == 86) {
            this.paste();
            return true;
        }
        if (control && event.comp_4795() == 88) {
            this.clear();
            return true;
        }
        switch (event.comp_4795()) {
            case 259: {
                if (this.cursor > 0) {
                    this.text = this.text.substring(0, this.cursor - 1) + this.text.substring(this.cursor);
                    --this.cursor;
                    this.playTypingSound();
                }
                return true;
            }
            case 261: {
                if (this.cursor < this.text.length()) {
                    this.text = this.text.substring(0, this.cursor) + this.text.substring(this.cursor + 1);
                    this.playTypingSound();
                }
                return true;
            }
            case 263: {
                this.cursor = Math.max(0, this.cursor - 1);
                return true;
            }
            case 262: {
                this.cursor = Math.min(this.text.length(), this.cursor + 1);
                return true;
            }
            case 268: {
                this.cursor = 0;
                return true;
            }
            case 269: {
                this.cursor = this.text.length();
                return true;
            }
            case 256: {
                this.setSearchActive(false);
                return true;
            }
            case 257: 
            case 335: {
                return true;
            }
        }
        return false;
    }

    public void updateSearchTextScroll(float visibleWidth, float textWidth) {
        if (!this.active || textWidth <= visibleWidth) {
            this.targetTextScroll = 0.0f;
            return;
        }
        String beforeCursor = this.text.substring(0, Math.max(0, Math.min(this.cursor, this.text.length())));
        float cursorX = Render2D.textWidth(FontType.SEMIBOLD, beforeCursor, 7.0f);
        if (cursorX - this.targetTextScroll > visibleWidth - 2.0f) {
            this.targetTextScroll = cursorX - visibleWidth + 2.0f;
        } else if (cursorX - this.targetTextScroll < 0.0f) {
            this.targetTextScroll = cursorX;
        }
        this.targetTextScroll = Math.max(0.0f, Math.min(this.targetTextScroll, Math.max(0.0f, textWidth - visibleWidth)));
    }

    public boolean isSearchActive() {
        return this.active;
    }

    public String getSearchText() {
        return this.text;
    }

    public int getSearchCursorPosition() {
        return this.cursor;
    }

    public float getSearchCursorBlink() {
        return this.cursorBlink;
    }

    public float getSearchFocusAnimation() {
        return this.focus;
    }

    public float getSearchTextScrollOffset() {
        return this.textScroll;
    }

    private void insert(String value) {
        if (value == null || value.isEmpty()) {
            return;
        }
        String cleaned = value.replace("\n", "").replace("\r", "").replace("\t", "");
        if (cleaned.isEmpty()) {
            return;
        }
        this.text = this.text.substring(0, this.cursor) + cleaned + this.text.substring(this.cursor);
        this.cursor += cleaned.length();
        this.playTypingSound();
    }

    private void paste() {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getWindow() == null) {
            return;
        }
        this.insert(GLFW.glfwGetClipboardString((long)minecraft.getWindow().getHandle()));
    }

    private void clear() {
        if (this.text.isEmpty()) {
            return;
        }
        this.text = "";
        this.cursor = 0;
        this.textScroll = 0.0f;
        this.targetTextScroll = 0.0f;
        this.playTypingSound();
    }

    private void playTypingSound() {
        if (ClientSounds.allowSearchTypingSound()) {
            SoundManager.playSoundDirect(SoundManager.SEARCH_TYPING, 1.0f, 1.0f);
        }
    }
}

