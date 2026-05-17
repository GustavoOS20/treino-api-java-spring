package com.gustavoProject.TreinoApi.dto.saida;

import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.entity.Treino;

import java.time.LocalDateTime;

public record EstatisticasTreinoDTOSaida(
        Long id,
        Treino nomeTreino,
        Exercicio nomeExercicio,
        Integer repeticoes,
        Integer series,
        Double carga,
        LocalDateTime dataExecucao
) {
}
