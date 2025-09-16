#  Puzzle Coulissant (Taquin)

Un projet Java implémentant le **jeu de taquin** (puzzle coulissant), un grand classique des jeux de réflexion.  
Ce projet met en avant l’architecture **MVC** (Modèle – Vue – Contrôleur), garantissant une séparation claire entre la logique du jeu, l’affichage et les interactions utilisateur.

L’objectif est de reconstituer un puzzle en déplaçant les cases numérotées dans une grille, jusqu’à atteindre l’état final ordonné.

---

## Fonctionnalités

- **Mélange intelligent** : le plateau est mélangé par des déplacements valides, garantissant une configuration toujours résolvable.  
- **Interface graphique interactive (Swing)** :  
  - Clic sur une case pour la déplacer si elle est adjacente à la case vide.  
  - Contrôle via le clavier (Z/Q/S/D ou flèches) pour déplacer les cases.  
  - Affichage d’un compteur de coups en temps réel.  
  - Surlignage des cases déplaçables au survol de la souris (extension).  
- **Mode console** : Jouable directement dans le terminal avec un affichage textuel du plateau et des déplacements via le clavier.  
- **Extension image (optionnelle)** : Découpage d’une image en n × m morceaux pour recréer un véritable puzzle visuel.

---

## Principe du jeu

Le puzzle est composé d’une **grille de n × m** cases contenant :  
- Les chiffres de `1` à `8`.  
- Une **case vide**.  

Le joueur peut déplacer une case voisine dans la case vide (haut, bas, gauche ou droite).  
La partie est gagnée lorsque la grille atteint la configuration finale ordonnée, par exemple pour une grille 3 × 3 :


#### 1   2   3
#### 4   5   6
#### 7   8   *


---

## Lancer le projet

### 1️⃣ Avec le script fourni
Depuis la racine du projet :
```
chmod +x script.sh
./script.sh
```

Le script compile le projet et lance la version graphique.

### 2️⃣ En ligne de commande
Compilation :

javac -d build src/packProjet/*.java src/packProjet/Controlleur/*.java src/packProjet/Modele/*.java src/packProjet/Vue/*.java
```

Exécution (interface graphique) :

java -cp build packProjet.DemoInterface



---

## Structure du projet
####  .
##### ├── dist/
##### │   └── x.jar 
##### ├── script.sh  (Script de compilation et d’exécution du projet)
##### └── src/
##### &nbsp;&nbsp;&nbsp;&nbsp;└── packProjet/
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;├── DemoInterface.java  (Point d’entrée du jeu)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;├── Controlleur/
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;│   ├── ControleurTaquin.java  (Gère les interactions utilisateur)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;│   └── Ecouteur.java  (Écoute les événements clavier/souris)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;├── Modele/
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;│   ├── Case.java  (Représentation d’une case du puzzle)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;│   └── ModeleTaquin.java  (Logique du jeu : déplacements, mélange, vérification de victoire)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;└── Vue/
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;├── CliqueClavier.java  (Contrôle des déplacements via le clavier)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;├── CliqueSouris.java  (Gestion des clics de souris)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;├── FrameJeu.java  (Plateau graphique principal)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;├── FenetreJeu.java  (Fenêtre principale Swing)
##### &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;└── VueTerminal.java  (Vue console du jeu)

---

## Points Techniques

- **Architecture MVC** : séparation stricte entre le modèle (logique), la vue (affichage) et le contrôleur (interactions), garantissant une maintenance et une évolutivité faciles.  
- **Événements clavier/souris** : gestion en temps réel des déplacements (clic souris ou touches directionnelles), avec validation des mouvements autorisés.  
- **Algorithme de mélange sûr** : génération de configurations toujours solvables en effectuant des déplacements légaux à partir de l’état final.  
- **Flexibilité** : possibilité d’ajuster dynamiquement la taille de la grille (3x3, 4x4, etc.) ou de remplacer les chiffres par des morceaux d’image pour une version visuelle du taquin.  
- **Compteur de coups** : suivi en direct du nombre de déplacements effectués par le joueur.  
- **Interface réactive** : utilisation efficace de Swing pour un affichage fluide même sur des grilles de grande taille.  
- **Vue console** : version terminal permettant de jouer en ligne de commande avec une interaction clavier (System.in / System.out).  
- **Séparation du modèle** : le modèle peut être testé indépendamment de la vue, facilitant les tests unitaires et l’intégration de nouvelles interfaces.  


---

## Auteur
**Khaled DJELLALI**  
