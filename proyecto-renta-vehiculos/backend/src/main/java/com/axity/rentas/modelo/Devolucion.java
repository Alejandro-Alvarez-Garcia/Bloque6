package com.axity.rentas.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "devolucion")
public class Devolucion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "renta_id", nullable = false, unique = true)
    private Renta renta;

    @Column(name = "fecha_devolucion", nullable = false)
    private LocalDateTime fechaDevolucion;

    @Column(length = 500)
    private String observaciones;

    @Column(name = "kilometraje_final")
    private Integer kilometrajeFinal;

    @Column(name = "creado_en")
    private LocalDateTime creadoEn;

    public Devolucion() {}

    public Devolucion(Renta renta, LocalDateTime fechaDevolucion, String observaciones, Integer kilometrajeFinal) {
        this.renta = renta;
        this.fechaDevolucion = fechaDevolucion;
        this.observaciones = observaciones;
        this.kilometrajeFinal = kilometrajeFinal;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Renta getRenta() { return renta; }
    public void setRenta(Renta renta) { this.renta = renta; }
    public LocalDateTime getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDateTime fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public Integer getKilometrajeFinal() { return kilometrajeFinal; }
    public void setKilometrajeFinal(Integer kilometrajeFinal) { this.kilometrajeFinal = kilometrajeFinal; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }
}
