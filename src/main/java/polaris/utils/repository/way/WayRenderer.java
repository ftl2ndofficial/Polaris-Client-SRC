package polaris.utils.repository.way;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.visual.esp.EspGeometry;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.repository.way.Way;

public final class WayRenderer {
    private final Style style = new Style();
    private final SmoothAnimation bobAnimation = new SmoothAnimation();
    private final List<RenderEntry> entries = new ArrayList<RenderEntry>();
    private final Map<WayKey, DistanceState> distanceStates = new HashMap<WayKey, DistanceState>();
    private boolean bobDown;
    private boolean bobStarted;
    private float frameBobOffset;
    private long frameTimeMillis;

    public Style style() {
        return this.style;
    }

    public void beginFrame() {
        this.entries.clear();
        this.frameTimeMillis = System.currentTimeMillis();
        this.pruneDistanceStates();
        this.frameBobOffset = this.bobOffset();
    }

    public void queue(MinecraftClient mc, Way way, EspGeometry.ScreenPoint screen, double distance) {
        float rawCenterY;
        float rawY;
        if (mc == null || mc.getWindow() == null || way == null || screen == null) {
            return;
        }
        if (!Double.isFinite(screen.x()) || !Double.isFinite(screen.y()) || !Double.isFinite(screen.z()) || screen.z() < 0.0) {
            return;
        }
        DistanceState distanceState = this.distanceStates.computeIfAbsent(WayKey.of(way), key -> new DistanceState());
        int displayDistance = distanceState.update(distance, this.frameTimeMillis, this.style);
        String nameText = way.name();
        String separatorText = " - ";
        String distanceText = this.formatDistance(displayDistance);
        float nameWidth = Render2D.textWidth(FontType.SEMIBOLD, nameText, this.style.textSize);
        float separatorWidth = Render2D.textWidth(FontType.SEMIBOLD, separatorText, this.style.textSize);
        float distanceWidth = Render2D.textWidth(FontType.SEMIBOLD, distanceText, this.style.textSize);
        float distanceSlotWidth = distanceState.stableSlotWidth(Math.max(distanceWidth, this.minDistanceSlotWidth()));
        float width = nameWidth + separatorWidth + distanceSlotWidth + this.style.paddingX * 2.0f;
        float height = this.style.height;
        int screenWidth = mc.getWindow().getScaledWidth();
        int screenHeight = mc.getWindow().getScaledHeight();
        float rawCenterX = (float)screen.x();
        float rawX = rawCenterX - width * 0.5f;
        if (this.isOutsideScreen(rawX, rawY = (rawCenterY = (float)screen.y()) - height * 0.5f, width, height, screenWidth, screenHeight)) {
            return;
        }
        ScreenCenter smoothedCenter = distanceState.updateScreen(rawCenterX, rawCenterY, this.frameTimeMillis, this.style);
        float centerX = smoothedCenter.x();
        float centerY = smoothedCenter.y();
        float x = centerX - width * 0.5f;
        float y = centerY - height * 0.5f;
        if (this.style.snapLabelToPixel) {
            x = Math.round(x);
            y = Math.round(y);
            centerX = x + width * 0.5f;
        }
        float radius = this.safeRadius(width, height, this.style.radius);
        float accentRadius = this.safeRadius(this.style.accentSize, this.style.accentSize, this.style.accentRadius);
        float accentY = y + height + this.style.accentOffsetY + this.frameBobOffset;
        this.entries.add(new RenderEntry(nameText, separatorText, distanceText, x, y, centerX, width, height, radius, accentRadius, accentY, nameWidth, separatorWidth, distanceWidth, distanceSlotWidth));
    }

    public void renderQueued(DrawContext graphics) {
        if (graphics == null || this.entries.isEmpty()) {
            return;
        }
        for (RenderEntry entry : this.entries) {
            this.renderBackground(entry);
        }
        graphics.createNewRootLayer();
        Render2D.beginFrame(graphics);
        for (RenderEntry entry : this.entries) {
            this.renderText(entry);
        }
        graphics.createNewRootLayer();
        Render2D.beginFrame(graphics);
    }

