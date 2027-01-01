# Pack Makers: DataMaps and Recipes

DataMaps and recipe JSON cover the bulk of practical NeoVitae customization. See [Pack Makers Overview](Pack-Makers-Overview) for the directory layout and command reference, and [Pack Makers Materials and Dungeons](Pack-Makers-Materials-and-Dungeons) for the material system, KubeJS hooks, and dungeon rooms.

## DataMaps (Primary Customization)

DataMaps are NeoForge's system for attaching data to registry entries. NeoVitae uses them extensively for balancing.

### Blood Orb Stats

**Location:** `data/neovitae/data_maps/item/blood_orb_stats.json`

Customize the tier, capacity, and fill rate of blood orbs. See [Blood Orbs and Anima](Blood-Orbs-and-Anima) for the player-facing system.

| Field | Type | Description |
|-------|------|-------------|
| `tier` | Integer | Orb tier (0-5). Determines recipe requirements. |
| `animaCapacity` | Integer | Base EV the orb can store in its owner's Anima |
| `fluidCapacity` | Integer | Capacity of the orb's own fluid tank, in mB |
| `fillRate` | Integer | Base EV transferred per tick at the altar |

**Example, Make Weak Orb hold more EV:**

```json
{
  "values": {
    "neovitae:blood_orb_weak": {
      "fluidCapacity": 4000,
      "animaCapacity": 10000,
      "fillRate": 3,
      "tier": 0
    }
  }
}
```

**Default values:**

| Orb of Vitae (item ID suffix) | Tier | Anima capacity (EV) | Fill rate |
|-----|------|----------|-----------|
| Novicius (`weak`) | 0 | 5,000 | 2 |
| Discipulus (`apprentice`) | 1 | 25,000 | 5 |
| Veneficus (`magician`) | 2 | 150,000 | 15 |
| Magus (`master`) | 3 | 1,000,000 | 25 |
| Dominus (`archmage`) | 4 | 5,000,000 | 50 |
| Divinus (`transcendent`) | 5 | 10,000,000 | 160 |

#### Blood Orb Internal Fluid Tank

Set `fluidCapacity` independently of `animaCapacity`. The shipped Weak Orb holds 4,000 mB, and each successive tier holds another 2,000 mB.

- Insert a **filled, bound orb** to drain its tank. With at least 1,000 mB free in the basin, the altar draws up to ten times its adjusted fill rate into the basin. With less room, it directs fluid to the owner's Anima at the adjusted fill rate.
- Insert an **empty, bound orb** to transfer EV from the altar to the owner's Anima. If the altar has just drained an orb dry, remove it and put it back to switch modes.

Players can pre-fill orbs with EV (for example, from fluid pipes or the [Athanor](Athanor-and-Materials)) and then use those orbs to rapidly refill an altar or top off their network. Debug with `/neovitae setorbfill <amount>`.

---

### Sigil Stats

**Location:** `data/neovitae/data_maps/item/sigil_stats.json`

