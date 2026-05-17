package com.gustavoProject.TreinoApi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "treino")
public class Treino {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "treino_seq")
    @SequenceGenerator(name = "treino_seq", sequenceName = "treino_seq", allocationSize = 1)
    @Column(name = "id_treino", nullable = false)
    private Long id;
    @Column(unique = true, nullable = false)
    private String nome;

    @ManyToMany
    @JoinTable(
        name = "treino_exercicio",
        joinColumns = @JoinColumn(
                name = "id_treino",
                foreignKey = @ForeignKey(name = "fk_treino_exercicio_treino")
        ),
        inverseJoinColumns = @JoinColumn(
                name = "id_exercicio",
                foreignKey = @ForeignKey(name = "fk_treino_exercicio_exercicio")
        )
    )
    private List<Exercicio> exercicios = new ArrayList<>();

    public Treino() {
    }
}
