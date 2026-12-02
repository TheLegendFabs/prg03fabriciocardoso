# Atividade 24 — Lombok e Log

Adicionei o Lombok e troquei os métodos repetidos por anotações. Também organizei os logs e conferi se o projeto continuava funcionando.

## O que fiz

- Coloquei o Lombok no `pom.xml` como `provided`, com o processador de anotações configurado.
- Usei `@Getter` e `@Setter` nos campos, sem usar `@Data`.
- Usei os construtores do Lombok e tirei os construtores repetidos dos Services e Controllers com `@RequiredArgsConstructor`.
- Usei `@ToString` sem a senha. Mantive a comparação de usuários pelo login, então a senha também não entra em `equals` e `hashCode`.
- Troquei os registros antigos por `@Slf4j`, com mensagens nos níveis INFO, DEBUG, WARN e ERROR, usando `{}`.
- Configurei a gravação em `logs/app.log` e retirei as mensagens do Hibernate do console da aplicação.

## Conferência

Os 46 testes passaram antes e depois da mudança, sem falhas e sem testes pulados. Também executei os 46 no NetBeans e abri a tela do sistema.

Não alterei nenhum arquivo de `src/test`. O getter gerado pelo Lombok foi usado na compilação e nos testes.

No resumo do código, foram **170 linhas removidas e 167 adicionadas**, em 23 arquivos. O saldo foi de 3 linhas a menos, já contando as anotações, os logs e a configuração nova. Esse total compara `e3f6a70` com `13d8aac`, antes de acrescentar esta documentação e os prints.

Mantive o `setId` que já existia, porque os testes em memória usam esse método. O campo `id` recebeu somente `@Getter`, sem `@Setter`. Em `Solicitante` e `Tecnico`, que não têm campos próprios, usei apenas `@NoArgsConstructor`: colocar também `@AllArgsConstructor` geraria dois construtores iguais.

## Evidências

- [Resumo do git diff e arquivos alterados](evidencias/diff.png): não há arquivos de `src/test` na lista.
- [Barra verde dos 46 testes](evidencias/testes.png).
- [Aplicação aberta](evidencias/aplicacao.png).
- [Console da aplicação sem mensagens do Hibernate](evidencias/console.png).
- [Quatro níveis de log](evidencias/logs.png).
- [Trecho real de logs/app.log](evidencias/logs.txt). Os erros desse trecho vieram dos testes que simulam falhas no banco.
- [Saída do git diff --stat](evidencias/diff.txt).
- [Diff vazio dos testes](evidencias/testes-sem-alteracoes.diff).

## Como executei

Com o PostgreSQL local configurado em `application-local.properties`, executei no PowerShell, na raiz do repositório:

```powershell
$env:POO_TEST_POSTGRES = 'true'
$env:POO_TEST_MIGRATIONS = 'true'
mvn -f prg03fabriciocardoso/pom.xml clean test -Dpoo.jdbc.url=jdbc:postgresql://localhost:5432/chamados_poo_migrations_teste
```

As credenciais locais e os arquivos de execução em `logs/` ficam fora do Git. Salvei apenas o trecho dos logs usado como evidência.

A branch usada foi `feature/atividade-24-spring-data`, conforme o nome pedido na atividade.
