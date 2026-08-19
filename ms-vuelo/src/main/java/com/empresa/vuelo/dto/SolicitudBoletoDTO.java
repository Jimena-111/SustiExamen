package com.empresa.vuelo.dto;

public class SolicitudBoletoDTO {
    private Long personaId;
    private Long viajeId;

    public SolicitudBoletoDTO() {
    }

    public Long getPersonaId() {
        return personaId;
    }

    public void setPersonaId(Long personaId) {
        this.personaId = personaId;
    }

    public Long getViajeId() {
        return viajeId;
    }

    public void setViajeId(Long viajeId) {
        this.viajeId = viajeId;
    }
}
