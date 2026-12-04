# Roadmap

These are design proposals. The priority list reflects the current plan, and details can change.

## Tier 1: Core System Reworks

### Living Spiritus Fluid Creation

Living Spiritus would turn an aspect of Spiritus into fluid. Open questions include whether to make it in a Crucible or a dedicated multiblock, which recipes would consume it and whether the fluid would keep its aspect's color.

### Sentient Armor -> Manifestation Baubles

Move training progress into a Curios item so you could wear a chestplate from another mod and keep your trained upgrades. The manifestation would carry your Upgrade Tome progress and apply effects through attributes and event hooks. Separate combat, mining and survival slots are a possibility.

### Sanguine Sorcery (Spell System)

Build a spell from components and bind it to a casting sigil. Higher tiers would hold more spells, and the Spiritus aspect could change the effect. Casting would cost EV and aspect Spiritus. A data map could define costs and cooldowns for each component. The casting controls, animation, particles and sound still need designs.

### Anointments -> Sanguine Sorcery Migration

Silk Touch, Fortune and smelting are candidates for spell components. One option is to convert anointed items into unlocks before retiring the consumable anointments.

### Ritual Diviner GUI Selector

The Diviner already has a ritual selection screen and shows ritual costs. Proposed additions include filters by tier, category or aspect and a preview of the selected layout. The preview should also reflect pack overrides.

## Tier 2: Player Feedback & UX

### EV Gain Flytext

Show a floating number when a player's own sacrifice or kill adds EV. Leave out timed sources such as the Well of Suffering, and let each player turn the numbers off.

### EV Network Inspector Device

A scrying scope or display block could show your net EV per minute, identify consumers by dimension and distance, and flag heavy drains. It would need a short history of transactions with a source for each one.

### Blood Orb Scrying

Bind an orb to a marker and inspect a distant chunk, altar or ritual. The orb's tier could set the range. This could use the same screen as the EV inspector.

### Remote Interactions

A scrying focus could let you toggle a ritual, adjust an altar or open a routing node from a distance. Each action would cost EV.

## Tier 3: Routing & Automation

### Redstone Channels for Routing Nodes

Give each wireless redstone node a channel and a role as sender or receiver. Packs could set the number of channels.

### Nested Filter Support for Routing Nodes

Let one filter contain others and combine their conditions with AND, OR or NOT. You could ask for undamaged iron tools or for food that doesn't come from mobs. Existing single filters would still work.

### Dynamic Mod-Ore Support in Meteor Recipes

Shipped meteor recipes can already draw from the generative ore tag. The proposed extension would use ore discovery and material colors for more targeted meteor recipes without requiring a separate JSON file for each ore.

## Tier 4: Combat & Content

### Sigil of Transfiguration

Convert one mob into another. A data map would pair each input and output, set the EV cost and optionally require a reagent. Examples include turning a cow into a mooshroom or a zombie into a daemonium.

### Greater Sigil of Holding

Give the sigil more slots. Two possibilities are switching between saved sets and running duplicate sigils with diminishing returns.

### Mortifex Endgame Boss

Mortifex would follow the Foreman. The local Spiritus aspect could change its attack phase or the daemoniums it summons. Its drop could unlock a higher altar tier or a capstone manifestation.

### Dungeon-Only Alchemical Devices

Three proposed devices would work inside the dungeon. The Stillpool could refund half your Spiritus cost in its area, the Hourstone could slow ritual cooldowns, and the Vorhand could share EV between nearby party members.

### Ritual Spiritus Tuning UX

Show a ritual's preferred aspect balance beside the chunk's actual Spiritus at the Master Ritual Stone. A failed activation could name the aspect that's in short supply.

## Tier 5: Documentation

- Continued in-game guide (Modonomicon) updates for new systems.
- Wiki page per major new system as it ships.
- Migration notes per release for pack devs (especially the Sanguine Sorcery cutover).

## Additional Ideas

### 1. Ritual Reagents

Drop a reagent onto a Master Ritual Stone to modify its next operation. Possible effects include a wider radius, waived upkeep, a forced aspect or an immediate refresh. Packs could define reagents and costs in data.

### 2. Anima Vessels (Capturable Companions)

Bind a defeated daemonium's residue into a vessel and summon it as a temporary companion. It could fight, scout or retrieve items while drawing EV. A data map would let packs add more creatures.

### 3. Spiritus Conduits

Carry Spiritus between nonadjacent chunks. Each block and cross-dimensional hop could lose some of the transfer, with a lower loss for Ruina and a higher one for Invictus.

### 4. Personal Sanctum Sigil

Bind a sigil to a private space for ritual preparation. It could use a claimed chunk or a cell in a pocket dimension.

### 5. Aspect Ascension Perks

Track milestones such as harvesting Ruina crystals or completing rituals with an Invictus bias. Perks might increase crystal growth in loaded chunks or reduce aspect costs. The EV inspector could display progress.

### 6. Aspect Resonator Multiblock

Convert one Spiritus aspect into another at a loss. A pack could set the exchange rate, with altar tier or runes improving it.

### 7. Leyline Networks

Link Master Ritual Stones with visible runs of leyline blocks. Stones with line of sight could pass Spiritus, EV or a ritual trigger along the network.

### 8. Schematic Wand (Magical Multiblock Builder)

Record a built multiblock in a crystal, then spend the crystal, the building materials and EV to place a copy elsewhere. Larger layouts would cost more EV.

### 9. Daemonium Reliquaries

The Foreman and Mortifex could drop reliquaries. Spending EV would summon a temporary, player-bound version of the boss for another fight.

### 10. Cross-Mod Compat

Proposed integrations include the following.

- **Curios**: surface Sentient Manifestation slot if Curios is present.
- **Mekanism / Create**: tag-compat for dust/ingot interchange so Athanor materials feed into existing processing.
- **JADE**: per-block tooltip showing ritual state, altar EV, etc. tied in with divination sigil

## Tentative Priority

1. **Routing QoL** (redstone channels, nested filters).
2. **EV gain display and inspector** before scrying.
3. **Dynamic meteors**: pack-dev quality of life.
4. **Ritual Diviner screen improvements**.
5. **Sanguine Sorcery and anointment conversion** together in a major version.
6. **Sentient Manifestation** could develop alongside Sanguine Sorcery.
7. **Living Spiritus Fluid**: once Sanguine Sorcery exposes spiritus consumers.
8. **Dungeon expansion**: Mortifex, alchemical devices, vessels.
9. **Long-tail content & cross-mod compat**: sigils, reagents, conduits, perks.
