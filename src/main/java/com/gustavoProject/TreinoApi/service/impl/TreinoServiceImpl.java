package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.*;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.entity.Treino;
import com.gustavoProject.TreinoApi.repository.TreinoRepository;
import com.gustavoProject.TreinoApi.service.TreinoService;
import org.springframework.lang.NonNull;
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
    public TreinoDTOSaida treinoSalvar(@NonNull TreinoDTO treinoDTO) {
        Treino treino = new Treino();
        treino.setNome(treinoDTO.nome());
        List<Exercicio> exercicios = new ArrayList<>(treinoDTO.exercicios());
        treino.setExercicios(exercicios);
        Treino treinoSalvo = treinoRepository.save(treino);
        return new TreinoDTOSaida(treinoSalvo.getId(), treinoSalvo.getNome(), treinoSalvo.getExercicios());
    }

    @Override
    public TreinoDTOSaida treinoBuscarPorNome(@NonNull DTONome nome) {
        Treino treino = treinoRepository.findByNome(nome.nome());
        return new TreinoDTOSaida(treino.getId(), treino.getNome(), treino.getExercicios());
    }

    @Override
    public List<TreinoDTOSaida> treinoBuscarPorTodos() {
        return List.of(treinoRepository.findAll().stream().map(treino -> new TreinoDTOSaida(treino.getId(), treino.getNome(), treino.getExercicios())).toArray(TreinoDTOSaida[]::new));
    }

    @Override
    public void treinoDeletar(@NonNull DTOId id) {
        treinoRepository.deleteById(id.id());
    }

    @Override
    public TreinoDTOSaida treinoAtualizarNome(@NonNull DTOId id, @NonNull DTONome atualizarNome) {
        treinoRepository.atualizarNomeTreino(id.id(), atualizarNome.nome());
        return new TreinoDTOSaida(id.id(), atualizarNome.nome(), treinoBuscarPorNome(new DTONome(atualizarNome.nome())).exercicios());
    }

    @Override
    public TreinoDTOSaida treinoAtualizarExercicios(@NonNull DTOId id ,@NonNull DTOAtualizarExercicio atualizarExercicio) {
        treinoRepository.atualizarExerciciosTreino(id.id(), atualizarExercicio.exercicios());
        return new TreinoDTOSaida(id.id(), treinoBuscarPorId(id).nome(), treinoBuscarPorId(id).exercicios());
    }

    @Override
    public TreinoDTOSaida treinoBuscarPorId(@NonNull DTOId id) {
         return treinoRepository.findById(id.id()).map(treino -> new TreinoDTOSaida(treino.getId(), treino.getNome(), treino.getExercicios())).orElseThrow();
    }

}
