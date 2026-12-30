# Lite Client

A small client-side Fabric mod that lowers render load. It uses fewer particles, draws fewer far entities, reduces fog and clouds, and adds a Boost key. It works on its own and stacks on top of Sodium.

Client side only. No network, no telemetry, no gameplay changes.

## Supported Minecraft versions

Download the jar that matches your game version.

| Minecraft | Jar | Fabric API | Min Java |
| --- | --- | --- | --- |
| 26.1 | `lite-client-1.1.0-mc26.1.jar` | 0.145.1+26.1 | 25 |
| 26.1.1 | `lite-client-1.1.0-mc26.1.1.jar` | 0.145.4+26.1.1 | 25 |
| 26.1.2 | `lite-client-1.1.0-mc26.1.2.jar` | 0.155.5+26.1.2 | 25 |
| 26.2 | `lite-client-1.1.0-mc26.2.jar` | 0.161.2+26.2 | 25 |
| 26.3 | `lite-client-1.1.0-mc26.3.jar` | 0.170.0+26.3 | 25 |
| 26.4 | `lite-client-1.1.0-mc26.4.jar` | 0.169.4+26.4 | 25 |
| 26.4.1 | `lite-client-1.1.0-mc26.4.1.jar` | 0.170.1+26.4.1 | 25 |

Every jar uses Fabric Loader 0.20.1. A jar only loads on the Minecraft version in its name, because Minecraft mods link to exact game classes. A newer Fabric API build for the same Minecraft version is fine.

## Install

1. Install Fabric Loader 0.20.1 or newer for your Minecraft version.
2. Put the matching Fabric API jar for your Minecraft version in your `mods` folder. Get it from https://modsfire.com or https://fabricmc.net/develop (pick your game version).
3. Download the Lite Client jar from the [v1.1.0 release](https://github.com/Tibe-d2010/lite-client/releases/tag/v1.1.0) whose name matches your Minecraft version, for example `lite-client-1.1.0-mc26.2.jar` for Minecraft 26.2.
4. Put it in your `mods` folder next to Fabric API and start the game.
5. Optional: install Mod Menu to open the settings from the mod list.

Do not install two Lite Client jars at once. Remove the old jar when you change Minecraft version.

## Use

- Right Shift opens the settings screen. With Mod Menu you can also use the config button.
- F8 turns Boost on and off. Boost forces every reduction on at once. Turning it off restores your saved values.
- Settings are saved to `config/lite-client.json`.

Options:

- Particle amount: 100% down to 0%, in steps of 5. Also a switch to skip rain and snow particles.
- Hide mobs beyond a distance: 64 blocks by default, off up to 256. Players stay visible.
- Skip small things (experience orbs, item entities) beyond a distance. Off by default.
- Reduce fog and reduce clouds.
- Corner readout with frames per second and the number of hidden things. Off by default.

## Build from source

You need JDK 25. One source tree in `main` builds every version. The supported list and the Fabric API for each version live in `build.gradle`.

```
./gradlew build -Pmcversion=26.1.2
```

Without `-Pmcversion` the build uses 26.4.1. The jar lands in `build/libs/lite-client-1.1.0-mc<version>.jar`. Run `./gradlew listVersions` to see the supported versions.

GitHub Actions runs the same build for all seven versions on each push. On a tag like `v1.1.0` it creates the release and attaches all seven jars.

To add a new Minecraft version:

1. Find the newest Fabric API for it on https://fabricmc.net/develop.
2. Add a line to `supportedVersions` in `build.gradle` and set `default_mcversion` in `gradle.properties` if wanted.
3. If the game API changed, copy the closest folder under `src/versions/` to a new family name (for example `26_5`) and adapt the small glue files there.
4. Add the version to the matrix in `.github/workflows/build.yml` and to the table above.

## Project layout

- `src/main/java` holds the shared code: entry point, config, HUD readout, settings screen base and the slider widget.
- `src/versions/26_1`, `26_2`, `26_3`, `26_4` hold small files for API differences between 26.x releases: `Compat` (key type, screen access, HUD signature), `ConfigScreen` (render method signature) and five render mixins.
- Minecraft 26.1, 26.1.1 and 26.1.2 share the `26_1` family. 26.4 and 26.4.1 share `26_4`.

## License

MIT. See `LICENSE`.
