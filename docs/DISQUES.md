# Guide des disques

Tous les disques du mod sont dans le dossier `discs/` : un dossier par jeu, puis un dossier par disque. À la compilation, le mod génère tout seul l'item, le son, la chanson du jukebox, la recette, les traductions et le tag `c:music_discs`. Ajouter un disque ne demande aucune ligne de code.

## Organisation

```
discs/
├── texture.png                 # Texture par défaut de tous les disques
└── sl/                         # Un dossier par jeu
    ├── jeu.json                # Préfixe du titre et item de craft du jeu
    ├── texture.png             # Facultatif : texture par défaut des disques du jeu
    └── gladio_battle/          # Un dossier par disque : son nom devient l'ID de l'item
        ├── disque.json         # Titre et ingrédient
        ├── musique.ogg         # La musique, en mono
        ├── texture.png         # Facultatif : la texture du disque (16×16)
        └── source.mp3          # Facultatif : la musique d'origine, jamais incluse dans le mod
```

## Ajouter un disque

1. Crée son dossier dans celui de son jeu, par exemple `discs/ev/nemona_battle/`. Le nom du dossier devient l'ID de l'item : `pokemon_disc:nemona_battle`. Il ne peut contenir que des minuscules, des chiffres et `_`.
2. Ajoute un `disque.json` :
   ```json
   {
     "title": { "en_us": "Battle! Nemona", "fr_fr": "Combat contre Menzi" },
     "ingredient": "minecraft:emerald"
   }
   ```
3. Ajoute la musique (voir [Musique](#musique)).
4. Ajoute une `texture.png` si tu en as une. Sinon, le disque prend la texture par défaut de son jeu, puis celle de `discs/texture.png`.
5. Compile le mod (`./gradlew build`).

En jeu, le titre reçoit tout seul le préfixe du jeu dans chaque langue : « EV - Combat contre Menzi », « SV - Battle! Nemona ».

### `disque.json`

| Champ | Obligatoire | Rôle |
|---|---|---|
| `title` | oui | Titre par langue. `en_us` est obligatoire, les autres langues reprennent l'anglais s'il manque leur traduction |
| `ingredient` | oui | Ingrédient du craft. Deux disques d'un même jeu doivent avoir des ingrédients différents |
| `comparator_output` | non | Signal du comparateur, de 1 à 15. Par défaut, il dépend de la place du disque dans la liste |

La durée du disque n'est pas à indiquer : elle est lue dans `musique.ogg`.

## Ajouter un jeu

Crée son dossier dans `discs/` avec un `jeu.json` :

```json
{
  "prefixe": { "en_us": "SV", "fr_fr": "EV" },
  "item_craft": "minecraft:red_wool"
}
```

- `prefixe` : l'abréviation du jeu dans chaque langue, ajoutée devant le titre de ses disques. Laisse-la vide (`""`) pour n'afficher que le titre.
- `item_craft` (facultatif) : l'item ajouté à la recette de tous les disques du jeu. Sans lui, les disques du jeu se craftent avec 8 papiers et leur ingrédient.

## Crafts

Chaque disque se crafte avec **7 papiers + l'`item_craft` de son jeu + son `ingredient`**, en recette sans forme. La compilation échoue si deux disques ont exactement la même recette, puisqu'un seul des deux serait craftable.

## Musique

La musique d'un disque est `musique.ogg`, en **mono**. Minecraft ne fait baisser le volume avec la distance que pour les sons mono : une musique en stéréo s'entendrait à plein volume dans tout le monde. La compilation refuse donc les pistes stéréo.

Pour convertir une musique dans un autre format :

1. Place-la dans le dossier du disque sous le nom `source.mp3` (ou `.flac`, `.wav`, `.m4a`, `.opus`…).
2. Lance la conversion :
   ```powershell
   .\tools\convertir-mono.ps1
   ```

Le script crée `musique.ogg` à partir de la source et passe aussi en mono toute piste encore en stéréo. Il ne reconvertit que les sources plus récentes que leur `musique.ogg` : pour changer la musique d'un disque, remplace sa source et relance-le. Il signale aussi les fichiers qui manquent encore au disque.

La conversion demande [ffmpeg](https://ffmpeg.org) :

```powershell
winget install Gyan.FFmpeg
```

Les fichiers `source.*` ne sont jamais inclus dans le mod, et git les ignore.

## Raccourcis IntelliJ

Le dossier `.run/` ajoute ces raccourcis au menu des configurations d'IntelliJ, dans le dossier **Pokemon Discs** :

| Raccourci | Tâche Gradle | Rôle |
|---|---|---|
| Convertir les musiques (mono) | `convertirMusiques` | Convertit en `.ogg` mono les `source.*` des disques et `musiques/sources/` |
| Générer les disques | `:common:generateDiscs` | Régénère les ressources depuis `discs/`, `biomes/` et `musiques/` |
| Compiler le mod | `build` | Construit les jars Fabric et NeoForge |
| Lancer le jeu (NeoForge) | `:neoforge:runClient` | Client de test NeoForge |
| Lancer le jeu (Fabric) | `:fabric:runClient` | Client de test Fabric |
| Vérifier les jars | `verifierJars` | Construit puis vérifie les jars comme la CI |
| Nettoyer | `clean` | Supprime les fichiers de build |

Les jars sont générés dans `fabric/build/libs/` et `neoforge/build/libs/`.

## Structure du projet

```
Pokemon-Music-Discs/
├── discs/                      # Les disques
├── biomes/                     # Les musiques de chaque biome (voir BIOMES.md)
├── musiques/                   # Les pistes des musiques de biome
├── common/                     # Code partagé par les deux loaders
├── fabric/                     # Enregistrement des items via Fabric API
├── neoforge/                   # Enregistrement des items via DeferredRegister
├── gradle/discs.gradle         # Génère les ressources depuis discs/, biomes/ et musiques/
├── gradle/publish.gradle       # Publication Modrinth / CurseForge
├── tools/convertir-mono.ps1    # Conversion des musiques en .ogg mono
├── .run/                       # Raccourcis IntelliJ
└── .github/                    # Workflows de build et de release
```
