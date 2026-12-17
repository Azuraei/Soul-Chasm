package soulchasm;

import necesse.engine.GameLoadingScreen;
import necesse.engine.journal.JournalEntry;
import necesse.engine.modLoader.annotations.ModEntry;
import necesse.engine.network.gameNetworkData.GNDItemMap;
import necesse.engine.registries.*;
import necesse.engine.sound.gameSound.GameSound;
import necesse.entity.mobs.HumanTexture;
import necesse.entity.mobs.Mob;
import necesse.entity.mobs.buffs.staticBuffs.Buff;
import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.TrinketBuff;
import necesse.gfx.GameResources;
import necesse.gfx.gameTexture.GameTexture;
import necesse.gfx.gameTexture.GameTextureSection;
import necesse.inventory.item.Item;
import necesse.inventory.item.armorItem.ArmorItem;
import necesse.inventory.item.armorItem.HelmetArmorItem;
import necesse.inventory.item.matItem.EssenceMatItem;
import necesse.inventory.item.matItem.MatItem;
import necesse.inventory.item.placeableItem.StonePlaceableItem;
import necesse.inventory.item.placeableItem.objectItem.ObjectItem;
import necesse.inventory.item.placeableItem.tileItem.GrassSeedItem;
import necesse.inventory.item.toolItem.ToolType;
import necesse.inventory.lootTable.LootTable;
import necesse.inventory.lootTable.lootItem.ChanceLootItem;
import necesse.inventory.lootTable.lootItem.LootItemList;
import necesse.inventory.lootTable.lootItem.OneOfLootItems;
import necesse.inventory.recipe.Recipe;
import necesse.inventory.recipe.Recipes;
import necesse.level.gameObject.*;
import necesse.level.gameObject.container.*;
import necesse.level.gameObject.furniture.*;
import necesse.level.gameObject.furniture.doubleBed.DoubleBedBaseObject;
import necesse.level.gameTile.PathTiledTile;
import necesse.level.gameTile.SimpleFloorTile;
import necesse.level.gameTile.SimpleTiledFloorTile;
import necesse.level.maps.biomes.Biome;
import necesse.level.maps.incursion.IncursionBiome;
import necesse.level.maps.presets.set.ChestRoomSet;
import necesse.level.maps.presets.set.WallSet;
import soulchasm.main.buffs.IdolShieldBuff;
import soulchasm.main.buffs.SoulBleedStackBuff;
import soulchasm.main.buffs.SoulFireBuff;
import soulchasm.main.buffs.SoulIdolSummonBuff;
import soulchasm.main.buffs.armorbuffs.*;
import soulchasm.main.buffs.toolbuffs.*;
import soulchasm.main.buffs.trinketbuffs.*;
import soulchasm.main.buffs.trinketbuffs.sealbuffs.*;
import soulchasm.main.incursion.SoulChasmBiome;
import soulchasm.main.incursion.SoulChasmIncursionBiome;
import soulchasm.main.incursion.SoulChasmIncursionLevel;
import soulchasm.main.incursion.haunted.HauntedIncursionModifier;
import soulchasm.main.incursion.haunted.HauntedModifierLevelEvent;
import soulchasm.main.items.CarKeys;
import soulchasm.main.items.armor.*;
import soulchasm.main.items.tools.*;
import soulchasm.main.items.trinkets.PhantomDashersTrinket;
import soulchasm.main.items.trinkets.PhantomFeatherTrinket;
import soulchasm.main.items.trinkets.PickaxeHeadTrinket;
import soulchasm.main.items.trinkets.SoulStealerTrinket;
import soulchasm.main.items.trinkets.sealtrinkets.*;
import soulchasm.main.misc.carcolorsui.CarColorContainer;
import soulchasm.main.misc.carcolorsui.CarColorContainerForm;
import soulchasm.main.misc.levelevents.HomingProjectilesEvent;
import soulchasm.main.misc.levelevents.IdolShieldVisualEvent;
import soulchasm.main.misc.levelevents.MeleeGhostSpawnEvent;
import soulchasm.main.misc.levelevents.grounderuptionevents.DragonExplosionEvent;
import soulchasm.main.misc.levelevents.grounderuptionevents.DragonGroundEruptionEvent;
import soulchasm.main.misc.levelevents.spinningspawnerevents.SpinSpawnEvent;
import soulchasm.main.misc.levelevents.spinningspawnerevents.SpinSpawnVisualEvent;
import soulchasm.main.mobs.boss.ChasmDragon;
import soulchasm.main.mobs.boss.ChasmDragonBody;
import soulchasm.main.mobs.friendly.AltarEffectEntity;
import soulchasm.main.mobs.friendly.ChasmCaveling;
import soulchasm.main.mobs.friendly.Wisp;
import soulchasm.main.mobs.hostile.*;
import soulchasm.main.mobs.summons.CarMob;
import soulchasm.main.mobs.summons.SealGhostSummon;
import soulchasm.main.mobs.summons.SoulStatueSummon;
import soulchasm.main.objects.*;
import soulchasm.main.objects.jars.BigJarObject;
import soulchasm.main.objects.jars.FireFlyJarObject;
import soulchasm.main.objects.jars.WispJarObject;
import soulchasm.main.plushies.PlushieItem;
import soulchasm.main.plushies.characters.*;
import soulchasm.main.projectiles.SoulDiscProjectile;
import soulchasm.main.projectiles.SoulHomingProjectile;
import soulchasm.main.projectiles.bossprojectiles.SoulFlamethrowerProjectile;
import soulchasm.main.projectiles.bossprojectiles.SpinnerSpikeProjectile;
import soulchasm.main.projectiles.sealprojectiles.*;
import soulchasm.main.projectiles.weaponprojectiles.*;
import soulchasm.main.tiles.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

import static necesse.engine.registries.JournalRegistry.registerJournalEntry;
import static necesse.engine.registries.ObjectRegistry.getObject;

@ModEntry
public class SoulChasm {
    // === Map Colors ===
    public static final Color chasmStoneMapColor = new Color(1, 30, 42);
    public static final Color chasmStoneLightMapColor = new Color(2, 59, 80);
    public static final Color chasmMagmaMapColor = new Color(8, 197, 246);
    public static final Color chasmCrystalMapColor = new Color(12, 106, 154);
    public static final Color chasmWoodMapColor = new Color(82, 137, 157);
    public static final Color chasmWoodFurnitureMapColor = new Color(117, 165, 183);
    public static final Color chasmGrassMapColor = new Color(93, 132, 143);
    public static final Color chasmTorchMapColor = new Color(128, 235, 255);
    public static final Color asphaltMapColor = new Color(23, 23, 23);
    public static final Color lunarTearMapColor = new Color(93, 132, 143);

