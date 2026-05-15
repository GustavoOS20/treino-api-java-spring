package com.gustavoProject.TreinoApi.entity;

import com.gustavoProject.TreinoApi.enums.GrupoMuscular;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "exercicio")
public class Exercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "exercicio_seq")
    @SequenceGenerator(name = "exercicio_seq", sequenceName = "exercicio_seq", allocationSize = 1)
    @Column(name = "id_exercicio", nullable = false)
    private Long id;
    @Column(nullable = false)
    private String nome;
    private String descricao;
    @Column(nullable = false)
    private GrupoMuscular grupoMuscular;
    private String nomeDoGif;

    public Exercicio() {
    }
}
