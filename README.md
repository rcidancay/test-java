# Prices API Monorepo

Este proyecto es una implementación de una API REST para la consulta de precios de productos utilizando **Arquitectura Hexagonal** y **Dominio Dirigido (DDD)**.

## 🚀 Tecnologías y Herramientas

- **Java 21 (LTS)**: Uso de Records, Sealed Classes y mejoras de rendimiento.
- **Spring Boot 3.2.5**: Framework base para la aplicación.
- **Spring Data JPA**: Abstracción de persistencia.
- **H2 Database**: Base de datos SQL en memoria para agilidad en desarrollo y tests.
- **Arquitectura Hexagonal**: Separación estricta entre dominio, puertos y adaptadores.
- **Lombok**: Reducción de código boilerplate.
- **JUnit 5 & Mockito & AssertJ**: Stack completo de testing.
- **SpringDoc OpenAPI (Swagger)**: Documentación interactiva de la API.
- **Docker & Docker Compose**: Contenerización y orquestación.

## 🏗️ Arquitectura y Diseño

La arquitectura sigue el patrón de **Puertos y Adaptadores**, estructurada en un monorepositorio Maven:

### Módulos Principales

- **📂 `src/core/`**: El núcleo de la aplicación.
    - **`prices-domain`**: Contiene la lógica de negocio pura. Las reglas de prioridad y filtrado de fechas residen aquí, totalmente aisladas de frameworks externos.
    - **`core-events`**: Abstracción para el manejo de eventos de dominio, permitiendo una comunicación desacoplada.
- **📂 `src/infra/`**: Implementaciones técnicas (Adaptadores de Salida).
    - **`prices-infra-h2`**: Persistencia optimizada. Incluye **índices compuestos** para búsquedas eficientes y consultas JPQL que limitan los resultados en base de datos (`LIMIT 1`).
    - **`event-infra-memory`**: Implementación ligera del bus de eventos en memoria.
- **📂 `src/apps/`**: Puntos de entrada (Adaptadores de Entrada).
    - **`prices-api`**: Exposición REST organizada por **funcionalidad** (`package-by-feature`). Utiliza **Java Records** para las respuestas (DTOs) garantizando inmutabilidad y eficiencia.

## 🛠️ Estándares de Desarrollo y Versionado

Para garantizar la calidad y mantenibilidad, el proyecto sigue estos estándares:

- **Conventional Commits**: Los mensajes de commit siguen el estándar con los siguientes tipos:
  - `feat`: nueva funcionalidad
  - `fix`: corrección de errores
  - `perf`: mejoras de rendimiento
  - `refactor`: cambios que no añaden funcionalidad ni corrigen errores
  - `test`: añadir o corregir tests
  - `docs`: cambios en documentación
  - `config`: cambios en ficheros de configuración
  - `chore`: tareas de mantenimiento (dependencias, build, etc.)
- **Semantic Versioning (SemVer)**: Gestión de versiones siguiendo el esquema MAJOR.MINOR.PATCH.
- **Keep a Changelog**: Se mantiene un archivo [CHANGELOG.md](./CHANGELOG.md) para registrar la evolución del proyecto.
- **Maven Dependency Management**: Todas las versiones de dependencias se gestionan de forma centralizada en el POM raíz para evitar conflictos de librerías.

## 📈 Optimizaciones Realizadas

- **Eficiencia en Consultas**: Se han añadido índices en `product_id`, `brand_id`, `start_date` y `end_date`. La consulta de búsqueda utiliza `LIMIT 1` a nivel SQL para minimizar la transferencia de datos.
- **Inmutabilidad**: Uso de `Records` para DTOs y `Value Objects` en el dominio.
- **Escalabilidad**: El diseño permite cambiar fácilmente el motor de base de datos o el bus de eventos simplemente añadiendo un nuevo adaptador.

## 🛠️ Guía de Inicio Rápido

### Requisitos Previos
- JDK 21+
- Git

### Construcción e Instalación
El proyecto utiliza **Maven Wrapper** para ser autocontenido:
```bash
./mvnw clean install
```

### Ejecutar la aplicación localmente
Para iniciar la API desde la línea de comandos:
```bash
./mvnw -pl src/apps/prices-api spring-boot:run
```
La API estará disponible en `http://localhost:8080`.

## Contenedores (Docker)

### Construir la imagen Docker
Desde la raíz del proyecto:
```bash
docker build -t rcid/prices-api:latest -f src/apps/prices-api/Dockerfile .
```

### Levantar con Docker Compose
Este comando compilará la aplicación dentro de un contenedor y levantará el servicio:
```bash
docker-compose up -d
```

## Kubernetes (Helm)

Se proporciona un Helm chart básico bajo el directorio `k8s/prices-api-chart`.

### Instalación del Chart
```bash
helm install prices-api ./k8s/prices-api-chart
```

### Verificación en K8s
```bash
kubectl get pods
kubectl get service prices-api-chart
```

### Endpoint Principal
- **GET** `/api/prices?applicationDate={fecha}&productId={id}&brandId={id}`
  - Ejemplo: `/api/v1/prices?applicationDate=2020-06-14T10:00:00&productId=35455&brandId=1`

### Otros Endpoints de Interés
- **Health Check**: `http://localhost:8080/actuator/health`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI Spec**: `http://localhost:8080/v3/api-docs`

## Validaciones (Tests)
Se incluyen tests de integración en `PriceControllerTest` que cubren los 5 escenarios requeridos en la documentación, asegurando que se devuelva el precio correcto según la prioridad cuando hay solapamiento de fechas.
