package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.EstatisticasTreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.EstatisticasTreinoDTOSaida;
import com.gustavoProject.TreinoApi.repository.EstatisticasTreinoRepository;
import com.gustavoProject.TreinoApi.service.EstatisticasService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstatisticasServiceImpl implements EstatisticasService {

    private final EstatisticasTreinoRepository estatisticasTreinoRepository;
    public EstatisticasServiceImpl(EstatisticasTreinoRepository estatisticasTreinoRepository) {
        this.estatisticasTreinoRepository = estatisticasTreinoRepository;
    }

    @Override
    public EstatisticasTreinoDTOSaida estatisticasSalvar(EstatisticasTreinoDTO estatisticasDTO) {
        return null;
    }

    @Override
    public EstatisticasTreinoDTOSaida estatisticasBuscarPorNome(String nome) {
        return null;
    }

    @Override
    public List<EstatisticasTreinoDTOSaida> estatisticasBuscarPorTodos() {
        return List.of();
    }

    @Override
    public void estatisticasDeletar(Long id) {

    }

    @Override
    public EstatisticasTreinoDTOSaida estatisticasAtualizar(Long id, EstatisticasTreinoDTO estatisticasDTO) {
        return null;
    }
}
