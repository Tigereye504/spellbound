package net.tigereye.spellbound.registration;

import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.tigereye.spellbound.Spellbound;
import net.tigereye.spellbound.enchantments.SBEnchantment;
import net.tigereye.spellbound.enchantments.damage.*;
import net.tigereye.spellbound.enchantments.efficiency.AccelerationEnchantment;
import net.tigereye.spellbound.enchantments.efficiency.DemolitionEnchantment;
import net.tigereye.spellbound.enchantments.efficiency.RockCollectingEnchantment;
import net.tigereye.spellbound.enchantments.efficiency.WidenedEnchantment;
import net.tigereye.spellbound.enchantments.fortune.ProspectorEnchantment;
import net.tigereye.spellbound.enchantments.fortune.SunkenTreasureEnchantment;
import net.tigereye.spellbound.enchantments.looting.DespoilingEnchantment;
import net.tigereye.spellbound.enchantments.looting.PinataEnchantment;
import net.tigereye.spellbound.enchantments.looting.ScalpingEnchantment;
import net.tigereye.spellbound.enchantments.lure.FisherOfMenEnchantment;
import net.tigereye.spellbound.enchantments.meta.StoriedEnchantment;
import net.tigereye.spellbound.enchantments.protection.*;
import net.tigereye.spellbound.enchantments.repair.*;
import net.tigereye.spellbound.enchantments.retaliation.OutburstEnchantment;
import net.tigereye.spellbound.enchantments.retaliation.PestilenceEnchantment;
import net.tigereye.spellbound.enchantments.retaliation.SpikesEnchantment;
import net.tigereye.spellbound.enchantments.retaliation.VengefulEnchantment;
import net.tigereye.spellbound.enchantments.unbreaking.BufferedEnchantment;
import net.tigereye.spellbound.enchantments.unbreaking.SaturatedEnchantment;
import net.tigereye.spellbound.enchantments.utility.*;
import net.tigereye.spellbound.enchantments.utility.chestplate.AttractiveEnchantment;
import net.tigereye.spellbound.enchantments.utility.chestplate.RepulsiveEnchantment;
import net.tigereye.spellbound.enchantments.utility.chestplate.WarlikeEnchantment;
import net.tigereye.spellbound.enchantments.utility.leggings.HoverEnchantment;
import net.tigereye.spellbound.enchantments.utility.leggings.PhaseLeapEnchantment;
import net.tigereye.spellbound.enchantments.utility.leggings.PhaseStrafeEnchantment;
import net.tigereye.spellbound.enchantments.utility.tool.ChilledEnchantment;
import net.tigereye.spellbound.enchantments.utility.tool.UniversalEnchantment;
import net.tigereye.spellbound.util.SBEnchantmentHelper;

import org.jetbrains.annotations.Nullable;

import java.util.*;

public class SBEnchantments {

    public static final List<SBEnchantment> SBEnchantmentList = new ArrayList<>();
    public static final Map<ResourceKey<Enchantment>, SBEnchantment> BY_KEY = new HashMap<>();
    /** The Spellbound category tags (data/spellbound/tags/enchantment) each enchantment belongs to. */
    public static final Map<SBEnchantment, List<TagKey<Enchantment>>> CATEGORIES = new LinkedHashMap<>();

