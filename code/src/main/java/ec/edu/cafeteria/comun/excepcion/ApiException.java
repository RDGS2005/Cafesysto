package ec.edu.cafeteria.comun.excepcion;

import org.springframework.http.HttpStatus;

/**
 * Error de negocio o de acceso con el estado HTTP que debe recibir el cliente.
 *
 * @version 1.0
 * @since 1.0.0
 */
public abstract class ApiException extends RuntimeException {

    private final HttpStatus estado;

    /**
     * Crea una excepción de API con el estado HTTP que debe utilizar la respuesta.
     *
     * @param estado código HTTP asociado al error
     * @param mensaje descripción segura que se podrá mostrar al cliente
     * @version 1.0
     * @since 1.0.0
     */
    protected ApiException(HttpStatus estado, String mensaje) {
        super(mensaje);
        this.estado = estado;
    }

    /**
     * Obtiene el estado HTTP asignado a la excepción.
     *
     * @return estado HTTP que utilizará el manejador global de excepciones
     * @version 1.0
     * @since 1.0.0
     */
    public HttpStatus getEstado() {
        return estado;
    }
}
