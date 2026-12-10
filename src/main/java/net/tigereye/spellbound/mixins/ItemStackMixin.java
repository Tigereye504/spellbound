package net.tigereye.spellbound.mixins;

import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.item.Item;
import net.minecraft.server.level.ServerLevel;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    //1.21: Unbreaking is applied by EnchantmentHelper.processDurabilityChange; Spellbound runs on its result.
    @ModifyExpressionValue(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;processDurabilityChange(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;I)I"),
            method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V")
    public int spellboundItemStackUnbreakingMixin(int amount, @Local(argsOnly = true) @Nullable ServerPlayer player){
        return SBEnchantmentHelper.beforeDurabilityLoss((ItemStack)(Object)this,player,amount);
    }


    //1.21 shrinks the stack before the break callback, so hook just before shrink() while the enchantments are still readable.
    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V"), method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V")
    public void spellboundItemStackDamageMixin(int i, ServerLevel level, @Nullable ServerPlayer serverPlayer, Consumer<Item> onBreak, CallbackInfo ci){
        SBEnchantmentHelper.onItemDestroyed((ItemStack)(Object)this, serverPlayer);
    }

    @Inject(at = @At("HEAD"), method = "inventoryTick")
    public void spellboundItemStackInventoryTickMixin(Level world, Entity entity, int slot, boolean selected, CallbackInfo ci){
        if(((ItemStack)(Object)this).isEnchanted()){
            SBEnchantmentHelper.onInventoryTick((ItemStack)(Object)this, world, entity, slot, selected);
        }
    }

    @Inject(at = @At("RETURN"), method = "useOn")
    public void spellboundItemStackOnUseMixin(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir){
        if(((ItemStack)(Object)this).isEnchanted()){
            SBEnchantmentHelper.onItemUse((ItemStack)(Object)this, context, cir.getReturnValue());
        }
    }
}
