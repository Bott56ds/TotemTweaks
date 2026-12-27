# BOTT TOTEM+

A client-side Fabric mod project by **BottMC_YT** for Minecraft Java **26.2**.

## Included in this starter release
- Custom Totem of Undying icon used as the mod cover in Mod Menu.
- Client HUD showing main-hand/offhand totem status, carried totem count, and a session pop counter.
- Cyan HUD panel and brief full-screen flash when the local inventory totem count decreases.
- Press **H** to toggle the HUD (the key can be changed in Minecraft Controls).
- Config saved to `config/bott-totem-plus.json`.
- Client-only: no server plugin or server-side mod is required.

## Important limitation
The pop counter currently uses a client-side inventory-count decrease as a best-effort signal. Moving or dropping a totem can also increment it, so it is not a guaranteed exact server pop detector. This first build does not yet include custom first/third-person totem models, pop particles, custom sound packs, or an in-game settings screen. Those should be added after this 26.2 base compiles and is tested.

## Build
Requires **Java 25** and **Gradle 9.5.1**. Run:

```bash
gradle clean build
```

The mod jar will be in `build/libs/`.

## GitHub Actions build
The included workflow `.github/workflows/build.yml` builds the project on GitHub using Java 25 and Gradle 9.5.1. Upload this folder to a GitHub repository, then open **Actions → Build BOTT TOTEM+ → Run workflow**. Download the `BOTT-TOTEM-PLUS-26.2` artifact from the completed run.

## Install
Put the built jar in your Fabric `mods` folder alongside Fabric API for Minecraft 26.2. The icon path is `assets/bott_totem_plus/icon.png` and is declared in `fabric.mod.json`.
