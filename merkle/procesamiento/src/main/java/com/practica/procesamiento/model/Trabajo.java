package com.practica.procesamiento.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "TRABAJO")
public class Trabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_trabajo")
    private Long id;
    private String nombre;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private String estado = "PENDIENTE";

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

}
