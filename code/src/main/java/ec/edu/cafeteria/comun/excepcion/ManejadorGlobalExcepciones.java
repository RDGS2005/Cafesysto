package ec.edu.cafeteria.comun.excepcion;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;
/**
 * Centraliza la transformación de excepciones en respuestas JSON uniformes.
 *
 * <p>Convierte errores de API, validaciones de entrada, cuerpos ilegibles,
 * rutas inexistentes y fallos inesperados en estados HTTP consistentes para
 * todos los controladores REST.</p>
 *
 * @version 1.0
 * @since 1.0.0
 */

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    private static final Logger log = LoggerFactory.getLogger(ManejadorGlobalExcepciones.class);

    /**
     * Convierte una excepción de API en su estado HTTP y mensaje configurados.
     *
     * @param ex excepción funcional o de acceso producida por la aplicación
     * @return respuesta con el estado HTTP definido por la excepción
     * @version 1.0
     * @since 1.0.0
     */
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorRespuesta> manejarApi(ApiException ex) {
        return ResponseEntity.status(ex.getEstado())
                .body(ErrorRespuesta.de(ex.getEstado().value(), ex.getMessage(), List.of()));
    }

    /**
     * Convierte errores de validación Bean Validation en una respuesta HTTP 400.
     *
     * @param ex resultado que contiene los campos y mensajes de validación inválidos
     * @return respuesta 400 con un detalle por cada campo que falló
     * @version 1.0
     * @since 1.0.0
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorRespuesta> manejarValidacion(MethodArgumentNotValidException ex) {
        List<String> detalles = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .toList();
        return ResponseEntity.badRequest()
                .body(ErrorRespuesta.de(400, "Datos de la solicitud no válidos", detalles));
    }

    /**
     * Gestiona cuerpos JSON ausentes, malformados o con tipos incompatibles.
     *
     * @param ex excepción generada por el convertidor HTTP al leer el cuerpo
     * @return respuesta HTTP 400 sin exponer detalles internos del deserializador
     * @version 1.0
     * @since 1.0.0
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorRespuesta> manejarCuerpoIlegible(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest()
                .body(ErrorRespuesta.de(400, "El cuerpo de la solicitud no es válido", List.of()));
    }

    /**
     * Gestiona excepciones no previstas sin revelar información interna al cliente.
     *
     * @param ex excepción inesperada registrada en el log del servidor
     * @return respuesta HTTP 500 con un mensaje genérico
     * @version 1.0
     * @since 1.0.0
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorRespuesta> manejarInesperado(Exception ex) {
        log.error("Error inesperado", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorRespuesta.de(500, "Error interno del servidor", List.of()));
    }

    /**
     * Gestiona solicitudes dirigidas a una ruta no definida por la aplicación.
     *
     * @param ex información del recurso o ruta que no fue encontrada
     * @return respuesta HTTP 404 con un mensaje general
     * @version 1.0
     * @since 1.0.0
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorRespuesta> manejarRutaInexistente(NoResourceFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ErrorRespuesta.de(404, "Recurso no encontrado", List.of()));
    }
}
