# Routing Network

> *Hauling materials by hand is beneath a blood mage of your stature.*

The **Routing Network** moves items, fluids and Forge Energy between blocks. It can also supply a chunk's Spiritus aura from an accumulator linked to the same network.

For spatial transport of *blocks themselves*, see [Teleposer](Teleposer). For running an [Ara Vitae](Ara-Vitae-and-Runes) unattended from the network, see [Automating the Ara Vitae](Automating-the-Ara-Vitae).

## Nodes and conduits

Start with one Master Routing Node. Add an input and an output, or give an Omni Node both jobs.

| Block | Role |
| --- | --- |
| **Master Routing Node** | Stores the network's connections, upgrade slots and energy throttle. Use one per network. |
| **Input Routing Node** | Pulls items, fluids, or FE out of an adjacent inventory / tank / energy buffer. |
| **Output Routing Node** | Pushes items, fluids, or FE into an adjacent inventory / tank / energy buffer. |
| **Omni Routing Node** | Both of the above in one block. Each of its faces is set to Input, Output, Both, or Off. |
| **Routing Conduit** | Connects nodes that would otherwise be too far apart. |

Every network requires **exactly one Master**. All other nodes must trace a path back to it, either directly or via conduits. Input and Output nodes interact with any **adjacent** block that supports item, fluid, or energy transfer; they have no internal storage of their own.

The **[Spirit Accumulator](Spiritus-Aspects-and-Crystals)** links like an Input Node and supplies its stored Spiritus to the network.

## How Connections Happen

### Auto-Bind

Place a node or conduit within **16 blocks** of the network. It tries the nearest Master first, then the closest bound node. A violet thread shows which block it linked to. If neither is in range, it stays unbound.

### The Node Router

Use the **Node Router** to choose your own links in a crowded build or connect a run of conduits.

A right-click with the router in hand links rather than opening the node's screen, so there is no need to sneak.

- **Right-click a Master**: stores that Master's position.
- **Subsequent right-clicks on non-master nodes** within 16 blocks: binds each to the stored Master.
- **Right-click a non-master node** instead: stores *that* position. Every subsequent right-click links them, and the stored position advances to the just-clicked node. Walk down a chain and the router links step by step.
- **Shift-right-click the stored node**: cuts every link it has. Done on a **Master**, it dissolves the whole network. An unlinked node stays unlinked until you link it again; it will not rejoin a network on its own.
- **Right-click any other block, or Shift-right-click empty air**: clears the stored position.

Each successful link emits a violet arcane bolt.

## Configuring a Node Face

A new Input or Output Node starts with all six faces disabled. Open its menu to enable the face against your machine. Each face has its own filter.

Open the node's UI. The right column hosts directional buttons **D**own, **U**p, **N**orth, **S**outh, **W**est, **E**ast, with a block icon on sides facing inventories. The UI opens to the side facing an inventory by default (or Down if none does). Button orientation follows your facing direction; top is always "forward."

Use the controls on the left to configure the selected face.

- **Enable / Disable** allows or stops item, fluid and energy transfer on the selected face.
- **Items / Fluids / Energy** cycles between item filters, fluid filters and the energy switch. Output and Omni Nodes also have a **Spiritus** tab.
- **Mode**. Toggles the filter behavior. See below.

The center of the UI is the **ghost grid**, a nine-wide field the currently-selected side uses to record what it permits or denies. When you fill the visible slots, a fresh **page** opens automatically; the **<** and **>** arrows above the grid page through them, so a single face can hold as many filters as you need. **Priority** buttons raise and lower the side's weight; **higher priority is served first** within the network.

### Items

With the **Items** tab selected, left-click a slot while holding an item to copy it into the ghost; right-click to clear. If JEI is installed, you can also drag an item straight from it onto a slot.

| Mode | Empty grid | Grid with ghosts |
| --- | --- | --- |
| **Whitelist** | Nothing passes | Only listed items pass |
| **Blacklist** | Everything passes | Everything except listed items passes |

#### Match Rules

By default a ghost matches its exact item. **Shift-right-click** a ghost to open its match rules and widen or narrow what it stands for:

