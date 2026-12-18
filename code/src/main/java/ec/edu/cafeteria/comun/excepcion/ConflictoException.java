package ec.edu.cafeteria.comun.excepcion;

import org.springframework.http.HttpStatus;

/**
 * Dato duplicado, por ejemplo cédula, correo o nombre de producto (409).
 *
 * @version 1.0
 * @since 1.0.0
 */
public class ConflictoException extends ApiException {

    /**
     * Crea un error HTTP 409 cuando se detecta un conflicto con datos existentes.
     *
     * @param mensaje descripción del dato duplicado o del conflicto encontrado
     * @version 1.0
     * @since 1.0.0
     */
    public ConflictoException(String mensaje) {
        super(HttpStatus.CONFLICT, mensaje);
    }
}
