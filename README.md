# Hide HUD Mod

Minecraft 1.20.1 client/server utility for hiding the in-game HUD from server commands.

## Commands

```
/hud hide @a
/hud show @a

/hud hide @a 5
/hud show @a 5

/hud hide @a 5 true
```

- The selector can target any players.
- The time is in seconds.
- Without a time, the state changes immediately.
- A timed hide/show uses a smooth screen fade transition.
- `true` on `hide` also hides the first-person hand.
- `show` restores the hand as well, regardless of how it was hidden.
- The normal permission level is 2.
- Builds are produced automatically by GitHub Actions for Fabric and Forge 1.20.1.

## HUD compatibility

The Forge build hides regular HUD overlays individually instead of cancelling the complete HUD render pass. Title text, title subtitles, actionbar messages and vanilla subtitles remain visible.

Forge also has optional compatibility with Subtitle Mod 1.3.3: its custom subtitles stay visible while the HUD is hidden. Subtitle Mod and CatoAPI are not required dependencies.

The mod also suppresses supported HUD overlays such as minimaps, including Xaero's minimap on supported 1.20.1 installations.

No client command is required: the server command sends the HUD state to each targeted client.

## Build

Fabric uses Yarn mappings `1.20.1+build.10:v2` for the 1.20.1 source set.
