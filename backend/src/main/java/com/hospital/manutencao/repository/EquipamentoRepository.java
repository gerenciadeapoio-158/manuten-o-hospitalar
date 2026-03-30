package com.hospital.manutencao.repository;

import com.hospital.manutencao.entity.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {
    Optional<Equipamento> findByCodigoBarras(String codigoBarras);
}
