package com.hospital.manutencao.dto;

import java.util.Map;

public record DashboardResponse(
        Long chamadosPeriodo,
        Map<String, Long> chamadosPorSetor,
        Double tempoMedioResolucaoHoras,
        Map<String, Long> chamadosPorUrgencia
) {
}
