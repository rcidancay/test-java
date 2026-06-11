# Changelog

Todos los cambios notables en este proyecto serán documentados en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
y este proyecto se adhiere a [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0-SNAPSHOT] - 2026-06-11

### Added
- Monorepositorio con arquitectura hexagonal.
- Módulo `prices-domain` con lógica de prioridad.
- Módulo `prices-infra-h2` con persistencia en memoria y carga de datos automática.
- Módulo `prices-api` con exposición de REST endpoints y Swagger UI.
- Módulo `core-events` para gestión de eventos de dominio sellados.
- Dockerfile y Docker Compose para despliegue contenerizado.
- Helm chart para Kubernetes.

### Changed
- Refactorización de DTOs a Java Records para inmutabilidad.
- Optimización de consultas JPA con índices y cláusulas LIMIT.
- Mejora de .gitignore siguiendo estándares de la industria.

### Fixed
- Gestión de versiones de dependencias centralizada en el parent POM.
- Inicialización diferida de base de datos para esperar por Hibernate.
- Mejora en la precisión de los tests unitarios y de integración.

