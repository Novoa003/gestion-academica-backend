# Backend - API REST Gestión Académica

API REST desarrollada con Java 17, Spring Boot 3.5 y PostgreSQL.

## Tecnologías
- Java 17
- Spring Boot 3.5
- Spring Data JPA
- PostgreSQL 15
- Docker

## Variables de entorno
| Variable | Descripción | Valor por defecto |
|---|---|---|
| DB_URI | URL de conexión a la BD | jdbc:postgresql://db:5432/backend_db |
| DB_USER | Usuario de la BD | postgres |
| DB_PASSWORD | Contraseña de la BD | des1 |
| DB_DRIVER | Driver JDBC | org.postgresql.Driver |
| POSTGRES_DB | Nombre de la BD | backend_db |
| APP_PORT | Puerto de la aplicación | 8080 |

## Instrucciones para ejecutar

**1. Clonar el repositorio**
```bash
git clone <url-del-repositorio>
cd backend
```

**2. Compilar el proyecto**
```bash
./mvnw clean package -DskipTests
```

**3. Levantar con Docker**
```bash
docker-compose up --build
```

La API estará disponible en: `http://localhost:8080`

## Restaurar datos de prueba

```bash
docker exec -i prueba_db psql -U postgres backend_db < db/datos_prueba.dump
```

## Endpoints disponibles

### Alumnos
| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api/alumnos | Listar todos |
| POST | /api/alumnos | Crear alumno |
| GET | /api/alumnos/{id} | Obtener por id |
| PUT | /api/alumnos/{id} | Actualizar |
| DELETE | /api/alumnos/{id} | Eliminar |

### Materias
| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api/materias | Listar todas |
| POST | /api/materias | Crear materia |
| GET | /api/materias/{id} | Obtener por id |
| PUT | /api/materias/{id} | Actualizar |
| DELETE | /api/materias/{id} | Eliminar |

### Notas
| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api/notas | Listar todas |
| POST | /api/notas | Registrar nota |
| GET | /api/notas/alumno/{id} | Notas por alumno |
| GET | /api/notas/alumno/{alumnoId}/materia/{materiaId} | Notas por alumno y materia |