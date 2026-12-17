package br.com.ifba.setor.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "setores")
@Getter
@Setter
@NoArgsConstructor
public class Setor extends PersistenceEntity {
    @Column(nullable = false, unique = true)
    private String nome;
    @Column(nullable = false)
    private boolean ativo = true;

    public Setor(String nome) { this.nome = nome; }

    @Override
    public String toString() { return nome; }
}