    // === Tile IDs ===
    public static int chasmGrassTileID;
    public static int chasmRockTileID;
    public static int chasmFloorTileID;
    public static int chasmBrickFloorTileID;
    public static int moltenSpiritsTileID;
    public static int chasmCrackTileID;

    // === Object IDs ===
    public static int chasmRocksID;
    public static int chasmRockSmallID;
    public static int crystalizedSoulID;
    public static int chasmDebreeID;
    public static int chasmBrickWallID;
    public static int soulTreeID;
    public static int soulTreeSaplingID;
    public static int lunarTearID;
    public static int lunarTearsPathID;
    public static int chasmGrassObjectID;
    public static int bigSoulCrystalID;
    public static int soulLanternID;
    public static int chasmMonumentObjectID;
    public static int chasmCratesID;
    public static int chasmStatueObjectID;
    public static int altarSpikeObjectID;

    // === Biomes & Incursion ===
    public static Biome SOUL_CHASM_BIOME;
    public static IncursionBiome SOUL_CHASM_INCURSION_BIOME;

    // === Buffs ===
    public static TrinketBuff SOUL_STEALER_BUFF;
    public static TrinketBuff PHANTOM_FEATHER_BUFF;
    public static Buff SOUL_FIRE_BUFF;
    public static Buff SOUL_ABSORB_SHIELD_BUFF;
    public static Buff SOUL_BLEED_STACK_BUFF;
    public static Buff SOUL_SCYTHE_BUFF;
    public static Buff SOUL_DEATH_MARK_STACK_BUFF;
    public static TrinketBuff PICKAXE_HEAD_BUFF;
    public static Buff PICKAXE_HEAD_STACK_BUFF;
    public static Buff PHANTOM_DASHERS_ACTIVE_BUFF;
    public static TrinketBuff PHANTOM_DASHERS_BUFF;
    public static Buff BOOK_OF_SOULS_BUFF;
    public static Buff BOOK_OF_SOULS_OVERCHARGE_BUFF;
    public static Buff SOUL_BOW_BUFF;
    public static Buff SOUL_BOW_COOLDOWN_BUFF;
    public static Buff IDOL_SHIELD_BUFF;
    public static Buff SOUL_STATUE_BUFF;
    public static Buff SOUL_ARMOR_COOLDOWN;
    public static Buff SOUL_DISCHARGE_BUFF;
    public static Buff SOUL_DISCHARGE_SICKNESS_DEBUFF;
    public static TrinketBuff MELEE_SOUL_SEAL_BUFF;
    public static TrinketBuff SUMMON_SOUL_SEAL_BUFF;
    public static TrinketBuff MAGIC_SOUL_SEAL_BUFF;
    public static TrinketBuff RANGE_SOUL_SEAL_BUFF;
    public static TrinketBuff BALANCED_SEAL_BUFF;

    // === Key Item String IDs ===
    public static final String SOUL_ESSENCE_ID = "soulessence";
    public static final String SOUL_CORE_ID = "soulcore";
    public static final String CHASM_ROCK_ITEM_ID = "chasmrockitem";
    public static final String CRYSTALIZED_SOUL_ORE_ITEM_ID = "crystalizedsouloreitem";
    public static final String CHASM_GRASS_SEED_ITEM_ID = "chasmgrassseeditem";
    public static final String WISP_ITEM_ID = "wispitem";
    public static final String CAR_KEYS_ID = "carkeys";
    public static final String MELEE_SOUL_SEAL_ID = "meleesoulsealtrinket";
    public static final String SUMMON_SOUL_SEAL_ID = "summonsoulsealtrinket";
    public static final String MAGIC_SOUL_SEAL_ID = "magicsoulsealtrinket";
    public static final String RANGE_SOUL_SEAL_ID = "rangesoulsealtrinket";
    public static final String SOUL_SEAL_ID = "soulsealtrinket";
    public static final String BALANCED_SEAL_ID = "balancedsealtrinket";
    public static final String LUNAR_TEAR_FLOWER_HEAD_ID = "lunartearflowerhead";

    // === Containers, Textures, Sounds & Misc ===
    public static int CAR_COLOR_CONTAINER;
    public static final ArrayList<Color> carColors = new ArrayList<>();
    public static HumanTexture chasmCaveling;
    public static ChestRoomSet chasmChestRoomSet;
    public static LootTable chasmShrineLootTable;
    public static GameTexture[] carMask;
    public static GameTexture eruptionShadow;
    public static GameTexture carColorContainerIcon;
    public static GameTextureSection spinSpawnVisual;
    public static GameTextureSection particleFlamethrowerSection;
    public static GameTextureSection particleFireflySection;
    public static GameTextureSection particleWispSection;
    public static GameTextureSection particleBookSection;
    public static GameTextureSection particlePhantomBodySection;
    public static GameTextureSection particleGhostSpawnSection;
    public static GameTextureSection particleMeleeGhostParticleSection;
    public static GameTextureSection particleMonumentRingSection;
    public static GameSound plushieSqueak;

    public void init() {
        GameLoadingScreen.drawLoadingString("Loading Soul Chasm");
        this.registerTiles();
        this.registerObjects();
        this.registerBuffs();
        this.registerItems();
        this.registerMobs();
        this.registerProjectiles();
        this.registerLevelEvents();
        this.registerIncursion();
        this.registerContainers();
        this.registerPlushies();
        this.initCarColors();
    }

