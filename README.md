# MindUp

MindUp es una plataforma backend para la deteccion temprana y gestion preventiva de riesgos en salud mental estudiantil. La solucion fue implementada como una API REST monolitica con Spring Boot, seguridad JWT, persistencia relacional con JPA/Hibernate y un componente AI heuristico para clasificar riesgo, priorizar atencion y recomendar acciones de apoyo.

## Contexto empresarial

- Iniciativa: `MindUp`
- Mision: fortalecer el bienestar emocional estudiantil mediante seguimiento preventivo, alertas tempranas y apoyo oportuno.
- Vision: consolidarse como una herramienta institucional de apoyo a bienestar universitario para priorizar casos y mejorar decisiones preventivas.
- Tipo de aplicacion: backend empresarial orientado a API REST.
- Actores principales:
  - `STUDENT`: registra evaluaciones emocionales diarias y consulta recursos de apoyo.
  - `PROFESSIONAL`: revisa alertas, prioriza casos y crea intervenciones.
  - `ADMIN`: supervisa la operacion institucional, consulta estudiantes priorizados y monitorea alertas.

## Arquitectura

- Estilo: monolito por capas.
- Capas aplicadas:
  - `controller`: expone endpoints REST.
  - `service`: concentra reglas de negocio.
  - `repository`: acceso a datos con Spring Data JPA.
  - `model`: entidades relacionales.
  - `dto`: contratos de entrada y salida.
  - `security`: autenticacion/autorizacion con JWT.
  - `ai`: clasificacion heuristica de riesgo y recomendaciones.

### Justificacion del monolito

- Reduce complejidad para un alcance academico funcional.
- Facilita trazabilidad, pruebas y despliegue rapido.
- Mantiene cohesionado el flujo entre evaluaciones, alertas, intervenciones y reportes.

## Modelo principal

- `Role`
- `AppUser`
- `StudentProfile`
- `ProfessionalProfile`
- `DailyAssessment`
- `Alert`
- `Intervention`
- `SupportResource`
- `WeeklyReport`

## Componente AI

El componente AI clasifica el riesgo usando variables emocionales reportadas por el estudiante y senales textuales detectadas en observaciones libres. El sistema:

- calcula un `aiScore`
- clasifica el caso en `LOW`, `MEDIUM`, `HIGH` o `CRITICAL`
- genera un resumen automatico
- recomienda acciones de apoyo
- crea alertas automaticamente cuando el riesgo es alto o critico

### Uso etico

- No reemplaza profesionales de salud mental.
- Funciona como apoyo a triage y priorizacion.
- La clasificacion debe ser revisada por actores institucionales autorizados.
- La informacion sensible se protege con autenticacion y autorizacion por roles.

## Endpoints principales

### Autenticacion

- `POST /api/auth/register`
- `POST /api/auth/login`

### Estudiantes

- `GET /api/students/me`
- `GET /api/students/{studentId}`
- `GET /api/students/prioritized`

### Evaluaciones

- `POST /api/assessments`
- `GET /api/assessments/me`
- `GET /api/assessments/student/{studentId}`

### Alertas

- `GET /api/alerts`
- `GET /api/alerts/student/{studentId}`
- `PATCH /api/alerts/{alertId}/status`

### Intervenciones

- `POST /api/interventions`
- `GET /api/interventions/student/{studentId}`

### Recursos y reportes

- `GET /api/resources/public`
- `GET /api/resources/recommendations/me`
- `GET /api/resources/recommendations/student/{studentId}`
- `POST /api/reports/students/{studentId}/weekly`

## Credenciales semilla

- Admin: `admin@mindup.edu` / `Admin123*`
- Profesional: `profesional@mindup.edu` / `Profesional123*`
- Estudiante: `estudiante@mindup.edu` / `Estudiante123*`

## Ejecucion

```powershell
$env:JAVA_HOME='C:\\Users\\Giss\\Downloads\\jdk-25_windows-x64_bin\\jdk-25.0.2'
$env:Path=\"$env:JAVA_HOME\\bin;$env:Path\"
.\mvnw spring-boot:run
```

## Verificacion

```powershell
$env:JAVA_HOME='C:\\Users\\Giss\\Downloads\\jdk-25_windows-x64_bin\\jdk-25.0.2'
$env:Path=\"$env:JAVA_HOME\\bin;$env:Path\"
.\mvnw test
```
