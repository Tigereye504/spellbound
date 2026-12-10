package net.tigereye.spellbound.enchantments.utility.tool;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.data.Chilled.ChilledManager;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.util.SpellboundUtil;


public class ChilledEnchantment extends SBEnchantment{
    public ChilledEnchantment() {
        super(true); //can work outside of prefered slot
    }

    @Override
    public Enchantment.EnchantmentDefinition getDefinition(HolderGetter<Item> items) {
        return Enchantment.definition(
                items.getOrThrow(ItemTags.MINING_ENCHANTABLE),
                Spellbound.config.chilled.WEIGHT, //enchantment weight
                Spellbound.config.chilled.HARD_CAP, //level cap
                Enchantment.dynamicCost(Spellbound.config.chilled.BASE_POWER,Spellbound.config.chilled.POWER_PER_RANK), //minimum enchanting power to roll
                Enchantment.dynamicCost(Spellbound.config.chilled.BASE_POWER+Spellbound.config.chilled.POWER_RANGE,Spellbound.config.chilled.POWER_PER_RANK), //maximum enchanting power to roll
                Spellbound.config.chilled.ANVIL_COST, //level cost at anvil
                EquipmentSlotGroup.MAINHAND); //prefered slots
    }
    @Override
    public boolean isEnabled() {return Spellbound.config.chilled.ENABLED;}
    @Override
    public int getSoftLevelCap(){return Spellbound.config.chilled.SOFT_CAP;}
    @Override
    public boolean isTreasure() {return Spellbound.config.chilled.IS_TREASURE;}
    @Override
    public boolean isTradeable(){return Spellbound.config.chilled.IS_FOR_SALE;}

    @Override
    public void onBreakBlock(int level, ItemStack stack, Level world, BlockPos pos, BlockState state, Player player) {
        if (world.isClientSide()) {
            return;
        }
        chillBlock(world, pos.above());
        chillBlock(world, pos.below());
        chillBlock(world, pos.east());
        chillBlock(world, pos.west());
        chillBlock(world, pos.north());
        chillBlock(world, pos.south());
    }

    public void chillBlock(Level world, BlockPos pos){
        BlockState block = world.getBlockState(pos);
        ResourceLocation resultID = ChilledManager.getResult(block);
        if(resultID != null) {
            Block result = BuiltInRegistries.BLOCK.get(resultID);
            if(result != null){
                world.setBlockAndUpdate(pos,result.defaultBlockState());
            }
        }
    }
}
