package com.gustavoProject.TreinoApi.dto.entrada;

import com.gustavoProject.TreinoApi.entity.Exercicio;

import java.util.List;

public record DTOAtualizarExercicio(Long id, List<Exercicio> exercicios) {
}
