package com.axity.rentas.dto;

import java.time.LocalDateTime;

public class DevolucionResponse {

    private Long id;
    private Long rentaId;
    private LocalDateTime fechaDevolucion;
    private String observaciones;
    private Integer kilometrajeFinal;

    public DevolucionResponse() {}

    public DevolucionResponse(Long id, Long rentaId, LocalDateTime fechaDevolucion,
                              String observaciones, Integer kilometrajeFinal) {
        this.id = id;
        this.rentaId = rentaId;
        this.fechaDevolucion = fechaDevolucion;
        this.observaciones = observaciones;
        this.kilometrajeFinal = kilometrajeFinal;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getRentaId() { return rentaId; }
    public void setRentaId(Long rentaId) { this.rentaId = rentaId; }
    public LocalDateTime getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDateTime fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public Integer getKilometrajeFinal() { return kilometrajeFinal; }
    public void setKilometrajeFinal(Integer kilometrajeFinal) { this.kilometrajeFinal = kilometrajeFinal; }
}
