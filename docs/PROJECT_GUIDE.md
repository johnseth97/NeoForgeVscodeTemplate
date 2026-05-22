# NeoForge VS Code Template — Project Guide

## Purpose

This repository is a GitHub Template for creating NeoForge mods targeting Minecraft 1.21.1, developed in VS Code on macOS.

It provides:
- A working build system (Gradle wrapper + NeoForge MDK)
- VS Code launch configs for client, server, and data-gen runs
- GitHub Actions CI (build on push, release on tag)
- A single commented example item as a starting point

---

## Source Priority (for AI assistants)

When making decisions, follow this priority order:

1. `.github/copilot-instructions.md` — absolute rules and coding standards
2. `docs/PROJECT_GUIDE.md` (this file) — project goals and structure
3. `docs/DEV_ENV_SETUP.md` — environment and toolchain requirements

---

## Repository Layout

```
mod/                    NeoForge mod source
  src/main/java/        Java source code
  src/main/resources/   Assets (models, textures, lang, recipes)
  src/main/templates/   Files interpolated at build time (neoforge.mods.toml)
  build.gradle          Build configuration
  gradle.properties     Mod ID, version, NeoForge version
  settings.gradle       Gradle project settings
.vscode/
  launch.json           Client / Server / Data run configs
  tasks.json            Gradle task shortcuts
.github/
  workflows/build.yml   CI: build + release workflow
  copilot-instructions  AI coding guidelines
docs/                   Developer documentation
instances/              Local test Minecraft instances (not committed)
```

---

## Key Customization Points

After creating your repo from this template, update these locations:

| File | What to change |
|------|----------------|
| `mod/gradle.properties` | `mod_id`, `mod_name`, `mod_group_id`, `mod_license`, `mod_version` |
| `mod/src/main/templates/META-INF/neoforge.mods.toml` | `authors`, `description`, issue tracker URL |
| `ExampleMod.java` | Class name, `MODID` constant, package |
| `ModItems.java` | Replace `EXAMPLE_ITEM` with your items |
| `ModCreativeTabs.java` | Tab name, icon, item list |
| `ExampleItem.java` | Your item behavior |
| `assets/examplemod/` | Rename directory to your mod ID, update textures |
| `data/examplemod/` | Rename directory to your mod ID, update recipes |
| `.vscode/launch.json` | Update `examplemod` in `-Dfml.modFolders` to your mod ID |

---

## Adding New Items

1. Create `YourItem.java` in `item/` (copy from `ExampleItem.java`)
2. Register it in `ModItems.java` with `ITEMS.register("your_item", ...)`
3. Add it to `ModCreativeTabs.java` in the `displayItems` lambda
4. Add `item.examplemod.your_item` to `en_us.json`
5. Create `assets/examplemod/models/item/your_item.json`
6. Add a texture PNG at `assets/examplemod/textures/item/your_item.png`
7. (Optional) Add a recipe in `data/examplemod/recipe/your_recipe.json`

---

## NeoForge Resources

- [NeoForge Docs](https://docs.neoforged.net/)
- [NeoForge Discord](https://discord.neoforged.net/)
- [MDK on GitHub](https://github.com/neoforged/MDK)
- [Latest NeoForge Versions](https://projects.neoforged.net/neoforged/neoforge)
