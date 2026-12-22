package com.practica.procesamiento.repository;

import com.practica.procesamiento.model.Trabajo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrabajoRepository extends JpaRepository<Trabajo, Long> {}