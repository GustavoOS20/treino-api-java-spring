package com.gustavoProject.TreinoApi.dto.entrada;

import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.entity.Treino;

import java.time.LocalDateTime;

public record EstatisticasTreinoDTO(
        Treino nomeTreino,
        Exercicio nomeExercicio,
        Integer repeticoes,
        Integer series,
        Double carga
) {
}
