import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { Empleado } from '../../models';

@Component({
  selector: 'app-empleados',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './empleados.page.html'
})
export class EmpleadosComponent implements OnInit {
  empleados: Empleado[] = [];
  nuevo: Empleado = { nombreCompleto: '', numeroEmpleado: '', fechaNacimiento: '', telefono: '', username: '', password: '', rol: 'EMPLOYEE' };
  editando = false;
  idEdicion: number | null = null;
  mensaje = '';

  constructor(private api: ApiService<Empleado>) { this.api.endpoint = 'empleados'; }

  ngOnInit() { this.cargar(); }

  cargar() { this.api.listar().subscribe(data => this.empleados = data); }

  guardar() {
    if (this.editando && this.idEdicion != null) {
      this.api.actualizar(this.idEdicion, this.nuevo).subscribe(() => { this.mensaje = 'Empleado actualizado'; this.cancelar(); this.cargar(); });
    } else {
      this.api.crear(this.nuevo).subscribe(() => { this.mensaje = 'Empleado creado'; this.nuevo = { nombreCompleto: '', numeroEmpleado: '', fechaNacimiento: '', telefono: '', username: '', password: '', rol: 'EMPLOYEE' }; this.cargar(); });
    }
  }

  editar(e: Empleado) { this.nuevo = { ...e }; this.editando = true; this.idEdicion = e.id!; }

  eliminar(id: number) { if (confirm('¿Eliminar este empleado?')) { this.api.eliminar(id).subscribe(() => { this.mensaje = 'Empleado eliminado'; this.cargar(); }); } }

  cancelar() { this.nuevo = { nombreCompleto: '', numeroEmpleado: '', fechaNacimiento: '', telefono: '', username: '', password: '', rol: 'EMPLOYEE' }; this.editando = false; this.idEdicion = null; }
}
