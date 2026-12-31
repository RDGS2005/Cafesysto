# CR-01 — Cupones de Descuento

## Descripción

Se agregan cupones de descuento para aplicar en los pedidos y reducir el precio

## Trazabilidad

- Origen: SC-10
- Fecha de Solicitud: 15/12/2026
- Versión Afectada: v1.0.0

## Clasificación

[X] Mejora (feature) <br>
[ ] Arreglo (fix) <br>
[ ] Otro (chore) <br>

## Prioridad

[ ] Urgente <br>
[X] Deseable <br>
[ ] Opcional <br>

## Estado

[X] Pendiente de Análisis <br>
[ ] En Análisis <br>
[ ] Aprobado <br>
[ ] Rechazado <br>
[ ] Aplazado <br>
[ ] Implementado <br>

## Reglas de negocio relacionadas

- RN-NEG-11: Descuentos. Un estudiante recibe 10 % de descuento cuando el subtotal es igual o mayor que $5,00. Cualquier cliente recibe 5 % de descuento cuando el pedido incluye al menos un alimento y al menos una bebida (combo). Los descuentos no se acumulan: si corresponden ambos, se aplica solo el mayor. El descuento se calcula sobre el subtotal. 

## Análisis

### Items de Configuración Afectados

| Tipo | ID/Nombre | Versión | Cambio |
| --- | --- | --- | --- |
| Historia de Usuario | RFP-01 | 1.1 | Ajustar los criterios de aceptación para incluir el uso de cupones de descuento |
| Historia de Usuario | RFP-02 | 1.2 | Mostrar el importe antes y después de aplicar el descuento correspondiente |
| Regla de Negocio | RN-NEG-11 | 1.1 | Incorporar los descuentos para estudiantes, combos y cupones, sin acumulación |
| Diagrama de Clases | DCP | 1.2 | Incorporar el modelo de cupones y los métodos de aplicación y cálculo de descuentos |
| Clase | Pedido.java | 1.1 | Registrar el descuento aplicado y recalcular el importe total |
| Método | Pedido.calcularTotal | 1.1 | Aplicar el descuento al subtotal y actualizar el importe final |
| Clase | PedidoController.java | 1.1 | Agregar endpoints para generar cupones y aplicar un cupón al pedido |
| Clase | PedidoService.java | 1.1 | Agregar la validación y aplicación de cupones y calcular los descuentos vigentes |
| Método | PedidoService.calcularImporteTotal | 1.1 | Aplicar el descuento por cupón, estudiante o combo sin acumularlos |
| DTO | SeleccionPedidoRequest.java | 1.1 | Permitir el envío opcional del código de cupón |
| DTO | TotalPedidoResponse.java | 1.1 | Incluir el subtotal, el descuento aplicado y el importe final |
| Script SQL | V1__crear_esquema.sql | 1.1 | Agregar la estructura de persistencia necesaria para los cupones y su uso |
| Interfaz de Usuario | Pedido cliente | 1.1 | Permitir ingresar el código de cupón y mostrar el descuento y el total actualizado |
| Caso de Prueba | CPP-02 | 1.1 | Verificar descuentos de estudiante, combo, cupón y la regla de no acumulación |

### Items de Configuración a Crear

| Tipo | Nombre propuesto | Descripción |
| --- | --- | --- |
| Historia de Usuario | RFP-06 — Generar cupones de descuento como personal | Permitir que el personal genere cupones de descuento |
| Historia de Usuario | RFP-07 — Aplicar cupones de descuento como cliente | Permitir que el cliente aplique un cupón a su pedido |
| Clase | Cupon.java | Entidad con código, porcentaje o valor de descuento, vigencia y estado de uso |
| Clase | CuponService.java | Servicio para generar, validar y aplicar cupones |
| Método | CuponService.generarCupon | Crea un cupón válido y asigna su código único |
| Método | CuponService.validarCupon | Comprueba que el código exista, esté vigente y no haya sido utilizado |
| Método | CuponService.aplicarCupon | Aplica el descuento permitido al subtotal del pedido |
| Clase | CuponRepository.java | Repositorio JPA para consultar, crear y actualizar cupones |
| DTO | GenerarCuponRequest.java | Datos necesarios para solicitar la creación de un cupón |
| DTO | CuponResponse.java | Datos públicos del cupón generado y su descuento |
| DTO | AplicarCuponRequest.java | Código de cupón que el cliente desea aplicar |
| Tabla SQL | cupon | Tabla para persistir códigos, descuentos, vigencias y estados de uso |
| Tabla SQL | uso_cupon | Tabla opcional para registrar cupones utilizados y su relación con el pedido |
| Interfaz de Usuario | personal-cupones.js | Funcionalidad del personal para generar cupones |

