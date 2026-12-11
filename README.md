# Spellbound

**Empower and expand your arsenal with 49 new enchantments** for weapons, tools, armor, fishing rods and anything with durability — plus new status effects, collectible rewards, and treasure crates fished up from the deep.

Spellbound is a Fabric mod for **Minecraft 1.20.6**.

## Requirements

- Minecraft 1.20.6
- [Fabric Loader](https://fabricmc.net/use/) 0.15 or newer
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [Cloth Config](https://modrinth.com/mod/cloth-config)
- [Mod Menu](https://modrinth.com/mod/modmenu) (optional, for the in-game config screen)

## How the enchantments fit together

Every Spellbound enchantment belongs to a **category**, and enchantments in the same category can't go on the same item. Vanilla enchantments are sorted into the same categories, so a sword can have Sharpness *or* Rampage, but not both.

| Category | Members |
|---|---|
| Damage | Sharpness, Power, Impaling, Dullness, Jousting, Mounted, Priming, Rampage, Trophy Collecting |
| Efficiency | Efficiency, Acceleration, Demolition, Rock Collecting, Widened |
| Fortune | Fortune, Silk Touch, Luck of the Sea, Prospector, Sunken Treasure |
| Looting | Looting, Despoiling, Piñata, Scalping |
| Lure | Lure, Fisher of Men |
| Protection | Protection, Death Wish, Flesh Wound, Goldskin, Grace, Hearty, Last Gasp, Red Alert |
| Repair | Mending, Legacy, Metabolising, Photosynthetic, Resurfacing, Selfish, Skotosynthetic |
| Retaliation | Thorns, Outburst, Pestilence, Spikes, Vengeful |
| Unbreaking | Unbreaking, Buffered, Saturated, Selfish |
| Utility | Knockback, Riptide, Swift Sneak, Airline, Attractive, Cave-In, Chilled, Hover, Impersonal, Launching, Phase Leap, Phase Strafe, Repulsive, Tethering, Universal, Warlike |
| Meta | Storied |

These categories are enchantment tags (`spellbound:damage`, `spellbound:protection`, …), so datapacks can change them. You can also turn the restriction off entirely in the config.

Most enchantments have a **soft level cap** and a higher **hard cap**. The enchanting table needs extra power to roll a level above the soft cap.

## Weapon Enchantments

Unless stated otherwise, these go on swords, axes, bows, crossbows and tridents.

**Despoiling** *(Looting)* starts kill streaks, and gives much better looting while a streak is running.

**Impersonal** *(Utility)* teleports you behind your target when you hit it, so you can keep up the pressure without breaking stride.

**Jousting** *(Damage)* makes damage depend on how fast you are moving relative to your target. Run them down, or come at them from above! Shows up on tridents in the enchanting table. Can be applied to swords, axes and shovels.

**Launching** *(Utility)* flings the target into the air, turning their own momentum against them.

**Mounted** *(Damage)* increases damage while you're riding. *Disabled by default.*

**Piñata** *(Looting)* drops loot rarely but in huge bursts. The tooltip counts down the kills until the next reward.

**Priming** *(Damage)* gives the target the Primed debuff. Each hit resets the timer and makes the eventual explosion bigger, up to the enchantment's level. Explosions are non-destructive and do not hurt the user.

**Rampage** *(Damage)* grants Green Sparkles whenever you kill something, which massively increases your damage for a few seconds. Keep moving, kill them all.

**Scalping** *(Looting)* tears bonus drops off targets as you hit them, more for bigger hits. Shows up on axes in the enchanting table.

**Tethering** *(Utility)* binds the target to your weapon with the Tethered debuff, either pinning them in place or dragging them to you. Shows up on tridents in the enchanting table. Can be applied to swords and axes.

**Trophy Collecting** *(Damage)* gets stronger with every unique kind of creature it kills. Built for adventurers and nomads: the more varied your kills, the stronger it gets. If the weapon also has Legacy and breaks, its trophies are saved in a **Bag of Trophies**. Using the bag while you hold another Trophy Collecting weapon transfers the trophies to it.

### Ranged weapons only (bows, crossbows, tridents)

**Airline** *(Utility)* pulls you along behind the projectile you fire.

**Cave-In** *(Utility)* makes blocks hit by your projectiles fall like sand. Higher levels affect a larger area.

## Mining Tool Enchantments

These go on pickaxes, axes, shovels and hoes.

**Acceleration** *(Efficiency)* mines faster the longer you keep mining.

**Chilled** *(Utility)* freezes the fluids next to any block you break: water turns to ice, lava to stone or obsidian. The freezing rules are data-driven (`data/spellbound/chilled`).

**Demolition** *(Efficiency)* creates explosions as you mine. It wears your tool down quickly.

**Dullness** *(Damage)* is the opposite of Sharpness and lowers the tool's damage. Handy if you're worried about hurting your pets while mining. Can also be applied to swords.

**Prospector** *(Fortune)* sometimes finds trace minerals when you break common stone, dirt and sand, and finds more near ore. Its drops include **Copper, Iron and Gold Pebbles** and **Diamond and Emerald Shards**, which craft into raw ores and gems (see Items below). Drop tables are data-driven (`data/spellbound/prospector`).

**Rock Collecting** *(Efficiency)* mines faster with every unique type of block it breaks. If the tool also has Legacy and breaks, its collection is saved in a **Bag of Rocks**, which works like the Bag of Trophies.

**Universal** *(Utility)* lets the tool harvest every block properly, but it mines blocks meant for other tools more slowly.

**Widened** *(Efficiency)* also breaks matching blocks in a small plane around the block you mine.

## Fishing Rod Enchantments

**Fisher of Men** *(Lure)* damages any creature you reel in, and gives you fish if that kills it.

**Sunken Treasure** *(Fortune)* sometimes reels in **Crates** instead of fish. The crate's tooltip shows its quality (from *Usable* to *Fantastic*) and which dimension it came from, and each dimension has its own loot. Crate tables are data-driven (`data/spellbound/sunken_treasure`).

## Armor Enchantments

### Any armor piece

These can also go on shields if `CAN_SHIELD_HAVE_ARMOR_ENCHANTMENTS` is enabled in the config.

**Death Wish** *(Protection)* gives no protection at all, but greatly increases the damage you deal.

**Flesh Wound** *(Protection)* gives you absorption hearts when you get hurt.

**Goldskin** *(Protection)* gives you absorption hearts that regenerate when you're out of combat.

**Grace** *(Protection)* greatly lengthens and strengthens your invulnerability frames after being hit.

**Hearty** *(Protection)* greatly increases your maximum health.

**Last Gasp** *(Protection)* puts you into the Dying state instead of letting you die. Get a kill before time runs out to recover. *Fight for your life!*

**Red Alert** *(Protection)* gives you a shield every few seconds that blocks the next source of damage. How many shields you can hold and how fast they come back depend on how many pieces have Red Alert and their total level.

### Chestplates

**Attractive** *(Utility)* pulls nearby creatures and items toward you. Good for stopping enemies from escaping, and as a magnet for drops.

**Outburst** *(Retaliation)* blasts you free when you get hit several times in quick succession.

**Pestilence** *(Retaliation)* spreads your negative status effects to nearby enemies and damages them. People wearing Pestilence are immune to it.

**Repulsive** *(Utility)* pushes nearby creatures away from you. Good for keeping enemies at bay and deflecting some projectiles.

**Spikes** *(Retaliation)* damages creatures that get very close to you.

**Vengeful** *(Retaliation)* stores up damage you take. When you hit back, it comes out as follow-up strikes.

**Warlike** *(Utility)* declares war on the world, raising the local difficulty around you.

### Leggings

**Hover** *(Utility)* lets you jump again in midair to hold your altitude for a moment.

**Phase Leap** *(Utility)* lets you jump again in midair to warp a short distance forward.

**Phase Strafe** *(Utility)* lets you jump again in midair to warp a short distance in the direction you're moving.

## Durability Enchantments

These go on anything with durability.

**Buffered** *(Unbreaking)* protects durability with a buffer that refills over time.

**Legacy** *(Repair)* keeps your gear alive in spirit: when an item with Legacy breaks, it leaves behind an enchanted book with all its enchantments. *Treasure.*

**Metabolising** *(Repair)* uses up your hunger to restore durability. *Treasure.*

**Photosynthetic** *(Repair)* repairs itself in sunlight. *Treasure.*

**Resurfacing** *(Repair)* items come back as treasure after they're lost or broken. *Treasure.*

**Saturated** *(Unbreaking)* uses up your saturation instead of durability.

**Selfish** *(Repair / Unbreaking)* items won't stay damaged. They take durability from your other equipped gear to repair themselves, but never break another item or take from another Selfish item. *Treasure.*

**Skotosynthetic** *(Repair)* repairs itself at night. *Treasure.*

**Storied** *(Meta)* items grow as their stories unfold. Kills and broken blocks add to the item's story, and at each milestone Storied upgrades one of its enchantments or, sometimes, adds a new one. When there's nothing left to improve or add, the story ends and Storied removes itself. *Treasure, and not sold by villagers.*

*Treasure* enchantments can't be rolled in an enchanting table. Every enchantment can be made treasure (or not) in the config.

## Status Effects

| Effect | Description                                                                                                                       |
|---|-----------------------------------------------------------------------------------------------------------------------------------|
| **Primed** | The victim explodes when the effect runs out or the victim dies. Higher levels make bigger explosions. Doesn't break blocks.      |
| **Green Sparkles** | Massively increases damage dealt with Rampage weapons. One-hit kills are common, especially at higher levels.                     |
| **Tethered** | Pulls the target toward its anchor, usually a thrown trident or the attacker.                                                     |
| **Shielded** | Each time you'd take damage, one level is used up and the damage is blocked. Becomes Shield Recovery when the last level is used. |
| **Shield Recovery** | Gives you Shielded again when it runs out.                                                                                        |
| **Bravados** | Used by Flesh Wound. When it ends, your absorption hearts from Flesh Wound disappear.                                             |
| **Dying** | Used by Last Gasp. Your max health drains away until you die, unless you get a kill first.                                        |
| **Hovering** | Used by Hover. Holds you in the air and stops fall damage from building up.                                                       |
| **Pestilence** | Deals damage over time that gets worse the more negative effects the victim has.                                                  |

## Items & Blocks

- **Copper / Iron / Gold Pebbles** come from Prospector. Nine pebbles craft into one raw ore, and raw ore can be crafted back into pebbles. Iron and gold pebbles can also be smelted or blasted into nuggets.
- **Diamond / Emerald Shards** also come from Prospector. Nine shards craft into one gem, and gems can be crafted back into shards.
- **Bag of Trophies / Bag of Rocks** save a broken Legacy item's Trophy Collecting or Rock Collecting progress. Use the bag while holding an item with the same enchantment to merge the progress into it.
- **Crate** is fished up with Sunken Treasure. Break it with an axe to get the loot.

## Configuration

Settings are stored in `config/spellbound.json` and can be edited in-game through Mod Menu.

- **Every enchantment** can be enabled or disabled, made treasure-only, or kept out of villager trades. You can also change its weight, anvil cost, enchanting power, soft and hard level caps, and the numbers behind its effect.
- **Other:** allow armor enchantments on shields, the extra power needed to roll levels above the soft cap, and how the Trophy/Rock collector tooltips are displayed.
- **Tomfoolery** off by default, these configuations change the game in fun but unbalanced ways: `DISABLE_INCOMPATIBILITY`, `DESTRUCTIVE_SHOCKWAVES`, `UNLIMITED_CAVE_IN`, `TAKE_ANY_TROPHY`, `COLLECT_ANY_ROCK`, `STORIED_WORLD`.

## Compatibility

- Spellbound adds its enchantments to the common `c:` tags (`weapon_damage_enhancement`, `entity_defense_enhancement`, `entity_movement_enhancement`, `fortune`), so other mods can recognise them.
- If Lava Java is installed, Spellbound adds three new flavors (*Bubbly*, *Very Bubbly* and *Extra Bubbly*) that give the Shielded effect.

## AI Disclosure

AI is used to speed up versioning and debugging. It is not used to create content nor ingame assets.

## Building

```bash
./gradlew build
```

The built jar is in `build/libs/`.

## License

CC0-1.0
