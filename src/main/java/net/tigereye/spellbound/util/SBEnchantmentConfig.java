package net.tigereye.spellbound.util;

import com.google.common.collect.MapMaker;
import me.shedaniel.autoconfig.ConfigHolder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.config.SBConfig;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBEnchantments;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Applies {@link SBConfig} to the data-driven enchantments. Since 1.21 enchantments are loaded from data packs, so the
 * config is applied whenever data is (re)loaded: world load, joining a server, or {@code /reload}.
 * <ul>
 *     <li>Definitions (weight, levels, costs, items, slots) and {@code DISABLE_INCOMPATIBILITY}: {@link #configure},
 *     called as each enchantment is registered (see RegistryDataLoaderMixin).</li>
 *     <li>Treasure / for sale / enabled: membership of the vanilla acquisition tags, added by {@link #addAcquisitionTags}
 *     as enchantment tags load (see TagLoaderMixin). Data packs can still add to these tags.</li>
 *     <li>Soft caps: {@link #adjustCost} (see EnchantmentMixin).</li>
 * </ul>
 */
public final class SBEnchantmentConfig {
    private static final String TAG_SOURCE = Spellbound.MODID + " config";

    /** Loaded enchantment instance -> behaviour. Weak identity keys, so old registries from previous reloads can be collected. */
    private static final Map<Enchantment, SBEnchantment> LOADED = new MapMaker().weakKeys().makeMap();

    private SBEnchantmentConfig() {}

    public static void register(ConfigHolder<SBConfig> holder) {
        //keep Spellbound.config pointing at the live config if the config screen or a reload swaps the instance
        holder.registerSaveListener((h, config) -> {
            Spellbound.config = config;
            return InteractionResult.PASS;
        });
        holder.registerLoadListener((h, config) -> {
            Spellbound.config = config;
            return InteractionResult.PASS;
        });
    }

    /** @return the behaviour of a loaded enchantment, or null if it isn't a Spellbound enchantment. */
    public static @Nullable SBEnchantment get(Enchantment enchantment) {
        return LOADED.get(enchantment);
    }

    /**
     * Rebuilds a Spellbound enchantment's definition from the current config. Effects and description come from the
     * data file; the exclusive set does too unless {@code DISABLE_INCOMPATIBILITY} is set.
     */
    public static Enchantment configure(ResourceKey<Enchantment> key, Enchantment loaded, RegistryOps<?> ops) {
        SBEnchantment sbEnchantment = SBEnchantments.BY_KEY.get(key);
        if (sbEnchantment == null) {
            return loaded;
        }
        HolderGetter<Item> items = ops.getter(Registries.ITEM).orElseGet(BuiltInRegistries.ITEM::asLookup);
        HolderSet<Enchantment> exclusiveSet = loaded.exclusiveSet();
        if (Spellbound.config.DISABLE_INCOMPATIBILITY) {
            //only the category rules are disabled; Fisher of Men's specific conflict with Dullness stays
            HolderGetter<Enchantment> enchantments = ops.getter(Registries.ENCHANTMENT).orElse(null);
            exclusiveSet = sbEnchantment == SBEnchantments.FISHER_OF_MEN && enchantments != null
                    ? HolderSet.direct(enchantments.getOrThrow(SBEnchantments.DULLNESS.getKey()))
                    : HolderSet.direct();
        }
        Enchantment.EnchantmentDefinition definition = sbEnchantment.getDefinition(items);
        if (!sbEnchantment.isEnabled()) {
            //previously SBEnchantment#canEnchant returned false. No supported items blocks every route:
            //enchanting table, anvil, /enchant, loot functions. Items that already have it keep its effects.
            definition = new Enchantment.EnchantmentDefinition(HolderSet.direct(), Optional.empty(), definition.weight(),
                    definition.maxLevel(), definition.minCost(), definition.maxCost(), definition.anvilCost(), definition.slots());
        }
        Enchantment configured = new Enchantment(loaded.description(), definition, exclusiveSet, loaded.effects());
        LOADED.put(configured, sbEnchantment);
        return configured;
    }

    /** Replaces the old isTreasureOnly / isTradeable / isDiscoverable / disabled overrides. */
    public static void addAcquisitionTags(Map<ResourceLocation, List<TagLoader.EntryWithSource>> tags) {
        for (SBEnchantment enchantment : SBEnchantments.SBEnchantmentList) {
            if (!enchantment.isEnabled()) {
                continue; //disabled enchantments can't be obtained
            }
            ResourceLocation id = enchantment.getKey().location();
            if (enchantment.isTreasure()) {
                add(tags, EnchantmentTags.TREASURE, id); //also doubles the trade price, as for vanilla treasure
            } else {
                //not #minecraft:non_treasure, since that would also make every non-treasure enchantment tradeable
                add(tags, EnchantmentTags.IN_ENCHANTING_TABLE, id);
                add(tags, EnchantmentTags.ON_MOB_SPAWN_EQUIPMENT, id);
                add(tags, EnchantmentTags.ON_TRADED_EQUIPMENT, id);
            }
            if (enchantment.isDiscoverable()) add(tags, EnchantmentTags.ON_RANDOM_LOOT, id);
            if (enchantment.isTradeable()) add(tags, EnchantmentTags.TRADEABLE, id);
        }
    }

    private static void add(Map<ResourceLocation, List<TagLoader.EntryWithSource>> tags, TagKey<Enchantment> tag, ResourceLocation id) {
        tags.computeIfAbsent(tag.location(), k -> new ArrayList<>()).add(new TagLoader.EntryWithSource(TagEntry.element(id), TAG_SOURCE));
    }

    /** Enchanting power needed for a level above the soft cap goes up by POWER_TO_EXCEED_SOFT_CAP. */
    public static int adjustCost(Enchantment enchantment, int level, int cost) {
        SBEnchantment sbEnchantment = get(enchantment);
        if (sbEnchantment != null && level > sbEnchantment.getSoftLevelCap()) {
            return cost + Spellbound.config.POWER_TO_EXCEED_SOFT_CAP;
        }
        return cost;
    }
}
