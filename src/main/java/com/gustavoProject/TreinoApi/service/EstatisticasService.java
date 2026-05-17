package com.gustavoProject.TreinoApi.service;

import com.gustavoProject.TreinoApi.dto.entrada.DTOId;
import com.gustavoProject.TreinoApi.dto.entrada.EstatisticasTreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.EstatisticasTreinoDTOSaida;


import java.util.List;

public interface EstatisticasService {
    EstatisticasTreinoDTOSaida estatisticasSalvar(EstatisticasTreinoDTO estatisticasDTO);
    List<EstatisticasTreinoDTOSaida> estatisticasBuscarPorTodos();
    void estatisticasDeletar(DTOId id);
}
