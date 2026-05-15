package com.gustavoProject.TreinoApi.dto.saida;

import java.time.LocalDateTime;

public record EstatisticasTreinoDTOSaida(
        Long id,
        String nomeTreino,
        String nomeExercicio,
        Integer repeticoes,
        Integer series,
        Double carga,
        LocalDateTime dataExecucao
) {
}
