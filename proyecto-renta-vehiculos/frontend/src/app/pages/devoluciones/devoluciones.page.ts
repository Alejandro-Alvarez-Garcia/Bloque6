import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { Devolucion } from '../../models';

@Component({
  selector: 'app-devoluciones',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './devoluciones.page.html'
})
export class DevolucionesComponent implements OnInit {
  devoluciones: Devolucion[] = [];
  nueva: Devolucion = { rentaId: 0, observaciones: '', kilometrajeFinal: 0 };
  mensaje = '';

  constructor(private api: ApiService<Devolucion>) { this.api.endpoint = 'devoluciones'; }

  ngOnInit() { this.cargar(); }

  cargar() { this.api.listar().subscribe(data => this.devoluciones = data); }

  registrar() {
    this.api.crear(this.nueva).subscribe(() => { this.mensaje = 'Devolución registrada'; this.nueva = { rentaId: 0, observaciones: '', kilometrajeFinal: 0 }; this.cargar(); });
  }

  eliminar(id: number) { if (confirm('¿Eliminar esta devolución?')) { this.api.eliminar(id).subscribe(() => { this.mensaje = 'Devolución eliminada'; this.cargar(); }); } }
}
