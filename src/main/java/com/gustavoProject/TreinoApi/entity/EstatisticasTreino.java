package com.gustavoProject.TreinoApi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "estatisticas_treino")
public class EstatisticasTreino {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "estatisticas_treino_seq")
    @SequenceGenerator(name = "estatisticas_treino_seq", sequenceName = "estatisticas_treino_seq", allocationSize = 1)
    @Column(name = "id_estatisticas_treino", nullable = false)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_treino", nullable = false, foreignKey = @ForeignKey(name = "fk_estatisticas_treino_treino"))
    private Treino treino;

    @ManyToOne
    @JoinColumn(name = "id_exercicio", nullable = false, foreignKey = @ForeignKey(name = "fk_estatisticas_treino_exercicio"))
    private Exercicio exercicio;
    private Integer numeroDeSeries;
    private Integer numeroDeRepeticoes;
    private Double cargaUtilizada;
    private LocalDateTime dataHoraExecucao;

    @PrePersist
    protected void onCreate() {
        dataHoraExecucao = LocalDateTime.now();
    }

}
