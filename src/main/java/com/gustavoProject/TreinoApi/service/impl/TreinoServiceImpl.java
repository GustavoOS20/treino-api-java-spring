package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.TreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.repository.TreinoRepository;
import com.gustavoProject.TreinoApi.service.TreinoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreinoServiceImpl implements TreinoService {
    private final TreinoRepository treinoRepository;

    public TreinoServiceImpl(TreinoRepository treinoRepository) {
        this.treinoRepository = treinoRepository;
    }

    @Override
    public TreinoDTOSaida treinoSalvar(TreinoDTO treinoDTO) {
        return null;
    }

    @Override
    public TreinoDTOSaida treinoBuscarPorNome(String nome) {
        return null;
    }

    @Override
    public List<TreinoDTOSaida> treinoBuscarPorTodos() {
        return List.of();
    }

    @Override
    public void treinoDeletar(Long id) {

    }

    @Override
    public TreinoDTOSaida treinoAtualizar(Long id, TreinoDTO treinoDTO) {
        return null;
    }
}
