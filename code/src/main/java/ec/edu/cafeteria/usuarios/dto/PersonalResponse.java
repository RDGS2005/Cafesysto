package ec.edu.cafeteria.usuarios.dto;

import ec.edu.cafeteria.usuarios.entidad.Personal;

/**
 * Clase PersonalResponse.
 *
 * @version 1.0
 * @since 1.0.0
 */
public record PersonalResponse(String nombre, String apellido, String cedula, String celular, String correo) {

    /**
     * Ejecuta desde.
     *
     * @version 1.0
     * @since 1.0.0
     */
    public static PersonalResponse desde(Personal p) {
        return new PersonalResponse(p.getNombre(), p.getApellido(), p.getCedula(), p.getCelular(), p.getCorreo());
    }
}
