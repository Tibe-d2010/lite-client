# Changelog

## 1.1.0 - 2026-12-30

One jar per Minecraft version, from 26.1 up to 26.4.1. Same features as 1.0.0.

Supported Minecraft versions and jars:

| Minecraft | Jar | Fabric API |
| --- | --- | --- |
| 26.1 | `lite-client-1.1.0-mc26.1.jar` | 0.145.1+26.1 |
| 26.1.1 | `lite-client-1.1.0-mc26.1.1.jar` | 0.145.4+26.1.1 |
| 26.1.2 | `lite-client-1.1.0-mc26.1.2.jar` | 0.155.5+26.1.2 |
| 26.2 | `lite-client-1.1.0-mc26.2.jar` | 0.161.2+26.2 |
| 26.3 | `lite-client-1.1.0-mc26.3.jar` | 0.170.0+26.3 |
| 26.4 | `lite-client-1.1.0-mc26.4.jar` | 0.169.4+26.4 |
| 26.4.1 | `lite-client-1.1.0-mc26.4.1.jar` | 0.170.1+26.4.1 |

- Build one version with `./gradlew build -Pmcversion=26.1.2`. Default is 26.4.1.
- API differences between 26.x releases (key type, screen access, HUD signature, mixin method signatures) live in small per-family folders under `src/versions/`.
- The hidden count now resets in the HUD element once per frame, so all versions share the same code.
- GitHub Actions builds all seven jars on every push and attaches them to a release tag.

## 1.0.0 - 2026-12-30

First release. Built for Minecraft 26.4.1, Fabric Loader 0.20.1 and Fabric API 0.170.1+26.4.1.

- Config screen with vanilla widgets. Open with Right Shift or the Mod Menu button.
- Particle amount slider from 100% to 0%, and a switch to skip rain and snow particles.
- Hide mobs beyond a distance (64 blocks by default, off up to 256). Players stay visible.
- Skip small things (experience orbs, item entities) beyond a distance. Off by default.
- Reduce fog and clouds.
- Boost mode on F8: turns every reduction on at once. Turning it off restores your saved values.
- Optional corner readout with frames per second and the number of hidden things. Off by default.
- Settings saved to `config/lite-client.json`.
- Client side only. No network, no telemetry, no gameplay changes.
