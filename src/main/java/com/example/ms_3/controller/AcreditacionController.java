package com.example.ms_3.controller;

import com.example.ms_3.model.AcreditacionDTO;
import com.example.ms_3.model.AcreditacionRequest;
import com.example.ms_3.service.AcreditacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/acreditaciones")
public class AcreditacionController {

    private final AcreditacionService acreditacionService;

    public AcreditacionController(AcreditacionService acreditacionService) {
        this.acreditacionService = acreditacionService;
    }

    @PostMapping("/crear")
    public ResponseEntity<AcreditacionDTO> crear(@RequestBody AcreditacionRequest request) {
        var acreditacion = acreditacionService.crearAcreditacion(request.getImporte(), request.getPuntoVentaId());
        var acreditacionDTO = new AcreditacionDTO(
                acreditacion.getImporte(),
                acreditacion.getPuntoVentaId(),
                acreditacion.getNombrePuntoVenta(),
                acreditacion.getFechaRecepcion()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(acreditacionDTO);
    }

    @GetMapping()
    public ResponseEntity<List<AcreditacionDTO>> obtenerTodas() {
        var acreditaciones = acreditacionService.obtenerTodasLasAcreditaciones();
        var acreditacionesDTO = acreditaciones.stream().map(acreditacion -> new AcreditacionDTO(
                acreditacion.getImporte(),
                acreditacion.getPuntoVentaId(),
                acreditacion.getNombrePuntoVenta(),
                acreditacion.getFechaRecepcion()
        )).toList();
        return ResponseEntity.ok(acreditacionesDTO);
    }
}
