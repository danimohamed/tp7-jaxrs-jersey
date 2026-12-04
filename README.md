# TP 7 — JAX-RS / Jersey

Microservice `ms-banque-jaxrs` : **Spring Boot 3.2 + Jersey (JAX-RS 3)** avec entité `Compte`
(`JpaRepository`, base **H2** en mémoire) exposant une API REST répondant en **JSON et XML**.

## Application Startup

![Application Startup](screenshots/01-execution.png)

## API JAX-RS — JSON et XML

![JSON / XML](screenshots/02-json-xml.png)

## Endpoints (`/banque`)

| Méthode | Endpoint | Réponse |
|---|---|---|
| GET | `/banque/comptes` | JSON ou XML (selon `Accept`) |
| GET | `/banque/comptes/{id}` | compte |
| POST | `/banque/comptes` | `201` compte créé |
| PUT | `/banque/comptes/{id}` | compte mis à jour |
| DELETE | `/banque/comptes/{id}` | `204` / `404` |
| GET | `/banque/comptes/type/{type}` | comptes par type |

## Exécution

```bash
mvn clean package
java -jar target/ms-banque-jaxrs.jar     # http://localhost:8082
```

- JSON : `curl http://localhost:8082/banque/comptes`
- XML : `curl -H "Accept: application/xml" http://localhost:8082/banque/comptes`
- Console H2 : `http://localhost:8082/h2-console` (`jdbc:h2:mem:banque`, user `sa`)

## Stack

| Composant | Version |
|---|---|
| Spring Boot | 3.2.5 |
| Jersey (JAX-RS) | 3.1.6 |
| JAXB | 4.0 |
| H2 | in-memory |
| Lombok | — |
