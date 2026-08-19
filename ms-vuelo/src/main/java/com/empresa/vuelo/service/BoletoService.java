package com.empresa.vuelo.service;

import com.empresa.vuelo.client.ViajePersonaFeignClient;
import com.empresa.vuelo.dto.PersonaDTO;
import com.empresa.vuelo.dto.SolicitudBoletoDTO;
import com.empresa.vuelo.dto.ViajeDTO;
import com.empresa.vuelo.entity.Boleto;
import com.empresa.vuelo.repository.BoletoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BoletoService {

    private final BoletoRepository boletoRepository;
    private final ViajePersonaFeignClient viajePersonaClient;

    public BoletoService(BoletoRepository boletoRepository, ViajePersonaFeignClient viajePersonaClient) {
        this.boletoRepository = boletoRepository;
        this.viajePersonaClient = viajePersonaClient;
    }

    public List<Boleto> listarTodos() {
        return boletoRepository.findAll();
    }

    public Boleto registrarBoleto(SolicitudBoletoDTO solicitud) {
        // Pasos 4 y 5: Obtener datos de la persona y viaje via Feign Client desde ms-viaje-persona
        PersonaDTO persona = viajePersonaClient.obtenerPersonaPorId(solicitud.getPersonaId());
        ViajeDTO viaje = viajePersonaClient.obtenerViajePorId(solicitud.getViajeId());

        if (persona == null || viaje == null) {
            throw new RuntimeException("No se encontraron los datos de la persona o viaje especificados");
        }

        // Paso 6: Registrar el boleto con la informacion de la persona y viaje, incluyendo origen y destino
        Boleto boleto = new Boleto();
        boleto.setCodigoBoleto("BOL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        boleto.setPersonaId(persona.getId());
        boleto.setNombrePasajero(persona.getNombres() + " " + persona.getApellidos());
        boleto.setDniPasajero(persona.getDni());
        
        boleto.setViajeId(viaje.getId());
        boleto.setOrigen(viaje.getOrigen());
        boleto.setDestino(viaje.getDestino());
        boleto.setPrecioTotal(viaje.getPrecio());
        boleto.setFechaEmision(LocalDateTime.now());

        return boletoRepository.save(boleto);
    }
}
