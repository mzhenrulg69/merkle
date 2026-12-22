package com.practica.procesamiento.controller;

import com.practica.procesamiento.model.Trabajo;
import com.practica.procesamiento.service.ImportacionService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/trabajos")
public class TrabajoController {
    private final ImportacionService importacionService;

    public TrabajoController(ImportacionService importacionService) {
        this.importacionService = importacionService;
    }

    @PostMapping("/importar")
    public ResponseEntity<Trabajo> importar(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.status(HttpStatus.CREATED).body(importacionService.importar(file));
    }
}}
