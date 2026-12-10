package net.tigereye.spellbound.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.config.SBConfig;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBEnchantments;

/**
 * Generates the data-driven half of Spellbound's enchantments (run with {@code ./gradlew runDatagen}):
 * one {@code data/spellbound/enchantment/<name>.json} per {@link SBEnchantment}, plus the exclusive set
 * and vanilla behaviour tags. Output goes to {@code src/main/generated} and is committed.
 * <p>
 * Always generated from the <em>default</em> config, so the shipped data doesn't depend on whoever ran datagen.
 */
public class SpellboundDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        useDefaultConfig();
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(SBEnchantmentProvider::new);
        pack.addProvider(SBEnchantmentTagProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        useDefaultConfig();
        registryBuilder.add(Registries.ENCHANTMENT, SpellboundDataGenerator::bootstrapEnchantments);
    }

    private static void useDefaultConfig() {
        Spellbound.config = new SBConfig();
    }

    private static void bootstrapEnchantments(BootstrapContext<Enchantment> context) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);
        for (SBEnchantment enchantment : SBEnchantments.SBEnchantmentList) {
            context.register(enchantment.getKey(),
                    Enchantment.enchantment(enchantment.getDefinition(items))
                            .exclusiveWith(enchantments.getOrThrow(SBEnchantments.getExclusiveSet(enchantment)))
                            .build(enchantment.getKey().location()));
        }
    }
}