### Plan de Pruebas

| Regla de Negocio | Entradas | Resultado Esperado |
| --- | --- | --- |
| RN-NEG-11 — Descuento de estudiante | Cliente estudiante; subtotal igual a $5,00 | Se aplica el descuento del 10 % y el importe final es $4,50 |
| RN-NEG-11 — Descuento de estudiante | Cliente estudiante; subtotal menor a $5,00 | No se aplica el descuento de estudiante; el importe permanece igual al subtotal |
| RN-NEG-11 — Descuento por combo | Pedido con al menos un alimento y al menos una bebida | Se aplica el descuento del 5 % al subtotal |
| RN-NEG-11 — Mayor descuento sin acumulación | Cliente estudiante con subtotal igual o mayor a $5,00 y pedido con alimento y bebida | Se aplica solo el descuento mayor correspondiente al estudiante (10 %); no se acumula el descuento de combo |
| RN-NEG-11 — Aplicación sobre el subtotal | Pedido con subtotal $10,00 y descuento aplicable del 10 % | El importe final es $9,00 cuando el total ya incluye el estudiante o $9,50 cuando aplica el combo |
| RN-NEG-11 — Cupón válido | Código de cupón existente, vigente y no utilizado; subtotal válido | El cupón se acepta y el descuento configurado se aplica una sola vez |
| RN-NEG-11 — Cupón inválido | Código inexistente o con formato incorrecto | El sistema rechaza el cupón e informa que no es válido; el importe no cambia |
| RN-NEG-11 — Cupón vencido | Código existente cuya fecha de vigencia ya terminó | El sistema rechaza el cupón e informa que está vencido; el importe no cambia |
| RN-NEG-11 — Cupón utilizado | Código válido previamente aplicado a otro pedido | El sistema rechaza el cupón e impide su reutilización |
| RN-NEG-11 — Cupón y descuentos automáticos | Cupón válido aplicado a un pedido que también califica para descuento de estudiante o combo | Se selecciona y aplica solo el mayor descuento elegible; no se acumulan descuentos |

### Plan de Implementación

1. **Actualización de requisitos y diseño**
   - Modificar RFP-01 y RFP-02 para incorporar cupones y descuentos.
   - Crear RFP-06 para la generación de cupones por el personal.
   - Crear RFP-07 para la aplicación de cupones por el cliente.
   - Actualizar RN-NEG-11 y el diagrama de clases DCP.

2. **Implementación de persistencia**
   - Crear las tablas `cupon` y, si se requiere historial, `uso_cupon`.
   - Crear `Cupon.java` y `CuponRepository.java`.
   - Agregar restricciones para código único, vigencia, descuento válido y estado de uso.

3. **Implementación de lógica de negocio**
   - Crear `CuponService.java` con los métodos de generación, validación y aplicación.
   - Actualizar `PedidoService.calcularImporteTotal` y `Pedido.calcularTotal`.
   - Implementar la regla que selecciona el mayor descuento sin acumular descuentos.
   - Registrar el descuento aplicado y el importe final del pedido.

4. **Implementación de API**
   - Agregar el endpoint de generación de cupones para personal.
   - Agregar el endpoint de aplicación o validación de cupones para cliente.
   - Actualizar los DTO de selección y respuesta del total.

5. **Implementación de interfaz**
   - Agregar al personal la funcionalidad para generar cupones.
   - Agregar al cliente el campo para ingresar el código de cupón.
   - Mostrar el subtotal, el descuento aplicado y el importe final.

6. **Pruebas y validación**
   - Crear los casos de prueba para generación y aplicación de cupones.
   - Ejecutar las pruebas de descuento de estudiante, combo, cupón válido e inválido.
   - Verificar cupón vencido, cupón utilizado y la ausencia de acumulación.
   - Ejecutar las pruebas automatizadas existentes para comprobar que no existan regresiones.

7. **Documentación y entrega**
   - Actualizar el índice de requisitos y la matriz de trazabilidad.
   - Actualizar el índice de pruebas y los casos asociados.
   - Revisar el diagrama de clases y el script de base de datos.

### Esfuerzo estimado

10 horas

### Observaciones

- Espacio para aclaraciones o decisiones de análisis.