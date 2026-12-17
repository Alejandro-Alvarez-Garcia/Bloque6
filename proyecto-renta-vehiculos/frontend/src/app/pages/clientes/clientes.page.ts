import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { Cliente } from '../../models';

@Component({
  selector: 'app-clientes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './clientes.page.html'
})
export class ClientesComponent implements OnInit {
  clientes: Cliente[] = [];
  nuevo: Cliente = { nombreCompleto: '', direccion: '', fechaNacimiento: '', telefono: '' };
  editando: boolean = false;
  idEdicion: number | null = null;
  mensaje: string = '';

  constructor(private api: ApiService<Cliente>) {
    this.api.endpoint = 'clientes';
  }

  ngOnInit() { this.cargar(); }

  cargar() {
    this.api.listar().subscribe(data => this.clientes = data);
  }

  guardar() {
    if (this.editando && this.idEdicion != null) {
      this.api.actualizar(this.idEdicion, this.nuevo).subscribe(() => {
        this.mensaje = 'Cliente actualizado';
        this.cancelar();
        this.cargar();
      });
    } else {
      this.api.crear(this.nuevo).subscribe(() => {
        this.mensaje = 'Cliente creado';
        this.nuevo = { nombreCompleto: '', direccion: '', fechaNacimiento: '', telefono: '' };
        this.cargar();
      });
    }
  }

  editar(c: Cliente) {
    this.nuevo = { ...c };
    this.editando = true;
    this.idEdicion = c.id!;
  }

  eliminar(id: number) {
    if (confirm('¿Eliminar este cliente?')) {
      this.api.eliminar(id).subscribe(() => {
        this.mensaje = 'Cliente eliminado';
        this.cargar();
      });
    }
  }

  cancelar() {
    this.nuevo = { nombreCompleto: '', direccion: '', fechaNacimiento: '', telefono: '' };
    this.editando = false;
    this.idEdicion = null;
  }
}
