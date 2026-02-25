package com.example.ms_3.service;

import com.example.ms_3.model.Acreditacion;
import com.example.ms_3.model.PuntoVenta;
import org.springframework.stereotype.Service;
import com.example.ms_3.repository.AcreditacionRepository;

import java.util.List;

@Service
public class AcreditacionService {
    private final AcreditacionRepository acreditacionRepository;
    private final PuntoVentaClient puntoVentaClient;


    public AcreditacionService(AcreditacionRepository acreditacionRepository, PuntoVentaClient puntoVentaClient) {
        this.acreditacionRepository = acreditacionRepository;
        this.puntoVentaClient = puntoVentaClient;
    }

    public Acreditacion crearAcreditacion(Float importe, Integer puntoVentaId) {
        Acreditacion acreditacion = new Acreditacion();
        PuntoVenta puntoVenta = puntoVentaClient.obtenerPorId(puntoVentaId);

        acreditacion.setImporte(importe);
        acreditacion.setPuntoVentaId(puntoVentaId);
        acreditacion.setNombrePuntoVenta(puntoVenta.getNombre());
        acreditacion.setFechaRecepcion(java.time.LocalDateTime.now());
        return acreditacionRepository.save(acreditacion);
    }

    public List<Acreditacion> obtenerTodasLasAcreditaciones() {
        return acreditacionRepository.findAll();
    }

}
