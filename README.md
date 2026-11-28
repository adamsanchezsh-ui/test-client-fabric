# Test Client (Fabric 1.21.1)

Client-side utility mod for **testing** — e.g. checking what a client can do on your own server.

> Use only on your own server or where you have explicit permission. Using this on public servers will most likely get you banned.

Companion mod with `#` chat commands (goto, mine, follow, farm, ...): [pathfinder-fabric](https://github.com/adamsanchezsh-ui/pathfinder-fabric).

## Menu

Press **Right Shift** to open the module menu (blue theme, draggable panels). Click a module to toggle it. Fly, Speed, Fullbright and Sprint also have hotkeys (G, H, J, K); all keys can be changed in *Options > Controls > Test Client*.

## Modules

| Category | Modules |
|---|---|
| Combat | KillAura (players + hostile mobs), AutoClicker, AutoTotem, Velocity, Reach |
| Movement | Fly, Speed, Sprint, Step, Glide, HighJump, AutoJump, AirJump, Jetpack, Spider, NoFall, AutoWalk |
| Render | Fullbright, Xray, Zoom, ESP, BlockESP, SoundESP, Tracers |
| Player | AutoTool, AutoRespawn, AutoEat, AntiAFK |
| World | Scaffold, Nuker |

Notes: Xray uses the vanilla renderer (not compatible with Sodium). BlockESP scans loaded chunks section by section, a few per tick, and draws at most 1500 boxes within 160 blocks to keep FPS high.

## Build

Push to GitHub, open Actions, then **build**, then download the `testclient-jar` artifact. Locally: JDK 21 + Gradle 8.10+, `gradle build`. Needs Fabric Loader 0.16+ and Fabric API for 1.21.1.

## Adding a module

Create a class extending `Module` in `modules/`, implement `onTick`, and register it in `ModuleManager`. To draw things in the world, also implement `EspSource`.
