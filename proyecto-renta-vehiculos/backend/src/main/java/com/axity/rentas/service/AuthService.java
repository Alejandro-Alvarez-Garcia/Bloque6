package com.axity.rentas.service;

import com.axity.rentas.dto.LoginRequest;
import com.axity.rentas.dto.LoginResponse;
import com.axity.rentas.modelo.Empleado;
import com.axity.rentas.repository.EmpleadoRepository;
import com.axity.rentas.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final EmpleadoRepository empleadoRepository;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, UserDetailsService userDetailsService,
                       EmpleadoRepository empleadoRepository, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.empleadoRepository = empleadoRepository;
        this.jwtService = jwtService;
    }

    @Transactional
    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        Empleado empleado = empleadoRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        String token = jwtService.generateToken(userDetails);
        return new LoginResponse(token, empleado.getUsername(), empleado.getRol());
    }
}
