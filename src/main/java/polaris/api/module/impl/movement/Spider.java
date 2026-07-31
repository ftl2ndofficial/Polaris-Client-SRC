package polaris.api.module.impl.movement;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConfig;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.rotations.SnapAngle;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.module.impl.combat.aura.util.TaskPriority;
import polaris.api.settings.impl.ModeSetting;
import polaris.utils.inventory.lookup.InventoryUtils;

public final class Spider
extends Module {
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Spider mode.", "Blocks", "Blocks", "FunTimeButtons"));
    private final StopWatch placeTimer = new StopWatch();
    private final StopWatch ftbutton = new StopWatch();

    public Spider() {
        super("Spider", "Climbs walls.", ModuleCategory.MOVEMENT);
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options != null) {
            client.options.jumpKey.setPressed(false);
        }
    }

    @Override
    public void onTick(MinecraftClient client) {
        ItemStack stack;
        if (client.player == null || client.world == null) {
            return;
        }
        if (this.mode.is("FunTimeButtons")) {
            this.FuntimeButtons();
            return;
        }
        if (!this.mode.is("Blocks")) {
            return;
        }
        boolean offHand = client.player.getOffHandStack().getItem() instanceof BlockItem;
        int slot = this.findHotbarBlockSlot(client);
        BlockPos blockPos = this.findPos(client);
        if (!offHand && slot == -1 || blockPos.equals((Object)BlockPos.ORIGIN)) {
            return;
        }
        ItemStack itemStack2 = stack = offHand ? client.player.getOffHandStack() : client.player.getInventory().getStack(slot);
        if (!(stack.getItem() instanceof BlockItem)) {
            return;
        }
        Vec3d vec = blockPos.toCenterPos();
        Direction direction = Spider.nearestDirection(vec.x - client.player.getX(), vec.y - client.player.getY(), vec.z - client.player.getZ());
        Angle angle = MathAngle.calculateAngle(vec.subtract(Vec3d.of((Vec3i)direction.getVector()).multiply((double)0.1f)));
        AngleConnection.INSTANCE.rotateTo(new Angle.VecRotation(angle, angle.toVector()), (LivingEntity)client.player, 1, new AngleConfig(new SnapAngle(), true, true), TaskPriority.HIGH_IMPORTANCE_1, this);
        if (this.placeTimer.finished(75.0) && this.canPlace(client, (BlockItem)stack.getItem())) {
            Hand hand = offHand ? Hand.OFF_HAND : Hand.MAIN_HAND;
            int previous = client.player.getInventory().getSelectedSlot();
            if (!offHand) {
                client.player.getInventory().setSelectedSlot(slot);
                client.player.networkHandler.sendPacket((Packet)new UpdateSelectedSlotC2SPacket(slot));
            }
            client.interactionManager.interactBlock(client.player, hand, new BlockHitResult(vec, direction.getOpposite(), blockPos, false));
            client.player.networkHandler.sendPacket((Packet)new HandSwingC2SPacket(hand));
            if (!offHand) {
                InventoryUtils.selectSlot(previous);
                client.player.networkHandler.sendPacket((Packet)new UpdateSelectedSlotC2SPacket(previous));
            }
            this.placeTimer.reset();
        }
    }

    private int findHotbarBlockSlot(MinecraftClient client) {
        for (int i = 0; i < 9; ++i) {
            ItemStack stack = client.player.getInventory().getStack(i);
            if (!(stack.getItem() instanceof BlockItem)) continue;
            return i;
        }
        return -1;
    }

    private void FuntimeButtons() {
        if (!Spider.mc.player.horizontalCollision) {
            return;
        }
        int buttonSlot = InventoryUtils.findItemInInventory(Items.ACACIA_BUTTON);
        if (buttonSlot == -1) {
            this.setEnabled(false);
            return;
        }
        if (!this.ftbutton.every(110.0)) {
            return;
        }
        Spider.mc.player.setJumping(true);
        Spider.mc.player.setOnGround(true);
        this.place(buttonSlot);
        Spider.mc.player.fallDistance = 0.0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void place(int slot) {
        int prev = Spider.mc.player.getInventory().getSelectedSlot();
        float prevYaw = Spider.mc.player.getYaw();
        float prevPitch = Spider.mc.player.getPitch();
        Spider.mc.player.getInventory().setSelectedSlot(slot);
        try {
            float yaw = this.getWallYaw(this.getWallDirection());
            float pitch = 90.0f;
            Spider.mc.player.setYaw(yaw);
            Spider.mc.player.setPitch(pitch);
            BlockHitResult hit = this.getTargetedBlock(yaw, pitch, 4.0);
            if (hit.getType() == HitResult.Type.BLOCK) {
                Spider.mc.player.swingHand(Hand.MAIN_HAND);
                Spider.mc.interactionManager.interactBlock(Spider.mc.player, Hand.MAIN_HAND, hit);
            }
        }
        finally {
            Spider.mc.player.setYaw(prevYaw);
            Spider.mc.player.setPitch(prevPitch);
            Spider.mc.player.getInventory().setSelectedSlot(prev);
            Spider.mc.player.fallDistance = 0.0;
        }
    }

    private Direction getWallDirection() {
        Direction forward = Spider.mc.player.getHorizontalFacing();
        BlockPos playerPos = Spider.mc.player.getBlockPos();
        if (!Spider.mc.world.getBlockState(playerPos.offset(forward)).isAir()) {
            return forward;
        }
        for (Direction direction : Direction.Type.HORIZONTAL) {
            if (Spider.mc.world.getBlockState(playerPos.offset(direction)).isAir()) continue;
            return direction;
        }
        return forward;
    }

    private BlockHitResult getTargetedBlock(float yaw, float pitch, double distance) {
        Vec3d eye = Spider.mc.player.getEyePos();
        Vec3d dir = Vec3d.fromPolar((float)pitch, (float)yaw).normalize();
        Vec3d end = eye.add(dir.multiply(distance));
        RaycastContext context = new RaycastContext(eye, end, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)Spider.mc.player);
        return Spider.mc.world.raycast(context);
    }

    private float getWallYaw(Direction direction) {
        return switch (direction) {
            case Direction.NORTH -> 180.0f;
            case Direction.SOUTH -> 0.0f;
            case Direction.WEST -> 90.0f;
            case Direction.EAST -> -90.0f;
            default -> Spider.mc.player.getYaw();
        };
    }

    private BlockPos findPos(MinecraftClient client) {
        BlockPos blockPos = this.getBlockPos(client);
        if (client.world.getBlockState(blockPos).isFullCube((BlockView)client.world, blockPos)) {
            return BlockPos.ORIGIN;
        }
        for (BlockPos pos : new BlockPos[]{blockPos.west(), blockPos.east(), blockPos.south(), blockPos.north()}) {
            if (!client.world.getBlockState(pos).isFullCube((BlockView)client.world, pos)) continue;
            return pos;
        }
        return BlockPos.ORIGIN;
    }

    private BlockPos getBlockPos(MinecraftClient client) {
        Vec3d predicted = client.player.getEntityPos().add(client.player.getVelocity()).add(0.0, -0.001, 0.0);
        return BlockPos.ofFloored((Position)predicted);
    }

    private boolean canPlace(MinecraftClient client, BlockItem blockItem) {
        BlockPos blockPos = this.getBlockPos(client);
        if (blockPos.getY() >= BlockPos.ofFloored((double)client.player.getX(), (double)client.player.getY(), (double)client.player.getZ()).getY()) {
            return false;
        }
        VoxelShape shape = blockItem.getBlock().getDefaultState().getCollisionShape((BlockView)client.world, blockPos);
        if (shape.isEmpty()) {
            return false;
        }
        Box box = shape.getBoundingBox().offset(blockPos);
        return !box.intersects(client.player.getBoundingBox());
    }

    private static Direction nearestDirection(double x, double y, double z) {
        double absX = Math.abs(x);
        double absY = Math.abs(y);
        double absZ = Math.abs(z);
        if (absX >= absY && absX >= absZ) {
            return x >= 0.0 ? Direction.EAST : Direction.WEST;
        }
        if (absY >= absX && absY >= absZ) {
            return y >= 0.0 ? Direction.UP : Direction.DOWN;
        }
        return z >= 0.0 ? Direction.SOUTH : Direction.NORTH;
    }
}

