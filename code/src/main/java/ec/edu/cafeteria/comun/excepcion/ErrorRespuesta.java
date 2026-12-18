package ec.edu.cafeteria.comun.excepcion;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * Representa el cuerpo uniforme de error devuelto por la API REST.
 *
 * <p>Incluye el estado HTTP numérico, un mensaje principal, detalles opcionales
 * y la fecha de creación de la respuesta.</p>
 *
 * @version 1.0
 * @since 1.0.0
 */
public record ErrorRespuesta(int estado, String mensaje, List<String> detalles, OffsetDateTime fecha) {

    /**
     * Construye una respuesta de error y registra automáticamente la fecha actual.
     *
     * @param estado código HTTP de la respuesta
     * @param mensaje descripción general del error
     * @param detalles mensajes específicos asociados a campos o validaciones
     * @return respuesta de error lista para serializar en formato JSON
     * @version 1.0
     * @since 1.0.0
     */
    public static ErrorRespuesta de(int estado, String mensaje, List<String> detalles) {
        return new ErrorRespuesta(estado, mensaje, detalles, OffsetDateTime.now());
    }
}
