package br.com.ifba.usuario.seguranca;

import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder.SecretKeyFactoryAlgorithm;

public final class Senhas {
    private static final String PREFIXO = "{pbkdf2-sha256-600000}";
    private static final Pbkdf2PasswordEncoder CODIFICADOR = new Pbkdf2PasswordEncoder(
            "", 16, 600000, SecretKeyFactoryAlgorithm.PBKDF2WithHmacSHA256);

    private Senhas() { }

    public static boolean protegida(String senha) {
        return senha != null && senha.startsWith(PREFIXO)
                && senha.substring(PREFIXO.length()).matches("[0-9a-f]{96}");
    }

    // Não gera um segundo hash ao editar um usuário sem trocar sua senha.
    public static String proteger(String senha) {
        if (senha == null || protegida(senha)) {
            return senha;
        }
        return PREFIXO + CODIFICADOR.encode(senha);
    }

    public static boolean confere(String informada, String armazenada) {
        return informada != null && protegida(armazenada)
                && CODIFICADOR.matches(informada, armazenada.substring(PREFIXO.length()));
    }
}
