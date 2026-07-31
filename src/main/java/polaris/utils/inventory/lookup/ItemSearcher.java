package polaris.utils.inventory.lookup;

import net.minecraft.item.ItemStack;

@FunctionalInterface
public interface ItemSearcher {
    public boolean matches(ItemStack var1);
}

