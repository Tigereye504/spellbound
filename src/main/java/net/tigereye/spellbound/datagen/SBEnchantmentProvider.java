package net.tigereye.spellbound.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantment;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBEnchantments;

import java.util.concurrent.CompletableFuture;

/** Writes data/spellbound/enchantment/*.json from the entries built in {@link SpellboundDataGenerator}. */
public class SBEnchantmentProvider extends FabricDynamicRegistryProvider {

    public SBEnchantmentProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        HolderLookup.RegistryLookup<Enchantment> lookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        for (SBEnchantment enchantment : SBEnchantments.SBEnchantmentList) {
            entries.add(lookup.getOrThrow(enchantment.getKey()));
        }
    }

    @Override
    public String getName() {
        return "Spellbound Enchantments";
    }
}
