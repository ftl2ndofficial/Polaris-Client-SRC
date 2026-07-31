package polaris.utils.modules.auction;

import java.util.Objects;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;

public final class AuctionItemListing {
    private final int price;
    private final Slot slot;
    private final ItemStack itemStack;

    public AuctionItemListing(int price, Slot slot, ItemStack itemStack) {
        this.price = price;
        this.slot = slot;
        this.itemStack = itemStack;
    }

    public int price() {
        return this.price;
    }

    public Slot slot() {
        return this.slot;
    }

    public ItemStack itemStack() {
        return this.itemStack;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuctionItemListing)) {
            return false;
        }
        AuctionItemListing other = (AuctionItemListing)obj;
        return this.price == other.price && Objects.equals(this.slot, other.slot) && Objects.equals(this.itemStack, other.itemStack);
    }

    public int hashCode() {
        return Objects.hash(this.price, this.slot, this.itemStack);
    }
}