    private void registerTiles() {
        chasmGrassTileID = TileRegistry.registerTile("chasmgrass", new ChasmGrassTile(), 0.0F, true);
        chasmRockTileID = TileRegistry.registerTile("chasmrocktile", new ChasmRockTile(), 0.0F, true);
        chasmFloorTileID = TileRegistry.registerTile("chasmfloortile", new SimpleFloorTile("chasmfloortile", chasmStoneLightMapColor), 0.0F, true);
        chasmBrickFloorTileID = TileRegistry.registerTile("chasmbrickfloortile", new SimpleFloorTile("chasmbrickfloortile", chasmStoneLightMapColor), 2.0F, true);
        TileRegistry.registerTile("chasmtiledfloortile", new SimpleTiledFloorTile("chasmtiledfloortile", chasmStoneLightMapColor), 2.0F, true);
        TileRegistry.registerTile("soulwoodfloor", new SimpleFloorTile("soulwoodfloor", chasmWoodMapColor), 2.0F, true);
        TileRegistry.registerTile("soulwoodtiledfloor", new SimpleTiledFloorTile("soulwoodtiledfloor", chasmWoodMapColor), 2.0F, true);
        TileRegistry.registerTile("soulwoodpath", new PathTiledTile("soulwoodpath", chasmWoodMapColor), 5.0F, true);
        moltenSpiritsTileID = TileRegistry.registerTile("moltenspirits", new MoltenSpiritsTile(), 10.0F, true);
        chasmCrackTileID = TileRegistry.registerTile("chasmcracktile", new ChasmCrackTile(), 0.0F, false);
        TileRegistry.registerTile("asphalttile", new AsphaltTile(), -1.0F, true);
    }

    private void registerObjects() {
        RockObject chasmrock;
        ObjectRegistry.registerObject("chasmrock", chasmrock = new RockObject("chasmrock", chasmStoneMapColor, CHASM_ROCK_ITEM_ID), -1.0F, true);
        chasmrock.toolTier = 4;
        WallObject.registerWallObjects("chasmbrick", "chasmbrickwall", chasmrock.toolTier, chasmStoneMapColor, 2.0F, 6.0F);
        chasmBrickWallID = ObjectRegistry.getObjectID("chasmbrickwall");
        WallObject.registerWallObjects("soulwood", "soulwoodwall", 0, chasmWoodMapColor, ToolType.ALL, 2.0F, 6.0F);
        SingleRockObject.registerSurfaceRock(chasmrock, "chasmrocks", chasmStoneMapColor, -1.0F, true);
        chasmRocksID = ObjectRegistry.getObjectID("chasmrocks");
        chasmRockSmallID = ObjectRegistry.registerObject("chasmrocksmall", new SingleRockSmall(chasmrock, "chasmrocksmall", chasmStoneMapColor), -1.0F, true);
        crystalizedSoulID = ObjectRegistry.registerObject("crystalizedsoul", new RockOreObject(chasmrock, "oremask", "crystalizedsoulore", chasmCrystalMapColor, CRYSTALIZED_SOUL_ORE_ITEM_ID, 1, 2, 1), -1.0F, true);
        ObjectRegistry.registerObject("alchemyshardchasmrock", new RockOreObject(chasmrock, "oremask", "alchemyshardore", new Color(102, 0, 61), "alchemyshard", 1, 1, 1, false), -1.0F, true);
        ObjectRegistry.registerObject("upgradeshardchasmrock", new RockOreObject(chasmrock, "oremask", "upgradeshardore", new Color(0, 27, 107), "upgradeshard", 1, 1, 1, false), -1.0F, true);
        chasmDebreeID = ObjectRegistry.registerObject("chasmdebree", new ChasmDebreeObject(chasmrock, "chasmdebree", chasmStoneMapColor), 0.0F, false);
        ObjectRegistry.registerObject("chasmflametrap", new WallFlameTrapObject((WallObject) getObject("chasmbrickwall")), 50.0F, true);
        ObjectRegistry.registerObject("chasmpressureplate", new MaskedPressurePlateObject("pressureplatemask", "chasmfloortile", chasmStoneMapColor), 15.0F, true);
        soulTreeID = ObjectRegistry.registerObject("soultree", new TreeObject("soultree", "soulwoodlogitem", "soultreesapling", chasmWoodMapColor, 60, 80, 100, "soultreeleaves"), 0.0F, false);
        soulTreeSaplingID = ObjectRegistry.registerObject("soultreesapling", new TreeSaplingObject("soultreesapling", chasmWoodMapColor, "soultree", 1800, 2700, false, "chasmgrass"), 5.0F, true);
        lunarTearID = ObjectRegistry.registerObject("lunartear", new LunarTearObject(), 5.0F, true);
        FlowerPatchObject lunartearspath = new FlowerPatchObject("lunartearspath", lunarTearMapColor);
        lunartearspath.lightLevel = 30;
        lunartearspath.lightHue = 240.0F;
        lunartearspath.lightSat = 0.05F;
        lunarTearsPathID = ObjectRegistry.registerObject("lunartearspath", lunartearspath, 5.0F, true);

        TorchObject soulTorch = new TorchObject("soultorch", chasmTorchMapColor, 240F, 0.3F);
        soulTorch.flameHue = 190;
        ObjectRegistry.registerObject("soultorch", soulTorch, 1, true);

        TorchObject soulLantern = new TorchObject("soullantern", chasmTorchMapColor, 240.0F, 0.3F);
        soulLantern.flameHue = 190;
        soulLanternID = ObjectRegistry.registerObject("soullantern", soulLantern, -1.0F, true);

        chasmGrassObjectID = ObjectRegistry.registerObject("chasmgrassobject", new GrassObject("chasmgrassobject", 4), 0.0F, false);
        bigSoulCrystalID = ObjectRegistry.registerObject("bigsoulcrystal", new BigSoulCrystalObject(), 0.0F, false);
        ObjectRegistry.registerObject("bigjarobject", new BigJarObject(), -1.0F, true);
        ObjectRegistry.registerObject("wispjarobject", new WispJarObject(), 0.0F, false);
        ObjectRegistry.registerObject("fireflyjarobject", new FireFlyJarObject(), 0.0F, false);
        chasmMonumentObjectID = ObjectRegistry.registerObject("chasmmonumentobject", new ChasmMonumentObject(), 50.0F, true);
        ObjectRegistry.registerObject("oldbarrel", new InventoryObject("oldbarrel", 20, new Rectangle(8, 4, 16, 16), ToolType.PICKAXE, chasmWoodFurnitureMapColor), 10.0F, true);
        chasmCratesID = ObjectRegistry.registerObject("chasmcrates", new RandomCrateObject("chasmcrates"), 0.0F, false);
        chasmStatueObjectID = ObjectRegistry.registerObject("chasmstatueobject", new ChasmStatueObject(), 50.0F, true);
        ObjectRegistry.registerObject("chasmmagestatueobject", new ChasmMageStatueObject(), -1.0F, true);
        altarSpikeObjectID = ObjectRegistry.registerObject("altarspikeobject", new AltarSpikeObject(), 0.0F, false);

        TikiTorchObject soulTikiTorch = new TikiTorchObject();
        soulTikiTorch.flameHue = 190;
        soulTikiTorch.lightLevel = 130;
        soulTikiTorch.lightHue = 240F;
        soulTikiTorch.lightSat = 0.3F;
        soulTikiTorch.mapColor = chasmTorchMapColor;
        ObjectRegistry.registerObject("soultikitorchobject", soulTikiTorch, -1.0F, true);

        ObjectRegistry.registerObject("chasmchest", new StorageBoxInventoryObject("chasmchest", 40, chasmStoneMapColor), 10.0F, true);
        registerFurnitureSet("soulwood", chasmWoodFurnitureMapColor, 60.0F, 0.3F);
    }

