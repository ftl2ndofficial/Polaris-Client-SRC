package polaris.mixin;

import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.visual.Animations;

@Mixin(value={PlayerListHud.class})
public class PlayerTabOverlayMixin {
    @Unique
    private boolean cataclysm$tabScaled;

    @Inject(method={"render(Lnet/minecraft/DrawContext;ILnet/minecraft/Scoreboard;Lnet/minecraft/ScoreboardObjective;)V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$scaleTabStart(DrawContext graphics, int width, Scoreboard scoreboard, ScoreboardObjective objective, CallbackInfo ci) {
        this.cataclysm$tabScaled = false;
        if (!Animations.tabEnabled()) {
            return;
        }
        float scale = Animations.tabScale();
        float centerX = (float)width / 2.0f;
        graphics.getMatrices().pushMatrix();
        graphics.getMatrices().translate(centerX, 0.0f);
        graphics.getMatrices().scale(scale, scale);
        graphics.getMatrices().translate(-centerX, 0.0f);
        this.cataclysm$tabScaled = true;
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;ILnet/minecraft/Scoreboard;Lnet/minecraft/ScoreboardObjective;)V"}, at={@At(value="TAIL")}, require=0)
    private void cataclysm$scaleTabEnd(DrawContext graphics, int width, Scoreboard scoreboard, ScoreboardObjective objective, CallbackInfo ci) {
        if (this.cataclysm$tabScaled) {
            graphics.getMatrices().popMatrix();
            this.cataclysm$tabScaled = false;
        }
    }
}

