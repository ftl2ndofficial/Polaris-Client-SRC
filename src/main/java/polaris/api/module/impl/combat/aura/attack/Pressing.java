package polaris.api.module.impl.combat.aura.attack;

import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.impl.combat.AuraModule;

public class Pressing {
    private final int[] funTimeTicks = new int[]{10, 11, 10, 12};
    private final int[] funTimeFovTicks = new int[]{9, 10, 9, 11};
    private final int[] spookyTicks = new int[]{10, 11, 12, 13, 12};
    private final int[] defaultTicks = new int[]{10, 11};
    private long lastClickTime = System.currentTimeMillis();

    public boolean isCooldownComplete(boolean dynamicCooldown, float ticks) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return false;
        }
        boolean mace = this.isHoldingMace(client);
        float cooldownTicks = ticks;
        float itemCooldownTicks = Math.max(1.0f, client.player.getAttackCooldownProgressPerTick());
        if (dynamicCooldown) {
            float tps = Math.max(1.0f, AuraModule.activeTps());
            float tpsFactor = 20.0f / tps;
            cooldownTicks *= tpsFactor;
            itemCooldownTicks *= tpsFactor;
        }
        long delay = Math.max(0L, (long)Math.round(Math.max(0.0f, itemCooldownTicks * 0.82f - cooldownTicks) * 50.0f));
        boolean cooldownReady = mace || client.player.getAttackCooldownProgress(cooldownTicks) > 0.82f;
        return cooldownReady && this.lastClickPassed() >= delay && this.hasModeTicksElapsedSinceLastClick();
    }

    public boolean hasTicksElapsedSinceLastClick(int ticks) {
        float tps = Math.max(1.0f, AuraModule.activeTps());
        return (float)this.lastClickPassed() >= (float)((long)ticks * 50L) * (20.0f / tps);
    }

    public long lastClickPassed() {
        return System.currentTimeMillis() - this.lastClickTime;
    }

    public void recalculate() {
        this.lastClickTime = System.currentTimeMillis();
    }

    private boolean hasModeTicksElapsedSinceLastClick() {
        int count;
        AuraModule aura = AuraModule.getInstance();
        int n = count = aura == null ? 0 : aura.getAttackHandlerRaw().getCount();
        if (aura != null && aura.isEnabled()) {
            if ("FunTime".equals(aura.getMode().getValue())) {
                return this.hasTicksElapsedSinceLastClick(Math.max(1, this.funTimeTicks[count % this.funTimeTicks.length] - 1));
            }
            if ("FunTime FOV".equals(aura.getMode().getValue())) {
                return this.hasTicksElapsedSinceLastClick(Math.max(1, this.funTimeFovTicks[count % this.funTimeFovTicks.length] - 1));
            }
            if ("SpookyTime".equals(aura.getMode().getValue())) {
                return this.hasTicksElapsedSinceLastClick(Math.max(1, this.spookyTicks[count % this.spookyTicks.length] - 1));
            }
        }
        return this.hasTicksElapsedSinceLastClick(Math.max(1, this.defaultTicks[count % this.defaultTicks.length] - 1));
    }

    private boolean isHoldingMace(MinecraftClient client) {
        ItemStack mainHand = client.player.getMainHandStack();
        return mainHand.getItem().getTranslationKey().toLowerCase().contains("mace");
    }
}

