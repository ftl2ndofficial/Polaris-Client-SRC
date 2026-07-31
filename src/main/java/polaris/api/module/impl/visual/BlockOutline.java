package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.List;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.world.blockoutline.BlockOutline3D;

public final class BlockOutline
extends Module {
    private static BlockOutline instance;
    private final NumberSetting opacity = this.register(new NumberSetting("Opacity", "Outline shader opacity.", 0.85, 0.1, 1.0, 0.05));
    private final NumberSetting speed = this.register(new NumberSetting("Speed", "Shader animation speed.", 1.0, 0.0, 5.0, 0.1));
    private final NumberSetting inflate = this.register(new NumberSetting("Inflate", "How much to expand the outline.", 0.01, 0.0, 0.1, 0.005));
    private final BooleanSetting customColor = this.register(new BooleanSetting("Custom Color", "Tint the shader with a custom color.", false));
    private final ColorSetting tintColor = this.register(new ColorSetting("Color", "Outline tint color.", new Color(64, 224, 208, 255)));
    private final NumberSetting tintAmount = this.register(new NumberSetting("Tint Amount", "How strongly the tint replaces the original palette.", 1.0, 0.0, 1.0, 0.05));

    public BlockOutline() {
        super("Block Outline", "Draws a shader-powered outline on the targeted block.", ModuleCategory.VISUAL);
        this.tintColor.visibleWhen(this.customColor::getValue);
        this.tintAmount.visibleWhen(this.customColor::getValue);
        instance = this;
    }

    public static BlockOutline getInstance() {
        return instance;
    }

    public boolean isActive() {
        return instance != null && instance.isEnabled();
    }

    @SubscribeEvent
    private void onWorldRender(WorldRenderEvent event) {
        BlockHitResult blockHit;
        block8: {
            block7: {
                if (!this.isEnabled() || BlockOutline.mc.world == null || BlockOutline.mc.player == null) {
                    return;
                }
                HitResult hitResult = BlockOutline.mc.crosshairTarget;
                if (!(hitResult instanceof BlockHitResult)) break block7;
                blockHit = (BlockHitResult)hitResult;
                if (hitResult.getType() == HitResult.Type.BLOCK) break block8;
            }
            return;
        }
        BlockPos pos = blockHit.getBlockPos();
        BlockState state = BlockOutline.mc.world.getBlockState(pos);
        if (state.isAir()) {
            return;
        }
        VoxelShape shape = state.getOutlineShape((BlockView)BlockOutline.mc.world, pos);
        if (shape.isEmpty()) {
            return;
        }
        float grow = this.inflate.getFloat();
        List boxes = shape.getBoundingBoxes();
        BlockOutline3D.begin();
        for (Box local : boxes) {
            Box worldBox = local.offset((double)pos.getX(), (double)pos.getY(), (double)pos.getZ()).expand((double)grow);
            BlockOutline3D.box(worldBox);
        }
        float amount = (Boolean)this.customColor.getValue() != false ? this.tintAmount.getFloat() : 0.0f;
        BlockOutline3D.end(this.opacity.getFloat(), this.speed.getFloat(), this.tintColor.getValue().getRGB(), amount);
    }
}

