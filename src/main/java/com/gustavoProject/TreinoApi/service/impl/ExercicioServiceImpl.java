package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.ExercicioDTO;
import com.gustavoProject.TreinoApi.dto.saida.ExercicioDTOSaida;
import com.gustavoProject.TreinoApi.repository.ExercicioRepository;
import com.gustavoProject.TreinoApi.service.ExercicioService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExercicioServiceImpl implements ExercicioService {

    private final ExercicioRepository exercicioRepository;

    public ExercicioServiceImpl(ExercicioRepository exercicioRepository) {
        this.exercicioRepository = exercicioRepository;
    }

    @Override
    public ExercicioDTOSaida exercicioSalvar(ExercicioDTO exercicioDTO) {
        return null;
    }

    @Override
    public ExercicioDTOSaida exercicioBuscarPorNome(String nome) {
        return null;
    }

    @Override
    public List<ExercicioDTOSaida> exercicioBuscarPorTodos() {
        return List.of();
    }

    @Override
    public void exercicioDeletar(Long id) {

    }

    @Override
    public ExercicioDTOSaida exercicioAtualizar(Long id, ExercicioDTO exercicioDTO) {
        return null;
    }
}
