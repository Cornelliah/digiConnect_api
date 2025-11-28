# DigiConnect API 

Backend API pour DigiConnect — gestion d’authentification, utilisateurs & services

<p align="center"> <img src="https://img.shields.io/badge/Java-17+-blue" /> <img src="https://img.shields.io/badge/Spring_Boot-green" /> <img src="https://img.shields.io/badge/Status-Active-brightgreen" /> </p>

 # Description

Le projet digiConnect_api est un backend conçu pour fournir une API REST complète, permettant de gérer les utilisateurs, l’authentification, et potentiellement d’autres services associés.

Il vise à centraliser la logique métier côté serveur — accès / gestion des données utilisateurs, sessions / tokens, routes sécurisées — pour des applications front-end ou mobile utilisant DigiConnect.

# Fonctionnalités (exemples)

Endpoints REST pour la gestion des utilisateurs (création, lecture, mise à jour, suppression)

Authentification / sécurisation des routes (login / signup, tokens JWT ou sessions)

Possibilité d’extension : services externes, gestion de données, intégration base de données


# Prérequis

Java 17+

Maven 3.8+

Une base de données (relationnelle ou autre) configurée — selon ton application

Variables d’environnement / configuration selon l’authentification (JWT secret, datasource, etc.)

## 🚀 Installation & démarrage
# 1. Cloner le dépôt
git clone https://github.com/Cornelliah/digiConnect_api.git

cd digiConnect_api

# 2. Installer les dépendances
mvn clean install

# 3. Configurer l’application
 – Configurer l’accès à la base de données (url, user, mot de passe)
 
 – Configurer le secret JWT / paramètres d’authentification

# 4. Lancer l’API
mvn spring-boot:run


