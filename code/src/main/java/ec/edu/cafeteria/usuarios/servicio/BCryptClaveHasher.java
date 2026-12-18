package ec.edu.cafeteria.usuarios.servicio;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
/**
 * Clase BCryptClaveHasher.
 *
 * @version 1.0
 * @since 1.0.0
 */

@Component
public class BCryptClaveHasher implements ClaveHasher {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * Ejecuta generarHash.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Override
    public String generarHash(String clave) {
        return encoder.encode(clave);
    }

    /**
     * Ejecuta verificar.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Override
    public boolean verificar(String clave, String hash) {
        return encoder.matches(clave, hash);
    }
}
