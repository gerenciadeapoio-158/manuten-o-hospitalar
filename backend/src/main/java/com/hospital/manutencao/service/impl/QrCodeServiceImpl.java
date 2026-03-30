package com.hospital.manutencao.service.impl;

import com.hospital.manutencao.dto.QrCodeLookupResponse;
import com.hospital.manutencao.entity.Equipamento;
import com.hospital.manutencao.entity.Local;
import com.hospital.manutencao.entity.QrCode;
import com.hospital.manutencao.exception.NotFoundException;
import com.hospital.manutencao.repository.EquipamentoRepository;
import com.hospital.manutencao.repository.LocalRepository;
import com.hospital.manutencao.repository.QrCodeRepository;
import com.hospital.manutencao.service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QrCodeServiceImpl implements QrCodeService {

    private final QrCodeRepository qrCodeRepository;
    private final LocalRepository localRepository;
    private final EquipamentoRepository equipamentoRepository;

    @Override
    public QrCodeLookupResponse buscarPorToken(String token) {
        QrCode qr = qrCodeRepository.findByToken(token)
                .orElseThrow(() -> new NotFoundException("QR Code não encontrado"));

        return new QrCodeLookupResponse(
                qr.getId(),
                qr.getToken(),
                qr.getLocal().getId(),
                qr.getLocal().getNome(),
                qr.getEquipamento() != null ? qr.getEquipamento().getId() : null,
                qr.getEquipamento() != null ? qr.getEquipamento().getNome() : null,
                qr.getEquipamento() != null ? qr.getEquipamento().getPatrimonio() : null
        );
    }

    @Override
    public QrCode criar(Long localId, Long equipamentoId) {
        Local local = localRepository.findById(localId)
                .orElseThrow(() -> new NotFoundException("Local não encontrado"));

        QrCode qr = new QrCode();
        qr.setToken(UUID.randomUUID().toString());
        qr.setLocal(local);

        if (equipamentoId != null) {
            Equipamento equipamento = equipamentoRepository.findById(equipamentoId)
                    .orElseThrow(() -> new NotFoundException("Equipamento não encontrado"));
            qr.setEquipamento(equipamento);
        }

        return qrCodeRepository.save(qr);
    }
}
