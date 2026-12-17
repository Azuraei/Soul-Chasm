# Soul Chasm — Codebase Cleanup & Refactoring Proposal

> **Hard Constraint:** All registration IDs for items, objects, tiles, mobs, buffs, projectiles, level events, biomes, incursion biomes, incursion levels, incursion modifiers, and journal entries **must remain intact** to preserve save/world parity and prevent player progress loss. Every item below preserves existing registration IDs.

---

## 1. Localization (`.lang`) Audit & Fixes

### 1.1 Broken / Mismatched Keys in `en.lang` (and all other `.lang` files)
* **`[mob]lostsoul` → `[mob]chasmlostsoul`**
  * `SoulChasm.java:270` registers the mob as `"chasmlostsoul"` (`ChasmLostSoul.class`), and `ChasmLostSoul` does not override `getLocalization()`.
  * All 10 `.lang` files currently define `lostsoul=...` instead of `chasmlostsoul=...`, causing the mob to fall back to an untranslated key in-game.
  * **Proposal:** Rename `[mob]lostsoul` to `[mob]chasmlostsoul` across all 10 `.lang` files.
* **`[object]chasmbrickwalltrap` vs `[object]chasmflametrap`**
  * `SoulChasm.java:163` registers `"chasmflametrap"`.
  * `en.lang`, `kr.lang`, and `zh-CN.lang` have `[object]chasmbrickwalltrap=...`, whereas `es.lang`, `fr.lang`, `it.lang`, `ja.lang`, `ru.lang`, `tr.lang`, and `zh-TW.lang` have `[object]chasmflametrap=...`.
  * **Proposal:** Verify in-game which key `WallFlameTrapObject` resolves to (`chasmflametrap` vs `chasmbrickwalltrap`) and standardize all 10 `.lang` files to that key.
  * My note: Here is how official en.lang does this ->  deepswampstonewalltrap=Deep Swamp Stone <trap>
                                                        deepsandstonewalltrap=Deep Sandstone <trap>
                                                        spidercastlewalltrap=Spider Castle Wall <trap>
                                                        arrowtrap=Arrow Trap
                                                        flametrap=Flame Trap

### 1.2 Missing Keys Across Non-English `.lang` Files
* **`[itemtooltip]rockplushie` & `[itemtooltip]sharkplushie`**
  * Present in `en.lang` (lines 139–140), `fr.lang`, `kr.lang`, and `zh-CN.lang`.
  * **Missing** in `es.lang`, `it.lang`, `ja.lang`, `ru.lang`, `tr.lang`, and `zh-TW.lang`.
  * **Proposal:** Add localized translations for `rockplushie` and `sharkplushie` under `[itemtooltip]` in those 6 files.
  * My note: In other languages use en translations

### 1.3 Outdated / Unused / Redundant Keys
* **`[item]fireflyitem` & `[mob]firefly`** (present in all 10 `.lang` files)
  * Leftover from before Necesse added vanilla fireflies (`SoulChasm.java:459` uses vanilla `fireflygreen` in the `fireflyjar` recipe). Neither key is registered in `SoulChasm.java`.
  * **Proposal:** Remove `[item]fireflyitem` and `[mob]firefly` from all `.lang` files.
* **`[itemtooltip]soulsealfollowerbuff`** (present in all 10 `.lang` files)
  * Unused in Java (`SoulSealFollowerBuff` uses `[buff]soulsealfollowerbuff` instead).
  * **Proposal:** Remove `[itemtooltip]soulsealfollowerbuff` from all `.lang` files.
* **`[item]soullantern`** (present in all 10 `.lang` files)
  * Duplicates `[object]soullantern`. In Necesse, `ObjectItem` automatically falls back to `[object]` localization.
  * **Proposal:** Remove redundant `[item]soullantern` (optional, harmless if kept).

### 1.4 Minor English Copy & Grammar Polish (`en.lang`)

* `en.lang:106` `soulabsorbshield`: `"increases shortly attack speed"` → `"briefly increases attack speed"`.
* `en.lang:108` `soulstealertrinket`: `"Out of combat process is reversed"` → `"Out of combat, the process is reversed"`.
* `en.lang:112` `soulsealfragment`: `"Fragment of whole"` → `"Fragment of a whole"`.
* `en.lang:119` `soulscythe`: `"damages overtime"` → `"damages over time"`.
* `en.lang:121` `soulmetalrevolvertip`: `"Enemy marked three times are weakened"` → `"Enemies marked three times are weakened"`.
* `en.lang:128` `bookofsoulstip`: `"Shoots slowly big, homing projectile"` → `"Slowly shoots a big, homing projectile"`.
* `en.lang:129` `bookofsoulssecondarytip`: `"shoot rapidly smaller, homing projectiles"` → `"rapidly shoot smaller, homing projectiles"`.
* `en.lang:130` `soulstatuetip`: `"When over 80% of hp, buffs damage and attack speed, regenerates hp and resilience"` → `"When over 80% HP, buffs damage and attack speed, and regenerates HP and resilience"`.

