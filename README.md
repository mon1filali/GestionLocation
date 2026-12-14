# Transformation XMI vers Java

## 1. Présentation du projet

Ce projet consiste à développer une transformation automatique d'un modèle UML, représenté au format XMI, vers du code source Java à l'aide de XSLT et du processeur Saxon.

L'objectif est de générer automatiquement les différentes classes Java, les énumérations et les éléments structurels du modèle UML, tout en conservant les principales informations du modèle source.

## 2. Technologies utilisées

- **UML** : modélisation du système.
- **XMI** : représentation XML du modèle UML.
- **XSLT** : langage de transformation XML.
- **Saxon HE 13.1** : processeur d'exécution des transformations XSLT.
- **Java** : langage cible du code généré.

## 3. Structure du projet

```text
GestionLocation/
│
├── model/
│   ├── Gestion_Location_Vehicules.xmi.uml
│   └── file.profile.uml
│
├── transformations/
│   └── xmi-to-java.xsl
│
├── generated-code/
│   ├── model/
│   ├── view/
│   ├── controller/
│   ├── enumeration/
│   └── transformation-report.txt
│
├── bin/
├── sources.txt
└── README.md
```

## 4. Exécution de la transformation

La transformation est réalisée à l'aide de Saxon HE 13.1.

Depuis l'invite de commandes Windows, exécuter :

```cmd
java -cp "D:\SaxonHE13-1J\saxon-he-13.1.jar;D:\SaxonHE13-1J\lib\*" net.sf.saxon.Transform -s:"D:\FST_PROJETS\S5\GestionLocation\model\Gestion_Location_Vehicules.xmi.uml" -xsl:"D:\FST_PROJETS\S5\GestionLocation\transformations\xmi-to-java.xsl" -o:"D:\FST_PROJETS\S5\GestionLocation\generated-code\transformation-report.txt"
```

Les fichiers Java générés sont organisés dans les packages suivants :

- `model` : classes métier.
- `view` : classes liées à la présentation.
- `controller` : classes de contrôle.
- `enumeration` : énumérations du modèle.

## 5. Compilation du code généré

Après la transformation, se placer dans le dossier racine du projet :

```cmd
cd /d D:\FST_PROJETS\S5\GestionLocation
```

Créer la liste des fichiers Java :

```cmd
dir /s /b generated-code\*.java > sources.txt
```

Créer le dossier de compilation :

```cmd
mkdir bin
```

Compiler les classes générées :

```cmd
javac -encoding UTF-8 -d bin @sources.txt
```

Si aucune erreur n'est affichée, la compilation est réussie.

## 6. Résultats obtenus

La transformation a permis de générer :

- 18 classes Java.
- 7 énumérations.
- 12 classes dans le package `model`.
- 3 classes dans le package `view`.
- 3 classes dans le package `controller`.

Les contraintes OCL présentes dans le modèle UML sont également récupérées et intégrées sous forme de commentaires dans les classes Java correspondantes.

Les associations entre classes sont traduites en références Java ou en collections selon leurs multiplicités.

La compilation globale du code généré avec `javac` a été effectuée avec succès.

## 7. Limites

Les corps de certaines opérations générées contiennent des commentaires `TODO`. Leur implémentation métier reste à réaliser.

Les contraintes OCL sont conservées dans le code généré sous forme de documentation, mais ne sont pas automatiquement exécutées comme des validations Java.
