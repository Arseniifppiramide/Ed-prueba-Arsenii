
# Diagramas de casos de uso

```mermaid
flowchart LR
    %% Actores
    actorCliente((Cliente))
    actorAdmin((Administrador))

    %% Límite del sistema
    subgraph Sistema ["Plataforma de Veterinaria"]
        UC1(["Solicitar Cita Previa"])
        UC2(["Autenticarse en Sistema"])
        UC3(["Solicitar Recordatorio SMS"])
        UC4(["Gestionar Historiales"])
    end

    %% Relaciones
    actorCliente --> UC1
    actorAdmin --> UC4

    %% Estereotipos UML
    UC1 -. "<<include>>" .-> UC2
    UC3 -. "<<extend>>" .-> UC1
```