    public static final SBEnchantment ACCELERATION = new AccelerationEnchantment();
    public static final SBEnchantment AIRLINE = new AirlineEnchantment();
    public static final SBEnchantment ATTRACTIVE = new AttractiveEnchantment();
    public static final SBEnchantment BUFFERED = new BufferedEnchantment();
    public static final SBEnchantment CAVE_IN = new CaveInEnchantment();
    public static final SBEnchantment CHILLED = new ChilledEnchantment();
    public static final SBEnchantment DEATH_WISH = new DeathWishEnchantment();
    public static final SBEnchantment DEMOLITION = new DemolitionEnchantment();
    public static final SBEnchantment DESPOILING = new DespoilingEnchantment();
    public static final SBEnchantment LAST_GASP = new LastGaspEnchantment();
    public static final SBEnchantment DULLNESS = new DullnessEnchantment();
    public static final SBEnchantment GOLDSKIN = new GoldskinEnchantment();
    public static final SBEnchantment FISHER_OF_MEN = new FisherOfMenEnchantment();
    public static final FleshWoundEnchantment FLESH_WOUND = new FleshWoundEnchantment();
    public static final SBEnchantment GRACE = new GraceEnchantment();
    public static final SBEnchantment HEARTY = new HeartyEnchantment();
    public static final SBEnchantment HOVER = new HoverEnchantment();
    public static final SBEnchantment IMPERSONAL = new ImpersonalEnchantment();
    public static final SBEnchantment JOUSTING = new JoustingEnchantment();
    public static final SBEnchantment LAUNCHING = new LaunchingEnchantment();
    public static final SBEnchantment LEGACY = new LegacyEnchantment();
    public static final SBEnchantment METABOLISING = new MetabolisingEnchantment();
    public static final SBEnchantment MOUNTED = new MountedEnchantment();
    public static final SBEnchantment OUTBURST = new OutburstEnchantment();
    public static final SBEnchantment PESTILENCE = new PestilenceEnchantment();
    public static final SBEnchantment PHASE_LEAP = new PhaseLeapEnchantment();
    public static final SBEnchantment PHASE_STRAFE = new PhaseStrafeEnchantment();
    public static final SBEnchantment PHOTOSYNTHETIC = new PhotosyntheticEnchantment();
    public static final SBEnchantment PINATA = new PinataEnchantment();
    public static final SBEnchantment PRIMING = new PrimingEnchantment();
    public static final SBEnchantment PROSPECTOR = new ProspectorEnchantment();
    public static final SBEnchantment RAMPAGE = new RampageEnchantment();
    public static final SBEnchantment RED_ALERT = new RedAlertEnchantment();
    public static final SBEnchantment REPULSIVE = new RepulsiveEnchantment();
    public static final SBEnchantment RESURFACING = new ResurfacingEnchantment();
    public static final RockCollectingEnchantment ROCK_COLLECTING = new RockCollectingEnchantment();
    public static final SBEnchantment SATURATED = new SaturatedEnchantment();
    public static final SBEnchantment SCALPING = new ScalpingEnchantment();
    public static final SBEnchantment SELFISH = new SelfishEnchantment();
    public static final SBEnchantment SKOTOSYNTHETIC = new SkotosyntheticEnchantment();
    public static final SBEnchantment SPIKES = new SpikesEnchantment();
    public static final SBEnchantment STORIED = new StoriedEnchantment();
    public static final SBEnchantment SUNKEN_TREASURE = new SunkenTreasureEnchantment();
    public static final SBEnchantment TETHERING = new TetheringEnchantment();
    public static final TrophyCollectingEnchantment TROPHY_COLLECTING = new TrophyCollectingEnchantment();
    public static final SBEnchantment UNIVERSAL = new UniversalEnchantment();
    public static final SBEnchantment VENGEFUL = new VengefulEnchantment();
    public static final SBEnchantment WARLIKE = new WarlikeEnchantment();
    public static final SBEnchantment WIDENED = new WidenedEnchantment();

