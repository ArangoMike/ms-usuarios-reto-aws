# ms-usuarios-reto-aws

Microservicio de personas para el reto AWS de Pragma. Parte del arquetipo hexagonal de Pragma (Spring Boot) y expone dos endpoints:

| Método | Ruta | Qué hace |
|---|---|---|
| POST | `/api/v1/personas` | Guarda una persona (`numeroIdentificacion`, `nombre`, `email`) |
| GET | `/api/v1/personas/{numeroIdentificacion}` | Consulta una persona |

Swagger: `http://localhost:8080/swagger-ui/index.html` · Salud: `http://localhost:8080/actuator/health`

## Requisitos

- Java 17 o superior (el proyecto compila a Java 17)
- Docker Desktop (opcional, para la base local)
- AWS CLI v2 (para crear RDS)

## Correr en local

```powershell
docker compose up -d          # PostgreSQL local con esquema, usuario y tabla ya creados
.\gradlew.bat bootRun
```

## Correr contra RDS

```powershell
$env:DB_URL="jdbc:postgresql://<endpoint-rds>:5432/personas_db"
$env:DB_USERNAME="ms_personas"
$env:DB_PASSWORD="<clave-de-ms_personas>"
.\gradlew.bat bootRun
```

## Pruebas

```powershell
.\gradlew.bat test           # reporte de cobertura en build/reports/jacoco/test/html
```

La explicación de qué se hizo y cómo crear RDS está en [docs/HU01-HU02.md](docs/HU01-HU02.md).
