# microservice_gestor-estudiantes

## Descripción
Gestor Estudiantes con Microservicios.

Este proyecto utiliza Spring Boot y está compuesto por múltiples módulos que implementan diferentes microservicios.

## Módulos
- **microservice_api_gateway**: Implementa el gateway API para enrutar las solicitudes.
- **microservice_eureka**: Proporciona el servidor Eureka para el descubrimiento de servicios.
- **microservice_config_server**: Configuración centralizada para los microservicios.
- **microservice_estudiante**: Microservicio para gestionar estudiantes.
- **microservice_curso**: Microservicio para gestionar cursos.

## Versiones
- **Spring Boot Starter Parent**: 3.5.5
- **Java**: 17

## Dependencias
- **Lombok**: Biblioteca para reducir la cantidad de código boilerplate en Java.

## Construcción
El proyecto utiliza Maven como herramienta de construcción. El archivo `pom.xml` define las configuraciones necesarias, incluidas las dependencias y los plugins.

### Plugin de Maven
- **spring-boot-maven-plugin**: Plugin para ejecutar aplicaciones Spring Boot directamente desde Maven.

## Estructura del Proyecto
La estructura del proyecto incluye los siguientes módulos:

```
microservice_gestor-estudiantes/
├── microservice_api_gateway
├── microservice_eureka
├── microservice_config_server
├── microservice_estudiante
├── microservice_curso
```

Cada módulo representa un microservicio independiente que puede ser desarrollado y desplegado por separado.

## Cómo empezar
1. Clona el repositorio.
2. Construye el proyecto utilizando Maven:
   ```bash
   mvn clean install
   ```
3. Ejecuta cada módulo según sea necesario.

## Licencia
Este proyecto se distribuye bajo una licencia abierta. Verifica el archivo de licencia para más detalles.