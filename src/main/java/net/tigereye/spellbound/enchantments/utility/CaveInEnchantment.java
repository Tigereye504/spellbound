package net.tigereye.spellbound.enchantments.utility;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.registration.SBTags;
import net.tigereye.spellbound.util.SpellboundUtil;

import java.util.ArrayList;
import java.util.List;

public class CaveInEnchantment extends SBEnchantment{

    public CaveInEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(SBTags.RANGED_WEAPONS_ENCHANTABLE),
                Spellbound.config.caveIn.WEIGHT, //enchantment weight
                Spellbound.config.caveIn.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.caveIn.BASE_POWER,Spellbound.config.caveIn.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.caveIn.BASE_POWER+Spellbound.config.caveIn.POWER_RANGE,Spellbound.config.caveIn.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.caveIn.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.caveIn.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.caveIn.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.caveIn.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.caveIn.IS_FOR_SALE;}

    @Override
    public void onProjectileBlockHit(int level, ItemStack itemStack, Projectile projectileEntity, BlockHitResult blockHitResult) {
        caveIn(level,projectileEntity.level(),blockHitResult.getBlockPos());
    }

    private void caveIn(int level, Level world, BlockPos center){
        BlockPos lowerCorner = center.offset(1-level,1-level,1-level);
        List<BlockState> fallingBlocks = new ArrayList<>();
        int size = (level*2)-1;
        BlockPos target;
        BlockState targetBlock;
        BlockState blockBelowTarget;
        for(int y = 0; y < size; y++){
            if(lowerCorner.getY()+y >= world.getMinBuildHeight() && lowerCorner.getY()+y <= world.getMaxBuildHeight()){
                for(int x = 0; x < size; x++){
                    for(int z = 0; z < size; z++){
                        target = lowerCorner.offset(x,y,z);
                        targetBlock = world.getBlockState(target);
                        blockBelowTarget = world.getBlockState(target.below());
                        if(!targetBlock.isAir() &&
                                (targetBlock.getBlock().getExplosionResistance() <= Spellbound.config.caveIn.MAX_BLAST_RES || Spellbound.config.UNLIMITED_CAVE_IN)
                                && world.getBlockEntity(target) == null
                                && (fallingBlocks.contains(blockBelowTarget) || FallingBlock.isFree(blockBelowTarget))){
                            FallingBlockEntity.fall(world,target,targetBlock);
                            fallingBlocks.add(targetBlock);
                        }
                    }
                }
            }
        }
    }
}
