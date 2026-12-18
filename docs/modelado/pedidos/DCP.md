# DCP — Diagrama de Clases Módulo de Pedidos

## Versión

v1.1

## Trazabilidad

- Issue: #13
- Pull Request: #17

## Diagrama

```mermaid

classDiagram

namespace Pedidos {

    class PedidoController {
        -pedidoService: PedidoService
        +seleccionarProducto(codigoProducto, cantidad): DetallePedido
        +calcularTotalPrevio(detalles): Decimal
        +confirmarPedido(contexto, detalles): Pedido
        +consultarEstadoPedido(contexto, codigoRetiro): EstadoPedido
        +consultarMisPedidos(contexto): List~Pedido~
        +consultarPedidos(contexto): List~Pedido~
        +consultarPedidosPorEstado(contexto, estado): List~Pedido~
        +consultarDetallePedido(contexto, codigoRetiro): Pedido
        +avanzarEstadoPedido(contexto, codigoRetiro): Pedido
        +registrarEntregaPedido(contexto, codigoRetiro, codigoPresentado): Pedido
    }

    class PedidoService {
        -pedidoRepository: PedidoRepository
        -productoService: ProductoService
        -autenticacionService: AutenticacionService
        +crearDetalleSeleccion(codigoProducto, cantidad): DetallePedido
        +calcularImporteTotal(detalles): Decimal
        +confirmarPedido(contexto, detalles): Pedido
        +consultarEstado(contexto, codigoRetiro): EstadoPedido
        +consultarMisPedidos(contexto): List~Pedido~
        +consultarPedidos(contexto): List~Pedido~
        +listarPorEstado(contexto, estado): List~Pedido~
        +buscarPorCodigoRetiro(contexto, codigoRetiro): Pedido
        +avanzarEstado(contexto, codigoRetiro): Pedido
        +entregarPedido(contexto, codigoRetiro, codigoPresentado): Pedido
        -validarSeleccion(detalles): boolean
        -validarCantidadPositiva(cantidad): boolean
        -validarTransicionEstado(estadoActual, nuevoEstado): boolean
        -validarCodigoRetiro(pedido, codigoPresentado): boolean
        -generarCodigoRetiro(): String
    }

    class PedidoRepository {
        <<interface>>
        +guardar(pedido): Pedido
        +buscarPorCodigoRetiro(codigoRetiro): Pedido
        +existeCodigoRetiro(codigoRetiro): boolean
        +buscarTodos(): List~Pedido~
        +buscarPorEstado(estado): List~Pedido~
        +buscarPorCliente(codigoCliente): List~Pedido~
        +actualizar(pedido): void
    }

    class Pedido {
        -codigoRetiro: String
        -fechaRegistro: Date
        -total: Decimal
        -estado: EstadoPedido
        +calcularTotal(): Decimal
        +agregarDetalle(detalle): void
        +eliminarDetalle(detalle): void
        +cambiarEstado(nuevoEstado): void
        +estaListoParaRetirar(): boolean
        +verificarCodigoRetiro(codigoPresentado): boolean
    }

    class DetallePedido {
        -cantidad: Integer
        -precioUnitario: Decimal
        -subtotal: Decimal
        +calcularSubtotal(): Decimal
        +actualizarCantidad(nuevaCantidad): void
    }

    class EstadoPedido {
        <<enumeration>>
        PENDIENTE
        EN_PREPARACION
        LISTO_PARA_RETIRAR
        ENTREGADO
    }

}

namespace Productos {

    class ProductoService {
        +buscarPorCodigo(codigo): Producto
        +estaDisponible(codigo): boolean
        +obtenerPrecioVigente(codigo): Decimal
    }

    class Producto {
        -codigo: String
        -nombre: String
        -precio: Decimal
        -estado: EstadoProducto
        +estaDisponible(): boolean
    }

    class EstadoProducto {
        <<enumeration>>
        DISPONIBLE
        NO_DISPONIBLE
    }

}

namespace Usuarios {

    class AutenticacionService {
        +exigirRol(contexto, rol): Usuario
        +obtenerClienteAutenticado(contexto): Cliente
    }

    class ContextoAutenticado {
        -identificador: String
        -rol: RolUsuario
    }

    class Cliente {
        -codigo: String
        +obtenerCodigo(): String
        +obtenerRol(): RolUsuario
    }

    class Personal {
        +obtenerRol(): RolUsuario
    }

    class RolUsuario {
        <<enumeration>>
        CLIENTE
        PERSONAL
        ADMINISTRADOR
    }

}

    PedidoController --> PedidoService : utiliza
    PedidoService --> PedidoRepository : utiliza
    PedidoService ..> ProductoService : consulta
    PedidoService ..> AutenticacionService : verifica identidad y rol
    PedidoRepository ..> Pedido : persiste

    Pedido "1" *-- "1..*" DetallePedido : contiene
    Pedido "*" --> "1" Cliente : pertenece a
    Pedido "*" --> "0..1" Personal : procesado por
    Pedido --> EstadoPedido : estado
    DetallePedido "*" --> "1" Producto : referencia
    Producto --> EstadoProducto : estado
    AutenticacionService ..> ContextoAutenticado : interpreta
    AutenticacionService ..> Cliente : obtiene
    Cliente ..> RolUsuario : determina segun subtipo
    Personal ..> RolUsuario : determina segun subtipo

```

## Observaciones

- Arquitectura MVC:
    - Modelo: Pedido, DetallePedido, EstadoPedido, PedidoService, PedidoRepository.
    - Controlador: PedidoController.
    - Vista: no aparece hasta el prototipo de la interfaz.
- Pedidos depende de Productos y Usuarios, y no al revés (RNF-05).
- Se usan los métodos de ProductoService definidos en DCM.md (buscarPorCodigo, estaDisponible y obtenerPrecioVigente) para validar los productos y calcular el importe (RN-NEG-02, RN-NEG-03, RFP-01, RFP-02).
- El pedido solo se guarda cuando el cliente lo confirma. Se registra en PENDIENTE y con un código de retiro único (RFP-03, RN-NEG-05, RN-NEG-06).
- DetallePedido guarda su propio precioUnitario, así que un cambio de precio en el menú no afecta a los pedidos ya confirmados (RN-NEG-04).
- El cliente consulta el estado y los detalles de sus pedidos (RFP-04); el personal puede consultar todos los pedidos y filtrarlos por estado (RFP-05-1).
- Las operaciones usan `ContextoAutenticado` en lugar de cédulas recibidas por el formulario. La identidad se valida en el servidor con `AutenticacionService`; `consultarMisPedidos` obtiene el cliente autenticado y `PedidoRepository.buscarPorCliente` filtra por su código (RFU-02, RFP-04).
- `consultarEstado`, `buscarPorCodigoRetiro` y las operaciones administrativas deben aplicar la regla de propiedad: el cliente solo accede a sus pedidos y el personal puede acceder a todos.
- El estado solo avanza en orden: PENDIENTE a EN_PREPARACION y EN_PREPARACION a LISTO_PARA_RETIRAR. El estado ENTREGADO solo se alcanza mediante `entregarPedido`, que exige LISTO_PARA_RETIRAR y el código de retiro correcto (RFP-05-2, RN-NEG-07).
- `UsuarioService` no forma parte de este módulo. `PedidoService` usa `AutenticacionService` para autenticar al cliente y exigir roles, según DCU.md.