- **Any item**: the ghost stops caring which item it is. Combine it with a property below for filters such as "every non-stackable item".
- **Any item from the same mod** as the ghost.
- **Tag**: any item carrying one of the ghost's tags, such as `#minecraft:logs`. Tick several and an item needs only one of them.
- **Properties**: Stackable, Non-stackable, Damaged, Undamaged, Enchanted, Not enchanted, Renamed. An item must have every property you tick.
- **Components**: when the ghost carries data components (enchantments, custom data and the like), tick the ones an item must share with it.

Rules combine: an item must satisfy all of them. A ghost with rules set lists them in its tooltip.

### Fluids

The **Fluids** tab works the same way; left-click with a bucket or fluid vessel to copy its contents into the ghost, or drag a fluid from JEI onto a slot. Fluids support a third mode unavailable to items, **Auto-Match**, which mirrors whatever fluid is currently in the neighbor tank. This is the default for fresh sides, so an enabled face pointing at a [Blood Tank](Ara-Vitae-and-Runes) begins moving Essentia Vitae immediately.

### Keep Amounts

Each **Whitelist** ghost can carry an optional **keep amount**, shown in the corner of the slot. **Scroll** over the slot to raise or lower it; hold **Shift** for larger steps and **Ctrl** for larger still. **Zero means unlimited.** What the number does depends on the node's role:

- On an **Output** face it is a **target**. The node fills the destination until it holds that many of the item (or that many millibuckets of the fluid), counting what is already there, then stops. Use it to keep a machine topped up: keep 64 fuel in a furnace, keep 8000 mB of lava in a tank.
- On an **Input** face it is a **reserve**. The node leaves that many behind in the source and pulls only the surplus, so a buffer is never drained dry.

Keep amounts apply only to **Whitelist** ghosts; Blacklist and Auto-Match ignore them. A fresh ghost starts at zero (unlimited), and replacing a ghost resets its amount.

### Energy

Energy has **no whitelist or blacklist**. The **Energy** tab carries a single **Energy: On / Off** switch per face, and it starts **On**, so an enabled face moves Forge Energy to compatible neighbors alongside items and fluids exactly as before. Switch it off on a face you want carrying only items or fluids. Beyond that switch, the gates are the face's **Enable** flag and the Master's **Energy Throttle**; face priority applies to energy the same way it does to items.

### The Omni Node

The **Omni Routing Node** is one block that plays both parts. Its interface is the same as any other node's, except the **Enable** button is replaced by a **Face** button cycling **Off / Input / Output / Both**. Set the face against a chest to Input and the face against a furnace to Output, and one node runs the whole line.

Everything else works exactly as it does on the dedicated nodes: per-face item and fluid filters, keep amounts, priority, the Energy switch, and the Spiritus tab. **Both** makes a face pull *and* push, which is only useful against a block that should be topped up and drained on the same side; give it filters or keep amounts, or it will happily shuffle a stack back and forth.

It is crafted in the [Tabula Vitae](Tabula-Vitae-Flasks-and-Anointments) from an **Input Node**, an **Output Node**, a **diamond**, and a **Lesser Spiritus Gem**, on a **tier 2** orb for **2,500 EV**.

The Omni Node has **no connection stubs**. Where the other nodes grow a visible nub toward whatever they are attached to, the Omni Node is a bare twelve-sided crystal that throws a spark toward each face it is actually working: **blue** where it pulls, **orange** where it pushes. A face that is Off, or that faces a block with nothing to route, stays dark.

### Spiritus

The **Spiritus** tab on Output and Omni Nodes stocks the node's **own chunk** from [Spirit Accumulators](Spiritus-Aspects-and-Crystals) on the network. You don't need an adjacent tank.

Set both values for the chunk you want to stock.

- **Type**. Cycles through **Off**, the five Aspects (Raw, Ruina, Nihilum, Vindicta, Invictus) and **All Aspects**. Off disables the channel for this node; All Aspects stocks every Aspect the network can supply, each to the same Keep figure.
- **Keep**. The amount of that Aspect to maintain in the node's chunk. Adjust in steps of **10**, or **100** with **Shift** held, up to **1000**. Zero disables the channel.

The node stops at the Keep target or the chunk's Aura ceiling, whichever comes first. The default ceiling is **100 per Aspect**. Spiritus uses the **Up** face's priority. Choose the aspect and Keep amount even if you aren't using the node's sides for other channels.

Since no neighbor block is involved, an Output Node dedicated to Spiritus can sit alone in the chunk it feeds. Place one in each chunk that needs Aura and let the network keep them all supplied.

