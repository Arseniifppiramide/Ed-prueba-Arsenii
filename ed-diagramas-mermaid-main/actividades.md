
# Diagrama de actividades

```mermaid
flowchart TD
    Start([Inicio: Pull Request]) --> Fork

    %% Calle de CI/CD
    subgraph CI ["Servidor CI (GitLab / GitHub Actions)"]
        Fork ==> T1[Compilar proyecto]
        Fork ==> T2[Ejecutar tests unitarios]
        T1 ==> Join
        T2 ==> Join
    end

    Join ==> Decision{¿Tests pasados?}

    Decision -- No --> Reject[Notificar error a Dev] --> End([Fin])
    
    %% Calle de QA
    Decision -- Sí --> QA[Revisión manual por QA]
    
    QA --> DecisionQA{¿Aprobado?}
    DecisionQA -- No --> Reject
    DecisionQA -- Sí --> Merge[Merge a main y despliegue] --> End
```