    private void registerBuffs() {
        SOUL_STEALER_BUFF = BuffRegistry.registerBuff("soulstealerbuff", new SoulStealerBuff());
        PHANTOM_FEATHER_BUFF = BuffRegistry.registerBuff("phantomfeatherbuff", new PhantomFeatherBuff());
        SOUL_FIRE_BUFF = BuffRegistry.registerBuff("soulfirebuff", new SoulFireBuff());
        SOUL_ABSORB_SHIELD_BUFF = BuffRegistry.registerBuff("soulabsorbshieldbuff", new SoulAbsorbShieldBuff());
        BuffRegistry.registerBuff("soulsealfollowerbuff", new SoulSealFollowerBuff());
        SOUL_BLEED_STACK_BUFF = BuffRegistry.registerBuff("soulbleedstackbuff", new SoulBleedStackBuff());
        SOUL_SCYTHE_BUFF = BuffRegistry.registerBuff("soulscythebuff", new SoulScytheBuff());
        SOUL_DEATH_MARK_STACK_BUFF = BuffRegistry.registerBuff("souldeathmarkstackbuff", new SoulDeathMarkStackBuff());
        PICKAXE_HEAD_BUFF = BuffRegistry.registerBuff("pickaxeheadbuff", new PickaxeHeadBuff());
        PICKAXE_HEAD_STACK_BUFF = BuffRegistry.registerBuff("pickaxeheadstackbuff", new PickaxeHeadStackBuff());
        PHANTOM_DASHERS_ACTIVE_BUFF = BuffRegistry.registerBuff("phantomdashersactivebuff", new PhantomDashersActiveBuff());
        PHANTOM_DASHERS_BUFF = BuffRegistry.registerBuff("phantomdashersbuff", new PhantomDashersBuff());
        BOOK_OF_SOULS_BUFF = BuffRegistry.registerBuff("bookofsoulbuff", new BookOfSoulsBuff());
        BOOK_OF_SOULS_OVERCHARGE_BUFF = BuffRegistry.registerBuff("soulofsoulsoverchargebuff", new BookOfSoulsOverchargeBuff());
        SOUL_BOW_BUFF = BuffRegistry.registerBuff("soulbowbuff", new SoulBowBuff());
        SOUL_BOW_COOLDOWN_BUFF = BuffRegistry.registerBuff("soulbowcooldownbuff", new SoulBowCooldownBuff());
        IDOL_SHIELD_BUFF = BuffRegistry.registerBuff("idolshieldbuff", new IdolShieldBuff());
        SOUL_STATUE_BUFF = BuffRegistry.registerBuff("soulstatuebuff", new SoulIdolSummonBuff());

        // Armor
        BuffRegistry.registerBuff("soularmorhelmetsetbonus", new SoulArmorHelmetSetBonus());
        BuffRegistry.registerBuff("soularmorhoodsetbonus", new SoulArmorHoodSetBonus());
        BuffRegistry.registerBuff("soularmorcrownsetbonus", new SoulArmorCrownSetBonus());
        BuffRegistry.registerBuff("soularmorhatsetbonus", new SoulArmorHatSetBonus());
        SOUL_ARMOR_COOLDOWN = BuffRegistry.registerBuff("soularmorcooldown", new SoulArmorCooldown());
        SOUL_DISCHARGE_BUFF = BuffRegistry.registerBuff("souldischargebuff", new SoulDischargeBuff());
        SOUL_DISCHARGE_SICKNESS_DEBUFF = BuffRegistry.registerBuff("souldischargesicknessdebuff", new SoulDischargeSicknessDebuff());

        // Seal
        MELEE_SOUL_SEAL_BUFF = BuffRegistry.registerBuff("meleesoulsealbuff", new MeleeSoulSealBuff());
        SUMMON_SOUL_SEAL_BUFF = BuffRegistry.registerBuff("summonsoulsealbuff", new SummonSoulSealBuff());
        MAGIC_SOUL_SEAL_BUFF = BuffRegistry.registerBuff("magicsoulsealbuff", new MagicSoulSealBuff());
        RANGE_SOUL_SEAL_BUFF = BuffRegistry.registerBuff("rangesoulsealbuff", new RangeSoulSealBuff());
        BALANCED_SEAL_BUFF = BuffRegistry.registerBuff("balancedsealbuff", new BalancedSealBuff());
    }

