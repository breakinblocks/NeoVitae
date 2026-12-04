# Ara Vitae and Runes

The **Ara Vitae**, the Altar of Life, turns offerings of blood into **Essentia Vitae (EV)**. Place an ingredient in the basin with your main hand. Use an empty hand to take it back. The altar holds one item and starts with room for 10,000 EV.

## Your first orb

Place a diamond on the bare altar and stay within four blocks. When a tier 0 recipe needs EV, the altar can draw half a heart at a time from nearby players who aren't carrying an orb. It stops drawing from anyone at three health points or less. The diamond needs **2,000 EV** to become a **Novicius Orb of Vitae**.

Use the new orb once to bind it. After that, using it in your main hand offers your own blood to a basin within five blocks. If there's no basin with room, the orb stores the EV for later. See [Blood Orbs and Anima](Blood-Orbs-and-Anima).

Red motes rise as the altar spends EV. If it runs dry partway through a craft, a recipe with a drain penalty loses progress. A sacrifice that overfills the basin goes into an overflow reserve with room for up to **20 times the basin's capacity**. The reserve refills the basin each tick as space opens. A Seer's Sigil shows how much is waiting.

## Tier construction summary

Build each new ring one block below the last and keep the inner rings in place. The Scriptura Vitae shows the full layout for each tier. A Blank Rune fills a structural slot. A specialized rune in an active slot also grants its bonus.

| Tier | Total runes | What to add |
| --- | ---: | --- |
| 0 | 0 | The Ara Vitae itself. |
| 1 | 8 | A 3×3 ring around the block directly below the basin. Only the four cardinal slots grant rune bonuses at this tier. |
| 2 | 24 | Add 16 runes at radius 3. Put Blood Stained Glass atop four pillars at the cardinal points. All 24 rune slots now grant bonuses. |
| 3 | 52 | Add 28 runes at radius 5. Put Bloodstone Brick capstones at the four diagonal corners. |
| 4 | 100 | Add 48 runes at radius 8. Place Hellforged Blocks at the four cardinal points on the same level as the new ring. |
| 5 | 172 | Add 72 runes at radius 11. Top the four outer pillars with Crystal Clusters or Crystal Cluster Bricks. |

A **Crystal Cluster** takes sculk, a Tabula Aetherea, a Weak Blood Shard and a Nether Star in the [Hellfire Forge](Hellfire-Forge-and-Sentient-Equipment). A Crystal Cluster or Crystal Cluster Brick in a valid bookshelf position supplies 15 enchanting power.

## Tabula

The altar can keep refining a tablet the moment the next recipe becomes available. Collect the grade you need or set a tier limit on a Vitae Link.

| Minimum tier | Ingredient | Result | EV for this step |
| ---: | --- | --- | ---: |
| 0 | Deepslate | Tabula Rasa | 1,000 |
| 1 | Tabula Rasa | Tabula Robur | 2,000 |
| 2 | Tabula Robur | Tabula Animata | 5,000 |
| 3 | Tabula Animata | Tabula Spiritus | 15,000 |
| 4 | Tabula Spiritus | Tabula Aetherea | 30,000 |

If you're short of deepslate, a tier 0 altar turns cobblestone into cobbled deepslate for 50 EV each. Smelt it into deepslate. To make **Tabula Vials** for anointments, take a Tabula Rasa and five glass blocks to the [Tabula Vitae](Tabula-Vitae-Flasks-and-Anointments).

A **Tabula Ampoule** comes from a Syringe Throwing Dagger. Break one near an altar to offer 500 EV before self-sacrifice bonuses.

## Rune families

Reinforced runes use Netherite Scrap and Hellforged Parts. Use a Sanguine Reverter in the [Athanor](Athanor-and-Materials) to recover the base rune.

| Rune | Ordinary | Reinforced |
| --- | --- | --- |
| Speed | Adds 20% to the base craft and orb transfer rates. | Adds 40%. |
| Acceleration | Takes 1 tick off the 20-tick charging and fluid transfer interval. | Takes 2 ticks off. The minimum interval is 1 tick. |
| Capacity | Adds 20% of base basin and buffer capacity. | Adds 40%. |
| Augmented Capacity | Multiplies capacity by 1.075 after the additive bonuses. | Multiplies it by 1.155625, equivalent to two ordinary runes. |
| Charging | Banks 10 EV per pulse before Speed bonuses. | Banks 20 EV per pulse. Both grades give the same storage capacity. |
| Efficiency | Multiplies the recipe's loss of progress when starved of EV by 0.85. | Multiplies it by 0.7225. |
| Sacrifice | Adds 10% of base EV from a creature sacrifice delivered to the altar. | Adds 20%. |
| Self-Sacrifice | Adds 10% of base EV when the altar receives your blood. | Adds 20%. |
| Displacement | Multiplies fluid transferred per pulse by 1.2. | Multiplies it by 1.44. |
| Orb | Adds 20% of a seated orb's base Anima fill limit. | Adds 40%. |

**Charging** lets an idle altar save EV for its next craft. Stored EV pays the recipe cost immediately. Each ordinary Speed Rune increases the charge stored per pulse by 10%, and each reinforced Speed Rune adds 20%. Each Charging Rune can store 1,000 EV. When basin capacity exceeds 20,000 EV, multiply that storage by basin capacity divided by 20,000.

## Redstone and automation

A comparator beside the altar reads the basin. With Blood Stained Glass directly beneath the altar and a bound orb in the basin, it reads the owner's Anima relative to that orb's fill limit, including Rune of the Orb bonuses. For a pulse when a craft finishes, place a Redstone Lamp or Note Block beneath the altar.

Fluid pipes use separate input and output buffers. Each holds 10% of the basin's capacity. A new altar moves up to 20 mB through each buffer per second at normal tick speed. Its output buffer can fill even when no pipe is extracting.

## Vitae Link

Transmute an Ara Vitae in a tier 1 or higher altar for **1,500 EV** to make a Vitae Link. Place it within eight blocks of the altar. A crimson thread marks the connection. Sneak and use the idle Link to choose a tier, up to one below the altar. A tier 3 altar with its Link set to tier 2 can take deepslate all the way to Tabula Animata and stop there.

Use the Link with an ingredient to insert one item by hand. Use it again after the craft to collect the result, or during a craft to cancel that step and recover its current ingredient. Feed one item at a time through any face except the bottom. Collect the finished item from below before feeding another.

The altar handles its own work first. Multiple Links share one altar, with one Link crafting at a time and higher-tier jobs taking priority. See [Automating the Ara Vitae](Automating-the-Ara-Vitae) for filters, orb charging and processing patterns.
