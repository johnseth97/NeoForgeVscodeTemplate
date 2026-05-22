# GitHub Copilot / AI Assistant Instructions — NeoForge VS Code Template

## Mandatory Environment

This template targets:

- Minecraft: 1.21.1
- Mod Loader: NeoForge
- Java: 21
- Host development environment: macOS (Homebrew OpenJDK 21)
- Editor: VS Code

All generated code, build steps, and recommendations must remain compatible with this exact environment.

## Absolute Rules

- Never suggest Fabric.
- Never suggest legacy Forge.
- Only use NeoForge-compatible APIs, patterns, and tooling.
- Do not change Minecraft, NeoForge, or Java versions unless explicitly asked.
- Do not scaffold large systems unless explicitly requested.

## Required Workflow

Follow this order:

1. Write / edit code
2. `./gradlew build` — confirm it compiles
3. Test in dev client (`NeoForge: Client` launch config)
4. Test on dev server (`NeoForge: Server` launch config)
5. Commit

Do not skip testing stages when proposing implementation steps.

## Project Priorities

Prefer:

- minimal, safe implementations
- modular design using NeoForge-native DeferredRegister
- data-driven patterns (JSON recipes, loot tables, models) over hard-coded logic
- few or no external dependencies

Avoid by default:

- mixins (high risk, hard to debug)
- world generation or custom dimensions (high complexity)
- complex rendering systems (shader-level or custom render passes)
- deep cross-mod integrations (tight coupling, breaks on updates)
- unnecessary libraries

## Dependency Policy

Dependency preference order:

1. No external dependencies (prefer vanilla/NeoForge APIs)
2. Well-known, actively maintained NeoForge-compatible libs only if clearly justified
3. No Fabric-only or legacy-Forge-only libraries ever

## Repo Structure

```
mod/          NeoForge mod source (build.gradle, src/, gradle/)
.vscode/      VS Code launch and task configs
.github/      CI/CD workflows and AI instructions
docs/         Developer documentation
instances/    Local test Minecraft instances (gitignored data)
```

Do not mix runtime files with source files.

## Key Files to Read Before Editing

- `mod/gradle.properties` — mod ID, name, version, group
- `mod/src/main/templates/META-INF/neoforge.mods.toml` — mod metadata
- `mod/src/main/java/com/example/examplemod/ExampleMod.java` — entry point
- `docs/DEV_ENV_SETUP.md` — environment prerequisites

## Coding Defaults

When generating code:

- Assume NeoForge on Minecraft 1.21.1, Java 21
- Prefer simple and explicit code over abstraction-heavy patterns
- Keep additions small and testable
- Use DeferredRegister for all registry objects
- Check `level.isClientSide()` before any server-only logic
- All registry names must be lowercase snake_case to match the mod ID pattern

## Stop Conditions

Stop and ask for explicit direction before:

- Adding major new dependencies
- Implementing mixins, worldgen, or complex rendering
- Changing version targets (Minecraft, NeoForge, Java)
- Restructuring the repository layout
- Pushing to remote or creating releases
