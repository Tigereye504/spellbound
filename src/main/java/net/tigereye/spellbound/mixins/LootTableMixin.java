package net.tigereye.spellbound.mixins;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.tigereye.spellbound.util.SBLootEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.function.Consumer;

@Mixin(LootTable.class)
public abstract class LootTableMixin {

    @Shadow public abstract LootContextParamSet getParamSet();

    @Inject(at = @At("TAIL"), method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootContext;Ljava/util/function/Consumer;)V")
    public void spellboundAddLootMixin(LootContext context, Consumer<ItemStack> output, CallbackInfo ci) {
        List<ItemStack> extraLoot = SBLootEvents.ADD_LOOT.invoker().addLoot(getParamSet(), context);
        if (!extraLoot.isEmpty()) {
            Consumer<ItemStack> splitter = LootTable.createStackSplitter(context.getLevel(), output);
            for (ItemStack stack : extraLoot) {
                splitter.accept(stack);
            }
        }
    }
}