    private void registerItems() {
        // Materials & Misc
        ItemRegistry.registerItem(SOUL_ESSENCE_ID, new EssenceMatItem(250, Item.Rarity.EPIC, 2), 30.0F, true);
        ItemRegistry.registerItem(SOUL_CORE_ID, new MatItem(250, Item.Rarity.UNCOMMON), 15, true);
        ItemRegistry.registerItem(CHASM_ROCK_ITEM_ID, new StonePlaceableItem(5000), 0.1F, true);
        ItemRegistry.registerItem(CRYSTALIZED_SOUL_ORE_ITEM_ID, new MatItem(500, Item.Rarity.UNCOMMON), 10.0F, true);
        ItemRegistry.registerItem("soulmetalbar", new MatItem(250, Item.Rarity.UNCOMMON), -1.0F, true);
        ItemRegistry.registerItem("soulwoodlogitem", (new MatItem(500, "anylog")).setItemCategory("materials", "logs"), 2.0F, true);
        ItemRegistry.registerItem(CHASM_GRASS_SEED_ITEM_ID, new GrassSeedItem("chasmgrass"), 2.0F, true);
        ItemRegistry.registerItem(WISP_ITEM_ID, new MatItem(500, Item.Rarity.UNCOMMON, "glowingbugs"), 1.0F, true);
        ItemRegistry.registerItem("fireflyjar", new ObjectItem(getObject("fireflyjarobject")), -1.0F, true);
        ItemRegistry.registerItem("wispjar", new ObjectItem(getObject("wispjarobject")), -1.0F, true);
        ItemRegistry.registerItem(CAR_KEYS_ID, new CarKeys(), 2000, true);

        // Trinkets
        ItemRegistry.registerItem("phantomfeathertrinket", new PhantomFeatherTrinket(), 500, true);
        ItemRegistry.registerItem("soulstealertrinket", new SoulStealerTrinket(), 500, true);
        ItemRegistry.registerItem("pickaxeheadtrinket", new PickaxeHeadTrinket(), 500, true);
        ItemRegistry.registerItem("soulabsorbshield", new SoulbreakerShield(), 750, true);
        ItemRegistry.registerItem("phantomdasherstrinket", new PhantomDashersTrinket(), 750, true);

        // Weapons
        ItemRegistry.registerItem("soulscythe", new SoulReaper(), 2000, true);
        ItemRegistry.registerItem("soulmetalbow", new PhantasmBow(), -1.0F, true);
        ItemRegistry.registerItem("soulmetalsword", new SoulfurySword(), -1.0F, true);
        ItemRegistry.registerItem("soulmetalspear", new CursedTrident(), -1.0F, true);
        ItemRegistry.registerItem("soulmetalrevolver", new SoultakerGun(), -1.0F, true);
        ItemRegistry.registerItem("bookofsouls", new BookOfSouls(), -1.0F, true);
        ItemRegistry.registerItem("idolsummon", new SoulIdolSummon(), -1.0F, true);

        // Armor
        ItemRegistry.registerItem("soularmorboots", new SoulsteelBoots(), -1.0F, true);
        ItemRegistry.registerItem("soularmorchestplate", new SoulsteelChestplate(), -1.0F, true);
        ItemRegistry.registerItem("soularmorcrown", new SoulsteelCrown(), -1.0F, true);
        ItemRegistry.registerItem("soularmorhelmet", new SoulsteelHelmet(), -1.0F, true);
        ItemRegistry.registerItem("soularmorhood", new SoulsteelHood(), -1.0F, true);
        ItemRegistry.registerItem("soularmorhat", new SoulsteelHat(), -1.0F, true);

        // Seal
        ItemRegistry.registerItem(MELEE_SOUL_SEAL_ID, new MeleeSoulSealTrinket(), 200, true);
        ItemRegistry.registerItem(SUMMON_SOUL_SEAL_ID, new SummonSoulSealTrinket(), 200, true);
        ItemRegistry.registerItem(MAGIC_SOUL_SEAL_ID, new MagicSoulSealTrinket(), 200, true);
        ItemRegistry.registerItem(RANGE_SOUL_SEAL_ID, new RangeSoulSealTrinket(), 200, true);
        ItemRegistry.registerItem(SOUL_SEAL_ID, new SoulSealTrinket(), -1.0F, true);
        ItemRegistry.registerItem(BALANCED_SEAL_ID, new BalancedSealTrinket(), -1.0F, true);

        // Vanity
        ItemRegistry.registerItem(LUNAR_TEAR_FLOWER_HEAD_ID, new HelmetArmorItem(0, null, 0, Item.Rarity.RARE, "lunartearflowerhead", null).hairDrawMode(ArmorItem.HairDrawMode.OVER_HAIR), 50.0F, true);
        ItemRegistry.registerItem("tobeblindfold", new HelmetArmorItem(0, null, 0, Item.Rarity.EPIC, "tobeblindfold", null).hairDrawMode(ArmorItem.HairDrawMode.UNDER_HAIR), 250.0F, true);
    }

    private void registerMobs() {
        MobRegistry.registerMob("chasmdragon", ChasmDragon.class, true, true);
        MobRegistry.registerMob("chasmdragonbody", ChasmDragonBody.class, false, true);

        // Hostile
        MobRegistry.registerMob("chasmlostsoul", ChasmLostSoul.class, true);
        MobRegistry.registerMob("chasmwarriorstatue", ChasmWarriorStatue.class, true);
        MobRegistry.registerMob("chasmmagestatue", ChasmMageStatue.class, true);
        MobRegistry.registerMob("chasmmage", ChasmMage.class, true);
        MobRegistry.registerMob("lessersoul", LesserSoul.class, false);

        // Friendly
        MobRegistry.registerMob("wisp", Wisp.class, false);
        MobRegistry.registerMob("chasmcaveling", ChasmCaveling.class, true);
        MobRegistry.registerMob("carmob", CarMob.class, false);
        MobRegistry.registerMob("sealghostsummon", SealGhostSummon.class, false);
        MobRegistry.registerMob("soulstatuesummon", SoulStatueSummon.class, false);
        MobRegistry.registerMob("altareffectentity", AltarEffectEntity.class, false);
    }

    private void registerProjectiles() {
        ProjectileRegistry.registerProjectile("soulwaveprojectile", SoulWaveProjectile.class, "soulwaveprojectile", null);
        ProjectileRegistry.registerProjectile("soularrowprojectile", SoulArrowProjectile.class, "soularrowprojectile", null);
        ProjectileRegistry.registerProjectile("soulhomingprojectile", SoulHomingProjectile.class, "soulhomingprojectile", null);
        ProjectileRegistry.registerProjectile("soulmissileprojectile", SoulMissileProjectile.class, "soulmissileprojectile", null);
        ProjectileRegistry.registerProjectile("soulflamethrower", SoulFlamethrowerProjectile.class, null, null);
        ProjectileRegistry.registerProjectile("soulspearprojectile", SoulSpearProjectile.class, "soulspearprojectile", null);
        ProjectileRegistry.registerProjectile("spiritswordprojectile", SoulSwordProjectile.class, "spiritswordprojectile", null);
        ProjectileRegistry.registerProjectile("soulrevolverprojectile", SoulRevolverProjectile.class, null, null);
        ProjectileRegistry.registerProjectile("soulbigbulletprojectile", SoulBigBulletProjectile.class, null, null);
        ProjectileRegistry.registerProjectile("soulboomerangprojectile", SoulBoomerangProjectile.class, "soulboomerangprojectile", null);
        ProjectileRegistry.registerProjectile("soulpointywaveprojectile", SoulPointyWaveProjectile.class, "soulpointywaveprojectile", null);
        ProjectileRegistry.registerProjectile("spinspawnspikeprojectile", SpinnerSpikeProjectile.class, "spinspawnspikeprojectile", null);
        ProjectileRegistry.registerProjectile("bookofsoulsmainprojectile", BookOfSoulsProjectile.class, "bookofsoulsmainprojectile", null);
        ProjectileRegistry.registerProjectile("bookofsoulssmallprojectile", BookOfSoulsSmallProjectile.class, "soulmissileprojectile", null);
        ProjectileRegistry.registerProjectile("soulscytheprojectile", SoulScytheProjectile.class, "soulscytheprojectile", null);
        ProjectileRegistry.registerProjectile("soulscythesmallprojectile", SoulScytheSmallProjectile.class, "soulscythesmallprojectile", null);
        ProjectileRegistry.registerProjectile("souldiscprojectile", SoulDiscProjectile.class, "soulboomerangprojectile", null);
    }

