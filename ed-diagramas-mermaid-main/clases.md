
# Diagramas de clases

```mermaid
classDiagram
    class Usuario {
        #int id
        #String email
        #String password
        +login(email, password) bool
    }

    class Cliente {
        -String direccionEnvio
        -double saldo
        +realizarPedido() Pedido
    }

    class Pedido {
        -int id
        -Date fecha
        -String estado
        +calcularTotal() double
    }

    class LineaPedido {
        -int cantidad
        -double precioUnitario
    }

    class Producto {
        -int id
        -String nombre
        -double precio
    }

    Usuario <|-- Cliente : Herencia (Es un)
    Cliente "1" *-- "0..*" Pedido : Composición
    Pedido "1" *-- "1..*" LineaPedido : Composición
    LineaPedido "0..*" --> "1" Producto : Asociación
```