---

## 2. Potential Bugs & Runtime Risks

1. **Broken Mob Spawn Reference in `SoulChasmBiome.java`**
   * `SoulChasmBiome.java:29` references `"lostsoul"` in `MobSpawnTable`:
     `mobs = (new MobSpawnTable()).add(80, "lostsoul")...`
   * The registered mob ID in `SoulChasm.java:270` is `"chasmlostsoul"`.
   * **Proposal:** Change `"lostsoul"` to `"chasmlostsoul"` in `SoulChasmBiome.java:29`.

2. **Possible Tile Set Typo in `SoulChasm.java`**
   * `SoulChasm.java:435`: `chasmChestRoomSet = new ChestRoomSet("chasmfloortiles", "chasmpressureplate", new WallSet("chasmbrick"), null, null, "chasmflametrap");`
   * The registered tile in `SoulChasm.java:142` is `"chasmfloortile"` (singular, not `"chasmfloortiles"`).
   * **Proposal:** Verify whether `"chasmfloortiles"` should be `"chasmfloortile"`.
   * My note: can be left unchanged

3. **Wrong Loot Table on `SoulsteelChestplate`**
   * `SoulsteelChestplate.java:15` passes `IncursionHeadArmorLootTable.incursionHeadArmor` instead of `IncursionBodyArmorLootTable.incursionBodyArmor`.
   * **Proposal:** Update to `IncursionBodyArmorLootTable.incursionBodyArmor`.
   * My note: Corrected manually, already resolved

4. **Mutable `static` Head Coordinates on `ChasmDragon`**
   * `ChasmDragon.java:76-78` declares `private static float dragonHeadAngle;`, `dragonHeadX`, `dragonHeadY`.
   * If multiple `ChasmDragon` instances exist (or client/server share JVM in singleplayer), they overwrite each other's head state.
   * **Proposal:** Make these instance fields instead of `static`.

5. **Null / Bounds Safety & Debug Print in `CarColorContainer.java`**
   * `CarColorContainer.java:30-34`:
     * `item` from `inventoryItemSlot.getItem(...)` is not null-checked before `item.item instanceof CarKeys`.
     * `Integer.parseInt(s)` is not guarded against `NumberFormatException` or out-of-bounds indices for `SoulChasm.carColors`.
     * Contains `System.out.println("CarKeys Error - invalid item!");`.
   * **Proposal:** Add null/bounds guards and remove the `System.out.println` debug statement.

6. **No-Op Initialization in `RangeSoulSealBuff.java`**
   * `RangeSoulSealBuff.java:21`: `buff.getGndData().getInt("currentcharge", 0);` calls `getInt` instead of `setInt("currentcharge", 0);`.
   * **Proposal:** Change to `setInt("currentcharge", 0);` (or remove if default `0` is intended).

7. **Unnecessary `new GameRandom()` Allocations in Hot Paths**
   * `MagicSoulSealBuff.java:35` allocates `new GameRandom()` inside a `for` loop on every magic attack.
   * `ExoticMerchantMethodPatch.java:17` allocates `new GameRandom()`.
   * **Proposal:** Use `GameRandom.globalRandom` instead.

---

## 3. Code Duplication & Refactoring Opportunities

1. **Duplicate Jar Objects (`WispJarObject.java` & `FireFlyJarObject.java`)**
   * Both classes (~106 lines each) are nearly identical, differing only in `mapColor`, `lightHue`, `getLootTable` item ID, texture path, and particle sprite section.
   * Both also have an unused `public ArrayList<InventoryItem> list;` field (also unused in `BigJarObject.java:30`).
   * **Proposal:** Extract a shared `GlowingJarObject` base class (or a single parameterized class) and remove the unused `list` fields.

2. **Duplicate `addStatTooltips` in Armor Set Bonuses**
   * `SoulArmorCrownSetBonus.java`, `SoulArmorHatSetBonus.java`, `SoulArmorHelmetSetBonus.java`, and `SoulArmorHoodSetBonus.java` all implement the exact same `addStatTooltips(...)` method.
   * **Proposal:** Move `addStatTooltips` up into `SoulArmorSetBonus.java`.

