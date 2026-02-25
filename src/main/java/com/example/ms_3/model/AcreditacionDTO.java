package com.example.ms_3.model;

import java.time.LocalDateTime;

public class AcreditacionDTO {
    private Float importe;
    private Integer puntoVentaId;
    private String nombrePuntoVenta;
    private LocalDateTime fechaRecepcion;

    public AcreditacionDTO(Float importe, Integer puntoVentaId, String nombrePuntoVenta, LocalDateTime fechaRecepcion) {
        this.importe = importe;
        this.puntoVentaId = puntoVentaId;
        this.nombrePuntoVenta = nombrePuntoVenta;
        this.fechaRecepcion = fechaRecepcion;
    }

    public Float getImporte() {return importe;}
    public void setImporte(Float importe) {this.importe = importe;}

    public Integer getPuntoVentaId() {return puntoVentaId;}
    public void setPuntoVentaId(Integer puntoVentaId) {this.puntoVentaId = puntoVentaId;}

    public String getNombrePuntoVenta() {return nombrePuntoVenta;}
    public void setNombrePuntoVenta(String nombrePuntoVenta) {this.nombrePuntoVenta = nombrePuntoVenta;}

    public LocalDateTime getFechaRecepcion() {return fechaRecepcion;}
    public void setFechaRecepcion(LocalDateTime fechaRecepcion) {this.fechaRecepcion = fechaRecepcion;}

}
