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
@DiscriminatorValue("SOLICITANTE")
public class Solicitante extends Usuario {

    @Override
    public String obterPapel() {
        return "Solicitante de Suporte";
    }
}
