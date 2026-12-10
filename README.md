# Gestion de Faculté : microservices, Kafka et JWT

Mini projet du module **Architecture orientée services et APIs**, Master DevOps et Cloud Computing (S3), 2026/2027.
Auteur : **Keltouma ACHGUER**

## Services

| Service | Port | Rôle |
|---|---|---|
| `auth-service` | 9000 | Login, JWT (RS256), JWKS |
| `filiere-service` | 8081 | CRUD des filières, publication Kafka |
| `etudiant-service` | 8082 | CRUD des étudiants, copie locale des filières via Kafka |

Filière publie un événement sur le topic `faculte.filieres.v1` ; Étudiant le consomme et met à jour `filieres_snapshot`. Chaque API valide le JWT avec la clé publique d'Auth (JWKS).

## Prérequis

JDK 21, Maven, MySQL, Apache Kafka 3.9.1 (KRaft).

## Installation

1. **MySQL** : créer `filiere_db` et `etudiant_db`, ainsi que l'utilisateur `faculte` (mot de passe `faculte123`) avec tous les droits sur les deux bases.
2. **Kafka** : démarrer le broker (`localhost:9092`) et créer le topic :
   ```bat
   bin\windows\kafka-topics.bat --bootstrap-server localhost:9092 --create --topic faculte.filieres.v1 --partitions 1 --replication-factor 1
   ```
3. **Clés RSA** : exécuter `RsaKeyGenerator` (crée `keys/`, non versionné). Le répertoire de travail d'`AuthApplication` doit contenir `keys/`.

## Lancement

Dans l'ordre : MySQL, Kafka, `auth-service`, `filiere-service`, `etudiant-service`.

```bash
mvn spring-boot:run
```

(à lancer dans chaque dossier de service, ou depuis IntelliJ)

## Utilisation

Comptes de test : `admin` / `admin123` (ADMIN, USER) et `user` / `user123` (USER).

```bash
curl -X POST http://localhost:9000/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

Utiliser l'`accessToken` reçu dans l'en-tête `Authorization: Bearer <token>`.

Swagger : <http://localhost:8081/swagger-ui/index.html> et <http://localhost:8082/swagger-ui/index.html> (coller le token **sans** le mot `Bearer`).
