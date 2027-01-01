# Plan de Pruebas

| ID | CR | Regla de negocio | Entradas | Resultado esperado | Resultado de ejecución |
| --- | --- | --- | --- | --- | --- |
| CP-001 | CR-01 | RN-NEG-01 — Límite inferior por producto | Café Latte con cantidad 0 y con cantidad 1 | Se rechaza 0 y se informa el rango permitido; se agrega 1 | Pendiente de ejecución |
| CP-002 | CR-01 | RN-NEG-01 — Límite superior por producto | Café Latte con cantidad 10 y con cantidad 11 | Se agrega 10; se rechaza 11 y se informa que el máximo es 10 | Pendiente de ejecución |
| CP-003 | CR-01 | RN-NEG-01 — Cantidad no válida | Cantidad -1, `2.5`, `"dos"` y sin cantidad | Se rechazan y se informa que la cantidad debe ser un entero entre 1 y 10 | Pendiente de ejecución |
| CP-004 | CR-01 | RN-NEG-01 — Límite del pedido | Café Latte 10 + Huevo frito 10 (20 unidades) | Se acepta y el pedido se registra | Pendiente de ejecución |
| CP-005 | CR-01 | RN-NEG-01 — Exceso del pedido | Café Latte 10 + Huevo frito 5 + Cheesecake 6 (21 unidades) | Se rechaza, se informa que el máximo es 20 y el pedido no se registra | Pendiente de ejecución |
| CP-006 | CR-01 | RN-NEG-01 — Suma dentro del límite | Agregar Café Latte 6 y luego Café Latte 4 | La selección tiene una sola línea de Café Latte con 10 | Pendiente de ejecución |
| CP-007 | CR-01 | RN-NEG-01 — Suma fuera del límite | Agregar Café Latte 6 y luego Café Latte 5 | Se rechaza la segunda acción, se informa el motivo y la línea conserva 6 | Pendiente de ejecución |
| CP-008 | CR-01 | RN-NEG-01 — Suma que excede el pedido | Selección con 19 unidades; agregar un producto nuevo con 2 | Se rechaza y la selección conserva las 19 unidades | Pendiente de ejecución |
| CP-009 | CR-01 | RN-NEG-01 — Líneas repetidas en la API | `items` con Café Latte 6 y Café Latte 4; luego con Café Latte 6 y Café Latte 5 | El primero se registra con una línea de 10; el segundo se rechaza | Pendiente de ejecución |
| CP-010 | CR-01 | RN-NEG-01 — Importe previo fuera de límite | Calcular el importe de una selección de 21 unidades | Se rechaza igual que en la confirmación | Pendiente de ejecución |
| CP-011 | CR-01 | RN-NEG-01 — Pedido vacío | Confirmar sin productos | Se rechaza y se informa que el pedido debe tener al menos un producto | Pendiente de ejecución |
| CP-012 | CR-01 | RN-NEG-02 — Disponibilidad | Producto disponible; producto no disponible; selección con uno de cada tipo | Se agrega el disponible; el no disponible no se puede agregar y el pedido no se registra | Pendiente de ejecución |
| CP-013 | CR-01 | Conservación de datos del Release 1.0 | Base con un pedido de 15 unidades de un producto y otro de 30 unidades en total; aplicar la migración | La migración se aplica, ambos pedidos se conservan sin cambios y pueden consultarse, avanzar y entregarse | Pendiente de ejecución |
| CP-014 | CR-01 | Regresión — Precio registrado | Confirmar un pedido válido y luego cambiar el precio del producto | El pedido conserva el precio con el que se confirmó (RN-NEG-04) | Pendiente de ejecución |
| CP-015 | CR-02 | RN-NEG-03 — Subtotal | 2 unidades de 1,75 y 1 unidad de 1,25; sin descuento | Subtotal 4,75; descuento 0,00; importe a pagar 4,75 | Pendiente de ejecución |
| CP-016 | CR-02 | RN-NEG-03 — Importe a pagar | Subtotal 10,00; descuento 1,00 | El importe a pagar es 9,00 | Pendiente de ejecución |
| CP-017 | CR-02 | RN-NEG-03 — Retirar un producto | Pedido en curso de 4,75; se retira el producto de 1,25 | Subtotal 3,50; el desglose se vuelve a calcular | Pendiente de ejecución |
| CP-018 | CR-02 | RN-NEG-03 — Pedido en curso vacío | Sin productos | Los tres montos son 0,00 y no se puede confirmar | Pendiente de ejecución |
| CP-019 | CR-02 | RN-NEG-03 — Límites del descuento | Subtotal 5,00; descuentos 0,00 y 5,00 | Se aceptan; el importe a pagar es 5,00 y 0,00 | Pendiente de ejecución |
| CP-020 | CR-02 | RN-NEG-03 — Descuento fuera de límites | Subtotal 5,00; descuentos -0,01 y 5,01 | Se rechazan y el pedido no cambia | Pendiente de ejecución |
| CP-021 | CR-02 | RN-NEG-03 — Cambio de detalles con descuento | Pedido de 4,75 con descuento 0,24; se agrega un producto de 2,00 | Subtotal 6,75; el descuento vuelve a 0,00 hasta que se registre de nuevo | Pendiente de ejecución |
| CP-022 | CR-02 | RN-NEG-12 — Redondeo, medio centavo | Subtotal 2,50; descuento calculado 0,125 | Descuento 0,13; importe a pagar 2,37 | Pendiente de ejecución |
| CP-023 | CR-02 | RN-NEG-12 — Redondeo, debajo de medio centavo | Subtotal 2,50; descuento calculado 0,124 | Descuento 0,12; importe a pagar 2,38 | Pendiente de ejecución |
| CP-024 | CR-02 | RN-NEG-12 — Redondeo, encima de medio centavo | Subtotal 2,50; descuento calculado 0,126 | Descuento 0,13; importe a pagar 2,37 | Pendiente de ejecución |
| CP-025 | CR-02 | RN-NEG-12 — Dos decimales | Subtotal 5,00; descuento 0,50 | La interfaz muestra $5,00, $0,50 y $4,50, sin omitir los ceros | Pendiente de ejecución |
| CP-026 | CR-02 | RN-NEG-03 — Importe previo y confirmación | La misma selección, primero en el importe previo y luego confirmada, sin cambios de precio | Los tres montos coinciden | Pendiente de ejecución |
| CP-027 | CR-02 | RN-NEG-03 — Cambio de precio antes de confirmar | Importe previo de 4,75; el producto de 1,75 pasa a 2,25 y luego se confirma | El pedido se registra con subtotal 5,75, calculado con el precio vigente | Pendiente de ejecución |
| CP-028 | CR-02 | RN-NEG-03 y RN-NEG-04 — Cambio de precio después de confirmar | Pedido confirmado de 4,75; el producto de 1,75 pasa a 2,25 | El pedido conserva sus tres montos | Pendiente de ejecución |
| CP-029 | CR-02 | RN-NEG-03 — Pedido con descuento en la base de datos | Guardar un pedido con dos detalles, subtotal 4,75 y descuento 0,24 | Después de reiniciar la aplicación, el pedido conserva 4,75, 0,24 y 4,51 | Pendiente de ejecución |
| CP-030 | CR-02 | RN-NEG-03 — Descuento mayor que un detalle | Guardar un pedido con detalles de 0,25 y 50,00 y descuento 5,03 | Se guarda con subtotal 50,25 e importe a pagar 45,22 | Pendiente de ejecución |
| CP-031 | CR-02 | RN-NEG-03 — Montos inconsistentes en la base de datos | Subtotal distinto de la suma de los detalles; total distinto de subtotal menos descuento | La base de datos rechaza el pedido | Pendiente de ejecución |
| CP-032 | CR-02 | RN-NEG-03 — Vista del cliente | Pedido en curso y pedido confirmado | Ambos muestran el subtotal, el descuento y el importe a pagar | Pendiente de ejecución |
| CP-033 | CR-02 | RN-NEG-03 — Vista del personal | Pedido en el tablero y pedido entregado | La tarjeta y el resumen de la entrega muestran los mismos tres montos que ve el cliente | Pendiente de ejecución |
| CP-034 | CR-02 | Conservación de datos del Release 1.0 | Base con pedidos en todos los estados; aplicar la migración | Cada pedido queda con subtotal igual a su total anterior y descuento 0,00; conserva su código, estado, fecha y detalles | Pendiente de ejecución |
| CP-035 | CR-02 | Regresión — Avance y entrega | Avanzar un pedido desde Pendiente hasta Entregado | El flujo funciona igual y los montos no cambian | Pendiente de ejecución |
| CP-036 | CR-03 | RN-NEG-06 — Estado inicial | Cliente confirma un pedido válido | El pedido se registra en Pendiente | Pendiente de ejecución |
| CP-037 | CR-03 | RN-NEG-06 — Avance en orden | Pedido Pendiente; avanzar, avanzar y entregar con el código correcto | Pasa a En preparación, Listo para retirar y Entregado, en ese orden | Pendiente de ejecución |
| CP-038 | CR-03 | RN-NEG-06 — Transiciones no permitidas | Cada par de estados que no consta en la tabla de transiciones, incluido el mismo estado | Se rechaza y el pedido conserva su estado | Pendiente de ejecución |
| CP-039 | CR-03 | RN-NEG-06 — Estado final Entregado | Pedido Entregado; intentar avanzar, entregar, cancelar y marcar como no retirado | Se rechazan las cuatro operaciones y sigue Entregado | Pendiente de ejecución |
| CP-040 | CR-03 | RN-NEG-06 — Estado final Cancelado | Pedido Cancelado; intentar avanzar, entregar, cancelar y marcar como no retirado | Se rechazan las cuatro operaciones; conserva su estado y la cancelación original | Pendiente de ejecución |
| CP-041 | CR-03 | RN-NEG-06 — Estado final No retirado | Pedido No retirado; intentar avanzar, entregar, cancelar y marcar como no retirado | Se rechazan las cuatro operaciones y sigue No retirado | Pendiente de ejecución |
| CP-042 | CR-03 | RN-NEG-06 — Validación en base de datos | `UPDATE` directo de un pedido de Listo para retirar a Cancelado | PostgreSQL rechaza la transición | Pendiente de ejecución |
| CP-043 | CR-03 | RN-NEG-14 — Cancelar Pendiente | Personal; pedido Pendiente; motivo «Producto agotado» | Pasa a Cancelado; se registran fecha, hora, personal y motivo | Pendiente de ejecución |
| CP-044 | CR-03 | RN-NEG-14 — Cancelar En preparación | Personal; pedido En preparación; motivo «Producto agotado» | Pasa a Cancelado; se registran fecha, hora, personal y motivo | Pendiente de ejecución |
| CP-045 | CR-03 | RN-NEG-14 — Cancelar Listo para retirar | Personal; pedido Listo para retirar; motivo válido | Se rechaza y el pedido sigue Listo para retirar | Pendiente de ejecución |
| CP-046 | CR-03 | RN-NEG-14 — Motivo bajo el mínimo | Motivo de 9 caracteres | Se rechaza, se informa la longitud permitida y el pedido conserva su estado | Pendiente de ejecución |
| CP-047 | CR-03 | RN-NEG-14 — Motivo en el mínimo | Motivos de 10 y 11 caracteres | Se cancela el pedido | Pendiente de ejecución |
| CP-048 | CR-03 | RN-NEG-14 — Motivo en el máximo | Motivos de 149 y 150 caracteres | Se cancela el pedido | Pendiente de ejecución |
| CP-049 | CR-03 | RN-NEG-14 — Motivo sobre el máximo | Motivo de 151 caracteres | Se rechaza, se informa la longitud permitida y el pedido conserva su estado | Pendiente de ejecución |
| CP-050 | CR-03 | RN-NEG-14 — Motivo ausente | Motivo nulo, vacío o de 10 espacios | Se rechaza y el pedido conserva su estado | Pendiente de ejecución |
| CP-051 | CR-03 | RN-NEG-14 — Espacios en los extremos | 9 caracteres útiles con espacios al inicio y al final | Se rechaza: los espacios de los extremos no cuentan | Pendiente de ejecución |
| CP-052 | CR-03 | RN-NEG-14 — Solo el personal cancela | Cliente (titular del pedido) y administrador; pedido Pendiente; motivo válido | Se deniega el acceso y el pedido sigue Pendiente | Pendiente de ejecución |
| CP-053 | CR-03 | RN-NEG-14 — Sin sesión | Solicitud sin autenticación | Se exige iniciar sesión y el pedido conserva su estado | Pendiente de ejecución |
| CP-054 | CR-03 | RN-NEG-14 — Pedido inexistente | Personal; código `PED-000000`; motivo válido | Se informa que el pedido no fue encontrado | Pendiente de ejecución |
| CP-055 | CR-03 | RN-NEG-15 — Registrar no retirado | Personal; pedido Listo para retirar | Pasa a No retirado y se registra el personal que lo procesó | Pendiente de ejecución |
| CP-056 | CR-03 | RN-NEG-15 — Estado incorrecto | Personal; pedido Pendiente y pedido En preparación | Se rechaza y cada pedido conserva su estado | Pendiente de ejecución |
| CP-057 | CR-03 | RN-NEG-15 — Pedido de una jornada anterior | Personal; pedido Listo para retirar registrado el día anterior | Pasa a No retirado | Pendiente de ejecución |
| CP-058 | CR-03 | RN-NEG-15 — Solo el personal registra | Cliente y administrador; pedido Listo para retirar | Se deniega el acceso y el pedido sigue Listo para retirar | Pendiente de ejecución |
| CP-059 | CR-03 | RN-NEG-15 — Pedido inexistente | Personal; código `PED-000000` | Se informa que el pedido no fue encontrado | Pendiente de ejecución |
| CP-060 | CR-03 | RN-NEG-06 — Tablero del personal | Un pedido en cada uno de los seis estados | El tablero muestra solo Pendiente, En preparación y Listo para retirar. Cancelar aparece en los dos primeros y No retirado solo en el último | Pendiente de ejecución |
| CP-061 | CR-03 | RN-NEG-06 — Consulta del cliente | Pedido propio Cancelado y pedido propio No retirado | Ve el estado de cada uno y, en el cancelado, el motivo | Pendiente de ejecución |
| CP-062 | CR-03 | RN-NEG-07 — Regresión de la entrega | Pedido Listo para retirar; código incorrecto y luego código correcto | El primero se rechaza; el segundo registra la entrega | Pendiente de ejecución |
| CP-063 | CR-03 | Conservación de datos del Release 1.0 | Base con pedidos en los cuatro estados originales; aplicar la migración | Los pedidos conservan sus datos y estado, y admiten las nuevas transiciones que les correspondan | Pendiente de ejecución |
| CP-064 | CR-04 | RN-NEG-08 — Registro de estudiante | Datos válidos; tipo Estudiante | Se registra el cliente con tipo Estudiante y se le asigna un código | Pendiente de ejecución |
| CP-065 | CR-04 | RN-NEG-08 — Registro de docente | Datos válidos; tipo Docente | Se registra el cliente con tipo Docente y se le asigna un código | Pendiente de ejecución |
| CP-066 | CR-04 | RN-NEG-08 — Tipo de cliente inválido | Tipo ausente; tipo `VISITANTE` | Se rechaza, se informa que el tipo de cliente no es válido y no se registra | Pendiente de ejecución |
| CP-067 | CR-04 | RN-NEG-08 — Cédula duplicada | Cédula ya registrada; correo nuevo | Se rechaza y se informa que la cédula ya existe | Pendiente de ejecución |
| CP-068 | CR-04 | RN-NEG-08 — Correo duplicado | Cédula nueva; correo ya registrado, igual y con mayúsculas distintas | Se rechaza en ambos casos y se informa que el correo ya existe | Pendiente de ejecución |
| CP-069 | CR-04 | RN-NEG-08 — Cliente registrado confirma | Cliente con sesión iniciada; selección válida | El pedido se registra en Pendiente a nombre del cliente | Pendiente de ejecución |
| CP-070 | CR-04 | RN-NEG-08 — Confirmación sin registro | Solicitud sin sesión; selección válida | Se exige iniciar sesión y el pedido no se registra | Pendiente de ejecución |
| CP-071 | CR-04 | RN-NEG-08 — Confirmación con otro rol | Personal y administrador; selección válida | Se deniega el acceso y el pedido no se registra | Pendiente de ejecución |
| CP-072 | CR-04 | RN-NEG-09 — Cédula válida | `1710034065` | Se acepta | Pendiente de ejecución |
| CP-073 | CR-04 | RN-NEG-09 — Longitud | `171003406` (9 dígitos) y `17100340650` (11 dígitos) | Se rechazan | Pendiente de ejecución |
| CP-074 | CR-04 | RN-NEG-09 — Caracteres no numéricos | `17100A4065` | Se rechaza | Pendiente de ejecución |
| CP-075 | CR-04 | RN-NEG-09 — Cédula ausente | Valor nulo y valor vacío | Se rechazan y se informa que la cédula es obligatoria | Pendiente de ejecución |
| CP-076 | CR-04 | RN-NEG-09 — Provincias válidas | `0100000009` (01), `2400000002` (24) y `3000000004` (30) | Se aceptan | Pendiente de ejecución |
| CP-077 | CR-04 | RN-NEG-09 — Provincias inválidas | `0000000018` (00), `2500000001` (25), `2900000007` (29) y `3100000003` (31), con verificador correcto | Se rechazan | Pendiente de ejecución |
| CP-078 | CR-04 | RN-NEG-09 — Tercer dígito | `1750034066` (5) y `1760034064` (6), con verificador correcto | Se acepta la primera y se rechaza la segunda | Pendiente de ejecución |
| CP-079 | CR-04 | RN-NEG-09 — Verificador incorrecto | `1710034066` | Se rechaza | Pendiente de ejecución |
| CP-080 | CR-04 | RN-NEG-09 — Residuo 0 | `1710034040` | Se acepta: el verificador es 0 | Pendiente de ejecución |
| CP-081 | CR-04 | RN-NEG-10 — Longitud de nombres y apellidos | 1, 2, 40 y 41 letras en cada campo | Se aceptan 2 y 40; se rechazan 1 y 41 | Pendiente de ejecución |
| CP-082 | CR-04 | RN-NEG-10 — Letras y espacios | Nombres `José Ángel`; apellidos `Muñoz Peña` | Se aceptan | Pendiente de ejecución |
| CP-083 | CR-04 | RN-NEG-10 — Caracteres no permitidos | `Ana3`, `Ana-María` y `Ana@` en cada campo | Se rechazan | Pendiente de ejecución |
| CP-084 | CR-04 | RN-NEG-10 — Nombres ausentes | Valor nulo, vacío y solo espacios en cada campo | Se rechazan y se informa qué campo es obligatorio | Pendiente de ejecución |
| CP-085 | CR-04 | RN-NEG-10 — Espacios en los extremos | `  Ana  ` y ` A ` en cada campo | Se acepta la primera y se guarda `Ana`; se rechaza la segunda porque queda una sola letra | Pendiente de ejecución |
| CP-086 | CR-04 | RN-NEG-10 — Celular válido | `0991234567` | Se acepta | Pendiente de ejecución |
| CP-087 | CR-04 | RN-NEG-10 — Celular inválido | `099123456` (9 dígitos), `09912345678` (11 dígitos), `0891234567` (otro prefijo) y `09912A4567` | Se rechazan | Pendiente de ejecución |
| CP-088 | CR-04 | RN-NEG-10 — Longitud del usuario del correo | Usuario de 2, 3, 30 y 31 caracteres con `@universidad.edu.ec` | Se aceptan 3 y 30; se rechazan 2 y 31 | Pendiente de ejecución |
| CP-089 | CR-04 | RN-NEG-10 — Caracteres del usuario del correo | `ana.perez_1@universidad.edu.ec`; `ana-perez@universidad.edu.ec`, `ana+1@universidad.edu.ec` y `aña@universidad.edu.ec` | Se acepta el primero; se rechazan los demás | Pendiente de ejecución |
| CP-090 | CR-04 | RN-NEG-10 — Dominio del correo | `ana@gmail.com`, `ana@uni.edu.ec` y `ana@sub.universidad.edu.ec` | Se rechazan y se informa el dominio requerido | Pendiente de ejecución |
| CP-091 | CR-04 | RN-NEG-09 y RN-NEG-10 — Varios datos inválidos | Cédula `1710034066` y celular `0891234567` | Se informan ambos campos con su motivo y no se registra | Pendiente de ejecución |
| CP-092 | CR-04 | Conservación de datos del Release 1.0 | Base con clientes, personal y administrador; aplicar la migración | Los clientes conservan sus datos y pedidos, quedan como Estudiante y pueden iniciar sesión y confirmar pedidos; personal y administrador no tienen tipo | Pendiente de ejecución |
| CP-093 | CR-04 | Regresión — Registro de personal | Administrador registra personal con un correo no institucional | Se registra igual que en el Release 1.0 | Pendiente de ejecución |
| CP-094 | CR-05 | RN-NEG-11 — Estudiante, debajo del límite | Estudiante; solo alimentos; subtotal 4,99 | Descuento 0,00; importe a pagar 4,99 | Pendiente de ejecución |
| CP-095 | CR-05 | RN-NEG-11 — Estudiante, en el límite | Estudiante; solo alimentos; subtotal 5,00 | Descuento 0,50; importe a pagar 4,50 | Pendiente de ejecución |
| CP-096 | CR-05 | RN-NEG-11 — Estudiante, encima del límite | Estudiante; solo alimentos; subtotal 5,01 | Descuento 0,50; importe a pagar 4,51 | Pendiente de ejecución |
| CP-097 | CR-05 | RN-NEG-11 — Docente sin combo | Docente; solo alimentos; subtotal 10,00 | Descuento 0,00; importe a pagar 10,00 | Pendiente de ejecución |
| CP-098 | CR-05 | RN-NEG-11 — Combo de docente | Docente; un alimento de 1,50 y una bebida de 2,50 | Descuento 0,20; importe a pagar 3,80 | Pendiente de ejecución |
| CP-099 | CR-05 | RN-NEG-11 — Combo de docente desde $5,00 | Docente; un alimento y una bebida; subtotal 10,00 | Descuento 0,50; importe a pagar 9,50 | Pendiente de ejecución |
| CP-100 | CR-05 | RN-NEG-11 — Combo de estudiante, debajo del límite | Estudiante; un alimento y una bebida; subtotal 4,99 | Se aplica el 5 %: descuento 0,25; importe a pagar 4,74 | Pendiente de ejecución |
| CP-101 | CR-05 | RN-NEG-11 — Ambos descuentos, en el límite | Estudiante; un alimento y una bebida; subtotal 5,00 | Se aplica solo el 10 %: descuento 0,50; importe a pagar 4,50 | Pendiente de ejecución |
| CP-102 | CR-05 | RN-NEG-11 — Ambos descuentos, sin acumulación | Estudiante; un alimento y una bebida; subtotal 10,00 | Se aplica solo el 10 %: descuento 1,00 y no 1,50; importe a pagar 9,00 | Pendiente de ejecución |
| CP-103 | CR-05 | RN-NEG-11 — Solo bebidas | Docente; dos bebidas distintas; subtotal 5,00 | No es combo; descuento 0,00 | Pendiente de ejecución |
| CP-104 | CR-05 | RN-NEG-11 — Varios alimentos y bebidas | Docente; dos alimentos de 1,50 y dos bebidas de 2,50 | El 5 % se aplica una sola vez sobre 8,00: descuento 0,40; importe a pagar 7,60 | Pendiente de ejecución |
| CP-105 | CR-05 | RN-NEG-11 — Retirar la bebida del combo | Docente; pedido en curso con un alimento de 1,50 y una bebida de 2,50; se retira la bebida | El descuento pasa de 0,20 a 0,00 y el importe a pagar es 1,50 | Pendiente de ejecución |
| CP-106 | CR-05 | RN-NEG-12 — Medio centavo, combo | Docente; un alimento de 1,00 y una bebida de 1,50 | El 5 % es 0,125: descuento 0,13; importe a pagar 2,37 | Pendiente de ejecución |
| CP-107 | CR-05 | RN-NEG-12 — Medio centavo, estudiante | Estudiante; solo alimentos; subtotal 5,05 | El 10 % es 0,505: descuento 0,51; importe a pagar 4,54 | Pendiente de ejecución |
| CP-108 | CR-05 | RN-NEG-12 — Debajo de medio centavo | Docente; un alimento y una bebida; subtotal 2,49 | El 5 % es 0,1245: descuento 0,12; importe a pagar 2,37 | Pendiente de ejecución |
| CP-109 | CR-05 | RN-NEG-11 — Importe previo y confirmación | Cada fila de la tabla de decisión; consultar el importe previo y confirmar sin cambios de precio | El descuento y el importe a pagar coinciden | Pendiente de ejecución |
| CP-110 | CR-05 | RN-NEG-11 — Cambio de precio antes de confirmar | Estudiante; solo alimentos; importe previo con subtotal 5,00; el precio baja y el subtotal queda en 4,90 | El pedido se registra sin descuento, con importe a pagar 4,90 | Pendiente de ejecución |
| CP-111 | CR-05 | RN-NEG-11 — Pedido confirmado | Pedido con descuento 0,50; después cambian el precio del producto y el tipo del cliente | El pedido conserva su subtotal, descuento e importe a pagar | Pendiente de ejecución |
| CP-112 | CR-05 | RN-NEG-11 — Descuento enviado en la solicitud | Solicitud de confirmación con un campo `descuento` de 4,00 | El servidor no usa ese valor y registra el descuento que calcula | Pendiente de ejecución |
| CP-113 | CR-05 | RN-NEG-11 — Importe previo sin sesión | Sin sesión; sesión de Personal | Se responde 401 y 403; no se calcula el importe | Pendiente de ejecución |
| CP-114 | CR-05 | Conservación de datos del Release 1.0 | Pedidos registrados antes de la actualización que cumplirían RN-NEG-11 | Conservan descuento 0,00 y su importe original | Pendiente de ejecución |
| CP-115 | CR-05 | Regresión — Selección no válida | Cantidad fuera de los límites; producto no disponible | Se rechaza antes de calcular el descuento y no se registra el pedido | Pendiente de ejecución |
| CP-116 | CR-06 | RFM-02 — Registro de un alimento | Nombre `Huevo frito`, precio 1,50, categoría `ALIMENTO` | Se registra y la respuesta incluye la categoría Alimento | Pendiente de ejecución |
| CP-117 | CR-06 | RFM-02 — Registro de una bebida | Nombre `Café Latte`, precio 2,50, categoría `BEBIDA` | Se registra y la respuesta incluye la categoría Bebida | Pendiente de ejecución |
| CP-118 | CR-06 | RFM-02 — Categoría ausente | Sin categoría; categoría nula; categoría vacía | Se rechazan, se informa que la categoría es obligatoria y no se registra | Pendiente de ejecución |
| CP-119 | CR-06 | RFM-02 — Categoría fuera del dominio | `POSTRE`; `bebida` en minúsculas | Se rechazan, se informan los valores permitidos y no se registra | Pendiente de ejecución |
| CP-120 | CR-06 | RFM-02 — Registro por otro rol | Cliente con sesión iniciada; solicitud sin sesión | Se deniega el acceso y no se registra | Pendiente de ejecución |
| CP-121 | CR-06 | RFM-01 — Menú del cliente | Menú con productos de ambas categorías | Cada producto disponible muestra su categoría | Pendiente de ejecución |
| CP-122 | CR-06 | RFM-01 — Listado del personal | Productos de ambas categorías, disponibles y no disponibles | Cada producto muestra su categoría | Pendiente de ejecución |
| CP-123 | CR-06 | Categoría inmutable | Cambiar el precio y la disponibilidad de una bebida | Se aplican los cambios y la categoría sigue siendo Bebida | Pendiente de ejecución |
| CP-124 | CR-06 | Categoría inmutable — API | Enviar `categoria` en la actualización de precio o de disponibilidad | La categoría no cambia | Pendiente de ejecución |
| CP-125 | CR-06 | Contrato con Pedidos | `buscarPorCodigo` de un producto registrado | Devuelve el producto con su categoría | Pendiente de ejecución |
| CP-126 | CR-06 | Conservación de datos del Release 1.0 | Base con `Café Latte`, `Jugo de naranja`, `Huevo frito` y `Cheesecake`, con pedidos; aplicar la migración | Los dos primeros quedan como Bebida y los otros como Alimento; no queda ningún producto sin categoría; se conservan códigos, nombres, precios, disponibilidad y pedidos | Pendiente de ejecución |
| CP-127 | CR-06 | Regresión — Reglas del Release 1.0 | Nombre repetido; precio 0; precio negativo | Se rechazan igual que en el Release 1.0 | Pendiente de ejecución |
| CP-128 | CR-07 | RN-NEG-18 — Mismo día | Fecha inicial y final iguales; existen pedidos Entregados ese día | Se acepta el período y se incluyen los pedidos de ese día | Pendiente de ejecución |
| CP-129 | CR-07 | RN-NEG-18 — Período máximo en un mes | 01/01/2026 a 31/01/2026 | Se acepta el período de 31 días | Pendiente de ejecución |
| CP-130 | CR-07 | RN-NEG-18 — Período máximo entre meses | 15/01/2026 a 14/02/2026 | Se acepta el período de 31 días | Pendiente de ejecución |
| CP-131 | CR-07 | RN-NEG-18 — Período excedido entre meses | 01/01/2026 a 01/02/2026 | Se rechaza el período de 32 días y se informa el límite permitido | Pendiente de ejecución |
| CP-132 | CR-07 | RN-NEG-18 — Orden de fechas | Fecha inicial posterior a la final | Se rechaza la consulta y no se ejecuta el reporte | Pendiente de ejecución |
| CP-133 | CR-07 | RN-NEG-18 — Fechas obligatorias | Fecha inicial o final ausente, o con formato inválido | Se informa el dato inválido y no se devuelve un reporte parcial | Pendiente de ejecución |
| CP-134 | CR-07 | RN-NEG-18 — Límites inclusivos | Pedidos registrados al inicio y al final del período, y pedidos inmediatamente fuera de este | Se incluyen los dos primeros y se excluyen los dos últimos | Pendiente de ejecución |
| CP-135 | CR-07 | RN-NEG-18 — Solo pedidos entregados | Pedidos Entregados, Pendientes, En preparación, Listos para retirar, Cancelados y No retirados dentro del período | Solo se contabilizan los Entregados; los demás estados no se incluyen en ninguno de los grupos o totales del reporte | Pendiente de ejecución |
| CP-136 | CR-07 | RN-NEG-18 — Categorías y unidades | Pedidos con detalles de Alimento y Bebida, incluyendo varias unidades de un producto | Cada cantidad se suma en su categoría y las unidades totales coinciden con los detalles incluidos | Pendiente de ejecución |
| CP-137 | CR-07 | RN-NEG-18 — Categoría inmutable | Producto con ventas históricas al que se intenta cambiar la categoría | No se permite cambiar la categoría asignada y el reporte mantiene la clasificación histórica | Pendiente de ejecución |
| CP-138 | CR-07 | RN-NEG-18 — Importe por categoría | Pedido con varios detalles y precios históricos distintos de los precios actuales del menú | Se suma cantidad por precio histórico de cada detalle, antes de descuentos | Pendiente de ejecución |
| CP-139 | CR-07 | RN-NEG-18 — Agrupación por tipo de cliente | Pedidos entregados de clientes Estudiante y Docente | Cada pedido se asigna una sola vez al tipo del cliente que lo confirmó | Pendiente de ejecución |
| CP-140 | CR-07 | RN-NEG-18 — Importes por tipo de cliente | Pedidos de ambos tipos, con y sin descuento | Se muestran el subtotal, el descuento realmente registrado y el importe a pagar de cada tipo | Pendiente de ejecución |
| CP-141 | CR-07 | RN-NEG-18 — Descuentos según CR-02 | Pedidos de estudiantes con subtotal menor, igual y mayor a $5,00; pedidos combo y no combo; pedidos a los que corresponderían ambos descuentos y un descuento exactamente a medio centavo | Se reportan los valores persistidos según RN-NEG-03, RN-NEG-11 y RN-NEG-12: 10 % desde $5,00 para estudiantes, 5 % para combo, solo el mayor cuando coinciden y redondeo al centavo con medio centavo hacia arriba | Pendiente de ejecución |
| CP-142 | CR-07 | RN-NEG-18 — Consistencia entre agrupaciones | Datos con ventas categorizadas de Alimento y Bebida para clientes Estudiante y Docente, después de completar la migración de CR-06 | La suma de los importes antes de descuentos por categoría coincide con la suma de los subtotales por tipo de cliente | Pendiente de ejecución |
| CP-143 | CR-07 | RN-NEG-18 — Totales del período | Datos con pedidos de ambas categorías y tipos de cliente | Los totales coinciden con la suma de los grupos y cada pedido se contabiliza una sola vez | Pendiente de ejecución |
| CP-144 | CR-07 | RN-NEG-18 — Sin ventas | Período válido sin pedidos Entregados | Se muestran resultados vacíos o en cero, sin error ni importes de otros períodos | Pendiente de ejecución |
| CP-145 | CR-07 | RN-NEG-18 — Acceso como personal | Personal autenticado; período válido | La API devuelve únicamente el reporte solicitado | Pendiente de ejecución |
| CP-146 | CR-07 | RN-NEG-18 — Acceso sin autorización | Sin sesión, cliente autenticado o administrador autenticado | Se deniega la consulta; no se exponen datos del reporte | Pendiente de ejecución |
| CP-147 | CR-07 | Regresión — Datos fuente | Se modifica el precio del producto después de confirmar un pedido | El reporte conserva el importe correspondiente al precio histórico de las líneas vendidas | Pendiente de ejecución |
| CP-148 | CR-07 | Conservación de datos del Release 1.0 | Instancia con pedidos, detalles, clientes y productos existentes antes de instalar el módulo Reportes | Los registros originales se conservan sin alteración; tras completar la migración de productos sin categoría de CR-06, los pedidos históricos se agrupan con la categoría asignada al producto | Pendiente de ejecución |
| CP-149 | CR-08 | RN-NEG-16 — Todos disponibles | Pedido con Café Latte 10; producto disponible | La selección tiene Café Latte 10 y no hay omitidos | Pendiente de ejecución |
| CP-150 | CR-08 | RN-NEG-16 — Algunos no disponibles | Pedido con Café Latte 10 y Café Americano 10; Americano no disponible | La selección tiene solo Café Latte 10 y se informa que Café Americano se omitió | Pendiente de ejecución |
| CP-151 | CR-08 | RN-NEG-16 — Ninguno disponible | Pedido con Café Latte 10; producto no disponible | No se genera la selección y se informa que el pedido no se puede repetir porque ningún producto está disponible | Pendiente de ejecución |
| CP-152 | CR-08 | RN-NEG-16 — Precio vigente | Pedido con Café Latte a 2,50; precio actual 3,00 | La selección usa 3,00 y el pedido original conserva 2,50 (RN-NEG-04) | Pendiente de ejecución |
| CP-153 | CR-08 | RN-NEG-16 — Estado no permitido | Pedido Pendiente, En preparación, Listo para retirar, Cancelado y No retirado | Se rechaza e informa que solo se repiten pedidos Entregados | Pendiente de ejecución |
| CP-154 | CR-08 | RN-NEG-16 — Pedido ajeno | Código de un pedido Entregado de otro cliente | Se responde que el pedido no existe, igual que en la consulta de estado | Pendiente de ejecución |
| CP-155 | CR-08 | RN-NEG-16 — Pedido inexistente | Código que no existe; código vacío | Se responde que el pedido no existe | Pendiente de ejecución |
| CP-156 | CR-08 | RN-NEG-16 — Acceso | Solicitud sin sesión; sesión de personal; sesión de administrador | Se exige iniciar sesión o se deniega el acceso | Pendiente de ejecución |
| CP-157 | CR-08 | RN-NEG-16 — Generar no registra | Generar la selección y no confirmarla | No se crea ningún pedido | Pendiente de ejecución |
| CP-158 | CR-08 | RN-NEG-16 — Confirmar como pedido nuevo | Generar la selección y confirmarla | Se registra un pedido Pendiente con otro código de retiro y la fecha actual; el original no cambia | Pendiente de ejecución |
| CP-159 | CR-08 | RN-NEG-16 — Ajuste antes de confirmar | Generar la selección, cambiar una cantidad y agregar otro producto | Se confirma con los cambios | Pendiente de ejecución |
| CP-160 | CR-08 | RN-NEG-16 — Cambio entre generar y confirmar | Generar la selección y marcar un producto como no disponible antes de confirmar | La confirmación se rechaza (RN-NEG-02) y el pedido no se registra | Pendiente de ejecución |
| CP-161 | CR-08 | RN-NEG-16 — Repetir varias veces | Repetir dos veces el mismo pedido Entregado | Ambas repeticiones generan la misma selección | Pendiente de ejecución |
| CP-162 | CR-08 | RN-NEG-16 y RN-NEG-01 — Pedido del Release 1.0 fuera de límites | Pedido Entregado con Café Latte 15 | La selección copia 15, se avisa que supera el límite y la confirmación se rechaza hasta que el cliente ajuste la cantidad | Pendiente de ejecución |
| CP-163 | CR-08 | Interfaz — Botón Repetir | «Mis pedidos» con pedidos en todos los estados | Solo los Entregados muestran el botón Repetir | Pendiente de ejecución |
| CP-164 | CR-09 | RN-NEG-17 — Fecha válida | Una fecha válida con pedidos registrados ese día | Se devuelve el resumen correspondiente únicamente a esa fecha | Pendiente de ejecución |
| CP-165 | CR-09 | RN-NEG-17 — Fecha obligatoria | Fecha ausente o con formato inválido | Se rechaza la consulta y se informa el dato inválido | Pendiente de ejecución |
| CP-166 | CR-09 | RN-NEG-17 — Fecha futura | Fecha posterior al día actual en `America/Guayaquil` | Se rechaza la consulta, se informa que no se permiten fechas futuras y no se consulta el repositorio | Pendiente de ejecución |
| CP-167 | CR-09 | RN-NEG-17 — Límites del día | Pedidos registrados al inicio y al final del día local, y pedidos inmediatamente antes y después | Se incluyen los registrados dentro del día y se excluyen los de los días adyacentes | Pendiente de ejecución |
| CP-168 | CR-09 | RN-NEG-17 — Conteo por estado | Pedidos del día en estado Entregado, Cancelado, No retirado y estados activos | Se cuentan por separado Entregado, Cancelado y No retirado; los estados activos no se suman a esos contadores | Pendiente de ejecución |
| CP-169 | CR-09 | RN-NEG-17 — Estados finales de CR-03 | Pedidos Cancelados y No retirados registrados en la fecha | Se incluyen en sus respectivos contadores; no se confunden con pedidos Entregados | Pendiente de ejecución |
| CP-170 | CR-09 | RN-NEG-17 — Total vendido | Varios pedidos Entregados con diferentes importes a pagar, y pedidos en otros estados | El total vendido es la suma de los importes a pagar de los Entregados únicamente | Pendiente de ejecución |
| CP-171 | CR-09 | RN-NEG-17 — Descuento aplicado | Pedido Entregado con subtotal mayor que el importe a pagar por descuento | Se suma el importe a pagar persistido; no se vuelve a aplicar el descuento | Pendiente de ejecución |
| CP-172 | CR-09 | RN-NEG-17 — Unidades vendidas | Pedidos Entregados con múltiples productos y cantidades; otros productos solo en pedidos no entregados | Las unidades se agrupan por producto a partir de los pedidos Entregados; se excluyen productos de otros estados | Pendiente de ejecución |
| CP-173 | CR-09 | RN-NEG-17 — Tres productos | Cuatro o más productos distintos vendidos | Se muestran exactamente los tres con mayor cantidad | Pendiente de ejecución |
| CP-174 | CR-09 | RN-NEG-17 — Menos de tres productos | Cero, uno o dos productos distintos vendidos | Se muestra la cantidad de productos existentes, sin completar con productos sin ventas | Pendiente de ejecución |
| CP-175 | CR-09 | RN-NEG-17 — Empate en el límite | Varios productos empatados en unidades por el tercer puesto | Se ordenan por nombre con colación española y se devuelven solo tres | Pendiente de ejecución |
| CP-176 | CR-09 | RN-NEG-17 — Orden sin distinguir mayúsculas | Productos `avena` y `AVENA`, con igual cantidad vendida | El nombre se compara sin distinguir mayúsculas; al empatar, se ordenan por identificador ascendente | Pendiente de ejecución |
| CP-177 | CR-09 | RN-NEG-17 — Orden distinguiendo tildes | Productos `arbol`, `árbol` y `azúcar`, con igual cantidad vendida | Con colación española, `arbol` precede a `árbol`, y ambos preceden a `azúcar` | Pendiente de ejecución |
| CP-178 | CR-09 | RN-NEG-17 — Empate interno | Productos con igual cantidad dentro de los tres primeros | Se aplica el mismo orden por nombre y, si empatan, por identificador de producto | Pendiente de ejecución |
| CP-179 | CR-09 | RN-NEG-17 — Sin pedidos del día | Fecha válida sin pedidos registrados | Los contadores y el total vendido son cero y la lista de productos está vacía | Pendiente de ejecución |
| CP-180 | CR-09 | RN-NEG-17 — Pedido finalizado después | Pedido registrado en la fecha consultada que cambia a Entregado, Cancelado o No retirado después | El resumen lo clasifica según el estado actual al momento de la consulta | Pendiente de ejecución |
| CP-181 | CR-09 | RN-NEG-17 — Acceso como personal | Personal autenticado; fecha válida | La API devuelve el resumen diario solicitado | Pendiente de ejecución |
| CP-182 | CR-09 | RN-NEG-17 — Acceso sin autorización | Sin sesión, cliente o administrador autenticado | Se deniega el acceso y no se exponen datos del resumen | Pendiente de ejecución |
| CP-183 | CR-09 | Conservación de datos del Release 1.0 | Instancia con pedidos, detalles y clientes existentes antes de instalar Reportes | Los registros existentes se conservan sin alteración; las consultas del resumen no requieren recrearlos ni modificarlos | Pendiente de ejecución |