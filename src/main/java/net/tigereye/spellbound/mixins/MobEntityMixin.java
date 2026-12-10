package net.tigereye.spellbound.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Mob.class)
public class MobEntityMixin {

    //1.21: enchantment damage comes from EnchantmentHelper.modifyDamage (server only)
    @ModifyExpressionValue(at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;modifyDamage(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;F)F"),
            method = "doHurtTarget")
    public float spellboundMobEntityTryAttackMixin(float f, @Local(argsOnly = true) Entity target){
        return f + SBEnchantmentHelper.getDamageBonus((LivingEntity)(Object)this, target);
    }
}
