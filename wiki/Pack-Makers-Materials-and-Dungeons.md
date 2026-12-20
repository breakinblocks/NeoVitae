# Pack Makers: Materials and Dungeons

Use this page to register ore-processing materials, handle crafting events or package a dungeon room. For recipe and tag formats, see [Data maps and recipes](Pack-Makers-DataMaps-and-Recipes).

## Data-Driven Material System

NeoVitae reads its material definitions at startup, registers items for the requested stages and generates their assets and recipes in memory. See [Athanor and Materials](Athanor-and-Materials) for the player-facing system.

### Config File

**Location:** `config/neovitae/materials.json`

Each entry defines a processable material:

```json
{
  "name": "tin",
  "color": "#C8C8D0",
  "stages": ["fragment", "gravel", "dust"],
  "smelt_to": "yourmod:tin_ingot",
  "smelt_xp": 0.7,
  "ore_tag": "c:ores/tin",
  "raw_tag": "c:raw_materials/tin",
  "ingot_tag": "c:ingots/tin",
  "display_name": "Tin",
  "generative": true,
  "gen_ore": "",
  "gen_raw": ""
}
```

| Field | Required | Description |
|-------|----------|-------------|
| `name` | Yes | Unique material name. Used in item IDs (`neovitae:tin_dust`). |
| `color` | Yes | Hex color for item tinting (e.g. `#C8C8D0`). |
| `stages` | Yes | Processing stages to create: `fragment`, `gravel`, `dust`. |
| `smelt_to` | No | Item ID for smelting output. Omit to skip smelting recipes. |
| `smelt_xp` | No | XP from smelting (default: 0). |
| `ore_tag` | No | Tag for ore blocks (e.g. `c:ores/tin`). Enables ore processing recipes. |
| `raw_tag` | No | Tag for raw materials (e.g. `c:raw_materials/tin`). |
| `ingot_tag` | No | Tag for ingots/gems (e.g. `c:ingots/tin`). Enables ingot-to-dust recipe. |
| `display_name` | No | Override display name. Defaults to capitalized material name. |
| `id_overrides` | No | Map to override generated item IDs per stage. |
| `generative` | No | Whether this ore feeds NeoVitae's generation systems (Prismatic Demonite drops, dungeon iron-ore deposits, meteors). Defaults to `true`. Set `false` to exclude the ore. |
| `gen_ore` | No | Preferred ore block id for generation (e.g. `"thermal:nickel_ore"`). Use when a material resolves to multiple ore blocks (stone/deepslate variants, cross-mod duplicates) and you want generation to use one specific block. Defaults to the material's whole `c:ores/<name>` tag, or to the unified ores in it when [Almost Unified](#almost-unified) is installed. |
| `gen_raw` | No | Preferred raw item id for Prismatic Demonite drops (e.g. `"thermal:raw_nickel"`). Use when a material's `raw_tag` resolves to multiple items and you want drops to use one specific item. Defaults to every item in the material's `raw_tag`, or to the unified items in it when [Almost Unified](#almost-unified) is installed. |

### Auto-Generated Content

For each material, the system automatically generates:

- **Items**. Fragment, gravel, and/or dust items with color-tinted base textures.
- **Tags**. `c:fragments/{name}`, `c:gravels/{name}`, `c:dusts/{name}`.
- **Smelting / blasting recipes**. Dust to output item (if `smelt_to` is defined).
- **Athanor recipes**. Full ore processing chain (ore/raw -> fragments -> gravel -> dust).
- **Tabula Vitae recipes**. Ore to dust, fragments to gravel with corrupted dust.
- **Item models and translations**. Generated in-memory, no files needed.

For `smelt_to`, use the ID of an item your pack provides.

### Ore Generation Injection

Set `generative` to include a material in the pool for dungeon ore placement, drops and meteor recipes that reference generative ores.

- **Prismatic Demonite drops**. Mining Prismatic Demonite in the dungeon drops a raw item from the eligible generative materials.
- **Dungeon iron-ore deposits**. The hand-placed ore in dungeon rooms (armory, ore cavern, crane) is swapped at placement time for a random spread of generative ores.
- **Meteor ritual**. The default meteors include a weighted entry pointing at the generative ore set, so summoned meteors carry the pack's ores.

Dungeon ore placement and meteor recipes can draw blocks from `neovitae:generative_ores`. Prismatic Demonite selects raw item drops.

To pull a single ore out of all of this, set `"generative": false` on its material entry. When a material maps to more than one candidate (a stone and deepslate variant, or duplicate ores/raw items from several mods), pin the exact output: `gen_ore` chooses the block used by the block-placing systems (dungeon deposits, meteors) and `gen_raw` chooses the raw item used by Prismatic Demonite drops. Without them, generation uses the material's whole `c:ores/<name>` tag and `raw_tag` respectively. With Almost Unified installed, that default narrows to the unified ores and raw items (see below).

### Almost Unified

With [Almost Unified](https://github.com/AlmostReliable/almostunified) installed, NeoVitae follows the pack's unification with no extra setup. This needs NeoVitae 1.1.61 or newer on Minecraft 1.21.1. It was tested with Almost Unified 1.5.0.

#### Ore and Raw Material Generation

Meteors, dungeon iron-ore deposits and Prismatic Demonite drops only produce the blocks and items Almost Unified unifies to. Stone variants stay separate, so a deepslate ore becomes the unified deepslate ore. JEI, EMI and the book's meteor catalog list the same reduced set, so meteor recipes stay visible in EMI with `emi_strict_hiding` turned on.

For each material, the first rule that applies wins:

1. `gen_ore` / `gen_raw`, when set.
2. The Almost Unified target of each block or item in the material's tag.
3. The whole tag, for anything Almost Unified does not unify.

In a meteor recipe, a plain block id is always placed as written. A tag entry such as `#c:ores/tin` is unified the same way as the generative ore pool.

#### Recipes

NeoVitae registers its own Almost Unified plugin. Every NeoVitae recipe type has its inputs and outputs unified, including the Athanor's `guaranteed_outputs` and `chance_outputs`.

#### NeoVitae's Dusts

Each material's dust is added to `c:dusts/<name>`, a tag Almost Unified unifies by default. When a mod with a higher priority has a dust in that tag, NeoVitae's dust is hidden and the Athanor and Tabula Vitae give that mod's dust instead. The generated smelting and blasting recipes are rewritten to take the whole tag, so the replacement dust still smelts to the material's `smelt_to` item. This also makes dusts from other mods smeltable where they were not before, such as Mekanism's diamond dust.

Fragments and gravels are not in Almost Unified's default tags and are left alone.

To keep NeoVitae's dusts as the pack's dusts, edit `config/almostunified/unification/materials.json` in one of these ways:

| Setting | Change | Result |
|---------|--------|--------|
| `mod_priorities` | Add `"neovitae"` above the other dust mods | NeoVitae's dusts become the unified dusts for every material |
| `priority_overrides` | Add an entry such as `"c:dusts/iron": "neovitae"` | NeoVitae's dust wins for that tag only |
| `ignored_tags` | List the dust tags, such as `"c:dusts/iron"` | Those tags are left out of unification and every dust stays visible |

### Auto-Discovery Command

**`/neovitae generate-materials`**. Requires op permissions.

Scans all `c:ores/*` tags from installed mods and:

1. Discovers ore materials not already in the config.
2. Looks up smelting recipes to find the output item.
3. Falls back to `c:ingots/{name}` or `c:gems/{name}` tag matching.
4. Extracts the ore's characteristic color from its block texture (filtering out stone-colored pixels).
5. Appends new material entries to the config.

A game restart is required after running the command for new items to appear.

### First-Run Auto-Discovery

When the materials config is missing, the mod automatically runs the ore discovery process after the world loads. Any detected ores are added to the config and a notification is sent to players on join indicating a restart is needed.

### Adding a Custom Material Manually

1. Open `config/neovitae/materials.json`.
2. Add a new entry to the JSON array.
3. Restart the game.
4. The new material's items, models, tags, and recipes appear automatically.

### Removing a Material

Remove the entry from `materials.json` and restart. Its generated item IDs will no longer be registered.

---

## KubeJS Event Hooks

NeoVitae posts these events on the NeoForge game event bus. In KubeJS 2101.7 on Minecraft 1.21.1, register a native listener with `NativeEvents.onEvent`. Each craft at tier 3 or higher has a 10% chance to double its output, up to the item's stack limit. Use `$` before the nested event name.

```js
// kubejs/startup_scripts/altar_bonus.js
NativeEvents.onEvent('com.breakinblocks.neovitae.common.event.AraVitaeCraftEvent$Crafting', event => {
    if (event.getTier() >= 3 && Math.random() < 0.1) {
        const output = event.getOutput().copy()
        output.setCount(Math.min(output.getMaxStackSize(), output.getCount() * 2))
        event.setOutput(output)
    }
})
```

For a ritual, use `RitualEvent$Activate` to inspect its player and crystal level before activation, or `RitualEvent$Perform` to skip work on a particular tick. Both accept `event.setCanceled(true)`. For an imperfect ritual, `ImperfectRitualEvent$Activate` also exposes the catalyst stats and EV cost.

### Event Reference

| Event Class | Cancellable | Description |
|------------|-------------|-------------|
| `RitualEvent$Activate` | Yes | Before ritual activates |
| `RitualEvent$Activated` | No | After ritual activated |
| `RitualEvent$Perform` | Yes | Before each ritual tick |
| `RitualEvent$Stop` | No | When ritual stops |
| `ImperfectRitualEvent$Activate` | Yes | Before imperfect ritual |
| `ImperfectRitualEvent$Activated` | No | After imperfect ritual |
| `AraVitaeCraftEvent$Crafting` | Yes | Before altar craft completes |
| `AraVitaeCraftEvent$Crafted` | No | After altar craft completes |
| `ItemBindEvent` | Yes | When binding item to player |
| `SentientArmourEvent` | No | Sentient armor experience and level-up events |
| `AlchemyArrayCraftEvent$Crafting` / `$Crafted` | Before only | Before and after an array craft |

To register a new ritual implementation, see [API Overview](API-Overview).

## Custom Dungeon Rooms

The [Endless Dungeon](The-Endless-Dungeon) is assembled from a registry of **dungeon rooms**, each composed of one or more NBT structures plus a JSON definition. Package the room definition and pool JSON with a Java addon. The room loader reads these resources from the classpath. A world datapack can supply the structure NBT.

### File Layout

NeoVitae's room data lives under `assets/<namespace>/schematics/` (not `data/`). NBT structures live under `data/<namespace>/structure/`. Two parallel directory trees:

```
data/neovitae/structure/                    # NBT structures placed in-world
├── four_way_corridor.nbt
├── straight_corridor.nbt
├── t3_entrance.nbt
├── mini_dungeon/
│   ├── armoury.nbt
│   ├── crypt.nbt
│   ├── farm.nbt
│   ├── library.nbt
│   └── portal_nether.nbt
├── mines/
│   └── mine_key.nbt
├── standard/                               # full-size rooms (challenge tower, etc.)
└── ritual/                                 # ritual rooms

assets/neovitae/schematics/                 # JSON room definitions
├── four_way_corridor.json
├── t3_entrance.json
├── mini_dungeon/...
├── standard/...
├── mines/...
└── room_pools/                             # pool lists (weight;room_id)
    ├── connective_corridors.json
    ├── tier1/mini_dungeon.json
    ├── standard/standard_rooms.json
    └── special/mine_entrances.json
```

When loaded, a room definition is resolved by `ResourceLocation` (e.g. `neovitae:four_way_corridor`) and its JSON is fetched from `/assets/<namespace>/schematics/<path>.json`. The NBT structures it references live at `data/<namespace>/structure/<path>.nbt`.

### Room Definition Schema

A room definition is a single JSON object with these fields (output of `DungeonRoomProvider` in the NeoVitae repo):

| Field | Type | Description |
|-------|------|-------------|
| `structureMap` | `{ "<namespace:path>": {x,y,z} }` | One or more NBT structures and their placement offsets relative to the room origin. Multiple structures can share an offset; the synthesizer picks one at random per generation. |
| `descriptorList` | Array of `{minimumOffset, maximumOffset}` | One or more AABB regions describing the room's collision footprint. Used to reject overlap with other rooms. |
| `doorMap` | `{ "<doorType>": { "<facing>": [{x,y,z}, ...] } }` | Door positions grouped by door type (`default`, `mine`, custom) and facing direction (`north`, `south`, `east`, `west`). |
| `indexToDoorMap` | `{ "<index>": [{x,y,z}, ...] }` | Groups doors into numbered indices. Doors in the same index share the same connected-room-pool list. |
| `indexToRoomTypeMap` | `{ "<index>": ["<roomPoolId>" or "#<id>" or "$<id>"] }` | For each index, the list of room pools eligible to attach. Prefix `#` = special pool, `$` = deadend pool, no prefix = normal pool. |
| `requiredDoorMap` | `{ "<wantedDoorType>": [{x,y,z}, ...] }` | When a door at a position needs the connected room to expose a specific door type (used by waterway/asymmetric connectors). |
| `doorCoverMap` | `{ "<index>": {minimumOffset, maximumOffset} }` | Per-index AABB of blocks filled in when a door is sealed (no room connects). Default is a 3×3×1 frame in front of the door. |
| `dungeonWeight` | Integer | Spawn weight in the parent pool. Default 1. |
| `oreDensity` | Float | 0.0 - 1.0. Fraction of raw dungeon stone in the room converted to Demonite Ore (drops raw demonite) or, more rarely, Prismatic Demonite. |
| `spawnLocation` | `{x,y,z}` | Player spawn offset (entrance rooms only). |
| `controllerOffset` | `{x,y,z}` | Dungeon-controller block offset (entrance rooms only). |
| `portalOffset` | `{x,y,z}` | Portal/exit offset (entrance rooms only). |

### Example: A Four-Way Corridor

The shipped `four_way_corridor.json` puts all four doors in group 1. Each door can choose from the same room pools.

```json
{
  "controllerOffset": { "x": 0, "y": 0, "z": 0 },
  "descriptorList": [
    {
      "minimumOffset": { "x": 0, "y": 0, "z": 0 },
      "maximumOffset": { "x": 11, "y": 6, "z": 11 }
    }
  ],
  "doorCoverMap": {},
  "doorMap": {
    "default": {
      "north": [ { "x": 5, "y": 0, "z": 0 } ],
      "south": [ { "x": 5, "y": 0, "z": 10 } ],
      "west":  [ { "x": 0, "y": 0, "z": 5 } ],
      "east":  [ { "x": 10, "y": 0, "z": 5 } ]
    }
  },
  "dungeonWeight": 1,
  "indexToDoorMap": {
    "1": [
      { "x": 5, "y": 0, "z": 0 },
      { "x": 5, "y": 0, "z": 10 },
      { "x": 0, "y": 0, "z": 5 },
      { "x": 10, "y": 0, "z": 5 }
    ]
  },
  "indexToRoomTypeMap": {
    "1": [
      "neovitae:room_pools/standard/standard_rooms",
      "neovitae:room_pools/connective_corridors",
      "#neovitae:room_pools/special/mine_entrances",
      "#neovitae:room_pools/standard/mine_key"
    ]
  },
  "oreDensity": 0.0,
  "portalOffset": { "x": 0, "y": 0, "z": 0 },
  "requiredDoorMap": {},
  "spawnLocation": { "x": 0, "y": 0, "z": 0 },
  "structureMap": {
    "neovitae:four_way_corridor": { "x": 0, "y": 0, "z": 0 }
  }
}
```

All four doors share index `1`, which connects to a mix of standard rooms, connective corridors, and special pools.

### Room Pools

A room pool is a JSON list of `"weight;namespace:room_id"` strings, served from `assets/<namespace>/schematics/room_pools/<path>.json`:

```json
[
  "2;neovitae:four_way_corridor",
  "3;neovitae:overlapped_corridor",
  "4;neovitae:straight_corridor",
  "2;neovitae:t_corridor"
]
```

When the synthesizer needs to attach a room to a door, it picks an entry weighted-random from the named pool, rotates it to match the door facing, and validates that none of its `descriptorList` AABBs overlap an existing placed room.

The shipped pools cover:

| Pool | Used by |
|------|---------|
| `room_pools/connective_corridors` | Doors that prefer hallways |
| `room_pools/standard/standard_rooms` | Standard dungeon room slots |
| `room_pools/tier1/mini_dungeon` | T3 entrance interior rooms |
| `room_pools/standard/standard_deadend` | Deadend fillers for standard tier |
| `room_pools/mines/*` | Mine-tier rooms, corridors, entrances |
| `room_pools/special/mine_entrances` | Doors that may upgrade to a mine entrance |
| `room_pools/standard/mine_key` | Mine key special rooms |

### Authoring a New Room

1. **Build the room** in a creative test world. Use a Structure Block to save it as an NBT file.
2. **Drop the NBT** into `data/<your_namespace>/structure/<path>.nbt`. The path you choose here is the same path you'll use in `structureMap`.
3. **Author the JSON definition** at `assets/<your_namespace>/schematics/<room_id>.json` using the schema above.
   - Place door positions at the **outside edge** of where the door block sits (the door cover AABB will fill in around it).
   - Set `descriptorList` to fully enclose the structure footprint plus any overhangs.
   - For irregular rooms (e.g. an L-shape), use multiple rectangles in `descriptorList`.
4. **Add the room to a pool** by adding its weighted ID to a pool packaged under `assets/<your_namespace>/schematics/room_pools/`.
5. **Register the id**: a small Java addon needs to call `DungeonRoomRegistry.registerUnloadedDungeonRoom(ResourceLocation.fromNamespaceAndPath("your_namespace", "your_room_id"))` during mod setup. Register new pool IDs with `registerUnloadedDungeonRoomPool` and reference the pool from a room that can lead to it. On 26.1.2, use `Identifier` for these IDs.

### Tips

- **Reference NeoVitae's generated JSONs** in the repo at `src/generated/resources/assets/neovitae/schematics/`. They show several door arrangements (single door, multi-level, asymmetric waterway connectors, multi-NBT rooms).
- **Indices group doors** that should accept the same neighbor pool. A four-way corridor with one index attaches anything to any door; a station with `index: 1` north/south for mine corridors and `index: 2` east for a side passage attaches different pools per direction.
- **Ore density is per-room**: the fraction of raw dungeon stone converted to Demonite Ore (and occasionally Prismatic Demonite). Mines use 0.2-0.4, ore-cavern rooms 0.6, mine-key/deadend rooms 0.8.
- **`/neovitae dungeon-showcase`** places every registered structure NBT in a grid for visual review. Use this to verify your NBT loads correctly before wiring up the JSON definition.

---

## Telepose Blacklist

NeoVitae exposes two `telepose_blacklist` tags that prevent the Teleposer from moving blocks or entities. See [Teleposer](Teleposer) for the player-facing tool.

### Block Tag

**Location:** `data/neovitae/tags/block/telepose_blacklist.json`

Add a block to keep the Teleposer from moving it. For example, a pack can protect a reactor core.

```json
{
  "replace": false,
  "values": [
    "minecraft:bedrock",
    "minecraft:end_portal_frame",
    "some_mod:reactor_core"
  ]
}
```

### Entity Tag

**Location:** `data/neovitae/tags/entity_type/telepose_blacklist.json`

Add an entity type to keep bosses or quest NPCs in place.

```json
{
  "replace": false,
  "values": [
    "minecraft:wither",
    "minecraft:ender_dragon",
    "some_mod:quest_villager"
  ]
}
```

Both tags resolve at telepose time; changes take effect after `/reload`.
