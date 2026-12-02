package br.com.ifba.usuario.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("TECNICO")
public class Tecnico extends Usuario {

    @Override
    public String obterPapel() {
        return "Técnico de TI";
    }

}
