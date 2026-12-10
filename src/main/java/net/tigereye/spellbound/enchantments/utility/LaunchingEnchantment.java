package net.tigereye.spellbound.enchantments.utility;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.interfaces.SpellboundPlayerEntity;
import net.tigereye.spellbound.registration.SBTags;
import net.tigereye.spellbound.util.SpellboundUtil;

public class LaunchingEnchantment extends SBEnchantment{

    public LaunchingEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(SBTags.ALL_WEAPONS_ENCHANTABLE),
                Spellbound.config.launching.WEIGHT, //enchantment weight
                Spellbound.config.launching.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.launching.BASE_POWER,Spellbound.config.launching.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.launching.BASE_POWER+Spellbound.config.launching.POWER_RANGE,Spellbound.config.launching.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.launching.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.launching.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.launching.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.launching.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.launching.IS_FOR_SALE;}

    @Override
    public void doPostAttack(LivingEntity user, Entity target, int level) {
        if(user instanceof SpellboundPlayerEntity &&
                !(((SpellboundPlayerEntity)user).spellbound$isMakingFullChargeAttack())){
            return;
        }
        target.setDeltaMovement(target.getDeltaMovement().x,Math.abs(target.getDeltaMovement().y)+(level*.3),target.getDeltaMovement().z);
    }
}
