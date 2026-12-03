package com.LexMeta.sistema;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long>{
    @Query("SELECT c FROM Contrato c WHERE c.id NOT IN (SELECT p.contrato.id FROM Processo p WHERE p.contrato IS NOT NULL)")
    List<Contrato> findContratosDisponiveis();
}
