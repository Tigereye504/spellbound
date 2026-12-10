package net.tigereye.spellbound.enchantments.utility;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.interfaces.SpellboundPlayerEntity;
import net.tigereye.spellbound.registration.SBTags;
import net.tigereye.spellbound.util.SpellboundUtil;

public class ImpersonalEnchantment extends SBEnchantment{

    public ImpersonalEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(SBTags.ALL_WEAPONS_ENCHANTABLE),
                Spellbound.config.impersonal.WEIGHT, //enchantment weight
                Spellbound.config.impersonal.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.impersonal.BASE_POWER,Spellbound.config.impersonal.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.impersonal.BASE_POWER+Spellbound.config.impersonal.POWER_RANGE,Spellbound.config.impersonal.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.impersonal.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.impersonal.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.impersonal.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.impersonal.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.impersonal.IS_FOR_SALE;}

    @Override
    public void doPostAttack(LivingEntity user, Entity target, int level) {
        if(user instanceof SpellboundPlayerEntity &&
                !(((SpellboundPlayerEntity)user).spellbound$isMakingFullChargeAttack())){
            return;
        }
        if(user.isPassenger()){
            user.stopRiding();
        }
        Direction shift = target.getDirection().getOpposite();
        double distanceBehind = 3+target.getBoundingBox().getZsize();
        BlockPos newPos = BlockPos.containing((target.getX() + (shift.getStepX()*distanceBehind)),
                (target.getY() + (shift.getStepY()*distanceBehind)),
                (target.getZ() + (shift.getStepZ()*distanceBehind)));
        BlockState newPosBlock = user.level().getBlockState(newPos);
        if(!newPosBlock.canOcclude()) {
            user.teleportTo(newPos.getX(),newPos.getY(),newPos.getZ());
            user.setYRot(target.getDirection().toYRot());
        }
        else{
            newPos = newPos.offset(0,1,0);
            newPosBlock = user.level().getBlockState(newPos);
            if(!newPosBlock.canOcclude()) {
                user.teleportTo(newPos.getX(),newPos.getY(),newPos.getZ());
                user.setYRot(target.getDirection().toYRot());
            }
        }
        //TODO: insert warp sound effect here
    }
}
