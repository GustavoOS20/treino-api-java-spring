package com.gustavoProject.TreinoApi.repository;

import com.gustavoProject.TreinoApi.entity.EstatisticasTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EstatisticasTreinoRepository extends JpaRepository<EstatisticasTreino, Long> {
}
