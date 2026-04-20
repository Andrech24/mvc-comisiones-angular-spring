package com.example.comisiones.repository;

import com.example.comisiones.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {
    List<Venta> findByFechaVentaBetween(LocalDate fechaInicio, LocalDate fechaFin);
}
