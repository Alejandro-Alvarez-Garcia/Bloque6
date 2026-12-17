package com.axity.rentas.dto;

public class DevolucionRequest {

    private String observaciones;
    private Integer kilometrajeFinal;

    public DevolucionRequest() {}

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public Integer getKilometrajeFinal() { return kilometrajeFinal; }
    public void setKilometrajeFinal(Integer kilometrajeFinal) { this.kilometrajeFinal = kilometrajeFinal; }
}
