package com.example.comisiones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "regla")
public class Regla {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "monto_minimo", nullable = false)
    private BigDecimal montoMinimo;

    @Column(nullable = false)
    private BigDecimal porcentaje;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public BigDecimal getMontoMinimo() { return montoMinimo; }
    public void setMontoMinimo(BigDecimal montoMinimo) { this.montoMinimo = montoMinimo; }
    public BigDecimal getPorcentaje() { return porcentaje; }
    public void setPorcentaje(BigDecimal porcentaje) { this.porcentaje = porcentaje; }
}
