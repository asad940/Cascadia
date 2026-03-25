# 🌲 Cascadia

Jeu de stratégie nature en Java — assemblez des tuiles d'habitat et placez vos animaux pour maximiser votre score.

---

## Prérequis

- Java 25 ou supérieur
- Se placer dans le dossier du projet avant de lancer

---

## Lancement

```bash
cd /chemin/vers/HOSSAIN_AISSAOUI_Cascadia
java -jar cascadia.jar
```

---

## Déroulement du démarrage

### 1. Nombre de joueurs

```
Entrez le nombre de joueurs entre 1 et 4 :
```

| Valeur | Description       |
|--------|-------------------|
| `1`    | Solo              |
| `2`    | 2 joueurs         |
| `3`    | 3 joueurs         |
| `4`    | 4 joueurs         |

---

### 2. Mode de jeu

```
A quel mode du jeu voulez-vous jouer ?
Entrez 1 pour : La version en ligne de commande avec tuiles carrées
Entrez 2 pour : La version graphique avec tuiles carrées ou tuile hexagonale
```

| Valeur | Mode                                      |
|--------|-------------------------------------------|
| `1`    | Terminal — tuiles carrées                 |
| `2`    | Graphique — tuiles carrées ou hexagonales |

---

### 3. Variante

```
A quelle variante du jeu voulez-vous jouer ?
Entrez 1 pour : la variante Famille
Entrez 2 pour : la variante Intermediaire
```

| Valeur | Variante       | Description                                                  |
|--------|----------------|--------------------------------------------------------------|
| `1`    | Famille        | Groupes d'animaux de taille 1+ rapportent des points (2/5/9) |
| `2`    | Intermédiaire  | Groupes d'animaux de taille 2+ rapportent des points (5/8/12)|

---

### 4. Noms des joueurs & premier joueur

Le jeu demande ensuite le nom de chaque joueur, puis qui a vu un animal sauvage le plus récemment — ce joueur commence la partie.

---

## Pendant la partie

Chaque tour, le joueur actif doit :

1. **Choisir une paire** (tuile + animal) parmi les 4 disponibles — entrer `0` à `3`
2. **Placer la tuile** en entrant la ligne puis la colonne
3. **Placer l'animal** (si possible) en entrant `1` pour le garder ou `0` pour le remettre dans le sac

La partie dure **20 tours**.

---

## Scores

À la fin, les points sont calculés ainsi :

- **Environnements** : la chaîne la plus longue de chaque habitat (Montagne, Prairies, Forêt, Marais, Rivière)
  → Le joueur avec la plus longue chaîne gagne **2 pts**, en cas d'égalité **1 pt** chacun
- **Groupes d'animaux** : selon la variante choisie
- **Jetons nature** : 1 pt par jeton conservé