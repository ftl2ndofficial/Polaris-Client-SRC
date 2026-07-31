package polaris.screens.csgui.elements;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class TextInputField {
    public static TextInputField focusedField;
    private static final FontType FONT;
    private static final float LINE_HEIGHT_MULT = 1.4f;
    private static final float BASELINE_OFFSET_MULT = 0.36f;
    private static final float CURSOR_WIDTH = 1.5f;
    private static final float PADDING = 4.0f;
    private static final int MAX_UNDO = 100;
    private static final long BLINK_INTERVAL = 500L;
    private float x;
    private float y;
    private float width;
    private float height;
    private float radius;
    private float textSize;
    private String placeholder;
    private boolean multiline;
    private boolean editable;
    private boolean focused;
    private int textColor;
    private int cursorColor;
    private int selectionColor;
    private int bgColor;
    private int placeholderColor;
    private Predicate<Character> charFilter;
    private Consumer<String> changeCallback;
    private IntConsumer enterCallback;
    private final StringBuilder text;
    private int cursorPos;
    private int selectionAnchor;
    private float scrollX;
    private float scrollY;
    private long lastBlinkTime;
    private boolean cursorVisible;
    private final Deque<String> undoStack;
    private final Deque<String> redoStack;
    private boolean suppressNextChar;
    private float preferredCursorX;
    private boolean selecting;

    public TextInputField(float x, float y, float width, float height) {
        this(x, y, width, height, 0.0f);
    }

    public TextInputField(float x, float y, float width, float height, float radius) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.radius = radius;
        this.textSize = 12.0f;
        this.text = new StringBuilder();
        this.cursorPos = 0;
        this.selectionAnchor = -1;
        this.editable = true;
        this.multiline = false;
        this.textColor = ColorUtil.WHITE;
        this.cursorColor = ColorUtil.WHITE;
        this.selectionColor = ColorUtil.rgba(60, 120, 255, 80);
        this.bgColor = ColorUtil.rgba(30, 30, 30, 200);
        this.placeholderColor = ColorUtil.rgba(128, 128, 128, 200);
        this.undoStack = new ArrayDeque<String>();
        this.redoStack = new ArrayDeque<String>();
        this.placeholder = "";
        this.lastBlinkTime = System.currentTimeMillis();
        this.cursorVisible = true;
        this.preferredCursorX = -1.0f;
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void setSize(float width, float height) {
        this.width = width;
        this.height = height;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public void setTextSize(float size) {
        this.textSize = size;
    }

    public float getTextSize() {
        return this.textSize;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    public String getPlaceholder() {
        return this.placeholder;
    }

    public void setMultiline(boolean multiline) {
        this.multiline = multiline;
    }

    public boolean isMultiline() {
        return this.multiline;
    }

    public void setEditable(boolean editable) {
        this.editable = editable;
    }

    public boolean isEditable() {
        return this.editable;
    }

    public void setTextColor(int color) {
        this.textColor = color;
    }

    public void setCursorColor(int color) {
        this.cursorColor = color;
    }

    public void setSelectionColor(int color) {
        this.selectionColor = color;
    }

    public void setBackgroundColor(int color) {
        this.bgColor = color;
    }

    public void setPlaceholderColor(int color) {
        this.placeholderColor = color;
    }

    public void setCharFilter(Predicate<Character> filter) {
        this.charFilter = filter;
    }

    public void setChangeCallback(Consumer<String> callback) {
        this.changeCallback = callback;
    }

    public void setEnterCallback(IntConsumer callback) {
        this.enterCallback = callback;
    }

    public String getText() {
        return this.text.toString();
    }

    public void setText(String text) {
        this.text.setLength(0);
        this.text.append(text);
        this.cursorPos = this.clampCursor(this.text.length());
        this.selectionAnchor = -1;
        this.scrollX = 0.0f;
        this.scrollY = 0.0f;
        this.undoStack.clear();
        this.redoStack.clear();
        this.preferredCursorX = -1.0f;
        this.onChanged();
    }

    public void clear() {
        this.setText("");
    }

    public boolean isFocused() {
        return this.focused;
    }

    public void setFocused(boolean focused) {
        if (this.focused == focused) {
            return;
        }
        this.focused = focused;
        if (focused) {
            focusedField = this;
            this.cursorVisible = true;
            this.lastBlinkTime = System.currentTimeMillis();
            this.preferredCursorX = -1.0f;
        } else if (focusedField == this) {
            focusedField = null;
        }
    }

    public boolean isMouseOver(double mouseX, double mouseY) {
        return mouseX >= (double)this.x && mouseX <= (double)(this.x + this.width) && mouseY >= (double)this.y && mouseY <= (double)(this.y + this.height);
    }

    public void render(DrawContext graphics) {
        int line;
        float textY0;
        int bgA = this.bgColor >>> 24 & 0xFF;
        if (bgA > 8) {
            Render2D.rect(this.x, this.y, this.width, this.height, this.radius, this.bgColor);
        }
        float padX = Math.max(4.0f, 6.0f);
        float padY = Math.max(2.0f, Math.min(4.0f, (this.height - this.textSize) * 0.5f));
        float innerX = this.x + padX;
        float innerY = this.y + padY;
        float innerW = Math.max(4.0f, this.width - padX * 2.0f);
        float innerH = Math.max(4.0f, this.height - padY * 2.0f);
        Render2D.pushScissor(graphics, innerX - 1.0f, this.y + 1.0f, innerW + 2.0f, this.height - 2.0f);
        float lineHeight = this.multiline ? this.getLineHeight() : Math.min(this.getLineHeight(), innerH);
        int lineCount = this.getLineCount();
        this.ensureCursorVisible();
        float f = textY0 = this.multiline ? innerY - this.scrollY + this.textSize * 0.05f : this.y + (this.height - this.textSize) * 0.5f;
        if (this.text.length() == 0 && !this.focused && this.placeholder != null && !this.placeholder.isEmpty()) {
            Render2D.text(FONT, this.placeholder, innerX - this.scrollX, textY0, this.textSize, this.placeholderColor);
        }
        if (this.hasSelection()) {
            int selStart = Math.min(this.cursorPos, this.selectionAnchor);
            int selEnd = Math.max(this.cursorPos, this.selectionAnchor);
            for (line = 0; line < lineCount; ++line) {
                int lineStart = this.getLineStart(line);
                int lineEnd = this.getLineEnd(line);
                if (selStart >= lineEnd || selEnd <= lineStart) continue;
                float ly = this.multiline ? innerY + (float)line * lineHeight - this.scrollY : this.y + (this.height - lineHeight) * 0.5f;
                String lineStr = this.getLineText(line);
                int localStart = Math.max(0, selStart - lineStart);
                int localEnd = Math.min(lineStr.length(), selEnd - lineStart);
                float startX = innerX - this.scrollX + Render2D.textWidth(FONT, lineStr.substring(0, localStart), this.textSize);
                float endX = innerX - this.scrollX + Render2D.textWidth(FONT, lineStr.substring(0, localEnd), this.textSize);
                float rx = Math.min(startX, endX);
                float rw = Math.abs(endX - startX);
                if (!(rw > 0.5f)) continue;
                Render2D.rect(rx, ly, rw, lineHeight, 0.0f, this.selectionColor);
            }
        }
        for (int line2 = 0; line2 < lineCount; ++line2) {
            String lineStr = this.getLineText(line2);
            if (lineStr.isEmpty()) continue;
            float lx = innerX - this.scrollX;
            float ly = this.multiline ? innerY + (float)line2 * lineHeight - this.scrollY + this.textSize * 0.05f : textY0;
            Render2D.text(FONT, lineStr, lx, ly, this.textSize, this.textColor);
        }
        if (this.focused) {
            long now = System.currentTimeMillis();
            if (now - this.lastBlinkTime > 500L) {
                this.cursorVisible = !this.cursorVisible;
                this.lastBlinkTime = now;
            }
            if (this.cursorVisible) {
                line = this.getCursorLine();
                String lineStr = this.getLineText(line);
                int localOffset = Math.max(0, Math.min(this.cursorPos - this.getLineStart(line), lineStr.length()));
                String linePrefix = lineStr.substring(0, localOffset);
                float cx = innerX - this.scrollX + Render2D.textWidth(FONT, linePrefix, this.textSize);
                float cy = this.multiline ? innerY + (float)line * lineHeight - this.scrollY : this.y + (this.height - Math.min(lineHeight, this.height - 4.0f)) * 0.5f;
                float ch = this.multiline ? lineHeight : Math.min(lineHeight, this.height - 4.0f);
                Render2D.rect(cx, cy, 1.5f, ch, 0.0f, this.cursorColor);
            }
        }
        Render2D.popScissor(graphics);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.isMouseOver(mouseX, mouseY)) {
            return false;
        }
        this.setFocused(true);
        if (button == 0) {
            this.cursorPos = this.getPosAt((float)mouseX, (float)mouseY);
            this.selectionAnchor = -1;
            this.resetCursorBlink();
            this.preferredCursorX = -1.0f;
        }
        return true;
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button) {
        if (!this.focused || button != 0) {
            return false;
        }
        if (!this.selecting) {
            this.selectionAnchor = this.cursorPos;
            this.selecting = true;
        }
        float clampedX = (float)Math.max((double)(this.x + 4.0f), Math.min((double)(this.x + this.width - 4.0f), mouseX));
        float clampedY = this.multiline ? (float)Math.max((double)(this.y + 4.0f), Math.min((double)(this.y + this.height - 4.0f), mouseY)) : (float)mouseY;
        this.cursorPos = this.getPosAt(clampedX, clampedY);
        this.resetCursorBlink();
        this.ensureCursorVisible();
        return true;
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && this.selecting) {
            if (this.cursorPos == this.selectionAnchor) {
                this.selectionAnchor = -1;
            }
            this.selecting = false;
            return this.focused;
        }
        return false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        if (!(this.focused && this.multiline && this.isMouseOver(mouseX, mouseY))) {
            return false;
        }
        float totalH = (float)this.getLineCount() * this.getLineHeight();
        float innerH = this.height - 8.0f;
        float maxScroll = Math.max(0.0f, totalH - innerH);
        this.scrollY = (float)Math.max(0.0, Math.min((double)maxScroll, (double)this.scrollY - delta * (double)this.getLineHeight() * 3.0));
        return true;
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!this.focused || !this.editable) {
            return false;
        }
        long window = GLFW.glfwGetCurrentContext();
        boolean control = GLFW.glfwGetKey((long)window, (int)341) == 1 || GLFW.glfwGetKey((long)window, (int)345) == 1;
        boolean shift = GLFW.glfwGetKey((long)window, (int)340) == 1 || GLFW.glfwGetKey((long)window, (int)344) == 1;
        boolean handled = true;
        if (control) {
            switch (keyCode) {
                case 67: {
                    this.copy();
                    break;
                }
                case 86: {
                    this.paste();
                    break;
                }
                case 88: {
                    this.cut();
                    break;
                }
                case 90: {
                    this.undo();
                    break;
                }
                case 89: {
                    this.redo();
                    break;
                }
                case 65: {
                    this.selectAll();
                    break;
                }
                default: {
                    handled = false;
                    break;
                }
            }
        } else {
            switch (keyCode) {
                case 263: {
                    this.moveCursorHorizontal(-1, shift);
                    break;
                }
                case 262: {
                    this.moveCursorHorizontal(1, shift);
                    break;
                }
                case 265: {
                    if (this.multiline) {
                        this.moveCursorVertical(-1, shift);
                        break;
                    }
                    handled = false;
                    break;
                }
                case 264: {
                    if (this.multiline) {
                        this.moveCursorVertical(1, shift);
                        break;
                    }
                    handled = false;
                    break;
                }
                case 268: {
                    this.moveCursorHome(shift);
                    break;
                }
                case 269: {
                    this.moveCursorEnd(shift);
                    break;
                }
                case 259: {
                    this.backspace();
                    break;
                }
                case 261: {
                    this.deleteForward();
                    break;
                }
                case 257: 
                case 335: {
                    if (this.multiline) {
                        this.insertChar('\n');
                    } else if (this.enterCallback != null) {
                        this.enterCallback.accept(this.getLineCount());
                    }
                    this.suppressNextChar = true;
                    break;
                }
                case 256: {
                    this.setFocused(false);
                    break;
                }
                default: {
                    handled = false;
                }
            }
        }
        if (control && (keyCode == 86 || keyCode == 67 || keyCode == 88 || keyCode == 90 || keyCode == 89)) {
            this.suppressNextChar = true;
        }
        return handled;
    }

    public boolean charTyped(char codePoint, int modifiers) {
        if (!this.focused || !this.editable) {
            return false;
        }
        if (this.suppressNextChar) {
            this.suppressNextChar = false;
            return true;
        }
        if (codePoint == '\r' || codePoint == '\n') {
            return true;
        }
        if (this.charFilter != null && !this.charFilter.test(Character.valueOf(codePoint))) {
            return false;
        }
        this.insertChar(codePoint);
        return true;
    }

    private void insertChar(char ch) {
        if (this.hasSelection()) {
            this.pushUndo();
            this.deleteSelectionInternal();
        } else {
            this.pushUndo();
        }
        this.text.insert(this.cursorPos, ch);
        ++this.cursorPos;
        this.preferredCursorX = -1.0f;
        this.resetCursorBlink();
        this.onChanged();
    }

    private void backspace() {
        if (this.hasSelection()) {
            this.pushUndo();
            this.deleteSelectionInternal();
            return;
        }
        if (this.cursorPos <= 0) {
            return;
        }
        this.pushUndo();
        this.text.deleteCharAt(this.cursorPos - 1);
        --this.cursorPos;
        this.preferredCursorX = -1.0f;
        this.resetCursorBlink();
        this.onChanged();
    }

    private void deleteForward() {
        if (this.hasSelection()) {
            this.pushUndo();
            this.deleteSelectionInternal();
            return;
        }
        if (this.cursorPos >= this.text.length()) {
            return;
        }
        this.pushUndo();
        this.text.deleteCharAt(this.cursorPos);
        this.resetCursorBlink();
        this.onChanged();
    }

    private void deleteSelectionInternal() {
        int start = Math.min(this.cursorPos, this.selectionAnchor);
        int end = Math.max(this.cursorPos, this.selectionAnchor);
        this.text.delete(start, end);
        this.cursorPos = start;
        this.selectionAnchor = -1;
        this.preferredCursorX = -1.0f;
    }

    private void moveCursorHorizontal(int dir, boolean shift) {
        int newPos;
        if (shift) {
            if (!this.selecting) {
                this.selectionAnchor = this.cursorPos;
                this.selecting = true;
            }
        } else {
            this.selecting = false;
            this.selectionAnchor = -1;
        }
        if ((newPos = this.clampCursor(this.cursorPos + dir)) != this.cursorPos) {
            this.cursorPos = newPos;
            this.preferredCursorX = -1.0f;
        }
        this.resetCursorBlink();
    }

    private void moveCursorVertical(int dir, boolean shift) {
        if (!this.multiline) {
            return;
        }
        if (shift) {
            if (!this.selecting) {
                this.selectionAnchor = this.cursorPos;
                this.selecting = true;
            }
        } else {
            this.selecting = false;
            this.selectionAnchor = -1;
        }
        int curLine = this.getCursorLine();
        int targetLine = Math.max(0, Math.min(this.getLineCount() - 1, curLine + dir));
        if (targetLine == curLine) {
            return;
        }
        if (this.preferredCursorX < 0.0f) {
            String curLineStr = this.getLineText(curLine);
            int localOff = Math.max(0, Math.min(this.cursorPos - this.getLineStart(curLine), curLineStr.length()));
            this.preferredCursorX = Render2D.textWidth(FONT, curLineStr.substring(0, localOff), this.textSize);
        }
        int lineStart = this.getLineStart(targetLine);
        int lineEnd = this.getLineEnd(targetLine);
        String targetStr = this.text.substring(lineStart, lineEnd);
        int localPos = this.findCharIndexAtWidth(targetStr, this.preferredCursorX);
        this.cursorPos = lineStart + localPos;
        this.resetCursorBlink();
    }

    private void moveCursorHome(boolean shift) {
        if (shift) {
            if (!this.selecting) {
                this.selectionAnchor = this.cursorPos;
                this.selecting = true;
            }
        } else {
            this.selecting = false;
            this.selectionAnchor = -1;
        }
        this.cursorPos = this.getLineStart(this.getCursorLine());
        this.preferredCursorX = 0.0f;
        this.resetCursorBlink();
    }

    private void moveCursorEnd(boolean shift) {
        if (shift) {
            if (!this.selecting) {
                this.selectionAnchor = this.cursorPos;
                this.selecting = true;
            }
        } else {
            this.selecting = false;
            this.selectionAnchor = -1;
        }
        int line = this.getCursorLine();
        this.cursorPos = this.getLineEnd(line);
        String lineStr = this.getLineText(line);
        this.preferredCursorX = Render2D.textWidth(FONT, lineStr, this.textSize);
        this.resetCursorBlink();
    }

    private void selectAll() {
        this.selectionAnchor = 0;
        this.cursorPos = this.text.length();
        this.selecting = true;
        this.resetCursorBlink();
    }

    private void copy() {
        if (!this.hasSelection()) {
            return;
        }
        String selected = this.text.substring(Math.min(this.cursorPos, this.selectionAnchor), Math.max(this.cursorPos, this.selectionAnchor));
        MinecraftClient.getInstance().keyboard.setClipboard(selected);
    }

    private void cut() {
        if (!this.hasSelection()) {
            return;
        }
        this.copy();
        this.pushUndo();
        this.deleteSelectionInternal();
        this.preferredCursorX = -1.0f;
        this.onChanged();
    }

    private void paste() {
        String clip = MinecraftClient.getInstance().keyboard.getClipboard();
        if (clip == null || clip.isEmpty()) {
            return;
        }
        String toInsert = clip;
        toInsert = !this.multiline ? clip.replace("\r\n", "").replace('\r', ' ').replace('\n', ' ') : clip.replace("\r\n", "\n").replace('\r', '\n');
        if (toInsert.isEmpty()) {
            return;
        }
        if (this.hasSelection()) {
            this.pushUndo();
            this.deleteSelectionInternal();
        } else {
            this.pushUndo();
        }
        this.text.insert(this.cursorPos, toInsert);
        this.cursorPos += toInsert.length();
        this.preferredCursorX = -1.0f;
        this.resetCursorBlink();
        this.onChanged();
    }

    private void undo() {
        if (this.undoStack.isEmpty()) {
            return;
        }
        if (!this.hasSelection()) {
            this.selectionAnchor = -1;
        }
        this.redoStack.addLast(this.text.toString());
        if (this.redoStack.size() > 100) {
            this.redoStack.removeFirst();
        }
        String prev = this.undoStack.removeLast();
        this.text.setLength(0);
        this.text.append(prev);
        this.cursorPos = this.clampCursor(this.cursorPos);
        this.selectionAnchor = -1;
        this.preferredCursorX = -1.0f;
        this.onChanged();
    }

    private void redo() {
        if (this.redoStack.isEmpty()) {
            return;
        }
        this.undoStack.addLast(this.text.toString());
        if (this.undoStack.size() > 100) {
            this.undoStack.removeFirst();
        }
        String next = this.redoStack.removeLast();
        this.text.setLength(0);
        this.text.append(next);
        this.cursorPos = this.clampCursor(this.cursorPos);
        this.selectionAnchor = -1;
        this.preferredCursorX = -1.0f;
        this.onChanged();
    }

    private void pushUndo() {
        if (this.undoStack.isEmpty() || !this.undoStack.peekLast().equals(this.text.toString())) {
            this.undoStack.addLast(this.text.toString());
            if (this.undoStack.size() > 100) {
                this.undoStack.removeFirst();
            }
        }
        this.redoStack.clear();
    }

    private boolean hasSelection() {
        return this.selectionAnchor >= 0 && this.selectionAnchor != this.cursorPos;
    }

    private int clampCursor(int pos) {
        return Math.max(0, Math.min(this.text.length(), pos));
    }

    private void resetCursorBlink() {
        this.cursorVisible = true;
        this.lastBlinkTime = System.currentTimeMillis();
    }

    private void onChanged() {
        if (this.changeCallback != null) {
            this.changeCallback.accept(this.text.toString());
        }
    }

    private int getPosAt(float mx, float my) {
        int lineEnd;
        float lineHeight = this.getLineHeight();
        float innerX = this.x + 4.0f - this.scrollX;
        float innerY = this.y + 4.0f - this.scrollY;
        int lineCount = this.getLineCount();
        int line = (int)((my - innerY) / lineHeight);
        int lineStart = this.getLineStart(line = Math.max(0, Math.min(lineCount - 1, line)));
        if (lineStart >= (lineEnd = this.getLineEnd(line))) {
            return lineStart;
        }
        String lineStr = this.text.substring(lineStart, lineEnd);
        float relX = mx - innerX;
        if (relX <= 0.0f) {
            return lineStart;
        }
        float totalWidth = Render2D.textWidth(FONT, lineStr, this.textSize);
        if (relX >= totalWidth) {
            return lineEnd;
        }
        int low = 0;
        int high = lineStr.length();
        while (low < high) {
            int mid = low + high >>> 1;
            float w = Render2D.textWidth(FONT, lineStr.substring(0, mid), this.textSize);
            if (w < relX) {
                low = mid + 1;
                continue;
            }
            high = mid;
        }
        return lineStart + low;
    }

    private int findCharIndexAtWidth(String str, float targetWidth) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        if (targetWidth <= 0.0f) {
            return 0;
        }
        float totalWidth = Render2D.textWidth(FONT, str, this.textSize);
        if (targetWidth >= totalWidth) {
            return str.length();
        }
        int low = 0;
        int high = str.length();
        while (low < high) {
            int mid = low + high >>> 1;
            float w = Render2D.textWidth(FONT, str.substring(0, mid), this.textSize);
            if (w < targetWidth) {
                low = mid + 1;
                continue;
            }
            high = mid;
        }
        return low;
    }

    private void ensureCursorVisible() {
        float lineHeight = this.getLineHeight();
        float innerX = this.x + 4.0f;
        float innerY = this.y + 4.0f;
        float innerW = this.width - 8.0f;
        float innerH = this.height - 8.0f;
        int line = this.getCursorLine();
        int lineStart = this.getLineStart(line);
        String lineStr = this.getLineText(line);
        int localOffset = Math.max(0, Math.min(this.cursorPos - lineStart, lineStr.length()));
        String linePrefix = lineStr.substring(0, localOffset);
        float cursorRelX = Render2D.textWidth(FONT, linePrefix, this.textSize);
        float cursorRelY = (float)line * lineHeight;
        float cursorAbsX = innerX - this.scrollX + cursorRelX;
        if (cursorAbsX < innerX) {
            this.scrollX += innerX - cursorAbsX;
        } else if (cursorAbsX + 1.5f > innerX + innerW) {
            this.scrollX -= cursorAbsX + 1.5f - (innerX + innerW);
        }
        if (this.multiline) {
            float cursorAbsY = innerY - this.scrollY + cursorRelY;
            if (cursorAbsY < innerY) {
                this.scrollY += innerY - cursorAbsY;
            } else if (cursorAbsY + lineHeight > innerY + innerH) {
                this.scrollY -= cursorAbsY + lineHeight - (innerY + innerH);
            }
            float totalH = (float)this.getLineCount() * lineHeight;
            float maxScroll = Math.max(0.0f, totalH - innerH);
            this.scrollY = Math.max(0.0f, Math.min(maxScroll, this.scrollY));
        }
        this.scrollX = Math.max(0.0f, this.scrollX);
    }

    private float getLineHeight() {
        return this.textSize * 1.4f;
    }

    private int getLineCount() {
        if (this.text.length() == 0) {
            return 1;
        }
        int count = 1;
        for (int i = 0; i < this.text.length(); ++i) {
            if (this.text.charAt(i) != '\n') continue;
            ++count;
        }
        return count;
    }

    private String getLineText(int line) {
        int end;
        int start = this.getLineStart(line);
        if (start >= (end = this.getLineEnd(line))) {
            return "";
        }
        return this.text.substring(start, end);
    }

    private int getLineStart(int line) {
        int currentLine = 0;
        for (int i = 0; i <= this.text.length(); ++i) {
            if (currentLine == line) {
                return i;
            }
            if (i >= this.text.length() || this.text.charAt(i) != '\n') continue;
            ++currentLine;
        }
        return this.text.length();
    }

    private int getLineEnd(int line) {
        int currentLine = 0;
        for (int i = 0; i < this.text.length(); ++i) {
            if (this.text.charAt(i) != '\n') continue;
            if (currentLine == line) {
                return i;
            }
            ++currentLine;
        }
        return currentLine == line ? this.text.length() : this.text.length();
    }

    private int getCursorLine() {
        int line = 0;
        for (int i = 0; i < this.cursorPos && i < this.text.length(); ++i) {
            if (this.text.charAt(i) != '\n') continue;
            ++line;
        }
        return line;
    }

    static {
        FONT = FontType.INTER_MEDIUM;
    }
}

