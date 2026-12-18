# DCM — Diagrama de Clases Módulo de Productos

## Versión

v1.1

## Trazabilidad

- Issue: #12
- Pull Request: #16

## Diagrama

```mermaid

classDiagram

namespace Productos {

    class ProductoController {
        -productoService: ProductoService
        +consultarMenu(): List~Producto~
        +listarProductos(contexto): List~Producto~
        +registrarProducto(contexto, datos): Producto
        +actualizarPrecio(contexto, codigo, precio)
        +actualizarDisponibilidad(contexto, codigo, estado)
    }

    class ProductoService {
        -productoRepository: ProductoRepository
        -autenticacionService: AutenticacionService
        +obtenerMenu(): List~Producto~
        +listarTodos(contexto): List~Producto~
        +registrar(contexto, datos): Producto
        +actualizarPrecio(contexto, codigo, precio)
        +actualizarDisponibilidad(contexto, codigo, estado)
        +buscarPorCodigo(codigo): Producto
        +estaDisponible(codigo): boolean
        +obtenerPrecioVigente(codigo): Decimal
        -validarPrecio(precio): boolean
        -validarNombreUnico(nombre): boolean
        -generarCodigo(): String
    }

    class ProductoRepository {
        <<interface>>
        +guardar(producto): Producto
        +buscarPorCodigo(codigo): Producto
        +existeNombre(nombre): boolean
        +buscarTodos(): List~Producto~
        +buscarDisponibles(): List~Producto~
        +actualizar(producto)
    }

    class Producto {
        -codigo: String
        -nombre: String
        -precio: Decimal
        -estado: EstadoProducto
        +cambiarPrecio(nuevoPrecio)
        +cambiarDisponibilidad(estado)
        +estaDisponible(): boolean
    }

    class EstadoProducto {
        <<enumeration>>
        DISPONIBLE
        NO_DISPONIBLE
    }

}

namespace Pedidos{
    class PedidoService{
    }

    class DetallePedido{
        -cantidad: Integer
        -precioUnitario: Decimal
    }
}

namespace Usuarios {
    class AutenticacionService {
        +exigirRol(contexto, rol): Usuario
    }

    class ContextoAutenticado {
        -identificador: String
        -rol: RolUsuario
    }

    class Usuario {
        <<abstract>>
        +obtenerRol(): RolUsuario
    }

    class RolUsuario {
        <<enumeration>>
        CLIENTE
        PERSONAL
        ADMINISTRADOR
    }
}

    ProductoController --> ProductoService : utiliza
    ProductoService --> ProductoRepository : utiliza
    ProductoService ..> AutenticacionService : exige PERSONAL
    ProductoRepository ..> Producto: persiste
    Producto --> EstadoProducto : estado

    PedidoService ..> ProductoService: consulta
    DetallePedido "*" --> "1" Producto: referencia
    AutenticacionService ..> ContextoAutenticado : interpreta
    AutenticacionService ..> Usuario : consulta y valida
    Usuario ..> RolUsuario : determina segun subtipo

```

## Observaciones

- Arquitectura MVC: 
    - Modelo: Producto, EstadoProducto, ProductoService.
    - Controlador: ProductoController,
    - Vista: no aparece hasta el prototipo de la interfaz.
- Los pedidos dependen de los productos y no al revés (RNF-05).
- ProductoService expone buscarPorCodigo, estaDisponible y obtenerPrecioVigente para que Pedidos valide la disponibilidad y calcule el importe (RN-NEG-02, RN-NEG-03, RFP-01, RFP-02).
- DetallePedido deberá guardar su propio precioUnitario, así que un cambio de precio en el menú no afecta a los pedidos ya confirmados (RN-NEG-04).
- Producto no tiene métodos para cambiar el código ni el nombre (RFM-02, RFM-03-1, RFM-03-2).
- Los productos no se borran, se marcan como NO_DISPONIBLE, para no afectar a los pedidos existentes (RFM-03-2).
- Para aclarar las consultas: obtenerMenu devuelve solo los productos disponibles, para el cliente (RFM-01). listarTodos devuelve todos, para que el personal pueda volver a habilitarlos (RFM-03-2).
- Todo producto se registra como DISPONIBLE salvo que el personal indique lo contrario (RFM-02).
- Solo el personal puede listar todos los productos, registrar productos o editar precio y disponibilidad. Las operaciones reciben `contexto` y `ProductoService` delega la autorización en `AutenticacionService.exigirRol(contexto, PERSONAL)` (RFU-04).
- `consultarMenu` y `obtenerMenu` son consultas públicas que devuelven únicamente productos con estado DISPONIBLE.
- `ContextoAutenticado` representa la identidad ya validada por el servidor; no se acepta un rol ni una identidad manipulable desde el formulario.
- El namespace Usuarios incluye solo las clases necesarias para expresar la dependencia con autenticación. El namespace Pedidos conserva únicamente los métodos y atributos necesarios para interactuar con Productos.