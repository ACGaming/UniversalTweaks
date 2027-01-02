package mod.acgaming.universaltweaks.config;

import java.util.HashMap;
import java.util.Map;

import mod.acgaming.universaltweaks.tweaks.entities.villagerharvest.UTVillagerHarvestUtils;

import mod.acgaming.universaltweaks.tweaks.items.usefulhoes.UTUsefulHoes;

import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.cleanroommc.configanytime.ConfigAnytime;
import mod.acgaming.universaltweaks.UniversalTweaks;
import mod.acgaming.universaltweaks.core.UTLoadingPlugin;
import mod.acgaming.universaltweaks.tweaks.blocks.anvil.UTRepairableAnvil;
import mod.acgaming.universaltweaks.tweaks.blocks.breakablebedrock.UTBreakableBedrock;
import mod.acgaming.universaltweaks.tweaks.blocks.endcrystal.UTEndCrystalPlacement;
import mod.acgaming.universaltweaks.tweaks.blocks.piston.UTPistonBlockBlacklist;
import mod.acgaming.universaltweaks.tweaks.entities.trading.UTVillagerProfessionRestriction;
import mod.acgaming.universaltweaks.tweaks.items.parry.UTParry;
import mod.acgaming.universaltweaks.tweaks.items.rarity.UTCustomRarity;
import mod.acgaming.universaltweaks.tweaks.items.useduration.UTCustomUseDuration;
import mod.acgaming.universaltweaks.tweaks.misc.advancements.screenshot.UTAdvancementScreenshot;
import mod.acgaming.universaltweaks.tweaks.misc.armorcurve.UTArmorCurve;
import mod.acgaming.universaltweaks.tweaks.misc.commands.time.UTTimeCommandMaps;
import mod.acgaming.universaltweaks.tweaks.misc.incurablepotions.UTIncurablePotions;
import mod.acgaming.universaltweaks.tweaks.misc.loadsound.UTLoadSound;
import mod.acgaming.universaltweaks.tweaks.misc.music.UTMusicType;
import mod.acgaming.universaltweaks.tweaks.misc.swingthroughgrass.UTSwingThroughGrassLists;
import mod.acgaming.universaltweaks.tweaks.misc.timeouts.UTTimeoutManager;
import mod.acgaming.universaltweaks.tweaks.performance.autosave.UTAutoSaveOFCompat;
import mod.acgaming.universaltweaks.tweaks.performance.entityradiuscheck.UTEntityRadiusCheck;
import mod.acgaming.universaltweaks.tweaks.world.chunks.gen.UTChunkGenLimit;
import mod.acgaming.universaltweaks.tweaks.world.flatbedrock.UTFlatBedrockList;
import mod.acgaming.universaltweaks.tweaks.world.voidfog.UTVoidFog;

@Config(modid = UniversalTweaks.MODID, name = UniversalTweaks.NAME + " - Tweaks")
public class UTConfigTweaks
{
    @Config.LangKey("cfg.universaltweaks.config.blocks")
    @Config.Name("Blocks")
    public static final BlocksCategory BLOCKS = new BlocksCategory();

    @Config.LangKey("cfg.universaltweaks.config.entities")
    @Config.Name("Entities")
    public static final EntitiesCategory ENTITIES = new EntitiesCategory();

    @Config.LangKey("cfg.universaltweaks.config.items")
    @Config.Name("Items")
    public static final ItemsCategory ITEMS = new ItemsCategory();

    @Config.LangKey("cfg.universaltweaks.config.misc")
    @Config.Name("Misc")
    public static final MiscCategory MISC = new MiscCategory();

    @Config.LangKey("cfg.universaltweaks.config.performance")
    @Config.Name("Performance")
    public static final PerformanceCategory PERFORMANCE = new PerformanceCategory();

    @Config.LangKey("cfg.universaltweaks.config.world")
    @Config.Name("World")
    public static final WorldCategory WORLD = new WorldCategory();

    public enum EnumLists
    {
        WHITELIST,
        BLACKLIST
    }

    public enum EnumDifficulty
    {
        PEACEFUL,
        EASY,
        NORMAL,
        HARD
    }

    public enum TrampleOptions
    {
        DEFAULT,
        NEVER,
        ONLY_PLAYER,
        NOT_PLAYER,
        FEATHER_FALLING
    }

    public enum EnumMobDespawning
    {
        DEFAULT,
        DESPAWN,
        DESPAWN_DROP
    }

    public enum EnumBeacon
    {
        MODIFIER(false, true),
        ENFORCED(true, false),
        ENFORCED_MODIFIER(true, true);

        public final boolean isEnforce;
        public final boolean isModifier;

        EnumBeacon(boolean isEnforce, boolean isModifier)
        {
            this.isEnforce = isEnforce;
            this.isModifier = isModifier;
        }
    }

    public enum BobbingMode
    {
        DEFAULT,
        HAND_ONLY,
        CAMERA_ONLY
    }

    public enum BedSetSpawnMode
    {
        DEFAULT,
        DISABLED,
        ANYTIME
    }

    public static class BlocksCategory
    {
        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.anvil")
        @Config.Name("Anvil")
        public final AnvilCategory ANVIL = new AnvilCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.betterplacement")
        @Config.Name("Better Placement")
        public final BetterPlacementCategory BETTER_PLACEMENT = new BetterPlacementCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.blockdispenser")
        @Config.Name("Block Dispenser")
        public final BlockDispenserCategory BLOCK_DISPENSER = new BlockDispenserCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.breakablebedrock")
        @Config.Name("Breakable Bedrock")
        public final BreakableBedrockCategory BREAKABLE_BEDROCK = new BreakableBedrockCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.endcrystalplacement")
        @Config.Name("End Crystal Placement")
        public final EndCrystalPlacementCategory END_CRYSTAL_PLACEMENT = new EndCrystalPlacementCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.finitewater")
        @Config.Name("Finite Water")
        public final FiniteWaterCategory FINITE_WATER = new FiniteWaterCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.overhaulbeacon")
        @Config.Name("Overhaul Beacon")
        public final OverhaulBeaconCategory OVERHAUL_BEACON = new OverhaulBeaconCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.piston")
        @Config.Name("Piston")
        public final PistonCategory PISTON = new PistonCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.sapling")
        @Config.Name("Sapling Behavior")
        public final SaplingBehaviorCategory SAPLING_BEHAVIOR = new SaplingBehaviorCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.blocks.fastladderclimbing")
        @Config.Name("Fast Ladder Climbing")
        public final FastLadderClimbingCategory FAST_LADDER_CLIMBING = new FastLadderClimbingCategory();

        @Config.RequiresMcRestart
        @Config.Name("Better Rail Placement")
        @Config.Comment("Implements an improved system that makes rails face the player when placed")
        public boolean utBetterRailPlacementToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Bed Obstruction Replacement")
        @Config.Comment("Replaces bed obstruction checks with an improved version")
        public boolean utBedObstructionToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Better Harvest")
        @Config.Comment("Prevents breaking lower parts of sugar cane and cacti as well as unripe crops, unless sneaking")
        public boolean utBetterHarvestToggle = false;

        @Config.Name("Farmland Trample")
        @Config.Comment
            ({
                "Controls when and if farmland can be trampled into dirt",
                "Default: Farmland is trampled normally (vanilla default)",
                "Never: Farmland can never be trampled",
                "Only Player: Prevents farmland from being trampled by a non-EntityPlayer",
                "Not Player: Prevents farmland from being trampled by an EntityPlayer",
                "Feather Falling: Prevents farmland from being trampled if the entity has the Feather Falling enchantment on equipped boots",
            })
        public TrampleOptions utFarmlandTrample = TrampleOptions.DEFAULT;

        @Config.RequiresMcRestart
        @Config.Name("Block Hit Delay")
        @Config.Comment("Sets the delay in ticks between breaking blocks")
        public int utBlockHitDelay = 5;

        @Config.RequiresMcRestart
        @Config.Name("Fast Fly Block Breaking")
        @Config.Comment("Allows breaking blocks with normal speed while flying")
        public boolean utFastFlyBlockBreakingToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Cactus Size")
        @Config.Comment("Determines how tall cacti can grow")
        public int utCactusSize = 3;

        @Config.RequiresMcRestart
        @Config.Name("Explosion Block Drop Chance")
        @Config.Comment
            ({
                "Determines the numerator of the block drop formula on explosions",
                "Formula: chance ÷ explosionSize"
            })
        public double utExplosionDropChance = 1.0D;

        @Config.RequiresMcRestart
        @Config.Name("Falling Block Lifespan")
        @Config.Comment("Determines how long falling blocks remain in ticks until they are dropped under normal circumstances")
        public int utFallingBlockLifespan = 600;

        @Config.RequiresMcRestart
        @Config.Name("Improve Barrier Particle Display")
        @Config.Comment("Causes Barrier Particles to always be displayed to players in Creative mode")
        public boolean utBarrierParticleDisplay = false;

        @Config.RequiresMcRestart
        @Config.Name("Prevent Observer Activating on Placement")
        @Config.Comment("Controls if the observer activates itself on the first tick when it is placed")
        public boolean utPreventObserverActivatesOnPlacement = false;

        @Config.RequiresMcRestart
        @Config.Name("Render End Portal Bottom")
        @Config.Comment
            ({
                "Controls if the End Portal renders its texture on the bottom face",
                "Incompatible with End Portal Parallax tweak"
            })
        public boolean utRenderEndPortalBottom = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Leaf Decay")
        @Config.Comment("Makes leaves decay faster when trees are chopped")
        public boolean utLeafDecayToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fence/Wall Jump")
        @Config.Comment("Allows the player to jump over fences and walls")
        public boolean utFenceWallJumpToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("No Enchantment Table Obstruction")
        @Config.Comment("Allows blocks between enchantment tables and bookshelves")
        public boolean utEnchantmentTableObstructionToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Dirt to Path")
        @Config.Comment
            ({
                "Allows converting dirt blocks to grass path by clicking them with a shovel. Grass paths can",
                "be reverted to dirt with shift right-click."
            })
        public boolean utDirtToPath = true;

        @Config.RequiresMcRestart
        @Config.Name("Lenient Paths")
        @Config.Comment("Allows the creation of grass paths everywhere (beneath fence gates, trapdoors, ...)")
        public boolean utLenientPathsToggle = true;

        @Config.Name("Unsupported Pumpkin Placing")
        @Config.Comment("Allows placing Pumpkins and Jack'O'Lanterns without a supporting block")
        public boolean utUnsupportedPumpkinPlacing = false;

        @Config.Name("Unsupported Fence Gate Placing")
        @Config.Comment("Allows placing Fence Gates without a supporting block")
        public boolean utUnsupportedFenceGatePlacing = false;

        @Config.RequiresMcRestart
        @Config.Name("Projectiles Bounce Off Slime Blocks")
        @Config.Comment("Lets projectiles like arrows bounce off slime blocks")
        public boolean utSlimeBlockProjectiles = false;

        @Config.RequiresMcRestart
        @Config.Name("Sugar Cane Size")
        @Config.Comment("Determines how tall sugar cane can grow")
        public int utSugarCaneSize = 3;

        @Config.RequiresMcRestart
        @Config.Name("Unlimited Block Model Rotations")
        @Config.Comment("Removes the artificial -45/-22.5/0/22.5/45 degree restriction for block models")
        public boolean utUnlimitedBlockModelRotations = true;

        @Config.RequiresMcRestart
        @Config.Name("Vine Size")
        @Config.Comment
            ({
                "Determines how long vines can grow",
                "0 = Infinite (vanilla default)"
            })
        public int utVineSize = 0;

        public static class AnvilCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("Anvil XP Level Cap")
            @Config.Comment("Sets the experience level cap for anvil recipes")
            public int utAnvilXPLevelCap = 40;

            @Config.Name("Hoe Anvil Repairing")
            @Config.Comment({
                "Allows Hoes to be repaired by Anvils",
                "Mojang really hated hoes didn't they?"
            })
            public boolean utHoeAnvilRepairing = true;

            @Config.Name("Repairable Anvil Toggle")
            @Config.Comment("Allows repairing damaged anvils by right-clicking them with a repair item")
            public boolean utRepairableAnvilToggle = false;

            @Config.Name("Repairable Anvil Items")
            @Config.Comment
                ({
                    "List of items which can be used to repair damaged anvils and their amount",
                    "Syntax: modid:block, amount",
                    "Syntax: oredict, amount"
                })
            public Map<String, Integer> utDamagedAnvilRepairItems = new HashMap<>();

            public AnvilCategory()
            {
                utDamagedAnvilRepairItems.put("minecraft:iron_ingot", 9);
                utDamagedAnvilRepairItems.put("blockIron", 1);
            }
        }

        public static class BetterPlacementCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Better Placement Toggle")
            @Config.Comment("Removes the delay between placing blocks")
            public boolean utBetterPlacementToggle = false;

            @Config.Name("[2] Force New Location")
            @Config.Comment("If the cursor must be moved to a new location before placing another block")
            public boolean utBetterPlacementNewLoc = true;

