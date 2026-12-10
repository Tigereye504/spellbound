package net.tigereye.spellbound.mixins;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.tigereye.spellbound.interfaces.SpellboundPlayerEntity;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin{

    //1.21 removed getMobLooting. Looting-based loot functions and conditions
    //(enchanted_count_increase, random_chance_with_enchanted_bonus) read the attacker's looting level here.
    @Inject(at = @At("RETURN"), method = "getEnchantmentLevel", cancellable = true)
    private static void spellboundGetLootingMixin(Holder<Enchantment> enchantment, LivingEntity entity, CallbackInfoReturnable<Integer> cir){
        if(enchantment.is(Enchantments.LOOTING)) {
            int bonus = SBEnchantmentHelper.getLooting(entity);
            if(bonus != 0) {
                cir.setReturnValue(cir.getReturnValue() + bonus);
            }
        }
    }

    //1.21 replacement for doPostDamageEffects. Every melee/projectile hit ends here; the attacker is the source's entity.
    @Inject(at = @At("RETURN"), method = "doPostAttackEffectsWithItemSource")
    private static void spellboundOnTargetDamagedMixin(ServerLevel level, Entity target, DamageSource source, @Nullable ItemStack weapon, CallbackInfo ci){
        if(source.getEntity() instanceof LivingEntity user) {
            //1.20.6 didn't run these for sweep targets; keep it that way
            if(user instanceof SpellboundPlayerEntity player && player.spellbound$isApplyingSweepEffects()){
                return;
            }
            SBEnchantmentHelper.onTargetDamaged(user, target);
        }
    }
}
