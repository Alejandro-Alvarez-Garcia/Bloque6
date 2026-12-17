import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { Renta } from '../../models';

@Component({
  selector: 'app-rentas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './rentas.page.html'
})
export class RentasComponent implements OnInit {
  rentas: Renta[] = [];
  nueva: Renta = { clienteId: 0, vehiculoId: 0, fechaInicio: '', fechaFinEstimada: '', estado: 'ACTIVA' };
  mensaje = '';

  constructor(private api: ApiService<Renta>) { this.api.endpoint = 'rentas'; }

  ngOnInit() { this.cargar(); }

  cargar() { this.api.listar().subscribe(data => this.rentas = data); }

  crear() {
    this.api.crear(this.nueva).subscribe(() => { this.mensaje = 'Renta creada'; this.nueva = { clienteId: 0, vehiculoId: 0, fechaInicio: '', fechaFinEstimada: '', estado: 'ACTIVA' }; this.cargar(); });
  }

  eliminar(id: number) { if (confirm('¿Eliminar esta renta?')) { this.api.eliminar(id).subscribe(() => { this.mensaje = 'Renta eliminada'; this.cargar(); }); } }
}
