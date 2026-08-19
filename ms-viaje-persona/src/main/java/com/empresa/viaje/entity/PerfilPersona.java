package com.empresa.viaje.entity;

import jakarta.persistence.*;

// Entidad que representa la informacion de contacto/perfil de la persona (Relacion 1 a 1)
@Entity
@Table(name = "tb_perfil_persona")
public class PerfilPersona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroTelefono;
    private String direccion;
    private String tipoDocumento;

    public PerfilPersona() {
    }

    public PerfilPersona(String numeroTelefono, String direccion, String tipoDocumento) {
        this.numeroTelefono = numeroTelefono;
        this.direccion = direccion;
        this.tipoDocumento = tipoDocumento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
}
