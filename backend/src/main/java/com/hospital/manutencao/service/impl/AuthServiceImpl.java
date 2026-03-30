package com.hospital.manutencao.service.impl;

import com.hospital.manutencao.dto.AuthRequest;
import com.hospital.manutencao.dto.AuthResponse;
import com.hospital.manutencao.entity.Usuario;
import com.hospital.manutencao.exception.NotFoundException;
import com.hospital.manutencao.repository.UsuarioRepository;
import com.hospital.manutencao.security.JwtService;
import com.hospital.manutencao.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;

    @Override
    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.senha()));

        Usuario usuario = usuarioRepository.findByEmailAndAtivoTrue(request.email())
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        String token = jwtService.generateToken(usuario.getEmail(), usuario.getPerfil().name());
        return new AuthResponse(token, usuario.getNome(), usuario.getPerfil().name());
    }
}
