package ec.edu.cafeteria.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Agrupa las propiedades externas de Cafesysto enlazadas desde el archivo de
 * configuración bajo el prefijo {@code cafesysto}.
 *
 * <p>Define el dominio permitido para el correo institucional de los clientes
 * y las credenciales utilizadas por la inicialización del administrador.
 * Estas propiedades corresponden a RFU-01 y RFU-06.</p>
 *
 * @version 1.0
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = "cafesysto")
public record CafeteriaProperties(
        String correoInstitucionalDominio,
        Admin admin) {

    /**
     * Contiene las credenciales iniciales del usuario administrador.
     *
     * @param usuario nombre de usuario que se creará si el administrador no existe
     * @param clave clave inicial que se almacena únicamente después de aplicar el hash
     * @version 1.0
     * @since 1.0.0
     */
    public record Admin(String usuario, String clave) {
    }
}
