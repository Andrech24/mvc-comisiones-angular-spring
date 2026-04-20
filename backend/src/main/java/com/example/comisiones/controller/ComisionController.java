package com.example.comisiones.controller;

import com.example.comisiones.dto.ComisionResponse;
import com.example.comisiones.dto.RangoFechaRequest;
import com.example.comisiones.service.ComisionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comisiones")
public class ComisionController {
    private final ComisionService comisionService;

    public ComisionController(ComisionService comisionService) {
        this.comisionService = comisionService;
    }

    @PostMapping
    public List<ComisionResponse> calcular(@Valid @RequestBody RangoFechaRequest request) {
        return comisionService.calcular(request.getFechaInicio(), request.getFechaFin());
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
