# Exhibit Walk

Turn any room into a small museum. Exhibits stand around you on plinths, each with an information panel you can read page by page.

## Status

Early version for PICO, written with the PICO Spatial SDK (Kotlin, Android). It has **not been run in the PICO emulator or on a headset yet**.

## What the code does so far

- Places three sample exhibits on an arc in front of you, in your own room
- Shows a panel above each one with a title, two big facts, and Back and Next buttons to turn the pages
- Loads all the content from [`exhibits.json`](app/src/main/assets/exhibits.json), so a museum could add its own without changing code
- Refuses content with mistakes in it, such as a missing page or a wrong colour

Plain blocks stand in for the objects for now.

## Roadmap

- [x] First version with three exhibits and information panels
- [ ] Run it in the PICO emulator and fix what's wrong
- [ ] Show pictures and infographics on the panels
- [ ] Play short videos
- [ ] Replace the blocks with 3D models
- [ ] Let people place an exhibit where they want it in the room

## Build it

GitHub Actions runs the unit tests and builds a debug APK on every push. The APK is under **Artifacts** in the latest "Build PICO app" run.

To build it yourself, use JDK 17 and Gradle 8.13: `gradle testDebugUnitTest assembleDebug`.

## Credits

The way panels are attached and sized follows [PicoSpatialTutorial](https://github.com/lazygunner/PicoSpatialTutorial) by DarkString (MIT License).

The code was written with Claude, an AI assistant, from my idea and direction.