            @Config.Name("[3] Creative Mode Only")
            @Config.Comment("Only affects block placement in creative mode")
            public boolean utBetterPlacementCreative = false;
        }

        public static class BlockDispenserCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Block Dispenser Toggle")
            @Config.Comment("Allows dispensers to place blocks")
            public boolean utBlockDispenserToggle = true;

            @Config.Name("[2] Block List")
            @Config.Comment
                ({
                    "List of blocks concerning dispensing",
                    "Behavior depends on the list mode",
                    "Syntax: modid:block"
                })
            public String[] utBlockDispenserBlockList = new String[]
                {
                    "minecraft:water",
                    "minecraft:flowing_water",
                    "minecraft:lava",
                    "minecraft:flowing_lava",
                    "minecraft:fire",
                    "minecraft:web",
                    "botania:specialflower",
                    "thermalexpansion:strongbox"
                };

            @Config.Name("[3] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Blocks which can't be placed, others can",
                    "Whitelist Mode: Blocks which can be placed, others can't"
                })
            public EnumLists utBlockDispenserBlockListMode = EnumLists.BLACKLIST;
        }

        public static class BreakableBedrockCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Breakable Bedrock Toggle")
            @Config.Comment("Allows customizable mining of bedrock")
            public boolean utBreakableBedrockToggle = false;

            @Config.Name("[2] Tool List")
            @Config.Comment
                ({
                    "List of tools concerning mining bedrock",
                    "Behavior depends on the list mode",
                    "Syntax: modid:tool"
                })
            public String[] utBreakableBedrockToolList = new String[] {};

            @Config.Name("[3] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Tools which can't mine bedrock, others can",
                    "Whitelist Mode: Tools which can mine bedrock, others can't"
                })
            public EnumLists utBreakableBedrockToolListMode = EnumLists.BLACKLIST;
        }

        public static class EndCrystalPlacementCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] End Crystal Placement Toggle")
            @Config.Comment("Allows placing end crystals on more blocks than obsidian or bedrock below")
            public boolean utEndCrystalPlacementToggle = false;

            @Config.Name("[2] Block List")
            @Config.Comment
                ({
                    "List of blocks concerning placement of end crystals",
                    "Behavior depends on the list mode",
                    "Syntax: modid:block"
                })
            public String[] utEndCrystalPlacementBlockList = new String[] {};

            @Config.Name("[3] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Blocks that don't allow placing of end crystals, others do",
                    "Whitelist Mode: Blocks that allow placing of end crystals, others don't"
                })
            public EnumLists utEndCrystalPlacementListMode = EnumLists.BLACKLIST;
        }

        public static class FiniteWaterCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Finite Water Toggle")
            @Config.Comment("Prevents creation of infinite water sources")
            public boolean utFiniteWaterToggle = false;

            @Config.Name("[2] Allow Water Biomes")
            @Config.Comment("Allows creation of infinite water sources in ocean and river biomes")
            public boolean utFiniteWaterWaterBiomes = true;

            @Config.Name("[3] Minimum Altitude")
            @Config.Comment("Inclusive minimum altitude at which water is infinite")
            public int utFiniteWaterInfMin = 0;

            @Config.Name("[4] Maximum Altitude")
            @Config.Comment("Inclusive maximum altitude at which water is infinite")
            public int utFiniteWaterInfMax = 63;
        }

        public static class OverhaulBeaconCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Overhaul Beacon Toggle")
            @Config.Comment("Overhaul beacon construction and range")
            public boolean utOverhaulBeaconToggle = false;

            @Config.Name("[2] Mode")
            @Config.Comment
                ({
                    "Modifier: Use per block modifier for range calculation, replacing vanilla implementation",
                    "Enforced: Enforce usage of only 1 beacon base type per level",
                })
            public EnumBeacon utOverhaulBeaconMode = EnumBeacon.ENFORCED;

            @Config.Name("[3] Global Modifier")
            @Config.Comment("Global range for block, change it by modify beacon range config")
            public double utOverhaulBeaconGlobalModifier = 1D;

            @Config.Name("[4] Level Scaling")
            @Config.Comment
                ({
                    "Scaling beacon range per level (1 -> 4)",
                    "Don't try add more value to this scale as this only use first 4 values"
                })
            public double[] utOverhaulBeaconLevelScale = {1D, 0.8D, 0.6D, 0.4D};

            @Config.Name("[5] Per Block Modifier")
            @Config.Comment
                ({
                    "Block modifier for range calculate, only apply for beacon base block",
                    "Add new one required restart, modify doesn't required so",
                })
            public Map<String, Double> utOverhaulBeaconBlocksModifier = new HashMap<>();

            public OverhaulBeaconCategory()
            {
                utOverhaulBeaconBlocksModifier.put("modid:example", 1D);
            }
        }

        public static class PistonCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Piston Block Blacklist Toggle")
            @Config.Comment("Integrates a blacklist of blocks which are not allowed to be pushed by pistons")
            public boolean utPistonBlockBlacklistToggle = false;

            @Config.Name("[2] Piston Block Blacklist")
            @Config.Comment
                ({
                    "Blacklist of blocks which are not allowed to be pushed by pistons",
                    "Syntax: modid:block"
                })
            public String[] utPistonBlockBlacklist = new String[] {};
        }

        public static class SaplingBehaviorCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Sapling Behavior Toggle")
            @Config.Comment("Allows customization of sapling behavior while utilizing an optimized method")
            public boolean utSaplingBehaviorToggle = true;

            @Config.Name("[2] Minimum Light Level")
            @Config.Comment("Inclusive minimum light level at which saplings grow into trees")
            public int utSaplingLightLevel = 9;

            @Config.Name("[3] Growth Chance")
            @Config.Comment
                ({
                    "Chance per update tick at which saplings grow into trees",
                    "Note: General growth rate is still affected by the random tick speed"
                })
            @Config.RangeDouble(min = 0.0D, max = 1.0D)
            public double utSaplingGrowthChance = 0.125D;

            @Config.Name("[4] Bonemeal Growth Chance")
            @Config.Comment("Chance per bonemeal application at which saplings grow into trees")
            @Config.RangeDouble(min = 0.0D, max = 1.0D)
            public double utSaplingBonemealGrowthChance = 0.45D;
        }

        public static class FastLadderClimbingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Fast Ladder Climbing Toggle")
            @Config.Comment("Allows customization of up and down speeds when climbing ladders")
            public boolean utFastLadderClimbingToggle = false;

            @Config.Name("[2] Enable Fast Ascent")
            @Config.Comment("Enables the custom speed increment when going up a ladder")
            public boolean utEnableFastAscent = true;

            @Config.Name("[3] Ascent Speed Modifier")
            @Config.Comment("Increments the speed of going up a ladder")
            @Config.RangeDouble(min = 0.0D, max = 1.0D)
            public double utAscentSpeedModifier = 0.3D;

            @Config.Name("[4] Enable Fast Descent")
            @Config.Comment("Enables the custom speed increment when going down a ladder")
            public boolean utEnableFastDescent = true;

            @Config.Name("[5] Descent Speed Modifier")
            @Config.Comment("Increments the speed of going down a ladder")
            @Config.RangeDouble(min = 0.0D, max = 1.0D)
            public double utDescentSpeedModifier = 0.3D;
        }
    }

    public static class EntitiesCategory
    {
        @Config.LangKey("cfg.universaltweaks.tweaks.entities.arrowlayers")
        @Config.Name("Arrow Layers")
        public final ArrowLayersCategory ARROW_LAYERS = new ArrowLayersCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.attributes")
        @Config.Name("Attributes")
        public final AttributesCategory ATTRIBUTES = new AttributesCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.betterburning")
        @Config.Name("Better Burning")
        public final BetterBurningCategory BETTER_BURNING = new BetterBurningCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.chickenshedding")
        @Config.Name("Chicken Shedding")
        public final ChickenSheddingCategory CHICKEN_SHEDDING = new ChickenSheddingCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.cobwebslowness")
        @Config.Name("Cobweb Slowness")
        public final CobwebSlownessCategory COBWEB_SLOWNESS = new CobwebSlownessCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.creeperconfetti")
        @Config.Name("Creeper Confetti")
        public final CreeperConfettiCategory CREEPER_CONFETTI = new CreeperConfettiCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.damagevelocity")
        @Config.Name("Damage Velocity")
        public final DamageVelocityCategory DAMAGE_VELOCITY = new DamageVelocityCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.dragonkill")
        @Config.Name("Dragon Kill")
        public final DragonKillCategory DRAGON_KILL = new DragonKillCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.easybreeding")
        @Config.Name("Easy Breeding")
        public final EasyBreedingCategory EASY_BREEDING = new EasyBreedingCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.mobgriefing")
        @Config.Name("Mob Griefing")
        public final MobGriefingCategory MOB_GRIEFING = new MobGriefingCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.nogolems")
        @Config.Name("No Golems")
        public final NoGolemsCategory NO_GOLEMS = new NoGolemsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.playerspeed")
        @Config.Name("Player Speed")
        public final PlayerSpeedCategory PLAYER_SPEED = new PlayerSpeedCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.rallyhealth")
        @Config.Name("Rally Health")
        public final RallyHealthCategory RALLY_HEALTH = new RallyHealthCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.sleeping")
        @Config.Name("Sleeping")
        public final SleepingCategory SLEEPING = new SleepingCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.spawncaps")
        @Config.Name("Spawn Caps")
        public final SpawnCapsCategory SPAWN_CAPS = new SpawnCapsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.undeadhorses")
        @Config.Name("Undead Horses")
        public final UndeadHorsesCategory UNDEAD_HORSES = new UndeadHorsesCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.unsafesleeping")
        @Config.Name("Unsafe Sleeping")
        public final UnsafeSleepingCategory UNSAFE_SLEEPING = new UnsafeSleepingCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.waterfalldamage")
        @Config.Name("Water Fall Damage")
        public final WaterFallDamageCategory WATER_FALL_DAMAGE = new WaterFallDamageCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.villagerharvest")
        @Config.Name("Villager Harvesting")
        public final VillagerHarvestCategory VILLAGER_HARVEST = new VillagerHarvestCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.entities.voidteleport")
        @Config.Name("Void Teleport")
        public final VoidTeleportCategory VOID_TELEPORT = new VoidTeleportCategory();

        @Config.Name("Adaptive XP Drops")
        @Config.Comment
            ({
                "Scales dropped experience from entities based on their health",
                "Formula: max_health * factor",
                "0 for vanilla default"
            })
        public double utAdaptiveXPFactor = 0;

        @Config.RequiresMcRestart
        @Config.Name("Armed Armor Stands")
        @Config.Comment("Enables arms for armor stands by default")
        public boolean utArmedArmorStandsToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Auto Jump Replacement")
        @Config.Comment("Replaces auto jump with an increased step height (singleplayer only)")
        public boolean utAutoJumpToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Better Ignition")
        @Config.Comment("Enables ignition of entities by right-clicking flint and steel instead of awkwardly lighting the block under them")
        public boolean utBetterIgnitionToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Boat Speed")
        @Config.Comment("Sets the acceleration value for controlling boats")
        public double utBoatSpeed = 0.04D;

        @Config.Name("Burning Baby Zombies")
        @Config.Comment("Lets baby zombies burn in daylight as in Minecraft 1.13+")
        public boolean utBurningBabyZombiesToggle = true;

        @Config.Name("Burning Skeletons")
        @Config.Comment("Lets skeletons burn in daylight")
        public boolean utBurningSkeletonsToggle = true;

        @Config.Name("Burning Zombies")
        @Config.Comment("Lets zombies burn in daylight")
        public boolean utBurningZombiesToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Cape Angle Clamp")
        @Config.Comment("Limits player cape rotation to modern behavior at high movement speeds")
        public boolean utCapeAngleClamp = true;

        @Config.RequiresMcRestart
        @Config.Name("Coyote Time Jumping")
        @Config.Comment("Lets the player jump a couple frames after stepping off a ledge, similar to jumping in many platformers")
        public boolean utCoyoteTimeJumpingToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Creeper Charged Spawning Chance")
        @Config.Comment("Sets the chance for creepers to spawn charged")
        @Config.RangeDouble(min = 0.0D, max = 1.0D)
        public double utCreeperChargedChance = 0.0D;

        @Config.RequiresMcRestart
        @Config.Name("Critical Arrow Damage")
        @Config.Comment
            ({
                "Sets the additional damage that critical arrows deal",
                "-1 for vanilla random default"
            })
        public int utCriticalArrowDamage = -1;

        @Config.RequiresMcRestart
        @Config.Name("Disable Creeper Music Discs")
        @Config.Comment("Disables creepers dropping music discs when slain by skeletons")
        public boolean utCreeperMusicDiscsToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Villager Trade Leveling")
        @Config.Comment("Disables leveling of villager careers, only allowing base level trades")
        public boolean utVillagerTradeLevelingToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Villager Trade Restock")
        @Config.Comment("Disables restocking of villager trades, only allowing one trade per offer")
        public boolean utVillagerTradeRestockToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Wither Targeting AI")
        @Config.Comment("Disables withers targeting animals")
        public boolean utWitherAIToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Weaken Wither Structure Requirements")
        @Config.Comment("Allows creating Withers with non-air blocks in the bottom corners of the structure")
        public boolean utWitherPlacement = false;

        @Config.RequiresMcRestart
        @Config.Name("Weaken Golem Structure Requirements")
        @Config.Comment("Allows creating Iron Golems with non-air blocks in the bottom corners of the structure")
        public boolean utGolemPlacement = false;

        @Config.RequiresMcRestart
        @Config.Name("First Person Burning Overlay")
        @Config.Comment("Sets the offset for the fire overlay in first person when the player is burning")
        public double utFirstPersonBurningOverlay = -0.3D;

        @Config.RequiresMcRestart
        @Config.Name("Third Person Ignores Non-solid Blocks")
        @Config.Comment("When viewing in third person, don't stop the camera on non-solid blocks")
        public boolean utThirdPersonIgnoresNonSolidBlocks = false;

        @Config.RequiresMcRestart
        @Config.Name("Husk & Stray Spawning")
        @Config.Comment("Lets husks and strays spawn underground like regular zombies and skeletons")
        public boolean utHuskStraySpawningToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Mob Despawning Improvement")
        @Config.Comment
            ({
                "Mobs carrying picked up items will despawn properly (and optionally drop their equipment)",
                "DEFAULT: Vanilla behavior, no despawning",
                "DESPAWN: Despawn, void equipment",
                "DESPAWN_DROP: Despawn, drop equipment"
            })
        public EnumMobDespawning utMobDespawningToggle = EnumMobDespawning.DEFAULT;

        @Config.RequiresMcRestart
        @Config.Name("Limit spawning radius")
        @Config.Comment
            ({
                "Vanilla Minecraft would try to spawn mobs far from players, causing them to be despawned immediately.",
                "This limits mobs to spawn within a certain radius from players to avoid spawn scams",
                "Mob spawner blocks, structures and scripted spawning are unaffected."
            })
        public boolean utSpawnRadiusToggle = true;

        @Config.Name("Spawn Radius")
        @Config.Comment
            ({
                "How close a natural spawn position must be to a player, in blocks.",
                "Spawning is confined to this radius; 128 is the vanilla mob despawn distance.",
                "Lower it to cut mob spawning down further."
            })
        public double utSpawnRadius = 128.0D;

        @Config.RequiresMcRestart
        @Config.Name("Mob Spawning Light Level")
        @Config.Comment
            ({
                "Sets the maximum light level for hostile mobs to spawn",
                "7 for vanilla default"
            })
        @Config.RangeInt(min = 0, max = 15)
        @Config.SlidingOption
        public int utMobSpawningLightLevel = 7;

        @Config.RequiresMcRestart
        @Config.Name("Modern Knockback")
        @Config.Comment("Backports 1.16+ knockback to 1.12: Knockback resistance is now a scale instead of a probability")
        public boolean utModernKnockbackToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Minecart Drops Itself")
        @Config.Comment("Replaces vanilla Minecarts dropping a Minecart and the contained item, and instead drop the combined item")
        public boolean utMinecartDropsType = false;

        @Config.RequiresMcRestart
        @Config.Name("No Portal Spawning")
        @Config.Comment("Prevents zombie pigmen spawning from nether portals")
        public boolean utPortalSpawningToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("No Saddled Wandering")
        @Config.Comment("Stops horses wandering around when saddled")
        public boolean utSaddledWanderingToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Rabbit Killer Spawning Chance")
        @Config.Comment("Sets the chance for rabbits to spawn as the killer bunny variant")
        @Config.RangeDouble(min = 0.0D, max = 1.0D)
        public double utRabbitKillerChance = 0.0D;

        @Config.RequiresMcRestart
        @Config.Name("Rabbit Toast Spawning Chance")
        @Config.Comment("Sets the chance for rabbits to spawn as the Toast variant")
        @Config.RangeDouble(min = 0.0D, max = 1.0D)
        public double utRabbitToastChance = 0.0D;

        @Config.Name("Hunger Threshold to Sprint")
        @Config.Comment({
            "Sets the limit of required hunger to be able to sprint",
            "Value of -1 lets you sprint with empty hunger",
            "Value of 20 prevents you from sprinting at all",
            "6 for vanilla default"
        })
        @Config.RangeInt(min = -1, max = 20)
        @Config.SlidingOption
        public int utSprintHungerThreshold = 6;

        @Config.RequiresMcRestart
        @Config.Name("Regen Exhaustion")
        @Config.Comment
            ({
                "Sets the maximum exhaustion value when healing",
                "6.0 for vanilla default"
            })
        public double utRegenExhaustion = 6.0D;

        @Config.RequiresMcRestart
        @Config.Name("Riding Exhaustion")
        @Config.Comment("Sets the exhaustion value per cm when riding mounts")
        @Config.RangeDouble(min = 0.0D, max = 1.0D)
        public double utRidingExhaustion = 0.0D;

        @Config.RequiresMcRestart
        @Config.Name("Soulbound Vexes")
        @Config.Comment("Summoned vexes will also die when their summoner is killed")
        public boolean utSoulboundVexesToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Villager Profession Biome Restriction")
        @Config.Comment
            ({
                "Controls villager professions in specified biomes",
                "Syntax: whitelist/blacklist;modid:biome=modid:profession,modid:profession,...",
                "Example 1: whitelist;minecraft:plains=minecraft:librarian,minecraft:priest",
                "Example 2: blacklist;minecraft:desert=minecraft:farmer"
            })
        public String[] utVillagerProfessionBiomeRestriction = new String[] {};

        @Config.RequiresMcRestart
        @Config.Name("Watching AI Removal")
        @Config.Comment("Removes watching/looking entity AI for improved server performance")
        public boolean utWatchingAIRemovalToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Watching AI Replacement")
        @Config.Comment("Replaces watching/looking entity AI for improved server performance")
        public boolean utWatchingAIReplacementToggle = true;

        public static class ArrowLayersCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Entity List")
            @Config.Comment
                ({
                    "List of the resource location names for entities concerning rendering of arrow layers",
                    "Behavior depends on the list mode"
                })
            public String[] utEntityList = new String[] {};

            @Config.RequiresMcRestart
            @Config.Name("[2] Entity List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Entities that won't render hit arrows on them, others will",
                    "Whitelist Mode: Entities that will render hit arrows on them, others won't",
                    "Always enabled for players"
                })
            public EnumLists utEntityListMode = EnumLists.WHITELIST;
        }

        public static class AttributesCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Attributes Toggle")
            @Config.Comment("Sets custom ranges for entity attributes")
            public boolean utAttributesToggle = true;

            @Config.Name("[02] Max Health Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeMaxHealthMin = 0;

            @Config.Name("[03] Max Health Max")
            public double utAttributeMaxHealthMax = 65536;

            @Config.Name("[04] Follow Range Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeFollowRangeMin = 0;

            @Config.Name("[05] Follow Range Max")
            public double utAttributeFollowRangeMax = 128;

            @Config.Name("[06] Knockback Resistance Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeKnockbackResistanceMin = 0;

            @Config.Name("[07] Knockback Resistance Max")
            public double utAttributeKnockbackResistanceMax = 65536;

            @Config.Name("[08] Movement Speed Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeMovementSpeedMin = 0;

            @Config.Name("[09] Movement Speed Max")
            public double utAttributeMovementSpeedMax = 65536;

            @Config.Name("[10] Flying Speed Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeFlyingSpeedMin = 0;

            @Config.Name("[11] Flying Speed Max")
            public double utAttributeFlyingSpeedMax = 65536;

            @Config.Name("[12] Attack Damage Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeAttackDamageMin = 0;

            @Config.Name("[13] Attack Damage Max")
            public double utAttributeAttackDamageMax = 65536;

            @Config.Name("[14] Attack Speed Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeAttackSpeedMin = 0;

            @Config.Name("[15] Attack Speed Max")
            public double utAttributeAttackSpeedMax = 65536;

            @Config.Name("[16] Armor Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeArmorMin = 0;

            @Config.Name("[17] Armor Max")
            public double utAttributeArmorMax = 65536;

            @Config.Name("[18] Armor Toughness Min")
            @Config.RangeDouble(min = 0)
            public double utAttributeArmorToughnessMin = 0;

            @Config.Name("[19] Armor Toughness Max")
            public double utAttributeArmorToughnessMax = 65536;

            @Config.Name("[20] Luck Min")
            public double utAttributeLuckMin = -65536;

            @Config.Name("[21] Luck Max")
            public double utAttributeLuckMax = 65536;

            @Config.Name("[22] Attribute Keeper")
            @Config.Comment
                ({
                    "A list of attributes that will persist after player death. Only the base attribute value will be kept",
                    "such as those increased through the Player Attribute Commands mod.",
                    " Examples:",
                    "  generic.maxHealth",
                    "  generic.attackDamage"
                })
            public String[] utAttributeLock = new String[] {};
        }

        public static class BetterBurningCategory
        {
            @Config.Name("[1] Cooked Items")
            @Config.Comment("Fixes some edge cases where fire damage sources won't cause mobs to drop their cooked items")
            public boolean utBBCookedToggle = true;

            @Config.Name("[2] Extinguishing")
            @Config.Comment("If entities have fire resistance, they get extinguished right away when on fire")
            public boolean utBBExtinguishToggle = true;

            @Config.Name("[3] Fire Overlay")
            @Config.Comment("Prevents the fire animation overlay from being displayed when the player is immune to fire")
            public boolean utBBOverlayToggle = true;

            @Config.Name("[4] Flaming Arrows")
            @Config.Comment("Allows skeletons to shoot flaming arrows when on fire (30% chance * regional difficulty)")
            public boolean utBBArrowsToggle = true;

            @Config.Name("[5] Spreading Fire")
            @Config.Comment("Allows fire to spread from entity to entity (30% chance * regional difficulty)")
            public boolean utBBSpreadingToggle = true;
        }

        public static class ChickenSheddingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Chicken Shedding")
            @Config.Comment("Enables chickens to have a chance to shed a feather")
            public boolean utChickenSheddingToggle = false;

            @Config.Name("[2] Shed Frequency")
            @Config.Comment("How frequently feathers shed from chickens (lower means more)")
            public int utChickenSheddingFrequency = 28000;

            @Config.Name("[3] Baby Chickens Shed Feathers")
            @Config.Comment("Allows baby chickens to also shed feathers")
            public boolean utChickenSheddingBabyToggle = false;
        }

        public static class DragonKillCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Dragon Kill Toggle")
            @Config.Comment("Enables the dragon kill tweaks")
            public boolean utDragonKillToggle = true;

            @Config.Name("[2] First Kill Xp")
            @Config.Comment("The amount of experience dropped on the first dragon kill")
            public int utFirstKillXp = 12000;

            @Config.Name("[3] Second+ Kill Xp")
            @Config.Comment("The amount of experience dropped on dragon kills after the first")
            public int utSecondKillXp = 500;

            @Config.Name("[4] Second+ Kill Egg")
            @Config.Comment("Enables a dragon egg spawning on dragon kills after the first")
            public boolean utSecondKillEgg = false;
        }

        public static class EasyBreedingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Easy Breeding Toggle")
            @Config.Comment("Enables easy breeding of animals by tossing food on the ground")
            public boolean utEasyBreedingToggle = false;

            @Config.Name("[2] Search Distance")
            @Config.Comment("Determines the distance for animals to search for food")
            public double utEasyBreedingDistance = 10;
        }

        public static class CobwebSlownessCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Cobweb Slowness Toggle")
            @Config.Comment("Modifies the applied slowness factor when entities are moving in cobwebs")
            public boolean utCobwebSlownessToggle = false;

            @Config.Name("[2] Horizontal Slowness Factor")
            @Config.Comment("The slowness factor that gets multiplied with the horizontal entity speed")
            public double utCobwebSlownessFactorH = 0.25D;

            @Config.Name("[3] Vertical Slowness Factor")
            @Config.Comment("The slowness factor that gets multiplied with the vertical entity speed")
            public double utCobwebSlownessFactorV = 0.05000000074505806D;
        }

        public static class CreeperConfettiCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Creeper Confetti Chance")
            @Config.Comment("Sets the chance to replace deadly creeper explosions with delightful confetti")
            @Config.RangeDouble(min = 0.0D, max = 1.0D)
            public double utCreeperConfettiChance = 0.0D;

            @Config.Name("[2] Creeper Confetti Damage")
            @Config.Comment("Sets the damage dealt by confetti explosions")
            public double utCreeperConfettiDamage = 0.0D;
        }

        public static class DamageVelocityCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Damage Velocity Toggle")
            @Config.Comment("Enables the modification of damage sources that change the entity's velocity")
            public boolean utDamageVelocityToggle = false;

            @Config.Name("[2] Damage Velocity List")
            @Config.Comment("Syntax: damagetype")
            public String[] utDamageVelocityList = new String[]
                {
                    "inFire",
                    "onFire"
                };

            @Config.Name("[3] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Damage sources that don't change velocity, others do",
                    "Whitelist Mode: Damage sources that change velocity, others don't"
                })
            public EnumLists utDamageVelocityListMode = EnumLists.BLACKLIST;
        }

        public static class MobGriefingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Entity List")
            @Config.Comment
                ({
                    "List of the resource location names for entities concerning mob griefing",
                    "Behavior depends on the list mode"
                })
            public String[] utEntityList = new String[] {};

            @Config.Name("[2] Entity List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Entities that won't be able to grief, others will",
                    "Whitelist Mode: Entities that will be able to grief, others won't"
                })
            public EnumLists utEntityListMode = EnumLists.BLACKLIST;
        }

        public static class NoGolemsCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Iron Golem Toggle")
            @Config.Comment("Disables the manual creation of iron golems")
            public boolean utNGIronGolemToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("[2] Snow Golem Toggle")
            @Config.Comment("Disables the manual creation of snow golems")
            public boolean utNGSnowGolemToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("[3] Wither Toggle")
            @Config.Comment("Disables the manual creation of withers")
            public boolean utNGWitherToggle = false;
        }

        public static class PlayerSpeedCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Player Speed Toggle")
            @Config.Comment("Enables the modification of base and maximum player speeds")
            public boolean utPlayerSpeedToggle = false;

            @Config.Name("[2] Walk Speed")
            @Config.Comment("Determines the player's base walk speed")
            public double utPlayerWalkSpeed = 0.1;

            @Config.Name("[3] Fly Speed")
            @Config.Comment("Determines the player's base fly speed")
            public double utPlayerFlySpeed = 0.05;

            @Config.Name("[4] Max Speed")
            @Config.Comment
                ({
                    "Determines the player's maximum speed",
                    "Increase if you get the infamous 'Player moved too quickly' messages"
                })
            public double utPlayerMaxSpeed = 100;

            @Config.Name("[5] Max Elytra Speed")
            @Config.Comment
                ({
                    "Determines the player's maximum speed when flying with elytra",
                    "Increase if you get the infamous 'Player moved too quickly' messages"
                })
            public double utPlayerMaxElytraSpeed = 300;

            @Config.Name("[6] Max Vehicle Speed")
            @Config.Comment
                ({
                    "Determines the player's maximum speed when riding a vehicle or mount",
                    "Increase if you get the infamous 'Player moved too quickly' messages"
                })
            public double utPlayerVehicleSpeed = 100;

            @Config.Name("[7] Movement Speed Affects Jumping")
            @Config.Comment("Lets movement speed affect the player's jump height")
            public boolean utPlayerJumpSpeed = false;

            @Config.Name("[8] Movement Speed Affects Air Speed")
            @Config.Comment("Lets movement speed affect the player's air speed")
            public boolean utPlayerAirSpeed = false;

            @Config.Name("[9] Air Speed Sprinting Factor")
            @Config.Comment("Determines how much sprinting boosts the player's air speed")
            public double utPlayerAirSpeedSprintingFactor = 0.3D;
        }

        public static class RallyHealthCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Rally Health Toggle")
            @Config.Comment
                ({
                    "Adds Bloodborne's Rally system to Minecraft",
                    "Regain lost health when attacking back within the risk time"
                })
            public boolean utRallyHealthToggle = false;

            @Config.Name("[2] Risk Time")
            @Config.Comment("Determines the risk time in ticks")
            public int utRallyHealthRiskTime = 60;

            @Config.Name("[3] Heal Chance")
            @Config.Comment("Determines the chance to regain health in percent")
            public int utRallyHealthHealChance = 80;

            @Config.Name("[4] Indication Sound")
            @Config.Comment("Plays an indication sound effect when health is regained")
            public boolean utRallyHealthSound = false;

            @Config.Name("[5] Max Heal Amount")
            @Config.Comment
                ({
                    "Determines the maximum amount of health to regain",
                    "0 for no limitation"
                })
            public double utRallyHealthMaxHealAmount = 0;
        }

        public static class SleepingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Enable Sleeping Tweak")
            @Config.Comment("Enables sleeping tweaks")
            public boolean utEnableSleepingTweak = true;

            @Config.Name("[2] Disable Sleeping")
            @Config.Comment("Disables sleeping in bed")
            public boolean utDisableSleepingToggle = false;

            @Config.Name("[3] Bed Set Spawn Point Mode")
            @Config.Comment
                ({
                    "Set bed spawn point setting behavior",
                    "Default: Sets spawn point after sleeping",
                    "Disabled: Sleeping will not set spawn point",
                    "Anytime: Sets spawn point on right clicking bed"
                })
            public BedSetSpawnMode utBedSetSpawnMode = BedSetSpawnMode.DEFAULT;

            @Config.Name("[4] Sleeping Time")
            @Config.RangeInt(min = -1, max = 23999)
            @Config.Comment
                ({
                    "Determines at which time of day sleeping is allowed in ticks (0 - 23999)",
                    "-1 for vanilla default"
                })
            public int utSleepingTime = -1;
        }

        public static class SpawnCapsCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Spawn Caps Toggle")
            @Config.Comment("Sets maximum spawning limits for different entity types")
            public boolean utSpawnCapsToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("[2] Monster Cap")
            @Config.Comment("Maximum amount of monsters (IMob)")
            public int utSpawnCapsMonster = 70;

            @Config.RequiresMcRestart
            @Config.Name("[3] Creature Cap")
            @Config.Comment("Maximum amount of creatures (EntityAnimal)")
            public int utSpawnCapsCreature = 10;

            @Config.RequiresMcRestart
            @Config.Name("[4] Ambient Cap")
            @Config.Comment("Maximum amount of ambients (EntityAmbientCreature)")
            public int utSpawnCapsAmbient = 15;

            @Config.RequiresMcRestart
            @Config.Name("[5] Water Creature Cap")
            @Config.Comment("Maximum amount of water creatures (EntityWaterMob)")
            public int utSpawnCapsWaterCreature = 5;
        }

        public static class UndeadHorsesCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("Burning Undead Horses")
            @Config.Comment("Lets untamed undead horses burn in daylight")
            public boolean utBurningUndeadHorsesToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("Despawning Undead Horses")
            @Config.Comment("Lets untamed undead horses despawn")
            public boolean utDespawningUndeadHorsesToggle = true;

            @Config.RequiresMcRestart
            @Config.Name("Taming Undead Horses")
            @Config.Comment("Allows taming of undead horses")
            public boolean utTamingUndeadHorsesToggle = true;

            @Config.RequiresMcRestart
            @Config.Name("No Skeleton Trap Spawning")
            @Config.Comment("Prevents skeleton traps spawning during thunderstorms")
            public boolean utSkeletonTrapSpawningToggle = false;
        }

        public static class UnsafeSleepingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Unsafe Sleeping Toggle")
            @Config.Comment("Enables the use of any of the settings in this category")
            public boolean utUnsafeSleepingToggle = false;

            @Config.Name("[2] Ignore Unsafe Sleeping")
            @Config.Comment("Allow sleeping even if mobs are nearby")
            public boolean utAllowUnsafeSleeping = false;

            @Config.Name("[3] Highlight Unsafe Mobs")
            @Config.Comment("Apply the Glowing potion effect to nearby mobs preventing sleeping")
            public boolean utApplyGlowingToUnsafeMobs = false;

            @Config.Name("[4] Highlight Duration")
            @Config.Comment("Time in ticks the highlight will last. Only applies if \"[3] Highlight Unsafe Mobs\" is true")
            @Config.RangeInt(min = 1)
            public int utGlowingTime = 100;

            @Config.Name("[4] Show Glowing Particles")
            @Config.Comment("If the Glowing potion effect will apply particles. Only applies if \"[3] Highlight Unsafe Mobs\" is true")
            public boolean utShowGlowingParticles = false;

            @Config.Name("[5] Ignore Named Mobs")
            @Config.Comment("When checking nearby hostile mobs, skip named mobs")
            public boolean utSkipNamedMobs = false;
        }

        public static class WaterFallDamageCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Water Fall Damage Toggle")
            @Config.Comment("Re-implements an improved version of pre-1.4 fall damage in water")
            public boolean utFallDamageToggle = false;

            @Config.Name("[2] Damage Reduction")
            @Config.Comment("How much fall damage gets reduced by water per tick")
            public double utFallDamageValue = 2.0D;
        }

        public static class VillagerHarvestCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Villager Harvest Tweak Toggle")
            @Config.Comment
                ({
                    "Enables Villager Harvest tweak, allowing villagers to harvest and replant modded crops.",
                    "This tweak also allows villagers to breed with modded crops."
                })
            public boolean utVillagerHarvestToggle = true;

            @Config.Name("[02] Food Whitelist")
            @Config.Comment
                ({
                    "A list of foods that villagers can pick up and use to breed. Minecraft uses 'count' values",
                    "of 12 for Potatoes and Carrots, and a value of 3 for bread. Adding different values to this",
                    "list for those foods will override vanilla behavior.",
                    "  Syntax: modid:itemid=count",
                    "  Example -> minecraft:steak=2"
                })
            public String[] utFoodWhitelist = new String[] {};

            @Config.Name("[03] Harvest Blacklist")
            @Config.Comment
                ({
                    "A list of crops that villagers will not harvest. This is used to prevent villagers from",
                    "breaking crops that have custom harvest logic.",
                    "  Syntax: modid:blockid",
                    "  Example -> minecraft:wheat"
                })
            public String[] utHarvestBlacklist = new String[] {};
        }

        public static class VoidTeleportCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Void Teleport Toggle")
            @Config.Comment("Enables Void Teleport, where falling out below a dimension will teleport you to the top of the dimension")
            public boolean utVoidTeleportToggle = false;

            @Config.Name("[02] Prevent Void Damage")
            @Config.Comment
                ({
                    "Prevents taking a tick of void damage before being teleported",
                    "If this is false, entities will take 4 damage every time Void Teleport activates, preventing infinite looping"
                })
            public boolean utPreventVoidDamage = true;

            @Config.Name("[03] Target Y-Level")
            @Config.Comment
                ({
                    "Y-level to teleport the entity",
                    "If the target Y-level is lower than the highest block in that coordinate, will teleport the entity to the highest location instead"
                })
            public int utTargetYLevel = 300;

            @Config.Name("[04] Apply Blindness on Teleport")
            @Config.Comment("Applies the blindness effect for 3 seconds when teleporting")
            public boolean utTeleportBlindness = true;

            @Config.Name("[05] Clamp Falling Speed")
            @Config.Comment("Prevents Y motion from being less than this")
            public double utClampSpeedTo = -1;

            @Config.Name("[06] Fall Distance Height")
            @Config.Comment
                ({
                    "Height to override the fallDistance variable with when landing after having teleported",
                    "When set to less than 0, [07] Fall Damage Taken applies instead"
                })
            public float utFallHeight = -1;

            @Config.Name("[07] Fall Damage Taken")
            @Config.Comment
                ({
                    "Amount of fall damage taken when landing on a block",
                    "Negative numbers deal damage relative to the entity's max health",
                    "Only applies if [06] Fall Distance Height is less than 0"
                })
            public float utFallDamageTaken = -1;

            @Config.Name("[08] Allow Fall Damage Taken to Kill")
            @Config.Comment
                ({
                    "Sets if [07] Fall Damage Taken can kill entities",
                    "Does not apply to fall damage taken due to [06] Fall Distance Height"
                })
            public boolean utAllowSpecificFallDamageToKill = true;

            @Config.Name("[09] Maximum Times to Teleport Consecutively")
            @Config.Comment("Maximum number of times to teleport the entity without the entity landing before no longer teleporting. Used to prevent infinite loops")
            public int utMaxCombo = 100;

            @Config.Name("[10] Apply Void Teleport to Players")
            @Config.Comment("Controls if players are teleported by Void Teleport")
            public boolean utForgivePlayers = true;

            @Config.Name("[11] Entity List")
            @Config.Comment
                ({
                    "List of the resource location names for entities concerning Void Teleport",
                    "Behavior depends on the list mode"
                })
            public String[] utEntityList = new String[] {};

            @Config.Name("[12] Entity List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Entities that won't be impacted by Void Teleport, others will",
                    "Whitelist Mode: Entities that will be impacted by Void Teleport, others won't"
                })
            public EnumLists utEntityListMode = EnumLists.WHITELIST;

            @Config.Name("[13] Dimension List")
            @Config.Comment
                ({
                    "List of dimensions concerning Void Teleport",
                    "Behavior depends on the list mode",
                    "Can be dimension name or ID"
                })
            public String[] utDimensionList = new String[] {};

            @Config.Name("[14] Dimension List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Dimensions that don't have Void Teleport enabled, others do",
                    "Whitelist Mode: Dimensions that have Void Teleport enabled, others don't"
                })
            public EnumLists utDimensionListMode = EnumLists.BLACKLIST;
        }
    }

    public static class ItemsCategory
    {
        @Config.LangKey("cfg.universaltweaks.tweaks.items.attackcooldown")
        @Config.Name("Attack Cooldown")
        public final AttackCooldownCategory ATTACK_COOLDOWN = new AttackCooldownCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.items.infinity")
        @Config.Name("Infinity")
        public final InfinityCategory INFINITY = new InfinityCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.items.itementities")
        @Config.Name("Item Entities")
        public final ItemEntitiesCategory ITEM_ENTITIES = new ItemEntitiesCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.items.mending")
        @Config.Name("Mending")
        public final MendingCategory MENDING = new MendingCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.items.parry")
        @Config.Name("Shield Parry")
        public final ParryCategory PARRY = new ParryCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.items.inventorytotem")
        @Config.Name("Totem Inventory Activation")
        public final TotemInventoryActivationCategory UNDYING_TOTEM = new TotemInventoryActivationCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.items.usefulhoes")
        @Config.Name("Useful Hoes")
        public final UsefulHoesCategory USEFUL_HOES = new UsefulHoesCategory();

        @Config.Name("Always Eat")
        @Config.Comment("Allows the consumption of food at any time, regardless of the hunger bar")
        public boolean utAlwaysEatToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Auto Switch Tools")
        @Config.Comment("Switches the selected hotbar slot to a proper tool if required")
        public boolean utAutoSwitchToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("No Crafting Repair")
        @Config.Comment("Disables crafting recipes for repairing tools")
        public boolean utCraftingRepairToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Hardcore Buckets")
        @Config.Comment("Prevents placing of liquid source blocks in the world")
        public boolean utHardcoreBucketsToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Prevent Placing Buckets in Portals")
        @Config.Comment("Prevents placing of liquid source blocks overriding portal blocks")
        public boolean utPreventBucketPlacingInPortal = false;

        @Config.RequiresMcRestart
        @Config.Name("No Leftover Breath Bottles")
        @Config.Comment("Disables dragon's breath from being a container item and leaving off empty bottles when a stack is brewed with")
        public boolean utLeftoverBreathBottleToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Glass Bottle Consumes Water Source")
        @Config.Comment("Causes Glass Bottles to consume the source block of water")
        public boolean utGlassBottlesConsumeWaterSource = false;

        @Config.Name("Custom Rarity")
        @Config.Comment
            ({
                "Sets custom rarities for items, affecting tooltip colors",
                "Syntax: modid:item:meta;rarity",
                "'meta' is optional and defaults to 0",
                "Available rarities: common, uncommon, rare, epic",
                "Example -> minecraft:diamond;rare"
            })
        public String[] utCustomRarities = new String[]
            {
                "minecraft:dragon_breath;uncommon",
                "minecraft:elytra;uncommon",
                "minecraft:experience_bottle;uncommon",
                "minecraft:nether_star;uncommon",
                "minecraft:skull:0;uncommon",
                "minecraft:skull:1;uncommon",
                "minecraft:skull:2;uncommon",
                "minecraft:skull:3;uncommon",
                "minecraft:skull:4;uncommon",
                "minecraft:skull:5;uncommon",
                "minecraft:totem_of_undying;uncommon",
                "minecraft:beacon;rare",
                "minecraft:end_crystal;rare",
                "minecraft:barrier;epic",
                "minecraft:chain_command_block;epic",
                "minecraft:command_block;epic",
                "minecraft:command_block_minecart;epic",
                "minecraft:dragon_egg;epic",
                "minecraft:knowledge_book;epic",
                "minecraft:repeating_command_block;epic",
                "minecraft:structure_block;epic",
                "minecraft:structure_void;epic",
                "thaumcraft:thaumium_axe;uncommon",
                "thaumcraft:thaumium_hoe;uncommon",
                "thaumcraft:thaumium_pick;uncommon",
                "thaumcraft:thaumium_shovel;uncommon",
                "thaumcraft:thaumium_sword;uncommon",
                "thaumcraft:void_axe;uncommon",
                "thaumcraft:void_hoe;uncommon",
                "thaumcraft:void_pick;uncommon",
                "thaumcraft:void_shovel;uncommon",
                "thaumcraft:void_sword;uncommon",
                "thaumcraft:primal_crusher;epic"
            };

        @Config.RequiresMcRestart
        @Config.Name("Custom Use Duration")
        @Config.Comment
            ({
                "Sets custom use durations for items like shields, affecting the maximum block time",
                "Syntax: modid:item:meta;duration;cooldown",
                "'meta' and 'cooldown' are optional and default to 0, 'duration' and 'cooldown' in ticks",
                "Examples -> minecraft:shield;69",
                "         -> custommod:customshield:1;42;69"
            })
        public String[] utCustomUseDurations = new String[] {};

        @Config.RequiresMcRestart
        @Config.Name("Glass Bottle Returns")
        @Config.Comment("Respects stack sizes of water bottles when returning glass bottles on cauldron interactions")
        public boolean utGlassBottleCauldronToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Interrupt Eating")
        @Config.Comment("Interrupts consumption of food and drinks upon taking damage")
        public boolean utInterruptEatingToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Smart Eat")
        @Config.Comment("Requires the hunger bar to be missing food points equal to or more than the amount restored by the food")
        public boolean utSmartEatToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Soup Bowl Returns")
        @Config.Comment("Respects stack sizes of soups when returning bowls")
        public boolean utSoupBowlToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Super Hot Torch")
        @Config.Comment("Enables one-time ignition of entities by hitting them with a torch")
        public boolean utSuperHotTorchToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("XP Bottle Amount")
        @Config.Comment
            ({
                "Sets the amount of experience spawned by bottles o' enchanting",
                "-1 for vanilla default"
            })
        public int utXPBottleAmount = -1;

        @Config.RequiresMcRestart
        @Config.Name("Prevent Mob Eggs from Changing Spawners")
        @Config.Comment("Prevents using Mob Spawner Eggs to change what a Spawner is spawning")
        public boolean utPreventMobEggsFromChangingSpawner = false;

        public static class AttackCooldownCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] No Attack Cooldown Toggle")
            @Config.Comment("Disables the 1.9 combat update attack cooldown")
            public boolean utAttackCooldownToggle = false;

            @Config.Name("[2] Only Affect Swords")
            @Config.Comment("Only removes the attack cooldown of swords to balance other weapons like axes")
            public boolean utAttackCooldownSwords = false;

            @Config.Name("[3] Hide Attack Speed Tooltip")
            @Config.Comment("Hides attack speed tooltips of weapons")
            public boolean utAttackCooldownTooltips = true;
        }

        public static class InfinityCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Arrowless Infinity")
            @Config.Comment("Bows enchanted with Infinity no longer require arrows")
            public boolean utBowInfinityToggle = true;

            @Config.Name("[2] Infinity Conflict")
            @Config.Comment("Allows the Infinity Enchantment to be combined with Mending")
            public boolean utInfinityEnchantmentConflicts = false;

            @Config.Name("[3] Infinity Affects All Arrows")
            @Config.Comment("Allows the Infinity Enchantment to apply to all arrows (e.g. Tipped Arrows)")
            public boolean utAllArrowsAreInfinite = false;
        }

        public static class TotemInventoryActivationCategory
        {
            @Config.Name("[1] Inventory Activation Toggle")
            @Config.Comment("Totem of Undying can activate from the player's inventory")
            public boolean utInventoryActivationToggle = false;

            @Config.Name("[2] Inventory Activation Type")
            @Config.Comment
                ({
                    "Default: Activation will only occur when the totem is held in mainhand or offhand",
                    "Hotbar: Activation will occur when totem is in the hotbar slots or offhand",
                    "Inventory: Activation will occur when the totem is anywhere in the player's inventory"
                })
            public ActivationType utActivationType = ActivationType.DEFAULT;

            public enum ActivationType
            {
                DEFAULT,
                HOTBAR,
                INVENTORY
            }
        }

        public static class ItemEntitiesCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Item Entities Toggle")
            @Config.Comment("Enables the modification of item entity properties")
            public boolean utItemEntitiesToggle = true;

            @Config.Name("[02] Physics")
            @Config.Comment("Adds physical aspects such as collision boxes to item entities")
            public boolean utIEPhysicsToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("[03] Automatic Pickup")
            @Config.Comment
                ({
                    "Item entities can be picked up automatically",
                    "When disabled, item entities can be picked up by right-clicking (requires 'Physics' option)"
                })
            public boolean utIEAutomaticPickupToggle = true;

            @Config.Name("[04] Sneaking Pickup")
            @Config.Comment("Item entities can only be picked up when sneaking")
            public boolean utIESneakingPickupToggle = false;

            @Config.Name("[05] Collection Tool")
            @Config.Comment
                ({
                    "Tools which enable picking up items automatically",
                    "Example -> minecraft:bucket"
                })
            public String[] utIECollectionTools = new String[] {};

            @Config.Name("[06] Pickup Delay")
            @Config.Comment
                ({
                    "Determines the delay in ticks until item entities can be picked up",
                    "-1 for vanilla default"
                })
            public int utIEPickupDelay = -1;

            @Config.Name("[07] Lifespan")
            @Config.Comment
                ({
                    "Determines the time in ticks until item entities get despawned",
                    "-1 for vanilla default"
                })
            public int utIELifespan = -1;

            @Config.Name("[08] No Combination")
            @Config.Comment("Stops combination of item entities")
            public boolean utIENoCombinationToggle = false;

            @Config.Name("[09] Smart Combination")
            @Config.Comment("Stops combination of item entities if their maximum stack size is reached")
            public boolean utIESmartCombinationToggle = true;

            @Config.Name("[10] Smart Combination Radius")
            @Config.Comment
                ({
                    "The radius (in blocks) that dropped items should check around them for other dropped items to combine with",
                    "Depends on the Smart Combination toggle"
                })
            public double utIESmartCombinationRadius = 2;

            @Config.Name("[11] Smart Combination Y-Axis Check")
            @Config.Comment
                ({
                    "Allows dropped items to also check above and below them for combination",
                    "Depends on the Smart Combination toggle"
                })
            public boolean utIESmartCombinationYAxis = true;

            @Config.Name("[12] Rotation")
            @Config.Comment("Enables the rotation effect")
            public boolean utIERotationToggle = true;

            @Config.Name("[13] Bobbing")
            @Config.Comment("Enables the bobbing effect")
            public boolean utIEBobbingToggle = true;

            @Config.Name("[14] Clear Despawn")
            @Config.Comment("Makes item entities flash when they're about to despawn")
            public boolean utIEClearDespawnToggle = false;

            @Config.Name("[15] Clear Despawn: Flashing Time")
            @Config.Comment("Determines the time in seconds item entities have left before despawn to start flashing")
            public int utIEClearDespawnTime = 20;

            @Config.Name("[16] Clear Despawn: Urgent Flashing")
            @Config.Comment("Makes item entities flash faster as they get closer to despawning")
            public boolean utIEClearDespawnUrgentToggle = true;

            @Config.Name("[17] Slowed Movement")
            @Config.Comment("Slows how often item entities update their position to improve performance")
            public boolean utIEUpdateToggle = false;
        }

        public static class MendingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Mending Toggle")
            @Config.Comment("Implements modern mending behavior to only repair damaged equipment with XP")
            public boolean utMendingToggle = true;

            @Config.Name("[2] Ratio")
            @Config.Comment("Determines the amount of durability mending will repair, on average, per point of experience")
            public double utMendingRatio = 2.0D;

            @Config.Name("[3] Overpowered")
            @Config.Comment("Repairs damaged items from the entire inventory with XP")
            public boolean utMendingOPToggle = false;
        }

        public static class ParryCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Shield Parry Toggle")
            @Config.Comment("Allows parrying of projectiles with shields")
            public boolean utParryToggle = false;

            @Config.Name("[02] Arrow Time Window")
            @Config.Comment
                ({
                    "Determines the amount of time an arrow can be parried after raising the shield",
                    "Measured in ticks"
                })
            public int utParryArrowTimeWindow = 40;

            @Config.Name("[03] Fireball Time Window")
            @Config.Comment
                ({
                    "Determines the amount of time a fireball can be parried after raising the shield",
                    "Measured in ticks"
                })
            public int utParryFireballTimeWindow = 40;

            @Config.Name("[04] Throwable Time Window")
            @Config.Comment
                ({
                    "Determines the amount of time a throwable can be parried after raising the shield",
                    "Measured in ticks"
                })
            public int utParryThrowableTimeWindow = 40;

            @Config.Name("[05] Projectile List")
            @Config.Comment
                ({
                    "Syntax:  modid:entity",
                    "Example: minecraft:arrow"
                })
            public String[] utParryProjectileList = new String[] {};

            @Config.Name("[06] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Projectiles which can't be parried, others can be parried",
                    "Whitelist Mode: Projectiles which can be parried, others can't be parried"
                })
            public EnumLists utParryProjectileListMode = EnumLists.BLACKLIST;

            @Config.Name("[07] Indication Sound")
            @Config.Comment("Plays an indication sound effect when projectiles are parried")
            public boolean utParrySound = false;

            @Config.Name("[08] Rebound Enchantment")
            @Config.Comment("Adds the Rebound enchantment for extended parry time windows")
            public boolean utParryReboundToggle = true;

            @Config.Name("[09] Rebound Treasure Enchantment")
            @Config.Comment("Makes the Rebound enchantment exclusive to enchanted books as loot")
            public boolean utParryReboundTreasure = false;

            @Config.Name("[10] Rebound Max Level")
            @Config.Comment("Maximum enchantment level for the Rebound enchantment")
            public int utParryReboundMaxLevel = 5;

            @Config.Name("[11] Rebound Multiplier")
            @Config.Comment("Multiplier for the parry time windows")
            public double utParryReboundMultiplier = 0.25D;

            @Config.Name("[12] Require Rebound Enchantment")
            @Config.Comment("Requires the rebound enchantment for parrying")
            public boolean utParryReboundRequire = false;
        }

        public static class UsefulHoesCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Useful Hoes")
            @Config.Comment("Enables the Useful Hoes feature, allowing hoes to harvest whitelisted blocks faster")
            public boolean utUsefulHoesToggle = true;

            @Config.Name("[2] Hoe Harvestable Blocks")
            @Config.Comment
                ({
                    "Blocks that have faster break speed when harvested with a hoe",
                    "Example -> minecraft:hay_bale"
                })
            public String[] utHoeHarvestableBlocks = new String[] {
                "minecraft:nether_wart_block",
                "minecraft:hay_block",
                "minecraft:sponge"
            };
        }
    }

    public static class MiscCategory
    {
        @Config.LangKey("cfg.universaltweaks.tweaks.misc.advancements")
        @Config.Name("Advancements")
        public final AdvancementsCategory ADVANCEMENTS = new AdvancementsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.advancementscreenshot")
        @Config.Name("Advancement Screenshot")
        public final AdvancementScreenshotCategory ADVANCEMENT_SCREENSHOT = new AdvancementScreenshotCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.armorcurve")
        @Config.Name("Armor Curve")
        public final ArmorCurveCategory ARMOR_CURVE = new ArmorCurveCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.sound.broadcast")
        @Config.Name("Broadcast Sounds")
        public final BroadcastSoundsCategory BROADCAST_SOUNDS = new BroadcastSoundsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.chat")
        @Config.Name("Chat")
        public final ChatCategory CHAT = new ChatCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.gamewindow")
        @Config.Name("Game Window")
        public final GameWindowCategory GAME_WINDOW = new GameWindowCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.incurablepotions")
        @Config.Name("Incurable Potions")
        public final IncurablePotionsCategory INCURABLE_POTIONS = new IncurablePotionsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.lightning")
        @Config.Name("Lightning")
        public final LightningCategory LIGHTNING = new LightningCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.loadsounds")
        @Config.Name("Load Sounds")
        public final LoadSoundsCategory LOAD_SOUNDS = new LoadSoundsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.music")
        @Config.Name("Music")
        public final MusicCategory MUSIC = new MusicCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.pickupnotification")
        @Config.Name("Pickup Notification")
        public final PickupNotificationCategory PICKUP_NOTIFICATION = new PickupNotificationCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.smoothscrolling")
        @Config.Name("Smooth Scrolling")
        public final SmoothScrollingCategory SMOOTH_SCROLLING = new SmoothScrollingCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.soundchannels")
        @Config.Name("Sound Channels")
        public final SoundChannelsCategory SOUND_CHANNELS = new SoundChannelsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.stg")
        @Config.Name("Swing Through Grass")
        public final SwingThroughGrassCategory SWING_THROUGH_GRASS = new SwingThroughGrassCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.timecommand")
        @Config.Name("Incremental Time Command")
        public final TimeCommandCategory TIME_COMMAND = new TimeCommandCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.timeouts")
        @Config.Name("Connection Timeouts")
        public final TimeoutsCategory TIMEOUTS = new TimeoutsCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.misc.toastcontrol")
        @Config.Name("Toast Control")
        public final ToastControlCategory TOAST_CONTROL = new ToastControlCategory();

        @Config.Name("Accurate Potion Duration")
        @Config.Comment("Always displays the actual potion duration instead of `**:**`")
        public boolean utPotionDurationToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Always Return to Main Menu")
        @Config.Comment("Always returns the player to the main menu when quitting the game")
        public boolean utReturnToMainMenu = false;

        @Config.RequiresMcRestart
        @Config.Name("Armor Swap")
        @Config.Comment("Enable the ability to swap equipped armor when right-clicking armor, instead of only being able to equip armor when the slot is empty. Also applies to Elytra")
        public boolean utArmorSwap = false;

        @Config.RequiresMcRestart
        @Config.Name("Cascading Worldgen Stack Traces")
        @Config.Comment("Logs a stack trace with every Forge cascading worldgen warning, showing which generator loaded the extra chunk")
        public boolean utCascadingWorldgenStackTraceToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Copy World Seed")
        @Config.Comment
            ({
                "Enables clicking of `/seed` world seed in chat to copy to clipboard",
                "Required on server AND client"
            })
        public boolean utCopyWorldSeedToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Locate Click to Teleport")
        @Config.Comment
            ({
                "Enables clicking of `/locate` coordinates in chat to teleport to that location",
                "Required on server AND client"
            })
        public boolean utLocateTeleportToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Damage Tilt")
        @Config.Comment("Restores feature to tilt the camera when damaged")
        public boolean utDamageTiltToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Unsafe FluidStack Constructor")
        @Config.Comment("Skips the registration check for fluid in FluidStack constructors")
        public boolean utUnsafeFluidStackConstructorToggle = true;

        @Config.Name("Default Difficulty")
        @Config.Comment("Sets the default difficulty for newly generated worlds")
        public EnumDifficulty utDefaultDifficulty = EnumDifficulty.NORMAL;

        @Config.RequiresMcRestart
        @Config.Name("Default GUI Text Color")
        @Config.Comment
            ({
                "Sets the default GUI text color (HEX RGB code) which can improve readability in dark mode resource packs",
                "404040 for vanilla default"
            })
        public String utDefaultGuiTextColor = "404040";

        @Config.RequiresMcRestart
        @Config.Name("Default GUI Button Color")
        @Config.Comment
            ({
                "Sets the default GUI button text color (HEX RGB code) which can improve readability in dark mode resource packs",
                "Formatted in normal|hovered|disabled",
                "E0E0E0|FFFFA0|A0A0A0 for vanilla default"
            })
        public String utDefaultGuiButtonColor = "E0E0E0|FFFFA0|A0A0A0";

        @Config.RequiresMcRestart
        @Config.Name("Disable Advancements")
        @Config.Comment("Prevents the advancement system from loading entirely")
        public boolean utDisableAdvancementsToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable FOV")
        @Config.Comment("Disables FOV changes caused by sprinting, potions, or armor attributes")
        public boolean utDisableFov = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Narrator")
        @Config.Comment("Disables the narrator functionality entirely")
        public boolean utDisableNarratorToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Text Shadows")
        @Config.Comment("Disables all text shadowing, where text has a darker version of itself rendered behind the normal text, changing the appearance and can improve fps on some screens")
        public boolean utDisableTextShadow = false;

        @Config.RequiresMcRestart
        @Config.Name("Text Field Border Color")
        @Config.Comment("Colors the border of focused text fields white")
        public boolean utTextFieldBorderColor = true;

        @Config.RequiresMcRestart
        @Config.Name("End Portal Parallax")
        @Config.Comment
            ({
                "Re-implements parallax rendering of the end portal from 1.10 and older",
                "Incompatible with Render End Portal Bottom tweak"
            })
        public boolean utEndPortalParallaxToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Forge Mod List Improvements")
        @Config.Comment("Improves the Forge mod list GUI by remembering last searches and supporting pipes `|` to look up multiple mods")
        public boolean utForgeModListImprovements = true;

        @Config.RequiresMcRestart
        @Config.Name("LAN Server Properties")
        @Config.Comment("Enhance the vanilla 'Open to LAN' GUI for listening port customization, removal of enforced authentication and more")
        public boolean utLANServerProperties = true;

        @Config.RequiresMcRestart
        @Config.Name("Better Ping Display")
        @Config.Comment("Displays the ping in milliseconds of players when viewing the server list")
        public boolean utBetterPing = true;

        @Config.RequiresMcRestart
        @Config.Name("Disable Glint Overlay on Potions")
        @Config.Comment("Disables the glint overlay on potions")
        public boolean utDisablePotionGlint = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Glint Overlay on Enchantment Books")
        @Config.Comment("Disables the glint overlay on enchantment books")
        public boolean utDisableEnchantmentBookGlint = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Hotbar Scroll Wrapping")
        @Config.Comment("Disables using the scroll wheel to change hotbar slots wrapping")
        public boolean utDisableHotbarScrollWrapping = false;

        @Config.RequiresMcRestart
        @Config.Name("Prevent Keybinds from Overflowing Screen")
        @Config.Comment("Always indent keybind entries from the screen edge, preventing them from overflowing off the left side when particularly long keybind names are present")
        public boolean utPreventKeybindingEntryOverflow = true;

        @Config.RequiresMcRestart
        @Config.Name("Linear XP Amount")
        @Config.Comment
            ({
                "Sets the amount of XP needed for each level, effectively removing the increasing level scaling",
                "0 for vanilla default"
            })
        public int utLinearXP = 0;

        @Config.RequiresMcRestart
        @Config.Name("Modern Debug Render")
        @Config.Comment("Aligns the chunk border (F3+G) and hitbox (F3+B) overlays with Minecraft 1.21.1+")
        public boolean utModernDebugRenderToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("More Banner Layers")
        @Config.Comment
            ({
                "Sets the amount of applicable pattern layers for banners",
                "6 for vanilla default"
            })
        public int utBannerLayers = 6;

        @Config.RequiresMcRestart
        @Config.Name("No Night Vision Flash")
        @Config.Comment("Disables the flashing effect when the night vision potion effect is about to run out")
        public boolean utNightVisionFlashToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("No Potion Shift")
        @Config.Comment("Disables the inventory shift when potion effects are active")
        public boolean utPotionShiftToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Hide Personal Effect Particles")
        @Config.Comment("Disables potion effect particles emitting from yourself")
        public boolean utPoVEffectParticles = false;

        @Config.RequiresMcRestart
        @Config.Name("Particle Limit")
        @Config.Comment
            ({
                "Limits particles to a set amount. Should not be set too low, as it will cause particles to appear for a single tick before vanishing",
                "Vanilla default is 16384",
                "Less than or equal to 0 is set to the default"
            })
        public int utParticleLimit = -1;

        @Config.RequiresMcRestart
        @Config.Name("No Smelting XP")
        @Config.Comment("Disables the experience reward when smelting items in furnaces")
        public boolean utSmeltingXPToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Offhand Improvement")
        @Config.Comment("Prevents placing offhand blocks when blocks or food are held in the mainhand")
        public boolean utOffhandToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Overlay Message Height")
        @Config.Comment
            ({
                "Sets the Y value of the overlay message (action bar), displayed for playing records etc.",
                "-4 for vanilla default"
            })
        public int utOverlayMessageHeight = -4;

        @Config.RequiresMcRestart
        @Config.Name("Player XP Drop Percentage")
        @Config.Comment
            ({
                "Sets the percentage of experience players can drop upon death instead of the capped ~7 levels",
                "Range from 0.0 to 1.0",
                "Below 0.0 for vanilla default"
            })
        @Config.RangeDouble(min = -1.0D, max = 1.0D)
        public double utPlayerXPDropPercentage = -1.0D;

        @Config.RequiresMcRestart
        @Config.Name("Remove 3D Anaglyph Button")
        @Config.Comment("Removes the 3D Anaglyph button from the video settings menu")
        public boolean ut3DAnaglyphButtonToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Remove Realms Button")
        @Config.Comment
            ({
                "Removes the redundant Minecraft Realms button from the main menu and silences notifications",
                "Incompatible with RandomPatches"
            })
        public boolean utRealmsButtonToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Remove Recipe Book")
        @Config.Comment("Removes the recipe book button from GUIs")
        public boolean utRecipeBookToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Remove Snooper")
        @Config.Comment("Forcefully turns off the snooper and hides the snooper settings button from the options menu")
        public boolean utSnooperToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Selected Item Tooltip Height")
        @Config.Comment
            ({
                "Sets the Y value of the selected item tooltip, displayed when held items are changed",
                "59 for vanilla default"
            })
        public int utSelectedItemTooltipHeight = 59;

        @Config.RequiresMcRestart
        @Config.Name("Skip Credits")
        @Config.Comment("Skips the credits screen after the player goes through the end podium portal")
        public boolean utSkipCreditsToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Skip Missing Registry Entries Screen")
        @Config.Comment
            ({
                "Automatically confirms the 'Missing Registry Entries' screen on world load",
                "Identical to the launch parameter `-Dfml.queryResult=confirm`"
            })
        public boolean utSkipRegistryScreenToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Unlimited Sound Pitch Range")
        @Config.Comment("Removes the hardcoded range for sound pitches (0.5-2.0)")
        public boolean utUnlimitedSoundPitchRange = false;

        @Config.RequiresMcRestart
        @Config.Name("Use Separate Dismount Key")
        @Config.Comment("Makes the dismount keybind separate from LSHIFT, allowing it to be rebound independently")
        public boolean utUseSeparateDismountKey = false;

        @Config.RequiresMcRestart
        @Config.Name("Use Separate Narrator Key")
        @Config.Comment("Allows using a custom Narrator key, instead of being stuck with CTRL+B")
        public boolean utUseCustomNarratorKeybind = false;

        @Config.RequiresMcRestart
        @Config.Name("Toggle Cheats Button")
        @Config.Comment("Adds a button to the pause menu to toggle cheats")
        public boolean utToggleCheatsToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("XP Level Cap")
        @Config.Comment
            ({
                "Sets the maximum experience level players can reach",
                "0 to effectively disable gaining of experience",
                "-1 for vanilla default"
            })
        public int utXPLevelCap = -1;

        @Config.Name("View Bobbing Mode")
        @Config.Comment
            ({
                "Sets the view bobbing mode",
                "Default: Bobs both hand and camera (vanilla default)",
                "Hand only: Bobs only hand",
                "Camera only: Bobs only camera"
            })
        public BobbingMode utViewBobbing = BobbingMode.DEFAULT;

        public static class AdvancementsCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Advancements Toggle")
            @Config.Comment("Enables Advancement GUI Tweaks")
            public boolean utAdvancementsToggle = false;

            @Config.Name("[02] Size Toggle")
            @Config.Comment("Enables the Vertical and Horizontal Margin settings")
            public boolean utSizeToggle = true;

            @Config.Name("[03] Vertical Margin")
            @Config.Comment("Sets the minimum Vertical Margin of the Advancement GUI. Too high a number may cause the advancement box to render incorrectly, depending on screen size and GUI scale")
            public int utVerticalMargin = 50;

            @Config.Name("[04] Horizontal Margin")
            @Config.Comment("Sets the minimum Horizontal Margin of the Advancement GUI. Too high a number may cause the advancement box to render incorrectly, depending on screen size and GUI scale")
            public int utHorizontalMargin = 50;

            @Config.Name("[05] Move Arrow Buttons")
            @Config.Comment("Move the Arrow Buttons visible to change focused advancement page from above the advancement box to in the empty top corners, preventing them from going offscreen and being unusable on most vertical margin settings")
            public boolean utMoveArrowButtons = true;

            @Config.Name("[06] Hide Page Header")
            @Config.Comment("Hides the page number header, as it will go offscreen and be unusable on most vertical margin settings, and is rarely needed due to the increased page size")
            public boolean utHidePageHeader = false;

            @Config.Name("[07] Hide Invalid Arrow Buttons")
            @Config.Comment("Hides page switching buttons when at the maximum/minimum page count")
            public boolean utHideInvalidArrowButtons = true;

            @Config.Name("[08] Disable Background Fade on Hover")
            @Config.Comment("Disables the background fading when hovering over an advancement")
            public boolean utDisableFadeOnHover = true;

            @Config.Name("[09] Add Advancement Tab Title to Header")
            @Config.Comment("Makes the focused Advancement Tab Title be added to the header, which otherwise is just 'Advancements' for every tab")
            public boolean utAddFocusedTabTitleToHeader = true;

            @Config.Name("[10] Remember Tab Scroll Position")
            @Config.Comment("Remembers and restores the last advancement tab scroll position")
            public boolean utRememberTabScrollPosition = false;
        }

        public static class AdvancementScreenshotCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Advancement Screenshot Toggle")
            @Config.Comment("Silently takes a screenshot every time an advancement is achieved")
            public boolean utAdvancementScreenshotToggle = false;

            @Config.Name("[2] Advancement List")
            @Config.Comment("Syntax: modid:advancement")
            public String[] utAdvancementScreenshotList = new String[] {};

            @Config.Name("[3] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Advancements which are not captured, others are",
                    "Whitelist Mode: Advancements which are captured, others are not"
                })
            public EnumLists utAdvancementScreenshotListMode = EnumLists.BLACKLIST;

            @Config.Name("[4] Screenshot Cooldown")
            @Config.Comment("Cooldown in ticks after each capture to prevent lag through screenshot spam")
            public int utAdvancementScreenshotCooldown = 20;
        }

        public static class ArmorCurveCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Armor Curve Toggle")
            @Config.Comment("Adjusts the armor scaling and degradation formulae for mobs and players")
            public boolean utArmorCurveToggle = false;

            @Config.Name("[2] Armor Damage Reduction Formula")
            @Config.Comment
                ({
                    "Configure how much armor does against damage",
                    "Valid values are 'armor', 'damage', and 'toughness'",
                    "Set to 1 to not modify damage at this step"
                })
            public String utArmorCurveArmor = "damage-(damage>(40/(toughness+1)))*((40/(toughness+1)))/2";

            @Config.Name("[3] Armor Toughness Damage Reduction Formula")
            @Config.Comment
                ({
                    "Configure sudden death protection for armor toughness",
                    "Valid values are 'armor', 'damage', and 'toughness'",
                    "Set to 1 to not modify damage at this step"
                })
            public String utArmorCurveArmorToughness = "damage*MAX(10/(10+armor),0.2)";

            @Config.Name("[4] Enchantment Damage Reduction Formula")
            @Config.Comment
                ({
                    "Configure the efficiency of protection enchantments",
                    "Valid values are 'enchant' and 'damage'",
                    "Set to 1 to not modify damage at this step"
                })
            public String utArmorCurveEnchantments = "damage*10/(10+enchant)";

            @Config.Name("[5] Armor Degradation Formula")
            @Config.Comment
                ({
                    "Configure how armor degrades",
                    "Valid values are 'remaining' and 'max'",
                    "Set to 1 to disable"
                })
            public String utArmorCurveDegradation = "remaining/MAX(max,1)";

            @Config.Name("[6] Debug Logging")
            @Config.Comment("Enables debug logging for easier config validation")
            public boolean utArmorCurveLogging = false;
        }

        public static class BroadcastSoundsCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("Broadcast Ender Dragon Death Sound")
            @Config.Comment("Plays the sound locally if disabled")
            public boolean utBroadcastSoundDragon = true;

            @Config.RequiresMcRestart
            @Config.Name("Broadcast End Portal Creation Sound")
            @Config.Comment("Plays the sound locally if disabled")
            public boolean utBroadcastSoundEndPortal = true;

            @Config.RequiresMcRestart
            @Config.Name("Broadcast Wither Death Sound")
            @Config.Comment("Plays the sound locally if disabled")
            public boolean utBroadcastSoundWither = true;
        }

        public static class ChatCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Chat Lines")
            @Config.Comment
                ({
                    "Sets the maximum number of chat lines to display",
                    "100 is the vanilla default",
                    "0 or less functionally disables the chat"
                })
            public int utChatLines = 100;

            @Config.RequiresMcRestart
            @Config.Name("[2] Keep Sent Messages")
            @Config.Comment("Don't clear sent message history on leaving the world")
            public boolean utKeepSentMessageHistory = false;

            @Config.RequiresMcRestart
            @Config.Name("[3] Compact Messages")
            @Config.Comment("Removes duplicate messages and instead put a number behind the message how often it was repeated")
            public boolean utCompactMessagesToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("[4] Keep Chat Active on waking")
            @Config.Comment("When waking up from bed, if the chat had text keep the chat window open")
            public boolean utKeepChatOpen = true;
        }

        public static class GameWindowCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Display Title")
            @Config.Comment
                ({
                    "Determines the title of the game window",
                    "Leave this blank to use the default title"
                })
            public String utGameWindowDisplayTitle = "";

            @Config.RequiresMcRestart
            @Config.Name("[2] 16x16 Window Icon")
            @Config.Comment
                ({
                    "Sets the relative path to the 16x16 Minecraft window icon",
                    "Leave this, the 32x32 icon and 256x256 icon blank to use the default icon"
                })
            public String utGameWindowIcon16 = "";

            @Config.RequiresMcRestart
            @Config.Name("[3] 32x32 Window Icon")
            @Config.Comment
                ({
                    "Sets the relative path to the 32x32 Minecraft window icon",
                    "Leave this, the 16x16 icon and 256x256 icon blank to use the default icon"
                })
            public String utGameWindowIcon32 = "";

            @Config.RequiresMcRestart
            @Config.Name("[4] 256x256 Window Icon")
            @Config.Comment
                ({
                    "Sets the relative path to the 256x256 Minecraft window icon",
                    "Leave this, the 16x16 icon and 32x32 icon blank to use the default icon"
                })
            public String utGameWindowIcon256 = "";
        }

        public static class IncurablePotionsCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Incurable Potions Toggle")
            @Config.Comment("Determines if potion effects are curable with curative items like buckets of milk")
            public boolean utIncurablePotionsToggle = true;

            @Config.Name("[2] Potion Effect List")
            @Config.Comment("Syntax: modid:potioneffect")
            public String[] utIncurablePotionsList = new String[] {};

            @Config.Name("[3] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Potion effects incurable by curative items, others are curable",
                    "Whitelist Mode: Potion effects curable by curative items, others are incurable"
                })
            public EnumLists utIncurablePotionsListMode = EnumLists.BLACKLIST;
        }

        public static class LightningCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("Lightning Damage")
            @Config.Comment("Sets the damage lightning bolts deal to entities")
            public double utLightningDamage = 5.0D;

            @Config.RequiresMcRestart
            @Config.Name("Lightning Fire Ticks")
            @Config.Comment("Sets the duration in ticks lightning bolts set entities on fire")
            public int utLightningFireTicks = 8;

            @Config.RequiresMcRestart
            @Config.Name("No Lightning Fire")
            @Config.Comment("Disables the creation of fire around lightning strikes")
            public boolean utLightningFireToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("No Lightning Flash")
            @Config.Comment("Disables the flashing of skybox and ground brightness on lightning bolt strikes")
            public boolean utLightningFlashToggle = false;

            @Config.RequiresMcRestart
            @Config.Name("No Lightning Item Destruction")
            @Config.Comment("Prevents lightning bolts from destroying items")
            public boolean utLightningItemDestructionToggle = false;
        }

        public static class LoadSoundsCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Mode")
            @Config.Comment("Play load sound on...")
            public EnumSoundModes utLoadSoundMode = EnumSoundModes.NOTHING;

            @Config.Name("[2] Minecraft Loaded Sounds")
            @Config.Comment
                ({
                    "Sounds to play when Minecraft is loaded",
                    "Syntax: eventname;pitch;volume"
                })
            public String[] utLoadSoundMC = new String[]
                {
                    "entity.experience_orb.pickup;1.0;1.0",
                    "entity.player.levelup;1.0;1.0"
                };

            @Config.Name("[3] World Loaded Sounds")
            @Config.Comment
                ({
                    "Sounds to play when the world is loaded",
                    "Syntax: eventname;pitch;volume"
                })
            public String[] utLoadSoundWorld = new String[]
                {
                    "entity.experience_orb.pickup;1.0;1.0",
                    "entity.player.levelup;1.0;1.0"
                };

            public enum EnumSoundModes
            {
                NOTHING,
                MINECRAFT,
                WORLD,
                MINECRAFT_AND_WORLD
            }
        }

        public static class MusicCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Music Control Toggle")
            @Config.Comment("Enables various music playback control tweaks")
            public boolean utMusicControlToggle = false;

            @Config.Name("[02] Menu Music")
            @Config.Comment("Select which music to play on menu screen")
            public UTMusicType utMusicControlMenu = UTMusicType.MENU;

            @Config.Name("[03] Overworld Music")
            @Config.Comment("Select which music to play on overworld dimension")
            public UTMusicType utMusicControlOverworld = UTMusicType.OVERWORLD;

            @Config.Name("[04] Creative Music")
            @Config.Comment("Select which music to play on creative mode")
            public UTMusicType utMusicControlCreative = UTMusicType.CREATIVE;

            @Config.Name("[05] Nether Music")
            @Config.Comment("Select which music to play on nether dimension")
            public UTMusicType utMusicControlNether = UTMusicType.NETHER;

            @Config.Name("[06] End Music")
            @Config.Comment("Select which music to play on end dimension")
            public UTMusicType utMusicControlEnd = UTMusicType.END;

            @Config.Name("[07] End Boss Music")
            @Config.Comment("Select which music to play on end dimension boss fight music")
            public UTMusicType utMusicControlEndBoss = UTMusicType.END_BOSS;

            @Config.Name("[08] Credits Music")
            @Config.Comment("Select which music to play on credits screen")
            public UTMusicType utMusicControlCredits = UTMusicType.CREDITS;

            @Config.Name("[09] Keep Music On Pause")
            @Config.Comment("Don't pause music when game is paused")
            public boolean utKeepMusicOnPause = false;

            @Config.Name("[10] Custom Music Delay")
            @Config.Comment("Enable custom delay for next music to play")
            public boolean utCustomMusicDelay = false;

            @Config.Name("[11] Min Music Delay")
            @Config.Comment
                ({
                    "Minimum delay before next music plays (in ticks)",
                    "A value of 0 will set the delay to 1 second"
                })
            @Config.RangeInt(min = 0, max = 20 * 20 * 60)
            @Config.SlidingOption
            public int utMusicDelayMin = 0;

            @Config.Name("[12] Max Music Delay")
            @Config.Comment
                ({
                    "Maximum delay before next music plays (in ticks)",
                    "A value of 0 will set the delay to 1 second"
                })
            @Config.RangeInt(min = 0, max = 20 * 20 * 60)
            @Config.SlidingOption
            public int utMusicDelayMax = 0;
        }

        public static class PickupNotificationCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Pickup Notification Toggle")
            @Config.Comment("Displays notifications when the player obtains or loses items")
            public boolean utPickupNotificationToggle = false;

            @Config.Name("[02] Display Item Additions")
            @Config.Comment("Displays item additions when a player obtains an item")
            public boolean utPUNItemAdditions = true;

            @Config.Name("[03] Display Item Removals")
            @Config.Comment("Displays item removals when a player loses an item")
            public boolean utPUNItemRemovals = true;

            @Config.Name("[04] Display Experience")
            @Config.Comment("Displays changes in player experience")
            public boolean utPUNExperience = true;

            @Config.Name("[05] Display Icon")
            @Config.Comment("Displays the icon of the respective item")
            public boolean utPUNDisplayIcon = true;

            @Config.Name("[06] Display Name")
            @Config.Comment("Displays the name of the respective item")
            public boolean utPUNDisplayName = true;

            @Config.Name("[07] Display Background")
            @Config.Comment("Displays a dark rectangle behind changed items")
            public boolean utPUNDisplayBackground = false;

            @Config.Name("[08] Display Offset Horizontal")
            @Config.Comment("Sets the horizontal offset of the notification")
            public int utPUNOffsetHorizontal = 0;

            @Config.Name("[09] Display Offset Vertical")
            @Config.Comment("Sets the vertical offset of the notification")
            public int utPUNOffsetVertical = 18;

            @Config.Name("[10] Snap Position")
            @Config.Comment("Sets the edge/corner of the screen to use as the base location")
            public EnumDrawPosition utPUNSnapPosition = EnumDrawPosition.BOTTOM_RIGHT;

            @Config.Name("[11] Name Scale")
            @Config.Comment("Sets the scaling of item names")
            public double utPUNScaleName = 0.8;

            @Config.Name("[12] Icon Scale")
            @Config.Comment("Sets the scaling of item icons")
            public double utPUNScaleIcon = 0.8;

            @Config.Name("[13] Soft Limit")
            @Config.Comment("Sets the maximum number of items in the queue before they start fading out artificially")
            public int utPUNSoftLimit = 6;

            @Config.Name("[14] Fade Limit")
            @Config.Comment("Sets the number of items that will be faded out after the soft limit is reached")
            public int utPUNFadeLimit = 3;

            @Config.Name("[15] Display Duration")
            @Config.Comment("Sets the duration in ticks how long the notification will be displayed")
            public int utPUNDisplayDuration = 120;

            @Config.Name("[16] Fade Duration")
            @Config.Comment("Sets the duration in ticks how long the notification fades out")
            public int utPUNFadeDuration = 20;

            @Config.Name("[17] Blacklist: Ignore Item Changes")
            @Config.Comment
                ({
                    "List of item registry names to ignore when displaying changes",
                    "Syntax: modid:item"
                })
            public String[] utPUNBlacklistItem = new String[] {};

            @Config.Name("[18] Blacklist: Ignore Subitem Changes")
            @Config.Comment
                ({
                    "List of item registry names for which to ignore subitem changes",
                    "Syntax: modid:item"
                })
            public String[] utPUNBlacklistSubitem = new String[] {};

            public enum EnumDrawPosition
            {
                BOTTOM_RIGHT,
                BOTTOM,
                BOTTOM_LEFT,
                LEFT,
                TOP_LEFT,
                TOP,
                TOP_RIGHT,
                RIGHT,
                CENTER
            }
        }

        public static class SmoothScrollingCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Smooth Scrolling Toggle")
            @Config.Comment("Adds smooth scrolling to in-game lists")
            public boolean utSmoothScrollingToggle = true;

            @Config.Name("[2] Bounce Back Multiplier")
            public double utSmoothScrollingBounce = 0.24;

            @Config.Name("[3] Scroll Duration")
            public int utSmoothScrollingDuration = 600;

            @Config.Name("[4] Scroll Step")
            public double utSmoothScrollingStep = 19.0;
        }

        public static class SoundChannelsCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("Normal Sound Channels")
            @Config.Comment("Amount of channels reserved for regular sounds")
            public int utSoundChannelsNormal = 28;

            @Config.RequiresMcRestart
            @Config.Name("Streaming Sound Channels")
            @Config.Comment("Amount of channels reserved for streamed sounds such as music")
            public int utSoundChannelsStreaming = 4;
        }

        public static class SwingThroughGrassCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Swing Through Grass Toggle")
            @Config.Comment("Allows hitting entities through grass instead of breaking it")
            public boolean utSwingThroughGrassToggle = true;

            @Config.Name("[2] Blacklist")
            @Config.Comment
                ({
                    "Excludes blocks from the swing through grass tweak",
                    "Syntax: modid:block"
                })
            public String[] utSwingThroughGrassBlacklist = new String[] {};

            @Config.Name("[3] Whitelist")
            @Config.Comment
                ({
                    "Includes blocks in the swing through grass tweak",
                    "Syntax: modid:block"
                })
            public String[] utSwingThroughGrassWhitelist = new String[] {};

            @Config.Name("[4] Item Blacklist")
            @Config.Comment
                ({
                    "Excludes items from the swing through grass tweak",
                    "Syntax: modid:item"
                })
            public String[] utSwingThroughGrassItemBlacklist = new String[]
                {
                    "erebus:wand_of_animation"
                };
        }

        public static class TimeCommandCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Incremental Time Command Toggle")
            @Config.Comment("Lets `/time set day` and `/time set night` commands skip to the actual next day/night instead of resetting total world time")
            public boolean utTimeCommandToggle = false;

            @Config.Name("[2] Dimension List")
            @Config.Comment
                ({
                    "Defines custom values for skipping time per dimension",
                    "Dimensions not listed here will use a default day length of 24000 ticks, with added 1000 ticks for day and 13000 ticks for night",
                    "Syntax: dimensionID;dayLength;dayAdd;nightAdd"
                })
            public String[] utTimeCommandDimList = new String[] {};
        }

        public static class TimeoutsCategory
        {
            @Config.Name("[1] Connection Timeouts Toggle")
            @Config.Comment
                ({
                    "Allows configuring read/login timeouts.",
                    "If you are having trouble logging into a server of a large modpack, try changing the timeouts below."
                })
            public boolean utTimeoutsToggle = true;

            @Config.Name("[2] Read Timeout")
            @Config.Comment
                ({
                    "The connection read timeout in seconds.",
                    "This value is used on both client and server.",
                    "On the server, also extends the time allowed to respond to a KeepAlive packet."
                })
            public int utReadTimeout = 90;

            @Config.Name("[3] Login Timeout")
            @Config.Comment
                ({
                    "The login timeout in seconds. (Vanilla default: 600 ticks, or 30 secs)",
                    "Only used on the server.",
                })
            public int utLoginTimeout = 90;
        }

        public static class ToastControlCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Toast Control Toggle")
            @Config.Comment("Enables the control of toasts (pop-up text boxes)")
            public boolean utToastControlToggle = true;

            @Config.Name("[2] Disable Advancement Toasts")
            @Config.Comment("Determines if advancement toasts are blocked. Enabling will block ALL advancements.")
            public boolean utToastControlAdvancementsToggle = false;

            @Config.Name("[3] Disable Recipe Toasts")
            @Config.Comment("Determines if recipe unlock toasts are blocked. Blocks \"you have unlocked a new recipe\" toasts.")
            public boolean utToastControlRecipesToggle = true;

            @Config.Name("[4] Disable System Toasts")
            @Config.Comment("Determines if system toasts are blocked. This is used only for the narrator toggle notification right now.")
            public boolean utToastControlSystemToggle = true;

            @Config.RequiresMcRestart
            @Config.Name("[5] Disable Tutorial Toasts")
            @Config.Comment("Determines if tutorial toasts are blocked. Blocks useless things like use WASD to move.")
            public boolean utToastControlTutorialToggle = true;

            @Config.Name("[6] Toast Control List")
            @Config.Comment
                ({
                    "List of class names of Toasts to prevent displaying",
                    "Behavior depends on the list mode",
                    "Syntax: full class name"
                })
            public String[] utToastControlClassList = new String[] {};

            @Config.Name("[7] List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Toast classes which can't be added to the queue, others can",
                    "Whitelist Mode: Toast classes which can be added to the queue, others can't"
                })
            public EnumLists utToastControlClassListMode = EnumLists.BLACKLIST;

            @Config.Name("[8] Debug Logging")
            @Config.Comment("Enables debug logging to log class names of displayed toasts to the log")
            public boolean utToastNameLogging = false;

            @Config.Name("[9] Clear Toast Keybind")
            @Config.Comment("Enables a keybind (default: CTRL+0) to clear all active toasts")
            public boolean utClearToastKeybind = true;
        }
    }

    public static class PerformanceCategory
    {
        @Config.LangKey("cfg.universaltweaks.tweaks.performance.advancementtriggers")
        @Config.Name("Advancement Triggers")
        public final AdvancementTriggersCategory ADVANCEMENT_TRIGGERS = new AdvancementTriggersCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.performance.entityradiuscheck")
        @Config.Name("Entity Radius Check")
        public final EntityRadiusCheckCategory ENTITY_RADIUS_CHECK = new EntityRadiusCheckCategory();

        @Config.RequiresMcRestart
        @Config.Name("Auto Save Interval")
        @Config.Comment("Determines the interval in ticks between world auto saves")
        public int utAutoSaveInterval = 900;

        @Config.RequiresMcRestart
        @Config.Name("Baby Parent Search Interval")
        @Config.Comment
            ({
                "Determines how many AI updates baby animals skip between searches for a nearby parent",
                "AI updates happen every 3 ticks, 1 is vanilla behavior"
            })
        @Config.RangeInt(min = 1, max = 20)
        public int utBabyParentSearchInterval = 4;

        @Config.RequiresMcRestart
        @Config.Name("Cache Enum Values")
        @Config.Comment
            ({
                "Avoids array allocations in hot loops of entity ticking, redstone wire and pistons by reusing cached enum arrays",
                "Based on Lithium's enum values optimization"
            })
        public boolean utCacheEnumValuesToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Cache Generator Settings")
        @Config.Comment("Reuses the parsed world generator settings instead of parsing them again for every decorated chunk")
        public boolean utCacheGeneratorSettingsToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Cache Path Node Types")
        @Config.Comment
            ({
                "Caches walking path node types per world and invalidates them when nearby blocks change",
                "Only applies to blocks whose path node type logic is fully vanilla, modded blocks are always computed",
                "May break mods that change blocks without going through Chunk#setBlockState"
            })
        public boolean utCachePathNodeTypesToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Check Animated Models")
        @Config.Comment("Improves model load times by checking if an animated model exists before trying to load it")
        public boolean utCheckAnimatedModelsToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Crafting Cache")
        @Config.Comment
            ({
                "Adds an IRecipe cache to improve recipe performance in larger modpacks",
                "Incompatible with KemonoCraft"
            })
        public boolean utCraftingCacheToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Disable Audio Debug")
        @Config.Comment("Improves loading times by removing debug code for missing sounds and subtitles")
        public boolean utDisableAudioDebugToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Disable Fancy Missing Model")
        @Config.Comment
            ({
                "Improves rendering performance by removing the resource location text on missing models",
                "Incompatible with HBM's Nuclear Tech Mod"
            })
        public boolean utDisableFancyMissingModelToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Mob Spawner Entity")
        @Config.Comment("Improves rendering performance by disabling rendering the entity inside mob spawners")
        public boolean utDisableMobSpawnerRendering = false;

        @Config.RequiresMcRestart
        @Config.Name("Disable Rain Particles")
        @Config.Comment("Prevents Rain and Snow Particles from rendering when Raining or Thundering")
        public boolean utDisableRainParticles = false;

        @Config.RequiresMcRestart
        @Config.Name("Entity Push Search Interval")
        @Config.Comment
            ({
                "Determines the interval in ticks between searches for nearby entities to push",
                "Pushing still happens every tick with the last found entities, newly touching entities are noticed later",
                "Does not apply to players, 1 is vanilla behavior"
            })
        @Config.RangeInt(min = 1, max = 20)
        public int utEntityPushSearchInterval = 4;

        @Config.RequiresMcRestart
        @Config.Name("Faster Background Startup")
        @Config.Comment
            ({
                "Fixes slow background startup edge case caused by checking tooltips during the loading process",
                "May have side effects concerning tooltips"
            })
        public boolean utFasterBackgroundStartupToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Fast Block Collisions")
        @Config.Comment
            ({
                "Speeds up block collision checks of moving entities by looking up chunks once per column and skipping empty chunk sections",
                "Based on Lithium's block collision optimization"
            })
        public boolean utFastBlockCollisionsToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Chunk Primer Copy")
        @Config.Comment("Speeds up converting newly generated terrain into chunks by skipping air and repeated block lookups")
        public boolean utFastChunkPrimerCopyToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Dye Blending")
        @Config.Comment("Replaces color lookup for sheep to check a predefined table rather than querying the recipe registry")
        public boolean utDyeBlendingToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Entity Data Access")
        @Config.Comment
            ({
                "Replaces the locked map lookup of synced entity data (health, flags, etc.) with a lock-free array lookup",
                "Based on Lithium's data tracker optimization"
            })
        public boolean utFastEntityDataToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Explosion Rays")
        @Config.Comment
            ({
                "Reuses block positions, block states and explosion resistances while an explosion ray stays within the same block",
                "Based on Lithium's explosion optimization"
            })
        public boolean utFastExplosionRaysToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Hopper Inventory Search")
        @Config.Comment
            ({
                "Skips the search for inventory entities like chest minecarts that hoppers and droppers run every tick when no such entity is in the nearby chunks",
                "Without this, every entity near a hopper is tested each tick, which adds up next to mob farms"
            })
        public boolean utFastHopperInventorySearchToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Prefix Checking")
        @Config.Comment("Optimizes Forge's ID prefix checking and removes prefix warnings impacting load time")
        public boolean utPrefixCheckToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast Scheduled Tick Hashing")
        @Config.Comment("Spreads hash codes of scheduled block ticks to avoid collisions of nearby positions in hash sets")
        public boolean utFastScheduledTickHashingToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Fast World Loading")
        @Config.Comment("Skips garbage collection to speed up world loading")
        public boolean utWorldLoadingToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Improve Language Switching Speed")
        @Config.Comment
            ({
                "Improves the speed of switching languages in the Language GUI"
            })
        public boolean utImproveLanguageSwitchingSpeed = true;

        @Config.RequiresMcRestart
        @Config.Name("Improve Server Connection Speed")
        @Config.Comment
            ({
                "Improves the speed of connecting to servers by setting the InetAddress host name to the IP in situations",
                "where it can be represented as the IP address, preventing getHostFromNameService from being to be run"
            })
        public boolean utImproveServerConnectionSpeed = true;

        @Config.RequiresMcRestart
        @Config.Name("Mute Advancement Errors")
        @Config.Comment("Silences advancement errors")
        public boolean utAdvancementCheckToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Mute Texture Map Errors")
        @Config.Comment("Silences texture map errors")
        public boolean utTextureMapCheckToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("No Pathfinding Chunk Loading")
        @Config.Comment("Disables mob pathfinding from loading new/unloaded chunks when building chunk caches")
        public boolean utPathfindingChunkCacheFixToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("No Redstone Lighting")
        @Config.Comment("Disables lighting of active redstone, repeaters, and comparators to improve performance")
        public boolean utRedstoneLightingToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Skip Idle Navigation Updates")
        @Config.Comment
            ({
                "Only notifies mob navigations that currently follow a path about block changes instead of all navigations in the world",
                "Skips the collision box comparison on block changes entirely if no mob is following a path",
                "Based on Lithium's inactive navigations optimization"
            })
        public boolean utSkipIdleNavigationUpdatesToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Skip Entity Collision Search")
        @Config.Comment
            ({
                "Skips searching nearby entities for collision boxes if no solid entity (boat, minecart, shulker, etc.) is in the surrounding chunks",
                "Solid entities are detected by checking which entity classes override the collision box methods",
                "May break mods that add solid hitboxes without overriding these methods"
            })
        public boolean utSkipEntityCollisionSearchToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Texture Atlas Size")
        @Config.Comment
            ({
                "Increases the size of the texture atlas as large as the GPU actually supports",
                "Has no effect when Valkyrie is installed"
            })
        public boolean utTextureAtlasToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Uncap FPS")
        @Config.Comment("Removes the hardcoded 30 FPS limit in screens like the main menu")
        public boolean utUncapFPSToggle = true;

        public static class AdvancementTriggersCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[01] Faster Advancement Trigger Checking")
            @Config.Comment
                ({
                    "Optimizes triggering advancements when obtaining items",
                    "Toggles all tweaks in this category",
                })
            public boolean utFasterAdvancementTriggersToggle = true;

            @Config.Name("[02] Ignore Triggers for Emptied Stacks")
            @Config.Comment("Ignores inventory changes when stacks are completely emptied")
            public boolean utIgnoreEmptiedStackTriggers = true;

            @Config.Name("[03] Ignore Triggers for Decreased Stacks")
            @Config.Comment("Ignores inventory changes when stacks decrease in size, but are not emptied")
            public boolean utIgnoreDecreasedStackTriggers = true;

            @Config.Name("[04] Optimize Triggers for Increased Stacks")
            @Config.Comment("Only trigger inventory changes for increased stack sizes that pass an advancement threshold")
            public boolean utOptimizeIncreasedStackTriggers = true;

            @Config.Name("[05] Faster Criterion Test")
            @Config.Comment("Check the changed stack before testing and rewrite criterion matching")
            public boolean utFasterCriterionTest = true;

            @Config.Name("[06] Initialize Container with Known Inventory")
            @Config.Comment("Add all inventory contents immediately upon opening a container")
            public boolean utInitializeContainerWithInventory = true;

            @Config.Name("[07] Compare Stack Size before Matching")
            @Config.Comment("Only match against predicates after checking the changed stack size crosses a threshold")
            public boolean utCompareSizeBeforePredicateMatch = true;
        }

        public static class EntityRadiusCheckCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Entity Radius Check Toggle")
            @Config.Comment
                ({
                    "Toggles all tweaks in this category",
                    "IMPORTANT: These tweaks are only effective if you have mod(s) that increase World.MAX_ENTITY_RADIUS!",
                    "(Lycanites Mobs, Advanced Rocketry, Immersive Railroading, etc.)"
                })
            public boolean utEntityRadiusCheckCategoryToggle = true;

            @Config.Name("[2] Reduce Search Size Toggle")
            @Config.Comment("Reduces the search size of various AABB functions for specified entity types")
            public boolean utReduceSearchSizeToggle = true;

            @Config.Name("[3] Reduce Search Size Targets")
            @Config.Comment
                ({
                    "The entity types to reduce the search size for",
                    "Syntax - modid:name"
                })
            public String[] utReduceSearchSizeTargets = new String[]
                {
                    "minecraft:item",
                    "minecraft:player"
                };

            @Config.Name("[4] Less Collisions Toggle")
            @Config.Comment("Reduces size of collision checks for most vanilla and specified entity types")
            public boolean utLessCollisionsToggle = true;

            @Config.Name("[5] Less Collisions Extra Targets")
            @Config.Comment
                ({
                    "The extra entity types to reduce the size of collision checks for",
                    "Syntax - modid:name;radius",
                    "Vanilla ids aren't allowed because they are already included",
                    "Most types should be specified with the vanilla default radius: 2.0"
                })
            public String[] utLessCollisionsExtraTargets = new String[] {};
        }
    }

    public static class WorldCategory
    {
        @Config.LangKey("cfg.universaltweaks.tweaks.world.cavegen")
        @Config.Name("Cave Generation")
        public final CaveGenCategory CAVE_GEN = new CaveGenCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.world.chunkgenlimit")
        @Config.Name("Chunk Gen Limit")
        public final ChunkGenLimitCategory CHUNK_GEN_LIMIT = new ChunkGenLimitCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.world.dimensionunload")
        @Config.Name("Dimension Unload")
        public final DimensionUnloadCategory DIMENSION_UNLOAD = new DimensionUnloadCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.world.flatbedrock")
        @Config.Name("Flat Bedrock")
        public final FlatBedrockCategory FLAT_BEDROCK = new FlatBedrockCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.world.chunks.spawn")
        @Config.Name("Spawn Chunks")
        public final SpawnChunksCategory SPAWN_CHUNKS = new SpawnChunksCategory();

        @Config.LangKey("cfg.universaltweaks.tweaks.world.voidfog")
        @Config.Name("Void Fog")
        public final VoidFogCategory VOID_FOG = new VoidFogCategory();

        @Config.RequiresMcRestart
        @Config.Name("Inhospitable Nether Roof")
        @Config.Comment("Effectively limits the Nether to its actual height and applies void damage to entities")
        public boolean utInhospitableNetherRoofToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Sea Level")
        @Config.Comment
            ({
                "Sets the default height of the overworld's sea level",
                "Supported world types: Default, Biomes O' Plenty",
                "Vanilla default is 63"
            })
        public int utSeaLevel = 63;

        @Config.RequiresMcRestart
        @Config.Name("Stronghold Enforcement")
        @Config.Comment("Enforces stronghold generation to generate all blocks, regardless of air")
        public boolean utStrongholdToggle = true;

        @Config.RequiresMcRestart
        @Config.Name("Tidy Chunk")
        @Config.Comment("Tidies newly generated chunks by removing scattered item entities")
        public boolean utTidyChunkToggle = false;

        @Config.RequiresMcRestart
        @Config.Name("Village Distance")
        @Config.Comment
            ({
                "Sets the village generation distance in chunks",
                "Vanilla default is 32"
            })
        public int utVillageDistance = 32;

        public static class CaveGenCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Cave Generation Toggle")
            @Config.Comment("Sets custom values for the vanilla cave generation")
            public boolean utCaveGenToggle = false;

            @Config.Name("[2] Cave Size")
            @Config.Comment
                ({
                    "Size of cave systems",
                    "40 for pre-1.7 generation",
                    "15 for vanilla default"
                })
            public int utCaveGenSize = 15;

            @Config.Name("[3] Cave Rarity")
            @Config.Comment
                ({
                    "Chance for generating cave systems",
                    "15 for pre-1.7 generation",
                    "7 for vanilla default"
                })
            public int utCaveGenRarity = 7;
        }

        public static class ChunkGenLimitCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Chunk Gen Limit Toggle")
            @Config.Comment("Limits maximum chunk generation per tick for improved server performance")
            public boolean utChunkGenLimitToggle = false;

            @Config.Name("[2] Ticks")
            @Config.Comment("Maximum chunks to generate per tick per dimension")
            public int utChunkGenLimitTicks = 2;

            @Config.Name("[3] Time")
            @Config.Comment("Maximum time in ms to spend generating chunks per tick per dimension")
            public int utChunkGenLimitTime = 5;

            @Config.Name("[4] Dimension List")
            @Config.Comment
                ({
                    "List of dimensions concerning limitation of chunk generation",
                    "Behavior depends on the list mode",
                    "Can be dimension name or ID"
                })
            public String[] utChunkGenLimitList = new String[] {"overworld"};

            @Config.Name("[5] Dimension List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Dimensions that don't limit chunk generation, others do",
                    "Whitelist Mode: Dimensions that limit chunk generation, others don't"
                })
            public EnumLists utChunkGenLimitListMode = EnumLists.WHITELIST;
        }

        public static class DimensionUnloadCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Dimension Unload Toggle")
            @Config.Comment("Unloads dimensions not in use to free up resources")
            public boolean utUnloaderToggle = true;

            @Config.Name("[2] Interval")
            @Config.Comment("Time (in ticks) to wait before checking dimensions")
            public int utUnloaderInterval = 600;

            @Config.Name("[3] Blacklist")
            @Config.Comment
                ({
                    "List of dimensions which should not be unloaded",
                    "Can be dimension name or ID",
                    "Uses regular expressions"
                })
            public String[] utUnloaderBlacklist = new String[]
                {
                    "0",
                    "overworld"
                };
        }

        public static class FlatBedrockCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Flat Bedrock Toggle")
            @Config.Comment("Allows height control over bedrock layer generation")
            public boolean utFlatBedrockToggle = false;

            @Config.Name("[2] Height Whitelist")
            @Config.Comment("List of allowed Y values for bedrock layer generation")
            public int[] utFlatBedrockHeightWhitelist = new int[] {0, 127, 255};
        }

        public static class SpawnChunksCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("Spawn Chunks Generation")
            @Config.Comment("Determines if overworld spawn chunks are generated during world creation")
            public boolean utSpawnChunksGenToggle = true;

            @Config.RequiresMcRestart
            @Config.Name("Spawn Chunks Loading")
            @Config.Comment("Determines if overworld spawn chunks are always kept loaded")
            public boolean utSpawnChunksLoadingToggle = true;
        }

        public static class VoidFogCategory
        {
            @Config.RequiresMcRestart
            @Config.Name("[1] Void Fog Toggle")
            @Config.Comment("Re-implements pre-1.8 void fog and void particles")
            public boolean utVoidFogToggle = false;

            @Config.Name("[2] Dimension List")
            @Config.Comment
                ({
                    "List of dimensions concerning void fog and particles",
                    "Behavior depends on the list mode",
                    "Can be dimension name or ID"
                })
            public String[] utVoidFogDimensionList = new String[] {"overworld"};

            @Config.Name("[3] Dimension List Mode")
            @Config.Comment
                ({
                    "Blacklist Mode: Dimensions that don't have void fog and particles enabled, others do",
                    "Whitelist Mode: Dimensions that have void fog and particles enabled, others don't"
                })
            public EnumLists utVoidFogDimensionListMode = EnumLists.WHITELIST;

            @Config.Name("[4] Fog In Creative/Spectator")
            @Config.Comment("Renders void fog in creative and spectator mode")
            public boolean utVoidFogCreativeSpectator = false;

            @Config.Name("[5] Fog In Superflat")
            @Config.Comment("Renders void fog in the superflat world type")
            public boolean utVoidFogSuperflat = false;

            @Config.Name("[6] Fog On Night Vision")
            @Config.Comment("Renders void fog when the player has night vision")
            public boolean utVoidFogNightVision = false;

            @Config.Name("[7] Particles In Creative/Spectator")
            @Config.Comment("Renders void particles in creative and spectator mode")
            public boolean utVoidParticlesCreativeSpectator = true;

            @Config.Name("[8] Particles In Superflat")
            @Config.Comment("Renders void particles in the superflat world type")
            public boolean utVoidParticlesSuperflat = false;

            @Config.Name("[9] Particle Spawn Y Level")
            @Config.Comment("Determines the maximum Y level of the player at which void particles are spawned")
            public int utVoidParticleSpawnYLevel = 8;

            @Config.Name("[10] Particle Spawn Iterations")
            @Config.Comment("Determines the amount of iterations for checking void particle spawns per animate tick")
            public int utVoidParticleSpawnIterations = 1000;
        }
    }

    static
    {
        ConfigAnytime.register(UTConfigTweaks.class);
        UTTimeoutManager.init();
    }

    @Mod.EventBusSubscriber(modid = UniversalTweaks.MODID)
    public static class EventHandler
    {
        @SubscribeEvent
        public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event)
        {
            if (event.getModID().equals(UniversalTweaks.MODID))
            {
                ConfigManager.sync(UniversalTweaks.MODID, Config.Type.INSTANCE);
                if (BLOCKS.ANVIL.utRepairableAnvilToggle) UTRepairableAnvil.initRepairItemsList();
                if (BLOCKS.BREAKABLE_BEDROCK.utBreakableBedrockToggle) UTBreakableBedrock.initToolList();
                if (BLOCKS.END_CRYSTAL_PLACEMENT.utEndCrystalPlacementToggle) UTEndCrystalPlacement.initBlockList();
                if (BLOCKS.PISTON.utPistonBlockBlacklistToggle) UTPistonBlockBlacklist.initBlockBlacklist();
                if (ENTITIES.utVillagerProfessionBiomeRestriction.length > 0) UTVillagerProfessionRestriction.initBiomeRestrictions();
                if (ENTITIES.VILLAGER_HARVEST.utVillagerHarvestToggle) UTVillagerHarvestUtils.initLists();
                if (MISC.ADVANCEMENT_SCREENSHOT.utAdvancementScreenshotToggle) UTAdvancementScreenshot.initAdvancementList();
                if (MISC.ARMOR_CURVE.utArmorCurveToggle) UTArmorCurve.initExpressions();
                if (MISC.INCURABLE_POTIONS.utIncurablePotionsToggle) UTIncurablePotions.initPotionList();
                if (MISC.SWING_THROUGH_GRASS.utSwingThroughGrassToggle) UTSwingThroughGrassLists.initLists();
                if (MISC.TIME_COMMAND.utTimeCommandToggle) UTTimeCommandMaps.initDimensions();
                if (PERFORMANCE.ENTITY_RADIUS_CHECK.utEntityRadiusCheckCategoryToggle)
                {
                    if (PERFORMANCE.ENTITY_RADIUS_CHECK.utReduceSearchSizeToggle) UTEntityRadiusCheck.initSearchTargets();
                    if (PERFORMANCE.ENTITY_RADIUS_CHECK.utLessCollisionsToggle) UTEntityRadiusCheck.initCollisionTargets();
                }
                if (ITEMS.utCustomRarities.length > 0) UTCustomRarity.initItemRarityMap();
                if (ITEMS.utCustomUseDurations.length > 0) UTCustomUseDuration.initItemUseMaps();
                if (ITEMS.PARRY.utParryToggle) UTParry.initProjectileList();
                if (ITEMS.USEFUL_HOES.utUsefulHoesToggle) UTUsefulHoes.initLists();
                if (WORLD.CHUNK_GEN_LIMIT.utChunkGenLimitToggle) UTChunkGenLimit.initDimensionList();
                if (WORLD.FLAT_BEDROCK.utFlatBedrockToggle) UTFlatBedrockList.initHeightWhitelist();
                if (WORLD.VOID_FOG.utVoidFogToggle) UTVoidFog.initDimensionList();
                if (UTLoadingPlugin.isClient)
                {
                    if (MISC.LOAD_SOUNDS.utLoadSoundMode != MiscCategory.LoadSoundsCategory.EnumSoundModes.NOTHING) UTLoadSound.initLists();
                    UTAutoSaveOFCompat.updateOFConfig();
                }
            }
        }
    }
}