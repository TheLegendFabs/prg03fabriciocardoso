# Sistema de Chamados de TI

## Atividade 13 - Polimorfismo

**Justificativa da Sobrecarga (Task 04):** 
tores na classe `Usuario`. O construtor vazio atende telas onde os dados são preenchidos aos poucos (como na interface gráfica). O construtor com parâmetros (`nome`, `login`, `senha`) atende situações no backend ou banco de dados onde um usuário não pode ser instanciado sem as informações obrigatórias de acesso.
## Módulo de Chamados

A tela principal permite abrir chamados, consultar a fila, alterar o status e registrar observações. A administração de usuários continua na tela de listagem, com edição dos dados e da senha, ativação/desativação, exclusão e atribuição de perfil e setor.

A migration V5__criar_chamados.sql cria os setores Recepção, Call Center, Financeiro e Almoxarifado; categorias, prioridades, status e observações. As telas seguem o fluxo Swing → Controller → Service → Repository → entidades JPA. O banco continua sendo atualizado pelo Flyway e validado pelo Hibernate.

### Relações do banco

1. Usuário e perfil: muitos para muitos, pela tabela usuario_perfis.
2. Usuário e perfil ativo: muitos para um.
3. Usuário e setor: muitos para um.
4. Chamado e solicitante: muitos para um usuário.
5. Chamado e técnico: muitos para um usuário.
6. Chamado e setor: muitos para um setor.
7. Chamado e categoria: muitos para uma categoria.
8. Chamado e prioridade: muitos para uma prioridade.
9. Chamado e status: muitos para um status.
10. Observação e chamado: muitas para um chamado.
11. Observação e autor: muitas para um usuário.

O sistema exige perfil de solicitante para abrir chamados e perfil de técnico ou administrador para mudar o status. A resolução exige parecer com pelo menos 10 caracteres. As mudanças permitidas nesta versão são ABERTO → EM_ANDAMENTO → RESOLVIDO → FECHADO.
