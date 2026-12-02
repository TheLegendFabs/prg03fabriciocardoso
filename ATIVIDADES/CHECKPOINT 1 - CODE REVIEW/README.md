# Checkpoint 1 - Code Review

Correções da Issue #24 recebida de Luara, na branch `fix/code-review`.

- As senhas são protegidas com hash antes de gravar, inclusive ao cadastrar técnicos e solicitantes.
- A autenticação confere o hash. A senha mestre fixa do técnico foi removida para não permitir acesso sem a senha cadastrada.
- A migration V4 converte as senhas antigas e mantém os hashes existentes.
- A edição sem nova senha mantém o hash anterior.
- O validador recusa campos nulos ou em branco sem lançar NullPointerException.
- Mantive o mínimo de seis caracteres como regra atual da atividade. Não acrescentei exigências de letras, números ou símbolos nesta correção.
- Mantive a organização do repositório e o EntityGraph citados no elogio.

Usei PBKDF2-HMAC-SHA256 da biblioteca Spring Security Crypto, com salt aleatório de 16 bytes e 600.000 iterações. Referência: [OWASP Password Storage](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html).

## Validação

Resultado em 02/12/2026: 46 testes passaram, sem falhas, erros ou testes ignorados.

Os testes cobrem hash e autenticação, troca e preservação de senha, campos nulos, conversão de senhas antigas, migrations e CRUD no PostgreSQL.

Para repetir a bateria completa, no módulo Maven, configure a senha no arquivo local ignorado pelo Git, use `POO_TEST_POSTGRES=true` e `POO_TEST_MIGRATIONS=true` e execute:

```text
mvn -Dpoo.jdbc.url=jdbc:postgresql://localhost:5432/chamados_poo_migrations_teste test
```

Os testes de banco usam somente `chamados_poo_migrations_teste`. A configuração local e as credenciais não fazem parte do commit.
