# Automating Spiritus

Set up the crystal farm and its storage in one chunk, then put an output in each chunk where you spend [Spiritus](Spiritus-Aspects-and-Crystals). A Spiritus Aura Gauge helps you see which part of the setup is running short. Figures below use the Minecraft 26.1.2 defaults.

## The life cycle

1. **Seed a cluster.** Leave air above a Crystallarium Maleficum and supply at least 99 of the Aspect you want. The Crystallarium uses the strongest Aspect. After 50 seconds of qualifying growth it spends 99 and places the first spire.
2. **Grow it out.** A cluster can hold seven spires. Each new spire costs 45 of the cluster's own Aspect by default. An aspected cluster that can't draw enough of its own type can fall back to Raw at 90 per spire and 60% speed.
3. **Harvest.** Put the cluster within reach of a [Crystallum Fractura](Rituals) ritual. It harvests a seven-spire cluster down to one, yielding six crystals before Fortune. Put a chest above the Master Ritual Stone for the drops. You can move the chest position with the Ritual Configurator.
4. **Return the crystals.** Connect an Input Routing Node at the harvest chest to an Output Routing Node beside an unpowered Spiritus Crucible. Link both to a [Master Routing Node](Routing-Network) and enable their machine-facing sides. The crucible burns one crystal when its Aspect is below 50, adding up to 50 before ritual bonuses.
5. **Store the surplus.** Attune a Spirit Accumulator to that Aspect and lock it. It draws up to 25 per tick from what the chunk holds above 30, leaving room for the crucible to accept more crystals. Its reserve holds 1,000.

The ritual checks the cluster's own Aspect in the harvest chunk for Fortune. With 30 or less, you get six crystals. At 54 you get Fortune II, and at 77 you get Fortune III. At Fortune III, one harvest drops 6, 12, 18 or 24 crystals.

## Making an aspected farm

To start a Ruina, Nihilum, Vindicta or Invictus cluster, use that catalyst on a fully grown Raw cluster. It restarts with a single spire of the new Aspect.

Carry an Animus Mote for each conversion. The catalyst and one mote are consumed. Burn the new cluster's harvested crystals to build up its Aspect in the chunk. Once it's the strongest Aspect and reaches 99, a Crystallarium can seed it directly.

Use a matching catalyst on an existing cluster to speed up its growth tenfold. The next ten spires cost 25 of their Aspect each instead of 45. The cluster can hold two full doses. This use doesn't take a mote.

## The closed loop

The ritual doubles crystal growth and gives incoming Spiritus a 25% bonus in the affected chunks. Use the Ritual Configurator on the Master Ritual Stone to direct the bonus from Raw injections into a selected Aspect. A crystal grown for 45 and burned for 50 already earns 5 before that bonus. Keep some crystals out of the return line when you need them for crafting.

## Banking the surplus

Right-click the Accumulator to cycle through the Aspects, then sneak-right-click to lock your choice. Or use a crystal of the desired Aspect to select and lock it in one step. You keep the crystal.

To change Aspect, sneak-right-click to vent up to 50 into the chunk. When the Accumulator is empty, sneak-right-click again to unlock it. Drawing it dry through the network leaves it locked. If you break the block, its stored Aspect and charge stay with it.

Place the Accumulator within 16 blocks of a Master or a linked routing node. You can also link it with a Node Router. The network draws from its reserve, and the local Aura refills it.

Open the Spiritus tab on an Output or Omni Routing Node. Choose an Aspect, or All Aspects, and set Keep to the amount you want in the node's chunk. The node can supply the Aura without a block attached.

Put the Accumulator in the farm chunk and the output in your work chunk. If both handle the same Aspect in the same chunk, the Accumulator takes back anything the output supplies above 30. Use a separate locked Accumulator for each Aspect.

## Running multiple Aspects

Keep a separate chunk for each Aspect you want the Crystallarium to seed reliably. Each farm can feed an Accumulator on the same [routing network](Routing-Network). Use the Spiritus tab on an Output or Omni Routing Node at the destination to select one Aspect or All Aspects. For a short route without a network, a Spiritus Conduit draws up to one unit per tick per richer neighbor and Aspect, checking 16 blocks away in each cardinal direction.
