package ec.edu.cafeteria.comun.excepcion;

import org.springframework.http.HttpStatus;

/**
 * Sin sesión válida o credenciales incorrectas (401). El mensaje es genérico a propósito.
 *
 * @version 1.0
 * @since 1.0.0
 */
public class NoAutenticadoException extends ApiException {

    /**
     * Crea un error HTTP 401 para una sesión ausente o credenciales inválidas.
     *
     * @param mensaje mensaje de autenticación que se entregará al cliente
     * @version 1.0
     * @since 1.0.0
     */
    public NoAutenticadoException(String mensaje) {
        super(HttpStatus.UNAUTHORIZED, mensaje);
    }
}
