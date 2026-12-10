package net.tigereye.spellbound.blocks.entity;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.data.SunkenTreasure.SunkenTreasureManager;
import net.tigereye.spellbound.registration.SBComponents;
import net.tigereye.spellbound.registration.SBItems;
import org.jetbrains.annotations.Nullable;

public class CrateBlockEntity extends BlockEntity {
    public static final String LOOT_DIMENSION_KEY = Spellbound.MODID+":crate_dimension";
    public static final String LOOT_QUALITY_KEY = Spellbound.MODID+":crate_quality";
    ResourceLocation dimension;
    int quality;

    public CrateBlockEntity(ResourceLocation dimension, int quality, BlockPos blockPos, BlockState blockState) {
        super(SBItems.CRATE_BLOCK_ENTITY, blockPos, blockState);
        this.dimension = dimension;
        this.quality = quality;
    }

    public CrateBlockEntity(BlockPos blockPos, BlockState blockState) {
        this(null, 0, blockPos, blockState);
    }

    public void spawnLoot(Level world, BlockPos pos, @Nullable Player player) {
        if (this.level != null && this.level.getServer() != null) {
            LootParams.Builder builder = new LootParams.Builder((ServerLevel)this.level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(this.worldPosition));
            if(player != null){
                builder.withLuck(player.getLuck()).withParameter(LootContextParams.THIS_ENTITY, player);
            }
            ResourceKey<LootTable> lootTableId = SunkenTreasureManager.getWeightedRandomLootTableId(quality,dimension,this.level.getRandom());
            LootTable lootTable = this.level.getServer().reloadableRegistries().getLootTable(lootTableId);
            if (player instanceof ServerPlayer) {
                CriteriaTriggers.GENERATE_LOOT.trigger((ServerPlayer)player, lootTableId);
            }
            lootTable.getRandomItems(builder.create(LootContextParamSets.CHEST), 0,
                    (itemStack) -> Containers.dropItemStack(world, pos.getX(), pos.getY(), pos.getZ(), itemStack));
        }
    }

    public void setQuality(int quality){
        this.quality = quality;
    }
    public void setDimension(ResourceLocation dimension){
        this.dimension = dimension;
    }

    @Override
    protected void applyImplicitComponents(BlockEntity.DataComponentInput componentInput) {
        super.applyImplicitComponents(componentInput);
        Integer crateQuality = componentInput.get(SBComponents.CRATE_QUALITY);
        if (crateQuality != null) {
            this.quality = crateQuality;
        }
        String crateDimension = componentInput.get(SBComponents.CRATE_DIMENSION);
        if (crateDimension != null) {
            this.dimension = ResourceLocation.tryParse(crateDimension);
        }
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder builder) {
        super.collectImplicitComponents(builder);
        builder.set(SBComponents.CRATE_QUALITY, quality);
        if (dimension != null) {
            builder.set(SBComponents.CRATE_DIMENSION, dimension.toString());
        }
    }

    @Override
    public void removeComponentsFromTag(CompoundTag compoundTag) {
        super.removeComponentsFromTag(compoundTag);
        compoundTag.remove(LOOT_QUALITY_KEY);
        compoundTag.remove(LOOT_DIMENSION_KEY);
    }

    @Override
    public void loadAdditional(CompoundTag compoundTag, HolderLookup.Provider provider) {
        super.loadAdditional(compoundTag,provider);
        if (compoundTag.contains(LOOT_DIMENSION_KEY, Tag.TAG_STRING)) {
            this.dimension = ResourceLocation.parse(compoundTag.getString(LOOT_DIMENSION_KEY));
        }
        if (compoundTag.contains(LOOT_QUALITY_KEY, Tag.TAG_INT)) {
            this.quality = compoundTag.getInt(LOOT_QUALITY_KEY);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag, HolderLookup.Provider provider) {
        super.saveAdditional(compoundTag,provider);
        if(dimension != null) {
            compoundTag.putString(LOOT_DIMENSION_KEY, dimension.toString());
        }
        compoundTag.putInt(LOOT_QUALITY_KEY,quality);
    }
}
