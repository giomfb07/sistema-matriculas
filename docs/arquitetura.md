# Arquitetura

```mermaid
flowchart LR
    subgraph Front["Front-end · React + Vite"]
        P[Páginas por perfil] --> A[api.js · fetch + JWT]
    end
    subgraph Back["Back-end · Spring Boot 4"]
        S[Spring Security · JWT HS256] --> C[Controllers REST]
        C --> SV[Services · regras de negócio]
        SV --> R[Repositories · Spring Data MongoDB]
        SV --> N[CobrancaNotifier · stub]
    end
    DB[(MongoDB Atlas)]
    A -- "HTTP /api" --> S
    R --> DB
    N -. "notifica" .-> EXT[Sistema de cobranças · externo]
```
