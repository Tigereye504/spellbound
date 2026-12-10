package net.tigereye.spellbound.enchantments.utility.chestplate;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.util.SpellboundUtil;

public class WarlikeEnchantment extends SBEnchantment{

    public WarlikeEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.ARMOR_ENCHANTABLE),
                items.getOrThrow(ItemTags.CHEST_ARMOR_ENCHANTABLE),
                Spellbound.config.warlike.WEIGHT, //enchantment weight
                Spellbound.config.warlike.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.warlike.BASE_POWER,Spellbound.config.warlike.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.warlike.BASE_POWER+Spellbound.config.warlike.POWER_RANGE,Spellbound.config.warlike.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.warlike.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.ARMOR); //prefered slots
    }

    @Override
    public boolean isEnabled() {
        return Spellbound.config.warlike.ENABLED;
    }
    @Override
    public int getSoftLevelCap(){return Spellbound.config.warlike.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.warlike.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.warlike.IS_FOR_SALE;}

    @Override
    public float getLocalDifficultyModifier(int level, Level world, Player player, ItemStack itemStack) {
        return level*Spellbound.config.warlike.DIFFICULTY_PER_RANK;
    }
}
