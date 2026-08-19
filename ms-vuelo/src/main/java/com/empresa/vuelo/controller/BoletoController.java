package com.empresa.vuelo.controller;

import com.empresa.vuelo.dto.SolicitudBoletoDTO;
import com.empresa.vuelo.entity.Boleto;
import com.empresa.vuelo.service.BoletoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boletos")
public class BoletoController {

    private final BoletoService boletoService;

    public BoletoController(BoletoService boletoService) {
        this.boletoService = boletoService;
    }

    @GetMapping
    public ResponseEntity<List<Boleto>> listarBoletos() {
        return ResponseEntity.ok(boletoService.listarTodos());
    }

    // Endpoint especificado en la arquitectura (ms-vuelo endpoint: boletos)
    @PostMapping
    public ResponseEntity<Boleto> registrarBoleto(@RequestBody SolicitudBoletoDTO solicitud) {
        Boleto nuevoBoleto = boletoService.registrarBoleto(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoBoleto);
    }
}
