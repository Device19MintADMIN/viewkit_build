# ViewKit

A lightweight, client-only **Minecraft 26.2** Fabric mod that combines three camera and movement quality-of-life features in one small jar:

- **Zoom** with smooth scroll-wheel adjustment
- **Freelook** with an orbiting third-person view
- **Toggle sneak that stays on** through inventories and menus

No config library is needed. Settings live in a plain JSON file.

## Features

### Zoom
- Hold **C** to zoom in; release to zoom out smoothly.
- Scroll while holding to change magnification (default 2.5x, range 1.2x to 100x).
- Every hold starts at the default level. Scrolling only affects the current hold, unless `rememberLastZoom` is enabled.
- Mouse sensitivity can scale with zoom level so aiming stays natural.
- The hotbar slot does not change while you scroll to zoom.

### Freelook
- Hold **V** to look around without turning your character or changing your movement direction.
- In first person, freelook shows an orbiting third-person camera and returns to first person when you release the key. It does not permanently change your perspective.
- In third person, freelook rotates the camera around you.
- Optional toggle mode instead of hold mode.

### Persistent toggle sneak
- With Minecraft's *Toggle Crouch* option on, your sneak state is kept while any menu is open (inventory, chests, pause menu) and is restored when you close it.
- The sneak input is forced without repeatedly toggling the key, so there is no flicker, and it is also sent to the server.

## Requirements

- Minecraft **26.2**
- Fabric Loader **0.20.1** or newer
- Java **25** or newer
- [Fabric API](https://modrinth.com/mod/fabric-api)

## Installation

1. Install Fabric Loader for Minecraft 26.2 and Fabric API.
2. Download the latest jar from the repository's **Releases** page. Pick the main jar, not the `-sources` jar.
3. Put it in `.minecraft/mods`.
4. Launch the game.

## Controls

All keys can be rebound under **Options > Controls > Key Binds > ViewKit**.

| Control | Default | Action |
| --- | --- | --- |
| Zoom | `C` (hold) | Zoom in; scroll to adjust |
| Freelook | `V` (hold, or toggle) | Free camera rotation |

## Configuration

The config is created on first launch at `.minecraft/config/viewkit.json`. Edit it with the game closed.

| Option | Default | Description |
| --- | --- | --- |
| `zoomDivisor` | `2.5` | Zoom level at the start of every hold |
| `zoomMin` / `zoomMax` | `1.2` / `100.0` | Zoom limits |
| `scrollStep` | `0.2` | Zoom change per scroll notch (0.2 = 20%) |
| `smoothSpeed` | `14.0` | Zoom animation speed (higher is snappier) |
| `scaleSensitivity` | `true` | Lower mouse sensitivity while zoomed |
| `rememberLastZoom` | `false` | Keep your scrolled zoom for the next use |
| `freelookToggle` | `false` | `true` = press to toggle, `false` = hold |
| `freelookThirdPersonFromFirst` | `true` | Orbit camera while freelooking from first person |
| `keepSneakInGuis` | `true` | Keep toggled sneak active in menus |

If the config version changes between releases, the file is reset to the new defaults.

## Building from source

Builds need Java 25 and Gradle 9.5.1 with Fabric Loom 1.17. The repository has no Gradle wrapper, so use Gradle directly:

```bash
gradle build
```

The jar is written to `build/libs/`.

No strong PC? Push to `main` and let GitHub Actions build it. The workflow in `.github/workflows/build.yml` uploads the jar as an artifact and publishes a pre-release for each successful build.

## Project structure

```text
src/main/java/dev/viewkit/
├── ViewKitClient.java        # Entrypoint, key bindings, per-tick logic, sneak handling
├── ZoomController.java       # Smoothed zoom state
├── FreelookController.java   # Freelook state and perspective handling
├── ViewKitConfig.java        # JSON config
└── mixin/
    ├── CameraMixin.java        # FOV (zoom) and camera rotation (freelook)
    ├── EntityMixin.java        # Mouse look: freelook and sensitivity scaling
    ├── MouseHandlerMixin.java  # Scroll wheel while zooming
    └── KeyboardInputMixin.java # Keeps sneak input on in menus

src/main/resources/
├── fabric.mod.json
├── viewkit.mixins.json
└── assets/viewkit/lang/en_us.json
```

## Notes

- Built for Minecraft 26.2 only. Minecraft updates often move the internals this mod hooks into, so other versions are untested.
- Mixins are non-fatal (`defaultRequire: 0`): if a hook fails to apply after a game update, the game still launches, but that feature may do nothing. Check `logs/latest.log` if something stops working.
- Freelook in front-facing third person is not specially handled.

## License

MIT
