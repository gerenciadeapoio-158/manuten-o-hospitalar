package com.hospital.manutencao.dto;

import java.util.Map;

public record HomeResponse(
        String nome,
        String setor,
        Long chamadosAbertos,
        Map<String, Long> statusChamados
) {
}
