# Rituals

At Tier 2, your [Ara Vitae](Ara-Vitae-and-Runes) can make a Weak Activation Crystal and the inscription tools for a Ritual Diviner. A completed circle draws EV from the crystal owner's Anima.

## The Art of Ritual

Gather these before you lay out the circle.

- An **Activation Crystal**. At Tier 2, only the Weak Crystal is available.
- A **Master Ritual Stone** (exactly one, at the heart of every circle).
- Sufficient **Ritual Stones** to form the pattern.
- A **Ritual Diviner** to place and inscribe the stones for you. Use it in the air to open the list of rituals it can build. Sneak and use it in the air to turn the pattern.

Place the Master Ritual Stone and use the Diviner on it once. It'll take blank stones from your inventory as it builds. To preview the pattern, sneak and use the Diviner on the stone. When the circle is complete, use your bound Activation Crystal on the stone.

If the crystal says you're too weak, refill its owner's Anima. If the runes are misconfigured, check above and below the Master Ritual Stone for missing stones and obstructions.

If the stone doesn't respond, hold the crystal and press Use to bind it. A borrowed, bound crystal draws EV from its owner's Anima. Guard yours well.

A redstone signal pauses a regular Master Ritual Stone. An Inverted Master Ritual Stone runs while it's powered. A button or pressure plate lets you trigger a short burst.

## Activation Crystals

Use a bound Activation Crystal on a completed circle. Its tier determines which rituals it can activate.

- **Weak Activation Crystal** - forged in the Ara Vitae from a Lava Crystal. Activates basic rituals.
- **Awakened Activation Crystal**. Infuse a Weak Activation Crystal in a Tier 4 Ara Vitae to activate advanced rituals.

## Ritual Stones and the Diviner

The Diviner inscribes blank Ritual Stones as it builds. To paint one by hand, use an **Elemental Inscription Tool**. The tool lasts as long as you need it.

Breaking an inscribed Ritual Stone returns a blank stone. You can reuse it in the next circle.

The **Ritual Diviner** can replace grass and other replaceable blocks. Remove solid obstructions and let the Diviner try again. The base Diviner needs all four elemental inscription tools (1,000 EV each at Tier 2). To upgrade it, make two Tenebrae Inscription Tools for 2,000 EV apiece at Tier 3.

Sneak and use the Diviner in the air to rotate the pattern before building it. Check the arrow for a directional ritual such as the Ritual of Speed.

## Ritual Configurator

Right-click a Master Ritual Stone with a **Ritual Configurator** to inspect its ritual and the size of each zone. Hover over a zone to see how far you can move or extend it.

To reshape a zone, select it, press **Edit area in world**, then click two opposite corners. A zone that is a single block, such as a ritual's chest, takes one click instead. Sneak + Use in the air cancels an edit.

Rituals that draw from or deposit into a container list their chest, tank, or input/output zone here as well, so you can relocate that container instead of being forced to place it directly above the Master Ritual Stone. It defaults to the block above the stone and can be moved a few blocks away.

A few rituals add their own settings to the panel:

- **Crystallum Fractura** - an **Aspect** row. The ritual's +25% bonus on Raw **[Spiritus](Spiritus-Aspects-and-Crystals)** injections goes to the chosen Aspect instead.
- **Ritual of the Mason** - a **Fill shape**: Solid, Shell, Walls, Floor, Roof, Frame, Cylinder, Hollow Cylinder, Sphere, or Hollow Sphere.
- **Deus Endless Quarry** - a **Mining** choice between Fortune III and Silk Touch, and a **Terrain** choice: Backfill (the default) packs each mined slot with natural stone, Leave holes leaves it open, and Clear rock also removes filler rock at 10 EV per block. The terrain modes need no Spiritus.
- **Ritual of Butchering** - a **Keep per species** count.

