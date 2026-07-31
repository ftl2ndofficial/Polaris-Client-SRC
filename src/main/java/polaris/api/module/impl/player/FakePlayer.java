package polaris.api.module.impl.player;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ItemConvertible;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.OtherClientPlayerEntity;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.AttackEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;

public class FakePlayer
extends Module {
    private static final int FAKE_PLAYER_ENTITY_ID = -1337001;
    private static final UUID FAKE_UUID = UUID.fromString("66123666-6666-6666-6666-666666666600");
    private static final float HIT_DAMAGE = 1.0f;
    private OtherClientPlayerEntity fake;
    private ClientWorld lastWorld;
    private double spawnX;
    private double spawnY;
    private double spawnZ;
    private float spawnYaw;
    private float spawnPitch;

    public FakePlayer() {
        super("FakePlayer", "Spawns a fake player for practice.", ModuleCategory.PLAYER);
    }

    @Override
    protected void onEnable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            this.setEnabled(false);
            return;
        }
        this.removeFake(mc);
        Object name = FakePlayer.resolveName(mc) + "_fake";
        if (((String)name).length() > 16) {
            name = ((String)name).substring(0, 16);
        }
        GameProfile profile = new GameProfile(FAKE_UUID, (String)name);
        this.fake = new OtherClientPlayerEntity(mc.world, profile);
        this.fake.setId(-1337001);
        this.spawnX = mc.player.getX();
        this.spawnY = mc.player.getY();
        this.spawnZ = mc.player.getZ();
        this.spawnYaw = mc.player.getYaw();
        this.spawnPitch = mc.player.getPitch();
        this.fake.copyPositionAndRotation((Entity)mc.player);
        this.fake.setPosition(this.spawnX, this.spawnY, this.spawnZ);
        this.fake.setYaw(this.spawnYaw);
        this.fake.setPitch(this.spawnPitch);
        this.fake.setHeadYaw(this.spawnYaw);
        this.fake.setBodyYaw(this.spawnYaw);
        this.fake.setHealth(this.fake.getMaxHealth());
        this.fake.setAbsorptionAmount(4.0f);
        this.fake.setNoGravity(true);
        this.fake.setVelocity(Vec3d.ZERO);
        this.fake.setCustomNameVisible(false);
        this.fake.setPose(mc.player.getPose());
        this.fake.timeUntilRegen = 0;
        this.fake.hurtTime = 0;
        this.fake.maxHurtTime = 0;
        for (int i = 0; i < mc.player.getInventory().size(); ++i) {
            this.fake.getInventory().setStack(i, mc.player.getInventory().getStack(i).copy());
        }
        this.fake.getInventory().setSelectedSlot(mc.player.getInventory().getSelectedSlot());
        this.fake.equipStack(EquipmentSlot.OFFHAND, new ItemStack((ItemConvertible)Items.TOTEM_OF_UNDYING));
        mc.world.addEntity((Entity)this.fake);
        this.lastWorld = mc.world;
        super.onEnable();
    }

    @Override
    protected void onDisable() {
        this.removeFake(MinecraftClient.getInstance());
        super.onDisable();
    }

    @SubscribeEvent
    public void onTick(TickEvent.Post event) {
        MinecraftClient mc = event.getClient();
        if (mc.player == null || mc.world == null || this.fake == null) {
            this.setEnabled(false);
            return;
        }
        if (mc.world != this.lastWorld || this.fake.isRemoved()) {
            this.setEnabled(false);
            return;
        }
        this.fake.setPosition(this.spawnX, this.spawnY, this.spawnZ);
        this.fake.lastX = this.spawnX;
        this.fake.lastY = this.spawnY;
        this.fake.lastZ = this.spawnZ;
        this.fake.setYaw(this.spawnYaw);
        this.fake.setPitch(this.spawnPitch);
        this.fake.setHeadYaw(this.spawnYaw);
        this.fake.setBodyYaw(this.spawnYaw);
        this.fake.setVelocity(Vec3d.ZERO);
        this.fake.setNoGravity(true);
        if (this.fake.hurtTime > 0) {
            --this.fake.hurtTime;
        }
        if (this.fake.timeUntilRegen > 0) {
            --this.fake.timeUntilRegen;
        }
    }

    @SubscribeEvent
    public void onAttack(AttackEvent event) {
        if (this.fake == null || event.getTarget() == null) {
            return;
        }
        if (event.getTarget() != this.fake && event.getTarget().getId() != this.fake.getId()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            return;
        }
        if (this.fake.timeUntilRegen > 0 || this.fake.hurtTime > 0) {
            return;
        }
        float damage = 1.0f;
        if (mc.player.fallDistance > 0.0 && !mc.player.isOnGround()) {
            damage += 1.0f;
        }
        float absorption = this.fake.getAbsorptionAmount();
        float remaining = damage;
        if (absorption > 0.0f) {
            float used = Math.min(absorption, remaining);
            this.fake.setAbsorptionAmount(absorption - used);
            remaining -= used;
        }
        if (remaining > 0.0f) {
            this.fake.setHealth(Math.max(0.0f, this.fake.getHealth() - remaining));
        }
        float hurtDir = (float)(MathHelper.atan2((double)(mc.player.getZ() - this.fake.getZ()), (double)(mc.player.getX() - this.fake.getX())) * 57.29577951308232 - (double)this.fake.getYaw());
        this.fake.animateDamage(hurtDir);
        this.fake.hurtTime = 10;
        this.fake.maxHurtTime = 10;
        this.fake.timeUntilRegen = 10;
        this.fake.knockedBack = true;
        boolean crit = mc.player.fallDistance > 0.0 && !mc.player.isOnGround();
        mc.world.playSoundClient(this.fake.getX(), this.fake.getY(), this.fake.getZ(), crit ? SoundEvents.ENTITY_PLAYER_ATTACK_CRIT : SoundEvents.ENTITY_PLAYER_ATTACK_STRONG, SoundCategory.PLAYERS, 1.0f, 1.0f, false);
        mc.world.playSoundClient(this.fake.getX(), this.fake.getY(), this.fake.getZ(), SoundEvents.ENTITY_PLAYER_HURT, SoundCategory.PLAYERS, 1.0f, 1.0f, false);
        if (this.fake.getHealth() <= 0.0f) {
            this.fake.setHealth(this.fake.getMaxHealth());
            this.fake.setAbsorptionAmount(4.0f);
            this.fake.equipStack(EquipmentSlot.OFFHAND, new ItemStack((ItemConvertible)Items.TOTEM_OF_UNDYING));
            this.fake.handleStatus((byte)35);
            mc.world.playSoundClient(this.fake.getX(), this.fake.getY(), this.fake.getZ(), SoundEvents.ITEM_TOTEM_USE, SoundCategory.PLAYERS, 1.0f, 1.0f, false);
            this.fake.timeUntilRegen = 20;
        }
    }

    public boolean isFakeEntity(Entity entity) {
        return entity != null && this.fake != null && entity.getId() == this.fake.getId();
    }

    private void removeFake(MinecraftClient client) {
        if (client != null && client.world != null) {
            client.world.removeEntity(-1337001, Entity.RemovalReason.DISCARDED);
            if (this.fake != null && this.fake.getId() != -1337001) {
                client.world.removeEntity(this.fake.getId(), Entity.RemovalReason.DISCARDED);
            }
        }
        if (this.fake != null) {
            this.fake.discard();
        }
        this.fake = null;
        this.lastWorld = null;
    }

    private static String resolveName(MinecraftClient mc) {
        if (mc.player != null) {
            String s;
            Object value2;
            GameProfile profile = mc.player.getGameProfile();
            try {
                value2 = GameProfile.class.getMethod("name", new Class[0]).invoke((Object)profile, new Object[0]);
                if (value2 instanceof String && !(s = (String)value2).isBlank()) {
                    return s;
                }
            }
            catch (ReflectiveOperationException value2) {
                // empty catch block
            }
            try {
                value2 = GameProfile.class.getMethod("getName", new Class[0]).invoke((Object)profile, new Object[0]);
                if (value2 instanceof String && !(s = (String)value2).isBlank()) {
                    return s;
                }
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                // empty catch block
            }
        }
        try {
            if (mc.getSession() != null && mc.getSession().getUsername() != null && !mc.getSession().getUsername().isBlank()) {
                return mc.getSession().getUsername();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return "Player";
    }
}

