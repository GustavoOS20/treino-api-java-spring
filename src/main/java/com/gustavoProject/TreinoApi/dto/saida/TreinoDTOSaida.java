package com.gustavoProject.TreinoApi.dto.saida;

import com.gustavoProject.TreinoApi.entity.Exercicio;

import java.util.List;

public record TreinoDTOSaida(
        Long id,
        String nome,
        List<Exercicio> exercicios
) {
}
