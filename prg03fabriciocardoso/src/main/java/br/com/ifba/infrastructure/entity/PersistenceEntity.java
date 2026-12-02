package br.com.ifba.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;

@MappedSuperclass
public class PersistenceEntity {
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Compatibilidade com os testes em memória, mantidos sem alterações.
    public void setId(Long id) { this.id = id; }
}
