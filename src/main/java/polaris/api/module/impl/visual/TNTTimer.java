package polaris.api.module.impl.visual;

import java.util.Locale;
import net.minecraft.entity.Entity;
import net.minecraft.entity.TntEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.visual.esp.EspGeometry;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class TNTTimer
extends Module {
    public TNTTimer() {
        super("TNT Timer", "Shows TNT fuse time and estimated damage.", ModuleCategory.VISUAL);
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (!this.isEnabled() || TNTTimer.mc.world == null || TNTTimer.mc.player == null) {
            return;
        }
        if (event.getLayer() != DrawEvent.Layer.GAME && event.getLayer() != DrawEvent.Layer.CHAT_OVERLAY) {
            return;
        }
        EspGeometry.ProjectionContext ctx = EspGeometry.createProjectionContext(mc, event.getPartialTicks());
        if (ctx == null) {
            return;
        }
        for (Entity e : TNTTimer.mc.world.getEntities()) {
            if (!(e instanceof TntEntity)) continue;
            TntEntity tnt = (TntEntity)e;
            float fuseSec = (float)tnt.getFuse() / 20.0f;
            String name = String.format(Locale.US, "%.1f \u0441\u0435\u043a", Float.valueOf(fuseSec));
            Vec3d world = tnt.getLerpedPos(event.getPartialTicks()).add(0.0, (double)tnt.getHeight() + 0.45, 0.0);
            EspGeometry.ScreenPoint sp = EspGeometry.projectWorldToScreenSpace(world, ctx);
            if (sp == null) continue;
            float sx = (float)sp.x();
            float sy = (float)sp.y();
            double damage = this.estimateDamage(tnt);
            boolean deadly = damage > 0.0 && (double)(TNTTimer.mc.player.getHealth() + TNTTimer.mc.player.getAbsorptionAmount()) < damage;
            float size = 8.0f;
            float nameW = Render2D.textWidth(FontType.SEMIBOLD, name, size);
            float pad = 4.0f;
            float boxH = 11.0f;
            float yOff = damage > 0.0 ? 12.0f : 0.0f;
            Render2D.rect(sx - nameW * 0.5f - pad, sy - yOff - 1.5f, nameW + pad * 2.0f, boxH, 3.0f, ColorUtil.rgba(14, 17, 21, 200));
            Render2D.text(FontType.SEMIBOLD, name, sx - nameW * 0.5f, sy - yOff, size, ColorUtil.rgba(240, 242, 248, 255));
            if (!(damage > 0.0)) continue;
            String text = deadly ? "\u0421\u043c\u0435\u0440\u0442\u0435\u043b\u044c\u043d\u043e!" : (int)damage + " \u0443\u0440\u043e\u043d\u0430";
            float tw = Render2D.textWidth(FontType.SEMIBOLD, text, size);
            int bg = deadly ? ColorUtil.rgba(180, 40, 40, 210) : ColorUtil.rgba(14, 17, 21, 200);
            int fg = deadly ? ColorUtil.rgba(255, 255, 255, 255) : ColorUtil.rgba(235, 237, 242, 255);
            Render2D.rect(sx - tw * 0.5f - pad, sy + 2.5f, tw + pad * 2.0f, boxH, 3.0f, bg);
            Render2D.text(FontType.SEMIBOLD, text, sx - tw * 0.5f, sy + 4.0f, size, fg);
        }
    }

    private double estimateDamage(TntEntity ent) {
        float power = 4.0f;
        Vec3d center = ent.getEntityPos();
        double dist = Math.sqrt(TNTTimer.mc.player.squaredDistanceTo(center));
        if (dist >= (double)power * 2.0) {
            return 0.0;
        }
        boolean blocked = TNTTimer.mc.world.raycast(new RaycastContext(center, TNTTimer.mc.player.getEyePos(), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)TNTTimer.mc.player)).getType() != HitResult.Type.MISS;
        double density = blocked ? 0.35 : 1.0;
        double impact = (1.0 - dist / ((double)power * 2.0)) * density;
        if (impact <= 0.0) {
            return 0.0;
        }
        return (int)((impact * impact + impact) / 2.0 * 7.0 * (double)power + 1.0);
    }
}

