# ViewKit

**ViewKit** is a lightweight, client-side **Minecraft 26.2** mod built with Java and the Fabric ecosystem. It gives you flexible in-game view controls with two focused features:

- **Zoom** — hold C, then use the mouse wheel to adjust magnification.
- **Freelook** — hold Left Alt to look around independently from movement, or enable toggle mode for persistent freelook.

The mod includes persistent JSON configuration and also preserves toggled sneak behavior while browsing inventories or menus.

## Features

### Adjustable Zoom

- Hold **C** to zoom.
- Scroll while zooming to move between `1.5×` and `30×` magnification.
- Choose whether mouse sensitivity scales with the zoom level.
- Tune the minimum zoom, maximum zoom, scroll step, and smoothing speed.

### Flexible Freelook

- Hold **Left Alt** for hold-to-look freelook.
- Optionally switch to toggle mode by enabling `freelookToggle`.
- Freelook stays active only when you are in-game.

### Persistent Configuration

ViewKit stores its settings in:

```text
.minecraft/config/viewkit.json
```

Configuration changes are loaded automatically at startup and include:

- Zoom divider and limits
- Scroll adjustment step
- Smoothing speed
- Scale-sensitive mouse movement
- Freelook toggle behavior
- Sneak preservation in menus and inventories

## Requirements

- Minecraft `26.2`
- Java `25` or newer
- Fabric Loader `0.20.1` or newer
- Fabric API

## Installation

1. Install a compatible Fabric Loader for Minecraft 26.2.
2. Install Fabric API.
3. Download or build the ViewKit JAR.
4. Place the JAR in your `.minecraft/mods` folder.
5. Launch Minecraft using the Fabric profile.

## Controls

| Control | Action |
| --- | --- |
| Hold `C` | Activate zoom |
| Mouse wheel while zooming | Adjust zoom level |
| Hold `Left Alt` | Activate freelook in hold mode |
| `Left Alt` press | Toggle freelook when toggle mode is enabled |

Controls are registered in ViewKit's client initialization and can be changed from Minecraft's standard Controls menu.

## Building from Source

ViewKit uses Gradle and Fabric Loom.

```bash
./gradlew build
```

On Windows, use:

```powershell
.\gradlew.bat build
```

The built JAR is generated in:

```text
build/libs/
```

## Project Structure

```text
src/main/java/dev/viewkit/
├── ViewKitClient.java       # Client initialization and key handling
├── ZoomController.java      # Zoom state and field-of-view behavior
├── FreelookController.java  # Freelook camera behavior
└── ViewKitConfig.java       # JSON configuration loading

src/main/resources/
├── fabric.mod.json          # Fabric mod metadata
├── viewkit.mixins.json      # Mixin configuration
└── assets/viewkit/          # Mod assets
```

## Development

ViewKit is a client-only mod written in Java. It uses:

- Fabric Loader
- Fabric API
- Fabric Loom
- Google Gson
- Java 25

Contributions, bug reports, and feature suggestions are welcome through GitHub Issues and Pull Requests.

## License

ViewKit is distributed under the MIT License.