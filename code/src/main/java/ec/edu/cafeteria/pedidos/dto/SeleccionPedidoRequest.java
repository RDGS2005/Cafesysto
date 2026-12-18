package ec.edu.cafeteria.pedidos.dto;

import java.util.List;

/**
 * Solicitud con los productos y cantidades seleccionados para calcular total o confirmar (RFP-02, RFP-03).
 *
 * @param items lista de productos seleccionados y sus cantidades
 * @version 1.0
 * @since 1.0.0
 */
public record SeleccionPedidoRequest(List<SeleccionProductoRequest> items) {
}