See [Automating Spiritus](Automating-Spiritus) for the full supply chain.

## The Master Routing Node

The Master is where you tune the network's behavior as a whole.

### Stack and Speed Upgrades

The Master has two upgrade slots, each accepting one upgrade type:

- **Routing Stack Upgrade** (stack slot, up to **64**) raises the **transfer ceiling** for all three resource types at once. A base operation moves **16 items**, **1,000 mB of fluid**, and **10,000 FE**; each upgrade adds another **16 items / 1,000 mB / 10,000 FE** on top.
- **Routing Speed Upgrade** (speed slot, up to **19**) shortens the **pulse interval**. The base rate is one operation every **20 ticks** (one second); each upgrade shaves off one tick, so 19 upgrades bring it down to one operation every tick.

### Energy Throttle

Below the upgrade slots sits an **Energy (FE/t)** field. The value you type is the rate the network **requests** from the energy channel each pulse, defaulting to **500 FE/t**.

The label beside the throttle shows the maximum rate allowed by your Routing Stack Upgrades. The network uses the lower of that maximum and your throttle setting.

Lower the throttle if a destination is drawing power faster than your generators can replace it.

> The throttle only affects Forge Energy. Item and fluid transfer rates scale automatically with Routing Stack Upgrades.

## Smelting cobblestone automatically

Pull cobblestone from a generator, smelt it into stone and send the stone to storage.

1. **Master Routing Node** somewhere central, within auto-bind range of every worker node.
2. **Input Node** against the cobble generator's chest. Enable the face, items tab, **Whitelist**, drop cobblestone into a ghost slot.
3. **Output Node** against the input side of your furnaces. Enable, **Whitelist** + cobblestone ghost.
4. **Input Node** against the output side of the furnaces. Enable the face and whitelist stone.
5. **Output Node** against storage. Enable the face and whitelist stone so other items can't fill the chest.

If all four are within 16 blocks of the Master or a previously-linked node, they auto-bind. Look for four violet threads. If any miss, hit them with the Node Router.

## Extending a network

### Chained Conduits

A single auto-bind is limited to 16 blocks, but a **chain** of conduits can extend arbitrarily far. Each new conduit auto-binds to the previous one, inheriting the same Master.

### Unloaded chunks

The Master remembers the network's connections. Keep the Master and active Input and Output Nodes loaded. The conduits between them can be in unloaded chunks. Breaking a conduit updates the paths through it.

### Repairing a network

Once a minute, the Master checks its loaded connections and removes missing nodes. A node moved to new coordinates clears its saved links and looks for a Master.

An administrator can rebuild the connections with `/neovitae routing rescan` while looking at or standing near the Master. This clears its saved connections and scans nearby loaded chunks again.

## Practical Tips

- If nothing moves, check the Enable flag on both ends.
- Give a critical destination a higher priority so it receives materials first.
- Start at the default 500 FE/t and increase it if generation keeps up.
- Use Fluid Auto-Match on a tank that already holds the fluid you want to move. Use a whitelist to choose the fluid yourself.
- To move a spawner or a roomful of blocks, see the [Teleposer](Teleposer).

## Why router upgrades may not fill the altar faster

Routing upgrades raise the network's transfer ceiling, but the receiving block must have room. The Ara Vitae accepts piped fluid into a separate **input buffer**, not directly into its visible basin.

With no runes, the input buffer holds **1,000 mB** and transfers **20 mB every 20 ticks** into the basin: **20 mB per second** at normal game speed. A base router already delivers up to 1,000 mB per operation. Once the buffer is full, even an upgraded router can only replace the 20 mB that the altar has moved out of it. The altar also fills a separate output buffer, which can delay the visible basin rising.

- **Displacement Runes** (registered as Dislocation runes) increase the amount transferred per altar pulse.
- **Acceleration Runes** shorten the interval between altar pulses.
- **Capacity Runes** enlarge the basin and its input/output buffers. A larger buffer helps accept bursts, but does not increase sustained internal transfer speed by itself.
- **Routing Stack Upgrades** increase delivery per network operation; **Routing Speed Upgrades** make those operations more frequent. Neither bypasses the altar's limits.

Upgrade altar flow first if its input buffer stays full. Upgrade the router when it cannot keep that buffer supplied. These limits also apply to other pipes and fluid-transfer systems.
