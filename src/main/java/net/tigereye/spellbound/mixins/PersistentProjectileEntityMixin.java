package net.tigereye.spellbound.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.phys.EntityHitResult;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractArrow.class)
public class PersistentProjectileEntityMixin extends ProjectileEntityMixin{
    //the arrow's damage as an int, after vanilla enchantments (EnchantmentHelper.modifyDamage) and before crits
    @ModifyExpressionValue(at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;ceil(D)I"), method = "onHitEntity")
    protected int spellboundPersistentProjectileEntityOnEntityHitMixin(int damage, @Local(argsOnly = true) EntityHitResult entityHitResult){
        return SBEnchantmentHelper.getProjectileDamage((AbstractArrow)(Object)this, entityHitResult, damage);
    }

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;doPostAttackEffectsWithItemSource(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/item/ItemStack;)V"), method = "onHitEntity")
    public void spellboundPersistentProjectileEntityOnEntityHitMixinTwo(EntityHitResult entityHitResult, CallbackInfo info){
        SBEnchantmentHelper.onProjectileEntityHit((AbstractArrow)(Object)this, entityHitResult.getEntity());
    }
}
