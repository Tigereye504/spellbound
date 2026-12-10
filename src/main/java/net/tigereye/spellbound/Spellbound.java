package net.tigereye.spellbound;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.server.packs.PackType;
import net.tigereye.spellbound.config.SBConfig;
import net.tigereye.spellbound.util.SBEnchantmentConfig;
import net.tigereye.spellbound.data.Chilled.ChilledManager;
import net.tigereye.spellbound.data.Prospector.ProspectorManager;
import net.tigereye.spellbound.data.SunkenTreasure.SunkenTreasureManager;
import net.tigereye.spellbound.registration.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Spellbound implements ModInitializer{
    
    public static final String MODID = "spellbound";
    public static final boolean DEBUG = false;
    public static final Logger LOGGER = LogManager.getLogger();
    public static SBConfig config;

    @Override
    public void onInitialize() {
        AutoConfig.register(SBConfig.class, GsonConfigSerializer::new);
        config = AutoConfig.getConfigHolder(SBConfig.class).getConfig();
        SBEnchantmentConfig.register(AutoConfig.getConfigHolder(SBConfig.class));

        ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(new ProspectorManager());
        ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(new SunkenTreasureManager());
        ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(new ChilledManager());


        SBItems.register();
        SBComponents.register();
        SBEnchantments.register();
        SBStatusEffects.register();
        SBParticles.register();
        SBTags.register();
        SBNetworking.register();
        SBLootTableListeners.register();
    }
}