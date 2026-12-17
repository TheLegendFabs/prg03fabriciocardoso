# Diagrama de classes — Gestão de Chamados

```mermaid
classDiagram
    class PersistenceEntity {
        <<abstract>>
        +Long id
    }
    class Usuario {
        +String nome
        +String cpf
        +String login
        +String senha
        +Status status
        +Perfil perfilAtivo
        +Setor setor
        +List~Perfil~ perfis
    }
    class Solicitante
    class Tecnico
    class Perfil {
        +String nome
        +String descricao
    }
    class Setor {
        +String nome
        +boolean ativo
    }
    class Chamado {
        +String titulo
        +String descricao
        +LocalDateTime dataAbertura
        +String parecerTecnico
        +Usuario solicitante
        +Usuario tecnico
        +Setor setor
        +CategoriaChamado categoria
        +PrioridadeChamado prioridade
        +StatusChamado status
    }
    class ObservacaoChamado {
        +String texto
        +LocalDateTime dataRegistro
        +Chamado chamado
        +Usuario usuario
    }
    class CategoriaChamado {
        +String nome
        +boolean ativo
    }
    class PrioridadeChamado {
        +String nome
        +boolean ativo
    }
    class StatusChamado {
        +String nome
    }
    class Status {
        <<enumeration>>
        ATIVO
        INATIVO
    }

    PersistenceEntity <|-- Usuario
    PersistenceEntity <|-- Perfil
    PersistenceEntity <|-- Setor
    PersistenceEntity <|-- Chamado
    PersistenceEntity <|-- ObservacaoChamado
    PersistenceEntity <|-- CategoriaChamado
    PersistenceEntity <|-- PrioridadeChamado
    PersistenceEntity <|-- StatusChamado
    Usuario <|-- Solicitante
    Usuario <|-- Tecnico
    Usuario "*" -- "*" Perfil : perfis
    Usuario "0..*" --> "0..1" Perfil : perfil ativo
    Usuario "0..*" --> "0..1" Setor : setor
    Usuario "0..*" --> "1" Chamado : solicitante
    Usuario "0..*" --> "0..1" Chamado : técnico
    Setor "1" --> "0..*" Chamado : setor de origem
    CategoriaChamado "1" --> "0..*" Chamado : categoria
    PrioridadeChamado "1" --> "0..*" Chamado : prioridade
    StatusChamado "1" --> "0..*" Chamado : status
    Chamado "1" --> "0..*" ObservacaoChamado : observações
    Usuario "1" --> "0..*" ObservacaoChamado : registra
```
