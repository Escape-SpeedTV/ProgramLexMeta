package com.LexMeta.sistema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProcuracaoRepository extends JpaRepository<Procuracao, Long> {
    @Query("SELECT p FROM Procuracao p WHERE p.id NOT IN (SELECT pr.procuracao.id FROM Processo pr WHERE pr.procuracao IS NOT NULL)")
    List<Procuracao> findProcuracoesDisponiveis();
}