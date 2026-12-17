package com.axity.rentas.service;

import com.axity.rentas.dto.LoginRequest;
import com.axity.rentas.modelo.Empleado;
import com.axity.rentas.repository.EmpleadoRepository;
import com.axity.rentas.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetailsService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private UserDetailsService userDetailsService;

    @Mock
    private EmpleadoRepository empleadoRepository;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void loginExitosoRetornaToken() {
        LoginRequest request = new LoginRequest();
        request.setUsername("jperez");
        request.setPassword("password123");

        Empleado empleado = new Empleado("Juan Pérez", "EMP-001", null, "555-1001", "jperez", "pass", "EMPLOYEE", true);

        when(empleadoRepository.findByUsername("jperez")).thenReturn(java.util.Optional.of(empleado));
        when(jwtService.generateToken(any())).thenReturn("token-fake");

        var response = authService.login(request);

        assertNotNull(response);
        assertEquals("token-fake", response.getToken());
        assertEquals("EMPLOYEE", response.getRol());
    }
}
