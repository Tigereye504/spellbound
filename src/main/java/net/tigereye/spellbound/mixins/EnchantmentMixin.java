package net.tigereye.spellbound.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.enchantment.Enchantment;
import net.tigereye.spellbound.util.SBEnchantmentConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Soft level caps: levels past the cap need POWER_TO_EXCEED_SOFT_CAP more enchanting power. */
@Mixin(Enchantment.class)
public class EnchantmentMixin {

    @ModifyReturnValue(method = "getMinCost", at = @At("RETURN"))
    private int spellbound$softCapMinCost(int cost, @Local(argsOnly = true) int level) {
        return SBEnchantmentConfig.adjustCost((Enchantment) (Object) this, level, cost);
    }

    @ModifyReturnValue(method = "getMaxCost", at = @At("RETURN"))
    private int spellbound$softCapMaxCost(int cost, @Local(argsOnly = true) int level) {
        return SBEnchantmentConfig.adjustCost((Enchantment) (Object) this, level, cost);
    }
}
