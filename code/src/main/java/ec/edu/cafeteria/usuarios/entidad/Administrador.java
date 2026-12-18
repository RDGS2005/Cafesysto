package ec.edu.cafeteria.usuarios.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 * Clase Administrador.
 *
 * @version 1.0
 * @since 1.0.0
 */

@Entity
@DiscriminatorValue("ADMINISTRADOR")
@Getter
@Setter
@NoArgsConstructor
public class Administrador extends Usuario {

    @Column(name = "nombre_usuario")
    private String nombreUsuario;

    @Column(name = "requiere_cambio_clave")
    private Boolean requiereCambioClave;

    /**
     * Ejecuta debeCambiarClave.
     *
     * @version 1.0
     * @since 1.0.0
     */
    public boolean debeCambiarClave() {
        return Boolean.TRUE.equals(requiereCambioClave);
    }

    /**
     * Guarda el nuevo hash y retira la marca de cambio pendiente.
     *
     * @version 1.0
     * @since 1.0.0
     */
    public void actualizarClave(String nuevoHash) {
        setClaveHash(nuevoHash);
        this.requiereCambioClave = false;
    }

    /**
     * Ejecuta obtenerTokenAcceso.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Override
    public String obtenerTokenAcceso() {
        return nombreUsuario;
    }

    /**
     * Ejecuta obtenerRol.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Override
    public RolUsuario obtenerRol() {
        return RolUsuario.ADMINISTRADOR;
    }
}
