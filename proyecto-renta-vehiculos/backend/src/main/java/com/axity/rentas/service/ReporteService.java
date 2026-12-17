package com.axity.rentas.service;

import com.axity.rentas.repository.RentaRepository;
import com.axity.rentas.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class ReporteService {

    private final RentaRepository rentaRepository;
    private final VehiculoRepository vehiculoRepository;

    public ReporteService(RentaRepository rentaRepository, VehiculoRepository vehiculoRepository) {
        this.rentaRepository = rentaRepository;
        this.vehiculoRepository = vehiculoRepository;
    }

    public Map<String, Object> resumen() {
        Map<String, Object> reporte = new HashMap<>();
        reporte.put("rentas_totales", rentaRepository.count());
        reporte.put("rentas_activas", rentaRepository.countByEstado("ACTIVA"));
        reporte.put("rentas_finalizadas", rentaRepository.countByEstado("FINALIZADA"));
        reporte.put("vehiculos_totales", vehiculoRepository.count());
        reporte.put("vehiculos_disponibles", vehiculoRepository.countByDisponible(true));
        reporte.put("vehiculos_rentados", vehiculoRepository.countByDisponible(false));
        return reporte;
    }
}
