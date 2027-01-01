# RFM-02 — Registrar productos en el menú

## Descripción

**Como** personal de la cafetería,  
**quiero** registrar productos en el menú, su categoría, sus precios y su disponibilidad,  
**para** que los clientes puedan verlos y agregarlos a sus pedidos.

## Prioridad

Alta

## Versión

v1.1

## Trazabilidad

- Origen: RU-06
- Issue: #2
- Pull Request: #8
- Solicitud de cambio: CR-06 (Issue #67)
- Casos de prueba: CPM-01

## Criterios de aceptación

- [ ] El sistema permite añadir el nombre, la categoría, el precio y el estado de un producto.
- [ ] La categoría es obligatoria y solo puede ser "Alimento" o "Bebida".
- [ ] La categoría no se puede modificar después del registro.
- [ ] El precio de un producto deber ser un número mayor a 0.
- [ ] Un producto solo puede tener estado "Disponible" o "No disponible".
- [ ] Un producto nace con estado "Disponible" a menos que el usuario indique lo contrario.
- [ ] El sistema no permite registrar dos productos con el mismo nombre.
- [ ] Si el producto se ha registrado correctamente, el sistema muestra un mensaje de éxito y el producto aparece en el menú.

## Reglas de negocio relacionadas

- RN-02: El sistema debe exponer los productos y sus precios.
- Solo el personal de la cafetería puede registrar productos en el menú.
- Todo producto nuevo debe tener un precio asignado para poder ser guardado.
- Cada producto tiene un código único que no se puede modificar.
- Cada producto pertenece a una categoría, Alimento o Bebida, que permite reconocer un combo (RN-NEG-11) y agrupar el reporte de ventas (RN-NEG-18).

## Observaciones

- La categoría es inmutable, igual que el nombre, para que un producto vendido conserve la categoría con la que se vendió (CR-06).
- Los productos registrados con el Release 1.0 reciben su categoría en la migración `V3__migrar_categoria_producto.sql`.