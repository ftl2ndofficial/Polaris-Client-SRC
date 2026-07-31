package polaris.utils.modules.auction;

import java.util.Objects;
import net.minecraft.item.ItemStack;

public final class PricedItemStack {
    private final int price;
    private final ItemStack stack;

    public PricedItemStack(int price, ItemStack stack) {
        this.price = price;
        this.stack = stack;
    }

    public int price() {
        return this.price;
    }

    public ItemStack stack() {
        return this.stack;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PricedItemStack)) {
            return false;
        }
        PricedItemStack other = (PricedItemStack)obj;
        return this.price == other.price && Objects.equals(this.stack, other.stack);
    }

    public int hashCode() {
        return Objects.hash(this.price, this.stack);
    }
}

