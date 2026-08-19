package com.empresa.viaje.controller;

import com.empresa.viaje.entity.Persona;
import com.empresa.viaje.entity.Viaje;
import com.empresa.viaje.service.ViajePersonaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ViajePersonaController {

    private final ViajePersonaService servicio;

    public ViajePersonaController(ViajePersonaService servicio) {
        this.servicio = servicio;
    }

    // --- Endpoints Persona ---
    @GetMapping("/persona")
    public ResponseEntity<List<Persona>> listarPersonas() {
        return ResponseEntity.ok(servicio.listarPersonas());
    }

    @GetMapping("/persona/{id}")
    public ResponseEntity<Persona> obtenerPersona(@PathVariable Long id) {
        return servicio.obtenerPersonaPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping("/persona")
    public ResponseEntity<Persona> crearPersona(@RequestBody Persona persona) {
        Persona nueva = servicio.guardarPersona(persona);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    // --- Endpoints Viaje ---
    @GetMapping("/viaje")
    public ResponseEntity<List<Viaje>> listarViajes() {
        return ResponseEntity.ok(servicio.listarViajes());
    }

    @GetMapping("/viaje/{id}")
    public ResponseEntity<Viaje> obtenerViaje(@PathVariable Long id) {
        return servicio.obtenerViajePorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping("/viaje")
    public ResponseEntity<Viaje> crearViaje(@RequestBody Viaje viaje) {
        Viaje nuevo = servicio.guardarViaje(viaje);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }
}
