# TP12 - API REST securisee avec JWT

Projet Spring Boot qui montre une API REST securisee avec Spring Security, JWT et utilisateurs stockes en base MySQL via Spring Data JPA.

## Technologies

- Java 17
- Spring Boot 3.2.3
- Spring Web
- Spring Security
- Spring Data JPA
- MySQL
- JJWT
- Lombok
- Maven

## Configuration MySQL

Creer une base MySQL:

```sql
CREATE DATABASE security_jwt;
```

Verifier `src/main/resources/application.properties` selon votre environnement local:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/security_jwt?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
jwt.secret=change-me-change-me-change-me-change-me
jwt.expiration=3600000
```

## Lancer le projet

```bash
mvn clean spring-boot:run
```

L'API demarre sur:

```text
http://localhost:8080
```

## Authentification JWT

Envoyer les identifiants sur `/api/auth/login`:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"admin\",\"password\":\"1234\"}"
```

La reponse contient un token JWT. Utiliser ensuite:

```text
Authorization: Bearer <token>
```

## Endpoints

| Methode | URL | Acces |
| --- | --- | --- |
| POST | `/api/auth/login` | Public |
| GET | `/api/user/profile` | USER ou ADMIN |
| GET | `/api/admin/dashboard` | ADMIN |

## Verification

Compilation et packaging:

```bash
mvn clean package -DskipTests
```

Le test `SpringBootTest` necessite une base MySQL disponible ou une configuration de test dediee.
