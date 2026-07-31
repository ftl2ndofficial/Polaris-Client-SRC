package polaris.api.module.impl.visual.richdog;

import net.minecraft.client.render.RenderLayers;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.visual.richdog.PetBrain;
import polaris.api.module.impl.visual.richdog.PetModel;
import polaris.api.settings.impl.ModeSetting;

public final class RichDog
extends Module {
    private static final Identifier TEX_JACK_RUSSELL = Identifier.of((String)"cataclysm", (String)"textures/djekrussel.png");
    private static final Identifier TEX_DACHSHUND = Identifier.of((String)"cataclysm", (String)"textures/taksa.png");
    private final PetModel model = new PetModel();
    private final PetBrain brain = new PetBrain();
    private final ModeSetting skin = this.register(new ModeSetting("Skin", "Dog breed.", "Jack Russell", "Jack Russell", "Dachshund"));

    public RichDog() {
        super("Richi Dog", "A loyal follower dog.", ModuleCategory.VISUAL);
    }

    @Override
    protected void onDisable() {
        this.brain.setEntity(null);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        this.brain.setEntity((PlayerEntity)client.player);
        this.brain.onUpdate();
    }

    @SubscribeEvent
    private void onRender(WorldRenderEvent event) {
        if (RichDog.mc.player == null || RichDog.mc.world == null) {
            return;
        }
        this.brain.setEntity((PlayerEntity)RichDog.mc.player);
        MatrixStack pose = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        Vec3d cam = RichDog.mc.gameRenderer.getCamera().getCameraPos();
        Vec3d render = this.brain.getPos().subtract(cam);
        Identifier texture = this.skin.is("Dachshund") ? TEX_DACHSHUND : TEX_JACK_RUSSELL;
        VertexConsumer consumer = provider.getBuffer(RenderLayers.entityCutoutNoCull((Identifier)texture));
        pose.push();
        pose.translate(render.x, render.y, render.z);
        this.model.setupAnim((float)RichDog.mc.player.age + event.getPartialTicks(), this.brain);
        this.model.render(pose, consumer, 0xF000F0, OverlayTexture.DEFAULT_UV, this.brain);
        pose.pop();
        provider.draw(RenderLayers.entityCutoutNoCull((Identifier)texture));
    }
}

