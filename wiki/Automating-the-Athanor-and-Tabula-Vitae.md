# Automating the Athanor and Tabula Vitae

Use the [Tabula Vitae](Tabula-Vitae-Flasks-and-Anointments) to make Cutting Fluid, then send it to the **tool slot** of an [Athanor](Athanor-and-Materials). Ore goes in a separate ingredient slot. The tank is for liquids measured in millibuckets. Cutting Fluid is a tool item, despite the name.

## Athanor faces

| Default face | What it reaches |
| --- | --- |
| Top | Tool slot and input fluid tank |
| Horizontal sides | Ingredient slots, bucket slots and input fluid tank |
| Bottom | Finished items and output fluid tank |

In the menu, select an empty slot and toggle which faces can reach its group. With an output selected, right-click a direction to push products into the adjacent inventory.

For a continuous ore line, equip the first Athanor with Cutting Fluid for fragmenting ore. Give the next one a Resonator to turn fragments into gravel, then send the gravel through Cutting Fluid for dust. **Smelt the dust** to get ingots. The Cutting Fluid and Resonator already occupy the tool slots for their respective stages. A Primitive Fuel Cell or Lava Crystal is a tool for the separate smelting step.

For disenchanting, equip a Sanguine Reverter, feed plain books and one enchanted item, and pipe out the resulting books and stripped item. Supply both Raw Spiritus in the chunk and EV in the machine's input tank.

## Tabula Vitae faces

Select an empty ingredient slot and enable the face that should feed it. Seat a bound orb of the required tier. Its owner needs enough EV in their Anima to pay for the recipe. Set the output slot to a different face for extraction, or right-click a direction with the output selected to push items out.

This setup can make Cutting Fluid, reagents, catalysts and anointments. For an automated **Tabula slate** line, send deepslate to an [Ara Vitae or Vitae Link](Automating-the-Ara-Vitae).

## Crafting in batches

The [Hellfire Forge](Hellfire-Forge-and-Sentient-Equipment) also has configurable slot access and output pushing. When setting up a processing pattern, keep ingredients separate, route products back to the requesting inventory, and leave the orb or Spiritus Gem available while the machine works. The [Sanguine Crafter](Sanguine-Crafter) can batch Tabula Vitae and Hellfire Forge recipes.

See [Routing Network](Routing-Network) for node configuration and [Automating Spiritus](Automating-Spiritus) for supplying the Athanor's chunk.
