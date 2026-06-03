package com.gustavoProject.TreinoApi.controller;

import com.gustavoProject.TreinoApi.dto.entrada.DTOAtualizarExercicio;
import com.gustavoProject.TreinoApi.dto.entrada.DTOId;
import com.gustavoProject.TreinoApi.dto.entrada.DTONome;
import com.gustavoProject.TreinoApi.dto.entrada.TreinoDTO;
import com.gustavoProject.TreinoApi.dto.saida.TreinoDTOSaida;
import com.gustavoProject.TreinoApi.service.TreinoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treino")
public class TreinoController {
    public TreinoService treinoService;
    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    @GetMapping
    public List<TreinoDTOSaida> listarTodosOsTreinos(){
        return treinoService.treinoBuscarPorTodos();
    }

    @PostMapping("/salvar")
    public TreinoDTOSaida salvarTreino(@RequestBody TreinoDTO treinoDTO) {
        return treinoService.treinoSalvar(treinoDTO);
    }
    @PostMapping("/buscar")
    public TreinoDTOSaida buscarNome(@RequestBody DTONome nome){
        return treinoService.treinoBuscarPorNome(nome);
    }

    @PostMapping("/buscar/{id}")
    public TreinoDTOSaida buscarId(@PathVariable DTOId id){
        return treinoService.treinoBuscarPorId(id);
    }

    @PatchMapping("/alterar_nome/{id}")
    public TreinoDTOSaida alterarNome(@PathVariable DTOId id,@RequestBody DTONome atualizarNome){
        return treinoService.treinoAtualizarNome(id, atualizarNome);
    }

    @PatchMapping("/alterar_exercicio/{id}")
    public TreinoDTOSaida alterarExercicio(@PathVariable DTOId id,@RequestBody DTOAtualizarExercicio atualizarExercicio){
        return treinoService.treinoAtualizarExercicios(id, atualizarExercicio);
    }

    @DeleteMapping("/deletar/{id}")
    public void deletarTreino(@PathVariable DTOId id){
        treinoService.treinoDeletar(id);
    }




}
