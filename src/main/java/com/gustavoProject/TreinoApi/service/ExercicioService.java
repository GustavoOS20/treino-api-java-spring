package com.gustavoProject.TreinoApi.service;

import com.gustavoProject.TreinoApi.dto.entrada.ExercicioDTO;
import com.gustavoProject.TreinoApi.dto.saida.ExercicioDTOSaida;

import java.util.List;

public interface ExercicioService {
    ExercicioDTOSaida exercicioSalvar(ExercicioDTO exercicioDTO);
    ExercicioDTOSaida exercicioBuscarPorNome(String nome);
    List<ExercicioDTOSaida> exercicioBuscarPorTodos();
    void exercicioDeletar(Long id);
    ExercicioDTOSaida exercicioAtualizar(Long id, ExercicioDTO exercicioDTO);
}
