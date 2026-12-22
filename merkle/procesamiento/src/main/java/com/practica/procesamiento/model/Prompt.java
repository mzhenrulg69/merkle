package com.practica.procesamiento.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "PROMPT")
public class Prompt {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prompt")
    private Long id;
    @Column(length = 4000)
    private String texto;
    private String estado = "PENDIENTE";
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_trabajo")
    @JsonIgnore
    private Trabajo trabajo;

    public Long getId() { return id; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Trabajo getTrabajo() { return trabajo; }
    public void setTrabajo(Trabajo trabajo) { this.trabajo = trabajo; }

}