    private void registerLevelEvents() {
        LevelEventRegistry.registerEvent("dragongrounderuptionevent", DragonGroundEruptionEvent.class);
        LevelEventRegistry.registerEvent("dragonexplosionevent", DragonExplosionEvent.class);
        LevelEventRegistry.registerEvent("spinspawnevent", SpinSpawnEvent.class);
        LevelEventRegistry.registerEvent("spinspawnvisualevent", SpinSpawnVisualEvent.class);
        LevelEventRegistry.registerEvent("idolshieldvisualevent", IdolShieldVisualEvent.class);
        LevelEventRegistry.registerEvent("meleeghostspawnevent", MeleeGhostSpawnEvent.class);
        LevelEventRegistry.registerEvent("hauntedmodifierlevelevent", HauntedModifierLevelEvent.class);
        LevelEventRegistry.registerEvent("homingprojectileslevelevent", HomingProjectilesEvent.class);
    }

    private void registerIncursion() {
        SOUL_CHASM_BIOME = BiomeRegistry.registerBiome("soulchasm", new SoulChasmBiome(), false);
        SOUL_CHASM_INCURSION_BIOME = IncursionBiomeRegistry.registerBiome("soulchasm", new SoulChasmIncursionBiome(), 2);
        LevelRegistry.registerLevel("soulchasmincursion", SoulChasmIncursionLevel.class);
        UniqueIncursionModifierRegistry.registerUniqueModifier("haunted", new HauntedIncursionModifier());

        JournalEntry soulChasmIncursion = registerJournalEntry("soulchasmincursion", new JournalEntry(SOUL_CHASM_BIOME, SOUL_CHASM_INCURSION_BIOME));
        soulChasmIncursion.addBiomeLootEntry(CRYSTALIZED_SOUL_ORE_ITEM_ID, "alchemyshard", "upgradeshard", CHASM_ROCK_ITEM_ID, "soulwoodlogitem");
        soulChasmIncursion.addMobEntries("chasmlostsoul", "chasmmage", "chasmmagestatue", "chasmwarriorstatue", "chasmdragon");
    }

    private void registerContainers() {
        CAR_COLOR_CONTAINER = ContainerRegistry.registerContainer(
                (client, uniqueSeed, content) -> new CarColorContainerForm(client, new CarColorContainer(client.getClient(), uniqueSeed, content)),
                (client, uniqueSeed, content, serverObject) -> new CarColorContainer(client, uniqueSeed, content)
        );
    }

    private void registerPlushies() {
        registerPlushie("v1", V1Plushie.class, true);
        registerPlushie("fair", FairPlushie.class, false);
        registerPlushie("argemia", ArgemiaPlushie.class, true);
        registerPlushie("fumo", FumoPlushie.class, false);
        registerPlushie("dev", DevPlushie.class, true);
        registerPlushie("shark", SharkPlushie.class, false);
        registerPlushie("rock", RockPlushie.class, false);
    }

    private void initCarColors() {
        Collections.addAll(
                carColors,
                new Color(210, 0, 0),
                new Color(210, 91, 0),
                new Color(210, 191, 0),
                new Color(11, 210, 0),
                new Color(0, 207, 210),
                new Color(0, 81, 210),
                new Color(210, 0, 210),
                new Color(165, 0, 210),
                new Color(210, 210, 210),
                new Color(105, 105, 105),
                new Color(36, 36, 36)
        );
    }

    private void registerPlushie(String id, Class<? extends Mob> mobClass, boolean addTooltip) {
        String mobID = id + "plushie";
        String itemID = mobID + "item";
        MobRegistry.registerMob(mobID, mobClass, false);
        ItemRegistry.registerItem(itemID, new PlushieItem(mobID, addTooltip, true), 500.0F, true);
    }

