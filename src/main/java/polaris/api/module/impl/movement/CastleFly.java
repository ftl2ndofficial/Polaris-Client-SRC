package polaris.api.module.impl.movement;

import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.BlockHitResult;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.string.chat.ChatMessage;

public final class CastleFly
extends Module {
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Placement mode.", "Safe", "Safe", "Risk"));
    private final NumberSetting delayMs = this.register(new NumberSetting("Delay", "Minimum delay between places (ms).", 100.0, 0.0, 500.0, 10.0));
    private long lastPlaceMs;
    private int placeCooldownTicks;
    private int riskFloorY = Integer.MIN_VALUE;

    public CastleFly() {
        super("CastleFly", "Places blocks under/around you for tower fly (Zenith-style).", ModuleCategory.MOVEMENT);
    }

    @Override
    protected void onEnable() {
        ChatMessage.brandmessage("\u0414\u0435\u0440\u0436\u0438 \u041b\u042e\u0411\u041e\u0419 \u0431\u043b\u043e\u043a \u0432 \u0440\u0443\u043a\u0435");
        this.lastPlaceMs = 0L;
        this.placeCooldownTicks = 0;
        this.riskFloorY = Integer.MIN_VALUE;
    }

    @Override
    protected void onDisable() {
        this.placeCooldownTicks = 0;
        this.riskFloorY = Integer.MIN_VALUE;
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null || client.interactionManager == null) {
            return;
        }
        if (client.currentScreen != null) {
            return;
        }
        if (this.placeCooldownTicks > 0) {
            --this.placeCooldownTicks;
            return;
        }
        if (!CastleFly.isHoldingBlock(client)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - this.lastPlaceMs < ((Double)this.delayMs.getValue()).longValue()) {
            return;
        }
        if (this.mode.is("Safe")) {
            this.tryPlaceSafe(client);
        } else {
            this.tryPlaceRisk(client);
        }
    }

    private void tryPlaceSafe(MinecraftClient client) {
        BlockHitResult blockHit;
        HitResult hit = client.crosshairTarget;
        if (!(hit instanceof BlockHitResult) || (blockHit = (BlockHitResult)hit).getType() != HitResult.Type.BLOCK) {
            return;
        }
        if (this.placeAgainst(client, blockHit)) {
            this.lastPlaceMs = System.currentTimeMillis();
            this.placeCooldownTicks = 2;
        }
    }

    private void tryPlaceRisk(MinecraftClient client) {
        if (client.options.jumpKey.isPressed() && client.player.isOnGround()) {
            this.riskFloorY = (int)Math.floor(client.player.getY() - 1.0);
        }
        if (client.player.isOnGround() && !client.options.jumpKey.isPressed()) {
            return;
        }
        BlockPos under = BlockPos.ofFloored((double)client.player.getX(), (double)(client.player.getY() - 1.0), (double)client.player.getZ());
        PlaceCandidate candidate = this.findPlaceable(client, under);
        if (candidate == null) {
            Vec3d vel = client.player.getVelocity();
            BlockPos ahead = BlockPos.ofFloored((double)(client.player.getX() + vel.x * 2.0), (double)(client.player.getY() - 1.0), (double)(client.player.getZ() + vel.z * 2.0));
            candidate = this.findPlaceable(client, ahead);
        }
        if (candidate == null) {
            return;
        }
        Vec3d hitVec = Vec3d.ofCenter((Vec3i)candidate.support).add((double)candidate.face.getOffsetX() * 0.5, (double)candidate.face.getOffsetY() * 0.5, (double)candidate.face.getOffsetZ() * 0.5);
        CastleFly.lookAt(client, hitVec);
        BlockHitResult hit = new BlockHitResult(hitVec, candidate.face, candidate.support, false);
        if (this.placeAgainst(client, hit)) {
            this.lastPlaceMs = System.currentTimeMillis();
            this.placeCooldownTicks = 1;
        }
    }

    private boolean placeAgainst(MinecraftClient client, BlockHitResult hit) {
        ActionResult result = client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
        if (result.isAccepted()) {
            client.player.swingHand(Hand.MAIN_HAND);
            return true;
        }
        ItemStack off = client.player.getOffHandStack();
        if (off.getItem() instanceof BlockItem && (result = client.interactionManager.interactBlock(client.player, Hand.OFF_HAND, hit)).isAccepted()) {
            client.player.swingHand(Hand.OFF_HAND);
            return true;
        }
        return false;
    }

    private PlaceCandidate findPlaceable(MinecraftClient client, BlockPos targetAir) {
        BlockPos[] offsets;
        for (BlockPos support : offsets = new BlockPos[]{targetAir.down(), targetAir.north(), targetAir.south(), targetAir.east(), targetAir.west(), targetAir.north().east(), targetAir.north().west(), targetAir.south().east(), targetAir.south().west(), targetAir.down().north(), targetAir.down().south(), targetAir.down().east(), targetAir.down().west(), targetAir.up()}) {
            Direction face;
            BlockPos placePos;
            BlockState state = client.world.getBlockState(support);
            if (state.isAir() || !state.isOpaqueFullCube() || !client.world.getBlockState(placePos = support.offset(face = CastleFly.faceToward(support, targetAir))).isReplaceable() || client.player.squaredDistanceTo(Vec3d.ofCenter((Vec3i)placePos)) > 36.0) continue;
            return new PlaceCandidate(support, face);
        }
        return null;
    }

    private static Direction faceToward(BlockPos from, BlockPos to) {
        int dx = Integer.signum(to.getX() - from.getX());
        int dy = Integer.signum(to.getY() - from.getY());
        int dz = Integer.signum(to.getZ() - from.getZ());
        if (Math.abs(to.getY() - from.getY()) >= Math.abs(to.getX() - from.getX()) && Math.abs(to.getY() - from.getY()) >= Math.abs(to.getZ() - from.getZ())) {
            return dy >= 0 ? Direction.UP : Direction.DOWN;
        }
        if (Math.abs(to.getX() - from.getX()) >= Math.abs(to.getZ() - from.getZ())) {
            return dx >= 0 ? Direction.EAST : Direction.WEST;
        }
        return dz >= 0 ? Direction.SOUTH : Direction.NORTH;
    }

    private static void lookAt(MinecraftClient client, Vec3d point) {
        Vec3d eye = client.player.getEyePos();
        double dx = point.x - eye.x;
        double dy = point.y - eye.y;
        double dz = point.z - eye.z;
        double dist = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float pitch = (float)(-Math.toDegrees(Math.atan2(dy, dist)));
        client.player.setYaw(yaw);
        client.player.setPitch(MathHelper.clamp((float)pitch, (float)-90.0f, (float)90.0f));
    }

    private static boolean isHoldingBlock(MinecraftClient client) {
        return client.player.getMainHandStack().getItem() instanceof BlockItem || client.player.getOffHandStack().getItem() instanceof BlockItem;
    }

    private record PlaceCandidate(BlockPos support, Direction face) {
    }
}

