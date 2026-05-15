package com.gustavoProject.TreinoApi.service;

import com.gustavoProject.TreinoApi.dto.entrada.TreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.entity.Exercicio;

import java.util.List;

public interface TreinoService {
    TreinoDTOSaida treinoSalvar(TreinoDTO treinoDTO);
    TreinoDTOSaida treinoBuscarPorNome(String nome);
    List<TreinoDTOSaida> treinoBuscarPorTodos();
    void treinoDeletar(Long id);
    void treinoAtualizarNome(Long id, String nome);
    void treinoAtualizarExercicios(Long id, List<Exercicio> exercicios);
}
