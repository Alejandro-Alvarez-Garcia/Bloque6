package com.axity.rentas.service;

import com.axity.rentas.dto.RentaRequest;
import com.axity.rentas.dto.RentaResponse;
import com.axity.rentas.modelo.Renta;
import com.axity.rentas.modelo.Vehiculo;
import com.axity.rentas.repository.ClienteRepository;
import com.axity.rentas.repository.EmpleadoRepository;
import com.axity.rentas.repository.RentaRepository;
import com.axity.rentas.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class RentaService {

    private final RentaRepository rentaRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;

    public RentaService(RentaRepository rentaRepository, VehiculoRepository vehiculoRepository,
                        ClienteRepository clienteRepository, EmpleadoRepository empleadoRepository) {
        this.rentaRepository = rentaRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.clienteRepository = clienteRepository;
        this.empleadoRepository = empleadoRepository;
    }

    public List<RentaResponse> listar() {
        return rentaRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public RentaResponse obtenerPorId(Long id) {
        Renta r = rentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Renta no encontrada"));
        return toResponse(r);
    }

    @Transactional
    public RentaResponse crear(RentaRequest request, Long empleadoId) {
        Vehiculo vehiculo = vehiculoRepository.findById(request.getVehiculoId())
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
        if (!vehiculo.getDisponible()) {
            throw new RuntimeException("El vehículo no está disponible para rentar");
        }

        clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        Renta renta = new Renta(
                clienteRepository.getReferenceById(request.getClienteId()),
                vehiculo,
                empleadoRepository.getReferenceById(empleadoId),
                request.getFechaInicio(),
                request.getFechaFinEstimada(),
                "ACTIVA"
        );
        renta = rentaRepository.save(renta);

        vehiculo.setEstado("RENTADO");
        vehiculo.setDisponible(false);
        vehiculoRepository.save(vehiculo);

        return toResponse(renta);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!rentaRepository.existsById(id)) {
            throw new RuntimeException("Renta no encontrada");
        }
        rentaRepository.deleteById(id);
    }

    private RentaResponse toResponse(Renta r) {
        return new RentaResponse(
                r.getId(),
                r.getCliente() != null ? r.getCliente().getId() : null,
                r.getCliente() != null ? r.getCliente().getNombreCompleto() : null,
                r.getVehiculo() != null ? r.getVehiculo().getId() : null,
                r.getVehiculo() != null ? r.getVehiculo().getPlaca() : null,
                r.getEmpleado() != null ? r.getEmpleado().getId() : null,
                r.getEmpleado() != null ? r.getEmpleado().getNombreCompleto() : null,
                r.getFechaInicio(), r.getFechaFinEstimada(), r.getFechaFinReal(),
                r.getEstado(), r.getTotal() != null ? r.getTotal() : BigDecimal.ZERO
        );
    }
}
