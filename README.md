# Credit Evaluation Test

Prueba técnica con 3 componentes:

- `frontend-credit`: React + Vite.
- `ms-risk-mock`: Quarkus, servicio B de riesgos mock.
- `ms-credit-orchestrator`: Quarkus, servicio A orquestador con PostgreSQL y Panache.

## Arquitectura

```text
Frontend React
   -> Microservicio A /v1/credit-evaluations
      -> Microservicio B /v1/risks/{cedula}/score
      -> Microservicio B /v1/risks/{cedula}/debts
      -> PostgreSQL
```

## Regla de negocio

```text
score > 70 AND deudaMensualTotal + cuotaMensual < salario * 0.40
```

La cuota mensual se calcula así:

```text
cuotaMensual = monto / (plazoAnios * 12)
```

## REST vs gRPC

Se implementa REST entre los microservicios por simplicidad, rapidez de implementación, facilidad de pruebas y claridad para el alcance de la prueba. Como mejora, A -> B podría migrarse a gRPC cuando exista alta carga, baja latencia requerida o necesidad de contratos fuertemente tipados entre servicios internos.

## Ejecutar con Docker Compose

```bash
docker compose up --build
```

Servicios:

- Frontend: http://localhost:5173
- Orquestador: http://localhost:8080
- Riesgos Mock: http://localhost:8081
- PostgreSQL: localhost:5432

## Ejecutar sin Docker

Primero levantar PostgreSQL:

```bash
docker compose up -d postgres
```

Luego:

```bash
cd ms-risk-mock
mvn quarkus:dev
```

```bash
cd ms-credit-orchestrator
mvn quarkus:dev
```

```bash
cd frontend-credit
npm install
npm run dev
```

## Endpoints

### Riesgos Mock

```http
GET /v1/risks/{cedula}/score
GET /v1/risks/{cedula}/debts
```

### Orquestador

```http
POST /v1/credit-evaluations
GET /v1/credit-evaluations
GET /v1/credit-evaluations/{id}
```

## Ejemplo

```json
{
  "cedula": "0102030405",
  "monto": 10000,
  "plazoAnios": 3,
  "salario": 1500
}
```
