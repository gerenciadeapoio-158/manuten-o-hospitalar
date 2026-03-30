package com.hospital.manutencao.controller;

import com.hospital.manutencao.dto.QrCodeLookupResponse;
import com.hospital.manutencao.entity.QrCode;
import com.hospital.manutencao.service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/qrcodes")
@RequiredArgsConstructor
public class QrCodeController {

    private final QrCodeService qrCodeService;

    @GetMapping("/lookup/{token}")
    @PreAuthorize("hasAnyRole('USUARIO', 'ADMIN')")
    public QrCodeLookupResponse lookup(@PathVariable String token) {
        return qrCodeService.buscarPorToken(token);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> criar(@RequestBody Map<String, Long> payload) {
        QrCode qrCode = qrCodeService.criar(payload.get("localId"), payload.get("equipamentoId"));
        return Map.of(
                "id", qrCode.getId(),
                "token", qrCode.getToken(),
                "url", "/api/qrcodes/lookup/" + qrCode.getToken()
        );
    }
}