For the sigils listed in [Sigils](Sigils), edit the corresponding [sigil type](#sigil-types-effect-definitions). The shipped `sigil_stats.json` also contains item data for the older `ItemSigil` implementation. Its range and cost values can differ from the registered sigil type a player actually uses.

### Ritual Stats

**Location:** `data/neovitae/data_maps/neovitae/ritual/ritual_stats.json`

Customize activation costs, refresh costs, and range limits for rituals. See [Rituals](Rituals) for the catalog.

| Field | Type | Description |
|-------|------|-------------|
| `activation_cost` | Integer | EV cost to activate the ritual |
| `refresh_cost` | Integer | EV cost per refresh tick |
| `refresh_time` | Integer | Ticks between refreshes (default: 20 = 1s) |
| `crystal_level` | Integer | Required activation crystal (0=weak, 1=awakened, 2=creative) |
| `range_limits` | Object | Map of range names to limit objects |

> **Ritual of the Mason:** its `placerRange` limits are normally derived from the Raw Spiritus in the chunk (5,000 blocks at reach 15, rising to 20,000 at reach 24 and 80,000 at reach 40). Supplying an explicit `range_limits.placerRange` entry replaces that with a fixed cap and disables the Spiritus scaling entirely. Note the all-or-nothing behavior above applies: setting only `max_volume` also accepts the codec defaults of 256 for both radii.

| `enabled` | Boolean | Whether the ritual is enabled (default: true). Disabled rituals cannot be activated and are hidden from JEI. |
| `per_operation` | Boolean | Label a refresh cost as a charge per operation (default: false). The guidebook uses this flag to label the cost. The ritual implementation determines when it charges EV. Set it on rituals that only draw EV when they actually process something, such as Sentient Extraction. |
| `consume_books` | Boolean | Ritual of Enchanted Vitae only. When true the rite consumes one of each enchanted book that actually contributed an enchantment to the item (default: false, books are returned unspent). Books that offered nothing the item could take are never consumed. The in-game guide notes that packs may change this. |

**Range limit object:**

```json
{
  "max_volume": 1000,
  "max_horizontal_radius": 10,
  "max_vertical_radius": 10
}
```

**Example, Make Water Ritual cheaper and faster:**

```json
{
  "values": {
    "neovitae:water": {
      "activation_cost": 250,
      "refresh_cost": 10,
      "refresh_time": 10,
      "crystal_level": 0
    }
  }
}
```

**Example, Customize Well of Suffering range:**

```json
{
  "values": {
    "neovitae:suffering": {
      "activation_cost": 50000,
      "refresh_cost": 2,
      "refresh_time": 25,
      "crystal_level": 0,
      "range_limits": {
        "damageRange": {
          "max_volume": 2000,
          "max_horizontal_radius": 15,
          "max_vertical_radius": 15
        }
      }
    }
  }
}
```

---

### Imperfect Ritual Stats

**Location:** `data/neovitae/data_maps/neovitae/imperfect_ritual/imperfect_ritual_stats.json`

Customize imperfect rituals, simple one-time effects triggered by placing a block on an imperfect ritual stone.

| Field | Type | Description |
|-------|------|-------------|
| `activation_cost` | Integer | EV cost for activation |
| `block` | String | Block registry name (e.g. `minecraft:water`) |
| `block_tag` | String | Alternative: use a block tag instead |
| `consume_block` | Boolean | Whether the catalyst block is consumed (default: false) |
| `lightning_effect` | Boolean | Whether lightning strikes on activation (default: true) |
| `enabled` | Boolean | Whether the ritual is enabled (default: true) |

**Example, custom imperfect ritual:**

```json
{
  "values": {
    "neovitae:rain": {
      "activation_cost": 2500,
      "block": "minecraft:water",
      "consume_block": false,
      "lightning_effect": false
    }
  }
}
```

**Default imperfect rituals:**

| Ritual | Block | Cost | Consumes | Lightning |
|--------|-------|------|----------|-----------|
| Rain | water | 5,000 | No | No |
| Zombie Resurrection | coal_block | 5,000 | No | Yes |
| Resistance | bedrock | 5,000 | No | No |

---

### Spiritus Gem Capacities

**Location:** `data/neovitae/data_maps/item/spiritus_gem_max.json`

Customize how much [Spiritus](Spiritus-Aspects-and-Crystals) each soul gem tier can hold.

```json
{
  "values": {
    "neovitae:spiritus_gem_petty": 128,
    "neovitae:spiritus_gem_lesser": 512,
    "neovitae:spiritus_gem_common": 2048,
    "neovitae:spiritus_gem_greater": 8192,
    "neovitae:spiritus_gem_grand": 32768
  }
}
```

**Default capacities:**

| Gem | Capacity |
|-----|----------|
| Petty | 64 |
| Lesser | 256 |
| Common | 1,024 |
| Greater | 4,096 |
| Grand | 16,384 |

---

## Sigil Types (Effect Definitions)

**Location:** `data/neovitae/neovitae/sigil_type/`

To make the Air Sigil cost 25 EV, put this in `data/neovitae/neovitae/sigil_type/air.json`.

```json
{
  "effect": {
    "type": "neovitae:air"
  },
  "lp_cost_air": 25,
  "lp_cost_block": 25
}
```

A sigil type can set separate costs for air, block, entity and active use. The effect determines whether a sigil can toggle. `drain_interval` sets how many ticks pass between upkeep payments. Parameters inside `effect` depend on the effect's codec. For instance, Water and Lava both use `neovitae:place_fluid` with a different `fluid` value.

| Sigil type | Effect ID | Configured air / block / active costs (EV) |
| --- | --- | --- |
| `air` | `neovitae:air` | 50 / 50 / 0 |
| `blood_light` | `neovitae:blood_light` | 10 / 10 / 0 |
| `bound_treasures` | `neovitae:bound_treasures` | 200 / 200 / 0 |
| `divination` | `neovitae:divination` | 0 / 0 / 0 |
| `fast_miner` | `neovitae:fast_miner` | 0 / 0 / 100 |
| `frost` | `neovitae:frost` | 0 / 0 / 100 |
| `green_grove` | `neovitae:green_grove` | 0 / 0 / 150 |
| `lava` | `neovitae:place_fluid` | 1000 / 1000 / 0 |
| `magnetism` | `neovitae:magnetism` | 0 / 0 / 50 |
| `necromancy` | `neovitae:necromancy` | 2000 / 2000 / 0 |
| `phantom_bridge` | `neovitae:phantom_bridge` | 0 / 0 / 100 |
| `seer` | `neovitae:divination` | 0 / 0 / 0 |
| `suppression` | `neovitae:suppression` | 0 / 0 / 400 |
| `teleposition` | `neovitae:teleposition` | 1000 / 1000 / 0 |
| `void` | `neovitae:void` | 50 / 50 / 0 |
| `water` | `neovitae:place_fluid` | 100 / 100 / 0 |

## Altar Tier Customization

**Location:** `data/neovitae/neovitae/altar_tier/`

Edit a tier's JSON to change the required blocks, their positions and the effects the altar displays. See [Ara Vitae and Runes](Ara-Vitae-and-Runes) for the player-facing tier ladder.

A bundled example datapack at `examples/datapacks/neovitae_classic_altar/` contains a square altar layout.

### File Structure

```json
{
  "tier": 2,
  "components": [
    { "pos": [0, 0, 0], "valid": "neovitae:ara_vitae", "upgrade": false },
    { "pos": [4, 1, 0], "valid": "#neovitae:altar/t3_capstones", "upgrade": false }
  ],
  "effects": [
    {
      "type": "cap_orbit_life_pulse",
      "color": 12268288,
      "origins": [[4, 1, 0], [-4, 1, 0], [0, 1, 4], [0, 1, -4]]
    }
  ]
}
```

| Field | Type | Description |
|-------|------|-------------|
| `tier` | Integer | 0-5. Resolved index into the runtime tier list. |
| `components` | Array | Block requirements for the multiblock. |
| `effects` | Array | Optional. Visual effects emitted while this tier is active. |

### `components`

| Field | Type | Description |
|-------|------|-------------|
| `pos` | `[x, y, z]` | Integer offset from the Ara Vitae core. |
| `valid` | String | Block id (`neovitae:ara_vitae`) or tag reference (`#neovitae:altar/runes`). |
| `upgrade` | Boolean | `true` if the slot accepts a player-installed rune (cycles through rune blocks in the preview); `false` for purely structural blocks. |
| `optional` | Boolean | Optional. When `true`, the position validates as **either air or the configured matcher**. The bundled tiers use this to make the pillar columns underneath each cap optional. Defaults to `false`. |

Tag references resolve against live block tags, so a pack can keep the same skeleton and just retag which blocks count as runes, pillars, or capstones via the existing `altar/*` tags.

### `effects`

Effects are **cumulative**; a tier 5 altar plays its own effects plus every lower tier's, so each tier definition only needs to add new visuals (or replace inherited ones by overriding the lower tier's JSON entirely).

| Field | Type | Description |
|-------|------|-------------|
| `type` | Enum | Visual style (see below). |
| `origins` | Array of `[x, y, z]` | Offsets from the Ara Vitae core where the effect anchors. |
| `color` | Integer | Tint color packed as decimal RGB (e.g. `0x8800CC` = `8913100`). Optional, defaults to white. |

**Effect types:**

| Type | What it does |
|------|--------------|
| `cap_orbit_life_pulse` | All origins synchronously orbit a particle ring, then fire a life-pulse stream into the altar core. Best for cap rings on the lowest active tier. |
| `cap_orbit_spiral_staggered` | Each origin orbits independently with staggered phase offsets, ending in a spiraling stream. Slower, more chaotic. |
| `cap_burst` | Low-rate ambient particle bursts at each origin (1 particle per ~5 ticks). Good for "the cap is awake" ambiance. |
| `cap_crystal_cascade` | Downward cascading particle column above each origin. Visually expensive on large rings. |
| `cap_render_hover_array` | **Client-side only.** Hovers a rotating alchemy-array texture above each origin and emits matching cascade particles.  |

