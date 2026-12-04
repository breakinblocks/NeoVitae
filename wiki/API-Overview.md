# API Overview

Use the NeoVitae API to read a player's Anima, register a ritual or add effects to Sentient Armor. The [API Reference](API-Reference) lists the interfaces and their methods.

## Minecraft / NeoForge Version Notes

Examples use 1.21.1 names. If you're building for 26.1.2, use the types from that branch.

| 1.21.1 / NeoForge 21.x | 26.1 / NeoForge 26.x | Notes |
|---|---|---|
| `net.minecraft.resources.ResourceLocation` | `net.minecraft.resources.Identifier` | Both types have a `fromNamespaceAndPath` factory. |
| `net.minecraft.world.item.ItemStack` (as recipe output) | `net.minecraft.world.item.ItemStackTemplate` | Convert the template to a runtime `ItemStack` via `template.create()`. |
| `net.neoforged.neoforge.fluids.FluidStack` (as recipe output) | `net.neoforged.neoforge.fluids.FluidStackTemplate` | Same wrapper concept as `ItemStackTemplate`. |
| `IFluidHandler.fill / drain` with `FluidAction` | `Transaction`-scoped `ResourceHandler<FluidResource>.insert / extract` | NeoForge 26.x switched to the transactional resource-handler model for capabilities. |


## Getting Started

### Adding the API Dependency

For 1.21.1, add NeoVitae and its repositories to your addon's `build.gradle`.

```groovy
repositories {
    maven {
        name = "BreakInBlocks"
        url = "https://maven.breakinblocks.com/releases"
    }
    // Modonomicon is a transitive dependency of NeoVitae
    maven {
        name = "KliKli's maven"
        url = "https://dl.cloudsmith.io/public/klikli-dev/mods/maven/"
        content { includeGroup "com.klikli_dev" }
    }
    // Geckolib is a transitive dependency of NeoVitae
    maven {
        name = "Geckolib"
        url = "https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/"
        content { includeGroup "software.bernie.geckolib" }
    }
}

dependencies {
    implementation("com.breakinblocks.neovitae:neovitae:${minecraftVersion}-${neoVitaeVersion}")
}
```

For 26.1.2, keep the BreakInBlocks and Klikli repositories. Add `https://cursemaven.com` for GeckoLib, which this branch resolves as `curse.maven:geckolib-388172:7913641`. Include `com.klikli_dev:modonomicon-26.1.2-neoforge:2.0.0` on your development runtime classpath. NeoVitae declares Modonomicon as a compile-only dependency and supplies it separately for its development runs.

