package com.axity.rentas.dto;

public class CategoriaResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double tarifaBase;

    public CategoriaResponse() {}

    public CategoriaResponse(Long id, String nombre, String descripcion, Double tarifaBase) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tarifaBase = tarifaBase;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Double getTarifaBase() { return tarifaBase; }
    public void setTarifaBase(Double tarifaBase) { this.tarifaBase = tarifaBase; }
}
