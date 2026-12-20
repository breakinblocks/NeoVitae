# Pack Makers Overview

To change orb capacity or ritual upkeep, edit the matching data map. Recipes, tags and loot tables use their usual datapack directories.

- [Data maps and recipes](Pack-Makers-DataMaps-and-Recipes) gives file paths, field names and examples.
- [Materials and dungeons](Pack-Makers-Materials-and-Dungeons) covers ore processing, Almost Unified, scripting events and custom room assets.
- [API Overview](API-Overview) covers Java addons.

## Getting Started

Create a datapack for your world, put its `pack.mcmeta` at the root and add the files you want to override under `data/`.

### Directory Layout

```
your_datapack/
├── pack.mcmeta
└── data/
    └── neovitae/
        ├── data_maps/
        │   ├── block/
        │   │   └── altar_rune_stats.json
        │   ├── item/
        │   │   ├── blood_orb_stats.json
        │   │   ├── sigil_stats.json
        │   │   └── spiritus_gem_max.json
        │   └── neovitae/
        │       ├── ritual/
        │       │   └── ritual_stats.json
        │       └── imperfect_ritual/
        │           └── imperfect_ritual_stats.json
        ├── neovitae/
        │   ├── altar_tier/
        │   └── sigil_type/
        ├── recipe/
        ├── tags/
        ├── loot_table/
        └── loot_modifiers/
```

Schematic JSON for dungeon rooms lives under `assets/<namespace>/schematics/`, not `data/`. See [Pack Makers Materials and Dungeons](Pack-Makers-Materials-and-Dungeons) for the full dungeon authoring flow.

Use `"replace": false` to extend a tag. Run `/reload` after editing recipes or tags. Changes that register new material items need a full restart.

## Developer Tools

### Ritual Designer

`neovitae:ritual_designer` is an OP-gated developer item used to capture an in-world rune layout and emit the matching `gatherComponents` Java snippet for a new `Ritual` subclass. It has no crafting recipe; grant it with `/give @s neovitae:ritual_designer`. You'll need operator permission even if you're in Creative.

**Workflow:**

1. Build the desired ritual: place a Master Ritual Stone at the center, then arrange any of the seven `*_ritual_stone` blocks around it.
2. Hold the Ritual Designer. **Sneak + Right-click** any block to mark **Corner 1**, then **Sneak + Right-click** a second block to mark **Corner 2**. The two corners define the AABB to scan. Marking a third corner resets Corner 1.
3. **Right-click the Master Ritual Stone**. The scanner walks every position in the AABB, recording only blocks whose class is one of the seven `BlockRitualStone` variants (mapped to `EnumRuneType.BLANK/WATER/FIRE/EARTH/AIR/DUSK/DAWN`). Air and any non-rune block, including the master stone itself, are ignored.
4. The generated method body is delivered to the operator's client via the `neovitae:ritual_code` payload and copied to the system clipboard. The same lines are also echoed in chat between `=== RITUAL CODE START ===` / `=== RITUAL CODE END ===` markers so you can copy them from chat.
5. **Sneak + Right-click in air** clears both corners and plays an extinguish sound.

**Output format:**

The snippet uses `addRune(...)` with positions relative to the master stone. When every Y layer in the scan contains the same `(x, z, rune)` set, the generator collapses them into a `for (int layer = lo; layer <= hi; layer++)` loop; otherwise the runes are emitted as individual `addRune` calls sorted by `y`, then `x`, then `z`.

```java
@Override
public void gatherComponents(Consumer<RitualComponent> components) {
    addRune(components, 1, 0, 0, EnumRuneType.WATER);
    addRune(components, -1, 0, 0, EnumRuneType.WATER);
    addRune(components, 0, 0, 1, EnumRuneType.FIRE);
    addRune(components, 0, 0, -1, EnumRuneType.FIRE);
}
```

**Conflict detection:** before printing, the scanned `(offset, runeType)` set is compared against every registered ritual's layout (honoring datapack `neovitae:ritual_layout` overrides). If an identical layout is already registered, the tool aborts and reports the colliding ritual's id so you can change the layout.

**Tooltip and state:** the item tooltip lists the control scheme, highlights that OP is required, and shows the currently-stored Corner 1 / Corner 2 coordinates. Corner positions are stored on `neovitae:ritual_corner1` / `neovitae:ritual_corner2` `BlockPos` data components on the stack itself, so different operators can keep independent selections.

## Console Commands

See [Commands](Commands) for operator tools, including `/neovitae altar`, `/neovitae ritual active <player>` and `/neovitae generate-materials`.
