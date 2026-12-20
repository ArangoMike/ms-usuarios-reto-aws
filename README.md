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

## Correr en local

```powershell
docker compose up -d          # PostgreSQL local con esquema, usuario y tabla ya creados
.\gradlew.bat bootRun
```

## Correr contra RDS

Copia `.env.example` como `.env` en la raiz del proyecto, llena el endpoint y la clave, y ejecuta `.\gradlew.bat bootRun`. El archivo `.env` esta en `.gitignore` y nunca se sube al repo.

## Pruebas

```powershell
.\gradlew.bat test           # reporte de cobertura en build/reports/jacoco/test/html
```

La explicación de qué se hizo y la guía para crear RDS desde la consola están en [docs/HU01-HU02.md](docs/HU01-HU02.md).
