package com.example.comisiones.dto;

import java.math.BigDecimal;

public class ComisionResponse {
    private String nombre;
    private BigDecimal totalVentas;
    private BigDecimal totalComision;

    public ComisionResponse(String nombre, BigDecimal totalVentas, BigDecimal totalComision) {
        this.nombre = nombre;
        this.totalVentas = totalVentas;
        this.totalComision = totalComision;
    }

    public String getNombre() { return nombre; }
    public BigDecimal getTotalVentas() { return totalVentas; }
    public BigDecimal getTotalComision() { return totalComision; }
}
