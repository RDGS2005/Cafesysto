package ec.edu.cafeteria.pedidos.entidad;

import ec.edu.cafeteria.comun.excepcion.NegocioException;
import ec.edu.cafeteria.productos.entidad.CategoriaProducto;
import ec.edu.cafeteria.productos.entidad.EstadoProducto;
import ec.edu.cafeteria.productos.entidad.Producto;
import ec.edu.cafeteria.usuarios.entidad.Cliente;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas unitarias de la entidad {@link Pedido}.
 * @version 1.0
 * @since 1.0.0
 */
class PedidoTest {

    /**
     * Ejecuta crearCliente.
     *
     * @version 1.0
     * @since 1.0.0
     */
    private Cliente crearCliente() {
        Cliente cliente = new Cliente();
        cliente.setCodigo("CLI-0001");
        return cliente;
    }

    /**
     * Ejecuta crearProducto.
     *
     * @version 1.0
     * @since 1.0.0
     */
    private Producto crearProducto(String codigo, String nombre, String precio) {
        return new Producto(codigo, nombre, new BigDecimal(precio), EstadoProducto.DISPONIBLE, CategoriaProducto.BEBIDA);
    }

    /**
     * Ejecuta calcularTotal_sumaLosSubtotalesDeLosDetalles.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void calcularTotal_sumaLosSubtotalesDeLosDetalles() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());
        pedido.agregarDetalle(new DetallePedido(crearProducto("PRD-1", "Café", "1.50"), 2, new BigDecimal("1.50")));
        pedido.agregarDetalle(new DetallePedido(crearProducto("PRD-2", "Empanada", "1.25"), 3, new BigDecimal("1.25")));

        BigDecimal total = pedido.calcularTotal();

        assertEquals(0, new BigDecimal("6.75").compareTo(total));
        assertEquals(0, new BigDecimal("6.75").compareTo(pedido.getTotal()));
    }

    /**
     * Ejecuta calcularTotal_devuelveCeroSiNoHayDetalles.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void calcularTotal_devuelveCeroSiNoHayDetalles() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());

        BigDecimal total = pedido.calcularTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }

    /**
     * Ejecuta agregarDetalle_incorporaElDetalleAlPedido.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void agregarDetalle_incorporaElDetalleAlPedido() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());
        DetallePedido detalle = new DetallePedido(crearProducto("PRD-1", "Café", "1.50"), 2, new BigDecimal("1.50"));

        pedido.agregarDetalle(detalle);

        assertEquals(1, pedido.getDetalles().size());
        assertEquals(pedido, detalle.getPedido());
        assertEquals(0, new BigDecimal("3.00").compareTo(pedido.getTotal()));
    }

    /**
     * Ejecuta agregarDetalle_rechazaDetalleNulo.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void agregarDetalle_rechazaDetalleNulo() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());

        assertThrows(NegocioException.class, () -> pedido.agregarDetalle(null));
    }

    /**
     * Ejecuta eliminarDetalle_quitaElDetalleDelPedido.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void eliminarDetalle_quitaElDetalleDelPedido() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());
        DetallePedido detalle = new DetallePedido(crearProducto("PRD-1", "Café", "1.50"), 2, new BigDecimal("1.50"));
        pedido.agregarDetalle(detalle);

        pedido.eliminarDetalle(detalle);

        assertTrue(pedido.getDetalles().isEmpty());
        assertNull(detalle.getPedido());
        assertEquals(0, BigDecimal.ZERO.compareTo(pedido.getTotal()));
    }

    /**
     * Ejecuta cambiarEstado_actualizaElEstado.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void cambiarEstado_actualizaElEstado() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());

        pedido.cambiarEstado(EstadoPedido.EN_PREPARACION);

        assertEquals(EstadoPedido.EN_PREPARACION, pedido.getEstado());
    }

    /**
     * Ejecuta estaListoParaRetirar_devuelveTrueSoloEnListoParaRetirar.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void estaListoParaRetirar_devuelveTrueSoloEnListoParaRetirar() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());
        assertFalse(pedido.estaListoParaRetirar());

        pedido.cambiarEstado(EstadoPedido.EN_PREPARACION);
        assertFalse(pedido.estaListoParaRetirar());

        pedido.cambiarEstado(EstadoPedido.LISTO_PARA_RETIRAR);
        assertTrue(pedido.estaListoParaRetirar());

        pedido.cambiarEstado(EstadoPedido.ENTREGADO);
        assertFalse(pedido.estaListoParaRetirar());
    }

    /**
     * Ejecuta verificarCodigoRetiro_devuelveTrueSiElCodigoCoincide.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void verificarCodigoRetiro_devuelveTrueSiElCodigoCoincide() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());

        assertTrue(pedido.verificarCodigoRetiro("PED-ABC123"));
        assertTrue(pedido.verificarCodigoRetiro(" ped-abc123 "));
    }

    /**
     * Ejecuta verificarCodigoRetiro_devuelveFalseSiElCodigoNoCoincide.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void verificarCodigoRetiro_devuelveFalseSiElCodigoNoCoincide() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());

        assertFalse(pedido.verificarCodigoRetiro("PED-ZZZ999"));
        assertFalse(pedido.verificarCodigoRetiro(""));
        assertFalse(pedido.verificarCodigoRetiro("   "));
        assertFalse(pedido.verificarCodigoRetiro(null));
    }

    /**
     * Ejecuta cambiarEstado_rechazaSaltosRetrocesosYNulo.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void cambiarEstado_rechazaSaltosRetrocesosYNulo() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());

        assertThrows(NegocioException.class, () -> pedido.cambiarEstado(null));
        assertThrows(NegocioException.class, () -> pedido.cambiarEstado(EstadoPedido.PENDIENTE));
        assertThrows(NegocioException.class, () -> pedido.cambiarEstado(EstadoPedido.LISTO_PARA_RETIRAR));
        assertThrows(NegocioException.class, () -> pedido.cambiarEstado(EstadoPedido.ENTREGADO));

        pedido.cambiarEstado(EstadoPedido.EN_PREPARACION);
        assertThrows(NegocioException.class, () -> pedido.cambiarEstado(EstadoPedido.PENDIENTE));
        pedido.cambiarEstado(EstadoPedido.LISTO_PARA_RETIRAR);
        pedido.cambiarEstado(EstadoPedido.ENTREGADO);
        assertThrows(NegocioException.class, () -> pedido.cambiarEstado(EstadoPedido.LISTO_PARA_RETIRAR));
    }

    /**
     * Ejecuta getDetalles_devuelveVistaInmutable.
     *
     * @version 1.0
     * @since 1.0.0
     */
    @Test
    void getDetalles_devuelveVistaInmutable() {
        Pedido pedido = new Pedido("PED-ABC123", crearCliente());
        DetallePedido detalle = new DetallePedido(crearProducto("PRD-1", "Café", "1.50"), 1, new BigDecimal("1.50"));

        assertThrows(UnsupportedOperationException.class, () -> pedido.getDetalles().add(detalle));
    }
}
