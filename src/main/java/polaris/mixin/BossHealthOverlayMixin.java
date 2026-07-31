package polaris.mixin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.drag.impl.DynamicIsland;
import polaris.mixin.accessor.BossHealthOverlayAccessor;

@Mixin(value={BossBarHud.class})
public abstract class BossHealthOverlayMixin {
    @Unique
    private final List<Map.Entry<UUID, ClientBossBar>> cataclysm$hidden = new ArrayList<Map.Entry<UUID, ClientBossBar>>();
    @Unique
    private boolean cataclysm$pushed;

    @Inject(method={"render(Lnet/minecraft/DrawContext;)V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$beforeBossBars(DrawContext graphics, CallbackInfo ci) {
        this.cataclysm$restoreHidden();
        this.cataclysm$pushed = false;
        if (!DynamicIsland.isLive()) {
            return;
        }
        try {
            float offset;
            Map<UUID, ClientBossBar> events = ((BossHealthOverlayAccessor)((Object)this)).cataclysm$getEvents();
            if (events != null && !events.isEmpty()) {
                Iterator<Map.Entry<UUID, ClientBossBar>> it = events.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<UUID, ClientBossBar> entry = it.next();
                    if (!DynamicIsland.isIntegratedBossbar(entry.getValue())) continue;
                    this.cataclysm$hidden.add(Map.entry(entry.getKey(), entry.getValue()));
                    it.remove();
                }
            }
            if ((offset = DynamicIsland.bossbarPushDown()) > 0.5f) {
                graphics.getMatrices().pushMatrix();
                graphics.getMatrices().translate(0.0f, offset);
                this.cataclysm$pushed = true;
            }
        }
        catch (Throwable throwable) {
            this.cataclysm$restoreHidden();
            this.cataclysm$pushed = false;
        }
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;)V"}, at={@At(value="RETURN")}, require=0)
    private void cataclysm$afterBossBars(DrawContext graphics, CallbackInfo ci) {
        if (this.cataclysm$pushed) {
            this.cataclysm$pushed = false;
            try {
                graphics.getMatrices().popMatrix();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        this.cataclysm$restoreHidden();
    }

    @Unique
    private void cataclysm$restoreHidden() {
        if (this.cataclysm$hidden.isEmpty()) {
            return;
        }
        try {
            Map<UUID, ClientBossBar> events = ((BossHealthOverlayAccessor)((Object)this)).cataclysm$getEvents();
            if (events != null) {
                for (Map.Entry<UUID, ClientBossBar> entry : this.cataclysm$hidden) {
                    events.putIfAbsent(entry.getKey(), entry.getValue());
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        this.cataclysm$hidden.clear();
    }
}

