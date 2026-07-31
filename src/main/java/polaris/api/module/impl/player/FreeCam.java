package polaris.api.module.impl.player;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.OtherClientPlayerEntity;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.CameraPositionEvent;
import polaris.api.events.impl.ChunkOcclusionEvent;
import polaris.api.events.impl.InputEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.move.MoveUtil;

public final class FreeCam
extends Module {
    private static final int FAKE_PLAYER_ENTITY_ID = -81374659;
    private static FreeCam instance;
    private final NumberSetting speedSetting = this.register(new NumberSetting("Speed", "Free camera speed.", 2.0, 0.5, 5.0, 0.1));
    private final BooleanSetting freezeSetting = this.register(new BooleanSetting("Freeze", "Freeze player on place.", false));
    public Vec3d pos;
    public Vec3d prevPos;
    private OtherClientPlayerEntity fakePlayerEntity;

    public FreeCam() {
        super("Free Cam", "Detached free camera.", ModuleCategory.PLAYER);
        instance = this;
    }

    public static FreeCam getInstance() {
        return instance;
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        Vec3d cameraPos = client.gameRenderer != null && client.gameRenderer.getCamera() != null ? client.gameRenderer.getCamera().getCameraPos() : (client.player != null ? client.player.getEyePos() : Vec3d.ZERO);
        this.pos = this.isFinite(cameraPos) ? cameraPos : Vec3d.ZERO;
        this.prevPos = this.pos;
        this.spawnFakePlayerEntity(client);
    }

    @Override
    protected void onDisable() {
        this.resetRuntimeState();
        this.removeFakePlayerEntity(MinecraftClient.getInstance());
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (event.getPacket() instanceof PlayerMoveC2SPacket && ((Boolean)this.freezeSetting.getValue()).booleanValue()) {
            event.setCancelled(true);
        } else if (event.getPacket() instanceof PlayerRespawnS2CPacket || event.getPacket() instanceof GameJoinS2CPacket) {
            this.setEnabled(false);
        }
    }

    @SubscribeEvent
    private void onInput(InputEvent event) {
        if (this.pos == null) {
            return;
        }
        float speed = this.speedSetting.getFloat();
        double[] motion = MoveUtil.calculateDirection(event.forward(), event.sideways(), speed);
        this.prevPos = this.pos;
        this.pos = this.pos.add(motion[0], event.getInput().comp_3163() ? (double)speed : (event.getInput().comp_3164() ? (double)(-speed) : 0.0), motion[1]);
        event.inputNone();
    }

    @SubscribeEvent
    private void onCameraPosition(CameraPositionEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.isFinite(this.prevPos) || !this.isFinite(this.pos)) {
            Vec3d fallback;
            this.prevPos = fallback = this.isFinite(event.getPos()) ? event.getPos() : (client.player != null ? client.player.getEyePos() : Vec3d.ZERO);
            this.pos = fallback;
        }
        if (this.isFinite(this.pos)) {
            float tickDelta = client.getRenderTickCounter() != null ? MathHelper.clamp((float)client.getRenderTickCounter().getTickProgress(false), (float)0.0f, (float)1.0f) : 1.0f;
            event.setPos(this.prevPos.lerp(this.pos, (double)tickDelta));
        }
        if (client.options != null) {
            client.options.setPerspective(Perspective.FIRST_PERSON);
        }
    }

    @SubscribeEvent
    private void onChunkOcclusion(ChunkOcclusionEvent event) {
        event.setCancelled(true);
    }

    public boolean hasDetachedCameraState() {
        return this.isFinite(this.pos) || this.isFinite(this.prevPos) || this.fakePlayerEntity != null;
    }

    public void resetRuntimeState() {
        this.pos = null;
        this.prevPos = null;
    }

    private void spawnFakePlayerEntity(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            return;
        }
        this.removeFakePlayerEntity(client);
        GameProfile profile = new GameProfile(UUID.randomUUID(), this.resolveProfileName(client.player.getGameProfile()));
        OtherClientPlayerEntity fake = new OtherClientPlayerEntity(client.world, profile);
        fake.setId(-81374659);
        fake.copyPositionAndRotation((Entity)client.player);
        fake.setYaw(client.player.getYaw());
        fake.setPitch(client.player.getPitch());
        fake.setHeadYaw(client.player.getHeadYaw());
        fake.setSprinting(client.player.isSprinting());
        fake.setSneaking(client.player.isSneaking());
        fake.setPose(client.player.getPose());
        fake.setHealth(client.player.getHealth());
        fake.setAbsorptionAmount(client.player.getAbsorptionAmount());
        for (int i = 0; i < client.player.getInventory().size(); ++i) {
            fake.getInventory().setStack(i, client.player.getInventory().getStack(i).copy());
        }
        fake.getInventory().setSelectedSlot(client.player.getInventory().getSelectedSlot());
        client.world.addEntity((Entity)fake);
        this.fakePlayerEntity = fake;
    }

    private void removeFakePlayerEntity(MinecraftClient client) {
        if (client.world != null) {
            client.world.removeEntity(-81374659, Entity.RemovalReason.DISCARDED);
            if (this.fakePlayerEntity != null && this.fakePlayerEntity.getId() != -81374659) {
                client.world.removeEntity(this.fakePlayerEntity.getId(), Entity.RemovalReason.DISCARDED);
            }
        }
        if (this.fakePlayerEntity != null) {
            this.fakePlayerEntity.discard();
        }
        this.fakePlayerEntity = null;
    }

    private boolean isFinite(Vec3d vec) {
        return vec != null && Double.isFinite(vec.x) && Double.isFinite(vec.y) && Double.isFinite(vec.z);
    }

    private String resolveProfileName(GameProfile profile) {
        String name;
        Object value = this.invokeProfileMethod(profile, "name");
        if (!(value instanceof String)) {
            value = this.invokeProfileMethod(profile, "getName");
        }
        return value instanceof String ? (name = (String)value) : "FreeCam";
    }

    private Object invokeProfileMethod(GameProfile profile, String methodName) {
        try {
            return GameProfile.class.getMethod(methodName, new Class[0]).invoke((Object)profile, new Object[0]);
        }
        catch (ReflectiveOperationException ignored) {
            return null;
        }
    }
}

