package ec.edu.cafeteria.usuarios.dto;

import ec.edu.cafeteria.usuarios.entidad.RolUsuario;

/**
 * El token se envía luego en la cabecera "Authorization: Bearer &lt;token&gt;".
 * @version 1.0
 * @since 1.0.0
 */
public record LoginResponse(String token, RolUsuario rol, boolean requiereCambioClave) {
}
