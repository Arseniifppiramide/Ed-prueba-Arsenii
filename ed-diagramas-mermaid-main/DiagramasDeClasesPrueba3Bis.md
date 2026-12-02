# Diagramas de clases

```mermaid
classDiagram
    class Personaje {
    <<abstract>>
    - int id
    - String nombre
    - String email
}

class Cocinero extends Personaje {
    - double dinero
    - double reputacion
    + aceptarReceta(Receta receta) boolean
    + calcularCosteUso(Utensilio utensilio) double
}

class Restaurador extends Personaje {
    - String restaurante
    - int exigencia
    + publicarReceta(Receta receta) void
}

class Receta {
    - String titulo
    - double precioBase
    - int fechaLimite
}

interface Ubicable {
    + getUbicacion() String
}

abstract class Utensilio implements Ubicable {
    - int id
    - double capacidadLitros
}

class Mortero extends Utensilio {
    - boolean esDePiedra
}

class Batidora extends Utensilio {
    - int numeroVelocidades
}

class Horno extends Utensilio {
    - int numeroBandejas
}

class Almacen {
    - int id
    - String ubicacion
}

Relaciones:

Personaje <|-- Cocinero
Personaje <|-- Restaurador

Restaurador "1" *-- "0..*" Receta
Cocinero "0..1" -- "0..*" Receta

Utensilio <|-- Mortero
Utensilio <|-- Batidora
Utensilio <|-- Horno

Ubicable <|.. Utensilio

Almacen "1" -- "0..*" Utensilio
    
```