The Configurator also links rituals to a **[Ritual Anchor](#ritual-anchor)**.

Changing an area can put more targets in reach. Check how the individual ritual charges for its work.

## Ritual Ledger

A circle left running in a forgotten corner keeps drawing on your Anima. The **Ritual Ledger** lists every ritual you have active: press Use to open a scrollable list showing each ritual's name and the position of its Master Ritual Stone. Hover over a ritual to see its dimension and the EV it draws each cycle, and click it to copy its position. Rituals paused by redstone or sitting in unloaded chunks are marked, since neither draws EV while it stays that way. Craft it from a book, two blank Ritual Stones, a gold ingot and a Tabula Robur.

Server operators can see any player's active rituals with `/neovitae ritual active <player>`.

## Ritual Anchor

A ritual works around its Master Ritual Stone, which makes it hard to fit several circles around one spot or to keep a circle out of the room it serves. The **Ritual Anchor** is a floating blood crystal on a small plinth that gives a ritual a new center.

Right-click the anchor with the Ritual Configurator, then right-click a Master Ritual Stone within 64 blocks to link them. From then on the ritual works around the anchor: its areas, chest and other zones, the Spiritus it draws from the Aura, and the streams it sends all start from the crystal instead of the stone. Repeat the link with the same anchor to unlink the stone.

- Any number of stones can share one anchor, so you can build the circles on another floor and stack their effects on a single room.
- A redstone signal on the anchor pauses every ritual linked to it. A signal on one stone still pauses only that ritual.
- If the anchor's chunk is unloaded, its rituals wait until it loads again. If the anchor is broken, its rituals stop and the owner is told which stone lost its anchor.
- Dungeon rituals cannot use an anchor.
- The crystal stays dark until a linked ritual is running. It then pulses in the color of the Spiritus its rituals draw, or blood red when they draw none or more than one kind.
- Carrying a Seer's Sigil while looking at the anchor shows the areas of every ritual linked to it.

Craft it from a Master Blood Orb or better, two blank Ritual Stones, a Tabula Spiritus and three obsidian. Server operators can change the 64 block reach with the `range` option in the `ritual_anchor` section of the server config.

## Ritual Catalog

### Combat and Soul Harvest

| Ritual | Effect |
|--------|--------|
| Well of Suffering (*The Crimson Tithe*) | Harvests Essentia Vitae from the suffering of nearby creatures. |
| Ritual of the Willing Sacrifice (*Blood Freely Given*) | Converts the practitioner's own vitality into EV. |
| The Torment Nexus (*Why It Exists*) | Server-friendly endgame EV. Reads the configurations of nearby vanilla **and** Trial Spawners, simulates the kills they would produce, and feeds the resulting EV directly to your altar; no entities are spawned, no chunks load up with corpses. With **Ars Nouveau** installed, a Containment Jar holding a creature also counts, as an ordinary spawner of that creature (four every 25 seconds on average); the jarred creature is never harmed. |
| The Ritual of Lost Souls | Watches a 21×21×21 area around the Master Ritual Stone for the moment of any non-player creature's death and drops **Spiritus Essence** at the death position, which a Spiritus Gem in your inventory absorbs on pickup. The richer the kill (Wither, Ender Dragon, Warden), the more Spiritus per drop. EV cost scales with the number of deaths processed each tick. |
| Ritual of Containment (*The Invisible Cage*) | Imprisons creatures within an invisible barrier. |
| Ritual of Expulsion (*The Warding Gale*) | Drives all creatures from your sanctum. |

### Automation and Resources

| Ritual | Effect |
|--------|--------|
| Ritual of Fallen Trees (*The Silent Axe*) | An unseen force fells every tree in its domain. |
| Ritual of Harvest (*The Reaper's Bounty*) | Reaps and replants mature crops. Drops go into a container directly above the Master Ritual Stone, or onto the ground if there is none. **Cost:** 3 EV per crop harvested, charged only when something is actually reaped; an idle field costs nothing. Refreshes every 20 ticks (1 s). If the output container has no free slot the ritual waits and charges nothing. |
| Ritual of the Shepherd (*The Tending Circle*) | Hastens the growth of young animals and coaxes ready adults into breeding, spending a little EV to feed them (no food or chest required). Raw Spiritus quickens its pulse. |
| Ritual of Butchering (*The Culling*) | Reaps grown animals in range and gathers their drops into a chest above the stone, while sparing a breeding stock. Set how many of each species to keep with the Ritual Configurator. |
| Ritual of Overgrowth (*Verdant Awakening*) | Suffuses the earth with life, hastening all growth. Crops, saplings, cactus, sugar cane, bamboo, budding amethyst and Spiritus crystals in range all receive growth ticks. **Cost:** 20 EV per growth tick applied, charged only when a block actually grows; nothing in range means no drain. Refreshes every 20 ticks (1 s), quickened to 10 ticks by **Raw Spiritus** in the chunk. **Spiritus Invictus** hydrates farmland, **Spiritus Ruina** afflicts nearby mobs with Plant Leech, **Spiritus Vindicta** scales the chance each block is grown, and **Spiritus Nihilum** feeds Tau in range so it ripens as Strong Tau with no creature standing on it, for 100 EV and 0.5 Nihilum per growth stage. |
| The Endless Quarry (*Deep Earth Communion*) | A patient, incremental ore drain. The ritual scans the column **beneath** the Master Ritual Stone (square footprint, **bedrock-deep**) and reaps each ore it finds (anything in the `neovitae:quarry_blocks` tag, which holds ores, glowstone, bone blocks, quartz blocks and gilded blackstone by default, plus AE2's fluix and certus quartz blocks when AE2 is installed). **Collection priority:** if a container (chest, barrel, ender chest, modded storage, etc.) sits **directly on top** of the master stone, the ore is inserted into it as an **item**; one ore block becomes one ore item. If there is no container, or the container is full, the ritual falls back to placing the ore **as a block** in the first empty slot of a **3×3×3 placement volume** directly above the master stone. **Cost:** 50 EV per ore moved. **Pacing:** up to **30 ores** and **1,000 solid-block checks per refresh** (open air is skipped, up to 16,384 positions per refresh) (refresh every 40 ticks / 2 s) with a saved cursor so a full sweep resumes across many refreshes. **Scan radius** scales with the block placed directly beneath the master stone: default = 3 (7×7 footprint), iron block = 7 (15×15), gold block = 15 (31×31), diamond block = 31 (63×63), netherite block = 63 (127×127), Hellforged Block = 127 (255×255), **Sanguine Deus Block = 255 (511×511)**. Unloaded chunks are pulled into memory as the scan reaches them, so a quarry tucked into a corner of base will still mine columns far from any player. Ores in claim-protected territory are left alone. **Spiritus Invictus** packs each emptied slot with the surrounding stone. **Spiritus Ruina** also destroys filler rock in range (the `neovitae:quarry_filler` tag: overworld and nether base stone, cobblestone variants, end stone), up to 30 blocks per refresh at 10 EV each, with a 10% chance to drain 0.1 Ruina on each refresh that destroys anything (at least 0.1 Ruina must be present). Use it to strip a meteor down to its ores and clear room for the next one; underground it digs a pit to bedrock. Ruina takes priority over Invictus. |
| Hymn of Siphoning (*The Thirsting Stone*) | Draws surrounding fluids into a waiting vessel. |
| Ritual of the Mason (*The Mason's Spiritus*) | Places blocks drawn from an adjacent container into the empty spaces of its area. **Shape** is chosen in the Ritual Configurator: Solid, Shell (outer skin only), Floor, Walls, Roof, Frame (the twelve edges), Cylinder, Hollow Cylinder, Sphere, or Hollow Sphere. Cylinders are vertical; hollow cylinders have open ends, while hollow spheres are closed shells. Rounded shapes fit the configured box: equal dimensions give circles or spheres, unequal dimensions give ellipses or ellipsoids. A one-block-high cylinder makes a disk or ring. Both normal and Deus Mason support these modes; range limits still count the full box. An area one block thick has no inside, so Shell fills it solid and Frame traces its outline. **Raw Spiritus** in the chunk sets both the pace and how large an area you may configure: none = 1 block per pulse and 5,000 blocks of area, 20 raw = 4 per pulse and 20,000 (reach 24), 50 raw = 8 per pulse and 80,000 (reach 40). The aura is spent as it works (0.01 raw per block), so the ritual settles at whatever pace your supply sustains; it never stalls, only slows. If the aura lapses you keep the area you configured but cannot enlarge it until the Spiritus returns. Costs 10 EV per block placed. Blocks that cannot survive where they would land are skipped rather than destroyed. |
| Ritual of the Full Spring (*The Spring Eternal*) | Places water sources. With at least 1 Raw Spiritus in the chunk, a compatible tank accepts up to 1,000 mB plus 100 mB per point of Raw Spiritus each pulse. Water and tank zones default to the same position above the Master Ritual Stone. Move a zone with the Configurator to use both. |
| Serenade of the Nether (*Infernal Invocation*) | Places lava above the stone. Put a compatible tank in the tank zone to collect buckets of lava. Raw Spiritus reduces the EV cost. |
| Ritual of the Satiated Stomach (*The Inexhaustible Feast*) | Feeds hungry players from a chest. Without suitable food, it restores up to four hunger points per player. Both methods draw EV. |
| Ritual of Celerity (*The Quickened Hearth*) | Every Athanor, Hellfire Forge, Tabula Vitae and Sanguine Crafter in an 11x7x11 area works at **twice** its usual speed, on top of anything else that speeds it up (an Athanor tool, a saturated Aura, Swift casings). A craft costs the same EV and Spiritus as it always does. **Cost:** 5 EV per second for each machine that is working; idle machines are free. Needs an Awakened Activation Crystal. Its Deus form, **Deus Celerity**, covers a 27x11x27 area at **ten times** the speed for 25 EV per working machine per second. When two Celerity rituals reach the same machine, the faster one applies. |
| Crystallum Fractura | Harvests mature crystal clusters and weaves a 2x growth aura + 1.25x spiritus injection across the chunks in range. See **[Spiritus, Aspects and Crystals](Spiritus-Aspects-and-Crystals)** for aspect bias details. |
| Ritual of Enchanted Vitae | Drop one item and its enchanted books into the 5×2×5 zone above the stone. The rite applies the highest compatible level offered for each enchantment, even above its usual limit. Books are returned by default. A conflict with another book or the item stops the rite. It names the pair, and the offending books glow for ten seconds. Pick up the item, remove the unwanted book and drop the item again. The rite lists the enchantments before charging for five seconds. Each enchantment costs 2,000 EV times its resulting level, multiplied by rarity up to fivefold. The rite draws the total at completion. |

### World-Shaping and Discovery

| Ritual | Effect |
|--------|--------|
| Dawn of the New Moon (*The Lifted Earth*) | Scoops a solid ellipsoidal volume of terrain from **below** the Master Ritual Stone and teleports it **upward** to float above the ritual, leaving a matching ellipsoidal void beneath. Each lifted block drains **10 EV**; up to 100 blocks checked per refresh, with the cursor saved between refreshes so a full lift completes incrementally. The **size of the lifted moon is set by the block directly beneath the master stone**: default = 33 across, iron block = 41, gold block = 49, diamond block = 57, **netherite block = 65**. The source volume starts at the first block found straight down from the master stone, two blocks below it on solid ground or however far below it the terrain is when the ritual is built in the air, and extends down for the full diameter; the destination floats two blocks above the master and rises the same height. Claim-protected source blocks are skipped, and the destination is only populated where claim rules permit placement. The ritual auto-stops once the full volume has been swept. |
| Ritual of Meteo (*Heaven's Wrath*) | Put the offering in a chest on the Master Ritual Stone or drop it on the stone. A meteor recipe sets the offering, EV, size and contents. Its lowest block forms one block above the stone. If more than a tenth of the space is blocked, the rite waits for you to clear it. See the meteor recipes in JEI. |
| All Consuming Void (*The Devouring Maw*) | Erases blocks one at a time from a small 3×3×3 box directly beneath the Master Ritual Stone. **No drops, no items left behind, no echo of what was there.** Volume can be expanded with the Ritual Configurator to a reach of 64 blocks down and 32 wide. 10 EV per block consumed; default refresh is 10 ticks, accelerated by **Raw Spiritus** in the chunk (down to one tick at high saturation). **Spiritus modes:** **Spiritus Invictus** moves the block to a 3×3×3 placement volume above the master stone instead of consuming it. **Spiritus Ruina** reads items in a chest above the master stone as a whitelist, consuming only matching blocks. Claim-protected blocks are skipped. |
| Breaching the Edge of Demon Realm (*A Crack in the Veil*) | Builds an entrance at the ritual site. Use the Inversion Pillar to reach the Antechamber in the dungeon dimension. |
| Highway to Hell (*Beyond the Threshold*) | Builds an entrance to the Endless dungeon. Use the Inversion Pillar to enter or return. Beyond the sealed chambers are the Foreman's arena and the Demonite mines. |

### Buffs and Practitioner Effects

| Ritual | Effect |
|--------|--------|
| Soaring Skies (*Wings of the Condor*) | Lets players fly inside the circle. |
| Ritual of Speed (*Quickened Blood*) | Hurls every non-sneaking entity in the area in the master stone's facing direction. **Sneak** within the area instead and the ritual applies Speed II for 30 minutes; useful for transit or as a launcher cannon, depending on stance. Spectators are ignored. **Tip:** mount on an **Inverted Master Ritual Stone** and trigger with a pressure plate or button so the launcher only fires while the signal is active. |
| Ritual of Regeneration (*The Mending Circle*) | Gives injured players Regeneration. With Spiritus Ruina it can draw health from nearby hostile mobs. |
| Ritual of the Phantom Bridge (*Spectral Pathways*) | Forms temporary solid blocks underfoot as you walk across a gap. |
| The Gathering (*The Hoarder's Breeze*) | Draws loose items toward the owner. Put a chest above the Master Ritual Stone to collect items from the area, including items behind blocks. Overflow drops on top of the chest. |

### Suppression and Denial

| Ritual | Effect |
|--------|--------|
| Dome of Suppression (*The Parted Tide*) | Clears fluids from the dome around the Master Ritual Stone. |
| The Sinner's Burden (*The Weight of Guilt*) | Denies the sky to all within its domain. |

### Sentient Armor Workings

| Ritual | Effect |
|--------|--------|
| Ritual of Sentient Evolution (*The Sound of Becoming*) | Expands a worn Sentient Armor's upgrade capacity: each activation adds 100 Upgrade Points, from the 100-point baseline up to a maximum of 500. The ritual deactivates after each evolution and refuses armor already at the cap. Its Deus form, the **Deus Sentient Evolution**, takes armor at 500 to 600 and binds Blood Mending into every worn piece. See **[Sentient Armor](Sentient-Armor)**. |
| Ritual of Hellforging | Uses the Ritual of Sentient Evolution's circle with its 12 Tenebrae stones inscribed as Deus stones, and needs a Divinus Activation Crystal. Throw a piece of Sentient Armor, a Sentient tool or the Lex Vitae onto the 5x2x5 area above the Master Ritual Stone along with a **Prismatic Spiritus Gem** and a **Hellforged Ingot**; the gem and ingot are consumed and the item is Hellforged, one at a time. A chestplate must already hold 600 Upgrade Points from the Deus Sentient Evolution and rises to 700. See [Sentient Armor](Sentient-Armor#hellforging) and [Hellforged Tools](Hellfire-Forge-and-Sentient-Equipment#hellforged-tools). |
| Ritual of Sentient Penance (*The Willing Burden*) | Stand on the Master Ritual Stone wearing your Sentient chestplate and throw a **downgrade catalyst** onto the small 5×2×5 area above it. Each pulse consumes one catalyst and inscribes one level of the matching **Downgrade**, freeing Upgrade Points to spend elsewhere. See **[Sentient Armor](Sentient-Armor)** for the catalyst list. |
| Sentient Extraction (*The Price of Power*) | Throw a piece of Sentient Armor onto the small 5×2×5 area above the Master Ritual Stone. The ritual extracts every upgrade and downgrade currently inscribed on it as separate **Upgrade Tomes** (one per upgrade, preserving accumulated experience), then strips the armor clean. The tomes can later be inscribed back onto a fresh chestplate. |
| Tabula Rasa (*Purification of Form*) | Stand on the Master Ritual Stone wearing Sentient Armor. The ritual wipes **every upgrade** from every Sentient piece you have equipped and resets used points to zero, giving you back a clean slate at the cost of all accumulated training. **No tomes are produced**; if you want to preserve the upgrades for later, use **Sentient Extraction** instead. |

## Animal Husbandry: A Self-Sustaining Farm

The **Ritual of the Shepherd** and **Ritual of Butchering** both default to an 11x3x11 area. Set their areas over the same pen to breed animals and collect drops from the surplus.

**The Shepherd** keeps the herd growing. Each pulse it advances any young animals toward adulthood and sets ready adults to breeding, paying a small amount of EV per animal in place of feed, so it needs no food and no chest. A chunk rich in Raw Spiritus quickens its pulse.

**The Butchering** keeps the herd in check. Each pulse it slays grown animals and gathers their drops into a chest set above its Master Ritual Stone. It counts the pen by species and only culls a kind while more than your chosen number of that kind remain, so a breeding stock always survives. Set that number with the **Ritual Configurator**: right-click the stone and adjust the **Keep per species** dial.

When you set up the pen, check the stones, the chest and the fence.

- Both rituals build from standard runes and activate with a standard Activation Crystal, so neither needs an advanced diviner.
- The Butchering wants a chest directly above its stone to collect drops; without one, the drops simply fall in the pen.
- Fence the pen so bred animals stay within range of both circles.

See also: **[Spiritus, Aspects and Crystals](Spiritus-Aspects-and-Crystals)** (for the aura many rituals draw on), **[Sentient Armor](Sentient-Armor)** (armor-evolution rituals), **[Blood Orbs and Anima](Blood-Orbs-and-Anima)** (the EV source), **[Ara Vitae and Runes](Ara-Vitae-and-Runes)** (comparator + redstone shutdowns).
