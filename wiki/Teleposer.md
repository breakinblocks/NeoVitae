# Teleposer

> *Bend space with blood, and the world rearranges itself around the wound.*

A **Teleposer** exchanges the blocks above it with the same positions above a linked Teleposer. Creatures, players and loose items in the exchange area can travel too. Check what's waiting at the other end before you step on.

For moving stacks of items, fluids or energy between machines, see the [Routing Network](Routing-Network).

## The Basic Loop

Set up a pair of Teleposers.

1. **Place two Teleposers**, one at each end of the route.
2. **Craft a Teleposition Focus** large enough to cover the blocks you want to move.
3. **Bind the Focus** to the target Teleposer by right-clicking the target block with the Focus in hand.
4. **Place the bound Focus** inside the *source* Teleposer.
5. **Apply a redstone signal** to the source Teleposer. The exchange happens instantly.

The volume above each Teleposer is swapped. Blocks above source A appear above source B, and vice versa. Entities standing in the volume go with the blocks they are standing on.

## Cost

The exchange draws EV from the focus owner's [Anima](Blood-Orbs-and-Anima).

| Cost type | Value |
| --- | --- |
| Per block position exchanged or entity moved | **1 EV per 2 blocks of distance** within one dimension, **1,000 EV** across dimensions |
| Per object cap | 1,000 EV |
| Per activation cap | 10,000 EV |

The source checks whether you can pay for the focus's full volume plus the entities at both ends, up to the activation cap. It charges for the positions and entities it actually moves.

## Teleposition Focus Tiers

Infuse an Eye of Ender in the [Ara Vitae](Ara-Vitae-and-Runes) for a basic focus. A second altar infusion upgrades it to Enhanced. Craft an Enhanced Focus with a Weak Blood Shard to make the Reinforced version.

| Focus | Volume | Typical use |
| --- | --- | --- |
| **Teleposition Focus** | **1×1×1** | A single block, a single entity, precision drops |
| **Enhanced Teleposition Focus** | **3×3×3** | Small structures: a furnace stack, a spawner room |
| **Reinforced Teleposition Focus** | **5×5×5** | Sizeable buildings: an entire workshop wing |

A focus keeps its destination until you bind it again. Keep several bound foci at your source and switch them to choose a destination.

## Redstone Activation

Any redstone signal activates the Teleposer: redstone dust running into the side, a repeater or comparator pointed at the block, a lever or button placed directly on it, or an adjacent redstone block.

The Teleposer fires on the rising edge of the signal, so a sustained signal produces exactly one exchange. The signal must drop back to zero before the next activation.

For an elevator, put a **button on the side of the Teleposer**. It resets between trips.

## Linking more than one destination

Choose which end should trigger each trip.

- **One trigger**. With a focus only at the source, that end controls the exchange in both directions.
- **Two-way**. Put a focus in each Teleposer, bound to the other end. Either end can now trigger the exchange. Both foci stay in their Teleposers.
- **Chained**: A points to B, B points to C, C points to A. Useful for round-trip patrol routes or multi-floor elevators.
- **Vertical elevators**. Stack the pair along your tower's central axis. Stand above the lower block and press a button to travel up.

## Protected Blocks: the Blacklist Tag

The **`#neovitae:telepose_blacklist`** block tag protects blocks such as bedrock. Pack authors can change it.

If either block at one position is protected, both blocks at that position stay put. Other eligible positions and entities can still move, and the Teleposer charges for those exchanges.

## Relocating Spawners

**Mob spawners and trial spawners count as ordinary blocks** to the Teleposer, and their full settings ride along, including entity NBT, spawn counts and cooldowns, current cooldown state, and any chained trial-spawner behavior. Build your grinder chamber elsewhere, then transpose the spawner *into* it.

Mob spawners and trial spawners can be added to `#neovitae:telepose_blacklist` by a pack. Check the tag if a spawner stays behind.

## Practical Patterns

### The Two-Block Elevator

Place a Teleposer at each landing and bind each one's focus to the other. Put a button on each. Stand over the Teleposer before pressing its button. The cost depends on the distance between floors.

### The Workshop Mover

Position a Teleposer under the middle of the workshop and use a Reinforced Focus. Its 5×5×5 volume extends five blocks upward. Clear the corresponding area at the destination before triggering the swap.

### The Hidden Transit Hub

Put a Teleposer at each remote site and bind its focus to your hub. At the hub, keep a focus for each return destination. Insert the one you want and press the button.

## Practical Tips

- **Test a new link** by sending a recognizable block before you ride it yourself.
- **Mark your destinations.** The Teleposer at the far end of a long link is easy to lose track of. A colored wool block, a sign, or a unique frame helps.
- **Carry a spare bound focus** if you rely on the Teleposer for your trip home.
- **If a large swap won't start**, check the focus owner's EV. The preflight check includes every position in the volume and is capped at 10,000 EV.
- For stacks of loose items or fluids, use the [Routing Network](Routing-Network).
