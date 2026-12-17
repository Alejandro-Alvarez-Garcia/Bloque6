package com.axity.rentas.service;

import com.axity.rentas.dto.EmpleadoRequest;
import com.axity.rentas.dto.EmpleadoResponse;
import com.axity.rentas.modelo.Empleado;
import com.axity.rentas.repository.EmpleadoRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final PasswordEncoder passwordEncoder;

    public EmpleadoService(EmpleadoRepository empleadoRepository, PasswordEncoder passwordEncoder) {
        this.empleadoRepository = empleadoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<EmpleadoResponse> listar() {
        return empleadoRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public EmpleadoResponse obtenerPorId(Long id) {
        Empleado e = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        return toResponse(e);
    }

    @Transactional
    public EmpleadoResponse crear(EmpleadoRequest request) {
        if (empleadoRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El usuario ya existe");
        }
        if (empleadoRepository.existsByNumeroEmpleado(request.getNumeroEmpleado())) {
            throw new RuntimeException("El número de empleado ya existe");
        }
        Empleado empleado = new Empleado(request.getNombreCompleto(), request.getNumeroEmpleado(),
                request.getFechaNacimiento(), request.getTelefono(), request.getUsername(),
                passwordEncoder.encode(request.getPassword()), "EMPLOYEE", true);
        return toResponse(empleadoRepository.save(empleado));
    }

    @Transactional
    public EmpleadoResponse actualizar(Long id, EmpleadoRequest request) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        empleado.setNombreCompleto(request.getNombreCompleto());
        empleado.setNumeroEmpleado(request.getNumeroEmpleado());
        empleado.setFechaNacimiento(request.getFechaNacimiento());
        empleado.setTelefono(request.getTelefono());
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            empleado.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        return toResponse(empleadoRepository.save(empleado));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!empleadoRepository.existsById(id)) {
            throw new RuntimeException("Empleado no encontrado");
        }
        empleadoRepository.deleteById(id);
    }

    private EmpleadoResponse toResponse(Empleado e) {
        return new EmpleadoResponse(e.getId(), e.getNombreCompleto(), e.getNumeroEmpleado(),
                e.getFechaNacimiento(), e.getTelefono(), e.getUsername(), e.getRol());
    }
}
