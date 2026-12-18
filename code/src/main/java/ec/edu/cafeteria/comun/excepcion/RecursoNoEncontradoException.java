package ec.edu.cafeteria.comun.excepcion;

import org.springframework.http.HttpStatus;

/**
 * El recurso no existe, o el usuario no puede saber que existe (404).
 *
 * @version 1.0
 * @since 1.0.0
 */
public class RecursoNoEncontradoException extends ApiException {

    /**
     * Crea un error HTTP 404 para recursos inexistentes o que no deben revelarse
     * al solicitante.
     *
     * @param mensaje descripción segura del recurso no encontrado
     * @version 1.0
     * @since 1.0.0
     */
    public RecursoNoEncontradoException(String mensaje) {
        super(HttpStatus.NOT_FOUND, mensaje);
    }
}
