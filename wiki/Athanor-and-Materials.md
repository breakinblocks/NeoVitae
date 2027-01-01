# Athanor and Materials

The **Athanor** takes a tool in its top slot. Equip Cutting Fluid to cut ore, a Resonator to crush fragments, or a Hydration Cell to draw a Weak Blood Shard from Strong Tau. The recipe determines which tool and liquid you'll need.

## Operating the Athanor

By default, tools enter through the top, ingredients and bucket slots are accessible from the sides, and finished items leave through the bottom. The input tank fills from the top or sides. The bottom face drains the output tank. Select an empty slot in the menu to change access for its group. Right-click a direction with an output selected to push finished items out. See [Automating the Athanor and Tabula Vitae](Automating-the-Athanor-and-Tabula-Vitae).

For furnace recipes, equip a **Primitive Fuel Cell** or a bound **Lava Crystal** in the tool slot. A fresh Primitive Fuel Cell has 128 uses. Ordinary Athanor recipes use their own tools in that same slot, so you can process ore with Cutting Fluid without a second fuel item.

### Spiritus sensitivity

With no Raw [Spiritus](Spiritus-Aspects-and-Crystals) in the chunk, the Athanor works at half its base speed. The multiplier rises linearly to double speed at 100 Raw Spiritus. Each second spent working has a 5% chance to consume one Raw Spiritus. The [Ritual of Celerity](Rituals#automation-and-resources) doubles the pace again, or multiplies it by ten in its Deus form.

Some recipes also need specific Aspects in the chunk. If the Athanor lacks the required Spiritus, dark particles appear and the craft stalls. It spends the recipe's Spiritus when the craft completes.

### Reversion and disenchanting

The **Sanguine Reverter** comes from the [Hellfire Forge](Hellfire-Forge-and-Sentient-Equipment). Fit it to recover materials from Novicius, Discipulus, Veneficus and Magus Orbs, or to recover a base rune from its reinforced form. It also turns Magma Cream back into Blaze Powder.

To disenchant, supply plain books and a single enchanted item or enchanted book. Each operation removes one enchantment from the item and transfers it to a book. Keep **5 Raw Spiritus** in the chunk, **100 mB of Essentia Vitae** in the input tank and space in the outputs for each operation. The stripped item comes out when its last enchantment is removed.

## Ore processing

For ores with a registered processing chain, a [Tabula Vitae](Tabula-Vitae-Flasks-and-Anointments) with a tier 1 orb turns an ore block and Cutting Fluid into two dusts. The Athanor takes more steps and yields five dusts per ore block or three per raw ore before bonuses.

| Stage | Tool | Result |
| --- | --- | --- |
| Ore block or raw ore | Cutting Fluid | Five fragments per ore block or three per raw ore |
| One fragment | Resonator | One gravel, with a 50% base chance of a Tiny Corrupted Dust |
| One gravel | Cutting Fluid | One metal dust |
| One dust | Furnace | One ingot for metals with a smelting recipe |

**Basic Cutting Fluid** has 64 uses. **Intermediate Cutting Fluid** has 512 and works at 1.5 times the basic tool's speed. **Advanced Cutting Fluid** has 4,096 uses, works at twice the speed and doubles bonus-output chances. Brew them in the Tabula Vitae. Intermediate fluid uses Tau Oil, and advanced fluid also needs Hellforged Dust. A **Hellforged Resonator** doubles the normal 50% chance of Tiny Corrupted Dust per fragment.

### Getting more from a fragment

Four Tiny Corrupted Dust make one **Corrupted Dust**. At a Tabula Vitae with a tier 3 orb, one Corrupted Dust and one ore fragment make **two gravel**. For dungeon keys, take a single Tiny Corrupted Dust and two iron ingots to the Hellfire Forge to make a **Simple Dungeon Key**, an ingredient of the Mine Entrance Key.

### Raw Spiritus bonus

At the ore-to-fragment step, ordinary Cutting Fluid has no bonus chance below 5 Raw Spiritus in the chunk. The chance of one extra fragment starts at 33% at 5, reaches about 65% at 50, and reaches 100% at 100. That gives six fragments per ore block or four per raw ore at full saturation. Advanced Cutting Fluid doubles the chance, so a full chunk yields two bonus fragments. A successful bonus roll has a 2.5% chance to consume one Raw Spiritus.

## Hydration and Bloodstone Bricks

The **Primitive Hydration Cell** uses water for recipes such as clay from sand or terracotta, mud from dirt, concrete from colored powder, and mossy stonework. It can also wash dyes from building materials and advance copper oxidation. Check the recipe for the liquid it calls for.

For a **Weak Blood Shard**, use a different liquid. Equip a Hydration Cell, put **Strong Tau** in an ingredient slot and fill the tank with **3,200 mB of Essentia Vitae**. The shard and three deepslate make four **Bloodstone Bricks**, the capstones for a [tier 3 altar](Ara-Vitae-and-Runes).

## Sanguine Deus Block

Place a **Divinus Orb of Vitae** in the tool slot, a Hellforged Block in the input and **10,000 mB of Essentia Vitae** in the tank. The chunk must supply **40 each** of Raw, Ruina, Nihilum, Vindicta and Invictus. The craft consumes those amounts when it finishes.

A Sanguine Deus Block under [The Endless Quarry](Rituals) gives a radius of 255 blocks, a 511×511 footprint. A Hellforged Block gives a radius of 127.

## Bucket of Essentia Vitae

An empty bucket on a tier 0 [Ara Vitae](Ara-Vitae-and-Runes) takes **1,000 EV** to fill. The bucket holds 1,000 mB, enough to supply part of a hydration recipe or place a source in the world.
