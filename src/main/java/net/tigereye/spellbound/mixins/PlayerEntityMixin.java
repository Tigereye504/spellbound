package net.tigereye.spellbound.mixins;

import net.minecraft.server.level.ServerLevel;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.tigereye.spellbound.interfaces.SpellboundPlayerEntity;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerEntityMixin implements SpellboundPlayerEntity {

    @Unique
    boolean spellboundEnchantments_IsMakingFullChargeAttack = false;

    @Unique
    boolean spellbound$applyingSweepEffects = false;

    //1.21: vanilla's enchantment damage is now getEnchantedDamage(target, base, source) - base.
    //ordinal 0 is the main target; ordinal 1 is the sweep, which never received Spellbound's bonus.
    @ModifyExpressionValue(at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Player;getEnchantedDamage(Lnet/minecraft/world/entity/Entity;FLnet/minecraft/world/damagesource/DamageSource;)F",
            ordinal = 0),
            method = "attack")
    public float spellboundPlayerEntityAttackMixin(float enchantedDamage, @Local(argsOnly = true) Entity target){
        return enchantedDamage + SBEnchantmentHelper.getDamageBonus((Player)(Object)this, target);
    }

    //1.21 runs post-attack enchantment effects on every sweep target too (1.20.6 only did the main target).
    //Flag the sweep call so Spellbound's on-hit effects keep firing once per attack.
    @WrapOperation(at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;doPostAttackEffects(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;)V",
            ordinal = 0),
            method = "attack")
    public void spellboundPlayerEntitySweepEffectsMixin(ServerLevel level, Entity sweepTarget, DamageSource source, Operation<Void> original){
        spellbound$applyingSweepEffects = true;
        try {
            original.call(level, sweepTarget, source);
        } finally {
            spellbound$applyingSweepEffects = false;
        }
    }

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;setHealth(F)V", shift = At.Shift.AFTER), method = "actuallyHurt")
    public void spellboundLivingEntityApplyDamagePostDamageMixin(DamageSource source, float amount, CallbackInfo info){
        SBEnchantmentHelper.onTakeRedHealthDamage(source,(LivingEntity)(Object)this,amount);
        if(source.getEntity() instanceof LivingEntity attacker) {
            SBEnchantmentHelper.onDoRedHealthDamage(attacker, source, (LivingEntity) (Object) this, amount);
        }
    }

    @Override
    public void spellbound$setIsMakingFullChargeAttack(boolean set) {
        spellboundEnchantments_IsMakingFullChargeAttack = set;
    }

    @Override
    public boolean spellbound$isMakingFullChargeAttack() {
        return spellboundEnchantments_IsMakingFullChargeAttack;
    }

    @Override
    public boolean spellbound$isApplyingSweepEffects() {
        return spellbound$applyingSweepEffects;
    }

    //Lnet/minecraft/entity/player/PlayerEntity;resetLastAttackedTicks()V
    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;resetAttackStrengthTicker()V"), method = "attack")
    public void spellboundPlayerEntityAttackMixin(CallbackInfo info){
        spellbound$setIsMakingFullChargeAttack(((Player)(Object)this).getAttackStrengthScale(0.5F) == 1);
    }

    //Lnet/minecraft/entity/effect/StatusEffectUtil;hasHaste(
    //   Lnet/minecraft/entity/LivingEntity;
    //)B
    @ModifyVariable(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/effect/MobEffectUtil;hasDigSpeed(Lnet/minecraft/world/entity/LivingEntity;)Z"), ordinal = 0 ,method = "getDestroySpeed")
    public float spellboundPlayerEntityGetBlockBreakingSpeedMixin(float f, BlockState block){
        return SBEnchantmentHelper.getMiningSpeed((Player)(Object)this, block, f);
    }

    //interact(Entity entity, Hand hand)
    @Inject(at = @At(value = "HEAD"),method = "interactOn")
    public void spellboundPlayerEntityInteractMixin(Entity entity, InteractionHand hand, CallbackInfoReturnable<InteractionResult> info){
        SBEnchantmentHelper.onActivate((Player)(Object)this, entity, hand);
    }

}
