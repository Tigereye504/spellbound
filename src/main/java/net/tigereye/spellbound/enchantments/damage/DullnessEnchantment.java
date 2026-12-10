package net.tigereye.spellbound.enchantments.damage;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.util.SpellboundUtil;

public class DullnessEnchantment extends SBEnchantment {

    public DullnessEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                items.getOrThrow(ItemTags.MINING_ENCHANTABLE),
                Spellbound.config.dullness.WEIGHT, //enchantment weight
                Spellbound.config.dullness.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.dullness.BASE_POWER,Spellbound.config.dullness.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.dullness.BASE_POWER+Spellbound.config.dullness.POWER_RANGE,Spellbound.config.dullness.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.dullness.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }

    @Override
    public boolean isEnabled() {return Spellbound.config.dullness.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.dullness.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.dullness.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.dullness.IS_FOR_SALE;}

    @Override
    public float getDamageBonus(int level, ItemStack stack, LivingEntity attacker, Entity defender) {
        return -1.5f - level;
    }

}
