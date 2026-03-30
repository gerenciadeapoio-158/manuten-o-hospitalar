package com.hospital.manutencao.repository;

import com.hospital.manutencao.entity.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {
    Optional<QrCode> findByToken(String token);
}
