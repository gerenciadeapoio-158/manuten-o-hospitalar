package com.hospital.manutencao.controller;

import com.hospital.manutencao.dto.*;
import com.hospital.manutencao.service.ChamadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/chamados")
@RequiredArgsConstructor
public class ChamadoController {

    private final ChamadoService chamadoService;

    @PostMapping
    @PreAuthorize("hasAnyRole('USUARIO', 'ADMIN')")
    public ChamadoResponse abrir(Authentication auth, @Valid @RequestBody ChamadoRequest request) {
        return chamadoService.abrirChamado(auth.getName(), request);
    }

    @GetMapping("/meus")
    @PreAuthorize("hasAnyRole('USUARIO', 'ADMIN')")
    public List<ChamadoResponse> meus(Authentication auth) {
        return chamadoService.listarMeusChamados(auth.getName());
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<ChamadoResponse> todos(@RequestParam(required = false) String status,
                                       @RequestParam(required = false) String setor,
                                       @RequestParam(required = false) String urgencia,
                                       @RequestParam(required = false) LocalDate dataInicio,
                                       @RequestParam(required = false) LocalDate dataFim) {
        return chamadoService.listarTodos(status, setor, urgencia, dataInicio, dataFim);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ChamadoResponse atualizarStatus(@PathVariable Long id,
                                           Authentication auth,
                                           @Valid @RequestBody ChamadoStatusUpdateRequest request) {
        return chamadoService.atualizarStatus(id, auth.getName(), request);
    }

    @GetMapping("/home")
    @PreAuthorize("hasAnyRole('USUARIO', 'ADMIN')")
    public HomeResponse home(Authentication auth) {
        return chamadoService.homeColaborador(auth.getName());
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public DashboardResponse dashboard(@RequestParam(required = false) LocalDate inicio,
                                       @RequestParam(required = false) LocalDate fim) {
        return chamadoService.dashboard(inicio, fim);
    }
}
