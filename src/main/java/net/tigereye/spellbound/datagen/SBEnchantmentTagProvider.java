package net.tigereye.spellbound.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBEnchantments;
import net.tigereye.spellbound.registration.SBTags;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Enchantment tags that replace the old Java overrides (the vanilla acquisition tags are added from the config at load time):
 * <ul>
 *     <li>{@code spellbound:exclusive_set/*} replaces {@code checkCompatibility}/{@code areNotInSameCategory}.
 *     Each category's set is its (hand-written) category tag, the category's vanilla "parent" enchantments, and
 *     anything vanilla already marks as exclusive with those parents. This is the same rule the old code applied.</li>
 *     <li>{@code minecraft:in_enchanting_table} etc. replace {@code isTreasureOnly}/{@code isTradeable}/{@code isDiscoverable}.</li>
 * </ul>
 */
public class SBEnchantmentTagProvider extends FabricTagProvider<Enchantment> {

    private static TagKey<Enchantment> vanillaExclusiveSet(String name) {
        return TagKey.create(Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace("exclusive_set/" + name));
    }

    /** Vanilla enchantments each category is mutually exclusive with (formerly SBTags.CATEGORY_PARENTS). */
    private static final Map<TagKey<Enchantment>, List<ResourceKey<Enchantment>>> PARENTS = Map.ofEntries(
            Map.entry(SBTags.DAMAGE_ENCHANTMENTS, List.of(Enchantments.SHARPNESS, Enchantments.POWER)),
            Map.entry(SBTags.EFFICIENCY_ENCHANTMENTS, List.of(Enchantments.EFFICIENCY)),
            Map.entry(SBTags.FORTUNE_ENCHANTMENTS, List.of(Enchantments.FORTUNE, Enchantments.SILK_TOUCH)),
            Map.entry(SBTags.LURE_ENCHANTMENTS, List.of(Enchantments.LURE)),
            Map.entry(SBTags.LOOTING_ENCHANTMENTS, List.of(Enchantments.LOOTING)),
            Map.entry(SBTags.META_ENCHANTMENTS, List.of()),
            Map.entry(SBTags.PROTECTION_ENCHANTMENTS, List.of(Enchantments.PROTECTION)),
            Map.entry(SBTags.REPAIR_ENCHANTMENTS, List.of(Enchantments.MENDING)),
            Map.entry(SBTags.RETALIATION_ENCHANTMENTS, List.of(Enchantments.THORNS)),
            Map.entry(SBTags.UNBREAKING_ENCHANTMENTS, List.of(Enchantments.UNBREAKING)),
            Map.entry(SBTags.UTILITY_ENCHANTMENTS, List.of(Enchantments.KNOCKBACK, Enchantments.PUNCH, Enchantments.RIPTIDE,
                    Enchantments.CHANNELING, Enchantments.FROST_WALKER, Enchantments.SOUL_SPEED, Enchantments.AQUA_AFFINITY))
    );

    /** Vanilla exclusive sets that already contain (or are owned by) a category's parents. */
    private static final Map<TagKey<Enchantment>, List<TagKey<Enchantment>>> PARENT_EXCLUSIVE_SETS = Map.of(
            SBTags.DAMAGE_ENCHANTMENTS, List.of(vanillaExclusiveSet("damage")),       //sharpness
            SBTags.FORTUNE_ENCHANTMENTS, List.of(vanillaExclusiveSet("mining")),      //fortune, silk touch
            SBTags.PROTECTION_ENCHANTMENTS, List.of(vanillaExclusiveSet("armor")),    //protection
            SBTags.REPAIR_ENCHANTMENTS, List.of(vanillaExclusiveSet("bow")),          //mending is exclusive with infinity
            SBTags.UTILITY_ENCHANTMENTS, List.of(vanillaExclusiveSet("riptide"),      //riptide, channeling
                    vanillaExclusiveSet("boots"))                                     //frost walker
    );

    public SBEnchantmentTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, Registries.ENCHANTMENT, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        for (TagKey<Enchantment> category : SBTags.ENCHANTMENT_CATEGORIES) {
            FabricTagBuilder builder = getOrCreateTagBuilder(SBTags.exclusiveSet(category.location().getPath()))
                    .forceAddTag(category); //hand-written, in data/spellbound/tags/enchantment
            PARENTS.get(category).forEach(builder::add);
            PARENT_EXCLUSIVE_SETS.getOrDefault(category, List.of()).forEach(builder::forceAddTag);
        }
        //enchantments in more than one category, or with extra incompatibilities, get their own set
        for (SBEnchantment enchantment : SBEnchantments.SBEnchantmentList) {
            TagKey<Enchantment> exclusiveSet = SBEnchantments.getExclusiveSet(enchantment);
            if (exclusiveSet.location().getPath().equals("exclusive_set/" + enchantment.getKey().location().getPath())) {
                FabricTagBuilder builder = getOrCreateTagBuilder(exclusiveSet);
                for (TagKey<Enchantment> category : SBEnchantments.CATEGORIES.get(enchantment)) {
                    builder.addTag(SBTags.exclusiveSet(category.location().getPath()));
                }
                if (enchantment == SBEnchantments.FISHER_OF_MEN) {
                    builder.add(SBEnchantments.DULLNESS.getKey());
                }
            }
        }
        //treasure / tradeable / enchanting table etc. depend on the config, so they're added at load time instead: SBEnchantmentConfig#addAcquisitionTags
    }
}
