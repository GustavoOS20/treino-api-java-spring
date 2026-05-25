package com.gustavoProject.TreinoApi.service;

import com.gustavoProject.TreinoApi.dto.entrada.DTOId;
import com.gustavoProject.TreinoApi.dto.entrada.DTONome;
import com.gustavoProject.TreinoApi.dto.entrada.ExercicioDTO;
import com.gustavoProject.TreinoApi.dto.saida.ExercicioDTOSaida;

import java.util.List;

public interface ExercicioService {
    List<ExercicioDTOSaida>exercicioBuscarPorNome(DTONome nome);
    List<ExercicioDTOSaida> exercicioBuscarPorTodos();
}
