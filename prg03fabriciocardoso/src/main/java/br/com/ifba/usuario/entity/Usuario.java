package br.com.ifba.usuario.entity;

import br.com.ifba.usuario.inteface.Autenticavel;
import br.com.ifba.usuario.seguranca.Senhas;
import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.setor.entity.Setor;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_usuario")
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"senha", "perfis", "perfilAtivo", "setor"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class Usuario extends PersistenceEntity implements Autenticavel {
    @Getter @Setter
    private String nome;
    @Getter @Setter
    private String cpf;
    @Getter @Setter
    private String genero;
    @Getter @Setter
    private String dataNascimento;
    @Getter @Setter
    private String telefone;
    @Getter @Setter
    private String email;

    @Getter @Setter
    @EqualsAndHashCode.Include
    @Column(unique = true, nullable = false)
    private String login;

    @Getter @Setter
    private String senha;

    @Getter
    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private LocalDateTime dataCadastro = LocalDateTime.now();

    @Getter @Setter
    @Enumerated(EnumType.STRING)
    private Status status = Status.INATIVO;

    @Getter @Setter
    @ManyToOne
    @JoinColumn(name = "perfil_ativo_id")
    private Perfil perfilAtivo;

    @Getter @Setter
    @ManyToOne
    @JoinColumn(name = "setor_id")
    private Setor setor;

    @ManyToMany
    @JoinTable(name = "usuario_perfis",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "perfil_id"))
    private List<Perfil> perfis = new ArrayList<>();

    // Mantém a assinatura usada pelas telas e pelos testes existentes.
    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    @PrePersist
    @PreUpdate
    public void protegerSenha() {
        this.senha = Senhas.proteger(this.senha);
    }

    @Override
    public boolean autenticar(String loginDigitado, String senhaDigitada) {
        protegerSenha();
        return this.login != null && this.login.equals(loginDigitado)
                && Senhas.confere(senhaDigitada, this.senha);
    }

    public void adicionarPerfil(Perfil perfil) {
        if (perfil == null) return;
        boolean jaAdicionado = this.perfis.stream().anyMatch(atual ->
                atual.getId() != null && atual.getId().equals(perfil.getId()));
        if (!jaAdicionado) this.perfis.add(perfil);
    }

    public int getQuantidadePerfis() {
        return this.perfis.size();
    }

    public String obterPapel() {
        return "Usuário Padrão";
    }
}
