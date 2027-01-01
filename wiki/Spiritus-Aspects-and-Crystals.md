# Spiritus, Aspects and Crystals

Collect **Spiritus** to fuel the [Hellfire Forge](Hellfire-Forge-and-Sentient-Equipment) and power Sentient Tools. Loose Spiritus, the charge in your gem and the Aura in a chunk are separate stores. A Spiritus Crucible lets you move charge between a gem and the Aura. The amounts below use the Minecraft 26.1.2 defaults.

## Harvesting Spiritus

Hit a hostile mob with a Throwing Dagger to apply Soul Snare. Kill it while the mark lasts to collect Raw Spiritus. Once you have a Sentient Sword, you can harvest Spiritus with the sword itself.

Bring loose Spiritus to the Hellfire Forge to make a Petty Spiritus Gem. Its recipe needs only one Spiritus, along with Glass, a Gold Ingot, Redstone Dust and Lapis Lazuli. The Sentient Spear can also harvest Spiritus on Minecraft 26.1.2.

## Spiritus Gems

| Gem | Capacity | Minimum / spent to craft |
| --- | --- | --- |
| Petty | 64 | 1 / 1 |
| Lesser | 256 | 60 / 20 |
| Common | 1,024 | 240 / 50 |
| Greater | 4,096 | 1,000 / 100 |
| Grand | 16,384 | 4,000 / 400 |

Sneak and use a charged gem on a Monster Spawner or Trial Spawner to pick it up. The default cost is 200 Spiritus. The dropped block keeps its spawner settings.

Use a gem to move some of its Spiritus into compatible storage you're carrying. Each use transfers at most a tenth of the held gem's capacity. A Petty Spiritus Gem holds 64.

## The Spiritus Aura

An unpowered crucible drains a gem or loose Spiritus into the chunk. It burns a crystal for 50 Spiritus when the chunk holds less than 50 of that Aspect. Apply redstone to reverse the transfer and fill a gem from the Aura.

Use a Spiritus Aura Gauge to check the chunk you're standing in. Each Aspect has a separate cap of 100 by default. A Spiritus Conduit can draw Aura in from neighboring chunks.

Each conduit checks 16 blocks north, south, east and west. It draws toward its chunk when a neighboring chunk has more of the same Aspect. Chain conduits from the farm toward your worksite to share the supply.

### Aura Gauge

Carry a Spiritus Aura Gauge to see a bar for each Aspect. From the top down, they show Raw, Ruina, Invictus, Nihilum and Vindicta.

Sneak to see numerical values. Each Aspect has a separate limit of 100 by default. Move the display with the Edit HUD Layout key if it covers another readout.

### Spirit Accumulator

Right-click the Accumulator to cycle through the Aspects, then sneak-right-click to lock your choice. Or use a crystal of the desired Aspect to select and lock it in one step. You keep the crystal.

To change Aspect, sneak-right-click to vent up to 50 into the chunk. When the Accumulator is empty, sneak-right-click again to unlock it. Drawing it dry through the network leaves it locked. If you break the block, its stored Aspect and charge stay with it.

A locked Accumulator draws up to 25 Spiritus per tick from the amount above 30 in its chunk. When the buffer fills, it stops collecting. Its glow shows its Aspect and how full it is.

Open the Spiritus tab on an Output or Omni Routing Node. Choose an Aspect, or All Aspects, and set Keep to the amount you want in the node's chunk. The node can supply the Aura without a block attached.

## Crystallized Spiritus

Place a Crystallarium Maleficum in the chunk where you've been feeding Spiritus into the Aura. Leave the block above it empty.

By default the chunk needs at least 99 of its strongest Aspect. After 1,000 ticks of qualifying growth (50 seconds), the Crystallarium spends 99 to form the first spire. The cluster can then grow to seven spires.

A cluster grows from its own Aspect when at least 0.5 is available, even if another Aspect is more abundant. A new spire costs 45 by default. If its own Aspect is scarce, it can use Raw Spiritus instead at 90 per spire and 60% growth speed.

Carry more than 512 Spiritus of a single Aspect. Right-click a cluster with an empty hand to harvest one crystal, leaving at least one spire to regrow. To relocate a cluster, mine the block and replant it.

One harvested crystal returns 50 Spiritus to a crucible. A spire grown for 45 of its own Aspect therefore yields 5 more than it cost. A Crystallum Fractura ritual harvests mature clusters and can send their drops into storage.

## The Five Aspects

| Aspect | Sentient weapon effect |
| --- | --- |
| Raw | Increases damage as you carry more Spiritus. |
| Ruina | Can inflict Wither on a target you strike. |
| Vindicta | Improves attack and movement speed. |
| Invictus | Can grant Absorption after a kill. |
| Nihilum | Trades attack speed for higher damage. |

To fill a gem with an Aspect, burn its crystals in a Spiritus Crucible. Then put an empty gem in the crucible and apply redstone to draw Spiritus back out of the chunk.

A charged gem holds one Aspect. An empty gem in a powered crucible tries Raw first, then Ruina, Nihilum, Invictus and Vindicta. Use a chunk with just the Aspect you want if an empty gem keeps filling with the wrong one.

Use a Sentient Tool to update its attunement after changing gems. The largest total in your inventory determines its Aspect. For example, 1,000 Raw outweighs 10 Ruina. You can use any Aspect to fuel ordinary Hellfire Forge recipes.

## Spiritus Catalysts

The Hellfire Forge makes a catalyst for each of the five Aspects. Pick one that matches the Aspect you want to grow.

To start a Ruina, Nihilum, Vindicta or Invictus cluster, use that catalyst on a fully grown Raw cluster. It restarts with a single spire of the new Aspect.

Carry an Animus Mote for each conversion. The catalyst and one mote are consumed. Burn the new cluster's harvested crystals to build up its Aspect in the chunk. Once it's the strongest Aspect and reaches 99, a Crystallarium can seed it directly.

Use a matching catalyst on an existing cluster to speed up its growth tenfold. The next ten spires cost 25 of their Aspect each instead of 45. The cluster can hold two full doses. This use doesn't take a mote.

For a harvesting and storage layout, see [Automating Spiritus](Automating-Spiritus).

## Spiritus Infusion

Place a Spiritus Gem and eligible armor or a Shield in the Hellfire Forge. The result starts empty and inherits the gem's capacity. Petty holds 64, Lesser 256, Common 1,024, Greater 4,096 and Grand 16,384. You can't infuse the same piece twice.

Charge the infused piece in a powered Spiritus Crucible. The colored bar on the item shows its Aspect and charge. Its stored Spiritus is available to effects that draw from the equipment you carry.

## Blood Mending

Wear the damaged item, hold it or keep it on your hotbar, and carry a bound Orb of Vitae. Blood Mending draws EV from the bound network to restore 3 durability per second to each item. By default one durability costs 100 EV.

Put the item in the Hellfire Forge with a Tabula Robur, Lapis Lazuli and Nether Wart. The forge needs at least 400 Spiritus and spends 200. The item keeps its enchantments. See [Blood Orbs and Anima](Blood-Orbs-and-Anima) if your item stops repairing.
