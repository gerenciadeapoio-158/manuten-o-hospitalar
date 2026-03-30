package com.hospital.manutencao.service.impl;

import com.hospital.manutencao.dto.*;
import com.hospital.manutencao.entity.*;
import com.hospital.manutencao.enums.StatusChamado;
import com.hospital.manutencao.enums.Urgencia;
import com.hospital.manutencao.exception.NotFoundException;
import com.hospital.manutencao.repository.*;
import com.hospital.manutencao.service.ChamadoService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChamadoServiceImpl implements ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final QrCodeRepository qrCodeRepository;
    private final TipoManutencaoRepository tipoManutencaoRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final UsuarioRepository usuarioRepository;
    private final HistoricoChamadoRepository historicoChamadoRepository;

    @Override
    @Transactional
    public ChamadoResponse abrirChamado(String emailUsuario, ChamadoRequest request) {
        Usuario usuario = usuarioRepository.findByEmailAndAtivoTrue(emailUsuario)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));
        QrCode qr = qrCodeRepository.findById(request.qrCodeId())
                .orElseThrow(() -> new NotFoundException("QR code não encontrado"));

        if (request.tipoManutencaoId() == null) {
            throw new IllegalArgumentException("tipoManutencaoId é obrigatório");
        }

        TipoManutencao tipo = tipoManutencaoRepository.findById(request.tipoManutencaoId())
                .orElseThrow(() -> new NotFoundException("Tipo de manutenção não encontrado"));

        Chamado chamado = new Chamado();
        chamado.setUsuario(usuario);
        chamado.setLocal(qr.getLocal());
        chamado.setTipoManutencao(tipo);
        chamado.setDescricao(request.descricao());
        chamado.setUrgencia(request.urgencia());
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setFotoUrl(request.fotoUrl());
        chamado.setPrazoResolucao(request.prazoResolucao());

        Equipamento equipamento = qr.getEquipamento();
        if (request.codigoBarras() != null && !request.codigoBarras().isBlank()) {
            equipamento = equipamentoRepository.findByCodigoBarras(request.codigoBarras())
                    .orElseThrow(() -> new NotFoundException("Equipamento com código de barras não encontrado"));
        }
        chamado.setEquipamento(equipamento);

        Chamado saved = chamadoRepository.save(chamado);

        HistoricoChamado hist = new HistoricoChamado();
        hist.setChamado(saved);
        hist.setUsuario(usuario);
        hist.setStatusAnterior(StatusChamado.ABERTO);
        hist.setStatusNovo(StatusChamado.ABERTO);
        hist.setObservacao("Chamado aberto");
        historicoChamadoRepository.save(hist);

        return toResponse(saved);
    }

    @Override
    public List<ChamadoResponse> listarMeusChamados(String emailUsuario) {
        Usuario usuario = usuarioRepository.findByEmailAndAtivoTrue(emailUsuario)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        return chamadoRepository.findByUsuarioId(usuario.getId()).stream().map(this::toResponse).toList();
    }

    @Override
    public List<ChamadoResponse> listarTodos(String status, String setor, String urgencia, LocalDate dataInicio, LocalDate dataFim) {
        Specification<Chamado> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (status != null && !status.isBlank()) {
                predicates.add(cb.equal(root.get("status"), StatusChamado.valueOf(status)));
            }
            if (setor != null && !setor.isBlank()) {
                predicates.add(cb.equal(root.get("local").get("setor"), setor));
            }
            if (urgencia != null && !urgencia.isBlank()) {
                predicates.add(cb.equal(root.get("urgencia"), Urgencia.valueOf(urgencia)));
            }
            if (dataInicio != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("createdAt"), dataInicio.atStartOfDay()));
            }
            if (dataFim != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("createdAt"), dataFim.atTime(23, 59, 59)));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return chamadoRepository.findAll(spec).stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional
    public ChamadoResponse atualizarStatus(Long chamadoId, String emailAdmin, ChamadoStatusUpdateRequest request) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new NotFoundException("Chamado não encontrado"));
        Usuario admin = usuarioRepository.findByEmailAndAtivoTrue(emailAdmin)
                .orElseThrow(() -> new NotFoundException("Usuário admin não encontrado"));

        StatusChamado antigo = chamado.getStatus();
        chamado.setStatus(request.status());

        if (request.responsavelTecnicoId() != null) {
            Usuario responsavel = usuarioRepository.findById(request.responsavelTecnicoId())
                    .orElseThrow(() -> new NotFoundException("Responsável técnico não encontrado"));
            chamado.setResponsavelTecnico(responsavel);
        }

        chamado.setPrazoResolucao(request.prazoResolucao());
        chamado.setSolucaoAplicada(request.solucaoAplicada());

        Chamado saved = chamadoRepository.save(chamado);

        HistoricoChamado hist = new HistoricoChamado();
        hist.setChamado(saved);
        hist.setUsuario(admin);
        hist.setStatusAnterior(antigo);
        hist.setStatusNovo(request.status());
        hist.setObservacao(Optional.ofNullable(request.observacao()).orElse("Atualização de status"));
        historicoChamadoRepository.save(hist);

        return toResponse(saved);
    }

    @Override
    public HomeResponse homeColaborador(String emailUsuario) {
        Usuario usuario = usuarioRepository.findByEmailAndAtivoTrue(emailUsuario)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        Map<String, Long> statusMap = Arrays.stream(StatusChamado.values())
                .collect(Collectors.toMap(Enum::name, s -> chamadoRepository.countByUsuarioIdAndStatus(usuario.getId(), s)));

        Long abertos = statusMap.getOrDefault(StatusChamado.ABERTO.name(), 0L);
        return new HomeResponse(usuario.getNome(), usuario.getSetor(), abertos, statusMap);
    }

    @Override
    public DashboardResponse dashboard(LocalDate inicio, LocalDate fim) {
        LocalDateTime ini = inicio != null ? inicio.atStartOfDay() : LocalDate.now().minusDays(30).atStartOfDay();
        LocalDateTime end = fim != null ? fim.atTime(23, 59, 59) : LocalDateTime.now();

        Long chamadosPeriodo = chamadoRepository.countByCreatedAtBetween(ini, end);
        List<Chamado> chamados = chamadoRepository.findAll();

        Map<String, Long> porSetor = chamados.stream()
                .collect(Collectors.groupingBy(c -> c.getLocal().getSetor(), Collectors.counting()));

        Map<String, Long> porUrgencia = Arrays.stream(Urgencia.values())
                .collect(Collectors.toMap(Enum::name, chamadoRepository::countByUrgencia));

        List<Chamado> concluidos = chamados.stream()
                .filter(c -> c.getStatus() == StatusChamado.CONCLUIDO)
                .toList();

        double mediaHoras = concluidos.isEmpty() ? 0 : concluidos.stream()
                .mapToLong(c -> Duration.between(c.getCreatedAt(), c.getUpdatedAt()).toHours())
                .average().orElse(0);

        return new DashboardResponse(chamadosPeriodo, porSetor, mediaHoras, porUrgencia);
    }

    private ChamadoResponse toResponse(Chamado c) {
        return new ChamadoResponse(
                c.getId(),
                c.getUsuario().getNome(),
                c.getUsuario().getSetor(),
                c.getLocal().getNome(),
                c.getEquipamento() != null ? c.getEquipamento().getNome() : null,
                c.getTipoManutencao().getNome(),
                c.getDescricao(),
                c.getUrgencia(),
                c.getStatus(),
                c.getResponsavelTecnico() != null ? c.getResponsavelTecnico().getNome() : null,
                c.getPrazoResolucao(),
                c.getSolucaoAplicada(),
                c.getCreatedAt()
        );
    }
}
