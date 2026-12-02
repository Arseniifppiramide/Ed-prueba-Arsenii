
# Diagrama de secuencia

```mermaid
sequenceDiagram
    autonumber
    actor U as Usuario
    participant F as Formulario (Frontend)
    participant C as AuthController (Backend)
    participant DB as Base de Datos

    U->>F: Introduce credenciales
    F->>C: POST /api/login
    activate C
    
    C->>DB: SELECT * FROM usuarios WHERE email = ?
    activate DB
    DB-->>C: Registro de usuario
    deactivate DB

    alt Credenciales válidas
        C-->>F: 200 OK (JWT Token)
        F-->>U: Redirige a Dashboard
    else Credenciales erróneas
        C-->>F: 401 Unauthorized
        F-->>U: Muestra mensaje de error
    end
    deactivate C
```