Choose the NeoVitae artifact built for your Minecraft version. [BreakInBlocks Maven releases](https://maven.breakinblocks.com/#/releases/com/breakinblocks/neovitae/neovitae)

> **Note:** The API classes are in the main mod JAR under `com.breakinblocks.neovitae.api`. There is no separate api artifact.

---

## API Package Structure

The source tree below lists the main addon entry points.

```
com.breakinblocks.neovitae.api/
├── NeoVitaeAPI.java
├── INeoVitaeAPI.java
├── altar/
│   ├── IAraVitae.java
│   └── rune/
│       ├── AltarRuneModifiers.java
│       ├── EnumAltarRuneType.java
│       ├── IAltarRuneRegistry.java
│       ├── IAltarRuneType.java
│       └── RuneInstance.java
├── capability/
│   └── NVCapabilities.java
├── event/
│   ├── AltarRuneEvent.java
│   ├── AnimaEvent.java
│   └── SentientArmorEvent.java
├── incense/
│   ├── ITranquilityHandler.java
│   └── TranquilityHandler.java
├── item/
│   └── IUpgradeHolder.java
├── recipe/
│   ├── AraVitaeInput.java
│   └── AraVitaeRecipe.java
├── registry/
│   └── NeoVitaeRegistries.java
├── ritual/
│   ├── AreaDescriptor.java        # + Rectangle, HemiSphere, Cross
│   ├── EnumRuneType.java
│   ├── IImperfectRitual.java
│   ├── IImperfectRitualStone.java
│   ├── IRitual.java
│   └── RitualComponent.java
├── routing/
│   ├── IRoutingNode.java
│   ├── IMasterRoutingNode.java
│   ├── IItemRoutingNode.java
│   ├── IInputItemRoutingNode.java
│   ├── IOutputItemRoutingNode.java
│   ├── IFluidRoutingNode.java
│   ├── IInputFluidRoutingNode.java
│   ├── IOutputFluidRoutingNode.java
│   ├── IItemFilter.java
│   ├── IFluidFilter.java
│   ├── IEnergyFilter.java
│   ├── IRoutingFilter.java
│   ├── IFilterKey.java
│   ├── RoutingChannel.java
│   └── RoutingChannelRegistry.java
├── sentient/
│   ├── ISentientArmorManager.java
│   └── ISentientArmorUpgrade.java
├── sigil/
│   ├── ISigilEffect.java
│   ├── SigilEffect.java
│   ├── SigilType.java
│   └── effects/
│       └── SigilEffects.java       # + built-in effect classes
├── soul/
│   ├── IAnima.java
│   ├── AnimaTicket.java
│   └── SyphonResult.java
├── stream/
│   ├── StreamEffect.java
│   ├── StreamPresets.java
│   └── BlockyMode.java
└── spiritus/
    ├── ISpiritusHandler.java
    ├── IPlayerSpiritusHandler.java
    ├── SpiritusHandler.java
    └── SpiritusState.java
```

### Key Non-API Classes for Addon Use

These are in `com.breakinblocks.neovitae.common` (not the API package) but might be used by addons:

| Class | Package | Purpose |
|-------|---------|---------|
| `NVAttributes` | `common.attribute` | Custom player attributes (Blood Siphon, Blood Shield, etc.) |
| `NVItems` | `common.item` | Item registry |
| `NVBlocks` | `common.block` | Block registry |
| `NVMobEffects` | `common.effect` | Custom mob effects (Flight, Bounce, Gravity, etc.) |
| `SpiritusType` | `common.datacomponent` | Spiritus aspect enum (RAW, RUINA, NIHILUM, VINDICTA, INVICTUS) |
| `NVDataComponents` | `common.datacomponent` | Data component registry |
| `ForgeRecipe` | `common.recipe.forge` | Hellfire Forge recipe class |
| `FlaskRecipe` | `common.recipe.flask` | Flask recipe base class |
| `SigilTypeRegistry` | `registry` | Holds `SIGIL_TYPE_KEY` for sigil-type registry references |

---

## Quick Examples

The patterns below cover the most common addon entry points. Each links to its full reference section in [API Reference](API-Reference).

### Accessing the API

```java
import com.breakinblocks.neovitae.api.NeoVitaeAPI;
import com.breakinblocks.neovitae.api.INeoVitaeAPI;

// Call after NeoVitae initializes its API during common setup.
INeoVitaeAPI api = NeoVitaeAPI.getInstance();
```

### Reading and Modifying a Player's Anima

See the [Anima System](API-Reference#anima-system) reference for full details, including `AnimaTicket` and the `SyphonResult` record.

```java
INeoVitaeAPI api = NeoVitaeAPI.getInstance();

IAnima anima = api.getAnima(player.getUUID());
if (anima == null) return;
int currentEV = anima.getCurrentEV();

AnimaTicket ticket = AnimaTicket.create(100);
SyphonResult result = anima.syphonAndDamage(player, ticket);
if (result.success()) {
    performSigilEffect();
}
```

### Registering a Custom Ritual

See the [Ritual System](API-Reference#ritual-system) reference for `IRitual`, `RitualComponent`, and `AreaDescriptor` details. For activation and upkeep in-game, see [Rituals](Rituals).

```java
public static final DeferredRegister<IRitual> RITUALS =
    DeferredRegister.create(NeoVitaeRegistries.RITUAL_KEY, "yourmodid");

public static final DeferredHolder<IRitual, MyCustomRitual> MY_RITUAL =
    RITUALS.register("my_ritual", MyCustomRitual::new);

public YourMod(IEventBus modBus) {
    RITUALS.register(modBus);
}
```

### Registering a Custom Sigil Effect

See the [Sigil System](API-Reference#sigil-system) reference for the full effect/JSON pipeline. Player-facing sigil docs live in [Sigils](Sigils).

```java
public static final DeferredRegister<MapCodec<? extends ISigilEffect>> SIGIL_EFFECTS =
        DeferredRegister.create(NeoVitaeRegistries.SIGIL_EFFECT_TYPE_KEY, "mymod");

public static final Supplier<MapCodec<MyCustomEffect>> MY_CUSTOM_EFFECT =
        SIGIL_EFFECTS.register("my_custom_effect", () -> MyCustomEffect.CODEC);

public static void register(IEventBus modBus) {
    SIGIL_EFFECTS.register(modBus);
}
```

### Querying Sentient Armor

See the [Sentient Armor System](API-Reference#sentient-armor-system) reference for `ISentientArmorManager`, `UpgradeInfo`, and `IUpgradeHolder`. Player-facing info lives in [Sentient Armor](Sentient-Armor).

```java
ISentientArmorManager manager = api.getSentientArmorManager();
if (manager.hasFullSet(player)) {
    ResourceLocation upgradeId = ResourceLocation.fromNamespaceAndPath("neovitae", "jump");
    int level = manager.getUpgradeLevel(player, upgradeId);
    manager.grantUpgradeExperience(player, upgradeId, 10.0f);
}
```

---

Classes under `common` are implementation details. Check those calls when changing the NeoVitae version your addon targets.

## See Also

- [API Reference](API-Reference) - Per-system signatures, codecs, JSON formats, and worked examples.
- [Rituals](Rituals), [Sigils](Sigils), [Sentient Armor](Sentient-Armor) - Player-facing gameplay docs for the systems you'll be hooking into.
- [Home](Home) - Wiki index.
