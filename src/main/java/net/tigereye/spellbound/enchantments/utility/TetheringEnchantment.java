package net.tigereye.spellbound.enchantments.utility;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.interfaces.SpellboundLivingEntity;
import net.tigereye.spellbound.registration.SBStatusEffects;
import net.tigereye.spellbound.util.SpellboundUtil;

public class TetheringEnchantment extends SBEnchantment {

    public TetheringEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                items.getOrThrow(ItemTags.TRIDENT_ENCHANTABLE),
                Spellbound.config.tethering.WEIGHT, //enchantment weight
                Spellbound.config.tethering.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.tethering.BASE_POWER,Spellbound.config.tethering.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.tethering.BASE_POWER+Spellbound.config.tethering.POWER_RANGE,Spellbound.config.tethering.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.tethering.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.tethering.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.tethering.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.tethering.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.tethering.IS_FOR_SALE;}

    @Override
    public void onThrownTridentEntityHit(int level, ThrownTrident tridentEntity, ItemStack tridentItem, Entity defender){
        if(defender instanceof LivingEntity){
            tetherTarget(level, tridentEntity,(LivingEntity)defender);
        }
        super.onThrownTridentEntityHit(level,tridentEntity,tridentItem,defender);
    }

    @Override
    public void doPostAttack(LivingEntity user, Entity target, int level) {
        //Spellbound.LOGGER.info("Tether Target Hit");
        if(target instanceof LivingEntity
                /*&& EnchantmentHelper.get(((LivingEntity) target).getMainHandStack()).containsKey(SBEnchantments.TETHERING)*/) {
            tetherTarget(level, user, (LivingEntity) target);
        }
    }

    private void tetherTarget(int level, Entity anchor, LivingEntity target){
        target.removeEffect(SBStatusEffects.TETHERED);
        ((SpellboundLivingEntity)target).spellbound$setLastTether(anchor.getUUID());
        target.addEffect(new MobEffectInstance(SBStatusEffects.TETHERED, 20+(20*level), 0));
    }

    //doesn't support bows/crossbows because arrows usually dont survive impact
}
