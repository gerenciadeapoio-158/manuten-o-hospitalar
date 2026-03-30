package com.hospital.manutencao.service;

import com.hospital.manutencao.dto.*;

import java.time.LocalDate;
import java.util.List;

public interface ChamadoService {
    ChamadoResponse abrirChamado(String emailUsuario, ChamadoRequest request);
    List<ChamadoResponse> listarMeusChamados(String emailUsuario);
    List<ChamadoResponse> listarTodos(String status, String setor, String urgencia, LocalDate dataInicio, LocalDate dataFim);
    ChamadoResponse atualizarStatus(Long chamadoId, String emailAdmin, ChamadoStatusUpdateRequest request);
    HomeResponse homeColaborador(String emailUsuario);
    DashboardResponse dashboard(LocalDate inicio, LocalDate fim);
}
