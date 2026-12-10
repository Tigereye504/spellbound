package net.tigereye.spellbound.enchantments.utility.chestplate;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.util.SpellboundUtil;

public class AttractiveEnchantment extends SBEnchantment{

    public AttractiveEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.ARMOR_ENCHANTABLE),
                items.getOrThrow(ItemTags.CHEST_ARMOR_ENCHANTABLE),
                Spellbound.config.attractive.WEIGHT, //enchantment weight
                Spellbound.config.attractive.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.attractive.BASE_POWER,Spellbound.config.attractive.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.attractive.BASE_POWER+Spellbound.config.attractive.POWER_RANGE,Spellbound.config.attractive.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.attractive.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.ARMOR); //prefered slots
    }

    @Override
    public boolean isEnabled() {
        return Spellbound.config.attractive.ENABLED;
    }
    @Override
    public int getSoftLevelCap(){return Spellbound.config.attractive.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.attractive.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.attractive.IS_FOR_SALE;}

    @Override
    public void onTickWhileEquipped(int level, ItemStack stack, LivingEntity entity){
        if(entity.getItemBySlot(entity.getEquipmentSlotForItem(stack)) != stack){
            return;
        }
        SpellboundUtil.pushPullEntitiesPlayersInRange(Spellbound.config.attractive.RANGE, Spellbound.config.attractive.STRENGTH, entity);
    }
}
