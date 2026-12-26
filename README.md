# Unstable Generation, Forge 1.20.1 port (milestone 1)

Contains: classic Far Lands and `/farlands normal`. Not yet compiled or tested.

## Build
1. Install JDK 17.
2. Download the Forge 1.20.1 MDK from files.minecraftforge.net and unzip it.
3. Delete its `src` folder, then copy everything here over it (replace existing files).
4. Run `gradlew build` (Windows) or `./gradlew build` (macOS/Linux).
5. Put the jar from `build/libs` in your `mods` folder.

## Test
Make a NEW world with cheats on and run `/gamemode creative`, then `/farlands normal`.
