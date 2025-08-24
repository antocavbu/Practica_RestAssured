# restassured-reqres

Este repositorio contiene un proyecto Maven en Java 17+ para pruebas automatizadas de la API pública de Reqres utilizando REST Assured, JUnit 5 y otras herramientas modernas.

## Estructura del proyecto

- `src/test/java/base/BaseTest.java`: Clase base para configuración común de los tests.
- `src/test/java/get/GetUserTest.java`: Pruebas para el endpoint GET de usuarios.
- `src/test/java/post/PostUserTest.java`: Pruebas para el endpoint POST de usuarios.
- `src/test/java/put/PutUserTest.java`: Pruebas para el endpoint PUT de usuarios.
- `src/test/java/delete/DeleteUserTest.java`: Pruebas para el endpoint DELETE de usuarios.

## Dependencias principales
- **REST Assured**: Para pruebas HTTP y validaciones de respuesta.
- **JUnit 5**: Framework de testing.
- **Jackson Databind**: Serialización y deserialización de objetos JSON.
- **Hamcrest**: Matchers para aserciones.

## Autenticación
Todas las peticiones incluyen el header `x-api-key: reqres-free-v1` para autenticación gratuita en la API de Reqres.

## Ejecución de pruebas
Desde la raíz del proyecto, ejecuta:

```
mvn test
```

Esto compilará y ejecutará todos los tests automatizados.

## Objetivo del ejercicio
El objetivo es demostrar cómo estructurar y automatizar pruebas de una API REST utilizando buenas prácticas, separación de casos por método HTTP y uso de herramientas modernas del ecosistema Java.
