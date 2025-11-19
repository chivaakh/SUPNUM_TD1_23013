# SUPNUM_TD1_23013 - Server Monitoring System

Projet de gestion et monitoring de serveurs développé dans le cadre du TD1 d'Architecture SOA & Web Services.

##  Description

Système de gestion et de monitoring de serveurs permettant de :
- Créer un serveur
- Lister tous les serveurs
- Renommer un serveur
- Récupérer le statut d'un serveur
- Démarrer/Arrêter un serveur
- Supprimer un serveur (uniquement si arrêté)

##  Branches

Ce projet contient deux implémentations :

### Branche REST
Implémentation avec API REST (Spring Boot + Spring Web)
- **Endpoints** : `/api/servers`
- **Documentation** : Swagger UI disponible sur `http://localhost:8080/swagger-ui.html`
- **Technologies** : Spring Boot, Spring Data JPA, MySQL, Swagger/OpenAPI

### Branche SOAP
Implémentation avec Web Service SOAP (Spring Boot + Spring WS)
- **WSDL** : `http://localhost:8080/ws/servers.wsdl`
- **Endpoint** : `/ws`
- **Technologies** : Spring Boot, Spring Web Services, JAXB, MySQL

##  Installation et Exécution

### Prérequis
- Java 17
- MySQL
- Maven

### Configuration MySQL
1. Créer la base de données :
```sql
CREATE DATABASE server_monitoring;
```

2. Configurer `application.properties` :
```properties
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

### Exécution

**Pour REST :**
```bash
git checkout REST
mvnw spring-boot:run
```
Accéder à Swagger : http://localhost:8080/swagger-ui.html

**Pour SOAP :**
```bash
git checkout SOAP
mvnw spring-boot:run
```
Accéder au WSDL : http://localhost:8080/ws/servers.wsdl

##  Structure du Projet
```
src/main/java/com/example/server_monitoring/
├── model/              # Entités JPA
├── repository/         # Interfaces JPA Repository
├── service/           # Logique métier
├── controller/        # REST Controllers (branche REST uniquement)
├── endpoint/          # SOAP Endpoints (branche SOAP uniquement)
└── config/            # Configuration (branche SOAP uniquement)
```

##  Technologies Utilisées

- **Framework** : Spring Boot 3.2.0
- **Base de données** : MySQL
- **ORM** : Spring Data JPA / Hibernate
- **REST** : Spring Web + Swagger/OpenAPI
- **SOAP** : Spring Web Services + JAXB
- **Build** : Maven

## Auteur

**Matricule** : 23013
**Établissement** : SUPNUM

## Notes

- La base de données est partagée entre les deux branches
- Les tests peuvent être ignorés avec `-DskipTests`
- Le serveur tourne sur le port 8080 par défaut