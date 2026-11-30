# Catastrophes (Fabric 1.21 — mod serveur, client vanilla suffisant)

Commande (OP niveau 2) : `/catastrophe <type> [niveau 1-5] [x y z]`
Types : meteorite, tsunami, ouragan, bombe, seisme, centrale
Sans coordonnées : le bloc que tu regardes (300 blocs max). `/catastrophe stop` arrête tout.
`/catastrophe destruction false` : effets + dégâts aux entités, mais aucun bloc détruit.

| Niveau | Météorite (cratère) | Bombe (cratère) | Tsunami (hauteur) | Ouragan (rayon) | Séisme (rayon) | Centrale (zone radiation) |
|---|---|---|---|---|---|---|
| 1 | 5 | 20 | 10 | 37 | 43 | 34 |
| 3 | 14 | 46 | 18 | 61 | 79 | 62 |
| 5 | 30 | 90 | 26 | 85 | 115 | 90 |

Build : `./gradlew build` (JDK 21) → `build/libs/catastrophes-1.0.0.jar`
Mettre le jar + Fabric API dans `mods/`. Les effets sont 100 % particules serveur : aucun mod client requis.
Réglages : constantes en haut de chaque classe (rayons, durées, vitesses).
Attention : les niveaux 4-5 (surtout bombe) sont très lourds. Teste dans un monde de sauvegarde.
