package ec.edu.cafeteria.productos.dto;

import ec.edu.cafeteria.productos.entidad.CategoriaProducto;
import ec.edu.cafeteria.productos.entidad.EstadoProducto;
import ec.edu.cafeteria.productos.entidad.Producto;

import java.math.BigDecimal;

/**
 * Datos de un producto que se envían a la interfaz.
 *
 * @param codigo código único del producto
 * @param nombre nombre del producto
 * @param precio precio vigente del producto
 * @param estado disponibilidad del producto
 * @param categoria categoría del producto: ALIMENTO o BEBIDA (CR-06)
 * @version 1.1
 * @since 1.0.0
 */
public record ProductoResponse(String codigo, String nombre, BigDecimal precio,
                               EstadoProducto estado, CategoriaProducto categoria) {

    /**
     * Convierte una entidad {@link Producto} en su respuesta.
     *
     * @param producto producto a convertir
     * @return respuesta con los datos del producto
     * @version 1.1
     * @since 1.0.0
     */
    public static ProductoResponse desde(Producto producto) {
        return new ProductoResponse(producto.getCodigo(), producto.getNombre(),
                producto.getPrecio(), producto.getEstado(), producto.getCategoria());
    }
}
