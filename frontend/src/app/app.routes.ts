import { Routes } from '@angular/router';
import { ComisionesComponent } from './pages/comisiones/comisiones.component';

export const routes: Routes = [
  { path: '', component: ComisionesComponent },
  { path: '**', redirectTo: '' }
];