    private void renderBackground(RenderEntry entry) {
        float x = entry.x();
        float y = entry.y();
        float width = entry.width();
        float height = entry.height();
        float radius = entry.radius();
        Render2D.blur(x, y, width, height, radius, this.style.blurRadius, 1.0f, this.style.blurColor);
        Render2D.rect(x, y, width, height, radius, this.style.backgroundColor);
        Render2D.outline(x, y, width, height, radius, this.style.outlineWidth, this.style.outlineColor);
        Render2D.rect(entry.centerX() + this.style.accentOffsetX, entry.accentY(), this.style.accentSize, this.style.accentSize, entry.accentRadius(), this.style.accentColor);
    }

    private void renderText(RenderEntry entry) {
        float textX = entry.x() + this.style.paddingX;
        float textY = entry.y() + this.style.textOffsetY;
        if (this.style.snapTextToPixel) {
            textX = Math.round(textX);
            textY = Math.round(textY);
        }
        float separatorX = textX + entry.nameWidth();
        float distanceX = textX + entry.nameWidth() + entry.separatorWidth();
        if (this.style.snapTextToPixel) {
            separatorX = Math.round(separatorX);
            distanceX = Math.round(distanceX);
        }
        int passes = Math.max(1, this.style.textStrengthPasses);
        for (int i = 0; i < passes; ++i) {
            Render2D.text(FontType.SEMIBOLD, entry.nameText(), textX, textY, this.style.textSize, this.style.textColor);
            Render2D.text(FontType.SEMIBOLD, entry.separatorText(), separatorX, textY, this.style.textSize, this.style.textColor);
            Render2D.text(FontType.SEMIBOLD, entry.distanceText(), distanceX, textY, this.style.textSize, this.style.textColor);
        }
    }

    private String formatDistance(int distance) {
        return String.format(Locale.ROOT, "%dm", Math.max(0, distance));
    }

    private float minDistanceSlotWidth() {
        int digits = Math.max(1, this.style.minDistanceIntegerDigits);
        return Render2D.textWidth(FontType.SEMIBOLD, "8".repeat(digits) + "m", this.style.textSize);
    }

    private float bobOffset() {
        if (!this.style.bobEnabled || this.style.bobAmplitude <= 0.0f) {
            this.bobStarted = false;
            this.bobAnimation.set(0.0);
            return 0.0f;
        }
        if (!this.bobStarted) {
            this.bobStarted = true;
            this.bobDown = true;
            this.bobAnimation.set(-1.0);
            this.bobAnimation.run(1.0, this.style.bobDuration, Easings.EXPO_IN_OUT);
        } else if (!this.bobAnimation.isAlive()) {
            this.bobDown = !this.bobDown;
            this.bobAnimation.run(this.bobDown ? 1.0 : -1.0, this.style.bobDuration, Easings.EXPO_IN_OUT);
        }
        this.bobAnimation.update();
        return this.bobAnimation.get() * this.style.bobAmplitude;
    }

    private boolean isOutsideScreen(float x, float y, float width, float height, int screenWidth, int screenHeight) {
        float minY = y;
        float maxY = y + height + this.style.accentOffsetY + this.style.accentSize + Math.abs(this.style.bobAmplitude);
        float margin = this.style.offscreenMargin;
        return x + width < -margin || x > (float)screenWidth + margin || maxY < -margin || minY > (float)screenHeight + margin;
    }

    private float safeRadius(float width, float height, float radius) {
        return MathHelper.clamp((float)radius, (float)0.0f, (float)Math.max(0.0f, Math.min(width, height) * 0.5f));
    }

    private void pruneDistanceStates() {
        Iterator<DistanceState> iterator = this.distanceStates.values().iterator();
        while (iterator.hasNext()) {
            DistanceState state = iterator.next();
            if (state.lastSeenMillis <= 0L || this.frameTimeMillis - state.lastSeenMillis <= this.style.distanceStateLifetimeMillis) continue;
            iterator.remove();
        }
    }

