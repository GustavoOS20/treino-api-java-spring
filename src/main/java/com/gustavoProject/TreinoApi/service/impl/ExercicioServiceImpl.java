package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.DTOId;
import com.gustavoProject.TreinoApi.dto.entrada.DTONome;
import com.gustavoProject.TreinoApi.dto.entrada.ExercicioDTO;
import com.gustavoProject.TreinoApi.dto.saida.ExercicioDTOSaida;
import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.repository.ExercicioRepository;
import com.gustavoProject.TreinoApi.service.ExercicioService;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExercicioServiceImpl implements ExercicioService {

    private final ExercicioRepository exercicioRepository;

    public ExercicioServiceImpl(ExercicioRepository exercicioRepository) {
        this.exercicioRepository = exercicioRepository;
    }

    @Override
    public List<ExercicioDTOSaida> exercicioBuscarPorNome(@NonNull DTONome nome) {
        return List.of(exercicioRepository.findByNomeContainingIgnoreCase(nome.nome()).stream().map(s-> new ExercicioDTOSaida(
                s.getId(),
                s.getNome(),
                s.getDescricao(),
                s.getGrupoMuscular())).toArray(ExercicioDTOSaida[]::new));
    }

    @Override
    public List<ExercicioDTOSaida> exercicioBuscarPorTodos() {
        return List.of(exercicioRepository.findAll().stream().map(n-> new ExercicioDTOSaida(
                n.getId(),
                n.getNome(),
                n.getDescricao(),
                n.getGrupoMuscular())).toArray(ExercicioDTOSaida[]::new));
    }
}
