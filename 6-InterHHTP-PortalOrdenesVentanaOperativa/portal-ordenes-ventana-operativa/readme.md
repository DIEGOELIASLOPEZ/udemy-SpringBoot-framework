# Portal de Órdenes - Ventana Operativa

API REST construida con **Spring Boot** orientada a la gestión de órdenes de servicio técnico bajo una arquitectura en capas, con control de acceso por horario operativo mediante interceptores y manejo global de excepciones.

---

## Arquitectura y Capas Implementadas

El proyecto sigue una estructura modular y desacoplada bajo el paquete base `com.springboot.portal_ordenes_ventana_operativa`:

* **`models/`**
  * **`Orden`**: Entidad principal con `id`, `folio`, `descripcion`, `estado`, `minutosEstimados`, `fechaCreacion` (`LocalDateTime`) y relación con `Tecnico`.
  * **`Tecnico`**: Representa al técnico asignado (`id`, `nombre`, `especialidad`).
  * Implementadas con **Lombok** (`@AllArgsConstructor`, `@NoArgsConstructor`, `@Getter`, `@Setter`).

* **`dto/`**
  * **`ErrorDto`**: Contrato único para respuestas de error (`message`, `error`, `status`, `date`).

* **`exceptions/`**
  * **`OrdenNoEncontradaException`**: Excepción personalizada (`RuntimeException`) lanzada cuando no existe una orden con el ID solicitado.

* **`repositories/`**
  * **`IOrdenRepository`** / **`OrdenRepository`** (`@Repository`): Capa de acceso a datos en memoria. Inyecta la lista de órdenes mediante `@Qualifier("ordenesIniciales")` e implementa `findAll()` y `findById(Long id)` con validación segura de nulos.

* **`services/`**
  * **`IOrdenService`** / **`OrdenService`** (`@Service`): Lógica de negocio desacoplada mediante la interfaz `IOrdenRepository`. Lanza `OrdenNoEncontradaException` cuando el repositorio no encuentra el registro.

* **`controllers/`**
  * **`OrdenController`** (`@RestController`): Expone los endpoints bajo `/api`.
  * **`GlobalExceptionHandler`** (`@RestControllerAdvice`): Captura y formatea las excepciones hacia `ErrorDto` con el código HTTP correspondiente.

* **`interceptors/`**
  * **`HorarioAtencionInterceptor`**: Implementa `HandlerInterceptor` para restringir el acceso a la API fuera del horario configurado en propiedades (`config.calendar.open` y `config.calendar.close`), respondiendo con estado `401 Unauthorized` en formato JSON.

* **`OrdenAplication.java` (`@Configuration` / `WebMvcConfigurer`)**
  * Define el bean `@Bean("ordenesIniciales")` con 5 órdenes y 5 técnicos precargados en un `ArrayList`.
  * Registra el interceptor `HorarioAtencionInterceptor` sobre las rutas de la aplicación (`/**`).

---

## Endpoints Disponibles

| Método | Ruta | Descripción | Respuesta Exitosa |
| :--- | :--- | :--- | :--- |
| `GET` | `/api` | Lista todas las órdenes operativas registradas. | `200 OK` (`List<Orden>`) |
| `GET` | `/api/{id}` | Busca una orden específica por su ID (`@PathVariable`). | `200 OK` (`Orden`) |

---

## Manejo Global de Errores y Seguridad

| Escenario | Excepción / Origen | Código HTTP | Respuesta |
| :--- | :--- | :---: | :--- |
| Parámetro con formato inválido (ej. `/api/abc`) | `MethodArgumentTypeMismatchException` | `400 Bad Request` | `ErrorDto` |
| Petición fuera de horario operativo | `HorarioAtencionInterceptor` | `401 Unauthorized` | JSON (`message`, `date`) |
| Orden inexistente (ej. `/api/999`) | `OrdenNoEncontradaException` | `404 Not Found` | `ErrorDto` |
| Error interno inesperado por nulos | `NullPointerException` | `500 Internal Server Error` | `ErrorDto` |

Ejemplo de respuesta `ErrorDto`:

```json
{
  "message": "Orden no encontrada con id: 999",
  "error": "No se encontró el recurso solicitado",
  "status": 404,
  "date": "2026-12-18T19:00:00.000+00:00"
}
```

---

## Configuración Requerida

En `src/main/resources/application.properties` deben estar definidas las horas de apertura y cierre (formato 24 horas) para el interceptor:

```properties
config.calendar.open=8
config.calendar.close=20
```

---

## Ejecución del Proyecto

1. Asegúrate de tener **Java** y **Maven** instalados.
2. Ejecuta la aplicación con:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Prueba los endpoints en tu navegador, Postman o con `curl`:
   ```bash
   curl http://localhost:8080/api
   curl http://localhost:8080/api/1
   curl http://localhost:8080/api/999
   ```