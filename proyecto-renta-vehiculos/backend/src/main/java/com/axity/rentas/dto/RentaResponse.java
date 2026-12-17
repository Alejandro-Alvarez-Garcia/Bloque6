package com.axity.rentas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RentaResponse {

    private Long id;
    private Long clienteId;
    private String clienteNombre;
    private Long vehiculoId;
    private String vehiculoPlaca;
    private Long empleadoId;
    private String empleadoNombre;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFinEstimada;
    private LocalDateTime fechaFinReal;
    private String estado;
    private BigDecimal total;

    public RentaResponse() {}

    public RentaResponse(Long id, Long clienteId, String clienteNombre, Long vehiculoId, String vehiculoPlaca,
                         Long empleadoId, String empleadoNombre, LocalDateTime fechaInicio, LocalDateTime fechaFinEstimada,
                         LocalDateTime fechaFinReal, String estado, BigDecimal total) {
        this.id = id;
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.vehiculoId = vehiculoId;
        this.vehiculoPlaca = vehiculoPlaca;
        this.empleadoId = empleadoId;
        this.empleadoNombre = empleadoNombre;
        this.fechaInicio = fechaInicio;
        this.fechaFinEstimada = fechaFinEstimada;
        this.fechaFinReal = fechaFinReal;
        this.estado = estado;
        this.total = total;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }
    public Long getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Long vehiculoId) { this.vehiculoId = vehiculoId; }
    public String getVehiculoPlaca() { return vehiculoPlaca; }
    public void setVehiculoPlaca(String vehiculoPlaca) { this.vehiculoPlaca = vehiculoPlaca; }
    public Long getEmpleadoId() { return empleadoId; }
    public void setEmpleadoId(Long empleadoId) { this.empleadoId = empleadoId; }
    public String getEmpleadoNombre() { return empleadoNombre; }
    public void setEmpleadoNombre(String empleadoNombre) { this.empleadoNombre = empleadoNombre; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDateTime getFechaFinEstimada() { return fechaFinEstimada; }
    public void setFechaFinEstimada(LocalDateTime fechaFinEstimada) { this.fechaFinEstimada = fechaFinEstimada; }
    public LocalDateTime getFechaFinReal() { return fechaFinReal; }
    public void setFechaFinReal(LocalDateTime fechaFinReal) { this.fechaFinReal = fechaFinReal; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}
