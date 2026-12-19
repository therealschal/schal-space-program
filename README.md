# SCHAL SPACE PROGRAM

Minecraft Java 1.21.1 Fabric mod project.

This repository contains the first playable foundation: server-persistent player credits and jobs, plus the Job Terminal GUI.

## Build

Requires Java 21 and Gradle 8.10.2. Run `gradle build` from the repository root. The GitHub Actions workflow builds the mod on every push and uploads the installable JAR as an artifact.

## First test

1. Install Fabric Loader for Minecraft 1.21.1 and Fabric API.
2. Put the built `schal_space_program-*.jar` into the `mods` folder.
3. In a world, get the Job Terminal from the Functional Blocks creative tab, or use `/give @s schal_space_program:job_terminal`.
4. Right-click it, select a job, accept and complete the cargo order.
5. Use `/credits` to view your balance. Operators can use `/credits add <amount>`.

The background economy is deliberately data-driven: no ticking simulation is used for unloaded chunks.
