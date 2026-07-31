package polaris.mixin;

import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.events.impl.AttackEvent;
import polaris.api.events.impl.BlockBreakingEvent;
import polaris.api.events.impl.ClickSlotEvent;
import polaris.api.events.impl.InteractEntityEvent;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.combat.AuraModule;
import polaris.manager.Manager;

@Mixin(value={ClientPlayerInteractionManager.class})
public abstract class MultiPlayerGameModeMixin {
    @Inject(method={"clickSlot(IIILnet/minecraft/SlotActionType;Lnet/minecraft/PlayerEntity;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$clickSlotHook(int syncId, int slotId, int button, SlotActionType actionType, PlayerEntity player, CallbackInfo info) {
        ClickSlotEvent event = Manager.postEvent(new ClickSlotEvent(syncId, slotId, button, actionType));
        if (event.isCancelled()) {
            info.cancel();
        }
    }

    @Inject(method={"attackBlock(Lnet/minecraft/BlockPos;Lnet/minecraft/Direction;)Z"}, at={@At(value="HEAD")})
    private void cataclysm$startDestroyBlock(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        Manager.postEvent(new BlockBreakingEvent(pos, direction));
    }

    @Inject(method={"updateBlockBreakingProgress(Lnet/minecraft/BlockPos;Lnet/minecraft/Direction;)Z"}, at={@At(value="HEAD")})
    private void cataclysm$continueDestroyBlock(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        Manager.postEvent(new BlockBreakingEvent(pos, direction));
    }

    @Inject(method={"attackEntity(Lnet/minecraft/PlayerEntity;Lnet/minecraft/Entity;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        AttackEvent attackEvent = Manager.postEvent(new AttackEvent(target));
        InteractEntityEvent interactEvent = Manager.postEvent(new InteractEntityEvent(target));
        if (attackEvent.isCancelled() || interactEvent.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"interactItem(Lnet/minecraft/PlayerEntity;Lnet/minecraft/Hand;)Lnet/minecraft/ActionResult;"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$cancelShieldUse(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        AuraModule aura = AuraModule.getInstance();
        if (aura != null && aura.shouldCancelInteractItem(hand)) {
            cir.setReturnValue((Object)ActionResult.PASS);
        }
    }

    @Inject(method={"interactBlock(Lnet/minecraft/ClientPlayerEntity;Lnet/minecraft/Hand;Lnet/minecraft/BlockHitResult;)Lnet/minecraft/ActionResult;"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$cancelUseItemOn(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult, CallbackInfoReturnable<ActionResult> cir) {
        boolean noInteract;
        AuraModule aura = AuraModule.getInstance();
        ModuleManager modules = Manager.getModules();
        boolean bl = noInteract = modules != null && modules.isNoInteractEnabled();
        if (noInteract || aura != null && aura.shouldCancelInteractBlock()) {
            cir.setReturnValue((Object)ActionResult.PASS);
        }
    }

    @Inject(method={"interactEntity(Lnet/minecraft/PlayerEntity;Lnet/minecraft/Entity;Lnet/minecraft/Hand;)Lnet/minecraft/ActionResult;"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$cancelInteract(PlayerEntity player, Entity target, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        boolean noInteract;
        AuraModule aura = AuraModule.getInstance();
        InteractEntityEvent event = Manager.postEvent(new InteractEntityEvent(target));
        ModuleManager modules = Manager.getModules();
        boolean bl = noInteract = modules != null && modules.isNoInteractEnabled();
        if (event.isCancelled() || noInteract || aura != null && aura.shouldCancelEntityInteraction()) {
            cir.setReturnValue((Object)ActionResult.PASS);
        }
    }
}

