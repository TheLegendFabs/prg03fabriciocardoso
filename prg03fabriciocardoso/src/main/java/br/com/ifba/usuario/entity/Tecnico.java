package br.com.ifba.usuario.entity;

import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import jakarta.persistence.DiscriminatorValue;

@Entity
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@DiscriminatorValue("TECNICO")
public class Tecnico extends Usuario {

    @Override
    public String obterPapel() {
        return "Técnico de TI";
    }

}
