package com.example.ms_3.service;

import com.example.ms_3.model.PuntoVenta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PuntoVentaClient {

    private final RestClient restClient;

    public PuntoVentaClient(@Value("${PUNTOSVENTA_BASE_URL}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public PuntoVenta obtenerPorId(Integer id) {
        return restClient.get()
                .uri("/puntos-venta/{id}", id)
                .retrieve()
                .body(PuntoVenta.class);
    }

    public PuntoVenta[] obtenerTodos() {
        return restClient.get()
                .uri("/puntos-venta")
                .retrieve()
                .body(PuntoVenta[].class);
    }
}
