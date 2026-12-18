package ec.edu.cafeteria.comun.excepcion;

import org.springframework.http.HttpStatus;

/**
 * Rol incorrecto o cambio de contraseña pendiente (403).
 *
 * @version 1.0
 * @since 1.0.0
 */
public class AccesoDenegadoException extends ApiException {

    /**
     * Crea un error HTTP 403 para acciones no autorizadas por el rol del usuario
     * o para restricciones de acceso adicionales, como el cambio obligatorio de clave.
     *
     * @param mensaje explicación funcional del acceso denegado
     * @version 1.0
     * @since 1.0.0
     */
    public AccesoDenegadoException(String mensaje) {
        super(HttpStatus.FORBIDDEN, mensaje);
    }
}
