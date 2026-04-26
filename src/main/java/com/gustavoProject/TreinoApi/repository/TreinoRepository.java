package com.gustavoProject.TreinoApi.repository;

import com.gustavoProject.TreinoApi.entity.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long> {
}
