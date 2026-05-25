package com.gustavoProject.TreinoApi.controller;

import com.gustavoProject.TreinoApi.dto.entrada.DTONome;
import com.gustavoProject.TreinoApi.dto.saida.ExercicioDTOSaida;
import com.gustavoProject.TreinoApi.service.ExercicioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exercicio")
public class ExercicioController {
    public ExercicioService exercicioService;
    public ExercicioController(ExercicioService exercicioService) {
        this.exercicioService = exercicioService;
    }

    @GetMapping
    public List<ExercicioDTOSaida> exercicioAlls(){
        return exercicioService.exercicioBuscarPorTodos();
    }

    @PostMapping("/buscar")
    public List<ExercicioDTOSaida> exercicioBuscarPorNome(@RequestBody DTONome nome){
        return exercicioService.exercicioBuscarPorNome(nome);
    }
}
