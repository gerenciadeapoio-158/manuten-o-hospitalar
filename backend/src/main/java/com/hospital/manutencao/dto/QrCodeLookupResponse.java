package com.hospital.manutencao.dto;

public record QrCodeLookupResponse(
        Long qrCodeId,
        String token,
        Long localId,
        String local,
        Long equipamentoId,
        String equipamento,
        String patrimonio
) {
}
