package com.hospital.manutencao.controller;

import com.hospital.manutencao.entity.*;
import com.hospital.manutencao.enums.Perfil;
import com.hospital.manutencao.exception.NotFoundException;
import com.hospital.manutencao.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UsuarioRepository usuarioRepository;
    private final TipoManutencaoRepository tipoManutencaoRepository;
    private final LocalRepository localRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @PostMapping("/usuarios")
    public Usuario criarUsuario(@RequestBody Map<String, String> body) {
        Usuario u = new Usuario();
        u.setNome(body.get("nome"));
        u.setEmail(body.get("email"));
        u.setSenha(passwordEncoder.encode(body.get("senha")));
        u.setSetor(body.get("setor"));
        u.setPerfil(Perfil.valueOf(body.getOrDefault("perfil", "USUARIO")));
        u.setAtivo(true);
        return usuarioRepository.save(u);
    }

    @PutMapping("/usuarios/{id}")
    public Usuario editarUsuario(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Usuario u = usuarioRepository.findById(id).orElseThrow(() -> new NotFoundException("Usuário não encontrado"));
        u.setNome(body.getOrDefault("nome", u.getNome()));
        u.setSetor(body.getOrDefault("setor", u.getSetor()));
        if (body.containsKey("perfil")) u.setPerfil(Perfil.valueOf(body.get("perfil")));
        if (body.containsKey("ativo")) u.setAtivo(Boolean.parseBoolean(body.get("ativo")));
        return usuarioRepository.save(u);
    }

    @DeleteMapping("/usuarios/{id}")
    public void excluirUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }

    @GetMapping("/tipos")
    public List<TipoManutencao> tipos() { return tipoManutencaoRepository.findAll(); }

    @PostMapping("/tipos")
    public TipoManutencao criarTipo(@RequestBody TipoManutencao tipo) { return tipoManutencaoRepository.save(tipo); }

    @GetMapping("/locais")
    public List<Local> locais() { return localRepository.findAll(); }

    @PostMapping("/locais")
    public Local criarLocal(@RequestBody Local local) { return localRepository.save(local); }

    @GetMapping("/equipamentos")
    public List<Equipamento> equipamentos() { return equipamentoRepository.findAll(); }

    @PostMapping("/equipamentos")
    public Equipamento criarEquipamento(@RequestBody Map<String, String> body) {
        Equipamento equipamento = new Equipamento();
        equipamento.setNome(body.get("nome"));
        equipamento.setPatrimonio(body.get("patrimonio"));
        equipamento.setCodigoBarras(body.get("codigoBarras"));
        if (body.containsKey("localId")) {
            Local local = localRepository.findById(Long.valueOf(body.get("localId")))
                    .orElseThrow(() -> new NotFoundException("Local não encontrado"));
            equipamento.setLocal(local);
        }
        return equipamentoRepository.save(equipamento);
    }
}
