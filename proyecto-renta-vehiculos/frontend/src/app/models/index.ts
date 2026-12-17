export interface Cliente {
  id?: number;
  nombreCompleto: string;
  direccion: string;
  fechaNacimiento: string;
  telefono: string;
}

export interface Vehiculo {
  id?: number;
  placa: string;
  marca: string;
  modelo: string;
  anio: number;
  categoriaId: number;
  categoriaNombre?: string;
  estado: string;
  disponible: boolean;
}

export interface Categoria {
  id?: number;
  nombre: string;
  descripcion?: string;
  tarifaBase: number;
}

export interface Empleado {
  id?: number;
  nombreCompleto: string;
  numeroEmpleado: string;
  fechaNacimiento: string;
  telefono: string;
  username: string;
  password?: string;
  rol: string;
}

export interface Renta {
  id?: number;
  clienteId: number;
  clienteNombre?: string;
  vehiculoId: number;
  vehiculoPlaca?: string;
  empleadoId?: number;
  empleadoNombre?: string;
  fechaInicio: string;
  fechaFinEstimada: string;
  fechaFinReal?: string;
  estado: string;
  total?: number;
}

export interface Devolucion {
  id?: number;
  rentaId: number;
  fechaDevolucion?: string;
  observaciones?: string;
  kilometrajeFinal?: number;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface LoginResponse {
  token: string;
  username: string;
  rol: string;
}
