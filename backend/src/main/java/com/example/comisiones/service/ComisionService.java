package com.example.comisiones.service;

import com.example.comisiones.dto.ComisionResponse;
import com.example.comisiones.model.Regla;
import com.example.comisiones.model.Vendedor;
import com.example.comisiones.model.Venta;
import com.example.comisiones.repository.ReglaRepository;
import com.example.comisiones.repository.VendedorRepository;
import com.example.comisiones.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ComisionService {
    private final VentaRepository ventaRepository;
    private final VendedorRepository vendedorRepository;
    private final ReglaRepository reglaRepository;

    public ComisionService(VentaRepository ventaRepository,
                           VendedorRepository vendedorRepository,
                           ReglaRepository reglaRepository) {
        this.ventaRepository = ventaRepository;
        this.vendedorRepository = vendedorRepository;
        this.reglaRepository = reglaRepository;
    }

    public List<ComisionResponse> calcular(String fechaInicio, String fechaFin) {
        LocalDate inicio = LocalDate.parse(fechaInicio);
        LocalDate fin = LocalDate.parse(fechaFin);

        List<Venta> ventas = ventaRepository.findByFechaVentaBetween(inicio, fin);
        List<Vendedor> vendedores = vendedorRepository.findAll();
        List<Regla> reglas = reglaRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Regla::getMontoMinimo))
                .toList();

        List<ComisionResponse> resultado = new ArrayList<>();

        for (Vendedor vendedor : vendedores) {
            BigDecimal totalVentas = BigDecimal.ZERO;
            BigDecimal totalComision = BigDecimal.ZERO;

            for (Venta venta : ventas) {
                if (venta.getVendedorId().equals(vendedor.getId())) {
                    totalVentas = totalVentas.add(venta.getMonto());

                    Regla reglaAplicable = null;
                    for (Regla regla : reglas) {
                        if (venta.getMonto().compareTo(regla.getMontoMinimo()) >= 0) {
                            reglaAplicable = regla;
                        }
                    }

                    if (reglaAplicable != null) {
                        BigDecimal comision = venta.getMonto().multiply(reglaAplicable.getPorcentaje());
                        totalComision = totalComision.add(comision);
                    }
                }
            }

            resultado.add(new ComisionResponse(
                    vendedor.getNombre(),
                    totalVentas.setScale(2, RoundingMode.HALF_UP),
                    totalComision.setScale(2, RoundingMode.HALF_UP)
            ));
        }

        return resultado;
    }
}
