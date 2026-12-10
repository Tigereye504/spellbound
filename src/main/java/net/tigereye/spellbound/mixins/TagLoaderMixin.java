package net.tigereye.spellbound.mixins;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagLoader;
import net.tigereye.spellbound.util.SBEnchantmentConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Map;

/** Adds Spellbound's enchantments to the vanilla acquisition tags according to the config. */
@Mixin(TagLoader.class)
public class TagLoaderMixin {
    @Shadow @Final private String directory;

    @Inject(method = "load", at = @At("RETURN"))
    private void spellbound$addConfiguredEnchantmentTags(ResourceManager resourceManager, CallbackInfoReturnable<Map<ResourceLocation, List<TagLoader.EntryWithSource>>> cir) {
        if (directory.equals(Registries.tagsDirPath(Registries.ENCHANTMENT))) {
            SBEnchantmentConfig.addAcquisitionTags(cir.getReturnValue());
        }
    }
}
