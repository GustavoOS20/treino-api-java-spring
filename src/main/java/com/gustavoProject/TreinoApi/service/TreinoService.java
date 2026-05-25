package com.gustavoProject.TreinoApi.service;

import com.gustavoProject.TreinoApi.dto.entrada.*;
import com.gustavoProject.TreinoApi.dto.saida.ExercicioDTOSaida;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.entity.Exercicio;

import java.util.List;

public interface TreinoService {
    TreinoDTOSaida treinoSalvar(TreinoDTO treinoDTO);
    TreinoDTOSaida treinoBuscarPorNome(DTONome nome);
    TreinoDTOSaida treinoBuscarPorId(DTOId id);
    List<TreinoDTOSaida> treinoBuscarPorTodos();
    void treinoDeletar(DTOId id);
    TreinoDTOSaida treinoAtualizarNome(DTOId ID, DTONome atualizarNome);
    TreinoDTOSaida treinoAtualizarExercicios(DTOId id ,DTOAtualizarExercicio atualizarExercicio);
}
