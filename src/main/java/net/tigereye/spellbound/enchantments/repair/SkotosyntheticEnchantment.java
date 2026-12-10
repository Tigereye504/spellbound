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
import net.minecraft.world.level.Level;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.util.SpellboundUtil;

public class SkotosyntheticEnchantment extends SBEnchantment {

    public SkotosyntheticEnchantment() {
        super(false); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.DURABILITY_ENCHANTABLE),
                Spellbound.config.skotosynthetic.WEIGHT, //enchantment weight
                Spellbound.config.skotosynthetic.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.skotosynthetic.BASE_POWER,Spellbound.config.skotosynthetic.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.skotosynthetic.BASE_POWER+Spellbound.config.skotosynthetic.POWER_RANGE,Spellbound.config.skotosynthetic.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.skotosynthetic.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.skotosynthetic.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.skotosynthetic.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.skotosynthetic.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.skotosynthetic.IS_FOR_SALE;}

    @Override
    public void onInventoryTick(int level, ItemStack stack, Level world, Entity entity, int slot, boolean selected){
        if(!world.isClientSide() && stack.isDamaged()){
            if(selected && entity instanceof Player && ((Player) entity).swinging){
                return;
            }
            int light = world.getMaxLocalRawBrightness(entity.blockPosition());
            if(light > Spellbound.config.skotosynthetic.LIGHT_MAXIMUM){
                return;
            }
            int periodMultiplier = Math.max(1,light+1);
            if(entity.level().getGameTime() % ((long) Spellbound.config.skotosynthetic.REPAIR_PERIOD*periodMultiplier) == 0){
                stack.setDamageValue(stack.getDamageValue()-1);
            }
        }
    }
}
