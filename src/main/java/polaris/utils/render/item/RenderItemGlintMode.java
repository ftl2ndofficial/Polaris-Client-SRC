package polaris.utils.render.item;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.item.ItemStack;

public enum RenderItemGlintMode {
    AUTO,
    OFF,
    ON;


    boolean enabled(ItemStack stack, ItemRenderState.Glint foilType) {
        return this.enabled(stack, foilType != ItemRenderState.Glint.NONE);
    }

    boolean enabled(ItemStack stack, boolean foil) {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 2 -> true;
            case 1 -> false;
            case 0 -> stack != null && (stack.hasGlint() || foil);
        };
    }
}

