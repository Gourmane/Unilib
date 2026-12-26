# UniLib

Mini-projet scolaire Java : gestion d'une bibliothèque universitaire en console.
Le bibliothécaire est le seul utilisateur.

## Démarrage

Installer un JDK (même version pour les trois personnes ; JDK 21 conseillé si vous
n'en avez pas déjà choisi une) et l'extension **Extension Pack for Java** dans VS Code.
Le code du squelette utilise la syntaxe Java 8, sans framework, Maven ou Gradle.

1. Ouvrir **le dossier qui contient ce README** dans VS Code.
2. Ouvrir `src/unilib/Main.java`.
3. Cliquer sur Run Java, ou lancer le programme avec F5 (configuration UniLib).

Le menu principal démarre ; les fonctions métier ne sont pas encore implémentées.

Compilation manuelle sous PowerShell (depuis ce dossier) :

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d bin $files
java -cp bin unilib.Main
```

Sous Linux / Git Bash :

```bash
javac -encoding UTF-8 -d bin $(find src -name '*.java')
java -cp bin unilib.Main
```

## Répartition (16 classes)

| Responsable | Fichiers |
|---|---|
| Équipe (contrat commun ; Hayoub intègre) | `Personne.java` |
| Hayoub | `Adherent.java`, `Etudiant.java`, `Professeur.java`, `GestionAdherents.java`, `Archivage.java` |
| Nahoua | `Livre.java`, `Auteur.java`, `Ecriture.java`, `Editeur.java`, `Domaine.java`, `Caracteristique.java`, `GestionCatalogue.java` |
| Mostafa | `Emprunt.java`, `GestionEmprunts.java`, `Main.java` |

Chaque personne prépare et teste son module, puis transmet les appels à intégrer
dans les menus à Mostafa. Mostafa intègre seul les modifications dans Main.

## Contrats à conserver

- Les 16 classes, noms d'attributs et signatures métier viennent du diagramme UML
  validé. Les constructeurs et les getters/setters usuels sont ajoutés pour la POO.
- `Personne` et `Adherent` sont abstraites ; `Auteur` hérite de `Personne`.
- Tous les modules partagent **le même Archivage** et **le même Scanner**.
  Les 8 ArrayList sont déjà initialisées ; ne créez pas de nouvelles listes globales.
- `saisir(Scanner)`, `afficher()` et `modifier(Scanner)` restent dans les
  entités concernées. Saisir/modifier sur des données temporaires, puis valider
  dans la classe de gestion avant de modifier l'objet enregistré.
- Les méthodes `rechercherAdherent(int id)` et `rechercherLivre(String isbn)`
  doivent renvoyer l'objet existant ou `null` si absent **une fois implémentées**.
- `existeEmpruntEnCours(Livre)` et `existeEmpruntEnCours(Adherent)` sont
  les signatures retenues (comme dans l'UML).
- Les services vérifient les contraintes métier. Ne pas changer les identifiants
  d'objets enregistrés. Modifier les objets existants pour conserver les références.
- Convention proposée : une liste sans résultat est vide, jamais null ;
  une opération invalide doit signaler l'erreur (par exemple IllegalArgumentException).
  Validez cette convention ensemble avant de développer.
- Un TODO lance UnsupportedOperationException volontairement : remplacer
  son corps par votre code. Ne pas confondre compilation et fonctionnalité terminée.

## Règles métier à respecter

- Un livre a un éditeur, un domaine et une caractéristique existants.
- La relation Auteur/Livre passe uniquement par Ecriture, sans liste directe
  d'auteurs dans Livre. Au moins un auteur par livre, couple livre-auteur unique.
- Nom et prénom obligatoires ; email obligatoire pour Adherent, facultatif pour Auteur.
- ISBN, ID, CNE, matricule et codes uniques pour leur type.
- Refuser un prêt si l'adhérent ou le livre est inactif, ou si le livre est indisponible ;
  un seul emprunt non rendu par livre. dateRetour null signifie non rendu.
- Lors d'un retour, renseigner dateRetour et remettre le livre disponible.
- Suppression physique d'un adhérent/livre seulement si aucun emprunt, même
  historique, ne le référence. Pour un livre supprimable, retirer ses écritures
  avec lui ; ne pas supprimer le dernier auteur d'un livre conservé.
- Refuser de supprimer un auteur, éditeur, domaine ou caractéristique encore référencé.
- Durées de prêt, conditions de prolongation et tarif des amendes : à décider
  collectivement. Aucun tarif n'est fourni.
- Archivage : format de sauvegarde/chargement à choisir ensemble ; conserver toutes
  les relations et garantir des identifiants non conflictuels après chargement.
  Placer les données de test locales dans `data/` (ignoré par Git).

## GitHub : procédure simple

Le propriétaire pousse d'abord le squelette sur main et invite les deux collègues
comme collaborateurs avec droit d'écriture (le dépôt public ne suffit pas).
Chaque personne clone ensuite le dépôt et crée sa branche depuis main :

```bash
git clone URL_DU_DEPOT
cd UniLib
git switch -c feature/adherents
# Pour Nahoua : feature/catalogue ; pour Mostafa : feature/emprunts.
```

Après chaque petite fonctionnalité :

```bash
git status
git add CHEMIN_DES_FICHIERS_MODIFIES
git commit -m "feat: ajouter une fonctionnalité"
git push -u origin feature/adherents
```

Créer une Pull Request vers main ; un autre membre relit, compile et teste.
Après fusion, récupérer main et créer une nouvelle branche pour la prochaine tâche.
Avant de changer de branche, committer ses modifications locales.

```bash
git switch main
git pull origin main
git switch feature/adherents
git merge main
```

Ne pas travailler directement sur main, ne pas utiliser push --force.
Prévenir avant de modifier un contrat commun ou le fichier d'un collègue.

## Validation minimale

- [ ] Le projet compile après un clone propre.
- [ ] CRUD des adhérents, livres et référentiels.
- [ ] Association auteur-livre valide, refus des doublons.
- [ ] Emprunt valide, refus d'un deuxième emprunt et d'une suppression incohérente.
- [ ] Retour, historique, retards et prolongations.
- [ ] Sauvegarde, redémarrage et rechargement des données.
- [ ] Tous les membres savent expliquer le code.

Dépôt public : ne pas y publier les données personnelles réelles, clés, mots de
passe, sauvegardes privées ou documents scolaires non destinés à être publics.
