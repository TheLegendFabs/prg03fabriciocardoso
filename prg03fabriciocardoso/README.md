# Sistema de Chamados de TI

## Atividade 13 - Polimorfismo

**Justificativa da Sobrecarga (Task 04):**
O construtor vazio atende telas onde os dados são preenchidos aos poucos. O construtor com parâmetros (`nome`, `login`, `senha`) atende situações onde o usuário precisa ser criado com as informações de acesso.

## Módulo de Chamados

A tela principal permite abrir chamados, consultar a fila, alterar o status e registrar observações. A administração de usuários continua na tela de listagem, com edição dos dados e da senha, ativação/desativação, exclusão e atribuição de perfil e setor.

As migrations V5 e V6 criam a estrutura do módulo, os setores, os status e as observações. A migration V6 permite que chamados novos não precisem de categoria ou prioridade, preservando os campos antigos e os dados já cadastrados. As telas seguem o fluxo Swing → Controller → Service → Repository → entidades JPA. O banco continua sendo atualizado pelo Flyway e validado pelo Hibernate.

### Relações do banco

1. Usuário e perfil: muitos para muitos, pela tabela usuario_perfis.
2. Usuário e perfil ativo: muitos para um.
3. Usuário e setor: muitos para um.
4. Chamado e solicitante: muitos para um usuário.
5. Chamado e setor: muitos para um setor.
6. Chamado e status: muitos para um status.
7. Observação e chamado: muitas para um chamado.
8. Observação e autor: muitas para um usuário.

O sistema exige perfil de solicitante para abrir chamados e perfil de técnico ou administrador para mudar o status. O fluxo de status é ABERTO → EM_ANDAMENTO → RESOLVIDO.
