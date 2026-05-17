package com.gustavoProject.TreinoApi.service;

import com.gustavoProject.TreinoApi.dto.entrada.*;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.entity.Exercicio;

import java.util.List;

public interface TreinoService {
    TreinoDTOSaida treinoSalvar(TreinoDTO treinoDTO);
    TreinoDTOSaida treinoBuscarPorNome(DTONome nome);
    List<TreinoDTOSaida> treinoBuscarPorTodos();
    void treinoDeletar(DTOId id);
    void treinoAtualizarNome(DTOAtualizarNome atualizarNome);
    void treinoAtualizarExercicios(DTOAtualizarExercicio atualizarExercicio);
}
