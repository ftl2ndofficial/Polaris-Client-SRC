package polaris.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.util.PlayerInput;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import polaris.api.events.impl.InputEvent;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.AngleConstructor;
import polaris.api.module.impl.movement.InventoryMove;
import polaris.manager.Manager;
import polaris.utils.inventory.InventoryFlowManager;

@Mixin(value={KeyboardInput.class})
public abstract class KeyboardInputMixin {
    @ModifyExpressionValue(method={"tick()V"}, at={@At(value="NEW", target="(ZZZZZZZ)Lnet/minecraft/PlayerInput;")})
    private PlayerInput cataclysm$tickHook(PlayerInput original) {
        InputEvent event = Manager.postEvent(new InputEvent(original));
        InventoryFlowManager.input(event);
        return this.cataclysm$transformInput(event.getInput());
    }

    @Unique
    private PlayerInput cataclysm$transformInput(PlayerInput input) {
        MinecraftClient client = MinecraftClient.getInstance();
        AngleConnection rotationController = AngleConnection.INSTANCE;
        Angle angle = rotationController.getCurrentAngle();
        AngleConstructor plan = rotationController.getCurrentRotationPlan();
        if (client.player == null || this.cataclysm$shouldPreserveInventoryMovement() || angle == null || plan == null || !plan.isMoveCorrection() || !plan.isFreeCorrection()) {
            return input;
        }
        float deltaYaw = client.player.getYaw() - angle.getYaw();
        float z = this.cataclysm$getMovementMultiplier(input.comp_3159(), input.comp_3160());
        float x = this.cataclysm$getMovementMultiplier(input.comp_3161(), input.comp_3162());
        float radians = deltaYaw * ((float)Math.PI / 180);
        float cos = MathHelper.cos((double)radians);
        float sin = MathHelper.sin((double)radians);
        float newX = x * cos - z * sin;
        float newZ = z * cos + x * sin;
        int movementSideways = Math.round(newX);
        int movementForward = Math.round(newZ);
        return new PlayerInput(movementForward > 0, movementForward < 0, movementSideways > 0, movementSideways < 0, input.comp_3163(), input.comp_3164(), input.comp_3165());
    }

    @Unique
    private boolean cataclysm$shouldPreserveInventoryMovement() {
        InventoryMove inventoryMove = InventoryMove.getInstance();
        return inventoryMove != null && inventoryMove.shouldPreserveInventoryMovementInput();
    }

    @Unique
    private float cataclysm$getMovementMultiplier(boolean positive, boolean negative) {
        if (positive == negative) {
            return 0.0f;
        }
        return positive ? 1.0f : -1.0f;
    }
}

