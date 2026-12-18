package ec.edu.cafeteria.usuarios.entidad;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Clase PersonalTest.
 *
 * @version 1.0
 * @since 1.0.0
 */
class PersonalTest {

    /**
     * Ejecuta obtenerTokenAcceso_devuelveElCorreo.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void obtenerTokenAcceso_devuelveElCorreo() {
        Personal personal = new Personal();
        personal.setCorreo("empleado@gmail.com");

        assertEquals("empleado@gmail.com", personal.obtenerTokenAcceso());
    }

    /**
     * Ejecuta obtenerRol_devuelvePersonal.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void obtenerRol_devuelvePersonal() {
        Personal personal = new Personal();

        assertEquals(RolUsuario.PERSONAL, personal.obtenerRol());
    }
}
