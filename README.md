# Yet Another Planner

An in-game factory planner for the Minecraft modpack GregTech: New Horizons
(Minecraft 1.7.10, Forge). The goal is to place machines on a board, link them,
and see the real throughput and bottlenecks.

This is a **remake of [gtnhplanner.com](https://gtnhplanner.com)** as a Minecraft
mod: the aim is to bring the same interface and features into the game. An
[official mod](https://github.com/jackwrichards/gtnh-planner-mod) exists, but it
seems to be abandoned: its last release dates from October 2026. I am writing my
own version from scratch, to learn Minecraft modding and to support recent
versions of the pack.

**Work in progress:** only the board itself works for now (panning, smooth zoom
and grid).

## Tech

Java, Minecraft Forge, ModularUI2, Gradle.

## Build

Requires JDK 25.

    ./gradlew build

## Credits

- [gtnhplanner.com](https://gtnhplanner.com) and its
  [source code](https://github.com/jackwrichards/gtnh-factory-flow):
  the original design, colours and behaviour
- [Official mod](https://github.com/jackwrichards/gtnh-planner-mod) and
  [PlanNH](https://github.com/GTNewHorizons/PlanNH): references for the
  in-game implementation

This is an independent project, not affiliated with any of them.
