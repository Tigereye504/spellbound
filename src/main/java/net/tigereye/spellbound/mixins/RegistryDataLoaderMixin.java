package net.tigereye.spellbound.mixins;

import com.google.gson.JsonElement;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.tigereye.spellbound.util.SBEnchantmentConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Applies the config to Spellbound's enchantments as they're loaded from data packs (server side; clients get the result synced). */
@Mixin(RegistryDataLoader.class)
public class RegistryDataLoaderMixin {

    @SuppressWarnings({"unchecked", "rawtypes"})
    @WrapOperation(method = "loadElementFromResource",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/WritableRegistry;register(Lnet/minecraft/resources/ResourceKey;Ljava/lang/Object;Lnet/minecraft/core/RegistrationInfo;)Lnet/minecraft/core/Holder$Reference;"))
    private static Holder.Reference<?> spellbound$configureEnchantment(WritableRegistry registry, ResourceKey key, Object value, RegistrationInfo info,
                                                                        Operation<Holder.Reference<?>> original,
                                                                        @Local(argsOnly = true) RegistryOps<JsonElement> ops) {
        if (registry.key() == Registries.ENCHANTMENT && value instanceof Enchantment enchantment) {
            value = SBEnchantmentConfig.configure((ResourceKey<Enchantment>) key, enchantment, ops);
        }
        return original.call(registry, key, value, info);
    }
}
