# Copilot Instructions for AI Agents

## Project Overview
This is a Java project organized for modular gameplay logic, likely for a game or simulation involving exploration, zones, and player management. The codebase is split into logical packages: `entorno` (environment/zones), `objetos` (objects/vehicles/items), and `player` (player logic/resources).

## Architecture & Key Components
- **Main.java**: Entry point. Use this for launching the application.
- **src/entorno/**: Contains classes for different zone types (`Zona`, `ZonaArrecife`, `ZonaProfunda`, `ZonaVolcanica`, `Zonas`) and environment logic (`NaveEstrellada`).
- **src/objetos/**: Contains game objects such as vehicles (`NaveExploradora`, `RobotExcavador`, `Vehiculo`), items (`Item`, `ItemTipo`), and access logic (`AccesoProfundidad`).
- **src/player/**: Player logic (`Jugador`) and resource management (`Oxigeno`).

## Build & Run Workflow
- **Build/Run**: Use the provided `Makefile` for all build and run operations:
  - `make compile` — Cleans and compiles all sources to `bin/`
  - `make run` — Compiles and runs the main class
  - `make clean` — Removes all compiled files
- **Source Structure**: All Java sources are under `src/`, with the main class at the root.
- **No external dependencies**: All code is local; no third-party libraries detected.

## Patterns & Conventions
- **Packages**: Use package declarations matching directory structure (`entorno`, `objetos`, `player`).
- **Class Organization**: Each major concept (zone, object, player) is a separate class. Extend or compose these for new features.
- **No advanced frameworks**: Pure Java, no Spring, Maven, or Gradle.
- **Game Logic**: Zones and objects are likely interacted with by the player. Follow existing class separation for new features.

## Examples
- To add a new zone type, create a new class in `src/entorno/` and extend `Zona`.
- To add a new vehicle, create a class in `src/objetos/` and follow the pattern in `Vehiculo` or `NaveExploradora`.
- For player features, update or extend `Jugador` in `src/player/`.

## Integration Points
- All cross-component logic should use public methods and constructors. Avoid direct field access across packages.
- Main game loop or orchestration should be placed in `Main.java`.

## Additional Notes
- If you add new packages, update the Makefile and package declarations accordingly.
- Keep class responsibilities focused and avoid mixing zone, object, and player logic.

---
If any section is unclear or missing details, please provide feedback or specify which workflows, patterns, or files need deeper documentation.