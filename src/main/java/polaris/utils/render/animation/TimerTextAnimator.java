package polaris.utils.render.animation;

import java.util.HashMap;
import java.util.Map;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class TimerTextAnimator {
    private static final long ANIM_MS = 170L;
    private static final float SLIDE_PX = 5.0f;
    private static final Map<String, Entry> ENTRIES = new HashMap<String, Entry>();

    private TimerTextAnimator() {
    }

    public static void draw(FontType font, String key, String text, float x, float y, float size, int color) {
        if (text == null) {
            text = "";
        }
        String initialText = text;
        long now = System.currentTimeMillis();
        Entry entry = ENTRIES.computeIfAbsent(key, k -> new Entry(initialText));
        if (!text.equals(entry.current)) {
            entry.previous = entry.current;
            entry.current = text;
            entry.changedAt = now;
        }
        entry.lastUse = now;
        TimerTextAnimator.cleanup(now);
        float progress = Math.min(1.0f, (float)(now - entry.changedAt) / 170.0f);
        int baseAlpha = color >>> 24 & 0xFF;
        if (baseAlpha == 0) {
            baseAlpha = 255;
        }
        String previous = entry.previous;
        String current = entry.current;
        int maxLen = Math.max(previous.length(), current.length());
        float cursor = x;
        for (int i = 0; i < maxLen; ++i) {
            boolean animate;
            char oldChar = i < previous.length() ? previous.charAt(i) : (char)'\u0000';
            char newChar = i < current.length() ? current.charAt(i) : (char)'\u0000';
            float oldW = oldChar == '\u0000' ? 0.0f : Render2D.textWidth(font, String.valueOf(oldChar), size);
            float newW = newChar == '\u0000' ? 0.0f : Render2D.textWidth(font, String.valueOf(newChar), size);
            float charW = Math.max(oldW, newW);
            boolean bl = animate = Character.isDigit(oldChar) && Character.isDigit(newChar) && oldChar != newChar && progress < 1.0f;
            if (animate) {
                int oldAlpha = (int)((float)baseAlpha * (1.0f - progress));
                int newAlpha = (int)((float)baseAlpha * progress);
                Render2D.text(font, String.valueOf(oldChar), cursor, y - progress * 5.0f, size, TimerTextAnimator.replaceAlpha(color, oldAlpha));
                Render2D.text(font, String.valueOf(newChar), cursor, y + (1.0f - progress) * 5.0f, size, TimerTextAnimator.replaceAlpha(color, newAlpha));
            } else if (newChar != '\u0000') {
                Render2D.text(font, String.valueOf(newChar), cursor, y, size, color);
            }
            cursor += charW;
        }
    }

    private static void cleanup(long now) {
        if (ENTRIES.size() < 512) {
            return;
        }
        ENTRIES.entrySet().removeIf(e -> now - ((Entry)e.getValue()).lastUse > 10000L);
    }

    private static int replaceAlpha(int color, int newAlpha) {
        return color & 0xFFFFFF | Math.max(0, Math.min(255, newAlpha)) << 24;
    }

    private static final class Entry {
        private String previous;
        private String current;
        private long changedAt;
        private long lastUse;

        private Entry(String text) {
            this.previous = text;
            this.current = text;
            this.lastUse = this.changedAt = System.currentTimeMillis();
        }
    }
}

