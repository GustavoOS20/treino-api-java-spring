package com.gustavoProject.TreinoApi.dto.entrada;

import java.time.LocalDateTime;

public record EstatisticasTreinoDTO(
        String nomeTreino,
        String nomeExercicio,
        Integer repeticoes,
        Integer series,
        Double carga,
        LocalDateTime dataExecucao
) {
}
