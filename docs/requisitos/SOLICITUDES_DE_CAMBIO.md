# Solicitudes de Cambio

**Versión:** v1.0 <br>
**Autor:** Equipo 6 <br>

El presente documento registra y organiza las solicitudes de cambio del sistema de gestión de pedidos de la cafetería universitaria. Su objetivo es mantener la trazabilidad entre las necesidades identificadas, los requisitos modificados o incorporados, las reglas y procesos afectados, y las solicitudes formalizadas, además de establecer el alcance y las restricciones que deben cumplirse en su implementación.

## Tabla de Contenidos

- [Solicitudes de Cambio](#solicitudes-de-cambio)
  - [Tabla de Contenidos](#tabla-de-contenidos)
  - [Contexto](#contexto)
  - [Solicitudes de Cambio](#solicitudes-de-cambio-1)
  - [Requisitos de Negocio](#requisitos-de-negocio)
    - [Requisitos de Negocio Modificados](#requisitos-de-negocio-modificados)
    - [Requisitos de Negocio Nuevos](#requisitos-de-negocio-nuevos)
  - [Requisitos de Usuario](#requisitos-de-usuario)
    - [Requisitos de Usuario Modificados](#requisitos-de-usuario-modificados)
    - [Requisitos de Usuario Nuevos](#requisitos-de-usuario-nuevos)
  - [Reglas de Negocio](#reglas-de-negocio)
    - [Reglas de Negocio Modificadas](#reglas-de-negocio-modificadas)
    - [Reglas de Negocio Nuevas](#reglas-de-negocio-nuevas)
  - [Procesos de Negocio](#procesos-de-negocio)
    - [Procesos de Negocio Modificados](#procesos-de-negocio-modificados)
      - [PN-01 — Registro de un Pedido](#pn-01--registro-de-un-pedido)
      - [PN-02 — Preparación y Entrega de un Pedido](#pn-02--preparación-y-entrega-de-un-pedido)
    - [Procesos de Negocio Nuevos](#procesos-de-negocio-nuevos)
      - [PN-03 — Registro de un cliente](#pn-03--registro-de-un-cliente)
      - [PN-04 — Cancelación de un pedido](#pn-04--cancelación-de-un-pedido)
      - [PN-05 — Cierre de la jornada](#pn-05--cierre-de-la-jornada)
      - [PN-06 — Repetición de un pedido](#pn-06--repetición-de-un-pedido)
  - [Alcance y Restricciones](#alcance-y-restricciones)
  - [Solicitudes de Cambio Formalizadas](#solicitudes-de-cambio-formalizadas)
    - [Matriz de Solicitudes de Cambio](#matriz-de-solicitudes-de-cambio)
    - [Grafo de Dependencias Entre Solicitudes de Cambio](#grafo-de-dependencias-entre-solicitudes-de-cambio)

## Contexto

El Release 1.0 permite a los estudiantes y docentes consultar el menú, registrar pedidos con un código de retiro y seguir su estado hasta la entrega. Durante su uso, la cafetería detectó situaciones que afectan la gestión operativa y comercial: algunos pedidos no son retirados y quedan abiertos indefinidamente, los clientes frecuentes deben seleccionar nuevamente sus productos habituales, el personal no puede cancelar un pedido ni registrar el motivo cuando un producto se agota durante la preparación, y existen errores de digitación que permiten cantidades excesivas.

Además, los datos incorrectos dificultan identificar al titular de cada pedido y la administración requiere incentivar las compras mediante descuentos y disponer de información sobre las ventas diarias y de períodos más largos. Por ello, la cafetería solicita el Release 2.0 del sistema, que incorpora el registro validado de clientes, límites de compra, descuentos, cancelación de pedidos por el personal, registro de pedidos no retirados, repetición de pedidos y reportes de ventas. Las modificaciones se analizan y implementan sobre las funcionalidades vigentes del Release 1.0, conservando las reglas que no se modifican expresamente.

## Solicitudes de Cambio

* SC-01 — Se limitan las cantidades por producto y por pedido; agregar un producto ya seleccionado suma la cantidad en la misma línea (ver RN-NEG-01 modificada).
* SC-02 — El importe del pedido se desglosa en subtotal, descuento e importe a pagar (ver RN-NEG-03 modificada y RN-NEG-11).
* SC-03 — El ciclo de vida del pedido incorpora los estados Cancelado y No retirado (ver RN-NEG-06 modificada).
* SC-04 — El cliente se registra con datos validados e indica si es estudiante o docente. Solo un cliente registrado puede confirmar pedidos. 
* SC-05 — Se incorporan descuentos automáticos por tipo de cliente y por combo. Cupones y otras promociones siguen fuera de alcance. 

## Requisitos de Negocio

### Requisitos de Negocio Modificados

Ningún requisito de negocio del release v1.0.0 se ha modificado explícitamente.

### Requisitos de Negocio Nuevos

* RN-05 — Reducir la pérdida de productos preparados por pedidos anulados tarde o no retirados.
* RN-06 — Mejorar la calidad de los datos de los clientes para identificar sin ambigüedad al titular de cada pedido.
* RN-07 — Incentivar las compras de los estudiantes y de combos mediante descuentos.
* RN-08 — Disponer de información de ventas diaria y por período para la toma de decisiones de la cafetería.

## Requisitos de Usuario

### Requisitos de Usuario Modificados

Ningún requisito de usuario del release v1.0.0 se ha modificado explícitamente.

### Requisitos de Usuario Nuevos

* RU-08 — El cliente necesita registrarse con sus datos personales e indicar si es estudiante o docente.
* RU-09 — El personal necesita un reporte de ventas de un período, por categoría de producto y por tipo de cliente, que muestre los descuentos otorgados.
* RU-10 — El cliente necesita repetir un pedido que ya retiró, sin volver a seleccionar cada producto.
* RU-11 — El personal necesita cancelar un pedido indicando el motivo, por ejemplo, un producto agotado.
* RU-12 — El personal necesita registrar como no retirados los pedidos listos que el cliente no retiró al cierre de la jornada.
* RU-13 — El personal necesita consultar un resumen de las ventas de un día determinado.

## Reglas de Negocio

### Reglas de Negocio Modificadas

* RN-NEG-01 — Un pedido debe incluir al menos un producto. La cantidad de cada producto es un número entero entre 1 y 10, y el pedido no puede superar 20 unidades en total. Si el cliente agrega un producto que ya está en su selección, la cantidad se suma a la existente y el resultado debe respetar estos límites.
* RN-NEG-03 — El subtotal de un pedido es la suma del precio vigente de cada producto multiplicado por su cantidad. El importe a pagar es el subtotal menos el descuento que corresponda según RN-NEG-11.
* RN-NEG-06 — Un pedido confirmado inicia en estado Pendiente y puede avanzar a En preparación, Listo para retirar y Entregado, en ese orden. Puede pasar a Cancelado según RN-NEG-14 y a No retirado según RN-NEG-15. Entregado, Cancelado y No retirado son estados finales: el pedido ya no admite cambios.

### Reglas de Negocio Nuevas

* RN-NEG-08 — Registro obligatorio. Solo un cliente registrado puede confirmar pedidos. Dos clientes no pueden tener la misma cédula ni el mismo correo institucional.
* RN-NEG-09 — Cédula válida. Tiene exactamente 10 dígitos. Los dos primeros son un código de provincia entre 01 y 24, o 30 para ecuatorianos registrados en el exterior. El tercer dígito es menor que 6. El décimo dígito coincide con el verificador del algoritmo módulo 10: se multiplican los nueve primeros dígitos por 2, 1, 2, 1, 2, 1, 2, 1, 2; a cada producto mayor que 9 se le resta 9; se suman los resultados; el verificador es 10 menos el residuo de dividir la suma para 10, o 0 si el residuo es 0.
* RN-NEG-10 — Datos personales válidos. Nombres y apellidos son obligatorios, tienen entre 2 y 40 caracteres y contienen solo letras (incluidas tildes y ñ) y espacios. El celular tiene exactamente 10 dígitos y empieza con 09. El correo institucional tiene la forma usuario@universidad.edu.ec, donde el usuario tiene entre 3 y 30 caracteres entre letras, dígitos, punto o guion bajo.
* RN-NEG-11 — Descuentos. Un estudiante recibe 10 % de descuento cuando el subtotal es igual o mayor que $5,00. Cualquier cliente recibe 5 % de descuento cuando el pedido incluye al menos un alimento y al menos una bebida (combo). Los descuentos no se acumulan: si corresponden ambos, se aplica solo el mayor. El descuento se calcula sobre el subtotal.
* RN-NEG-12 — Montos. Todos los montos se expresan en dólares con dos decimales. El descuento se redondea al centavo más cercano; un valor exactamente a medio centavo se redondea hacia arriba.
* RN-NEG-13 — Pedidos activos. Un pedido está activo si su estado es Pendiente, En preparación o Listo para retirar. Un cliente puede tener como máximo 2 pedidos activos; con 2 activos no puede confirmar uno nuevo.
* RN-NEG-14 — Cancelación. Solo el personal puede cancelar un pedido, y solo si está Pendiente o En preparación. Debe registrar un motivo de entre 10 y 150 caracteres.
* RN-NEG-15 — Pedido no retirado. Al cierre de la jornada, el personal puede registrar como No retirado un pedido que está Listo para retirar.
* RN-NEG-16 — Repetir pedido. El cliente solo puede repetir un pedido propio en estado Entregado. La nueva selección copia los productos y cantidades del original con el precio vigente del menú. Los productos que ya no están disponibles se omiten y se informa cuáles; si ninguno está disponible, no se genera la selección. La selección se confirma como un pedido nuevo y cumple todas sus reglas. 
* RN-NEG-17 — Resumen diario de ventas. Para una fecha dada, considera los pedidos registrados ese día y muestra: número de pedidos entregados, total vendido (suma del importe a pagar de los entregados), número de pedidos cancelados, número de no retirados y los tres productos con más unidades vendidas en pedidos entregados. Los empates en unidades se ordenan alfabéticamente por nombre; si se vendieron menos de tres productos distintos, se muestran los que existan.
* RN-NEG-18 — Reporte de ventas por período. La fecha inicial no puede ser posterior a la final y el período abarca como máximo 31 días, contando ambas fechas. Considera los pedidos Entregados registrados en el período y muestra: por categoría (Alimento, Bebida), unidades vendidas e importe antes de descuentos; por tipo de cliente (Estudiante, Docente), número de pedidos, subtotal, descuentos otorgados e importe a pagar; y los totales del período. 

## Procesos de Negocio

### Procesos de Negocio Modificados

#### PN-01 — Registro de un Pedido

Propósito: Registrar los productos solicitados por un cliente y generar la información necesaria para su seguimiento y retiro.

1. El cliente registrado se identifica y consulta el menú y sus precios.
2. Selecciona productos y cantidades; si agrega un producto ya seleccionado, la cantidad se suma.
3. La cafetería verifica la disponibilidad de los productos, los límites de cantidad y el número de pedidos activos del cliente.
4. Se calculan el subtotal, el descuento aplicable y el importe a pagar.
5. El cliente revisa el resumen y confirma el pedido.
6. Se registra el pedido en estado Pendiente, con el precio de cada producto, y se genera un código único de retiro.
7. El cliente recibe el resumen y el código del pedido.
8. Si el cliente o la selección no cumplen las reglas, se informa el motivo y el pedido no se confirma.

#### PN-02 — Preparación y Entrega de un Pedido

1. El personal consulta los pedidos Pendientes.
2. Selecciona un pedido para iniciar su preparación y registra el cambio de estado.
3. Si un producto se agota durante la preparación, el personal cancela el pedido según PN-04.
4. Cuando termina la preparación, marca el pedido como Listo para retirar.
5. El cliente presenta su código de retiro.
6. El personal verifica el código y registra el pedido como Entregado.

### Procesos de Negocio Nuevos

#### PN-03 — Registro de un cliente

1. La persona ingresa cédula, nombres, apellidos, celular, correo institucional y tipo de cliente (estudiante o docente).
2. El sistema valida cada dato y verifica que la cédula y el correo no estén registrados.
3. Si todos los datos son válidos, se registra al cliente y se le asigna un código.
4. Si algún dato no es válido, se informa cuál y por qué, y el cliente no se registra.

#### PN-04 — Cancelación de un pedido

1. El personal selecciona un pedido Pendiente o En preparación e ingresa el motivo de la cancelación.
2. El sistema verifica el estado del pedido y la longitud del motivo.
3. Se registra el pedido como Cancelado, con la fecha, la hora, el integrante del personal que lo canceló y el motivo.
4. Si no se cumplen las condiciones, se informa el motivo del rechazo y el pedido conserva su estado.

#### PN-05 — Cierre de la jornada

1. Al terminar la atención, el personal consulta los pedidos del día que siguen Listos para retirar.
2. Registra como No retirado cada pedido que el cliente no retiró.
3. Consulta el resumen de ventas de la fecha.

#### PN-06 — Repetición de un pedido

1. El cliente consulta sus pedidos Entregados y elige uno para repetirlo.
2. El sistema arma una nueva selección con los mismos productos y cantidades, al precio vigente del menú.
3. Si algún producto ya no está disponible, se omite y se informa cuál; si ninguno lo está, no se arma la selección.
4. El cliente puede ajustar la selección y continúa con PN-01 desde el paso 3.

## Alcance y Restricciones

* La información de clientes, productos y pedidos debe persistir entre ejecuciones.
* Los datos registrados con el Release 1.0 deben conservarse. El equipo debe definir y documentar cómo se completan los datos nuevos (categoría de los productos, tipo de cliente) en los registros existentes.
* El pago sigue siendo presencial al retirar el pedido, fuera de la aplicación; por eso la cancelación no implica reembolsos.
* El registro de pedidos No retirados lo hace el personal; no se requiere un cierre automático de la jornada.
* Los reportes se muestran en pantalla; no se requiere exportarlos a PDF ni a hojas de cálculo.
* Siguen fuera de alcance: pago electrónico, notificaciones por correo o mensajería, integración con impresoras o lectores de códigos, pedidos programados, inventario de ingredientes, reembolsos, cupones y cualquier promoción distinta de RN-NEG-11.
* El sistema debe permitir demostrar los procesos y las reglas de negocio de ambas versiones.

## Solicitudes de Cambio Formalizadas

### Matriz de Solicitudes de Cambio

| CR | Origen | Versión Afectada | Estado | 
| --- | --- | --- | --- |
| [CR-01 — Cantidades de Productos](./solicitudes-cambio/CR-01.md) | SC-01 | v1.0.0 | Aprobado |
| [CR-02 — Desglose de Importe](./solicitudes-cambio/CR-02.md) | SC-02 | v1.0.0 | Aprobado |
| [CR-03 — Estados Cancelado y No retirado](./solicitudes-cambio/CR-03.md) | SC-03, RU-11, RU-12 | v1.0.0 | Aprobado |
| [CR-04 — Datos válidos](./solicitudes-cambio/CR-04.md) | SC-04, RU-08 | v1.0.0 | Aprobado |
| [CR-05 — Descuentos por Tipo de Cliente y Combo](./solicitudes-cambio/CR-05.md) | SC-05 | v1.0.0 | Aprobado |
| [CR-06 — Categorías de Productos](./solicitudes-cambio/CR-06.md) | Equipo 6 | v1.0.0 | Aprobado |
| [CR-07 — Reporte por Periodo](./solicitudes-cambio/CR-07.md) | RU-09 | v1.0.0 | Aprobado |
| [CR-08 — Repetir Pedido](./solicitudes-cambio/CR-08.md) | RU-10 | v1.0.0 | Aprobado |
| [CR-09 — Reporte Diario](./solicitudes-cambio/CR-09.md) | RU-13 | v1.0.0 | Aprobado |

### Grafo de Dependencias Entre Solicitudes de Cambio

```mermaid
graph BT
    E[CR-05] --> B[CR-02]
    E[CR-05] --> D[CR-04]
    E[CR-05] --> F[CR-06]

    G[CR-07] --> B[CR-02]
    G[CR-07] --> C[CR-03]
    G[CR-07] --> D[CR-04]
    G[CR-07] --> E[CR-05]
    G[CR-07] --> F[CR-06]

    H[CR-08] --> A[CR-01]
    H[CR-08] --> B[CR-02]
    H[CR-08] --> C[CR-03]
    H[CR-08] --> E[CR-05]
    
    I[CR-09] --> B[CR-02]
    I[CR-09] --> C[CR-03]
    I[CR-09] --> E[CR-05]
```