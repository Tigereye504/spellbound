package net.tigereye.spellbound.enchantments.protection;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBEnchantments;
import net.tigereye.spellbound.registration.SBTags;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import net.tigereye.spellbound.util.SpellboundUtil;

import java.util.UUID;

public class HeartyEnchantment extends SBEnchantment{

    private static final ResourceLocation HEARTY_ID = ResourceLocation.fromNamespaceAndPath(Spellbound.MODID, "hearty_max_health");

    public HeartyEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(Spellbound.config.CAN_SHIELD_HAVE_ARMOR_ENCHANTMENTS ? SBTags.ARMOR_AND_SHIELD_ENCHANTABLE : ItemTags.ARMOR_ENCHANTABLE),
                Spellbound.config.hearty.WEIGHT, //enchantment weight
                Spellbound.config.hearty.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.hearty.BASE_POWER,Spellbound.config.hearty.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.hearty.BASE_POWER+Spellbound.config.hearty.POWER_RANGE,Spellbound.config.hearty.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.hearty.ANVIL_COST, //level cost at anvil
                Spellbound.config.CAN_SHIELD_HAVE_ARMOR_ENCHANTMENTS
                        ? new EquipmentSlotGroup[] {EquipmentSlotGroup.ARMOR, EquipmentSlotGroup.OFFHAND}
                        : new EquipmentSlotGroup[] {EquipmentSlotGroup.ARMOR}); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.hearty.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.hearty.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.hearty.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.hearty.IS_FOR_SALE;}

    @Override
    public void onEquipmentChangeOnce(int oldLevel, int newLevel, ItemStack oldItem, ItemStack newItem, LivingEntity entity){
        AttributeInstance att = entity.getAttribute(Attributes.MAX_HEALTH);
        if(att != null) {
            AttributeModifier mod = new AttributeModifier(HEARTY_ID,
                    (SBEnchantmentHelper.getSpellboundEnchantmentAmountCorrectlyWorn(entity.getAllSlots(),SBEnchantments.HEARTY,entity)*Spellbound.config.hearty.HEALTH_FACTOR_PER_LEVEL)+
                            (SBEnchantmentHelper.countSpellboundEnchantmentInstancesCorrectlyWorn(entity.getAllSlots(),SBEnchantments.HEARTY,entity)*Spellbound.config.hearty.HEALTH_FACTOR_BASE)
                            ,AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            SpellboundUtil.ReplaceAttributeModifier(att, mod);
            if(entity.getHealth() > entity.getMaxHealth()){
                entity.setHealth(entity.getMaxHealth());
            }
        }
    }
}
