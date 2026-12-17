package com.axity.rentas.service;

import com.axity.rentas.dto.RentaRequest;
import com.axity.rentas.modelo.Cliente;
import com.axity.rentas.modelo.Empleado;
import com.axity.rentas.modelo.Renta;
import com.axity.rentas.modelo.Vehiculo;
import com.axity.rentas.repository.ClienteRepository;
import com.axity.rentas.repository.EmpleadoRepository;
import com.axity.rentas.repository.RentaRepository;
import com.axity.rentas.repository.VehiculoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RentaServiceTest {

    @Mock
    private RentaRepository rentaRepository;

    @Mock
    private VehiculoRepository vehiculoRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private EmpleadoRepository empleadoRepository;

    @InjectMocks
    private RentaService rentaService;

    @Test
    void crearRentaVehiculoNoDisponibleLanzaExcepcion() {
        Vehiculo vehiculo = new Vehiculo("ABC-123", "Toyota", "Yaris", 2020, null, "RENTADO", false);
        when(vehiculoRepository.findById(1L)).thenReturn(Optional.of(vehiculo));

        RentaRequest request = new RentaRequest();
        request.setClienteId(1L);
        request.setVehiculoId(1L);
        request.setFechaInicio(LocalDateTime.now());
        request.setFechaFinEstimada(LocalDateTime.now().plusDays(2));

        assertThrows(RuntimeException.class, () -> rentaService.crear(request, 1L));
    }
}
