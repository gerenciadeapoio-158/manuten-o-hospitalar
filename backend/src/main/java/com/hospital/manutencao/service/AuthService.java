package com.hospital.manutencao.service;

import com.hospital.manutencao.dto.AuthRequest;
import com.hospital.manutencao.dto.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest request);
}
