package ec.edu.cafeteria.usuarios.servicio;

/**
 * Contrato para el hash seguro de contraseñas. Nunca se guarda una clave en
 * texto plano.
 * @version 1.0
 * @since 1.0.0
 */
public interface ClaveHasher {

    /**
     * Ejecuta generarHash.
     *
     * @version 1.0
     * @since 1.0.0
     */
    String generarHash(String clave);

    /**
     * Ejecuta verificar.
     *
     * @version 1.0
     * @since 1.0.0
     */
    boolean verificar(String clave, String hash);
}
