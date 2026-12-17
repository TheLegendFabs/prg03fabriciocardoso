package br.com.ifba.usuario.entity;

import jakarta.persistence.*;
import br.com.ifba.infrastructure.entity.PersistenceEntity;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "perfis")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Perfil extends PersistenceEntity {
    @Getter @Setter
    private String nome;
    @Getter @Setter
    private String descricao;

    @Override
    public String toString() {
        return nome;
    }
}
