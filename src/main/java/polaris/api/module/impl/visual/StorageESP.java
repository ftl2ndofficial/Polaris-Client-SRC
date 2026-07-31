package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.Heightmap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.registry.Registries;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.Render3D;

public final class StorageESP
extends Module {
    private static StorageESP instance;
    private static final String[] TARGETS;
    private final MultiModeSetting targets = this.register(new MultiModeSetting("Targets", "What to highlight.", TARGETS, "Chests", "Ender Chests", "Trapped Chests", "Shulkers", "Barrels", "Furnaces", "Blast Furnaces", "Smokers", "Hoppers", "Villagers"));
    private final ColorSetting storageColor = this.register(new ColorSetting("Storage Color", "Color for containers.", new Color(255, 200, 80, 140)));
    private final ColorSetting villagerColor = this.register(new ColorSetting("Villager Color", "Color for villagers.", new Color(90, 220, 120, 150)));
    private final NumberSetting range = this.register(new NumberSetting("Range", "Search radius.", 48.0, 8.0, 128.0, 1.0));
    private final BooleanSetting fill = this.register(new BooleanSetting("Fill", "Fill boxes.", true));
    private final Map<BlockPos, BlockState> renderBlocks = new HashMap<BlockPos, BlockState>();
    private final Set<String> blockIds = new HashSet<String>();
    private long lastScanTime;
    private int checkCounter;

    public StorageESP() {
        super("Storage ESP", "Highlights storages and villagers.", ModuleCategory.VISUAL);
        instance = this;
        this.rebuildBlockIds();
        this.targets.addListener((setting, oldValue, newValue) -> this.rebuildBlockIds());
    }

    public static StorageESP getInstance() {
        return instance;
    }

    private void rebuildBlockIds() {
        this.blockIds.clear();
        if (this.targets.isSelected("Chests")) {
            this.blockIds.add(StorageESP.id(Blocks.CHEST));
        }
        if (this.targets.isSelected("Ender Chests")) {
            this.blockIds.add(StorageESP.id(Blocks.ENDER_CHEST));
        }
        if (this.targets.isSelected("Trapped Chests")) {
            this.blockIds.add(StorageESP.id(Blocks.TRAPPED_CHEST));
        }
        if (this.targets.isSelected("Barrels")) {
            this.blockIds.add(StorageESP.id(Blocks.BARREL));
        }
        if (this.targets.isSelected("Furnaces")) {
            this.blockIds.add(StorageESP.id(Blocks.FURNACE));
        }
        if (this.targets.isSelected("Blast Furnaces")) {
            this.blockIds.add(StorageESP.id(Blocks.BLAST_FURNACE));
        }
        if (this.targets.isSelected("Smokers")) {
            this.blockIds.add(StorageESP.id(Blocks.SMOKER));
        }
        if (this.targets.isSelected("Hoppers")) {
            this.blockIds.add(StorageESP.id(Blocks.HOPPER));
        }
        if (this.targets.isSelected("Shulkers")) {
            Registries.BLOCK.forEach(block -> {
                String key = Registries.BLOCK.getId(block).getPath();
                if (key.endsWith("shulker_box")) {
                    this.blockIds.add(Registries.BLOCK.getId(block).toString());
                }
            });
        }
    }

    private static String id(Block block) {
        return Registries.BLOCK.getId((Object)block).toString();
    }

    @Override
    protected void onEnable() {
        this.rebuildBlockIds();
        this.renderBlocks.clear();
        this.lastScanTime = 0L;
        this.checkCounter = 0;
    }

    @Override
    protected void onDisable() {
        this.renderBlocks.clear();
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client == null || client.world == null || client.player == null) {
            this.renderBlocks.clear();
            return;
        }
        if (this.blockIds.isEmpty() && !this.targets.isSelected("Villagers")) {
            this.renderBlocks.clear();
            return;
        }
        BlockPos playerPos = client.player.getBlockPos();
        long now = System.nanoTime() / 1000000L;
        if (now - this.lastScanTime >= 2000L) {
            this.scanChunkArea(playerPos, 2, 48, true);
            this.lastScanTime = now;
            this.checkCounter = 0;
        }
        if (this.checkCounter % 5 == 0) {
            this.scanChunkArea(playerPos, 1, 24, false);
        }
        if (this.checkCounter % 60 == 0) {
            this.renderBlocks.entrySet().removeIf(entry -> {
                Block block = client.world.getBlockState((BlockPos)entry.getKey()).getBlock();
                return !this.blockIds.contains(Registries.BLOCK.getId((Object)block).toString());
            });
        }
        ++this.checkCounter;
    }

    @SubscribeEvent
    private void onRender3D(WorldRenderEvent event) {
        if (!this.isEnabled() || StorageESP.mc.world == null || StorageESP.mc.player == null) {
            return;
        }
        int storageRgb = this.storageColor.getValue().getRGB();
        for (Map.Entry<BlockPos, BlockState> entry : this.renderBlocks.entrySet()) {
            BlockPos pos = entry.getKey();
            BlockState state = entry.getValue();
            VoxelShape shape = state.getOutlineShape((BlockView)StorageESP.mc.world, pos);
            if (shape.isEmpty()) {
                shape = state.getCollisionShape((BlockView)StorageESP.mc.world, pos);
            }
            if (shape.isEmpty() || shape == VoxelShapes.fullCube()) {
                Box box = new Box(pos);
                Render3D.drawBox(box, storageRgb, 1.0f, true, (Boolean)this.fill.getValue(), false);
                Render3D.drawBoxOverlay(box, storageRgb, 1.25f);
                continue;
            }
            Render3D.drawShapeAlternative(pos, shape, storageRgb, 1.0f, true, false);
            Render3D.drawShapeOverlay(pos, shape, storageRgb, 1.25f);
        }
        if (this.targets.isSelected("Villagers")) {
            int villagerRgb = this.villagerColor.getValue().getRGB();
            double max = this.range.getFloat();
            double maxSq = max * max;
            for (MerchantEntity villager : StorageESP.mc.world.getNonSpectatingEntities(MerchantEntity.class, StorageESP.mc.player.getBoundingBox().expand(max))) {
                if (villager == null || !villager.isAlive() || StorageESP.mc.player.squaredDistanceTo((Entity)villager) > maxSq) continue;
                Box box = villager.getBoundingBox().expand(0.05);
                Render3D.drawBox(box, villagerRgb, 1.0f, true, (Boolean)this.fill.getValue(), false);
                Render3D.drawBoxOverlay(box, villagerRgb, 1.2f);
            }
        }
    }

    private void scanChunkArea(BlockPos playerPos, int chunkRange, int yRange, boolean fullRefresh) {
        if (StorageESP.mc.world == null || StorageESP.mc.player == null || this.blockIds.isEmpty()) {
            if (fullRefresh) {
                this.renderBlocks.clear();
            }
            return;
        }
        if (fullRefresh) {
            this.renderBlocks.clear();
        }
        double maxDistanceSqr = (double)this.range.getFloat() * (double)this.range.getFloat();
        int minYBase = StorageESP.mc.world.getBottomY();
        BlockPos.Mutable mutablePos = new BlockPos.Mutable();
        for (int x = -chunkRange; x <= chunkRange; ++x) {
            for (int z = -chunkRange; z <= chunkRange; ++z) {
                WorldChunk chunk;
                int chunkX = (playerPos.getX() >> 4) + x;
                int chunkZ = (playerPos.getZ() >> 4) + z;
                if (!StorageESP.mc.world.getChunkManager().isChunkLoaded(chunkX, chunkZ) || (chunk = StorageESP.mc.world.getChunkManager().getWorldChunk(chunkX, chunkZ)) == null) continue;
                int cx = chunk.getPos().x << 4;
                int cz = chunk.getPos().z << 4;
                for (int bx = 0; bx < 16; ++bx) {
                    for (int bz = 0; bz < 16; ++bz) {
                        int columnX = cx + bx;
                        int columnZ = cz + bz;
                        int minY = Math.max(minYBase, playerPos.getY() - yRange);
                        int maxY = Math.min(StorageESP.mc.world.getTopY(Heightmap.Type.WORLD_SURFACE, columnX, columnZ), playerPos.getY() + yRange);
                        for (int by = minY; by <= maxY; ++by) {
                            BlockState state;
                            String blockName;
                            mutablePos.set(columnX, by, columnZ);
                            if (StorageESP.mc.player.squaredDistanceTo((double)columnX + 0.5, (double)by + 0.5, (double)columnZ + 0.5) > maxDistanceSqr || !this.blockIds.contains(blockName = Registries.BLOCK.getId((Object)(state = StorageESP.mc.world.getBlockState((BlockPos)mutablePos)).getBlock()).toString()) || this.renderBlocks.containsKey(mutablePos)) continue;
                            this.renderBlocks.put(mutablePos.toImmutable(), state);
                        }
                    }
                }
            }
        }
    }

    static {
        TARGETS = new String[]{"Chests", "Ender Chests", "Trapped Chests", "Shulkers", "Barrels", "Furnaces", "Blast Furnaces", "Smokers", "Hoppers", "Villagers"};
    }
}

