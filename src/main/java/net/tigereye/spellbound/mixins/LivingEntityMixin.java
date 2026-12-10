package net.tigereye.spellbound.mixins;

import org.spongepowered.asm.mixin.Final;
import net.minecraft.core.Holder;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.google.common.collect.Maps;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.tigereye.spellbound.interfaces.DelayedAction;
import net.tigereye.spellbound.interfaces.SpellboundLivingEntity;
import net.tigereye.spellbound.registration.SBStatusEffects;
import net.tigereye.spellbound.util.NetworkingUtil;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import net.tigereye.spellbound.mob_effect.SBStatusEffectHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements SpellboundLivingEntity {

    @Shadow protected float lastHurt;
    @Shadow @Final private Map<Holder<MobEffect>, MobEffectInstance> activeEffects;
    @Unique
    private Vec3 SB_OldPos;
    @Unique
    private Vec3 SB_LastPos;
    @Unique
    private final List<DelayedAction> delayedActions = new LinkedList<>();
    @Unique
    private final List<DelayedAction> delayedActionsQueue = new LinkedList<>();
    @Unique
    private boolean performingDelayedActions = false;
    @Unique
    private int graceTicks = 0;
    @Unique
    private float graceMagnitude = 0;
    @Unique
    private static final EntityDataAccessor<Boolean> SHIELDED = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private static final EntityDataAccessor<Optional<UUID>> LAST_PRIMER = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.OPTIONAL_UUID);
    @Unique
    private static final EntityDataAccessor<Optional<UUID>> LAST_TETHER = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.OPTIONAL_UUID);

    public void spellbound$addDelayedAction(DelayedAction action){
        if (performingDelayedActions)
            delayedActionsQueue.add(action);
        else
            delayedActions.add(action);
    }

    public List<DelayedAction> spellbound$getDelayedActions(){
        return delayedActions;
    }

    public LivingEntityMixin(EntityType<?> type, Level world) {
        super(type, world);
    }

    //@Inject(at = @At("TAIL"), method = "initDataTracker")
    //public void HellishMaterialsInitDataTrackerMixin(CallbackInfo info){
    //    this.dataTracker.startTracking(SB_DurabilityBuffer,0f);
    //}


    @Inject(at = @At(value = "RETURN"),method = "getArmorValue", cancellable = true)
    public void spellboundLivingEntityGetArmorMixin(CallbackInfoReturnable<Integer> info){
        info.setReturnValue(info.getReturnValueI() + SBEnchantmentHelper.getArmorAmount((LivingEntity)(Object)this));
    }

    @Inject(method = "hurt", at = @At(value = "INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;actuallyHurt(Lnet/minecraft/world/damagesource/DamageSource;F)V",ordinal = 1))
    public void spellboundLivingEntityApplyIFramesDurationMixin(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir){
        this.lastHurt = SBEnchantmentHelper.onApplyIFrameMagnitude(this.lastHurt, source, amount, (LivingEntity)(Object)this);
        int duration = SBEnchantmentHelper.onApplyIFrameDuration(this.invulnerableTime, source, amount, (LivingEntity)(Object)this);
        if(!this.level().isClientSide && ((LivingEntity)(Object)this) instanceof ServerPlayer entity){
            NetworkingUtil.sendGraceDataPacket(this.lastHurt,duration-10,entity);
        }
        this.invulnerableTime = duration;
    }

    @ModifyVariable(at = @At("HEAD"), ordinal = 0, method = "getDamageAfterArmorAbsorb")
    public float spellboundLivingEntityApplyArmorMixin(float amount, DamageSource source){
        amount = SBStatusEffectHelper.onPreArmorDefense(source,(LivingEntity)(Object)this,amount);
        return SBEnchantmentHelper.onPreArmorDefense(source,(LivingEntity)(Object)this,amount);
    }

    @Inject(method = "heal", at =@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setHealth(F)V", shift = At.Shift.AFTER))
    public void spellboundLivingEntityHealMixin(float amount, CallbackInfo info){
        SBEnchantmentHelper.afterHeal((LivingEntity)(Object)this,amount);
    }

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setHealth(F)V", shift = At.Shift.AFTER), method = "actuallyHurt")
    public void spellboundLivingEntityApplyDamagePostDamageMixin(DamageSource source, float amount, CallbackInfo info){
        SBEnchantmentHelper.onTakeRedHealthDamage(source,(LivingEntity)(Object)this,amount);
        if(source.getEntity() instanceof LivingEntity attacker) {
            SBEnchantmentHelper.onDoRedHealthDamage(attacker, source, (LivingEntity) (Object) this, amount);
        }
    }

    //Lnet/minecraft/enchantment/EnchantmentHelper;getProtectionAmount(
    //  Ljava/lang/Iterable;
    //  Lnet/minecraft/entity/damage/DamageSource;
    //)I
    //1.21: protection is a float from getDamageProtection(ServerLevel, LivingEntity, DamageSource)
    @ModifyExpressionValue(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getDamageProtection(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/damagesource/DamageSource;)F"), method = "getDamageAfterMagicAbsorb")
    public float spellboundLivingEntityApplyEnchantmentsToDamageMixin(float protection, @Local(argsOnly = true) DamageSource source, @Local(argsOnly = true) float amount){
        return SBEnchantmentHelper.getProtectionAmount(source,(LivingEntity)(Object)this,protection,amount);
    }

    @Inject(at = @At("HEAD"), method = "baseTick")
    public void spellboundLivingEntityBaseTickMixin(CallbackInfo info){
        performingDelayedActions = true;
        for (DelayedAction action : delayedActions) {
            if(action.actOrDecrementTicks()){
                delayedActionsQueue.add(action);
            }
        }
        delayedActions.clear();
        delayedActions.addAll(delayedActionsQueue);
        delayedActionsQueue.clear();
        performingDelayedActions = false;
        SBEnchantmentHelper.onTickAlways((LivingEntity)(Object)this);
        SBEnchantmentHelper.onTickWhileEquipped((LivingEntity)(Object)this);
        if(graceTicks > 0){
            --graceTicks;
        }
    }

    @Inject(at = @At("HEAD"), method = "checkTotemDeathProtection", cancellable = true)
    public void spellboundLivingEntityTryUseTotemMixin(DamageSource source, CallbackInfoReturnable<Boolean> cir){
        if(SBEnchantmentHelper.onLethalDamage(source,(LivingEntity)(Object)this)){
            cir.setReturnValue(true);
        }
    }

    //@Inject(at = @At("HEAD"), method = "onKilledBy")
    //Lnet/minecraft/entity/LivingEntity;onKilledBy(
    //  Lnet/minecraft/entity/LivingEntity;
    //)V
    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;createWitherRose(Lnet/minecraft/world/entity/LivingEntity;)V"), method = "die")
    public void spellboundLivingEntityOnDeathMixin(DamageSource source, CallbackInfo info){
        SBEnchantmentHelper.onDeath(source,(LivingEntity) (Object) this);
        SBStatusEffectHelper.onDeath(source,(LivingEntity) (Object) this);
    }

    @Inject(method = "collectEquipmentChanges", at = @At(value = "INVOKE", target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private void spellboundLivingEntityOnEquipmentChange(CallbackInfoReturnable<Map<EquipmentSlot, ItemStack>> cir, @Local EquipmentSlot equipmentSlot, @Local(ordinal = 0) ItemStack previousStack, @Local(ordinal = 1) ItemStack currentStack) {
        SBEnchantmentHelper.onEquipmentChange((LivingEntity) (Object) this, equipmentSlot, previousStack, currentStack);
    }

    @Inject(at = @At("TAIL"), method = "jumpFromGround")
    public void spellboundLivingEntityJumpMixin(CallbackInfo info){
        SBEnchantmentHelper.onJump((LivingEntity)(Object)this);
    }

    @Inject(at = @At("HEAD"), method = "defineSynchedData")
    public void spellboundLivingEntityInitDataTracker(SynchedEntityData.Builder builder, CallbackInfo info){
        builder.define(SHIELDED, false);
        builder.define(LAST_PRIMER, Optional.empty());
        builder.define(LAST_TETHER, Optional.empty());
    }

    @Inject(at = @At("HEAD"), method = "updateInvisibilityStatus")
    public void spellboundLivingEntityUpdatePotionVisibilityMixin(CallbackInfo info){
        this.entityData.set(SHIELDED, this.activeEffects.containsKey(SBStatusEffects.SHIELDED));
    }

    @Inject(at = @At(value = "RETURN"),method = "removeAllEffects")
    public void spellboundRemoveAllEffectsMixin(CallbackInfoReturnable<Boolean> info){
        SBEnchantmentHelper.onStatusEffectsCleared((LivingEntity)(Object)this);
    }

    @Override
    public void spellbound$updatePositionTracker(Vec3 pos) {
        SB_OldPos = SB_LastPos;
        SB_LastPos = pos;
    }

    @Override
    public Vec3 spellbound$readPositionTracker() {
        return SB_OldPos;
    }

    public float spellbound$getGraceMagnitude(){
        return graceMagnitude;
    }
    public int spellbound$getGraceTicks(){
        return graceTicks;
    }
    public void spellbound$setGraceMagnitude(float lastDamageTaken){
        this.graceMagnitude = lastDamageTaken;
    }

    public void spellbound$setGraceTicks(int iFrameTicks){
        graceTicks = iFrameTicks;
    }
    public boolean spellbound$shouldDisplayShielded(){return this.entityData.get(SHIELDED);}
    
    public void spellbound$setLastPrimer(UUID uuid){this.entityData.set(LAST_PRIMER,Optional.ofNullable(uuid));}
    public UUID spellbound$getLastPrimer(){return this.entityData.get(LAST_PRIMER).orElse(null);}
    
    public void spellbound$setLastTether(UUID uuid){this.entityData.set(LAST_TETHER,Optional.ofNullable(uuid));}
    public UUID spellbound$getLastTether(){return this.entityData.get(LAST_TETHER).orElse(null);}
}
