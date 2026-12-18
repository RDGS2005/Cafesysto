package ec.edu.cafeteria.pedidos.dto;

/**
 * Solicitud con un producto del menú y la cantidad deseada por el cliente (RFP-01).
 *
 * @param codigoProducto código único del producto
 * @param cantidad cantidad entera positiva solicitada
 * @version 1.0
 * @since 1.0.0
 */
public record SeleccionProductoRequest(String codigoProducto, int cantidad) {
}
