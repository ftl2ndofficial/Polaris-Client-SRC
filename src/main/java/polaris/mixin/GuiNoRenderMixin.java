package polaris.mixin;

import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.visual.Hud;
import polaris.api.module.impl.visual.NoRender;

@Mixin(value={InGameHud.class})
public abstract class GuiNoRenderMixin {
    @Inject(method={"renderNauseaOverlay(Lnet/minecraft/DrawContext;F)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$confusion(DrawContext graphics, float nauseaStrength, CallbackInfo ci) {
        if (NoRender.isActive("Nausea")) {
            ci.cancel();
        }
    }

    @Inject(method={"renderScoreboardSidebar(Lnet/minecraft/DrawContext;Lnet/minecraft/RenderTickCounter;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$scoreboard(DrawContext graphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
        if (NoRender.isActive("Scoreboard")) {
            ci.cancel();
        }
    }

    @Inject(method={"renderBossBarHud(Lnet/minecraft/DrawContext;Lnet/minecraft/RenderTickCounter;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$bossOverlay(DrawContext graphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
        if (NoRender.isActive("Bossbar")) {
            ci.cancel();
        }
    }

    @Inject(method={"renderHotbar(Lnet/minecraft/DrawContext;Lnet/minecraft/RenderTickCounter;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$hotbar(DrawContext graphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
        if (!Hud.shouldRenderCustomHotbar()) {
            return;
        }
        ci.cancel();
        float pt = 0.0f;
        try {
            pt = deltaTracker.getTickProgress(false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Hud.renderCustomHotbarNow(graphics, pt);
    }
}

