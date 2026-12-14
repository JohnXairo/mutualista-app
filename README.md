# mutualista-app

Aplicación de simulación de **Mutualista** (Seguro Mutual) construida con:

- 🍃 **Backend**: Spring Boot 3.2 + Java 21 + PostgreSQL + JWT Security
- 🅰️ **Frontend**: Angular 17 + Angular Material + standalone components
- ☁️ **Deploy**: Red Hat OpenShift 4.x (Deployment, Service, Route, ConfigMap)

## Módulos

| Módulo | Descripción |
|--------|-------------|
| **Socios** | Registro, perfil y estado de miembros |
| **Pólizas** | Pólizas de Vida, Salud, Accidentes, Gastos Médicos, Funeraria |
| **Siniestros** | Registro, seguimiento y aprobación de siniestros |
| **Pagos** | Cobro de primas, recibos y estado de pagos |
| **Usuarios** | Autenticación JWT con roles ADMIN / ASESOR / SOCIO |

## Estructura del Proyecto

```
mutualista-app/
├── backend/          # Spring Boot 3.2 (Java 21)
│   ├── src/
│   └── pom.xml
├── frontend/         # Angular 17
│   ├── src/
│   └── package.json
├── openshift/        # Manifests YAML para OpenShift
│   ├── backend/
│   ├── frontend/
│   └── database/
└── docker-compose.yml
```

## Inicio Rápido (Local)

```bash
# Levantar con Docker Compose
docker-compose up -d

# Backend en http://localhost:8080/api
# Frontend en http://localhost:4200
# Swagger UI en http://localhost:8080/api/swagger-ui.html
```

## Despliegue en OpenShift

```bash
# Login en OpenShift
oc login --token=<token> --server=<server>

# Crear proyecto
oc new-project mutualista

# Aplicar todos los manifests
oc apply -f openshift/

# Ver estado
oc get pods -n mutualista
oc get routes -n mutualista
```

## Credenciales por Defecto (Demo)

| Usuario | Password | Rol |
|---------|----------|-----|
| admin | admin123 | ADMIN |
| asesor1 | asesor123 | ASESOR |
| socio1 | socio123 | SOCIO |