### Default Tiers

The bundled circular layout fires these effects (cumulative):

| Tier | Cap distance | Effect added |
|------|--------------|--------------|
| Mage (2) | 4 (cardinals) | `cap_orbit_life_pulse` |
| Master (3) | 6 (cardinals) | `cap_orbit_spiral_staggered` |
| Archmage (4) | 9 (cardinals) | `cap_burst` + `cap_render_hover_array` |
| Transcendent (5) | 12 (cardinals) | `cap_crystal_cascade` |

### Authoring Tips

- **You can place an origin between components.** The effect engine reads offsets; anchor visuals on empty air inside the multiblock if that reads better.
- **Omit `effects` entirely** for a quiet tier (this is what Weak and Apprentice do by default).
- **Tag changes propagate automatically.** Retag what counts as a pillar or capstone via the existing `altar/*` tags and validation/preview update without altering the tier JSON.
- **Multiblock preview stays in sync.** NeoVitae builds the in-book Scriptura Vitae diagram from the loaded altar tier data at server start. To override the preview cosmetically without changing validation, drop a Modonomicon multiblock JSON at `data/neovitae/modonomicon/multiblocks/altar_<one|two|three|four|five|six>.json` and the runtime will leave it untouched.

---

## Recipe Types

NeoVitae adds several recipe types that can be customized via datapacks.

With Almost Unified installed, all of these recipe types are unified through NeoVitae's own plugin. See [Almost Unified](Pack-Makers-Materials-and-Dungeons#almost-unified).

### Ingredient Syntax Across Minecraft Versions

NeoVitae's ingredient codecs accept the 1.21.1 object form and the 26.1.2 string form for plain items, fluids and tags. When copying a recipe with components or a custom ingredient, start from the example shipped for your Minecraft version.

| Meaning | 1.21.1 style | 26.1 style |
|---------|--------------|------------|
| One item | `{ "item": "minecraft:sand" }` | `"minecraft:sand"` |
| An item tag | `{ "tag": "c:sands" }` | `"#c:sands"` |
| Several options | `[{ "item": "a" }, { "tag": "b" }]` | `["a", "#b"]` |
| One fluid | `{ "fluid": "minecraft:water" }` | `"minecraft:water"` |
| A fluid tag | `{ "tag": "c:water" }` | `"#c:water"` |

Use one spelling per list. Item results
(`{ "id": "...", "count": 1 }`) and fluid amounts (`{ "id": "...", "amount": 50 }`)
already use the same shape on both versions.

This covers NeoVitae's own recipe types only. Vanilla recipe types such as
`minecraft:crafting_shaped` follow vanilla's rules, so those still need
version-specific files.

NeoVitae's own generated recipes are written in whichever style is native to the
build, so the files shipped inside the jar will not always match the style you author.

### Ara Vitae Recipes

**Location:** `data/neovitae/recipe/ara_vitae/`

```json
{
  "type": "neovitae:ara_vitae_recipe",
  "bloodNeeded": 2000,
  "craftSpeed": 10,
  "drainSpeed": 0,
  "input": {
    "tag": "c:gems/diamond"
  },
  "minTier": 0,
  "output": {
    "count": 1,
    "id": "neovitae:blood_orb_weak"
  }
}
```

| Field | Description |
|-------|-------------|
| `input` | Input ingredient |
| `output` | Output item stack |
| `minTier` | Minimum altar tier required (0-5) |
| `bloodNeeded` | Total EV required for crafting |
| `craftSpeed` | EV consumed per craft tick |
| `drainSpeed` | Progress lost per tick when the altar runs short of EV |

### Hellfire Forge Recipes

**Location:** `data/neovitae/recipe/hellfire_forge/`

```json
{
  "type": "neovitae:hellfire_forge",
  "drain": 16.0,
  "inputs": [
    {
      "tag": "c:ingots/iron"
    },
    {
      "item": "minecraft:smooth_stone"
    },
    {
      "tag": "c:dusts/redstone"
    },
    {
      "item": "neovitae:tabula_rasa"
    }
  ],
  "minDrain": 16.0,
  "output": {
    "count": 1,
    "id": "neovitae:alternator"
  }
}
```

### Tabula Vitae Recipes

**Location:** `data/neovitae/recipe/alchemytable/`

```json
{
  "type": "neovitae:alchemytable",
  "input": [
    {
      "item": "minecraft:nether_wart_block"
    }
  ],
  "output": {
    "count": 1,
    "id": "minecraft:nether_wart"
  },
  "syphon": 50,
  "ticks": 40,
  "upgradeLevel": 1
}
```

### Athanor (ARC) Recipes

**Location:** `data/neovitae/recipe/athanor/`

```json
{
  "type": "neovitae:athanor",
  "tool": { "tag": "neovitae:athanor_tool/cutting_fluids" },
  "inputs": [
    { "item": "minecraft:iron_ore" }
  ],
  "guaranteed_outputs": [
    {
      "id": "neovitae:iron_fragment",
      "count": 3
    }
  ],
  "chance_outputs": [
    {
      "item": { "id": "neovitae:iron_fragment" },
      "chance": 0.5
    }
  ],
  "input_fluid": {
    "ingredient": { "fluid": "minecraft:water" },
    "amount": 100
  },
  "output_fluid": {
    "id": "minecraft:lava",
    "amount": 50
  }
}
```

| Field | Required | Description |
|-------|----------|-------------|
| `tool` | no | Required tool or tool tag for this recipe. Omit the field to require an empty tool slot. |
| `inputs` | yes | Ingredients matched across six inventory slots in any order. A stack can supply more than one matching ingredient. |
| `guaranteed_outputs` | no | Item stacks produced on every craft. Defaults to none |
| `chance_outputs` | no | Item stacks produced per the given `chance`. Defaults to none |
| `input_fluid` | no | Fluid consumed per craft, as `{ "ingredient": ..., "amount": N }` |
| `output_fluid` | no | Fluid produced per craft |
| `spiritus_costs` | no | Map of spiritus type to amount drained from the chunk per craft |
| `spiritus_boost` | no | When `true`, local raw spiritus can yield a bonus copy of the first guaranteed output |

Both output lists are optional and default to empty, so a recipe that only produces a
fluid may omit them entirely. Omit a list rather than writing an entry for `minecraft:air`;
an output stack containing air fails to load.

A `chance` above `1.0` always produces at least one copy and rolls the remainder for a
second, so `2.5` yields two copies plus a 50% chance of a third.

### Alchemy Array Recipes

