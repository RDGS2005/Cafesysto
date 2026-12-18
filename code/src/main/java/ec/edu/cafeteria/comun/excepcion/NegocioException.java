package ec.edu.cafeteria.comun.excepcion;

import org.springframework.http.HttpStatus;

/**
 * Regla de negocio incumplida (400).
 *
 * @version 1.0
 * @since 1.0.0
 */
public class NegocioException extends ApiException {

    /**
     * Crea un error HTTP 400 para una solicitud que incumple una regla de negocio.
     *
     * @param mensaje regla incumplida o condición inválida detectada
     * @version 1.0
     * @since 1.0.0
     */
    public NegocioException(String mensaje) {
        super(HttpStatus.BAD_REQUEST, mensaje);
    }
}
