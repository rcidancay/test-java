# Prices API Monorepo

Este proyecto es una implementación de una API para consultar precios de productos, aplicando lógica de prioridad basada en rangos de fechas y publicando eventos de dominio ante cada consulta.

## Arquitectura

Se ha implementado siguiendo los principios de **Arquitectura Hexagonal** (Puertos y Adaptadores), garantizando que la lógica de negocio sea independiente de los frameworks y detalles de infraestructura.

### Estructura de Módulos

El proyecto está organizado como un monorepositorio Maven con la siguiente estructura:

#### 📂 `core/` (El dominio)
Contiene la lógica de negocio pura y las definiciones de interfaces (puertos).
- **`core-events`**: Módulo transversal que define la base para eventos de dominio (`DomainEvent`) y el despacho de los mismos (`EventBus`).
- **`prices-domain`**: Contiene la lógica de precios. Define la entidad de dominio `Price`, el puerto de repositorio y el servicio que aplica la lógica de prioridad.

#### 📂 `infra/` (Los adaptadores de salida)
Implementaciones técnicas de los puertos definidos en el core.
- **`prices-infra-h2`**: Persistencia utilizando Spring Data JPA con una base de datos **H2** en memoria. Incluye la lógica de consulta SQL/JPQL para filtrar por fecha y prioridad.
- **`event-infra-memory`**: Implementación sencilla del `EventBus` para manejar eventos en memoria.

#### 📂 `apps/` (Los adaptadores de entrada)
Puntos de entrada a la aplicación.
- **`prices-api`**: Aplicación **Spring Boot 3.2.5** que expone la API REST. Los componentes están organizados por **funcionalidad** (`package-by-feature`), encapsulando controladores, mappers y DTOs bajo el paquete `price`.

## Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.2.5**
- **Spring Data JPA**
- **H2 Database** (En memoria)
- **Lombok**
- **Maven**

## Ejecución y Pruebas

### Construcción del proyecto
Para compilar y pasar los tests de todos los módulos:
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
