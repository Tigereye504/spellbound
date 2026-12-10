package net.tigereye.spellbound.util;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;

import java.util.ArrayList;
import java.util.List;

public class SBLootEvents {

    /**
     * Fired once after a top-level loot table finishes generating its loot
     * Returned stacks are appended to the generated loot.
     */
    public static final Event<AddLoot> ADD_LOOT = EventFactory.createArrayBacked(AddLoot.class,
            (listeners) -> (type, context) -> {
                List<ItemStack> loot = new ArrayList<>();
                for (AddLoot listener : listeners) {
                    loot.addAll(listener.addLoot(type, context));
                }
                return loot;
            });

    @FunctionalInterface
    public interface AddLoot {
        List<ItemStack> addLoot(LootContextParamSet type, LootContext context);
    }
}
