# Shadow of the Kingdom

un jeu de combat au tour par tour fait en java avec javafx

## c'est quoi

c'est un jeu de combat au tour par tour inspiré de Darkest Dungeon et The King is Watching. tu geres une equipe d'allies que tu recrutes dans un village, tu les fais monter de niveau et tu pars en combat contre des vagues d'ennemis.

comme dans darkest dungeon t'as une equipe de 4 persos max avec differentes classes (mage, warrior, paladin, healer) et chacun a ses propres skills. le positionnement compte aussi, tu peux swap tes allies pour optimiser ta strat.

le village sert de hub central un peu comme dans the king is watching, c'est la que tu recrutes, que tu geres ton equipe et que tu te prepares pour les combats. si tes persos meurent en combat ils sont perdus definitivement.

le but du jeu c'est d'ameliorer ton village jusqu'au niveau 5 pour gagner la partie.

## comment ca marche

### lancer le jeu

avec maven :
```bash
    mvn clean javafx:run
```

ou si t'as un jar :
```bash
    java -jar ShadowOfTheKingdom.jar
```

### jouer

**au village :**
- recrute des allies avec differentes classes
- gere ton equipe avant de partir en combat
- chaque perso a ses propres stats et skills

**en combat :**
- c'est au tour par tour, l'ordre depend du niveau des persos
- utilise les skills de tes allies (attaque, soin, bouclier, etc)
- gere ta mana, chaque skill coute de la mana
- swap tes allies de position pour adapter ta strategie
- si un ally meurt il est perdu pour de bon

## structure du projet

```
ShadowOfTheKingdom/
├── src/
│   ├── main/
│   │   ├── java/com/exemple/
│   │   │   ├── Main.java              # point d'entree du jeu
│   │   │   ├── Game.java              # boucle de jeu principale
│   │   │   ├── character/             # tout ce qui concerne les persos
│   │   │   │   ├── allies/            # les classes d'allies (mage, warrior, etc)
│   │   │   │   ├── enemies/           # les differents types d'ennemis
│   │   │   │   ├── skills/            # les competences utilisables
│   │   │   │   ├── Character.java     # classe de base pour tous les persos
│   │   │   │   ├── Ally.java          # classe pour les allies
│   │   │   │   ├── Ennemies.java      # classe pour les ennemis
│   │   │   │   └── Skills.java        # classe de base des skills
│   │   │   ├── GameMode/              # modes de jeu
│   │   │   │   ├── UiFight/           # interface de combat
│   │   │   │   ├── fightTime.java     # logique de combat
│   │   │   │   ├── Village.java       # gestion du village
│   │   │   │   ├── VictoryScene.java  # ecran de victoire
│   │   │   │   └── DefeatScene.java   # ecran de defaite
│   │   │   ├── menu/                  # menus du jeu
│   │   │   │   ├── MainMenu.java      # menu principal
│   │   │   │   ├── PauseMenu.java     # menu pause
│   │   │   │   └── TeamManagementMenu.java
│   │   │   ├── grid/                  # systeme de grille (si t'as une map)
│   │   │   └── tile/                  # tuiles et batiments
│   │   │       ├── permanent/         # batiments permanents
│   │   │       └── production/        # batiments de production
│   │   └── resources/
│   │       └── assets/                # tous les assets
│   │           ├── ressources/        # sprites des persos
│   │           ├── sound/             # musiques et sons
│   │           ├── tiles/             # tuiles de la map
│   │           └── *.png/*.jpg        # images d'interface
│   └── test/                          # tests unitaires
├── target/                            # fichiers compiles (genere par maven)
└── pom.xml                            # config maven
```

## dependances

- java 11+
- javafx
- maven

## notes

Projet conçu pour Epitech par Ethan Ledouble, Alexis Baron et Maxence Guilbot dans le cadre du projet T-JAV-501_msc2028 de l'année 2025.

