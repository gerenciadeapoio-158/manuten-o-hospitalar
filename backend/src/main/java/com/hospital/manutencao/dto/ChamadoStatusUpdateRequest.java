package com.hospital.manutencao.dto;

import com.hospital.manutencao.enums.StatusChamado;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ChamadoStatusUpdateRequest(
        @NotNull StatusChamado status,
        String observacao,
        Long responsavelTecnicoId,
        LocalDateTime prazoResolucao,
        String solucaoAplicada
) {
}
