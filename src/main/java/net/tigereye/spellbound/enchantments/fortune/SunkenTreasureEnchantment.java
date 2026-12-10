package net.tigereye.spellbound.enchantments.fortune;

import net.tigereye.spellbound.util.SBEnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.util.SBLootEvents;
import net.tigereye.spellbound.data.SunkenTreasure.SunkenTreasureManager;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBComponents;
import net.tigereye.spellbound.registration.SBEnchantments;
import net.tigereye.spellbound.registration.SBItems;

import java.util.ArrayList;
import java.util.List;

public class SunkenTreasureEnchantment extends SBEnchantment {


    public SunkenTreasureEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.FISHING_ENCHANTABLE),
                Spellbound.config.sunkenTreasure.WEIGHT, //enchantment weight
                Spellbound.config.sunkenTreasure.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.sunkenTreasure.BASE_POWER,Spellbound.config.sunkenTreasure.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.sunkenTreasure.BASE_POWER+Spellbound.config.sunkenTreasure.POWER_RANGE,Spellbound.config.sunkenTreasure.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.sunkenTreasure.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.sunkenTreasure.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.sunkenTreasure.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.sunkenTreasure.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.sunkenTreasure.IS_FOR_SALE;}

    public static void registerSunkenTreasureCrateFishing(){
        SBLootEvents.ADD_LOOT.register((type, lootContext) -> {
            List<ItemStack> loot = new ArrayList<>();
            if(!lootContext.getLevel().isClientSide && type == LootContextParamSets.FISHING) {
                ItemStack tool = lootContext.getParamOrNull(LootContextParams.TOOL);
                if (tool != null) {
                    int level = SBEnchantmentHelper.getLevel(SBEnchantments.SUNKEN_TREASURE, tool);
                    if(lootContext.getRandom().nextFloat() < (level * Spellbound.config.sunkenTreasure.CRATE_CHANCE_PER_LEVEL)){
                        ItemStack crate = new ItemStack(SBItems.CRATE);
                        crate.set(SBComponents.CRATE_DIMENSION, lootContext.getLevel().dimension().location().toString());
                        crate.set(SBComponents.CRATE_QUALITY, SunkenTreasureManager.getWeightedRandomQuality(lootContext.getRandom(),lootContext.getLuck()));
                        loot.add(crate);
                    }
                }
            }
            return loot;
        });
    }
}
