package polaris.screens.clickgui.impl.options;

import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;
import polaris.api.settings.impl.StringSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class TextOption
extends ClickGuiOption {
    private final SmoothAnimation scrollAnimation = new SmoothAnimation();
    private final SmoothAnimation outlineAnimation = new SmoothAnimation();
    private final StringSetting setting;
    private String value;
    private boolean editing;
    private boolean selectedAll;
    private int cursor;
    private String cachedCursorValue;
    private int cachedCursor = -1;
    private float cachedCursorWidth;
    private float controlX;
    private float controlY;
    private float controlWidth;
    private float controlHeight;

    public TextOption(StringSetting setting) {
        super(setting.getName());
        this.setting = setting;
        this.value = (String)setting.getValue();
        this.cursor = this.value.length();
        this.scrollAnimation.set(0.0);
        this.outlineAnimation.set(0.0);
    }

    @Override
    protected void renderControl(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        if (!this.editing) {
            this.value = (String)this.setting.getValue();
            this.cursor = Math.min(this.cursor, this.value.length());
        }
        this.controlWidth = 50.0f * scale;
        this.controlHeight = 13.0f * scale;
        this.controlX = x + width - this.controlWidth - 5.0f * scale;
        this.controlY = y + 5.5f * scale;
        float textSize = 6.2f;
        float textX = this.controlX + 5.0f * scale;
        float textY = this.controlY + 3.0f * scale;
        float available = this.controlWidth - 10.0f * scale;
        float valueWidth = this.textWidth(this.value, textSize);
        float targetScroll = valueWidth > available ? available - valueWidth - 1.0f * scale : 0.0f;
        this.scrollAnimation.run(targetScroll, 0.2, Easings.CUBIC_OUT, true);
        this.scrollAnimation.update();
        this.outlineAnimation.run(this.editing ? 1.0 : 0.0, 0.18, Easings.CUBIC_OUT, true);
        this.outlineAnimation.update();
        this.renderGlassControl(this.controlX, this.controlY, this.controlWidth, this.controlHeight, 4.0f * scale, alpha);
        if (this.outlineAnimation.get() > 0.01f) {
            Render2D.outline(this.controlX, this.controlY, this.controlWidth, this.controlHeight, 4.0f * scale, 1.0f * scale, this.color(155, 162, 176, Math.round(165.0f * this.outlineAnimation.get()), alpha));
        }
        if (this.editing) {
            Render2D.pushScissor(graphics, this.controlX + 4.0f * scale, this.controlY, available + 2.0f * scale, this.controlHeight);
            if (this.selectedAll && !this.value.isEmpty()) {
                Render2D.rect(textX + this.scrollAnimation.get() - 1.0f * scale, this.controlY + 3.0f * scale, valueWidth + 5.0f * scale, 8.0f * scale, 1.0f * scale, this.color(155, 162, 176, 85, alpha));
            }
            Render2D.text(FontType.SEMIBOLD, this.value, textX + this.scrollAnimation.get(), textY, textSize, this.color(255, 255, 255, 235, alpha));
            if (!this.selectedAll && System.currentTimeMillis() / 420L % 2L == 0L) {
                float cursorX = textX + this.scrollAnimation.get() + this.cursorWidth(textSize);
                Render2D.rect(cursorX + 2.0f, this.controlY + 3.5f * scale, 1.0f * scale, 7.0f * scale, 0.0f * scale, this.color(24, 24, 27, 235, alpha));
            }
            Render2D.popScissor(graphics);
        } else {
            this.renderScrollingText(graphics, "text:value", this.value, textX, textY, textSize, this.color(255, 255, 255, 235, alpha), this.controlX + 4.0f * scale, this.controlY, available + 2.0f * scale, this.controlHeight, this.controlX, this.controlY, this.controlWidth, this.controlHeight);
        }
        float iconSize = 12.5f;
        this.renderGuiIcon("S", x + 3.5f * scale, this.controlY - 0.5f * scale, iconSize, scale);
        this.renderOptionLabel(graphics, "text", x + 15.5f * scale, this.controlY + 1.5f * scale, 7.2f, this.controlX - 4.0f * scale, y, height);
    }

    @Override
    public boolean mouseClicked(Click event, boolean doubled) {
        if (event.button() != 0) {
            return false;
        }
        if (this.hovered(event.comp_4798(), event.comp_4799(), this.controlX, this.controlY, this.controlWidth, this.controlHeight)) {
            this.editing = true;
            this.selectedAll = false;
            this.cursor = this.value.length();
            return true;
        }
        this.editing = false;
        this.selectedAll = false;
        return false;
    }

    @Override
    public boolean keyPressed(KeyInput event) {
        boolean ctrl;
        if (!this.editing) {
            return false;
        }
        int key = event.comp_4795();
        boolean bl = ctrl = (event.comp_4797() & 2) != 0;
        if (ctrl && key == 65) {
            this.selectedAll = true;
            this.cursor = this.value.length();
            return true;
        }
        if (ctrl && key == 67) {
            this.setClipboard(this.value);
            return true;
        }
        if (ctrl && key == 86) {
            this.insertText(this.getClipboard());
            return true;
        }
        if (key == 259) {
            if (this.selectedAll) {
                this.value = "";
                this.cursor = 0;
                this.selectedAll = false;
            } else if (this.cursor > 0) {
                this.value = this.value.substring(0, this.cursor - 1) + this.value.substring(this.cursor);
                --this.cursor;
            }
            this.syncSetting();
            return true;
        }
        if (key == 261) {
            if (this.selectedAll) {
                this.value = "";
                this.cursor = 0;
                this.selectedAll = false;
            } else if (this.cursor < this.value.length()) {
                this.value = this.value.substring(0, this.cursor) + this.value.substring(this.cursor + 1);
            }
            this.syncSetting();
            return true;
        }
        if (key == 263) {
            this.cursor = Math.max(0, this.cursor - 1);
            this.selectedAll = false;
            return true;
        }
        if (key == 262) {
            this.cursor = Math.min(this.value.length(), this.cursor + 1);
            this.selectedAll = false;
            return true;
        }
        if (key == 268) {
            this.cursor = 0;
            this.selectedAll = false;
            return true;
        }
        if (key == 269) {
            this.cursor = this.value.length();
            this.selectedAll = false;
            return true;
        }
        if (key == 257 || key == 335 || key == 256) {
            this.editing = false;
            this.selectedAll = false;
            return true;
        }
        return true;
    }

    @Override
    public boolean charTyped(CharInput event) {
        if (!this.editing || !event.isValidChar()) {
            return false;
        }
        this.insertText(event.asString());
        return true;
    }

    private void insertText(String text) {
        if (text == null || text.isEmpty()) {
            return;
        }
        String cleaned = text.replace("\r", "").replace("\n", " ");
        if (this.selectedAll) {
            this.value = cleaned;
            this.cursor = this.value.length();
            this.selectedAll = false;
            this.syncSetting();
            return;
        }
        this.value = this.value.substring(0, this.cursor) + cleaned + this.value.substring(this.cursor);
        this.cursor += cleaned.length();
        this.syncSetting();
    }

    private String getClipboard() {
        MinecraftClient client = MinecraftClient.getInstance();
        String clipboard = GLFW.glfwGetClipboardString((long)client.getWindow().getHandle());
        return clipboard == null ? "" : clipboard;
    }

    private void setClipboard(String text) {
        MinecraftClient client = MinecraftClient.getInstance();
        GLFW.glfwSetClipboardString((long)client.getWindow().getHandle(), (CharSequence)text);
    }

    private void syncSetting() {
        this.setting.setValue(this.value);
        this.value = (String)this.setting.getValue();
        this.cursor = Math.min(this.cursor, this.value.length());
        this.invalidateCursorWidth();
    }

    private float cursorWidth(float textSize) {
        int safeCursor = Math.min(this.cursor, this.value.length());
        if (this.cachedCursorValue != this.value || this.cachedCursor != safeCursor) {
            this.cachedCursorValue = this.value;
            this.cachedCursor = safeCursor;
            this.cachedCursorWidth = this.textWidth(this.value.substring(0, safeCursor), textSize);
        }
        return this.cachedCursorWidth;
    }

    private void invalidateCursorWidth() {
        this.cachedCursorValue = null;
        this.cachedCursor = -1;
        this.cachedCursorWidth = 0.0f;
    }
}

