import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ComisionService } from '../../services/comision.service';
import { Comision } from '../../models/comision.model';

@Component({
  selector: 'app-comisiones',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './comisiones.component.html',
  styleUrl: './comisiones.component.css'
})
export class ComisionesComponent {
  fechaInicio = '';
  fechaFin = '';
  resultados: Comision[] = [];
  cargando = false;
  error = '';

  private comisionService = inject(ComisionService);

  calcular(): void {
    this.error = '';

    if (!this.fechaInicio || !this.fechaFin) {
      this.error = 'Debes seleccionar ambas fechas.';
      return;
    }

    if (this.fechaInicio > this.fechaFin) {
      this.error = 'La fecha de inicio no puede ser mayor a la fecha final.';
      return;
    }

    this.cargando = true;
    this.comisionService.calcular(this.fechaInicio, this.fechaFin).subscribe({
      next: (data) => {
        this.resultados = data;
        this.cargando = false;
      },
      error: (err) => {
        console.error(err);
        this.error = 'No se pudo calcular. Revisa la conexión del backend o la base de datos.';
        this.cargando = false;
      }
    });
  }
}
