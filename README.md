# NeoForge VS Code Template

A ready-to-use GitHub Template for NeoForge Minecraft mods targeting **Minecraft 1.21.1**, built and debugged in **VS Code** on macOS.

## What's Included

| Feature | Details |
|---------|---------|
| NeoForge MDK | Pre-configured Gradle build for NeoForge 21.1.x |
| Example Item | `ExampleItem` — a right-clickable item with tooltip, fully commented |
| Creative Tab | `ExampleMod` tab showing the example item |
| Example Recipe | Shapeless recipe: `dirt` → `example_item` |
| VS Code Launch | Client / Server / Data run configurations |
| VS Code Tasks | Build, deploy, and Prism Launcher tasks |
| GitHub Actions | CI build on push/PR + JAR release on version tag |
| AI Instructions | Copilot / Claude Code instructions for NeoForge conventions |

---

## Requirements

- **Java 21** (Temurin recommended — see [docs/DEV_ENV_SETUP.md](docs/DEV_ENV_SETUP.md))
- **VS Code** with [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
- **Git**

---

## Using This Template

### 1. Create your repository

Click **"Use this template"** on GitHub to create a new repo from this template.

### 2. Rename your mod

Update `mod/gradle.properties`:

```properties
mod_id=yourmodid          # lowercase, no spaces, [a-z][a-z0-9_]{1,63}
mod_name=Your Mod Name
mod_group_id=com.yourname.yourmodid
mod_version=1.0.0
mod_license=MIT           # see https://choosealicense.com/
```

Update `mod/src/main/templates/META-INF/neoforge.mods.toml`:

```toml
authors="YourName"
description='''
What your mod does.
'''
```

### 3. Rename the package and main class

Move the source tree from `com/example/examplemod/` to your own package:

```
mod/src/main/java/com/yourname/yourmodid/
```

Update `ExampleMod.java`:

```java
public static final String MODID = "yourmodid";  // must match gradle.properties
```

Rename the class itself (e.g. `YourMod.java`) and update the `@Mod` annotation.

### 4. Rename the resource directories

```
assets/examplemod/ → assets/yourmodid/
data/examplemod/   → data/yourmodid/
```

Update all JSON files that reference `examplemod:` to use `yourmodid:`.

### 5. Fix the VS Code launch config

In `.vscode/launch.json`, update every occurrence of `examplemod` in the `-Dfml.modFolders` flag:

```json
"-Dfml.modFolders=yourmodid%${workspaceFolder}/mod/bin/main"
```

### 6. First build

```bash
cd mod
chmod +x gradlew
./gradlew build
```

---

## Project Structure

```
mod/
  src/main/java/com/example/examplemod/
    ExampleMod.java               Mod entry point (@Mod)
    item/
      ExampleItem.java            Right-click item with cooldown + tooltip
    registry/
      ModItems.java               DeferredRegister for items
      ModCreativeTabs.java        Creative mode tab
  src/main/resources/
    assets/examplemod/
      lang/en_us.json             Display names and tooltips
      models/item/example_item.json
      textures/item/example_item.png  Replace with your artwork
    data/examplemod/
      recipe/example_recipe.json  dirt → example_item (shapeless)
  src/main/templates/META-INF/
    neoforge.mods.toml            Mod metadata (build-time substitution)
  build.gradle                    NeoForge build config
  gradle.properties               Mod ID, versions (edit this first)
.vscode/
  launch.json                     Client / Server / Data debug configs
  tasks.json                      Gradle + Prism tasks
.github/
  workflows/build.yml             CI: build on push, release on tag
  copilot-instructions.md         AI assistant coding guidelines
docs/
  PROJECT_GUIDE.md                Customization checklist + resource links
  DEV_ENV_SETUP.md                Java 21 + VS Code setup guide
```

---

## Releasing

Push a tag matching `v*` to trigger a GitHub Release with the JAR attached:

```bash
git tag v1.0.0
git push origin v1.0.0
```

---

## Resources

- [NeoForge Documentation](https://docs.neoforged.net/)
- [NeoForge Discord](https://discord.neoforged.net/)
- [NeoForge MDK](https://github.com/neoforged/MDK)
- [Latest NeoForge Versions](https://projects.neoforged.net/neoforged/neoforge)
- [Choose a License](https://choosealicense.com/)
