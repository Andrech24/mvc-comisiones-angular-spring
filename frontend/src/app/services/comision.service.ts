import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Comision } from '../models/comision.model';

@Injectable({ providedIn: 'root' })
export class ComisionService {
  private http = inject(HttpClient);
  private apiUrl = `${environment.apiUrl}/comisiones`;

  calcular(fechaInicio: string, fechaFin: string): Observable<Comision[]> {
    return this.http.post<Comision[]>(this.apiUrl, { fechaInicio, fechaFin });
  }
}
