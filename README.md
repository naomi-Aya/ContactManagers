# ContactsManager en Java

Ce projet est une application simple de gestion de contacts développée en Java.

L’utilisateur peut :
- Ajouter des contacts
- Rechercher un contact par son nom
- Afficher son numéro de téléphone

---

## Fonctionnalités

- Création de contacts
- Stockage des contacts dans un tableau
- Recherche d’un contact par nom
- Affichage des informations du contact trouvé

---

## Technologies utilisées

- Java
- IntelliJ IDEA (ou autre IDE Java)

---

## Structure du projet

```text
ContactManagers/
│
├── src/
│   ├── Contact.java
│   ├── ContactManagers.java
│   └── Main.java
│
└── README.md
```

---

## Description des classes

### `Contact.java`

Cette classe représente un contact avec :
- un nom (`name`)
- un numéro de téléphone (`phoneNumber`)

---

### `ContactManagers.java`

Cette classe permet :
- d’ajouter des contacts
- de rechercher un contact par son nom

Méthodes principales :
- `addContact(Contact contact)`
- `searchContact(String searchName)`

---

### `Main.java`

Classe principale contenant :
- la création des contacts
- l’ajout des contacts
- la recherche d’un contact
- l’affichage du numéro de téléphone

---

## Exécution du programme

### 1. Compiler les fichiers

```bash
javac *.java
```

### 2. Exécuter le programme

```bash
java Main
```

---

##  Exemple d’exécution

```text
Numéro de téléphone de Carine : 0703030303
```

---

## Concepts Java utilisés

- Classes et objets
- Constructeurs
- Tableaux
- Boucles
- Méthodes
- Variables d’instance
- Conditions (`if`)

---

##  Auteur

Projet réalisé dans le cadre d’un exercice d’apprentissage Java.