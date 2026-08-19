package com.empresa.vuelo.client;

import com.empresa.vuelo.dto.PersonaDTO;
import com.empresa.vuelo.dto.ViajeDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-viaje-persona", url = "${MS_VIAJE_PERSONA_URL:http://localhost:8081}")
public interface ViajePersonaFeignClient {

    @GetMapping("/api/persona/{id}")
    PersonaDTO obtenerPersonaPorId(@PathVariable("id") Long id);

    @GetMapping("/api/viaje/{id}")
    ViajeDTO obtenerViajePorId(@PathVariable("id") Long id);
}
