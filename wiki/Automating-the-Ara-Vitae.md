# Automating the Ara Vitae

## Filter the altar's single slot

An [Ara Vitae](Ara-Vitae-and-Runes) leaves the finished item in the slot where it received the ingredient. Give the supplying and extracting pipes different filters. With a [Routing Network](Routing-Network), set up the two item faces this way.

1. Point an **Output Node** from your ingredient store at the altar. Whitelist one ingredient, such as deepslate. The basin accepts one item at a time.
2. Point an **Input Node** at the altar to send products to storage. Blacklist the ingredient so the node leaves it in place during the craft, or whitelist the exact product you want. With a chain of slate recipes, the altar can start refining the product again if it stays in the basin.
3. Supply EV by sacrifice or connect a fluid Output Node to the altar from a Blood Tank. If the basin runs dry, the recipe stalls and may lose progress.

## With a Vitae Link

Use a **Vitae Link** when you want to stop at a particular slate or keep input and output separate. It binds to the nearest altar within 32 blocks. Server operators can change this distance with the `range` option in the `vitae_link` section of the server config. Sneak and use the idle Link to set its maximum recipe tier, up to one below the altar's tier. For example, a tier 2 Link on a tier 3 altar stops at Tabula Animata.

Feed the altar EV. Pipe ingredients into any face of the Link except the bottom and collect finished products from any face. The input holds one item. Empty the output slot before feeding another. Several Links can queue work with different tier settings. The altar handles its own crafts first, then serves one waiting Link at a time, giving higher tiers priority.

### Processing patterns

Use the Link's sided item slots to set up a processing pattern in a storage network. Send the ingredient to any face except the bottom and return the finished item from any face. The Link's tier setting needs to agree with the pattern. For eight Tabula Animata from deepslate, set the Link to tier 2 and supply **64,000 EV** for all three stages (8 × 8,000 EV).

## With an Orb Vitae Link

Combine a Vitae Link, two iron ingots and a colorless glass block. Place the Orb Vitae Link within 32 blocks of the altar, then use it with a bound orb to seat it. Use an empty hand to retrieve the orb.

The Orb Vitae Link transfers basin EV into the orb owner's [Anima](Blood-Orbs-and-Anima). One Link has five times the orb's normal fill rate, including the altar's Speed Rune bonuses. Multiple active Orb Vitae Links share the rate. They pause while the altar or its crafting Links have work, when the Anima reaches its fill limit, or while the Orb Vitae Link receives a redstone signal.

A comparator beside the Orb Vitae Link measures the owner's Anima against the orb's **base** fill limit. It can give a full signal before a rune-boosted orb finishes charging. If you want to reserve EV for a craft, measure the basin with a second comparator and power the Orb Vitae Link when the basin runs low.

No Link can withdraw more than the basin currently holds. For example, a Divinus Orb with 162 Reinforced Speed Runes gives a nominal rate of 52,640 EV per tick. Ten Reinforced Capacity Runes give the basin room for 50,000 EV, so even a full basin supplies at most **50,000 EV** in that tick.

## When the input buffer stays full

A pipe fills the altar's **input buffer**. On a bare altar it holds 1,000 mB and moves up to 20 mB into the basin every 20 ticks. The altar also fills its output buffer, so the basin can take time to show a gain.

If the input buffer stays full, use **Displacement Runes** for larger transfers or **Acceleration Runes** for more frequent pulses. **Capacity Runes** help accept bursts by enlarging both buffers and the basin. If the input buffer runs empty, check the supply and your router's Stack and Speed Upgrades.

With CC: Tweaked installed, a computer can read altar and Link values directly. See [CC: Tweaked](CC-Tweaked).
