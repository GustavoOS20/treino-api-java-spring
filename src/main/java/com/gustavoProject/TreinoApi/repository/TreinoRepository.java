package com.gustavoProject.TreinoApi.repository;

import com.gustavoProject.TreinoApi.entity.Exercicio;
import com.gustavoProject.TreinoApi.entity.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long> {
    Treino findByNome(String nome);
    @Modifying
    @Query("UPDATE Treino t SET t.nome = :novoNome WHERE t.id = :id")
    void atualizarNomeTreino(
            @Param("id")Long id,
            @Param("novoNome")String novoNome);

    @Modifying
    @Query("UPDATE Treino t SET t.exercicios = :novosExercicios WHERE t.id = :id")
    void atualizarExerciciosTreino(
            @Param("id")Long id,
            @Param("novosExercicios") List<Exercicio> novosExercicios);
}
