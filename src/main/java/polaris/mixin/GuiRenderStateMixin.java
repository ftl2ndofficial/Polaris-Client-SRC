package polaris.mixin;

import net.minecraft.client.gui.render.state.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.access.GuiRenderStateLayerAccessor;

@Mixin(value={GuiRenderState.class})
public abstract class GuiRenderStateMixin
implements GuiRenderStateLayerAccessor {
    @Unique
    private int cataclysm$layerSerial;

    @Override
    public int cataclysm$getLayerSerial() {
        return this.cataclysm$layerSerial;
    }

    @Inject(method={"createNewRootLayer()V"}, at={@At(value="RETURN")})
    private void cataclysm$trackNextStratum(CallbackInfo ci) {
        ++this.cataclysm$layerSerial;
    }

    @Inject(method={"goUpLayer()V"}, at={@At(value="RETURN")})
    private void cataclysm$trackUpLayer(CallbackInfo ci) {
        ++this.cataclysm$layerSerial;
    }

    @Inject(method={"clear()V"}, at={@At(value="HEAD")})
    private void cataclysm$resetLayerSerial(CallbackInfo ci) {
        this.cataclysm$layerSerial = 0;
    }
}

