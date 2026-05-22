# NeoForge VS Code Template — Dev Environment Setup

## Target Environment

| Component   | Version          |
|-------------|------------------|
| Minecraft   | 1.21.1           |
| Mod Loader  | NeoForge 21.1.x  |
| Java        | 21               |
| OS          | macOS (primary)  |
| Editor      | VS Code          |

Do not deviate from these versions without also updating `mod/gradle.properties` and `mod/src/main/templates/META-INF/neoforge.mods.toml`.

---

## Prerequisites

### Required

- **Java 21** — Temurin (recommended) or Homebrew `openjdk@21`
- **Git** — for version control and submodule management
- **VS Code** — with the Java Extension Pack installed

### Recommended VS Code Extensions

- [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
- [Gradle for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-gradle)

---

## Java 21 Setup (macOS)

Install via Homebrew:

```bash
brew install openjdk@21
```

Add to your shell profile (`~/.zshrc` or `~/.bash_profile`):

```bash
export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"
export JAVA_HOME="/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home"
```

Verify:

```bash
java -version   # should print: openjdk 21.x.x
```

> **Tip:** Use [direnv](https://direnv.net/) with a `.envrc` file to auto-switch `JAVA_HOME` per project.

---

## First-Time Setup

```bash
# 1. Clone the repository (use your copy if you used this as a GitHub Template)
git clone --recurse-submodules https://github.com/yourname/yourmod.git
cd yourmod

# 2. Allow the Gradle wrapper to run
chmod +x mod/gradlew

# 3. Download all NeoForge dependencies (takes a few minutes the first time)
cd mod && ./gradlew --refresh-dependencies

# 4. Generate VS Code project files
./gradlew eclipse   # or: ./gradlew genEclipseRuns
```

---

## Running in Dev Mode

Use the **VS Code Run & Debug** panel (Ctrl+Shift+D / Cmd+Shift+D):

| Config              | Purpose                          |
|---------------------|----------------------------------|
| `NeoForge: Client`  | Launch a dev Minecraft client    |
| `NeoForge: Server`  | Launch a dev Minecraft server    |
| `NeoForge: Data`    | Run data generators (JSON files) |

All configs automatically run `Mod: Prepare Runs` first.

---

## Build

```bash
cd mod
./gradlew build
```

Output JAR: `mod/build/libs/<modid>-<version>.jar`
