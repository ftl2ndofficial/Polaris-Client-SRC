package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.text.Text;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.Heightmap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.Render3D;
import polaris.utils.repository.blockesp.BlockESPConfig;
import polaris.utils.string.chat.ChatMessage;

public final class BlockESP
extends Module {
    private static BlockESP instance;
    private final ColorSetting color = this.register(new ColorSetting("Color", "Block highlight color.", new Color(127, 242, 255, 136)));
    private final NumberSetting range = this.register(new NumberSetting("Range", "Search radius for blocks.", 32.0, 1.0, 128.0, 1.0));
    private final BooleanSetting notifyInChat = this.register(new BooleanSetting("Notify", "Show found blocks in chat.", false));
    private final Set<String> blocksToHighlight = new CopyOnWriteArraySet<String>();
    private final Map<BlockPos, BlockState> renderBlocks = new HashMap<BlockPos, BlockState>();
    private final Set<BlockPos> notifiedBlocks = new CopyOnWriteArraySet<BlockPos>();
    private long lastScanTime;
    private int checkCounter;

    public BlockESP() {
        super("Block ESP", "Highlights selected blocks in the world.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static BlockESP getInstance() {
        return instance;
    }

    public Set<String> getBlocksToHighlight() {
        return this.blocksToHighlight;
    }

    @Override
    protected void onEnable() {
        this.blocksToHighlight.clear();
        this.blocksToHighlight.addAll(BlockESPConfig.getInstance().getBlocks());
        this.renderBlocks.clear();
        this.notifiedBlocks.clear();
        this.lastScanTime = 0L;
        this.checkCounter = 0;
    }

    @Override
    protected void onDisable() {
        this.renderBlocks.clear();
        this.notifiedBlocks.clear();
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client == null || client.world == null || client.player == null) {
            this.renderBlocks.clear();
            return;
        }
        if (this.blocksToHighlight.isEmpty()) {
            this.renderBlocks.clear();
            return;
        }
        BlockPos playerPos = client.player.getBlockPos();
        long currentTime = System.nanoTime() / 1000000L;
        if (currentTime - this.lastScanTime >= 2000L) {
            this.scanChunkArea(playerPos, 2, 48, true);
            this.lastScanTime = currentTime;
            this.checkCounter = 0;
        }
        if (this.checkCounter % 5 == 0) {
            this.scanChunkArea(playerPos, 1, 24, false);
        }
        if (this.checkCounter % 60 == 0) {
            this.renderBlocks.entrySet().removeIf(entry -> {
                boolean shouldRemove;
                BlockPos pos = (BlockPos)entry.getKey();
                Block block = client.world.getBlockState(pos).getBlock();
                String blockName = Registries.BLOCK.getId((Object)block).toString();
                boolean bl = shouldRemove = !this.blocksToHighlight.contains(blockName);
                if (shouldRemove) {
                    this.notifiedBlocks.remove(pos);
                }
                return shouldRemove;
            });
        }
        ++this.checkCounter;
    }

    @SubscribeEvent
    private void onRender3D(WorldRenderEvent event) {
        if (!this.isEnabled() || BlockESP.mc.world == null || BlockESP.mc.player == null) {
            this.renderBlocks.clear();
            return;
        }
        if (this.blocksToHighlight.isEmpty()) {
            this.renderBlocks.clear();
            return;
        }
        this.renderHighlightedBlocks(this.color.getValue().getRGB());
    }

    private void renderHighlightedBlocks(int highlightColor) {
        for (Map.Entry<BlockPos, BlockState> entry : this.renderBlocks.entrySet()) {
            Box box;
            BlockPos pos = entry.getKey();
            BlockState state = entry.getValue();
            VoxelShape shape = state.getOutlineShape((BlockView)BlockESP.mc.world, pos);
            if (shape.isEmpty()) {
                shape = state.getCollisionShape((BlockView)BlockESP.mc.world, pos);
            }
            if (shape.isEmpty()) {
                box = new Box(pos);
                Render3D.drawBox(box, highlightColor, 1.0f);
                Render3D.drawBoxOverlay(box, highlightColor, 1.25f);
                continue;
            }
            if (shape == VoxelShapes.fullCube()) {
                box = new Box(pos);
                Render3D.drawBox(box, highlightColor, 1.0f);
                Render3D.drawBoxOverlay(box, highlightColor, 1.25f);
                continue;
            }
            Render3D.drawShapeAlternative(pos, shape, highlightColor, 1.0f, true, false);
            Render3D.drawShapeOverlay(pos, shape, highlightColor, 1.25f);
        }
    }

    private void scanChunkArea(BlockPos playerPos, int chunkRange, int yRange, boolean fullRefresh) {
        if (BlockESP.mc.world == null || BlockESP.mc.player == null) {
            return;
        }
        if (fullRefresh) {
            this.renderBlocks.clear();
        }
        double maxDistanceSqr = (double)this.range.getFloat() * (double)this.range.getFloat();
        int minYBase = BlockESP.mc.world.getBottomY();
        BlockPos.Mutable mutablePos = new BlockPos.Mutable();
        for (int x = -chunkRange; x <= chunkRange; ++x) {
            for (int z = -chunkRange; z <= chunkRange; ++z) {
                WorldChunk chunk;
                int chunkX = (playerPos.getX() >> 4) + x;
                int chunkZ = (playerPos.getZ() >> 4) + z;
                if (!BlockESP.mc.world.getChunkManager().isChunkLoaded(chunkX, chunkZ) || (chunk = BlockESP.mc.world.getChunkManager().getWorldChunk(chunkX, chunkZ)) == null) continue;
                int cx = chunk.getPos().x << 4;
                int cz = chunk.getPos().z << 4;
                for (int bx = 0; bx < 16; ++bx) {
                    for (int bz = 0; bz < 16; ++bz) {
                        int columnX = cx + bx;
                        int columnZ = cz + bz;
                        int minY = Math.max(minYBase, playerPos.getY() - yRange);
                        int maxY = Math.min(BlockESP.mc.world.getTopY(Heightmap.Type.WORLD_SURFACE, columnX, columnZ), playerPos.getY() + yRange);
                        for (int by = minY; by <= maxY; ++by) {
                            BlockState state;
                            String blockName;
                            mutablePos.set(columnX, by, columnZ);
                            double dist = BlockESP.mc.player.squaredDistanceTo((double)columnX + 0.5, (double)by + 0.5, (double)columnZ + 0.5);
                            if (dist > maxDistanceSqr || !this.blocksToHighlight.contains(blockName = Registries.BLOCK.getId((Object)(state = BlockESP.mc.world.getBlockState((BlockPos)mutablePos)).getBlock()).toString()) || this.renderBlocks.containsKey(mutablePos)) continue;
                            BlockPos immutablePos = mutablePos.toImmutable();
                            this.renderBlocks.put(immutablePos, state);
                            if (!((Boolean)this.notifyInChat.getValue()).booleanValue() || this.notifiedBlocks.contains(mutablePos)) continue;
                            this.notifyBlockFound(immutablePos, blockName);
                            this.notifiedBlocks.add(immutablePos);
                        }
                    }
                }
            }
        }
    }

    private void notifyBlockFound(BlockPos pos, String blockName) {
        if (BlockESP.mc.player == null) {
            return;
        }
        BlockESP.mc.player.sendMessage((Text)ChatMessage.blockesp().copy().append((Text)Text.literal((String)(" -> " + blockName + " @ " + pos.getX() + ", " + pos.getY() + ", " + pos.getZ()))), false);
    }
}

