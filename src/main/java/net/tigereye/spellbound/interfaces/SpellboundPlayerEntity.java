package net.tigereye.spellbound.interfaces;

public interface SpellboundPlayerEntity {
    void spellbound$setIsMakingFullChargeAttack(boolean set);
    boolean spellbound$isMakingFullChargeAttack();
    /** True while vanilla applies post-attack enchantment effects to sweep targets (1.21+), which Spellbound skips. */
    boolean spellbound$isApplyingSweepEffects();
}