    public static void register(){
        register("acceleration", ACCELERATION, SBTags.EFFICIENCY_ENCHANTMENTS);
        register("airline", AIRLINE, SBTags.UTILITY_ENCHANTMENTS);
        register("attractive", ATTRACTIVE, SBTags.UTILITY_ENCHANTMENTS);
        register("buffered", BUFFERED, SBTags.UNBREAKING_ENCHANTMENTS);
        register("cave_in", CAVE_IN, SBTags.UTILITY_ENCHANTMENTS);
        register("chilled", CHILLED, SBTags.UTILITY_ENCHANTMENTS);
        register("death_wish", DEATH_WISH, SBTags.PROTECTION_ENCHANTMENTS);
        register("demolition", DEMOLITION, SBTags.EFFICIENCY_ENCHANTMENTS);
        register("despoiling", DESPOILING, SBTags.LOOTING_ENCHANTMENTS);
        register("dullness", DULLNESS, SBTags.DAMAGE_ENCHANTMENTS);
        register("goldskin", GOLDSKIN, SBTags.PROTECTION_ENCHANTMENTS);
        register("fisher_of_men", FISHER_OF_MEN, SBTags.LURE_ENCHANTMENTS);
        register("flesh_wound", FLESH_WOUND, SBTags.PROTECTION_ENCHANTMENTS);
        register("grace", GRACE, SBTags.PROTECTION_ENCHANTMENTS);
        register("hearty", HEARTY, SBTags.PROTECTION_ENCHANTMENTS);
        register("hover", HOVER, SBTags.UTILITY_ENCHANTMENTS);
        register("impersonal", IMPERSONAL, SBTags.UTILITY_ENCHANTMENTS);
        register("jousting", JOUSTING, SBTags.DAMAGE_ENCHANTMENTS);
        register("last_gasp", LAST_GASP, SBTags.PROTECTION_ENCHANTMENTS);
        register("launching", LAUNCHING, SBTags.UTILITY_ENCHANTMENTS);
        register("legacy", LEGACY, SBTags.REPAIR_ENCHANTMENTS);
        register("metabolising", METABOLISING, SBTags.REPAIR_ENCHANTMENTS);
        register("mounted", MOUNTED, SBTags.DAMAGE_ENCHANTMENTS);
        register("outburst", OUTBURST, SBTags.RETALIATION_ENCHANTMENTS);
        register("pestilence", PESTILENCE, SBTags.RETALIATION_ENCHANTMENTS);
        register("phase_leap", PHASE_LEAP, SBTags.UTILITY_ENCHANTMENTS);
        register("phase_strafe", PHASE_STRAFE, SBTags.UTILITY_ENCHANTMENTS);
        register("photosynthetic", PHOTOSYNTHETIC, SBTags.REPAIR_ENCHANTMENTS);
        register("pinata", PINATA, SBTags.LOOTING_ENCHANTMENTS);
        register("priming", PRIMING, SBTags.DAMAGE_ENCHANTMENTS);
        register("prospector", PROSPECTOR, SBTags.FORTUNE_ENCHANTMENTS);
        register("rampage", RAMPAGE, SBTags.DAMAGE_ENCHANTMENTS);
        register("red_alert", RED_ALERT, SBTags.PROTECTION_ENCHANTMENTS);
        register("repulsive", REPULSIVE, SBTags.UTILITY_ENCHANTMENTS);
        register("resurfacing", RESURFACING, SBTags.REPAIR_ENCHANTMENTS);
        register("rock_collecting", ROCK_COLLECTING, SBTags.EFFICIENCY_ENCHANTMENTS);
        register("saturated", SATURATED, SBTags.UNBREAKING_ENCHANTMENTS);
        register("scalping", SCALPING, SBTags.LOOTING_ENCHANTMENTS);
        register("selfish", SELFISH, SBTags.REPAIR_ENCHANTMENTS, SBTags.UNBREAKING_ENCHANTMENTS);
        register("skotosynthetic", SKOTOSYNTHETIC, SBTags.REPAIR_ENCHANTMENTS);
        register("spikes", SPIKES, SBTags.RETALIATION_ENCHANTMENTS);
        register("storied", STORIED, SBTags.META_ENCHANTMENTS);
        register("sunken_treasure", SUNKEN_TREASURE, SBTags.FORTUNE_ENCHANTMENTS);
        register("tethering", TETHERING, SBTags.UTILITY_ENCHANTMENTS);
        register("trophy_collecting", TROPHY_COLLECTING, SBTags.DAMAGE_ENCHANTMENTS);
        register("universal", UNIVERSAL, SBTags.UTILITY_ENCHANTMENTS);
        register("vengeful", VENGEFUL, SBTags.RETALIATION_ENCHANTMENTS);
        register("warlike", WARLIKE, SBTags.UTILITY_ENCHANTMENTS);
        register("widened", WIDENED, SBTags.EFFICIENCY_ENCHANTMENTS);

        EntitySleepEvents.START_SLEEPING.register(((entity, sleepingPos) -> SBEnchantmentHelper.onStartSleeping(entity)));
    }

    @SafeVarargs
    public static void register(String name, SBEnchantment enchantment, TagKey<Enchantment>... categories){
        ResourceKey<Enchantment> key = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Spellbound.MODID, name));
        enchantment.setKey(key);
        BY_KEY.put(key, enchantment);
        CATEGORIES.put(enchantment, List.of(categories));
        SBEnchantmentList.add(enchantment);
    }

    /** @return the Spellbound behaviour for this enchantment, or null if it isn't one of ours. */
    public static @Nullable SBEnchantment get(Holder<Enchantment> enchantment){
        return enchantment.unwrapKey().map(BY_KEY::get).orElse(null);
    }

    /**
     * The exclusive set (incompatible enchantments) written into the enchantment's JSON.
     * Enchantments in a single category share that category's set; others get their own.
     */
    public static TagKey<Enchantment> getExclusiveSet(SBEnchantment enchantment){
        List<TagKey<Enchantment>> categories = CATEGORIES.get(enchantment);
        if(categories.size() == 1 && enchantment != FISHER_OF_MEN){
            return SBTags.exclusiveSet(categories.get(0).location().getPath());
        }
        return SBTags.exclusiveSet(enchantment.getKey().location().getPath());
    }
}
