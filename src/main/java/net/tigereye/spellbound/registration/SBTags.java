package net.tigereye.spellbound.registration;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.tigereye.spellbound.Spellbound;

import java.util.*;


public class SBTags {

    public static final List<TagKey<Enchantment>> ENCHANTMENT_CATEGORIES = new LinkedList<>();
    public static final TagKey<Enchantment> DAMAGE_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"damage"));
    public static final TagKey<Enchantment> EFFICIENCY_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"efficiency"));
    public static final TagKey<Enchantment> FORTUNE_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"fortune"));
    public static final TagKey<Enchantment> LOOTING_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"looting"));
    public static final TagKey<Enchantment> LURE_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"lure"));
    public static final TagKey<Enchantment> META_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"meta"));
    public static final TagKey<Enchantment> PROTECTION_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"protection"));
    public static final TagKey<Enchantment> REPAIR_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"repair"));
    public static final TagKey<Enchantment> RETALIATION_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"retaliation"));
    public static final TagKey<Enchantment> UNBREAKING_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"unbreaking"));
    public static final TagKey<Enchantment> UTILITY_ENCHANTMENTS = TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"utility"));

    public static final TagKey<Item> ALL_WEAPONS_ENCHANTABLE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"enchantable/all_weapons"));
    public static final TagKey<Item> ARMOR_AND_SHIELD_ENCHANTABLE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"enchantable/armor_and_shield"));
    public static final TagKey<Item> RANGED_WEAPONS_ENCHANTABLE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"enchantable/ranged_weapons"));
    public static final TagKey<Item> JOUSTING_ENCHANTABLE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"enchantable/jousting"));
    public static final TagKey<Item> AXE_ENCHANTABLE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID,"enchantable/axes"));

    public static TagKey<Enchantment> exclusiveSet(String name){
        return TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID, "exclusive_set/" + name));
    }

    public static void register(){
        ENCHANTMENT_CATEGORIES.add(DAMAGE_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(EFFICIENCY_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(FORTUNE_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(LURE_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(LOOTING_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(META_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(PROTECTION_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(REPAIR_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(RETALIATION_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(UNBREAKING_ENCHANTMENTS);
        ENCHANTMENT_CATEGORIES.add(UTILITY_ENCHANTMENTS);
        //Category incompatibilities (formerly CATEGORY_PARENTS) are now data:
        //see the exclusive_set tags produced by SBEnchantmentTagProvider.
    }
}
