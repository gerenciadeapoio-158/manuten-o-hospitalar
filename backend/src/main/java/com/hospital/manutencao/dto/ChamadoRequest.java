package com.hospital.manutencao.dto;

import com.hospital.manutencao.enums.Urgencia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ChamadoRequest(
        @NotNull Long qrCodeId,
        @NotNull Long tipoManutencaoId,
        @NotBlank String descricao,
        @NotNull Urgencia urgencia,
        String fotoUrl,
        String codigoBarras,
        LocalDateTime prazoResolucao
) {
}
