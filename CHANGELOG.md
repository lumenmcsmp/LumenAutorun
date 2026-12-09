## 2.4.1 (fork)
- The double tap window goes up to 5000 ms (it was capped at 600). Needs LumenUI 0.4.0, whose number field no longer cuts what you type

## 2.4.0 (fork)
- Auto-Run keeps going while the chat or your own inventory is open; any other screen, death and disconnect still stop it

## 2.3.2 (fork)
- Auto-Run now stops when any screen opens (inventory, chat, pause, death, another mod's screen) and on disconnect (disconnect: unless "Persist Auto-Run" is on)
- The key shows its name in Controls again (it appeared as `key.autorun.toggle`); the binding id is unchanged
- Turning the auto-jump option on or off while running no longer leaves vanilla Auto-Jump changed
- Activating while holding two directions no longer cancels itself when you release them one at a time
- An unreadable config file no longer crashes the game or gets overwritten on start (copy kept as `.broken`)

## 2.3.1 (fork)
- Keybinds are now unbound by default; assign them in Controls

## 2.3.0 (fork)
- Renamed from Autorun to LumenAutorun. Mod id `autorun` -> `lumenautorun`, package `dev.lumenmc.autorun`, jar `lumenautorun-<version>+26.3.jar`. Original author attribution and CC0 license unchanged.
- Config file `autorun.properties` -> `lumenautorun.properties`: copied once on first start, the old file is left untouched
- Lang keys and the keybinding id are now `lumenautorun.*`: the old key binding is NOT carried over, set the key again in Controls
- Now requires LumenUI 0.3.0+ (LeivurUI was renamed)

## 2.2.0 (fork)
- Settings screen moved from Cloth Config to LeivurUI (requires LeivurUI 0.2.0+)
- Double-tap activation (on by default), configurable tap window; one tap stops Auto-Run
- The key can be set from the settings screen as well as from Controls
- es_ar translation

- Updated Minecraft to 26.3

Full Changelog: [`mc26.2-v2.0.0...mc26.3-v2.1.0`](https://github.com/emonadeo/autorun/compare/mc26.2-v2.0.0...mc26.3-v2.1.0)
