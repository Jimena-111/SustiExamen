package com.empresa.viaje.service;

import com.empresa.viaje.entity.Persona;
import com.empresa.viaje.entity.Viaje;
import com.empresa.viaje.repository.PersonaRepository;
import com.empresa.viaje.repository.ViajeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ViajePersonaService {

    private final PersonaRepository personaRepository;
    private final ViajeRepository viajeRepository;

    public ViajePersonaService(PersonaRepository personaRepository, ViajeRepository viajeRepository) {
        this.personaRepository = personaRepository;
        this.viajeRepository = viajeRepository;
    }

    // Servicios de Persona
    public List<Persona> listarPersonas() {
        return personaRepository.findAll();
    }

    public Optional<Persona> obtenerPersonaPorId(Long id) {
        return personaRepository.findById(id);
    }

    public Persona guardarPersona(Persona persona) {
        return personaRepository.save(persona);
    }

    // Servicios de Viaje
    public List<Viaje> listarViajes() {
        return viajeRepository.findAll();
    }

    public Optional<Viaje> obtenerViajePorId(Long id) {
        return viajeRepository.findById(id);
    }

    public Viaje guardarViaje(Viaje viaje) {
        return viajeRepository.save(viaje);
    }
}