**Location:** `data/neovitae/recipe/array/`

```json
{
  "type": "neovitae:array",
  "addedinput": {
    "item": "neovitae:tabula_robur"
  },
  "baseinput": {
    "item": "neovitae:reagent_air"
  },
  "output": {
    "count": 1,
    "id": "neovitae:sigil_air"
  },
  "texture": "neovitae:textures/models/alchemyarrays/airsigil.png"
}
```

### Meteor Recipes

**Location:** `data/neovitae/recipe/meteor/`

Defines what blocks spawn when the Meteor ritual is activated. Tag entries in a meteor's layers follow [Almost Unified](Pack-Makers-Materials-and-Dungeons#almost-unified) when it is installed, so a meteor only places the unified ores.

The `input` ingredient of every loaded meteor recipe is also collected into the `neovitae:meteor` item tag at runtime, so quests, filters and other recipes can match "any meteor catalyst" without listing them by hand.

### Flask Recipes

**Location:** `data/neovitae/recipe/flask/`

Flask recipes use a base class with subtypes (`FlaskEffectRecipe`, `FlaskLengthRecipe`, etc.) and operate on `ItemAlchemyFlask`, a reusable potion container with data components. JEI uses a flask subtype interpreter to display per-variant recipe lookups; the creative tab includes all flask variants. See [Tabula Vitae, Flasks and Anointments](Tabula-Vitae-Flasks-and-Anointments) for the player-facing system.

### Sentient Downgrade Recipes

**Location:** `data/neovitae/recipe/downgrade/`

Type `neovitae:sentient_downgrade`. Each recipe maps a catalyst `input` ingredient to a `sentient_upgrade` id; the Ritual of Sentient Penance consumes one catalyst thrown onto the Master Ritual Stone and inscribes one level of that downgrade onto the standing player's worn Sentient chestplate. See the [Sentient Armor](Sentient-Armor) page for the player-facing system and the Sentient Armor Upgrades section below for the upgrade data structure.

```json
{
  "type": "neovitae:sentient_downgrade",
  "input": {
    "item": "minecraft:glass_bottle"
  },
  "sentient_upgrade": "neovitae:quenched"
}
```

---

## Tags

Tags control which blocks, items, entities, fluids and damage types each NeoVitae system recognizes. Every tag the mod reads is listed below. Add to a tag by creating the matching JSON in your datapack with `"replace": false`; tags marked *empty by default* ship no JSON at all, so the file you create is the whole list.

All paths are relative to `data/neovitae/tags/` unless a different namespace is given.

### Block Tags

**Location:** `data/neovitae/tags/block/`

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `altar/runes` | All tier 1 and tier 2 rune blocks | Blocks that count as altar runes. Referenced as `#neovitae:altar/runes` by every shipped altar tier definition. |
| `altar/pillars` | Empty (any solid block) | Blocks accepted in an altar tier's pillar positions. Empty means any solid block; populate it to restrict pillar materials. |
| `altar/t3_capstones` | Blood Stained Glass | Capstone block for the tier 3 altar. |
| `altar/t4_capstones` | Bloodstone Brick | Capstone block for the tier 4 altar. |
| `altar/t5_capstones` | Hellforged Block | Capstone block for the tier 5 altar. |
| `altar/t6_capstones` | Spiritus crystal clusters | Capstone block for the tier 6 altar. |
| `altar/bloodstones` | Bloodstone blocks | Bloodstone family. Available for altar tier definitions that want to reference bloodstone by tag. |
| `altar/pulse_on_crafting` | Redstone Lamp, Note Block | When one of these blocks sits directly under an Ara Vitae, the altar emits a redstone pulse each time it finishes a craft. |
| `altar/anima_comparator` | Blood Stained Glass | When one of these blocks sits directly under an Ara Vitae, a comparator reads the Anima EV of the bound orb on the altar instead of the altar's own tank. |
| `incense_path/level_0` to `level_10` | Level 0: Dirt Path, `#minecraft:stone_bricks`. Level 2: wood paths. Level 4: stone paths. Level 6: worn stone paths. Level 10: obsidian paths. Each level includes every level above it. | Valid incense path blocks by ring distance from the Incense Altar. A block tagged at level N is accepted at ring N and every ring closer to the altar. |
| `tranquility/plant` | Empty | Plant-type tranquility for the Incense Altar. |
| `tranquility/crop` | Empty | Crop-type tranquility. |
| `tranquility/tree` | Empty | Tree-type tranquility. |
| `tranquility/earthen` | Sands of Vitae | Earthen-type tranquility. |
| `tranquility/water` | Empty | Water-type tranquility. |
| `tranquility/fire` | Empty | Fire-type tranquility. |
| `tranquility/lava` | Empty | Lava-type tranquility. |
| `geode_harvestable` | Amethyst Cluster, `#c:clusters` | Mature crystal clusters the Crystallum Fractura ritual harvests alongside Spiritus Crystals. Add other mods' clusters here. |
| `geode_acceleratable` | Budding Amethyst | Budding blocks whose growth the Crystallum Fractura ritual accelerates. |
| `mushroom_stem` | Crimson Stem, Warped Stem and their stripped variants | Stem blocks the Fungal Charge treats as part of a giant mushroom. |
| `mushroom_hyphae` | Crimson Hyphae, Warped Hyphae and their stripped variants | Hyphae blocks the Fungal Charge treats as part of a giant mushroom. |
| `mundane_block` | Empty | Blocks whose drops the Voiding anointment deletes. The Voiding anointment does nothing until a pack fills this tag. |
| `telepose_blacklist` | Bedrock, barriers, command blocks, structure blocks, jigsaw blocks and portal blocks | Blocks the Teleposer refuses to move. See [Pack Makers Materials and Dungeons](Pack-Makers-Materials-and-Dungeons). |
| `generative_ores` | Filled at runtime | Ore blocks of every generative material. Populated automatically from `config/neovitae/materials.json`; see [Pack Makers Materials and Dungeons](Pack-Makers-Materials-and-Dungeons). |
| `quarry_blocks` | Glowstone, Bone Block, Quartz Block, Gilded Blackstone, `#c:ores`, `#neovitae:generative_ores`, and with AE2 the Fluix Block and `#c:storage_blocks/certus_quartz` | Blocks the Endless Quarry collects. A Deus Meteo places only these, rerolling any other block in a meteor's list into one that is in the tag; a meteor layer with no block from the tag is placed as the Ritual of Meteo would place it. Add a block here to have the quarry mine it and Deus Meteo keep it. |

