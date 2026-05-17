package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.*;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.entity.Treino;
import com.gustavoProject.TreinoApi.repository.TreinoRepository;
import com.gustavoProject.TreinoApi.service.TreinoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TreinoServiceImpl implements TreinoService {
    private final TreinoRepository treinoRepository;

    public TreinoServiceImpl(TreinoRepository treinoRepository) {
        this.treinoRepository = treinoRepository;
    }

    @Override
    public TreinoDTOSaida treinoSalvar(TreinoDTO treinoDTO) {
        Treino treino = new Treino();
        treino.setNome(treinoDTO.nome());
        List<Exercicio> exercicios = new ArrayList<>(treinoDTO.exercicios());
        treino.setExercicios(exercicios);
        Treino treinoSalvo = treinoRepository.save(treino);
        return new TreinoDTOSaida(treinoSalvo.getId(), treinoSalvo.getNome(), treinoSalvo.getExercicios());
    }

    @Override
    public TreinoDTOSaida treinoBuscarPorNome(DTONome nome) {
        Treino treino = treinoRepository.findByNome(nome.nome());
        return new TreinoDTOSaida(treino.getId(), treino.getNome(), treino.getExercicios());
    }

    @Override
    public List<TreinoDTOSaida> treinoBuscarPorTodos() {
        return List.of(treinoRepository.findAll().stream().map(treino -> new TreinoDTOSaida(treino.getId(), treino.getNome(), treino.getExercicios())).toArray(TreinoDTOSaida[]::new));
    }

    @Override
    public void treinoDeletar(DTOId id) {
        treinoRepository.deleteById(id.id());
    }

    @Override
    public void treinoAtualizarNome(DTOAtualizarNome atualizarNome) {
        treinoRepository.atualizarNomeTreino(atualizarNome.id(), atualizarNome.nome());
    }

    @Override
    public void treinoAtualizarExercicios(DTOAtualizarExercicio atualizarExercicio) {
        treinoRepository.atualizarExerciciosTreino(atualizarExercicio.id(), atualizarExercicio.exercicios());
    }

}
