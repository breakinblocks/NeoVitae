# Commands

Use `/neovitae` with operator permissions (gamemaster level) to inspect or change a world. Run `altar`, `routing rescan`, `stream` and `setorbfill` in-game as a player. They use your position, aim or held item.

## Subcommands

| Command | What it does |
|---------|--------------|
| `/neovitae altar [tier]` | Builds a complete Ara Vitae multiblock at your feet, the highest available tier by default or the tier number you pass. Rune slots are auto-filled with a fixed mix (efficiency, acceleration, speed, augmented capacity, dislocation, then sacrifice). |
| `/neovitae anima-network <player> query` | Show how much EV the player has in their Anima. |
| `/neovitae anima-network <player> set <amount>` | Set that player's stored Essentia Vitae. |
| `/neovitae anima-network <player> add <amount>` | Add a nonnegative amount of EV to the player's Anima. |
| `/neovitae anima-network <player> reset` | Set the player's stored EV to zero. |
| `/neovitae aura get [all\|<type>]` | Read the current chunk's Spiritus aura, all aspects or a single one. |
| `/neovitae aura set <type\|all> <amount>` | Set a Spiritus aspect (or all) in the chunk, clamped to the configured maximum. |
| `/neovitae aura add <type\|all> <amount>` | Add or subtract Spiritus in the current chunk. |
| `/neovitae aura clear` | Remove all Spiritus from the chunk. |
| `/neovitae ritual <pos> info` | Describe the ritual at the Master Ritual Stone at `<pos>`. |
| `/neovitae ritual <pos> set <ritual>` | Force the Master Ritual Stone at `<pos>` to a ritual, with no activation cost. |
| `/neovitae ritual <pos> stop` | Force-stop the ritual at `<pos>`. |
| `/neovitae ritual <pos> cooldown <ticks>` | Set the cooldown of the ritual at `<pos>`. |
| `/neovitae ritual list` | List registered ritual IDs. |
| `/neovitae ritual active <player>` | List the active rituals tracked for that player. |
| `/neovitae imperfect <pos> set <ritual>` | Place the required block and activate an imperfect ritual at `<pos>`. |
| `/neovitae imperfect list` | List the imperfect rituals and their required blocks. |
| `/neovitae meteor <pos> <catalyst> [detonatePos]` | Summon a meteor of the given `<catalyst>` item, falling from `<pos>`. It craters on impact by default; pass an optional `<detonatePos>` to detonate it at that position's height instead (the meteor falls straight down, so only the detonation Y takes effect). The catalyst must match a meteor recipe. |
| `/neovitae upgrade <player> ...` | Inspect and edit a player's Sentient Armor: per-upgrade experience (`set`/`get`), point `limits`, the allow/deny `mode`, and `points` recalculation. |
| `/neovitae routing rescan` | Emergency rebuild of a routing Master's network from the live block entities in range. |
| `/neovitae setorbfill <amount>` | Set the fill level of the Blood Orb in your main hand, up to its fluid capacity. |
| `/neovitae generate-materials` | Scan ore tags in single-player and append newly discovered materials to the config. Restart to register their items. |
| `/neovitae showcase` | Lay out an item/block showcase for screenshots. |
| `/neovitae dungeon-showcase` | Place the dungeon's structures with pre-configured structure blocks (in SAVE mode) for editing or capture. |
| `/neovitae stream <preset>` | Spawn a test particle "stream" effect from a named preset (e.g. bloodTendril, soulSiphon, voidTendril). |
