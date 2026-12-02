package br.com.ifba.usuario.entity;

import br.com.ifba.util.BancoTeste;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import static org.junit.jupiter.api.Assertions.*;

@EnabledIfEnvironmentVariable(named = "POO_TEST_MIGRATIONS", matches = "true")
class MigrationsIntegracaoTest {
    @Test
    void aplicaQuatroMigrationsEValidaNovamenteSemReaplicar() {
        conferirHistorico();
        BancoTeste.fechar();
        conferirHistorico();
    }

    @Test
    void converteSenhaAntigaEMantemHashNaSegundaExecucao() throws Exception {
        var fonte = BancoTeste.contexto().getBean(javax.sql.DataSource.class);
        try (var conexao = fonte.getConnection()) {
            conexao.setAutoCommit(false);
            try {
                String login = "migration_" + java.util.UUID.randomUUID();
                try (var inserir = conexao.prepareStatement(
                        "insert into usuarios (tipo_usuario, nome, login, senha, data_cadastro) values ('Usuario', 'Migração', ?, ?, current_timestamp)")) {
                    inserir.setString(1, login);
                    inserir.setString(2, "legada123");
                    inserir.executeUpdate();
                }
                var contexto = org.mockito.Mockito.mock(org.flywaydb.core.api.migration.Context.class);
                org.mockito.Mockito.when(contexto.getConnection()).thenReturn(conexao);
                var migration = new db.migration.V4__proteger_senhas();
                migration.migrate(contexto);
                String hash = senhaGravada(conexao, login);
                assertNotEquals("legada123", hash);
                assertTrue(br.com.ifba.usuario.seguranca.Senhas.confere("legada123", hash));
                migration.migrate(contexto);
                assertEquals(hash, senhaGravada(conexao, login));
            } finally {
                conexao.rollback();
            }
        }
    }

    private String senhaGravada(java.sql.Connection conexao, String login) throws Exception {
        try (var consulta = conexao.prepareStatement("select senha from usuarios where login = ?")) {
            consulta.setString(1, login);
            try (var resultado = consulta.executeQuery()) {
                assertTrue(resultado.next());
                return resultado.getString(1);
            }
        }
    }

    private void conferirHistorico() {
        var em = BancoTeste.contexto().getBean(jakarta.persistence.EntityManagerFactory.class).createEntityManager();
        try {
            var historico = em.createNativeQuery("select version from flyway_schema_history where success order by installed_rank", String.class).getResultList();
            assertEquals(java.util.List.of("1", "2", "3", "4"), historico);
            assertEquals("NO", em.createNativeQuery("select is_nullable from information_schema.columns where table_schema = 'public' and table_name = 'usuarios' and column_name = 'login'").getSingleResult());
            assertEquals("NO", em.createNativeQuery("select is_nullable from information_schema.columns where table_schema = 'public' and table_name = 'usuarios' and column_name = 'data_cadastro'").getSingleResult());
        } finally {
            em.close();
        }
    }
}
