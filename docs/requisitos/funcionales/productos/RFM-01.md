# RFM-01 — Consultar menú de la cafetería

## Descripción

**Como** cliente de la cafetería,  
**quiero** consultar los productos disponibles, su categoría y sus precios,  
**para** conocer las opciones antes de realizar un pedido.

## Prioridad

Alta

## Versión

v1.2

## Trazabilidad

- Origen: RU-01
- Issue: #2
- Pull Request: #8
- Solicitud de cambio: CR-06 (Issue #67)
- Casos de prueba: CPM-02

## Criterios de aceptación

- [ ] El sistema muestra todos los productos marcados como "Disponible".
- [ ] Cada producto muestra su nombre, su categoría (Alimento o Bebida) y su precio.
- [ ] Los productos no disponibles no se muestran en el menú para evitar confusión con el cliente.
- [ ] El menú muestra información actualizada.

## Reglas de negocio relacionadas

- RN-NEG-02: Solo los productos marcados como disponibles pueden incluirse en nuevos pedidos.
- Los productos no disponibles no pueden agregarse a nuevos pedidos.

## Observaciones

- Las reglas de negocio incluidas en el análisis se relacionan con el requisito porque el mismo requisito es un tipo de precondición para que las reglas se cumplan. Por ejemplo, para que el cliente pueda incluir un producto disponible en un pedido (RN-NEG-02), es necesario que sepa cuáles productos son, efectivamente, disponibles, y eso lo hace consultando el menú.