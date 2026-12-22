package com.practica.procesamiento.repository;

import com.practica.procesamiento.model.Prompt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromptRepository extends JpaRepository<Prompt, Long> {}