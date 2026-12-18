package ec.edu.cafeteria.usuarios.entidad;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;
/**
 * Clase Personal.
 *
 * @version 1.0
 * @since 1.0.0
 */

@Entity
@DiscriminatorValue("PERSONAL")
@NoArgsConstructor
public class Personal extends Persona {

    /**
     * Ejecuta obtenerRol.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Override
    public RolUsuario obtenerRol() {
        return RolUsuario.PERSONAL;
    }
}
