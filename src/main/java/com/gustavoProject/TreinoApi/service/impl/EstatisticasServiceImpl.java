package com.gustavoProject.TreinoApi.service.impl;

import com.gustavoProject.TreinoApi.dto.entrada.DTOId;
import com.gustavoProject.TreinoApi.dto.entrada.EstatisticasTreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.EstatisticasTreinoDTOSaida;
import com.gustavoProject.TreinoApi.entity.EstatisticasTreino;
import com.gustavoProject.TreinoApi.repository.EstatisticasTreinoRepository;
import com.gustavoProject.TreinoApi.service.EstatisticasService;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstatisticasServiceImpl implements EstatisticasService {

    private final EstatisticasTreinoRepository estatisticasTreinoRepository;
    public EstatisticasServiceImpl(EstatisticasTreinoRepository estatisticasTreinoRepository) {
        this.estatisticasTreinoRepository = estatisticasTreinoRepository;
    }

    @Override
    public EstatisticasTreinoDTOSaida estatisticasSalvar(@NonNull EstatisticasTreinoDTO estatisticasDTO) {
        EstatisticasTreino estatisticasTreino = new EstatisticasTreino();
        estatisticasTreino.setCargaUtilizada(estatisticasDTO.carga());
        estatisticasTreino.setTreino(estatisticasDTO.nomeTreino());
        estatisticasTreino.setExercicio(estatisticasDTO.nomeExercicio());
        estatisticasTreino.setNumeroDeSeries(estatisticasDTO.series());
        estatisticasTreino.setNumeroDeRepeticoes(estatisticasDTO.repeticoes());
        estatisticasTreinoRepository.save(estatisticasTreino);
        return new EstatisticasTreinoDTOSaida(estatisticasTreino.getId(), estatisticasTreino.getTreino(), estatisticasTreino.getExercicio(), estatisticasTreino.getNumeroDeRepeticoes(), estatisticasTreino.getNumeroDeSeries(), estatisticasTreino.getCargaUtilizada(), estatisticasTreino.getDataHoraExecucao());
    }

    @Override
    public List<EstatisticasTreinoDTOSaida> estatisticasBuscarPorTodos() {
        return List.of(
                estatisticasTreinoRepository.findAll().stream().map(estatisticasTreino -> new EstatisticasTreinoDTOSaida(estatisticasTreino.getId(), estatisticasTreino.getTreino(), estatisticasTreino.getExercicio(), estatisticasTreino.getNumeroDeRepeticoes(), estatisticasTreino.getNumeroDeSeries(), estatisticasTreino.getCargaUtilizada(), estatisticasTreino.getDataHoraExecucao())).toArray(EstatisticasTreinoDTOSaida[]::new)
        );
    }

    @Override
    public void estatisticasDeletar(@NonNull DTOId id) {
        estatisticasTreinoRepository.deleteById(id.id());
    }
}
