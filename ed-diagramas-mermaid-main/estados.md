
# Diagrama de estados

```mermaid
stateDiagram-v2
    [*] --> Borrador
    
    Borrador --> PendientePago : Click en "Pagar"
    
    state PendientePago {
        [*] --> EsperandoPasarela
        EsperandoPasarela --> ProcesandoPago
    }

    PendientePago --> Cancelado : Timeout 15 min sin pago
    PendientePago --> Pagado : Pago verificado

    Pagado --> EnPreparacion : Restaurante confirma
    Pagado --> Cancelado : Restaurante rechaza (Reembolso)

    EnPreparacion --> EnReparto : Asignar repartidor
    EnReparto --> Entregado : Cliente recibe pedido

    Entregado --> [*]
    Cancelado --> [*]
```
