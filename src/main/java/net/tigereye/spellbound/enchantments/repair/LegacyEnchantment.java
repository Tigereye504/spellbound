package net.tigereye.spellbound.enchantments.repair;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import net.tigereye.spellbound.util.SpellboundUtil;


public class LegacyEnchantment extends SBEnchantment {

    public LegacyEnchantment() {
        super(false); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.DURABILITY_ENCHANTABLE),
                Spellbound.config.legacy.WEIGHT, //enchantment weight
                Spellbound.config.legacy.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.legacy.BASE_POWER,Spellbound.config.legacy.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.legacy.BASE_POWER+Spellbound.config.legacy.POWER_RANGE,Spellbound.config.legacy.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.legacy.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    public boolean isEnabled() {return Spellbound.config.legacy.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.legacy.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.legacy.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.legacy.IS_FOR_SALE;}


    @Override
    public void onToolBreak(int level, ItemStack itemStack, Entity entity) {
        ItemStack book = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(book,EnchantmentHelper.getEnchantmentsForCrafting(itemStack));
        SBEnchantmentHelper.onLegacyToolBreak(book,itemStack,entity);
        if(entity instanceof Player pEntity) {
            if (!pEntity.addItem(book)) {
                entity.spawnAtLocation(book, 0.5f);
            }
        }
        else{
            entity.spawnAtLocation(book, 0.5f);
        }
    }

}
