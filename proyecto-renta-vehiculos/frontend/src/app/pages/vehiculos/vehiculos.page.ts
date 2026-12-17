import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { Vehiculo } from '../../models';

@Component({
  selector: 'app-vehiculos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './vehiculos.page.html'
})
export class VehiculosComponent implements OnInit {
  vehiculos: Vehiculo[] = [];
  nuevo: Vehiculo = { placa: '', marca: '', modelo: '', anio: new Date().getFullYear(), categoriaId: 0, estado: 'DISPONIBLE', disponible: true };
  editando = false;
  idEdicion: number | null = null;
  mensaje = '';

  constructor(private api: ApiService<Vehiculo>) { this.api.endpoint = 'vehiculos'; }

  ngOnInit() { this.cargar(); }

  cargar() { this.api.listar().subscribe(data => this.vehiculos = data); }

  guardar() {
    if (this.editando && this.idEdicion != null) {
      this.api.actualizar(this.idEdicion, this.nuevo).subscribe(() => { this.mensaje = 'Vehículo actualizado'; this.cancelar(); this.cargar(); });
    } else {
      this.api.crear(this.nuevo).subscribe(() => { this.mensaje = 'Vehículo creado'; this.nuevo = { placa: '', marca: '', modelo: '', anio: new Date().getFullYear(), categoriaId: 0, estado: 'DISPONIBLE', disponible: true }; this.cargar(); });
    }
  }

  editar(v: Vehiculo) { this.nuevo = { ...v }; this.editando = true; this.idEdicion = v.id!; }

  eliminar(id: number) { if (confirm('¿Eliminar este vehículo?')) { this.api.eliminar(id).subscribe(() => { this.mensaje = 'Vehículo eliminado'; this.cargar(); }); } }

  cancelar() { this.nuevo = { placa: '', marca: '', modelo: '', anio: new Date().getFullYear(), categoriaId: 0, estado: 'DISPONIBLE', disponible: true }; this.editando = false; this.idEdicion = null; }
}
