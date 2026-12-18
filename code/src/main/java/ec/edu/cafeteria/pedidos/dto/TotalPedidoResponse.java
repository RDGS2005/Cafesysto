package ec.edu.cafeteria.pedidos.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * Respuesta con los detalles valorizados al precio vigente y el total previo del pedido (RFP-02).
 *
 * @param detalles líneas valorizadas con precio unitario vigente y subtotal
 * @param total importe total calculado
 * @version 1.0
 * @since 1.0.0
 */
public record TotalPedidoResponse(List<DetallePedidoResponse> detalles, BigDecimal total) {
}
