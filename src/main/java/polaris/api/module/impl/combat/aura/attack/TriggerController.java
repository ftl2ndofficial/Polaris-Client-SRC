package polaris.api.module.impl.combat.aura.attack;

public interface TriggerController {
    public int getAttackDelayMs();

    public boolean isResetSprintLegit();

    public boolean shouldPassHitChance();

    public boolean isOnlyCrits();

    public boolean isSmartCritsEnabled();

    public long getActivationTimeMs();

    public boolean isEnabled();
}