**Tranquility tags and the tranquility datamap.** The seven `tranquility/*` tags are read through the `neovitae:tranquility` block datamap at `data/neovitae/data_maps/block/tranquility.json`. The shipped datamap maps each tag to its type, so adding a block to `tranquility/plant` gives it a plant contribution of `1.0`. For a different strength, or to override a vanilla block, write a datamap entry directly:

```json
{
  "values": {
    "some_mod:glowing_moss": { "type": "plant", "value": 0.5 },
    "#some_mod:hot_stones": { "type": "fire" }
  }
}
```

`type` is one of `plant`, `crop`, `tree`, `earthen`, `water`, `fire`, `lava`. `value` defaults to `1.0`. Water, lava and vanilla crop blocks are also detected at runtime without any datamap entry.

### Item Tags

**Location:** `data/neovitae/tags/item/`

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `spiritus_gems` | Petty through Grand Spiritus Gems | Items the Hellfire Forge treats as a Spiritus Gem (gem slot detection and gem-output recipes). |
| `spiritus_capable` | Empty | Items that can receive spiritus storage through Hellfire Forge infusion. |
| `crystals/demon` | All five Spiritus Crystal items | Spiritus crystal items. Used as a recipe ingredient. |
| `charges` | Every explosive charge (shaped, deforester, veinmine, fungal and their upgrades) | Explosive charge items. Anointments are not consumed when a charge is used, and the Smelting and Voiding loot modifiers skip charge drops. |
| `blood_mending_blacklist` | Empty | Items Blood Mending won't repair. |
| `nexus_loot_blacklist` | Empty | Items the Torment Nexus and Deus Torment Nexus never put in their output chest, from simulated mob kills or Trial Spawner rewards. |
| `sentient_repair` | Binding Reagent | Repair material for Sentient tools, Sentient armor and the Lex Vitae in an anvil. |
| `vitae_stone` | Deepslate | Stone-type ingredient used by a large number of early recipes (component frames, Tabula Rasa, and others). Retag this to change the base stone of the mod. |
| `meteor` | Every meteor recipe catalyst | Filled at runtime from the loaded meteor recipes: whenever data loads or `/reload` runs, each recipe's `input` ingredient is expanded and its items are added to this tag before it is sent to clients, so datapack and KubeJS meteor recipes are picked up without editing the tag. Entries written into the tag JSON are kept alongside the recipe-derived ones. |
| `sentient_upgrade_set` | `#neovitae:sentient_upgrade_set/sentient` | Any armor piece that participates in the Sentient Armor upgrade system. Equipping or removing one recalculates the full-set bonuses and Curios slots. |
| `sentient_upgrade_set/sentient` | Sentient Helmet, Chestplate, Leggings, Boots | The four pieces that make up the Sentient Armor set. Rituals that act on the set (Evolve, Penance, Upgrade Removal) require the chest piece to be in this tag. |
| `anointments` | Every anointment item | Anointment items accepted by the smithing table apply recipe. *26.1 only.* |
| `anointable` | Empty | Base items accepted by the smithing table apply recipe. Fill it with the tools that should accept anointments through the smithing table. *26.1 only.* |
| `anointable/melee` | `#minecraft:swords`, `#minecraft:axes` | Items that can receive melee-category anointments. |
| `anointable/mining` | `#minecraft:pickaxes`, `#minecraft:shovels`, `#minecraft:axes` | Items that can receive mining-category anointments. |
| `anointable/bows` | Bow, Crossbow | Items that can receive bow-category anointments. |
| `anointable/weapons` | `#neovitae:anointable/melee`, `#neovitae:anointable/bows` | Items that can receive any-weapon anointments. |
| `altar/runes`, `altar/bloodstones`, `altar/t3_capstones` to `t6_capstones`, `altar/anima_comparator` | Item forms of the matching block tags | Item-side mirrors of the altar block tags, for recipes and item matching. Keep them in step with the block tags when you retag altar materials. |

### Item Category Tags

Nothing in the mod reads these. They exist so filters in other mods (backpack tag filters, pipe filters, sorting systems) and datapack recipes can match a whole family of NeoVitae items at once.

**Location:** `data/neovitae/tags/item/`

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `orbs` | All six tier tags below | Every Orb of Vitae. |
| `orbs/tier_1` to `orbs/tier_6` | One orb each: Novicius, Discipulus, Magus, Veneficus, Dominus, Divinus | A single orb tier. |
| `tools` | The three tool tags below plus the Spiritus Gauge | Every hand-held utility item that is not a weapon or mining tool. Also added to `c:tools`. |
| `tools/ritual` | Ritual Diviner (both), Ritual Configurator, Ritual Designer | Items used to lay out, configure and inspect rituals. |
| `tools/scribe` | Arcane Scribe Tool, Air, Fire, Water, Earth and Tenebrae Scribe Tools | Alchemy array and rune inscription tools. |
| `tools/routing` | Node Router | Routing network tools. The Node Router is also in `c:tools/wrench`. |
| `sigils` | Every sigil, including the Sigil of the Damned | All sigil items. |
| `activation_crystals` | Weak, Awakened and Creative Activation Crystals | Ritual activation crystals. |
| `teleposer_foci` | Teleposer Focus, Enhanced Teleposer Focus, Reinforced Teleposer Focus | Teleposer foci. |
| `dungeon_keys` | Simple, Mine, Mine Entrance, Standard and Boss Keys | Dungeon keys. |
| `throwing_daggers` | Throwing Dagger, Amethyst Throwing Dagger, Syringe Throwing Dagger, Tipped Throwing Dagger | Throwing daggers. |

### Athanor Tool Tags

**Location:** `data/neovitae/tags/item/athanor_tool/`

Every Athanor recipe names its tool by tag. The parent tag `athanor_tool` contains every child, and `athanor_tool/furnace` contains the three furnace children.

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `athanor_tool` | All tags below | Anything the Athanor accepts in its tool slot. |
| `athanor_tool/cutting_fluids` | Basic, Intermediate, Advanced Cutting Fluid | Cutting recipes. |
| `athanor_tool/resonator` | Resonator, Primitive Crystalline Resonator, Hellforged Resonator | Resonance recipes (dungeon stone conversion and others). |
| `athanor_tool/reverter` | Sanguine Reverter | Reversion recipes that break runes and other crafted blocks back into parts. |
| `athanor_tool/hydration` | Primitive Hydration Cell | Hydration recipes (clay from dust or terracotta, and others). |
| `athanor_tool/lingering_flask` | Lingering Alchemy Flask | Athanor potion recipes such as tipped throwing daggers. |
| `athanor_tool/furnace` | The three furnace tags | Any furnace-type tool. |
| `athanor_tool/furnace/smelting` | Primitive Furnace Cell, Lava Crystal | Runs vanilla smelting recipes in the Athanor. |
| `athanor_tool/furnace/blasting` | Empty | Runs vanilla blasting recipes in the Athanor. |
| `athanor_tool/furnace/smoking` | Empty | Runs vanilla smoking recipes in the Athanor. |

