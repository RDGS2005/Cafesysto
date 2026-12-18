package ec.edu.cafeteria.usuarios.entidad;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Clase ClienteTest.
 *
 * @version 1.0
 * @since 1.0.0
 */
class ClienteTest {

    /**
     * Ejecuta obtenerCodigo_devuelveElCodigoDelCliente.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void obtenerCodigo_devuelveElCodigoDelCliente() {
        Cliente cliente = new Cliente();
        cliente.setCodigo("CLI-000123");

        assertEquals("CLI-000123", cliente.obtenerCodigo());
    }

    /**
     * Ejecuta obtenerTokenAcceso_devuelveElCorreo.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void obtenerTokenAcceso_devuelveElCorreo() {
        Cliente cliente = new Cliente();
        cliente.setCorreo("ana@institucion.edu.ec");

        assertEquals("ana@institucion.edu.ec", cliente.obtenerTokenAcceso());
    }

    /**
     * Ejecuta obtenerRol_devuelveCliente.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void obtenerRol_devuelveCliente() {
        Cliente cliente = new Cliente();

        assertEquals(RolUsuario.CLIENTE, cliente.obtenerRol());
    }
}
