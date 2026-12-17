import { Routes } from '@angular/router';
import { LoginComponent } from './pages/login/login.page';
import { ClientesComponent } from './pages/clientes/clientes.page';
import { VehiculosComponent } from './pages/vehiculos/vehiculos.page';
import { CategoriasComponent } from './pages/categorias/categorias.page';
import { RentasComponent } from './pages/rentas/rentas.page';
import { DevolucionesComponent } from './pages/devoluciones/devoluciones.page';
import { ReportesComponent } from './pages/reportes/reportes.page';
import { EmpleadosComponent } from './pages/empleados/empleados.page';
import { AuthGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'clientes', component: ClientesComponent, canActivate: [AuthGuard] },
  { path: 'vehiculos', component: VehiculosComponent, canActivate: [AuthGuard] },
  { path: 'categorias', component: CategoriasComponent, canActivate: [AuthGuard] },
  { path: 'empleados', component: EmpleadosComponent, canActivate: [AuthGuard] },
  { path: 'rentas', component: RentasComponent, canActivate: [AuthGuard] },
  { path: 'devoluciones', component: DevolucionesComponent, canActivate: [AuthGuard] },
  { path: 'reportes', component: ReportesComponent, canActivate: [AuthGuard] },
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: '**', redirectTo: '/login' }
];
