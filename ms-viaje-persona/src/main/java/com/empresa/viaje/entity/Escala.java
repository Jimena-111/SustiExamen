package com.empresa.viaje.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_escala")
public class Escala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ciudadEscala;
    private Integer duracionMinutos;

    @ManyToMany(mappedBy = "escalas")
    @JsonIgnoreProperties("escalas")
    private Set<Viaje> viajes = new HashSet<>();

    public Escala() {
    }

    public Escala(String ciudadEscala, Integer duracionMinutos) {
        this.ciudadEscala = ciudadEscala;
        this.duracionMinutos = duracionMinutos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCiudadEscala() {
        return ciudadEscala;
    }

    public void setCiudadEscala(String ciudadEscala) {
        this.ciudadEscala = ciudadEscala;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public Set<Viaje> getViajes() {
        return viajes;
    }

    public void setViajes(Set<Viaje> viajes) {
        this.viajes = viajes;
    }
}
