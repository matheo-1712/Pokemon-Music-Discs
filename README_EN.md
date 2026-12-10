<div align="center">

# 🎵 Pokémon Music Discs

**A Minecraft mod (Fabric & NeoForge)** that adds **22 custom music discs** inspired by the Pokémon universe, all craftable in survival mode.

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green?style=for-the-badge&logo=minecraft)](https://minecraft.net)
[![Cobblemon](https://img.shields.io/badge/Compatible-Cobblemon-blue?style=for-the-badge)](https://cobblemon.com)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

🌐 **[Version française → README.md](README.md)**

</div>

---

## 📋 Table of Contents

- [📦 Installation](#-installation)
- [🎮 Usage](#-usage)
- [🛠️ Crafting Recipes](#️-crafting-recipes)
- [🎵 Music List](#-music-list)
- [🗂️ Project Structure](#️-project-structure)
- [⚙️ Compatibility](#️-compatibility)
- [❓ Troubleshooting](#-troubleshooting)
- [👥 Contributors](#-contributors)

---

## 📦 Installation

1. Install **Fabric** (with [Fabric API](https://modrinth.com/mod/fabric-api)) or **NeoForge** for Minecraft **1.21.1**
2. Download the jar for your loader:
   - `pokemon-music-discs-fabric-<version>.jar`
   - `pokemon-music-discs-neoforge-<version>.jar`
3. Put it in your instance's `mods/` folder

> [!IMPORTANT]
> The mod must be installed **on the server and on every client**: items and recipes live on the server, textures and sounds on the client.

> [!NOTE]
> The mod replaces the old datapack/resourcepack: remove them from your worlds and resource packs. Old discs (modified `music_disc_13`) are **not** converted.

### Building from source

```
./gradlew build
```
The jars end up in `fabric/build/libs/` and `neoforge/build/libs/`.

---

## 🎮 Usage

### Using a disc

1. Craft the desired disc (see [Crafting Recipes](#️-crafting-recipes))
2. **Right-click** a **Jukebox** with the disc in hand
3. The music plays 🎶

In creative mode, the discs are in the **Tools & Utilities** tab. You can also get them with:
```
/give @p pokemon_disc:cynthia_battle
```

> [!TIP]
> You can stop the music by **right-clicking the Jukebox** with an empty hand.

---

## 🛠️ Crafting Recipes

> [!NOTE]
> Each disc is crafted with **7 Paper + its game's item + its ingredient** in a crafting table (shapeless recipe — item order doesn't matter).

```
[ Paper ] [ Paper ]  [ Paper  ]
[ Paper ] [INGREDIENT] [ Paper ]
[ Paper ] [ Paper ]  [GAME ITEM]
```

### Item of each game

The item is set by `item_craft` in `discs/<game>/jeu.json`.

| 🎮 Game | 🧶 Game item |
|---|---|
| **DP** (`dp/`) | Light blue wool (`minecraft:light_blue_wool`) |
| **XY** (`xy/`) | Blue wool (`minecraft:blue_wool`) |
| **PMD** (`pdm/`) | Cyan wool (`minecraft:cyan_wool`) |
| **SM** (`sl/`) | Orange wool (`minecraft:orange_wool`) |
| **USUM** (`usul/`) | Purple wool (`minecraft:purple_wool`) |
| **SV** (`ev/`) | Red wool (`minecraft:red_wool`) |
| **SwSh** (`eb/`) | Light gray wool (`minecraft:light_gray_wool`) |
| **B2W2** (`n2b2/`) | Black wool (`minecraft:black_wool`) |
| **ORAS** (`rosa/`) | Green wool (`minecraft:green_wool`) |
| **PLA** (`lpa/`) | White wool (`minecraft:white_wool`) |
| **ZA** (`za/`) | Lime wool (`minecraft:lime_wool`) |
| No game (`autres/`) | — (8 paper) |


### Recipe Table

| 🎵 Disc | 🔑 Ingredient | 🎨 Theme |
|---|---|---|
| **SM - Battle! Lusamine** | `minecraft:packed_ice` | ❄️ Electric / Fairy |
| **Battle! Red** | `minecraft:red_dye` | 🔴 Legendary |
| **ORAS - Battle! Wally** | `minecraft:white_dye` | ⚪ Battle |
| **PLA - Battle! Volo** | `minecraft:amethyst_shard` | 💜 Arceus / Hisui |
| **DP - Battle! Cynthia** | `minecraft:diamond` | 💎 Sinnoh Champion |
| **ZA - Battle! Corbeau** | `minecraft:echo_shard` | 🩵 Dragon |
| **XY - Battle! Diantha** | `minecraft:purple_dye` | 🌸 Kalos Champion |
| **PMD - Dialga's Fight to the Finish!** | `minecraft:clock` | 🕐 Time Legendary |
| **SV - Final Boss** | `minecraft:nether_star` | ⭐ Final Boss |
| **SM - Battle! Gladion** | `minecraft:black_dye` | ⚫ Alola Rival |
| **SM - Battle! Guzma** | `minecraft:spider_eye` | 🕷️ Team Skull |
| **SM - League Battle** | `minecraft:blaze_powder` | 🔥 Alola Pokémon League |
| **SwSh - Battle! Gym Leader** | `minecraft:gold_ingot` | 🟡 Sword/Shield Gym |
| **B2W2 - Battle! Iris** | `minecraft:dragon_breath` | 🐉 Unova Champion |
| **ZA - Battle! Jacinthe** | `minecraft:pink_dye` | ⚙️ Steel |
| **SV - Battle! Penny** | `minecraft:emerald` | 💚 Team Star |
| **SM - Battle! Red & Blue** | `minecraft:lapis_lazuli` | 🔵 Legendary Rivals |
| **SV - Battle! Team Star** | `minecraft:coal` | ⭐ Team Star |
| **USUM - Battle! Ultra Necrozma** | `minecraft:glowstone_dust` | ✨ Ultra Space |
| **SwSh - Battle! Bede** | `minecraft:honeycomb` | 🍯 Battle |
| **SwSh - Zacian Illusion** | `minecraft:prismarine_crystals` | 🧊 Fairy |
| **DP - Eterna Forest** | `minecraft:oak_sapling` | 🌳 Sinnoh Forest |

---

## 🎵 Music List

<details>
<summary><b>📜 Show all 21 tracks</b></summary>

| # | English Name | French Name | Item ID |
|---|---|---|---|
| 1 | SM - Battle! Lusamine | SL - Combat contre Elsa-Mina | `pokemon_disc:elsa_mina_battle` |
| 2 | Battle! Red | Combat contre Red | `pokemon_disc:red_battle` |
| 3 | ORAS - Battle! Wally | ROSA - Combat contre Timmy | `pokemon_disc:timmy_battle` |
| 4 | PLA - Battle! Volo | LPA - Combat contre Percupio | `pokemon_disc:volo_battle` |
| 5 | DP - Battle! Cynthia | DP - Combat contre Cynthia | `pokemon_disc:cynthia_battle` |
| 6 | ZA - Battle! Corbeau | ZA - Combat contre Corvault | `pokemon_disc:corvault_battle` |
| 7 | XY - Battle! Diantha | XY - Combat contre Dianthéa | `pokemon_disc:dianthea_battle` |
| 8 | PMD - Dialga's Fight to the Finish! | PDM - Combat final contre Dialga | `pokemon_disc:djm_dialga_final_theme` |
| 9 | SV - Final Boss | EV - Boss final | `pokemon_disc:final_boss_ev` |
| 10 | SM - Battle! Gladion | SL - Combat contre Gladio | `pokemon_disc:gladio_battle` |
| 11 | SM - Battle! Guzma | SL - Combat contre Guzma | `pokemon_disc:guzma_battle` |
| 12 | SM - League Battle | SL - Combat de Ligue | `pokemon_disc:gym_battle_sl` |
| 13 | SwSh - Battle! Gym Leader | EB - Combat contre un Champion d'Arène | `pokemon_disc:gym_battle_eb` |
| 14 | B2W2 - Battle! Iris | N2B2 - Combat contre Iris | `pokemon_disc:iris_battle` |
| 15 | ZA - Battle! Jacinthe | ZA - Combat contre Violine | `pokemon_disc:jacinthe_battle` |
| 16 | SV - Battle! Penny | EV - Combat contre Pania | `pokemon_disc:penny_battle` |
| 17 | SM - Battle! Red & Blue | SL - Combat contre Red et Blue | `pokemon_disc:red_blue_battle` |
| 18 | SV - Battle! Team Star | EV - Combat contre la Team Star | `pokemon_disc:teamstar_battle` |
| 19 | USUM - Battle! Ultra Necrozma | USUL - Combat contre Ultra-Necrozma | `pokemon_disc:ultranecrozma_battle` |
| 20 | SwSh - Battle! Bede | EB - Combat contre Travis | `pokemon_disc:travis_battle` |
| 21 | SwSh - Zacian Illusion | EB - Illusion de Zacian | `pokemon_disc:zacian_illusion` |
| 22 | DP - Eterna Forest | DP - Forêt de Vestigion | `pokemon_disc:eterna_forest` |

</details>

---

## 🗂️ Project Structure

```
Pokemon-Music-Discs/
├── discs/                          # The discs: one folder per game, then one per disc
│   ├── texture.png                 # Default texture for every disc
│   ├── sl/
│   │   ├── jeu.json                # Game prefix per language + the game's crafting item
│   │   ├── texture.png             # Optional: default texture for the game's discs
│   │   ├── gladio_battle/          # Folder name = disc ID
│   │   │   ├── disque.json         # Title, crafting ingredient
│   │   │   ├── musique.ogg         # Mono track
│   │   │   ├── texture.png         # Optional: the disc's 16×16 texture
│   │   │   └── source.flac         # Optional: original track (not versioned)
│   │   └── guzma_battle/ …
│   ├── ev/ …
│   └── autres/                     # Discs without a game (empty prefix)
├── common/                         # Code shared by both loaders
├── fabric/                         # Registration via Fabric API
├── neoforge/                       # Registration via DeferredRegister
├── gradle/discs.gradle             # Generates items, sounds, recipes, translations… from discs/
├── gradle/publish.gradle           # Modrinth / CurseForge publishing
├── tools/convertir-mono.ps1        # Audio conversion (source.* → mono musique.ogg)
├── .run/                           # IntelliJ shortcuts
└── .github/                        # Build & release workflows
```

### ➕ Adding a disc

1. Create its folder inside its game's folder, for example `discs/ev/nemona_battle/`. The folder name becomes the item ID (`pokemon_disc:nemona_battle`).
2. Put in it:
   - `texture.png` (optional): the 16×16 texture. Without it, the disc uses `discs/<game>/texture.png`, or else `discs/texture.png`.
   - `disque.json`:
     ```json
     {
       "title": { "en_us": "Battle! Nemona", "fr_fr": "Combat contre Menzi" },
       "ingredient": "minecraft:diamond"
     }
     ```
   - the music: either `musique.ogg` directly, **in mono**, or the original track named `source.mp3` (or `.flac`, `.wav`…), then run `.\tools\convertir-mono.ps1` to create `musique.ogg`.
3. Build: `./gradlew build`

Everything else is generated: the item, the sound, the jukebox song (length read from the .ogg), the recipe (7 paper + the game item + the ingredient), the translations and the `c:music_discs` tag. The displayed title automatically gets the game prefix in each language: "SV - Battle! Nemona", "EV - Combat contre Menzi".

- **New game**: create `discs/<game>/jeu.json`:
  ```json
  { "prefixe": { "en_us": "SV", "fr_fr": "EV" }, "item_craft": "minecraft:red_wool" }
  ```
  `item_craft` is optional: without it, the game's discs are crafted with 8 paper.
- **Ingredients**: two discs of the same game need different ingredients; the build rejects identical recipes.
- **Comparator signal**: optional, add `"comparator_output": 1` to 15 to `disque.json`.
- **Changing a track**: replace `source.*` and run the script again; it only reconverts sources newer than their `musique.ogg`. The build rejects stereo tracks, which would be heard everywhere in the world.

### ⌨️ IntelliJ shortcuts

The `.run/` folder adds these to IntelliJ's run configurations menu (folder **Pokemon Discs**):

| Shortcut | Gradle task | Purpose |
|---|---|---|
| Convertir les musiques (mono) | `convertirMusiques` | Converts `source.*` files into mono `musique.ogg` |
| Générer les disques | `:common:generateDiscs` | Regenerates the resources from `discs/` |
| Compiler le mod | `build` | Builds the Fabric and NeoForge jars |
| Lancer le jeu (NeoForge) | `:neoforge:runClient` | NeoForge test client |
| Lancer le jeu (Fabric) | `:fabric:runClient` | Fabric test client |
| Vérifier les jars | `verifierJars` | Builds then checks the jars like CI does |
| Nettoyer | `clean` | Deletes build files |

---

## ⚙️ Compatibility

| Criterion | Value |
|---|---|
| **Minecraft version** | `1.21.1` |
| **Loader** | Fabric (+ Fabric API) / NeoForge |
| **Java** | 21 |

---

## ❓ Troubleshooting

<details>
<summary><b>🔇 The music doesn't play</b></summary>

1. Make sure the mod is also installed **on the client**
2. Check the **Jukebox/Note Blocks** volume in Options → Music & Sounds
3. Test with `/playsound pokemon_disc:music_disc.corvault_battle record @p`

</details>

<details>
<summary><b>🧩 The recipes don't show up</b></summary>

1. Make sure the mod is installed **on the server**
2. Check the logs: `logs/latest.log` (search for `pokemon_disc`)

</details>

---

## 👥 Contributors

<div align="center">

|                                             Avatar                                              |      Name       |     Role     |
|:-----------------------------------------------------------------------------------------------:|:---------------:|:------------:|
| <img src="https://github.com/matheo-1712.png" width="64" height="64" style="border-radius:50%"> | **matheo-1712** | ⚙️ Developer |

</div>

> [!NOTE]
> Want to contribute? Feel free to open a pull request or suggest new Pokémon music tracks!

---

<div align="center">

🌐 [Version française](README.md) · 📂 [Project Structure](#️-project-structure) · 🔝 [Back to top](#-pokémon-music-discs)

</div>
