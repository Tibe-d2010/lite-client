# Lite Client

A small, client-side render mod for Minecraft Java Edition on Fabric. It gives you a few simple controls to draw less: fewer particles, a shorter distance for mobs, less fog, fewer clouds, and one Boost key for busy moments.

Lite Client is honest about its size: **lighter particles, shorter entity render distance, less fog, one boost key. It stacks on top of Sodium.** Sodium and Lithium already do the heavy work for rendering and game logic very well. Lite Client does not replace them and does not claim to beat them. It only adds a few extra render cuts that you control.

Lite Client is free and open source under the MIT license. It runs only on your computer (the client). It sends nothing to any server, has no accounts, and has no xray or radar.

## Supported Minecraft versions

Download the jar that matches your game version. A mod jar built for one Minecraft version does not load on another version, so each release has one jar per version.

| Minecraft | Jar to download | Fabric API | Minimum Java |
| --- | --- | --- | --- |
| 26.1 | `lite-client-1.1.0-mc26.1.jar` | 0.145.1+26.1 | 25 |
| 26.1.1 | `lite-client-1.1.0-mc26.1.1.jar` | 0.145.4+26.1.1 | 25 |
| 26.1.2 | `lite-client-1.1.0-mc26.1.2.jar` | 0.155.5+26.1.2 | 25 |
| 26.2 | `lite-client-1.1.0-mc26.2.jar` | 0.161.2+26.2 | 25 |
| 26.3 | `lite-client-1.1.0-mc26.3.jar` | 0.170.0+26.3 | 25 |
| 26.4 | `lite-client-1.1.0-mc26.4.jar` | 0.169.4+26.4 | 25 |
| 26.4.1 | `lite-client-1.1.0-mc26.4.1.jar` | 0.170.1+26.4.1 | 25 |

All seven versions use Fabric Loader **0.20.1** or newer and Java **25**.

Notes:

- These are all stable Minecraft Java releases on Fabric meta from 26.1 up to 26.4.1, the newest stable release when this version was built (30 December 2026).
- Minecraft 26.x uses Java 25. Older Java versions will not start the game.
- Fabric's 26.x toolchain uses the official Mojang class names. The yarn mappings on Fabric meta stop at 1.21.11, so there is no yarn entry for 26.x and the build does not use one.
- If you play 26.2 or newer, download the jar for your exact version. For 26.2 that is `lite-client-1.1.0-mc26.2.jar`, for 26.4.1 it is `lite-client-1.1.0-mc26.4.1.jar`.

## What it does

All changes are visual and happen on your client only:

- **Particles:** a slider from 100% down to 0%. New particles are dropped before they are drawn. A switch also skips rain and snow particles.
- **Hide mobs beyond a distance:** mobs farther than the chosen distance are not drawn. Default is 64 blocks. The range goes from off to 256 blocks. Other players are always drawn.
- **Skip small things beyond a distance:** experience orbs and item entities farther than the chosen distance are not drawn. Off by default.
- **Reduce fog:** makes the fog band shorter, so less of the screen is covered by fog. The fog colour is not changed.
- **Reduce clouds:** skips drawing clouds.
- **Boost mode (F8):** turns every reduction on at once (particles 0%, rain and snow skipped, mobs beyond 32 blocks, small things beyond 16 blocks, reduced fog, no clouds). Turning Boost off goes back to the values you saved. Boost does not overwrite your saved sliders.
- **Readout:** an optional small box in the top-left corner shows your frames per second and how many things were hidden in the last frame. Off by default.

None of this changes gameplay: no reach changes, no hit changes, no movement changes, no extra packets. It only changes what your screen draws. Because it is client side, it is safe to use on a normal survival server. Check the rules of the server you play on anyway.

## Install

You need Java 25, Fabric Loader, Fabric API and the Lite Client jar for your Minecraft version.

1. Install Java 25 (for example Eclipse Temurin 25) if you do not have it. The Minecraft launcher can also use its own bundled runtime; if you use a custom launcher, pick Java 25.
2. Install Fabric Loader 0.20.1 or newer for your Minecraft version. The Fabric installer at <https://fabricmc.net/use/installer/> creates a profile such as "fabric-loader-26.4.1".
3. Put two files in your mods folder (`.minecraft/mods`):
   - the Fabric API jar for your version from the table above (for example `fabric-api-0.170.1+26.4.1.jar`)
   - the Lite Client jar for your version from the table above (for example `lite-client-1.1.0-mc26.4.1.jar`)

   Start the game with the Fabric profile. Mod Menu is optional. If you use Mod Menu, a settings button appears on the mod's entry in the mod list. Without Mod Menu, use the Right Shift key.