    public static final class Style {
        public float textSize = 7.0f;
        public float paddingX = 5.0f;
        public float height = 12.0f;
        public float screenPadding = 4.0f;
        public float radius = 2.0f;
        public float blurRadius = 8.0f;
        public float outlineWidth = 0.4f;
        public float textOffsetY = 1.5f;
        public float accentOffsetX = -2.0f;
        public float accentOffsetY = 3.0f;
        public float accentSize = 6.0f;
        public float accentRadius = 12.0f;
        public float offscreenMargin = 4.0f;
        public float bobAmplitude = 3.0f;
        public double bobDuration = 1.15;
        public double screenSmoothingSpeed = 32.0;
        public float screenSnapDistance = 85.0f;
        public long screenResyncMillis = 120L;
        public double distanceHysteresis = 0.12;
        public int distanceSnapBlocks = 8;
        public int minDistanceIntegerDigits = 5;
        public long distanceStateLifetimeMillis = 10000L;
        public boolean bobEnabled = true;
        public boolean snapLabelToPixel = true;
        public boolean snapTextToPixel = true;
        public int textStrengthPasses = 2;
        public int backgroundColor = ColorUtil.rgba(13, 13, 13, 150);
        public int outlineColor = ColorUtil.rgba(128, 128, 128, 90);
        public int accentColor = ColorUtil.rgba(127, 242, 255, 230);
        public int textColor = ColorUtil.rgba(255, 255, 255, 255);
        public int blurColor = ColorUtil.rgba(255, 255, 255, 255);
    }

    private record WayKey(String name, BlockPos pos, String server) {
        private static WayKey of(Way way) {
            return new WayKey(way.name(), way.pos(), way.server());
        }
    }

    private static final class DistanceState {
        private int displayDistance;
        private float distanceSlotWidth;
        private float screenX;
        private float screenY;
        private long lastScreenUpdateMillis;
        private long lastSeenMillis;
        private boolean initialized;
        private boolean screenInitialized;

        private DistanceState() {
        }

        private int update(double targetDistance, long now, Style style) {
            this.lastSeenMillis = now;
            int target = Math.max(0, (int)Math.floor(targetDistance));
            if (!this.initialized) {
                this.initialized = true;
                this.displayDistance = target;
                return target;
            }
            if (Math.abs(target - this.displayDistance) >= style.distanceSnapBlocks) {
                this.displayDistance = target;
            } else if (target > this.displayDistance && targetDistance >= (double)this.displayDistance + 1.0 + style.distanceHysteresis) {
                this.displayDistance = target;
            } else if (target < this.displayDistance && targetDistance <= (double)this.displayDistance - style.distanceHysteresis) {
                this.displayDistance = target;
            }
            return this.displayDistance;
        }

        private float stableSlotWidth(float wantedWidth) {
            this.distanceSlotWidth = Math.max(this.distanceSlotWidth, wantedWidth);
            return this.distanceSlotWidth;
        }

        private ScreenCenter updateScreen(float targetX, float targetY, long now, Style style) {
            if (!(this.screenInitialized && Float.isFinite(this.screenX) && Float.isFinite(this.screenY))) {
                return this.snapScreen(targetX, targetY, now);
            }
            long elapsedMillis = Math.max(0L, now - this.lastScreenUpdateMillis);
            float dx = targetX - this.screenX;
            float dy = targetY - this.screenY;
            float distance = MathHelper.sqrt((float)(dx * dx + dy * dy));
            if (elapsedMillis > style.screenResyncMillis || distance >= style.screenSnapDistance) {
                return this.snapScreen(targetX, targetY, now);
            }
            this.lastScreenUpdateMillis = now;
            double deltaSeconds = Math.min((double)elapsedMillis / 1000.0, 0.08);
            float factor = (float)(1.0 - Math.exp(-Math.max(1.0, style.screenSmoothingSpeed) * deltaSeconds));
            this.screenX += dx * factor;
            this.screenY += dy * factor;
            return new ScreenCenter(this.screenX, this.screenY);
        }

        private ScreenCenter snapScreen(float targetX, float targetY, long now) {
            this.screenInitialized = true;
            this.screenX = targetX;
            this.screenY = targetY;
            this.lastScreenUpdateMillis = now;
            return new ScreenCenter(this.screenX, this.screenY);
        }
    }

    private record ScreenCenter(float x, float y) {
    }

    private record RenderEntry(String nameText, String separatorText, String distanceText, float x, float y, float centerX, float width, float height, float radius, float accentRadius, float accentY, float nameWidth, float separatorWidth, float distanceWidth, float distanceSlotWidth) {
    }
}