### Anointable Item Tags

Each anointment is restricted to a specific item tag. If a tool's id is not in the matching tag, right-clicking the anointment onto it (or applying it in a smithing table) does nothing. Add modded weapons, tools, or custom bows to these tags to make them valid targets.

**Built-in assignments** (source: `AnointmentRegistrar.java`):

| Anointment | Tag |
|------------|-----|
| Honing Oil (Melee Damage) | `neovitae:anointable/melee` |
| Holy Water | `neovitae:anointable/melee` |
| Plunderer's Glint (Looting) | `neovitae:anointable/melee` |
| Soft Coating (Silk Touch) | `neovitae:anointable/mining` |
| Fortuna Extract (Fortune) | `neovitae:anointable/mining` |
| Miner's Secrets (Hidden Knowledge) | `neovitae:anointable/mining` |
| Slow-burning Oil (Smelting) | `neovitae:anointable/mining` |
| Void Essence (Voiding) | `neovitae:anointable/mining` |
| Iron Tip (Bow Power) | `neovitae:anointable/bows` |
| Archer's Polish (Bow Velocity) | `neovitae:anointable/bows` |
| Dexterity Alkahest (Quick Draw) | `neovitae:anointable/bows` |
| Vampiric Edge (Spiritus Drain) | `neovitae:anointable/weapons` |
| Repairing Salve (Weapon Repair) | `neovitae:anointable/weapons` |

**Example, adding a modded bow to Iron Tip:**

```json
{
  "replace": false,
  "values": [
    "tetra:modular_bow",
    "some_mod:magic_bow"
  ]
}
```

For one-off anointment applicability (for example restricting Honing Oil to Netherite swords only), a Java addon can declare its own tag such as `neovitae:anointable/iron_tip_only` and pass it to `appliesTo(...)` in `AnointmentRegistrar`. The call accepts any `TagKey<Item>`.

### Entity Tags

**Location:** `data/neovitae/tags/entity_type/`

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `telepose_blacklist` | Empty | Entities the Teleposer refuses to move. |
| `well_of_suffering_blacklist` | Empty | Entities the Well of Suffering ritual will not damage for EV. |
| `ritual_boss_blacklist` | Ender Dragon, Wither, Warden | Entities treated as bosses by rituals. The Grounding ritual skips them unless it is running with Spiritus Invictus. |
| `no_sacrifice` | Empty | Entities whose sacrifice value is zero. The Well of Suffering, Torment Nexus and dungeon spike traps grant no EV for them. Use it for summoned servants or utility mobs. |
| `no_sentient_training` | `dummmmmmy:target_dummy` (optional) | Entities that do not train Sentient Armor upgrades when hit. Add target dummies and other punching bags here. |
| `loyal_friends_blacklist` | Empty | Tamed animals the Array of Loyal Friends will not summon, and will not store or revive on death. |
| `vortex_blacklist` | All Kindred Spirits companions (optional) | Entities the Vortex Array ignores. They are not pulled, and tagged endermen can still teleport away. |
| `deny_imprisonment` | Ender Dragon, Wither, Warden | Mobs the Array of Imprisonment ignores. A spawner next to the array will not be rebound to one of these when it dies nearby. |
| `nexus_custom_death_loot` | `thaumaturge:wisp` (optional) | Mobs whose drops come from their own death code instead of a loot table. For these, the Torment Nexus and Deus Torment Nexus let each sampled mob run one AI step, then collect what its death code drops, in addition to its loot table. Add mobs here when the nexus yields EV for them but none of the items they drop when killed by hand. |

### Fluid Tags

**Location:** `data/neovitae/tags/fluid/`

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `essentia_vitae` | Essentia Vitae source and flowing | Any Essentia Vitae fluid. |
| `essentia_vitae_source` | Essentia Vitae source | Still Essentia Vitae only. |
| `essentia_vitae_flowing` | Essentia Vitae flowing | Flowing Essentia Vitae only. |
| `animated_spiritus` | Animated Spiritus source and flowing | Any Animated Spiritus fluid. |
| `animated_spiritus_source` | Animated Spiritus source | Still Animated Spiritus only. |
| `animated_spiritus_flowing` | Animated Spiritus flowing | Flowing Animated Spiritus only. |

The Array of Liquified Experience reads the conventional `c:experience` fluid tag, which NeoVitae populates with its own Liquified Experience. To make the array use another mod's experience fluid, set `liquified_experience.preferred_fluid` in the server config rather than editing the tag.

### Damage Type Tags

**Location:** `data/neovitae/tags/damage_type/`

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `self_sacrifice` | `neovitae:self_sacrifice` | Damage that counts as self-sacrifice. The Self Sacrifice Sentient Armor upgrade only trains from damage in this tag. |
| `tough_ignored` | `#minecraft:is_fire`, `#minecraft:is_explosion`, `#minecraft:is_fall`, `#minecraft:is_projectile` | Damage types that do not train the Tough (physical protection) Sentient Armor upgrade. |

### Altar Tier Tags

**Location:** `data/neovitae/tags/neovitae/altar_tier/`

