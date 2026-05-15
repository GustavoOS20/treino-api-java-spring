package com.gustavoProject.TreinoApi.service;

import com.gustavoProject.TreinoApi.dto.entrada.EstatisticasTreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.EstatisticasTreinoDTOSaida;


import java.util.List;

public interface EstatisticasService {
    EstatisticasTreinoDTOSaida estatisticasSalvar(EstatisticasTreinoDTO estatisticasDTO);
    EstatisticasTreinoDTOSaida estatisticasBuscarPorNome(String nome);
    List<EstatisticasTreinoDTOSaida> estatisticasBuscarPorTodos();
    void estatisticasDeletar(Long id);
    EstatisticasTreinoDTOSaida estatisticasAtualizar(Long id, EstatisticasTreinoDTO estatisticasDTO);
}