    private void registerFurnitureSet(String setID, Color mapColor, float lightHue, float lightSat) {
        BathtubObject.registerBathtub(setID + "bathtub", setID + "bathtub", mapColor, -1.0F);
        BedObject.registerBed(setID + "bed", setID + "bed", mapColor, -1.0F);
        DoubleBedBaseObject.registerDoubleBed(setID + "doublebed", setID + "doublebed", mapColor, -1.0F);
        BenchObject.registerBench(setID + "bench", setID + "bench", mapColor, -1.0F);
        DinnerTableObject.registerDinnerTable(setID + "dinnertable", setID + "dinnertable", mapColor, -1.0F);
        ObjectRegistry.registerObject(setID + "bookshelf", new BookshelfObject(setID + "bookshelf", mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "cabinet", new CabinetObject(setID + "cabinet", mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "chair", new ChairObject(setID + "chair", mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "chest", new StorageBoxInventoryObject(setID + "chest", 40, mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "clock", new ClockObject(setID + "clock", mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "desk", new DeskObject(setID + "desk", mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "display", new DisplayStandObject(setID + "display", ToolType.PICKAXE, mapColor, 32), -1.0F, true);
        ObjectRegistry.registerObject(setID + "dresser", new DresserObject(setID + "dresser", mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "modulartable", new ModularTableObject(setID + "modulartable", mapColor), -1.0F, true);
        ObjectRegistry.registerObject(setID + "toilet", new ToiletObject(setID + "toilet", mapColor), -1.0F, true);
        CandelabraObject candelabra = new CandelabraObject(setID + "candelabra", mapColor, lightHue, lightSat);
        ObjectRegistry.registerObject(setID + "candelabra", candelabra, -1.0F, true);
        int fenceID = ObjectRegistry.registerObject(setID + "fence", new FenceObject(setID + "fence", mapColor, 12, 10, -24), -1.0F, true);
        FenceGateObject.registerGatePair(fenceID, setID + "fencegate", setID + "fencegate", mapColor, 12, 10, -1.0F);
    }

    public void initResources() {
        // Plushie Textures
        V1Plushie.gameTexture = GameTexture.fromFile("mobs/plushies/v1plushie");
        FairPlushie.gameTexture = GameTexture.fromFile("mobs/plushies/fairplushie");
        ArgemiaPlushie.gameTexture = GameTexture.fromFile("mobs/plushies/argemiaplushie");
        FumoPlushie.gameTexture = GameTexture.fromFile("mobs/plushies/fumoplushie");
        DevPlushie.gameTexture = GameTexture.fromFile("mobs/plushies/devplushie");
        SharkPlushie.gameTexture = GameTexture.fromFile("mobs/plushies/sharkplushie");
        RockPlushie.gameTexture = GameTexture.fromFile("mobs/plushies/rockplushie");

        // Car Textures
        CarMob.texture_body = GameTexture.fromFile("mobs/car_body");
        CarMob.texture_top = GameTexture.fromFile("mobs/car_top");
        CarMob.texture_mask = GameTexture.fromFile("mobs/car_top_mask");

        // Hostile Textures
        ChasmLostSoul.texture = GameTexture.fromFile("mobs/lostsoul");
        ChasmWarriorStatue.texture = GameTexture.fromFile("mobs/chasmwarriorstatue");
        ChasmMageStatue.texture = GameTexture.fromFile("mobs/chasmmagestatue");
        ChasmMage.texture = new HumanTexture(GameTexture.fromFile("mobs/chasmmage"), null, null);
        LesserSoul.texture = GameTexture.fromFile("mobs/lostsoul");

        // Friendly Textures
        Wisp.texture = GameTexture.fromFile("mobs/wisp");
        SoulStatueSummon.texture = GameTexture.fromFile("mobs/soulstatuesummon");
        SoulStatueSummon.texture_ring = GameTexture.fromFile("particles/soulstatuering");
        chasmCaveling = new HumanTexture(
                GameTexture.fromFile("mobs/chasmcaveling"),
                GameTexture.fromFile("mobs/chasmcavelingarms_front"),
                GameTexture.fromFile("mobs/chasmcavelingarms_back")
        );
        SealGhostSummon.texture = GameTexture.fromFile("mobs/sealghostsummon");

        // Boss Textures
        ChasmDragon.texture = GameTexture.fromFile("mobs/chasmdragon");
        ChasmDragonBody.texture = GameTexture.fromFile("mobs/chasmdragon");

        // Misc & Particle Sections
        AltarEffectEntity.texture_ball = GameTexture.fromFile("particles/altarball");
        eruptionShadow = GameTexture.fromFile("particles/dragongrounderuption_shadow");

        spinSpawnVisual = generateTextureSection("particles/spinspawnvisual");
        particleGhostSpawnSection = generateTextureSection("particles/meleeghostspawnparticle");
        particleFlamethrowerSection = generateTextureSection("particles/soulfiresparks");
        particleFireflySection = generateTextureSection("particles/fireflyparticle");
        particleWispSection = generateTextureSection("particles/wispparticle");
        particleBookSection = generateTextureSection("particles/bookparticle");
        particlePhantomBodySection = generateTextureSection("particles/phantombody");
        particleMeleeGhostParticleSection = generateTextureSection("particles/meleeghostparticle");
        particleMonumentRingSection = generateTextureSection("particles/soulmonumentring");

        // Car Mask & UI
        GameTexture carMaskSprites = GameTexture.fromFile("mobs/car_mask");
        int carSprites = carMaskSprites.getHeight() / 64;
        carMask = new GameTexture[carSprites];
        for (int i = 0; i < carSprites; ++i) {
            carMask[i] = new GameTexture(carMaskSprites, 0, i, 64);
        }
        carColorContainerIcon = GameTexture.fromFile("ui/paint_bucket");

        // Sounds
        plushieSqueak = GameSound.fromFile("plushie_squeak");
    }

    public GameTextureSection generateTextureSection(String texturePath) {
        GameTexture gameTexture = GameTexture.fromFile(texturePath);
        return GameResources.particlesTextureGenerator.addTexture(gameTexture);
    }

    public void registerModRecipes(ArrayList<Recipe> recipes) {
        for (Recipe recipe : recipes) {
            Recipes.registerModRecipe(recipe);
        }
    }

    public void postInit() {
        chasmChestRoomSet = new ChestRoomSet("chasmfloortiles", "chasmpressureplate", new WallSet("chasmbrick"), null, null, "chasmflametrap");
        chasmShrineLootTable = new LootTable(new LootItemList(new OneOfLootItems(
                new ChanceLootItem(0.8F, "phantomfeathertrinket"),
                new ChanceLootItem(0.8F, "soulstealertrinket"),
                new ChanceLootItem(0.8F, "pickaxeheadtrinket"),
                new ChanceLootItem(0.2F, "soulmetalsword"),
                new ChanceLootItem(0.05F, CAR_KEYS_ID)
        )));
        this.registerRecipes();
    }

    private void registerRecipes() {
        ArrayList<Recipe> modRecipes = new ArrayList<>();
        modRecipes.add(new Recipe("soulmetalbar", 1, RecipeTechRegistry.FORGE, Recipes.ingredientsFromScript("{{" + CRYSTALIZED_SOUL_ORE_ITEM_ID + ", 4}}")));
        modRecipes.add(new Recipe(SOUL_ESSENCE_ID, 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{anytier2essence, 2}}")));
        modRecipes.add(new Recipe("soulmetalsword", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_ESSENCE_ID + ", 5}, {soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 5}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soulmetalspear", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_ESSENCE_ID + ", 5}, {soulmetalbar, 16}, {" + SOUL_CORE_ID + ", 5}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soulmetalrevolver", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_ESSENCE_ID + ", 5}, {handgun, 1}, {soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 5}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soulmetalbow", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_ESSENCE_ID + ", 5}, {soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 5}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("bookofsouls", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_ESSENCE_ID + ", 5}, {book, 3}, {soulmetalbar, 4}, {" + SOUL_CORE_ID + ", 12}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("idolsummon", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_ESSENCE_ID + ", 6}, {soulmetalbar, 10}, {" + SOUL_CORE_ID + ", 12}}")));
        modRecipes.add(new Recipe("soularmorhelmet", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 20}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soularmorhood", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 20}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soularmorhat", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 20}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soularmorcrown", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 20}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soularmorchestplate", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{soulmetalbar, 16}, {" + SOUL_CORE_ID + ", 30}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soularmorboots", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{soulmetalbar, 8}, {" + SOUL_CORE_ID + ", 15}}"), false, (new GNDItemMap()).setInt("upgradeLevel", 100)));
        modRecipes.add(new Recipe("soulabsorbshield", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_ESSENCE_ID + ", 5}, {soulmetalbar, 12}, {" + SOUL_CORE_ID + ", 8}}")));
        modRecipes.add(new Recipe(SOUL_SEAL_ID, 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + MELEE_SOUL_SEAL_ID + ", 1}, {" + RANGE_SOUL_SEAL_ID + ", 1}, {" + MAGIC_SOUL_SEAL_ID + ", 1}, {" + SUMMON_SOUL_SEAL_ID + ", 1}, {" + SOUL_ESSENCE_ID + ", 5}, {" + SOUL_CORE_ID + ", 20}}")));
        modRecipes.add(new Recipe(BALANCED_SEAL_ID, 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{" + SOUL_SEAL_ID + ", 1}, {balancedfoci, 1}, {" + SOUL_ESSENCE_ID + ", 5}, {soulmetalbar, 5}, {" + SOUL_CORE_ID + ", 20}}")));
        modRecipes.add(new Recipe("phantomdasherstrinket", 1, RecipeTechRegistry.FALLEN_ANVIL, Recipes.ingredientsFromScript("{{zephyrboots, 1}, {" + SOUL_ESSENCE_ID + ", 4}, {" + SOUL_CORE_ID + ", 8}}")));
        modRecipes.add(new Recipe("asphalttile", 100, RecipeTechRegistry.ALCHEMY, Recipes.ingredientsFromScript("{{anystone, 100}, {speedpotion, 2}}")));
        modRecipes.add(new Recipe("bigjarobject", 1, RecipeTechRegistry.WORKSTATION, Recipes.ingredientsFromScript("{{glass, 2}}")));
        modRecipes.add(new Recipe("fireflyjar", 1, RecipeTechRegistry.WORKSTATION, Recipes.ingredientsFromScript("{{fireflygreen, 3}, {bigjarobject, 1}}")));
        modRecipes.add(new Recipe("wispjar", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + WISP_ITEM_ID + ", 3}, {bigjarobject, 1}}")));
        modRecipes.add(new Recipe("soultorch", 8, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + SOUL_CORE_ID + ", 1}, {soulwoodlogitem, 1}}")));
        modRecipes.add(new Recipe("soultikitorchobject", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{soultorch, 1}, {soulwoodlogitem, 1}}")));
        modRecipes.add(new Recipe("soullantern", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{soulmetalbar, 3}, {soultorch, 1}}")));
        modRecipes.add(new Recipe("soulwoodwall", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{soulwoodlogitem, 2}}")));
        modRecipes.add(new Recipe("soulwooddoor", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{soulwoodlogitem, 4}}")));
        modRecipes.add(new Recipe("soulwoodfloor", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{soulwoodlogitem, 1}}")));
        modRecipes.add(new Recipe("soulwoodpath", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{soulwoodlogitem, 1}}")));
        modRecipes.add(new Recipe("soulwoodtiledfloor", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{soulwoodlogitem, 2}}")));
        modRecipes.add(new Recipe("chasmbrickdoor", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 15}}")));
        modRecipes.add(new Recipe("chasmbrickwall", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 5}}")));
        modRecipes.add(new Recipe("chasmfloortile", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 1}}")));
        modRecipes.add(new Recipe("chasmbrickfloortile", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 1}}")));
        modRecipes.add(new Recipe("chasmtiledfloortile", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 1}}")));
        modRecipes.add(new Recipe("chasmpressureplate", 1, RecipeTechRegistry.FALLEN_WORKSTATION, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 1}}")));
        modRecipes.add(new Recipe("chasmrock", 1, RecipeTechRegistry.LANDSCAPING, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 4}}")));
        modRecipes.add(new Recipe("crystalizedsoul", 1, RecipeTechRegistry.LANDSCAPING, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 4}, {" + CRYSTALIZED_SOUL_ORE_ITEM_ID + ", 1}}")));
        modRecipes.add(new Recipe("upgradeshardchasmrock", 1, RecipeTechRegistry.LANDSCAPING, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 4}, {upgradeshard, 1}}")));
        modRecipes.add(new Recipe("alchemyshardchasmrock", 1, RecipeTechRegistry.LANDSCAPING, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 4}, {alchemyshard, 1}}")));
        modRecipes.add(new Recipe("chasmrocksmall", 1, RecipeTechRegistry.LANDSCAPING, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 20}}")));
        modRecipes.add(new Recipe("chasmrocks", 1, RecipeTechRegistry.LANDSCAPING, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 30}}")));
        modRecipes.add(new Recipe("chasmmagestatueobject", 1, RecipeTechRegistry.LANDSCAPING, Recipes.ingredientsFromScript("{{" + CHASM_ROCK_ITEM_ID + ", 50}}")));
        modRecipes.add(new Recipe("soulwoodbathtub", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 12}}")));
        modRecipes.add(new Recipe("soulwoodbed", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 10}, {wool, 10}}")));
        modRecipes.add(new Recipe("soulwooddoublebed", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 20}, {wool, 20}}")));
        modRecipes.add(new Recipe("soulwoodbench", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 10}}")));
        modRecipes.add(new Recipe("soulwooddinnertable", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 16}}")));
        modRecipes.add(new Recipe("soulwoodbookshelf", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 10}}")));
        modRecipes.add(new Recipe("soulwoodcabinet", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 10}}")));
        modRecipes.add(new Recipe("soulwoodchair", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 4}}")));
        modRecipes.add(new Recipe("soulwoodchest", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 8}}")));
        modRecipes.add(new Recipe("soulwoodclock", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 8}, {ironbar, 2}}")));
        modRecipes.add(new Recipe("soulwooddesk", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 8}}")));
        modRecipes.add(new Recipe("soulwooddisplay", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 10}}")));
        modRecipes.add(new Recipe("soulwooddresser", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 8}}")));
        modRecipes.add(new Recipe("soulwoodmodulartable", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 8}}")));
        modRecipes.add(new Recipe("soulwoodtoilet", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 6}}")));
        modRecipes.add(new Recipe("soulwoodcandelabra", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 6}, {torch, 3}}")));
        modRecipes.add(new Recipe("soulwoodfencegate", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 4}}")));
        modRecipes.add(new Recipe("soulwoodfence", 1, RecipeTechRegistry.CARPENTER, Recipes.ingredientsFromScript("{{soulwoodlogitem, 2}}")));
        registerModRecipes(modRecipes);
    }
}
