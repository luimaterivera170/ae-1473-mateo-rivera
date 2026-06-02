# Preguntas — Arquitectura en Capas

## 1. ¿Qué es un controlador y de qué se encarga?
Es el que recibe las peticiones HTTP del cliente (como los POST o GET de Postman). Revisa que lleguen los datos y se los pasa al servicio para que haga la lógica.

## 2. ¿Qué responsabilidad tiene la capa de servicio?
Es el cerebro del proyecto. Aquí se procesa toda la lógica de negocio, como calcular el IVA, armar el slug o limpiar los espacios en blanco de los textos.

## 3. ¿Qué hace el repositorio y de qué se encarga?
Es una interfaz que se conecta directo a la base de datos usando JPA. Nos permite guardar o buscar registros sin tener que escribir código SQL manual.

## 4. ¿Qué es una entidad y a qué se mapea en la base de datos?
Es una clase de Kotlin anotada con @Entity que representa una tabla de la base de datos. Cada variable de la clase es una columna en esa tabla.

## 5. ¿Para qué sirve un DTO y por qué no devolvemos la entidad directamente?
Sirve para controlar qué datos entran y salen de la API. No mandamos la entidad directo por seguridad y para no exponer cómo está estructurada la base de datos.

## 6. ¿Cuál es la diferencia entre un `Request` y un `Response`?
El Request es el DTO con los datos que nos envía el cliente (lo que entra), y el Response es el DTO con los datos ya calculados que le devolvemos al usuario (lo que sale).

## 7. ¿Por qué separamos la aplicación en capas? Menciona una ventaja.
Para que el código sea ordenado y cada parte tenga una sola función. La gran ventaja es el mantenimiento: si cambia la base de datos, no se rompe la lógica de negocio.

## 8. ¿Qué anotación se usa para marcar un controlador REST? ¿Y un servicio?
Para el controlador se usa `@RestController` y para el servicio se usa `@Service`.

## 9. ¿Qué hace `@RequestBody` en un endpoint?
Le dice a Spring Boot que agarre el JSON que viene en el cuerpo de la petición y lo transforme automáticamente en un objeto de Kotlin (como el BookRequest).

## 10. ¿Cuál es el flujo que sigue un request desde que llega hasta que se guarda en la base de datos?
El cliente manda un POST -> el Controller lo recibe y llama al Service -> el Service procesa la lógica, transforma el DTO en Entidad y llama al Repository -> el Repository lo guarda en la base de datos.