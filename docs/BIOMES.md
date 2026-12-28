# Guide des musiques de biome

Le mod joue une musique Pokémon selon le biome où se trouve le joueur. Chaque biome a son fichier dans `biomes/`, et les pistes audio sont dans `musiques/`. Ajouter une musique ne demande aucune ligne de code.

## Organisation

```
biomes/
└── minecraft/                  # Le namespace du biome (minecraft, terralith…)
    ├── plains.json             # Un fichier par biome : la liste de ses musiques
    └── dark_forest.json
musiques/
├── titres.json                 # Facultatif : les titres affichés en jeu
├── route_1.ogg                 # Une piste
└── sources/
    └── route_1.mp3             # Facultatif : la piste d'origine, jamais incluse dans le mod
```

## Les musiques d'un biome

`biomes/minecraft/plains.json` :

```json
{
  "musics": ["route_1", "pallet_town"]
}
```

Les 63 biomes de Minecraft ont déjà leur fichier. Une liste vide (`"musics": []`) laisse la musique de Minecraft.

Un biome peut avoir autant de musiques que tu veux. Une musique est tirée au hasard, puis une autre environ une seconde après la fin du morceau, sans jouer deux fois de suite la même. Une même piste peut servir à plusieurs biomes : elle continue sans coupure quand on passe de l'un à l'autre.

Chaque entrée de la liste est, au choix :

| Entrée | Musique jouée |
|---|---|
| `"route_1"` | `musiques/route_1.ogg` |
| `"eterna_forest"` | S'il n'y a pas de `musiques/eterna_forest.ogg`, celle du disque `eterna_forest`, sans l'inclure deux fois dans le mod |
| `"minecraft:music.overworld.meadow"` | Un son qui existe déjà, de Minecraft ou d'un autre mod |

Pour un biome d'un autre mod, crée `biomes/<namespace>/<biome>.json`, par exemple `biomes/terralith/moonlight_grove.json`. En jeu, F3 affiche l'ID du biome.

## Ajouter une piste

1. Place la musique dans `musiques/sources/`, par exemple `route_1.mp3` (ou `.flac`, `.wav`, `.m4a`, `.opus`…). Son nom ne peut contenir que des minuscules, des chiffres et `_`.
2. Lance la conversion, qui demande [ffmpeg](https://ffmpeg.org) :
   ```powershell
   .\tools\convertir-mono.ps1
   ```
3. Ajoute son nom dans les fichiers des biomes voulus.
4. Compile le mod (`./gradlew build`).

Le script et la compilation signalent les pistes citées dans `biomes/` qui n'existent pas encore. Elles sont ignorées : un biome dont aucune piste n'existe garde la musique de Minecraft.

## Titre affiché

Une notification affiche le titre de la musique quand elle démarre. Il vient, dans l'ordre :

1. de `musiques/titres.json` :
   ```json
   {
     "route_1": { "en_us": "Route 1", "fr_fr": "Route 1" },
     "surf": "Surf"
   }
   ```
   `en_us` est obligatoire et sert aux langues sans traduction. Un titre écrit seul, comme `"Surf"`, vaut pour toutes les langues ;
2. du disque, si la piste porte son nom (« DP - Forêt de Vestigion ») ;
3. du nom du fichier : `mt_coronet` devient « Mt Coronet ».

Un titre trop long pour la notification est coupé avec « … ».

## En jeu

- **Volume** : le curseur « Musiques de biome » est dans Options > Musique et sons. Il ne dépend que du volume principal, pas du curseur « Musique ». À 0, la musique de Minecraft revient. Sa valeur est enregistrée dans `config/pokemon_disc.json`.
- **Notification** : le titre s'affiche en haut à droite quand une musique démarre. Une piste seule qui repasse en boucle n'est annoncée qu'une fois, jusqu'à ce qu'on quitte le biome.
- **Changement de biome** : la musique change après 1 seconde dans un biome qui a d'autres musiques, avec un fondu d'une demi-seconde. Si on revient avant la fin du fondu, le morceau continue.
- **En vol ou à grande vitesse** (plus de 10 blocs par seconde) : le morceau en cours continue, quel que soit le biome survolé. S'il se termine, le suivant est celui du biome où l'on se trouve. Cette seconde démarre quand on ralentit.
- **Téléportation ou changement de dimension** : la musique change tout de suite.
- **Jukebox** : la musique de biome baisse en s'approchant d'un jukebox qui joue, jusqu'à se taire à côté.
- **Musique de Minecraft** : elle est coupée dans les biomes qui ont une musique. Elle garde la priorité pour l'Ender Dragon et les écrans qui ont leur propre musique.
- **Resource packs** : un pack peut remplacer `assets/pokemon_disc/biomes/<namespace>/<biome>.json`. Les pistes du mod s'y écrivent `pokemon_disc:music.<piste>`.
