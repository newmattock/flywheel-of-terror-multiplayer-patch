# Flywheel of Terror Multiplayer Patch

Tiny Forge client-side patch for Minecraft 1.20.1 that restores a Multiplayer button on Flywheel of Terror's custom title screen.

## Compatibility

- Minecraft: 1.20.1
- Forge: 47.x
- Flywheel of Terror: tested with 1.0.1
- Side: client only

This patch does not include or redistribute Flywheel of Terror. Install the original mod separately, then add this patch jar to the same Prism/Minecraft `mods` folder.

## Install

1. Install Minecraft 1.20.1 with Forge 47.x.
2. Install Flywheel of Terror.
3. Download `fot-multiplayer-patch-1.0.0.jar` from this repository's release or from `dist/`.
4. Put the patch jar in the instance's `mods` folder.
5. Launch the instance and open the title screen.

## What It Does

Flywheel of Terror replaces the vanilla title screen with `com.example.flywheel_of_terror.fake_main_menu`. This patch listens for that screen's Forge init event and adds a vanilla-style Multiplayer button. The button respects Minecraft's normal multiplayer-disabled and ban checks, including the standard disabled tooltip.

## Verification

Prebuilt jar:

```text
SHA-256: 7c3218cc5c8e03d7ee26cdf1203d50d5220ffe45d6b3dd48fe70eb843c4f1177
```

The jar contains only:

- `META-INF/MANIFEST.MF`
- `META-INF/mods.toml`
- `com/codex/fotmultiplayerpatch/FotMultiplayerPatch.class`

## Build Notes

The source is included under `src/main/java`. The Gradle files define the expected Forge 1.20.1 environment for rebuilding with Java 17.
