package com.axity.rentas.dto;

import java.time.LocalDate;

public class EmpleadoResponse {

    private Long id;
    private String nombreCompleto;
    private String numeroEmpleado;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String username;
    private String rol;

    public EmpleadoResponse() {}

    public EmpleadoResponse(Long id, String nombreCompleto, String numeroEmpleado, LocalDate fechaNacimiento,
                            String telefono, String username, String rol) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.numeroEmpleado = numeroEmpleado;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.username = username;
        this.rol = rol;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public String getNumeroEmpleado() { return numeroEmpleado; }
    public void setNumeroEmpleado(String numeroEmpleado) { this.numeroEmpleado = numeroEmpleado; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
