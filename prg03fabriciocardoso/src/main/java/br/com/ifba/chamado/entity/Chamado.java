package br.com.ifba.chamado.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.setor.entity.Setor;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chamados")
@Getter
@Setter
@NoArgsConstructor
public class Chamado extends PersistenceEntity {
    @Column(nullable = false, length = 120)
    private String titulo;
    @Column(nullable = false, length = 2000)
    private String descricao;
    @Column(name = "data_abertura", nullable = false)
    private LocalDateTime dataAbertura;
    @Column(name = "parecer_tecnico", length = 2000)
    private String parecerTecnico;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "solicitante_id", nullable = false)
    private Usuario solicitante;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tecnico_id")
    private Usuario tecnico;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "setor_id", nullable = false)
    private Setor setor;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaChamado categoria;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prioridade_id", nullable = false)
    private PrioridadeChamado prioridade;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "status_id", nullable = false)
    private StatusChamado status;

    @PrePersist
    private void preencherData() {
        if (dataAbertura == null) dataAbertura = LocalDateTime.now();
    }
}
