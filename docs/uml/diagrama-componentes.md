# Diagrama de Componentes — Arquitectura en Capas

```mermaid
graph TD
    A[Vista - Java Swing] --> B[Controller]
    B --> C[Facade / Service]
    C --> D["Repository (DAO)"]
    D --> E[JDBC]
    E --> F[(MySQL - hospital_db)]

    C -.-> G[factory]
    C -.-> H[strategy]
    C -.-> I[adapter]
    C -.-> J[observer]
    D -.-> K[singleton.DatabaseConnection]
```

Cada flecha solida es una dependencia de capa hacia capa (View -> Controller
-> Service/Facade -> Repository -> JDBC -> MySQL); las flechas punteadas
muestran donde vive cada patron de diseno dentro del flujo.
