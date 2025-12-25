\# SUPNUM\_TD1\_23013 - Server Monitoring System

Projet de gestion et monitoring de serveurs développé dans le cadre du TD1 d'Architecture SOA \& Web Services.



\##  Description

Système de gestion et de monitoring de serveurs permettant de :

\- Créer un serveur

\- Lister tous les serveurs

\- Renommer un serveur

\- Récupérer le statut d'un serveur

\- Démarrer/Arrêter un serveur

\- Supprimer un serveur (uniquement si arrêté)



\## Branches

Ce projet contient trois implémentations :



\### Branche REST

Implémentation avec API REST (Spring Boot + Spring Web)

\- \*\*Endpoints\*\* : `/api/servers`

\- \*\*Documentation\*\* : Swagger UI disponible sur `http://localhost:8080/swagger-ui.html`

\- \*\*Technologies\*\* : Spring Boot, Spring Data JPA, MySQL, Swagger/OpenAPI



\### Branche SOAP

Implémentation avec Web Service SOAP (Spring Boot + Spring WS)

\- \*\*WSDL\*\* : `http://localhost:8080/ws/servers.wsdl`

\- \*\*Endpoint\*\* : `/ws`

\- \*\*Technologies\*\* : Spring Boot, Spring Web Services, JAXB, MySQL



\### Branche SOA\_TO\_REST (Architecture complète)

Architecture SOA complète avec 3 services :

\- \*\*SOAP Service\*\* (Port 8080) : Service SOAP de gestion des serveurs

\- \*\*Middle Service\*\* (Port 8081) : Service REST qui consomme le SOAP service

\- \*\*Consumer Service\*\* (Port 8082) : Application web avec interface utilisateur



\##  Architecture SOA\_TO\_REST

```

┌──────────────────────┐

│  Consumer Service    │  Port 8082 (Interface Web)

│  (Web UI)            │

└──────────┬───────────┘

&nbsp;          │ HTTP/REST

&nbsp;          ↓

┌──────────────────────┐

│  Middle Service      │  Port 8081 (REST API)

│  (REST → SOAP)       │

└──────────┬───────────┘

&nbsp;          │ SOAP/XML

&nbsp;          ↓

┌──────────────────────┐

│  SOAP Service        │  Port 8080 (SOAP)

│  (Business Logic)    │

└──────────┬───────────┘

&nbsp;          │

&nbsp;          ↓

&nbsp;   \[MySQL Database]

```



\## Installation et Exécution



\### Prérequis

\- Java 17

\- MySQL

\- Maven



\### Configuration MySQL

1\. Créer la base de données :

```sql

CREATE DATABASE server\_monitoring;

```



2\. Configurer `soap-service/src/main/resources/application.properties` :

```properties

spring.datasource.username=root

spring.datasource.password=VOTRE\_MOT\_DE\_PASSE

```



\### Exécution de l'architecture SOA\_TO\_REST



\*\*Étape 1 : Démarrer le SOAP Service\*\*

```bash

cd soap-service

mvn spring-boot:run

```

\- WSDL disponible sur : http://localhost:8080/ws/servers.wsdl



\*\*Étape 2 : Démarrer le Middle Service\*\*

```bash

cd middle-service

mvn spring-boot:run

```

\- API REST disponible sur : http://localhost:8081/api/servers

\- Swagger UI : http://localhost:8081/swagger-ui.html



\*\*Étape 3 : Démarrer le Consumer Service\*\*

```bash

cd consumer-service

mvn spring-boot:run

```

\- Interface Web : http://localhost:8082



\##  Structure du Projet (SOA\_TO\_REST)

```

server-monitoring/

├── soap-service/           # Service SOAP (Port 8080)

│   ├── src/main/java/

│   │   └── com/example/server\_monitoring/

│   │       ├── model/      # Entités JPA

│   │       ├── repository/ # JPA Repository

│   │       ├── service/    # Logique métier

│   │       ├── endpoint/   # SOAP Endpoints

│   │       └── config/     # Configuration SOAP

│   └── pom.xml

│

├── middle-service/         # Service REST (Port 8081)

│   ├── src/main/java/

│   │   └── com/example/middleservice/

│   │       ├── controller/ # REST Controllers

│   │       ├── client/     # Client SOAP

│   │       ├── dto/        # Data Transfer Objects

│   │       └── config/     # Configuration

│   └── pom.xml

│

└── consumer-service/       # Application Web (Port 8082)

&nbsp;   ├── src/main/java/

&nbsp;   │   └── com/example/consumerservice/

&nbsp;   │       ├── controller/ # Controllers Web

&nbsp;   │       ├── client/     # Client REST

&nbsp;   │       └── dto/        # Data Transfer Objects

&nbsp;   ├── src/main/resources/templates/

&nbsp;   │   ├── index.html      # Dashboard

&nbsp;   │   └── create.html     # Formulaire création

&nbsp;   └── pom.xml

```



\## 🔌 Contrats de Communication



\### Middle Service REST API (Port 8081)



| Endpoint | Méthode | Description |

|----------|---------|-------------|

| `/api/servers` | POST | Créer un serveur |

| `/api/servers` | GET | Lister tous les serveurs |

| `/api/servers/{id}` | GET | Obtenir un serveur par ID |

| `/api/servers/{id}/status` | GET | Obtenir le statut |

| `/api/servers/{id}/rename?newName=X` | PUT | Renommer un serveur |

| `/api/servers/{id}/start` | PUT | Démarrer un serveur |

| `/api/servers/{id}/stop` | PUT | Arrêter un serveur |

| `/api/servers/{id}` | DELETE | Supprimer un serveur |



\*\*Format JSON :\*\*

```json

{

&nbsp; "id": 1,

&nbsp; "name": "Server-01",

&nbsp; "ipAddress": "192.168.1.100",

&nbsp; "status": true

}

```



\### Consumer Service Routes (Port 8082)



| Route | Méthode | Description |

|-------|---------|-------------|

| `/` | GET | Dashboard (Liste des serveurs) |

| `/create` | GET | Formulaire de création |

| `/create` | POST | Créer un serveur |

| `/start/{id}` | GET | Démarrer un serveur |

| `/stop/{id}` | GET | Arrêter un serveur |

| `/delete/{id}` | GET | Supprimer un serveur |



\## 🛠️ Technologies Utilisées



\### SOAP Service

\- Spring Boot 3.2.0

\- Spring Web Services

\- Spring Data JPA

\- MySQL

\- JAXB



\### Middle Service

\- Spring Boot 3.2.0

\- Spring Web

\- Spring WS Client (SOAP)

\- Swagger/OpenAPI



\### Consumer Service

\- Spring Boot 3.2.0

\- Spring Web

\- Thymeleaf

\- RestTemplate



\##  Auteur

\*\*Matricule\*\* : 23013  

\*\*Établissement\*\* : SUPNUM



\##  Notes

\- Les 3 services doivent être démarrés dans l'ordre indiqué

\- La base de données est utilisée uniquement par le SOAP Service

\- Le Middle Service expose une API REST documentée avec Swagger

\- Le Consumer Service offre une interface web intuitive

