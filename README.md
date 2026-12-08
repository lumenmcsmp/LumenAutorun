# LumenAutorun

> Renamed from Autorun (mod id `autorun` -> `lumenautorun`, jar `lumenautorun-<version>+26.3.jar`). Config migrates automatically (see CHANGELOG).

# Auto-Run

[![Modrinth](https://img.shields.io/modrinth/dt/2i7tg1Wv?logo=modrinth&label=Modrinth)](https://modrinth.com/mod/autorun)
[![CurseForge](https://img.shields.io/curseforge/dt/279429?logo=curseforge&label=CurseForge&color=orange)](https://www.curseforge.com/minecraft/mc-mods/autorun-fabric)
[![GitHub](https://img.shields.io/github/downloads/emonadeo/autorun/total?logo=github&label=GitHub&color=blue)](https://github.com/Emonadeo/autorun/releases)

Hands-free walking and sprinting in Minecraft

> Fork of [Emonadeo/autorun](https://github.com/Emonadeo/autorun) (CC0). Adds a settings screen built on [LumenUI](https://github.com/lumenmcsmp/LumenUI) (replaces Cloth Config) and **double-tap activation** with a configurable key and tap window.

## Installation

Download the jar from the [releases](https://github.com/lumenmcsmp/LumenAutorun/releases) or build it yourself. See <https://docs.fabricmc.net/players/installing-mods> on how to install mods.

### Dependencies

- [Fabric API](https://modrinth.com/mod/fabric-api) is **required**
- [LumenUI](https://github.com/lumenmcsmp/LumenUI) 0.3.0 or newer is **required** (settings screen)
- [Mod Menu](https://modrinth.com/mod/modmenu) is **optional**: it adds the settings button

To build from source, put `lumenui-<version>+26.3.jar` (built from the LumenUI repo) in `libs/`.

### Cross-version support

When a new Minecraft update drops, most of the times this mod “just works”.
For example `autorun-mc1.21.2-v1.1.0.jar` also works in 1.21.3 and 1.21.4.

Consider the `mc1.21.2` in the tag as the minimum Minecraft version this mod runs on. Check the [Compatiblity on Modrinth](https://modrinth.com/mod/autorun/versions) or [Game Versions on CurseForge](https://www.curseforge.com/minecraft/mc-mods/autorun-fabric/files) to see which Auto-Run version is compatible with what Minecraft versions.

If you cannot find a compatible version it's worth trying out the latest version of Auto-Run. In the best case it just works. In the worst case Minecraft crashes when you try to launch it.

In that case please create a [GitHub Issue](https://github.com/emonadeo/autorun/issues/new) and I will either update the version compatibility chart or release a new version if needed.

## Usage

Assign the key in Controls (keybinds are unbound by default), then tap it twice quickly to start Auto-Run; one tap stops it. If you hold a direction while it activates, it runs in that direction. Hit the sprint key to sprint while auto-walking. Auto-Run keeps going while the chat or your own inventory is open. For safety, any other screen (containers, pause menu...), dying or disconnecting stops it.

Settings (Mod Menu, Auto-Run): the key (same binding as in Controls), double tap on/off (off = one press toggles, like upstream), the tap window in milliseconds (default 300), always sprint, persist, message and auto-jump.

> [!NOTE]
> Keybinds are now unbound by default; assign them in Controls.

## Disclaimer

Almost all localization is AI-generated. If you see any translation errors or
inaccuracies please report them in the related issue on GitHub: <https://github.com/emonadeo/autorun/issues/10>

This is the **ONLY** part of the mod that was created with AI assistance. Everything
else was either written by hand or in the case of third-party contributions (PRs)
manually reviewed.

## FAQ

### Can I use it in my modpack?

**Yes.**

### Do I need to install Auto-Run on the server?

**No.** In fact you should **not** install it on the server.
This is a **client-side only** mod and should only be installed on the client.
