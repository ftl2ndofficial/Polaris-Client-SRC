package polaris.api.drag.impl;

import java.util.Locale;
import polaris.api.drag.impl.HudPanel;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.ai.AiRotationStatus;
import polaris.api.module.impl.combat.aura.ai.AiRotationTrainer;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class AiStatusHud
extends HudPanel {
    private final SmoothAnimation showAnim = new SmoothAnimation();
    private final SmoothAnimation pulseAnim = new SmoothAnimation();

    public AiStatusHud() {
        super("aistatus", "AI Status", 140.0f, 52.0f, 220.0f, 48.0f);
    }

    @Override
    public void render() {
        if (this.mc.player == null || this.mc.world == null) {
            this.contentVisible(false);
            return;
        }
        AiRotationStatus st = AiRotationTrainer.resolve11();
        AuraModule aura = AuraModule.getInstance();
        boolean want = aura != null && aura.isEnabled() && aura.mode.is("AI") || AiRotationTrainer.isFlag() || st.training() || System.currentTimeMillis() - st.updatedAtMs() < 2000L;
        float a = this.contentAlpha(want);
        if (a <= 0.01f) {
            return;
        }
        String title = "AI Aura";
        String status = st.text();
        String meta = "Frames " + st.queuedRecords() + "  Saved " + st.writtenRecords();
        float tw = Math.max(160.0f, Math.max(Render2D.textWidth(FontType.BOLD, title, 11.0f) + Render2D.textWidth(FontType.BOLD, status, 9.0f) + 56.0f, Render2D.textWidth(FontType.BOLD, meta, 8.0f) + 48.0f));
        this.size(tw, 48.0f);
        float x = this.drag.x();
        float y = this.drag.y();
        int accent = this.statusColor(st, a);
        AiStatusHud.drawPanel(x, y, tw, 48.0f, (int)(230.0f * a), 8.0f);
        boolean busy = st.training() || status.toLowerCase(Locale.ROOT).contains("recording") || status.toLowerCase(Locale.ROOT).contains("replay");
        this.pulseAnim.update();
        this.pulseAnim.run(busy ? 1.0 : 0.0, 0.2f, Easings.EXPO_OUT, true);
        float p = this.pulseAnim.get() * (0.5f + 0.5f * (float)Math.sin((double)System.currentTimeMillis() / 180.0));
        float cx = x + 18.0f;
        float cy = y + 24.0f;
        int ar = accent >> 16 & 0xFF;
        int ag = accent >> 8 & 0xFF;
        int ab = accent & 0xFF;
        Render2D.rect(cx - 6.0f - p * 3.0f, cy - 6.0f - p * 3.0f, 12.0f + p * 6.0f, 12.0f + p * 6.0f, 6.0f + p * 3.0f, ColorUtil.rgba(ar, ag, ab, (int)(42.0f * a * (1.0f - p * 0.5f))));
        Render2D.rect(cx - 3.0f, cy - 3.0f, 6.0f, 6.0f, 3.0f, accent);
        Render2D.text(FontType.BOLD, title, x + 32.0f, y + 12.0f, 11.0f, ColorUtil.rgba(245, 248, 255, (int)(246.0f * a)));
        float sw = Render2D.textWidth(FontType.BOLD, status, 9.0f);
        Render2D.text(FontType.BOLD, status, x + tw - 12.0f - sw, y + 13.0f, 9.0f, ColorUtil.rgba(200, 208, 220, (int)(220.0f * a)));
        Render2D.text(FontType.BOLD, meta, x + 32.0f, y + 30.0f, 8.0f, ColorUtil.rgba(155, 165, 180, (int)(165.0f * a)));
    }

    private int statusColor(AiRotationStatus st, float a) {
        String t = st.text().toLowerCase(Locale.ROOT);
        int alpha = (int)(255.0f * a);
        if (t.contains("failed") || t.contains("error") || t.contains("missing")) {
            return ColorUtil.rgba(255, 96, 112, alpha);
        }
        if (st.training()) {
            return ColorUtil.rgba(255, 198, 92, alpha);
        }
        if (st.loadingModel()) {
            return ColorUtil.rgba(120, 176, 255, alpha);
        }
        if (t.contains("recording")) {
            return ColorUtil.rgba(92, 235, 182, alpha);
        }
        if (t.contains("replay") || t.contains("ready") || t.contains("brain")) {
            return ColorUtil.rgba(128, 226, 255, alpha);
        }
        return ColorUtil.rgba(120, 180, 255, alpha);
    }
}

