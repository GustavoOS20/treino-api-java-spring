package com.gustavoProject.TreinoApi.runner;

import com.gustavoProject.TreinoApi.dto.entrada.ExercicioDTO;
import com.gustavoProject.TreinoApi.dto.entrada.ExercicioDTOAPIImport;
import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.repository.ExercicioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class importadorDeExercicio implements CommandLineRunner {
    @Value("${EXERCICE_DB_API}")
    private String chaveApi;
    private final ExercicioRepository exercicioRepository;

    public importadorDeExercicio(ExercicioRepository exercicioRepository) {
        this.exercicioRepository = exercicioRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(!exercicioRepository.findAll().isEmpty()){
            System.out.println("Exercicios ja existentes");
            for(Exercicio exercicio : exercicioRepository.findAll()){
                System.out.println(exercicio.getNome());
            }
            return;
        }
        System.out.println("Iniciando importação paginada...");
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-RapidAPI-Key", chaveApi);
        headers.set("X-RapidAPI-Host", "exercisedb.p.rapidapi.com");
        HttpEntity<String> entity = new HttpEntity<>(headers);

        int limit = 10;
        int offset = 0;
        int totalSalvos = 0;
        boolean buscarProximaPagina = true;

        while (buscarProximaPagina) {
            String url = "https://exercisedb.p.rapidapi.com/exercises?limit=" + limit + "&offset=" + offset;
            try {
                ResponseEntity<ExercicioDTOAPIImport[]> response = restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        ExercicioDTOAPIImport[].class
                );

                if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                    ExercicioDTOAPIImport[] listaDeExercicios = response.getBody();
                    if (listaDeExercicios.length == 0) {
                        System.out.println("Todos os exercícios disponíveis foram buscados.");
                        buscarProximaPagina = false;
                        break;
                    }
                    System.out.println("Buscando bloco (Offset: " + offset + ") | Itens recebidos: " + listaDeExercicios.length);

                    for (ExercicioDTOAPIImport dto : listaDeExercicios) {
                        try {
                            Exercicio meuExercicio = new Exercicio();
                            meuExercicio.setNome(dto.name());
                            meuExercicio.setGrupoMuscular(dto.bodyPart());
                            meuExercicio.setEquipamento(dto.equipment());
                            meuExercicio.setUrlDoGif(dto.gifUrl());

                            exercicioRepository.save(meuExercicio);
                            totalSalvos++;
                        } catch (Exception e) {
                            System.err.println("Erro ao salvar o exercício [" + dto.name() + "]: " + e.getMessage());
                        }
                    }

                    if (listaDeExercicios.length < limit) {
                        buscarProximaPagina = false;
                    } else {
                        offset += limit;
                    }

                } else {
                    System.err.println("A API respondeu com status inválido. Parando processo.");
                    buscarProximaPagina = false;
                }

            } catch (Exception e) {
                System.err.println("Erro ou limite atingido no Offset " + offset + ": " + e.getMessage());
                buscarProximaPagina = false;
            }
        }

        System.out.println("Processo finalizado! Total de exercícios salvos no banco: " + totalSalvos);
    }
}
