package com.hospital.manutencao.service;

import com.hospital.manutencao.dto.QrCodeLookupResponse;
import com.hospital.manutencao.entity.QrCode;

public interface QrCodeService {
    QrCodeLookupResponse buscarPorToken(String token);
    QrCode criar(Long localId, Long equipamentoId);
}
