import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

const API_URL = 'http://localhost:8080';
const TOKEN_KEY = 'rentas_token';

@Injectable({ providedIn: 'root' })
export class ApiService<T> {
  endpoint: string = '';

  constructor(protected http: HttpClient) {}

  private getHeaders() {
    const token = localStorage.getItem(TOKEN_KEY);
    return token ? { headers: new HttpHeaders({ Authorization: `Bearer ${token}` }) } : {};
  }

  listar(): Observable<T[]> {
    return this.http.get<T[]>(`${API_URL}/${this.endpoint}`, this.getHeaders());
  }

  obtener(id: number): Observable<T> {
    return this.http.get<T>(`${API_URL}/${this.endpoint}/${id}`, this.getHeaders());
  }

  crear(data: any): Observable<T> {
    return this.http.post<T>(`${API_URL}/${this.endpoint}`, data, this.getHeaders());
  }

  actualizar(id: number, data: any): Observable<T> {
    return this.http.put<T>(`${API_URL}/${this.endpoint}/${id}`, data, this.getHeaders());
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${API_URL}/${this.endpoint}/${id}`, this.getHeaders());
  }
}
