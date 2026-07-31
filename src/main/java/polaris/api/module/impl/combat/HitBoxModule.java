package polaris.api.module.impl.combat;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.NumberSetting;
import polaris.manager.Manager;
import polaris.utils.repository.friend.FriendUtils;

public class HitBoxModule
extends Module {
    private final NumberSetting xzExpand = this.register(new NumberSetting("Expand XZ", "Expand target hitbox on X/Z.", 0.2, 0.0, 3.0, 0.05));
    private final NumberSetting yExpand = this.register(new NumberSetting("Expand Y", "Expand target hitbox on Y.", 0.0, 0.0, 3.0, 0.05));

    public HitBoxModule() {
        super("Hit Box", "Expands target hitboxes.", ModuleCategory.COMBAT);
    }

    public static Box apply(LivingEntity entity, Box box) {
        HitBoxModule hitBox;
        block3: {
            block2: {
                Module module = Manager.getModules() == null ? null : (Module)Manager.getModules().getHitBox().orElse(null);
                MinecraftClient client = MinecraftClient.getInstance();
                if (!(module instanceof HitBoxModule)) break block2;
                hitBox = (HitBoxModule)module;
                if (module.isEnabled() && entity != client.player && !FriendUtils.isFriend((Entity)entity)) break block3;
            }
            return box;
        }
        double xz = (Double)hitBox.xzExpand.getValue() * 0.5;
        double y = (Double)hitBox.yExpand.getValue() * 0.5;
        return new Box(box.minX - xz, box.minY - y, box.minZ - xz, box.maxX + xz, box.maxY + y, box.maxZ + xz);
    }
}

