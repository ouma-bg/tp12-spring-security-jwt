# Spring Security: JWT REST API

Academic lab: JWT authorization for a Spring Boot REST API with JPA users and roles.

## What this project demonstrates

AuthController issues tokens at /api/auth/login. JwtAuthorizationFilter checks bearer tokens, and TestController exposes role-protected endpoints. Configure MySQL security_jwt and a private JWT signing secret.

## Technology

- Java 17 and Maven
- `spring-boot-starter-web`
- `spring-boot-starter-security`
- `spring-boot-starter-data-jpa`
- `mysql-connector-j`
- `lombok`
- `jjwt-api`
- `jjwt-impl`
- `jjwt-jackson`
- `spring-boot-starter-test`
- `spring-security-test`

## Repository layout

| Path | Purpose |
| --- | --- |
| [tp12-spring-security-jwt-main/pom.xml](tp12-spring-security-jwt-main/pom.xml) | Build and dependency definitions |
| [tp12-spring-security-jwt-main/src/main/java/](tp12-spring-security-jwt-main/src/main/java/) | Application source |
| [tp12-spring-security-jwt-main/src/main/resources/application.properties](tp12-spring-security-jwt-main/src/main/resources/application.properties) | Runtime configuration |

## Local setup

Install a compatible JDK and Maven. Start any database or identity provider described above, then configure the connection locally. Spring Boot datasource values can be overridden with SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and SPRING_DATASOURCE_PASSWORD.

Commands below start at the repository root:

```bash
cd tp12-spring-security-jwt-main
mvn clean package -DskipTests
mvn spring-boot:run
```

## Verification

Run `mvn test` from `tp12-spring-security-jwt-main`. This invokes the existing Maven test lifecycle; it does not imply that an automated test suite exists. Database-backed integration tests require their configured services. For Spring Boot modules, open http://localhost:8080 after startup and exercise the routes described above.

## Configuration and security

This is an academic learning project. Demonstration accounts, permissive local settings and sample secrets are unsuitable for public deployment. Keep credentials in environment variables or untracked local configuration, and review the dependency versions before deployment. Existing generated files remain tracked until a separate cleanup is approved.

## Module documentation

The [original module guide](tp12-spring-security-jwt-main/README.md) contains additional endpoints and configuration examples. Run its commands from the module directory shown above.
