package com.practica.procesamiento.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "RESPUESTA")
public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_respuesta")
    private Long id;
    @Lob
    private String contenido;
    private LocalDateTime fechaHora = LocalDateTime.now();
    @OneToOne(optional = false)
    @JoinColumn(name = "id_prompt", unique = true)
    @JsonIgnore
    private Prompt prompt;

    public Long getId() { return id; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public Prompt getPrompt() { return prompt; }
    public void setPrompt(Prompt prompt) { this.prompt = prompt; }
}