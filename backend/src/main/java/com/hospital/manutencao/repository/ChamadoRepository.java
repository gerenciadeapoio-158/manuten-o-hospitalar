package com.hospital.manutencao.repository;

import com.hospital.manutencao.entity.Chamado;
import com.hospital.manutencao.enums.StatusChamado;
import com.hospital.manutencao.enums.Urgencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;
import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long>, JpaSpecificationExecutor<Chamado> {
    List<Chamado> findByUsuarioId(Long usuarioId);
    Long countByUsuarioIdAndStatus(Long usuarioId, StatusChamado status);
    Long countByCreatedAtBetween(LocalDateTime inicio, LocalDateTime fim);
    Long countByUrgencia(Urgencia urgencia);
}
