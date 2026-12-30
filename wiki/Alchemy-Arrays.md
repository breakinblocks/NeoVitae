# Alchemy Arrays

Draw an array with the **Arcane Scribe Tool**, then use two ingredients on it in order. A crafting array drops an item when it finishes. For an elevator, a trap or an automated machine, draw the glyph where you want it to work. The values here use the Minecraft 26.1.2 defaults.

## Inscribing an Array

Use the Arcane Scribe Tool on a solid surface to draw an Alchemy Array. You can also use it in a water source, which is handy when placing an Undertow Array in a pool.

A fresh tool has twenty uses. Make it in the Tabula Vitae with a tier 1 orb or better. Right-click the array with the base ingredient. If it recognizes the item, the glyph changes shape.

Add the catalyst with a second right-click. A crafting recipe produces an item. Other recipes leave a working array on the floor.

## Dyeing the Array

Craft the tool with a dye to change the color of new inscriptions. An array you’ve already placed keeps its color.

## Crafting Arrays

For a [Divination Sigil](Sigils#divination-sigil), use Redstone Dust followed by a Tabula Rasa. For [Sentient Armor](Sentient-Armor), start with Reagent Binding and add the iron armor piece you want to convert. Each recipe specifies its own catalyst.

## Defensive Arrays

| Array | Base, then catalyst | What happens |
| --- | --- | --- |
| Spike | Cobblestone, Iron Ingot | Deals one heart of damage to a living creature on the glyph, including a player. |
| Repulsion | Iron Ingot, Lapis Lazuli | Pushes nearby hostile mobs away. The reach is five blocks around the glyph. |
| Deflection | Tabula Animata, Diamond | Turns projectiles aside and upward in a column three blocks wide and six blocks high. |
| Spirit Siphon | Tabula Animata, Corrupted Dust | Damages a mob for one heart and adds 0.5 Raw [Spiritus](Spiritus-Aspects-and-Crystals) to the chunk. It can trigger once a second and ignores players. |
| Ender Sever | Tabula Robur, Eye of Ender | Stops endermen and other mobs using the same teleport event from teleporting into or out of the area within 16 blocks. Ender Pearls and Chorus Fruit still work. |
| Vortex | Tabula Robur, Blood Pearl | Pulls nearby living entities toward the block below the glyph. Power it with redstone to stop the pull. |

Each tick the vortex has a 1% chance to draw 1 EV from its owner's Anima. That averages 0.2 EV per second. If that payment fails, it skips the pull for that tick.

Sneak or hold an Orb of Vitae in either hand to walk through safely. Creative and spectator players are exempt. Power the array with redstone to stop it pulling anything.

Use a Tabula Rasa on the running array to exempt all players while it continues pulling mobs. Right-click empty-handed or break the array to retrieve the slate.

## Environmental Arrays

| Array | Base, then catalyst | What happens |
| --- | --- | --- |
| Tempest | Water Bucket, Lapis Lazuli | Toggles rain for 500 EV. The array is spent after use. |
| Growth | Bone Meal, Torchflower | Once a second it attempts growth on eligible plants within two blocks horizontally, one below and two above. |
| Freeze | Snowball, Lapis Lazuli | Turns water sources into ice and places snow on suitable ground within three blocks. It disappears once it runs out of work. |
| Undertow | Kelp, Redstone Dust | Carries entities up or down the open column over the glyph, including in air. Use it empty-handed to reverse direction. More Redstone Dust increases acceleration and more Kelp increases the speed limit. |

## Movement and Transit Arrays

| Array | Base, then catalyst | What happens |
| --- | --- | --- |
| Speed | Feather, Redstone Dust | Launches an entity in the direction the array faces. |
| Updraft | Feather, Glowstone Dust | Launches an entity upward. |
| Teleposition | Ender Pearl, Redstone Dust | Jump to the nearest array above or sneak to descend. Stops must line up vertically and be within 64 blocks of one another. |

## Time Arrays

Use two Coal for New Dawn, or two Lapis Lazuli for True Twilight. The arrays move the world clock toward morning or night and disappear.

## Redstone Arrays

A Signal Array checks its owner's Anima twice a second. An empty or unbound network gives no signal. Any positive balance gives at least strength 1, rising to strength 15 at 1,000,000 EV. Use Redstone Dust followed by a Gold Ingot.

A Trigger Array emits a half-second redstone pulse when a mob or player touches it. Use Redstone Dust as the base and an Iron Ingot as the catalyst.

## Utility Arrays

| Array | Base, then catalyst | What happens |
| --- | --- | --- |
| Collection | Hopper, Redstone Dust | Pulls nearby drops into a container below. Redstone pauses collection. |
| Global Traveler | Hopper, Eye of Ender | Sends matching backpack items to the delivery chest. |
| Light | Glowstone Dust, Gold Ingot | Places invisible light blocks above the glyph. |
| Furnace | Coal, Block of Iron | Smelts dropped stacks within two blocks. |
| Endless Fountain | Block of Lapis Lazuli, Sea Pickle | Supplies adjacent tanks with water. |
| Miner | Iron Pickaxe, Redstone Dust | Mines the block below and puts its drops in adjacent storage. |
| Liquified Experience | Amethyst Shard, Lapis Lazuli | Transfers XP between Tomes of Peritia in a chest below the array and an adjacent tank. Power the glyph to refill the tomes. |
| Imprisonment | Blood Pearl, Lead | Place above a Monster Spawner and kill an eligible mob within the surrounding 11 × 11 × 11 area to change what the spawner produces. |

### The Global Traveler Array

Use a Hopper followed by an Eye of Ender. Place a sample chest directly west of the glyph and a delivery chest directly east. Barrels also work. Click the array empty-handed to link your backpack.

Once per second, the loaded array sends one matching backpack stack to the delivery chest while you are in the same dimension. Samples match item components, including names and enchantments. Your hotbar and equipment stay with you. Redstone pauses routing. Excess items stay in your backpack. Use a Prismatic Spiritus Gem on the array to consume it and unlock cross-dimensional delivery.

### The Light Array

The Light Array places level-15 lights in open air one block above the glyph, in a diamond up to three blocks from its center. Redstone turns the lights off. Use a Glowstone block on the array to keep its lights when you break it. To clear those lights later, place a fresh array at the same spot and break it.

### The Miner Array

Use an Iron Pickaxe followed by Redstone Dust. The Miner Array mines the block below it and puts the drops in a container beside it or above it. It starts with iron-pickaxe mining ability. Use another pickaxe on it to apply that tool's speed, tier and enchantments. It stops before the tool breaks. Right-click empty-handed to take it back.

Redstone pauses mining and output without losing progress. If storage is full, the array holds its drops and retries at intervals of up to five seconds. Give it room to unload before expecting it to mine again. The miner skips fluids, blocks with a block entity, unbreakable blocks and anything its pickaxe can't harvest.

For a steady supply of Cobbled Deepslate, place the miner above the block where your generator makes cobblestone and send the cobblestone to an [Ara Vitae](Automating-the-Ara-Vitae). Each conversion costs 50 mB of Essentia Vitae.

### The Furnace Array

Drop smeltable stacks within two blocks of a Furnace Array. Each stack cooks for ten seconds, and multiple stacks cook together. The array keeps them from despawning and draws 10 EV per finished stack from its bound network.

### The Endless Fountain Array

Put a Block of Lapis Lazuli on the array, followed by a Sea Pickle. The Endless Fountain distributes up to six buckets of water across adjacent tanks every five ticks. Each tank needs room for at least a whole bucket.

Apply redstone to pause the fountain. Gray particles mean its tanks are full. It retries less often until one can accept another bucket.

## Companions

The array searches up to 256 blocks along each axis for your loaded, tamed animals and brings them to the glyph. It also restores eligible pets recorded when they died. Revived pets return at full health without their stored inventory.

Use a Lead followed by a Tabula Robur. Stay within eight blocks while the array works. It picks the nearest player and spends 2,500 EV from that player's Anima.

## Sigil and Equipment Inscriptions

Most [sigils](Sigils) have an array recipe. The [Training Bracelet](Sentient-Armor#training-bracelet) takes Reagent Binding followed by a Diamond. Make the reagent in the [Tabula Vitae](Tabula-Vitae-Flasks-and-Anointments).
