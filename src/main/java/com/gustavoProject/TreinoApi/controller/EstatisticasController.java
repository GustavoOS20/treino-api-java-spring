package com.gustavoProject.TreinoApi.controller;

import com.gustavoProject.TreinoApi.dto.entrada.DTOId;
import com.gustavoProject.TreinoApi.dto.entrada.EstatisticasTreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.EstatisticasTreinoDTOSaida;
import com.gustavoProject.TreinoApi.service.EstatisticasService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estatisticas")
public class EstatisticasController {
    public EstatisticasService estatisticasService;
    public EstatisticasController(EstatisticasService estatisticasService) {
        this.estatisticasService = estatisticasService;
    }

    @PostMapping("/salvar")
    public EstatisticasTreinoDTOSaida estatisticasSalvar(@RequestBody EstatisticasTreinoDTO estatisticasDTO){
        return estatisticasService.estatisticasSalvar(estatisticasDTO);
    }

    @PostMapping
    public List<EstatisticasTreinoDTOSaida> estatisticasBuscarPorTodos(){
        return estatisticasService.estatisticasBuscarPorTodos();
    }

    @DeleteMapping("/deletar/{id}")
    public void estatisticaDeletar(@PathVariable DTOId id){
        estatisticasService.estatisticasDeletar(id);
    }

}
