package db.migration;

import br.com.ifba.usuario.seguranca.Senhas;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;

public class V4__proteger_senhas extends BaseJavaMigration {
    @Override
    public void migrate(Context context) throws Exception {
        try (var consulta = context.getConnection().prepareStatement("select id, senha from usuarios");
             var atualizacao = context.getConnection().prepareStatement("update usuarios set senha = ? where id = ?");
             var usuarios = consulta.executeQuery()) {
            while (usuarios.next()) {
                String senha = usuarios.getString("senha");
                if (senha != null && !Senhas.protegida(senha)) {
                    atualizacao.setString(1, Senhas.proteger(senha));
                    atualizacao.setLong(2, usuarios.getLong("id"));
                    atualizacao.executeUpdate();
                }
            }
        }
    }
}
