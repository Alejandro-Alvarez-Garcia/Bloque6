import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { Categoria } from '../../models';

@Component({
  selector: 'app-categorias',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './categorias.page.html'
})
export class CategoriasComponent implements OnInit {
  categorias: Categoria[] = [];
  nuevo: Categoria = { nombre: '', descripcion: '', tarifaBase: 0 };
  editando = false;
  idEdicion: number | null = null;
  mensaje = '';

  constructor(private api: ApiService<Categoria>) { this.api.endpoint = 'categorias'; }

  ngOnInit() { this.cargar(); }

  cargar() { this.api.listar().subscribe(data => this.categorias = data); }

  guardar() {
    if (this.editando && this.idEdicion != null) {
      this.api.actualizar(this.idEdicion, this.nuevo).subscribe(() => { this.mensaje = 'Categoría actualizada'; this.cancelar(); this.cargar(); });
    } else {
      this.api.crear(this.nuevo).subscribe(() => { this.mensaje = 'Categoría creada'; this.nuevo = { nombre: '', descripcion: '', tarifaBase: 0 }; this.cargar(); });
    }
  }

  editar(c: Categoria) { this.nuevo = { ...c }; this.editando = true; this.idEdicion = c.id!; }

  eliminar(id: number) { if (confirm('¿Eliminar esta categoría?')) { this.api.eliminar(id).subscribe(() => { this.mensaje = 'Categoría eliminada'; this.cargar(); }); } }

  cancelar() { this.nuevo = { nombre: '', descripcion: '', tarifaBase: 0 }; this.editando = false; this.idEdicion = null; }
}