3. **Duplicate `disabledBy` & Tooltips in Seal Trinkets**
   * All 6 classes in `soulchasm/main/items/trinkets/sealtrinkets/` repeat the exact same 6 `this.disabledBy.add(...)` calls.
   * All 4 fragment trinkets (`Melee`, `Range`, `Magic`, `Summon`) repeat the same `soulsealfragment` + `soulsealfragment2` tooltip pattern.
   * **Proposal:** Introduce a shared `SoulSealBaseTrinket` class (or helper) to centralize `disabledBy` registration and shared tooltip logic.

4. **Non-Scaling `FloatUpgradeValue` / `IntUpgradeValue` Fields**
   * Several armor pieces and set bonuses (`SoulsteelBoots`, `SoulsteelHat`, `SoulArmorHelmetSetBonus`, `SoulArmorCrownSetBonus`, `SoulArmorHatSetBonus`, `SoulArmorHoodSetBonus`) define `UpgradeValue` fields where base value equals upgraded value (e.g., `.setBaseValue(0.2F).setUpgradedValue(1.0F, 0.2F)`).
   * **Proposal:** Confirm whether these were meant to scale with tier; if not, simplify to plain constants.
   * My note: Leave unchanged

---

## 4. Dead Code, Unused Assets, & Naming Hygiene

### 4.1 Unused Assets in `src/main/resources/`
* `items/fireflyitem.png` — leftover from removed `fireflyitem`.
* `items/soulchasmtablet.png` — unreferenced in Java.
* `particles/funny_skull.png` — unreferenced in Java.
  * My note: Leave this one.
* `projectiles/shadow_simple.png` — unreferenced in Java.
  * My note: Leave this one.
* **Proposal:** Verify none are needed for upcoming features, then remove unused assets.

### 4.2 Commented-Out Code, Unused Imports, & `TODO`s
* `SoulChasm.java:388`: `//GameTexture soulMageTexture = ;`
* `SoulChasmIncursionLevel.java:37-38`: `// TODO check this stuff` and `//this.essenceRockID = "crystalessencecrystalrock";`
* Unused imports such as `IntUpgradeValue` in `SoulArmorHelmetSetBonus.java:8` and `SoulArmorHatSetBonus.java:8`, plus general import cleanup across `src/main/java/`.

### 4.3 Class / File Naming Typos (Internal Only — Registration IDs Unchanged)
* `SouldSwordProjectile.java` → `SoulSwordProjectile.java` (registration ID `"spiritswordprojectile"` stays intact).
* `BookofSouls.java`, `BookofSoulBuff.java`, `BookofSoulsProjectile.java`, `BookofSoulsSmallProjectile.java` → consistent casing `BookOfSouls*` (optional; registration IDs stay intact).
* `SoulofSoulsOverchargeBuff.java` → `BookOfSoulsOverchargeBuff.java` (registration ID `"soulofsoulsoverchargebuff"` stays intact).
* Missing `@Override` annotations across overridden methods in `SoulChasmIncursionBiome`, `SoulChasmBiome`, `ChasmLostSoul`, `SoulArmorSetBonus` subclasses, and `WispJarObject` / `FireFlyJarObject`.

## My propositions

In SoulChasm.java I think that I should use similar registering method to base game - each register function returns a value (either int id or a object - for example Biome);
This would make accessing id's for mob drops, loot tables, etc. less messy and in case I change id of an item - it doesn't require a manual fix.

This would apply only if a id is accessed from game via method like ThingRegistry.getByString() or specific String.

So my proposition would be to:
- Group and rename current global mod values to be more consistent (values before public void init() { ... }),
- Add values for every registered object
- Move register functions to separate functions (Biomes, Objects, Items, etc.)
- Here are how in-game registries handle values:
  - public static int deepSandstoneID; // Tiles
  - public static Biome SNOW_DEEP_CAVE_INCURSION; // Biomes
  - public static Buff VOID_EXPOSURE; // Buffs
  - public static SetBonusBuff LEATHER; // Set Bonus Buffs
  - public static IncursionBiome FOREST_DEEP_CAVE_INCURSION; // Incursion Biomes
  - Items seem to only use String based ID's - you could do same as on top, but with String id's
  - public static final Modifier<Float> ALL_DAMAGE; // BuffModifiers
  - Levels don't use this, skip them;
  - Projectiles don't use this method, can use similar thing as Items

Also overall you can tidy a bit the SoulChasm.java.
