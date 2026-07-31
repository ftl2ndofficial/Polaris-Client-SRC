package polaris.api.module.impl.combat.macetarget.stage;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.module.impl.combat.macetarget.armor.ArmorSwapHandler;
import polaris.api.module.impl.combat.macetarget.armor.FireworkHandler;
import polaris.api.module.impl.combat.macetarget.attack.AttackHandler;
import polaris.api.module.impl.combat.macetarget.state.MaceState;
import polaris.utils.inventory.lookup.InventoryUtils;

public class StageHandler {
    private static final MinecraftClient MC = MinecraftClient.getInstance();
    private final ArmorSwapHandler armorSwapHandler;
    private final FireworkHandler fireworkHandler;
    private final AttackHandler attackHandler;
    private final StopWatch fireworkTimer;
    private MaceState.Stage stage = MaceState.Stage.PREPARE;
    private boolean silentMode = true;
    private boolean reallyWorldMode;
    private float height = 30.0f;

    public StageHandler(ArmorSwapHandler armorSwapHandler, FireworkHandler fireworkHandler, AttackHandler attackHandler, StopWatch fireworkTimer) {
        this.armorSwapHandler = armorSwapHandler;
        this.fireworkHandler = fireworkHandler;
        this.attackHandler = attackHandler;
        this.fireworkTimer = fireworkTimer;
    }

    public MaceState.Stage getStage() {
        return this.stage;
    }

    public void setSilentMode(boolean silentMode) {
        this.silentMode = silentMode;
    }

    public void setReallyWorldMode(boolean reallyWorldMode) {
        this.reallyWorldMode = reallyWorldMode;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public void handlePrepare(boolean hasElytra) {
        if (!hasElytra) {
            int slot = InventoryUtils.findElytraSlot();
            if (slot != -1) {
                this.armorSwapHandler.startSwap(slot, this.silentMode);
            }
            return;
        }
        this.stage = MaceState.Stage.FLYING_UP;
        this.fireworkTimer.reset();
    }

    public void handleFlyingUp(LivingEntity target, boolean hasElytra) {
        if (StageHandler.MC.player == null) {
            return;
        }
        if (!hasElytra) {
            this.stage = MaceState.Stage.PREPARE;
            return;
        }
        if (StageHandler.MC.player.isGliding() && this.fireworkTimer.finished(300.0)) {
            this.fireworkHandler.useFirework(this.silentMode);
            this.fireworkTimer.reset();
        }
        if (StageHandler.MC.player.getY() - target.getY() >= (double)this.height) {
            this.stage = MaceState.Stage.TARGETTING;
        }
    }

    public void handleTargetting(LivingEntity target) {
        int slot;
        if (StageHandler.MC.player == null) {
            return;
        }
        if (InventoryUtils.hasElytra() && StageHandler.MC.player.distanceTo((Entity)target) < 12.0f && !this.armorSwapHandler.isActive() && (slot = InventoryUtils.findChestArmorSlot()) != -1) {
            this.armorSwapHandler.startSwap(slot, this.silentMode);
        }
        if (StageHandler.MC.player.distanceTo((Entity)target) < 16.0f) {
            this.stage = MaceState.Stage.ATTACKING;
        }
    }

    public void handleAttacking(LivingEntity target, boolean hasElytra) {
        if (StageHandler.MC.player == null) {
            return;
        }
        if (hasElytra && !this.armorSwapHandler.isActive()) {
            int slot = InventoryUtils.findChestArmorSlot();
            if (slot != -1) {
                this.armorSwapHandler.startSwap(slot, this.silentMode);
            }
            return;
        }
        if (!hasElytra && !this.armorSwapHandler.isActive() && StageHandler.MC.player.distanceTo((Entity)target) < 5.0f) {
            this.attackHandler.setPendingAttack(true);
            if (this.reallyWorldMode) {
                this.attackHandler.setShouldDisableAfterAttack(true);
            } else {
                this.stage = MaceState.Stage.FLYING_UP;
                this.fireworkTimer.reset();
            }
        }
    }

    public void reset() {
        this.stage = MaceState.Stage.PREPARE;
    }
}

