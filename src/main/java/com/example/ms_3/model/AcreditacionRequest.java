package com.example.ms_3.model;

public class AcreditacionRequest {
    private Float importe;
    private Integer puntoVentaId;

    public AcreditacionRequest() {}

    public AcreditacionRequest(Float importe, Integer puntoVentaId) {
        this.importe = importe;
        this.puntoVentaId = puntoVentaId;
    }

    public Float getImporte() {return importe;}
    public void setImporte(Float importe) {this.importe = importe;}

    public Integer getPuntoVentaId() {return puntoVentaId;}

    public void setPuntoVentaId(Integer puntoVentaId) {this.puntoVentaId = puntoVentaId;}
}
