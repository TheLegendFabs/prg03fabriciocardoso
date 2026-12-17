package br.com.ifba;

import br.com.ifba.login.view.LoginView;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@Slf4j
public class ProjetoApplication {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            ConfigurableApplicationContext context =
                    new SpringApplicationBuilder(ProjetoApplication.class)
                            .headless(false)
                            .run(args);
            LoginView tela = context.getBean(LoginView.class);
            tela.setVisible(true);
            log.info("Tela de login aberta.");
        });
    }
}
