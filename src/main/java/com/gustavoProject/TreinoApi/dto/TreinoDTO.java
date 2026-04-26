package com.gustavoProject.TreinoApi.dto;

import com.gustavoProject.TreinoApi.entity.Exercicio;

import java.util.List;

public record TreinoDTO(
        String nome,
        List<Exercicio> exercicios) {
}
