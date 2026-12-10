package net.tigereye.spellbound.enchantments.retaliation;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBEnchantments;
import net.tigereye.spellbound.util.SBEnchantmentHelper;
import net.tigereye.spellbound.util.SpellboundUtil;

import java.util.List;
import java.util.Objects;

public class SpikesEnchantment extends SBEnchantment {

    public SpikesEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.ARMOR_ENCHANTABLE),
                items.getOrThrow(ItemTags.CHEST_ARMOR_ENCHANTABLE),
                Spellbound.config.spikes.WEIGHT, //enchantment weight
                Spellbound.config.spikes.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.spikes.BASE_POWER,Spellbound.config.spikes.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.spikes.BASE_POWER+Spellbound.config.spikes.POWER_RANGE,Spellbound.config.spikes.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.spikes.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.ARMOR); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.spikes.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.spikes.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.spikes.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.spikes.IS_FOR_SALE;}
    @Override
    public void onTickOnceWhileEquipped(int level, ItemStack stack, LivingEntity user){
        List<LivingEntity> entities = user.level().getEntitiesOfClass(LivingEntity.class,
                user.getBoundingBox().inflate(.5,.5,.5),Objects::nonNull);
        if(!entities.isEmpty()) {
            float damage = SBEnchantmentHelper.getSpellboundEnchantmentAmountCorrectlyWorn(SBEnchantments.SPIKES, user)
                    * Spellbound.config.spikes.DAMAGE_PER_LEVEL;
            for (LivingEntity target :
                    entities) {
                if (target != user
                        && !(user.hasIndirectPassenger(target) || target.hasIndirectPassenger(user)))
                {
                    target.hurt(user.damageSources().thorns(user), damage);
                }
            }
        }
    }


}
