package com.hospital.manutencao.dto;

import com.hospital.manutencao.enums.StatusChamado;
import com.hospital.manutencao.enums.Urgencia;

import java.time.LocalDateTime;

public record ChamadoResponse(
        Long id,
        String colaborador,
        String setor,
        String local,
        String equipamento,
        String tipoManutencao,
        String descricao,
        Urgencia urgencia,
        StatusChamado status,
        String responsavelTecnico,
        LocalDateTime prazoResolucao,
        String solucaoAplicada,
        LocalDateTime createdAt
) {
}
