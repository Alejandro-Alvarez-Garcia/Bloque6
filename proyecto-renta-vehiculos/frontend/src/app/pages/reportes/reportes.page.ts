import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-reportes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reportes.page.html'
})
export class ReportesComponent implements OnInit {
  reporte: any = {};
  cargando = false;

  constructor(private http: HttpClient) {}

  ngOnInit() { this.cargar(); }

  cargar() {
    this.cargando = true;
    this.http.get<any>('http://localhost:8080/reportes').subscribe({
      next: data => { this.reporte = data; this.cargando = false; },
      error: () => this.cargando = false
    });
  }
}
