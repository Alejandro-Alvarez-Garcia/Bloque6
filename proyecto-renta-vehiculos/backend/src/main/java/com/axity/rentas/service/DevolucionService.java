package com.axity.rentas.service;

import com.axity.rentas.dto.DevolucionRequest;
import com.axity.rentas.dto.DevolucionResponse;
import com.axity.rentas.dto.RentaResponse;
import com.axity.rentas.modelo.Devolucion;
import com.axity.rentas.modelo.Renta;
import com.axity.rentas.modelo.Vehiculo;
import com.axity.rentas.repository.DevolucionRepository;
import com.axity.rentas.repository.RentaRepository;
import com.axity.rentas.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class DevolucionService {

    private final DevolucionRepository devolucionRepository;
    private final RentaRepository rentaRepository;
    private final VehiculoRepository vehiculoRepository;

    public DevolucionService(DevolucionRepository devolucionRepository, RentaRepository rentaRepository,
                             VehiculoRepository vehiculoRepository) {
        this.devolucionRepository = devolucionRepository;
        this.rentaRepository = rentaRepository;
        this.vehiculoRepository = vehiculoRepository;
    }

    public List<DevolucionResponse> listar() {
        return devolucionRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public DevolucionResponse obtenerPorId(Long id) {
        Devolucion d = devolucionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Devolución no encontrada"));
        return toResponse(d);
    }

    @Transactional
    public DevolucionResponse registrar(Long rentaId, DevolucionRequest request) {
        Renta renta = rentaRepository.findById(rentaId)
                .orElseThrow(() -> new RuntimeException("Renta no encontrada"));
        if (!"ACTIVA".equals(renta.getEstado())) {
            throw new RuntimeException("La renta no está activa");
        }

        Vehiculo vehiculo = renta.getVehiculo();
        vehiculo.setEstado("DISPONIBLE");
        vehiculo.setDisponible(true);
        vehiculoRepository.save(vehiculo);

        renta.setEstado("FINALIZADA");
        renta.setFechaFinReal(LocalDateTime.now());
        renta.setTotal(calcularTotal(renta));
        rentaRepository.save(renta);

        Devolucion devolucion = new Devolucion(renta, LocalDateTime.now(),
                request.getObservaciones(), request.getKilometrajeFinal());
        return toResponse(devolucionRepository.save(devolucion));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!devolucionRepository.existsById(id)) {
            throw new RuntimeException("Devolución no encontrada");
        }
        devolucionRepository.deleteById(id);
    }

    private BigDecimal calcularTotal(Renta renta) {
        if (renta.getFechaInicio() == null || renta.getFechaFinReal() == null) {
            return BigDecimal.ZERO;
        }
        long horas = Duration.between(renta.getFechaInicio(), renta.getFechaFinReal()).toHours();
        double dias = Math.max(1, Math.ceil(horas / 24.0));
        return BigDecimal.valueOf(dias * 25.0);
    }

    private DevolucionResponse toResponse(Devolucion d) {
        return new DevolucionResponse(d.getId(), d.getRenta() != null ? d.getRenta().getId() : null,
                d.getFechaDevolucion(), d.getObservaciones(), d.getKilometrajeFinal());
    }
}
