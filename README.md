# Neo Vitae

[![Discord](https://img.shields.io/badge/Discord-Join%20Us-5865F2?logo=discord&logoColor=white)](https://discord.gg/TRxaXaYy42)

A magic mod centered around the power of blood and sacrifice for NeoForge 1.21.1.

## About

Neo Vitae is a comprehensive rewrite that brings blood magic gameplay to modern Minecraft versions with clean, maintainable code and contemporary modding practices.

### What's New

- **NeoForge for 1.21.1** - Built for the latest Minecraft and modding platform
- **Data Components** - Modern data component system replaces legacy NBT
- **DataMaps** - Configurable mechanics through data-driven systems
- **Clean API** - Well-documented API for addon developers
- **Modern Codecs** - Proper serialization using Minecraft's codec system
- **Active Maintenance** - Regular updates with clear release cadence

### Goals

- Stability first - we prioritize crash fixes and world safety
- Modern, maintainable codebase
- Healthy contribution workflow

## Contributing

Want to help? See our [Contributing Guidelines](https://github.com/breakinblocks/NeoVitae/blob/1.21.1/CONTRIBUTING.MD) for:

- How to set up your development environment
- Code style guidelines
- Pull request process
- Project structure overview

Translations are welcome as pull requests too. See [translations/README.md](translations/README.md) for the file layout and formatting rules.

### Quick Start for Contributors

1. Fork the repository
2. Create a PR when you're ready with a thorough explanation of the intended changes
3. Commits will be squashed on merge

## License

Neo Vitae's original code is licensed under the [MIT License](LICENSE.md). Files that adapt Blood Magic code carry a per-file `SPDX-License-Identifier: CC-BY-4.0 AND MIT` header, combining Blood Magic's [CC BY 4.0](LICENSE-CC-BY-4.0.md) material with Neo Vitae's MIT modifications; see [Attribution](#attribution).

## Disclaimer

**Custom builds are unsupported.** If you encounter issues while using an unofficial build compiled from source, support is not guaranteed. For the best experience, use official releases.

## Credits

- **Saereth** - Developer
- **Jamiscus** - Artwork
- **LadyMaehem** - Modeling and Texture Artwork
- **Kythulhu** - Scriptura Vitae screenshots
- **WayOfTime** - Original BloodMagic
- **Azanor** - Inspiration for certain features from Thaumcraft
- **Iron431** - Inspiration for certain features from Iron's Spells n' Spellbooks
- The NeoForge team for their continued development of the modding platform
- All contributors who have helped develop and maintain the mod

## Links

- [Discord](https://discord.gg/TRxaXaYy42)
- [Wiki](https://github.com/breakinblocks/NeoVitae/wiki) - Player guide, modpack maker docs, and API reference
- [Maven (Releases)](https://maven.breakinblocks.com/releases) - `com.breakinblocks:neovitae`
- [Maven (Snapshots)](https://maven.breakinblocks.com/snapshots) - `com.breakinblocks:neovitae`

## Attribution

Neo Vitae is a derivative work based on [BloodMagic](https://github.com/WayofTime/BloodMagic) by WayofTime, licensed under the [Creative Commons Attribution 4.0 International License](https://creativecommons.org/licenses/by/4.0/). Neo Vitae has been substantially modified from the original source, including a full NeoForge 1.21.1 port, data-driven systems, custom visual effects, new gameplay mechanics, and modern registration patterns.

Source files that adapt Blood Magic code carry per-file SPDX headers (`SPDX-License-Identifier: CC-BY-4.0 AND MIT`) that credit WayofTime and the Blood Magic contributors who authored each file (from Blood Magic's git history) alongside the Neo Vitae modifications; all other files are original Neo Vitae work under the MIT License.
