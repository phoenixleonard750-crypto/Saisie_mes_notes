# Carnet de notes

Application Android qui permet de saisir ses cours, leurs crédits et leur note sur 20, puis de voir la moyenne pondérée et la mention correspondante.

## Membres du groupe

- MUTOMBO KALAMBAYI Leonard 
- LOKALEMA LOMENGO Uriel
- MANGAYA NLANDU Emdy

## Sujet

Sujet 1 : Carnet de notes. Règle testée : la moyenne pondérée et la mention.

## Langage et architecture

le projet est réalisé en Android natif, avec Java et XML. L'architecture est MVVM, avec les dossiers suivants dans app/src/main/java/com/example/saisie_mes_notes/ :

- models/ : Course, Mention, GradeCalculator, CourseValidator (règles et données, sans Android)
- data/ : CourseDatabaseHelper (base SQLite, conservation des données)
- viewmodels/ : CourseViewModel (lien entre la base et les écrans)
- views/ : MainActivity, AddCourseActivity, CourseAdapter, Formatage (écrans)

## Fonctionnalités

- Ajouter un cours (nom, crédits, note sur 20), avec validation des saisies
- Voir la liste des cours, la moyenne pondérée et la mention
- Supprimer un cours par appui long, après confirmation
- Les données restent enregistrées après la fermeture de l'application

## Captures d'écran

Les captures sont dans le dossier captures/ :

- ecran_liste.jpeg : liste des cours et moyenne
  ![Liste des cours](captures/ecran_liste.jpeg)
- ecran_ajout.jpeg : formulaire d'ajout avec validation
  ![Formulaire d'ajout](captures/ecran_ajout.jpeg)
- ecran_suppression.jpeg : confirmation de suppression
  ![Confirmation de suppression](captures/ecran_suppression.jpeg)

## Tests

Les règles de calcul et de validation sont couvertes par 6 tests unitaires (classe GradeCalculatorTest). Pour les lancer, dans le terminal à la racine du projet :

./gradlew testDebugUnitTest

Ou dans Android Studio : clic droit sur GradeCalculatorTest, puis Run.

## Lancer le projet

1. Cloner le dépôt : git clone https://github.com/phoenixleonard750-crypto/Saisie_mes_notes.git
2. Ouvrir le dossier dans Android Studio et attendre la fin de la synchronisation Gradle.
3. Lancer l'application sur un émulateur ou un téléphone avec le bouton Run.

## Télécharger l'APK

L'APK signé de la version 1.0 est disponible dans la page Releases du dépôt. Sur le téléphone, il faut autoriser l'installation depuis cette source avant d'ouvrir le fichier.
