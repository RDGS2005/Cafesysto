package ec.edu.cafeteria.usuarios.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Clase CambioClaveRequest.
 *
 * @version 1.0
 * @since 1.0.0
 */
public record CambioClaveRequest(@NotBlank String actual, @NotBlank String nueva, @NotBlank String confirmacion) {
}