| Tag | Default contents | Purpose |
|-----|------------------|---------|
| `valid_tiers` | `weak`, `apprentice`, `mage`, `master`, `archmage`, `transcendent` | Altar tier definitions the multiblock validator and the guide book consider. A custom tier must be added here or it is never checked. See [Altar Tier Customization](#altar-tier-customization). |

### Sentient Upgrade Tags

**Location:** `data/neovitae/tags/neovitae/sentient_upgrades/`

These are covered under [Upgrade Tags](#upgrade-tags) in the Sentient Armor Upgrades section below.

### Curios Slot Tags

**Location:** `data/curios/tags/item/`

When Curios is installed, these tags decide which NeoVitae items fit each slot. Add your own items to them, or remove NeoVitae's with `"replace": true`.

| Tag | Default contents |
|-----|------------------|
| `charm` | Fast Miner, Green Grove, Magnetism, Frost, Holding, Divination, Seer and Suppression sigils, Experience Tome, Spiritus Gauge |
| `necklace` | Petty through Grand Spiritus Gems |
| `bracelet` | Upgrade Tome, Training Bracelet |
| `sentient_armour_socket` | Everything in the three tags above |

### Conventional Tags NeoVitae Populates

NeoVitae adds its own items and blocks to the shared `c:` tags so other mods' recipes pick them up. These are safe to extend but rarely need editing.

| Tag | Contents |
|-----|----------|
| `c:ingots/hellforged`, `c:ingots` | Hellforged Ingot |
| `c:raw_materials/hellforged`, `c:raw_materials` | Raw Demonite |
| `c:storage_blocks/hellforged` (block and item) | Hellforged Block |
| `c:ores/hellforged`, `c:ores` (block and item) | Demonite Ore |
| `c:dusts/sulfur`, `c:dusts/saltpeter`, `c:dusts/corrupted`, `c:tiny_dusts/corrupted` | The matching NeoVitae dusts |
| `c:fragments/<name>`, `c:gravels/<name>`, `c:dusts/<name>` | Generated per material by the material system; see [Pack Makers Materials and Dungeons](Pack-Makers-Materials-and-Dungeons) |
| `c:tools` | `#neovitae:tools` |
| `c:tools/wrench` | Node Router |
| `c:experience` (fluid) | Liquified Experience |

---

## Loot Tables and Modifiers

### Global Loot Modifiers

**Location:** `data/neovitae/loot_modifiers/`

NeoVitae includes loot modifiers for anointments:

| Modifier | Effect |
|----------|--------|
| `smelting.json` | Auto-smelts drops (Smelting anointment) |
| `voiding.json` | Voids mundane blocks (Voiding anointment) |

**Note:** Silk Touch, Fortune, and Looting anointments are handled via NeoForge's `GetEnchantmentLevelEvent`, making them behave like real enchantments. Silk Touch supplies level 1 if the tool lacks it. Fortune and Looting add their levels to the tool's existing enchantments.

### Dungeon Loot Tables

**Location:** `data/neovitae/loot_table/chests/mines/`

Customize dungeon chest contents:

- `decent_loot.json`, general good items
- `food_loot.json`, food supplies
- `mine_key_loot.json`, keys and special items
- `ore_loot.json`, ore materials
- `smithy_loot.json`, crafting materials

---

## Sentient Armor Upgrades

Sentient armor upgrades are defined via datapack registries. See [Sentient Armor](Sentient-Armor) for the player-facing system. Each upgrade has levels with XP requirements and effects.

**Location:** `data/neovitae/neovitae/sentient_upgrades/`

Upgrades use effect components:

- Attribute modifiers (speed, damage, health, etc.)
- Status effects (fire resistance, etc.)
- Special behaviors (repair, elytra flight, etc.)

### Upgrade Tags

Control upgrade behavior with tags in `data/neovitae/tags/neovitae/sentient_upgrades/`:

| Tag | Purpose |
|-----|---------|
| `trainer` | Training entries included in the shipped `sentient_start` tag |
| `sentient_start` | Upgrades present on freshly bound armor |
| `is_downgrade` | Negative upgrades (red tooltip; applied via the Sentient Penance ritual) |
| `is_scrappable` | Can be removed individually |
| `tooltip_order` | Display order of upgrades in the armor tooltip |
| `tooltip_hide` | Hidden from tooltips |
| `trainable` | Upgrades eligible for training |

For example, the shipped `sentient_start.json` includes the trainer entries by tag:

```json
{
  "values": ["#neovitae:trainer"]
}
```

## Curios Integration

**Location:** `data/neovitae/curios/`

### Player Slots

`entities/bmplayerslots.json` defines curios slots for players.

### Sentient Armor Socket

`slots/living_armour_socket.json` configures socket slots for sentient armor upgrades.

---

## Custom Player Attributes

NeoVitae registers several custom player attributes that can be modified via equipment, effects, data packs, or addon mods using standard Minecraft attribute modifiers.

### Attribute Reference

| Attribute | Registry ID | Default | Max | Description |
|-----------|------------|---------|-----|-------------|
| Self Sacrifice Multiplier | `neovitae:player.self_sacrifice_multiplier` | 1.0 | 100.0 | Multiplier for EV gained from self-sacrifice (PercentageAttribute) |
| Bonus Sacrifice | `neovitae:bonus_sacrifice` | 0.0 | 1000.0 | % bonus to EV gained from Lamina Exhauriens mob kills |
| Bonus Self Sacrifice | `neovitae:bonus_self_sacrifice` | 0.0 | 1000.0 | % bonus to EV gained from Lamina Maleficus self-sacrifice |
| Bonus Spiritus | `neovitae:bonus_spiritus` | 0.0 | 1000.0 | % bonus to Spiritus drops from sentient weapons and soul snares |
| Sigil Cost Reduction | `neovitae:sigil_cost_reduction` | 0.0 | 100.0 | % reduction to all sigil EV costs (capped near zero, minimum 1 EV) |
| Blood Siphon | `neovitae:blood_siphon` | 0.0 | 1024.0 | Each point converts 1% of damage dealt into EV, up to `siphon_cap` (default 95%) |
| Blood Shield | `neovitae:blood_shield` | 0.0 | 100.0 | Each point prevents 1% of incoming damage, up to `shield_cap` (default 95%), and drains EV for what it prevents |

### Blood Siphon Details

When a player with Blood Siphon deals damage:

- **EV gained** = damage_dealt × (min(blood_siphon_value, siphon_cap) / 100) × multiplier
- **Against players.** The default multiplier is 250. The attacker gains the calculated EV even if the target has less to lose. The target loses up to that amount and gets Anima Severance for 10 seconds.
- **vs Mobs (PvE):** the attacker gains EV in their network. Multiplier = configurable (default: 50).
- Example (PvE): Blood Siphon 25 (Sigil of the Damned), deal 10 damage to a mob = 10 × 0.25 × 50 = 125 EV gained.
- Example (PvP): Blood Siphon 25, deal 10 damage to a player = 10 × 0.25 × 250 = 625 EV for the attacker. A target with only 100 EV loses those 100.

### Blood Shield Details

When a player with Blood Shield takes damage:

- **Damage reduction** = 1% per attribute point (Blood Shield 50 = 50% reduction).
- **Hard cap:** `shield_cap`, default 95%, applied to Blood Shield from every source.
- **EV cost** = damage_prevented × configurable multiplier (default: 100).
- If insufficient EV: partial shield uses available EV, remaining damage passes through.
- Example: Blood Shield 30, take 20 damage = 6 damage prevented, costs 600 EV, take 14 damage.

### Server Configuration

**File:** `config/neovitae-server.toml`

Blood attribute multipliers under `[blood_attributes]`:

| Config Key | Default | Description |
|-----------|---------|-------------|
| `siphon_player_multiplier` | 250 | EV per point of damage converted by Blood Siphon vs players, also drained from them |
| `siphon_mob_multiplier` | 50 | EV per point of damage converted by Blood Siphon vs mobs |
| `siphon_cap` | 95 | Highest percentage of damage Blood Siphon can convert |
| `shield_cap` | 95 | Highest percentage of damage Blood Shield can prevent, from any source |
| `shield_lp_cost_multiplier` | 100 | EV cost per damage point prevented by Blood Shield |
| `deus_sanguinis_cooldown` | 200 | Ticks between Deus Sanguinis training credits |
| `deus_sanguinis_min_ev` | 500 | EV the network must spend between credits to earn one |
| `deus_sanguinis_exp_per_credit` | 1.0 | Experience each training credit gives |

The client config (`config/neovitae-client.toml`, `[effects]`) has `blood_siphon_streams`: `ORB_ONLY` (default) draws only the stream from kills siphoned into an offhand Orb of Vitae, `ALL` also draws Blood Siphon attribute streams, and `NEVER` draws neither.

Vitae Links under `[vitae_link]`:

| Config Key | Default | Description |
|-----------|---------|-------------|
| `range` | 32 | Blocks along each axis that a Vitae Link or Orb Vitae Link can reach to an Ara Vitae, from 1 to 64 |

Hellforged equipment under `[hellforged]`:

| Config Key | Default | Description |
|-----------|---------|-------------|
| `upgrade_points` | 100 | Upgrade Points a Hellforged chestplate adds on top of the Deus Sentient Evolution's 600 |
| `training_multiplier` | 1.5 | Training experience multiplier for a Hellforged chestplate; tomes and rituals are not affected |
| `armor_helmet` / `armor_chestplate` / `armor_leggings` / `armor_boots` | 1 / 2 / 1 / 1 | Armor added to each Hellforged Sentient piece |
| `armor_toughness` | 3.0 | Armor toughness added to each Hellforged piece |
| `knockback_resistance` | 0.1 | Knockback resistance added to each Hellforged piece |
| `damage_multiplier` | 1.3 | Attack damage multiplier while holding a Hellforged Sentient tool or Lex Vitae |
| `floor_damage` | 2.0 | Flat damage added to Hellforged Sentient tools before the multiplier (needs `netherite_floor`) |
| `drain_multiplier` | 0.75 | Spiritus drain per swing for Hellforged tools |
| `netherite_floor` | true | Hellforged Sentient tools mine, drop and last like Netherite without Spiritus; applied when the ritual runs |
| `fire_resistant` | true | Hellforged items do not burn; applied when the ritual runs |
| `lex_growth_multiplier` | 1.5 | Growth experience multiplier for a Hellforged Lex Vitae |
| `lex_silk_toggle` | true | A Hellforged Lex Vitae can switch between Fortune and Silk Touch |

Hellforged tool Overcharge under `[sentient_tools]`:

| Config Key | Default | Description |
|-----------|---------|-------------|
| `spiritus_soft_cap` | 4000 | Carried Spiritus where Overcharge begins |
| `spiritus_max` | 32000 | Carried Spiritus where Overcharge stops |
| `overcharge_bonus` | 0.5 | Extra fraction of each Spiritus bonus gained at the maximum |
| `overcharge_drain` | true | Drain per swing rises with Overcharge |

The Ritual of Hellforging's EV costs are in the `ritual_stats` data map under `neovitae:hellforging`. What it accepts is set by item tags: `neovitae:hellforgeable` (items that can be Hellforged), `neovitae:hellforging/gem` (Prismatic Spiritus Gem) and `neovitae:hellforging/metal` (`c:ingots/hellforged`).

### Applying Attributes via Data Packs

Set the item's `minecraft:attribute_modifiers` component. On 1.21.1, the component map looks like this.

```json
{
  "minecraft:attribute_modifiers": {
    "modifiers": [
      {
        "type": "neovitae:blood_siphon",
        "id": "mypack:blood_siphon_bonus",
        "amount": 2.0,
        "operation": "add_value",
        "slot": "mainhand"
      }
    ]
  }
}
```

---

## Worked Examples

### Easier Early Game

`data/neovitae/data_maps/item/blood_orb_stats.json`:

```json
{
  "values": {
    "neovitae:blood_orb_weak": {
      "fluidCapacity": 4000,
      "animaCapacity": 15000,
      "fillRate": 5,
      "tier": 0
    },
    "neovitae:blood_orb_apprentice": {
      "fluidCapacity": 6000,
      "animaCapacity": 50000,
      "fillRate": 10,
      "tier": 1
    }
  }
}
```

To reduce a sigil's cost, override its [sigil type](#sigil-types-effect-definitions).

### Harder Rituals

`data/neovitae/data_maps/neovitae/ritual/ritual_stats.json`:

```json
{
  "values": {
    "neovitae:water": {
      "activation_cost": 1000,
      "refresh_cost": 50,
      "refresh_time": 40,
      "crystal_level": 0
    },
    "neovitae:suffering": {
      "activation_cost": 100000,
      "refresh_cost": 10,
      "refresh_time": 20,
      "crystal_level": 1
    }
  }
}
```

### Disabling Specific Rituals

Disabled rituals cannot be activated and are automatically hidden from JEI.

`data/neovitae/data_maps/neovitae/ritual/ritual_stats.json`:

```json
{
  "values": {
    "neovitae:meteor": {
      "activation_cost": 1000000,
      "refresh_cost": 0,
      "enabled": false
    },
    "neovitae:armour_evolve": {
      "activation_cost": 200000,
      "refresh_cost": 0,
      "enabled": false
    }
  }
}
```

For imperfect rituals, `data/neovitae/data_maps/neovitae/imperfect_ritual/imperfect_ritual_stats.json`:

```json
{
  "values": {
    "neovitae:rain": {
      "activation_cost": 5000,
      "block": "minecraft:water",
      "enabled": false
    }
  }
}
```

### Adding Custom Altar Rune Blocks

`data/neovitae/tags/block/altar/runes.json`:

```json
{
  "replace": false,
  "values": [
    "minecraft:crying_obsidian",
    "#c:storage_blocks/amethyst"
  ]
}
```
