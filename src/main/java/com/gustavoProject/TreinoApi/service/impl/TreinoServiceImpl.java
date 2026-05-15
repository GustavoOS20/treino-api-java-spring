package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.TreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.entity.Treino;
import com.gustavoProject.TreinoApi.exception.classException.ErroAoInserirDados;
import com.gustavoProject.TreinoApi.repository.TreinoRepository;
import com.gustavoProject.TreinoApi.service.TreinoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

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
    public TreinoDTOSaida treinoBuscarPorNome(String nome) {
        Treino treino = treinoRepository.findByNome(nome);
        return new TreinoDTOSaida(treino.getId(), treino.getNome(), treino.getExercicios());
    }

    @Override
    public List<TreinoDTOSaida> treinoBuscarPorTodos() {
        return List.of(treinoRepository.findAll().stream().map(treino -> new TreinoDTOSaida(treino.getId(), treino.getNome(), treino.getExercicios())).toArray(TreinoDTOSaida[]::new));
    }

    @Override
    public void treinoDeletar(Long id) {
        treinoRepository.deleteById(id);
    }

    @Override
    public void treinoAtualizarNome(Long id, String nome) {
        treinoRepository.atualizarNomeTreino(id, nome);
    }

    @Override
    public void treinoAtualizarExercicios(Long id, List<Exercicio> exercicios) {
        treinoRepository.atualizarExerciciosTreino(id, exercicios);
    }

}