You can download all jars from the [Releases page](https://github.com/Tibe-d2010/lite-client/releases/latest). GitHub Actions also builds every version jar on each push.

## Keys

| Key | Action |
| --- | --- |
| Right Shift | Open the Lite Client settings screen |
| F8 | Turn Boost on or off |

Both keys can be changed in Minecraft's own Controls screen under the "Lite Client" category.

## Settings

The settings screen uses only normal Minecraft widgets (sliders, check boxes and one button).

- **Particle amount:** 0% to 100%, in steps of 5. 100% is normal.
- **Skip rain and snow particles:** on or off.
- **Hide mobs beyond:** off, or 8 to 256 blocks, in steps of 8. Default 64 blocks.
- **Skip small entities beyond:** off, or 8 to 256 blocks, in steps of 8. Default off.
- **Reduce fog:** on or off.
- **Reduce clouds:** on or off.
- **Boost mode (F8):** on or off.
- **Show FPS and hidden count:** on or off.

Settings are saved to `config/lite-client.json` in your Minecraft folder (the Fabric config folder). The file is read once when the game starts and written again each time you change a setting. You can edit it by hand while the game is closed; out-of-range values are fixed when it loads.

What Boost uses while it is on: particle amount 0%, rain and snow skipped, mobs hidden beyond 32 blocks, small entities hidden beyond 16 blocks, reduced fog, reduced clouds. Your saved values are kept and come back when Boost is off. The readout switch is not changed by Boost.

## Privacy

- No network connections. The mod has no code that opens a connection, downloads anything or uploads anything.
- No telemetry, no analytics, no accounts.
- No packet is ever sent to a server or to other players.
- The only file it writes is `config/lite-client.json`.
- No xray, no radar, no entity through-wall markers. Hidden entities are simply not drawn; nothing gives you information you would not normally see.

## What is not tested

The mods were compiled in a cloud Linux machine without a Minecraft client, so **the game was not run and no screen was looked at**. What was checked: `./gradlew build -Pmcversion=<version>` passes for all seven versions in the table above, against the Fabric API version in the table and Java 25. What was not checked in a running game:

- That the mixins apply at runtime on each version without a mixin error (the target methods were read from each version's bytecode, but they were not loaded in a live client).
- That the settings screen looks right and every slider and check box behaves correctly on each version.
- That hiding entities, particles, weather, fog and clouds looks right on screen.
- That the FPS and hidden counters show the right numbers.
- That the key binds appear under "Lite Client" in Controls.
- That the Mod Menu button works on each version.
- That the mod works next to Sodium or other mods (not built or tested alongside them).
- That a server accepts the connection with each version's jar installed (the mod has no server-side code and sends no packets).

Please test the items below and report what you see.

## What to test first in game

1. Start your Minecraft 26.x version with Fabric, the matching Fabric API and the matching Lite Client jar. Does the game reach the title screen with no crash? Check `logs/latest.log` for lines with `lite-client` or `mixin`.
2. Join a normal survival server. Did the connection work? Does anything look different with default settings (it should not)?
3. Press Right Shift. Does the settings screen open? Move the particle slider to 0% and back. Does the label update? Does closing and reopening the game keep the value?
4. Check `config/lite-client.json` in your Minecraft folder. Does it contain the values you set?
5. Turn on "Skip rain and snow particles" and wait for rain. Is the rain gone while the rain sound and wet ground remain?
6. Set "Hide mobs beyond" to a low value such as 16 and walk away from a mob. Does the mob vanish at about 16 blocks while another player stays visible?
7. Turn on "Skip small entities beyond" and drop an item far away. Does it vanish at the chosen distance?
8. Turn on "Reduce fog" and "Reduce clouds". Does fog get shorter and do clouds disappear?
9. Press F8. Does the action bar say "Boost on" and do all reductions apply? Press F8 again. Do your saved values come back?
10. Turn on "Show FPS and hidden count". Does the corner box appear, and does the hidden count go up when mobs are hidden?
11. Open Controls and check that both keys are listed under "Lite Client".
12. If you use Mod Menu, open the mod list and press the settings button on Lite Client.
13. Optional: add Sodium and check that the mod still works with it.

If something fails, send the crash report or `logs/latest.log`, and say which version you tested and which step failed.

## Build it yourself

You need JDK 25. The Gradle wrapper downloads Gradle 9.9.4 for you.

```bash
git clone https://github.com/Tibe-d2010/lite-client.git
cd lite-client
./gradlew build -Pmcversion=26.4.1
```

On Windows use `gradlew.bat build -Pmcversion=26.4.1`. Without `-Pmcversion` the build uses 26.4.1. The jar is written to `build/libs/lite-client-1.1.0-mc26.4.1.jar`.

To see the supported versions and their Fabric API versions:

```bash
./gradlew listVersions
```

To build all seven versions at once (Linux or macOS):

```bash
for v in 26.1 26.1.1 26.1.2 26.2 26.3 26.4 26.4.1; do ./gradlew build -Pmcversion=$v; done
```

Put the jar for your game version in your mods folder together with the matching Fabric API jar.

### How the versions are kept in one source tree

- `src/main/java` holds the shared code: config, HUD readout, key registration, slider and the optional Mod Menu hook.
- `src/versions/` holds a small folder per API family (`26_1`, `26_2`, `26_3`, `26_4`). Each folder has only the files that differ between Minecraft 26.x releases: the settings screen, a small `Compat` class (key type, screen access, HUD signature) and the five render mixins with the method signatures of that family.
- `build.gradle` has the version table (Minecraft version, Fabric API version, family) and picks one family with `-Pmcversion`.
- Fabric API 0.145.x for 26.1 and 26.1.1 has a packaging gap: the game jar refers to a Fabric class (`EntityLoadData`) that its bundled lifecycle module does not ship. The build adds the next module build only as a compile-only helper for that family. It does not go into the jar, and the runtime dependency is still Fabric API from the table.

## Project layout

- `src/main/java/dev/tibe/liteclient/` - shared mod entry point, config, HUD readout, slider, optional Mod Menu hook
- `src/versions/` - per-family glue: settings screen, `Compat`, five small client render mixins (each commented)
- `src/main/resources/` - `fabric.mod.json`, mixin config, icon and English text
- `.github/workflows/build.yml` - builds all seven jars on every push and attaches them to releases for tags like `v1.1.0`
- `CHANGELOG.md` - version history

## License

MIT. See [LICENSE](LICENSE).
