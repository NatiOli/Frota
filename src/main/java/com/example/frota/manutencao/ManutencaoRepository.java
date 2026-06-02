package com.example.frota.manutencao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ManutencaoRepository extends JpaRepository<SolicitacaoManutencao, Long> {

    List<SolicitacaoManutencao> findByClienteId(Long clienteId);

    List<SolicitacaoManutencao> findByCaminhaoId(Long caminhaoId);

    List<SolicitacaoManutencao> findByStatus(StatusManutencao status);

    @Query("SELECT s FROM SolicitacaoManutencao s ORDER BY s.criadoEm DESC")
    List<SolicitacaoManutencao> findAllOrderByDataDesc();
}
