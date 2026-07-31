package polaris.screens.modernui.settings;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class SettingCardContext {
    NumberSetting draggingSlider;
    ColorSetting activeColor;
    ColorSetting draggingColor;
    int draggingColorPart;
    BindSetting listeningBind;
    StringSetting focusedText;
    float moduleClipX;
    float moduleClipY;
    float moduleClipWidth;
    float moduleClipHeight;
    private float visualAlpha = 1.0f;

    SettingCardContext() {
    }

    void renderClippedText(DrawContext graphics, FontType font, String text, float x, float y, float width, float size, int color) {
        Render2D.pushScissor(graphics, x, y - 2.0f, width, size + 6.0f);
        Render2D.text(font, text == null ? "" : text, x, y, size, this.multiplyAlpha(color, this.visualAlpha));
        Render2D.popScissor(graphics);
    }

    List<String> wrapText(FontType font, String text, float size, float width, int maxLines) {
        ArrayList<String> lines = new ArrayList<String>();
        if (text == null || text.isBlank() || width <= 0.0f || maxLines <= 0) {
            return lines;
        }
        String[] words = text.trim().split("\\s+");
        StringBuilder line = new StringBuilder();
        int index = 0;
        while (index < words.length && lines.size() < maxLines) {
            String candidate;
            String word = words[index++];
            String string = candidate = line.isEmpty() ? word : String.valueOf(line) + " " + word;
            if (Render2D.textWidth(font, candidate, size) <= width) {
                line.setLength(0);
                line.append(candidate);
                continue;
            }
            if (!line.isEmpty()) {
                lines.add(line.toString());
                line.setLength(0);
                --index;
                continue;
            }
            lines.add(this.trimToWidth(font, word, size, width));
        }
        if (!line.isEmpty() && lines.size() < maxLines) {
            lines.add(line.toString());
        }
        return lines;
    }

    void renderWrappedText(DrawContext graphics, FontType font, List<String> lines, float x, float y, float width, float size, float lineHeight, int color) {
        for (int i = 0; i < lines.size(); ++i) {
            this.renderClippedText(graphics, font, lines.get(i), x, y + lineHeight * (float)i, width, size, color);
        }
    }

    private String trimToWidth(FontType font, String text, float size, float width) {
        String candidate;
        if (text == null || text.isEmpty()) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < text.length() && (!(Render2D.textWidth(font, candidate = String.valueOf(builder) + String.valueOf(text.charAt(i)), size) > width) || builder.isEmpty()); ++i) {
            builder.append(text.charAt(i));
        }
        return builder.toString();
    }

    int withAlpha(Color color, float alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), this.clampInt(Math.round((float)color.getAlpha() * this.clamp(alpha, 0.0f, 1.0f) * this.visualAlpha))).getRGB();
    }

    int color(int red, int green, int blue, int alpha) {
        return new Color(red, green, blue, this.clampInt(Math.round((float)alpha * this.visualAlpha))).getRGB();
    }

    int multiplyAlpha(int color, float alpha) {
        return new Color(SettingCardContext.red(color), SettingCardContext.green(color), SettingCardContext.blue(color), this.clampInt(Math.round((float)(color >>> 24 & 0xFF) * this.clamp(alpha, 0.0f, 1.0f)))).getRGB();
    }

    void setVisualAlpha(float visualAlpha) {
        this.visualAlpha = this.clamp(visualAlpha, 0.0f, 1.0f);
    }

    float visualAlpha() {
        return this.visualAlpha;
    }

    float lerp(float current, float target, float speed) {
        if (Math.abs(target - current) < 0.001f) {
            return target;
        }
        return current + (target - current) * this.clamp(speed, 0.0f, 1.0f);
    }

    float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    boolean inside(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= (double)x && mouseX <= (double)(x + width) && mouseY >= (double)y && mouseY <= (double)(y + height);
    }

    String getClipboard() {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getWindow() == null) {
            return "";
        }
        String clipboard = GLFW.glfwGetClipboardString((long)minecraft.getWindow().getHandle());
        return clipboard == null ? "" : clipboard;
    }

    void setClipboard(String text) {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.getWindow() == null) {
            return;
        }
        GLFW.glfwSetClipboardString((long)minecraft.getWindow().getHandle(), (CharSequence)(text == null ? "" : text));
    }

    int clampInt(int value) {
        return Math.max(0, Math.min(255, value));
    }

    static int red(int color) {
        return color >>> 16 & 0xFF;
    }

    static int green(int color) {
        return color >>> 8 & 0xFF;
    }

    static int blue(int color) {
        return color & 0xFF;
    }
}

