package br.com.ifba.chamado.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "observacoes_chamado")
@Getter
@Setter
@NoArgsConstructor
public class ObservacaoChamado extends PersistenceEntity {
    @Column(nullable = false, length = 1000)
    private String texto;
    @Column(name = "data_registro", nullable = false)
    private LocalDateTime dataRegistro;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "chamado_id", nullable = false)
    private Chamado chamado;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @PrePersist
    private void preencherData() {
        if (dataRegistro == null) dataRegistro = LocalDateTime.now();
    }
}
