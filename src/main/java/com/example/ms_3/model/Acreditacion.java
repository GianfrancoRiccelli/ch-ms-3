package com.example.ms_3.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "acreditaciones")
public class Acreditacion {

    @Id
    private String id;
    private Float importe;
    private Integer puntoVentaId;
    private String nombrePuntoVenta;
    private LocalDateTime fechaRecepcion;

    public Acreditacion() {}
    public Acreditacion(Float importe, Integer puntoVentaId, String nombrePuntoVenta, LocalDateTime fechaRecepcion) {
        this.importe = importe;
        this.puntoVentaId = puntoVentaId;
        this.nombrePuntoVenta = nombrePuntoVenta;
        this.fechaRecepcion = fechaRecepcion;
    }

    public String getId() {return id;}
    public void setId(String id) {this.id = id;}

    public Float getImporte() {return importe;}
    public void setImporte(Float importe) {this.importe = importe;}

    public Integer getPuntoVentaId() {return puntoVentaId;}
    public void setPuntoVentaId(Integer puntoVentaId) {this.puntoVentaId = puntoVentaId;}

    public String getNombrePuntoVenta() {return nombrePuntoVenta;}
    public void setNombrePuntoVenta(String nombrePuntoVenta) {this.nombrePuntoVenta = nombrePuntoVenta;}

    public LocalDateTime getFechaRecepcion() {return fechaRecepcion;}
    public void setFechaRecepcion(LocalDateTime fechaRecepcion) {this.fechaRecepcion = fechaRecepcion;}

}
