# Java POO & Swing

Projet Java réalisé dans le cadre du cours **Programmation orientée objet II** (CCNB, 2e année).
Il regroupe des classes métier, des interfaces graphiques Swing, du dessin 2D, de la sérialisation et des threads.

## Technologies

- Java 21
- Swing / AWT (interfaces graphiques, dessin, événements souris)
- Collections (`ArrayList`, `LinkedList`, `Comparator`)
- Sérialisation d'objets (`ObjectOutputStream` / `ObjectInputStream`)
- Threads

## Contenu

| Package | Description |
|---|---|
| `fraction` | Classe `Fraction` (addition, valeur décimale, `equals`/`hashCode`) et programme de test |
| `personne` | Héritage : `Personne` → `Employe`, validation des attributs |
| `rectangle` | `Rectangle` et `RectangleCouleur` (héritage) |
| `classObjet` | Classe `Livre` |
| `array` | Manipulation de tableaux et d'`ArrayList` de fractions |
| `gui` | Fenêtres Swing : calculatrice (`CalculWindow`), choix de police (`FontWindow`), choix de couleur RGB (`CouleurWindow`), exemples de layouts |
| `draw` | Dessin 2D : points aléatoires (`AfficherPoints`), rectangles cliquables (`RectangleCliqueV3`) |
| `serialisation` | Sauvegarde/lecture d'objets dans un fichier, fenêtre de couleur qui mémorise son état |
| `thread` | Simulation de téléchargements en parallèle avec `Thread` |
| `triage` | Tri de chaînes avec des `Comparator` personnalisés |
| `utils` | Validation et découpage d'une adresse courriel |

## Lancer le projet

1. Dans Eclipse : **File → Import → Existing Projects into Workspace**, puis choisir ce dossier.
2. Ouvrir une classe qui contient un `main` (par exemple `gui.FontWindow` ou `fraction.TestFraction`).
3. **Run As → Java Application**.

## Auteure

Claira Cyntiche Nguemete
