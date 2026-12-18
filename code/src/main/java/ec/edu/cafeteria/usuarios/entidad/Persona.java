package ec.edu.cafeteria.usuarios.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Datos comunes de clientes y personal. No aplica al administrador.
 *
 * @version 1.0
 * @since 1.0.0
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public abstract class Persona extends Usuario {

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "cedula", length = 10)
    private String cedula;

    @Column(name = "celular", length = 10)
    private String celular;

    @Column(name = "correo")
    private String correo;

    /**
     * Ejecuta obtenerCedula.
     *
     * @version 1.0
     * @since 1.0.0
     */
    public String obtenerCedula() {
        return cedula;
    }

    /**
     * Ejecuta obtenerCorreo.
     *
     * @version 1.0
     * @since 1.0.0
     */
    public String obtenerCorreo() {
        return correo;
    }

    /**
     * Ejecuta obtenerTokenAcceso.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Override
    public String obtenerTokenAcceso() {
        return correo;
    }
}
