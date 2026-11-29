// Interfaces con la misma forma que los JSON de la API (los DTO de Spring)

export interface Cliente {
  idCliente: number;
  idTipoDocumento: number;
  tipoDocumento: string;
  numeroDocumento: string;
  nombres: string;
  apellidos: string;
  email: string | null;
  telefono: string | null;
  direccion: string | null;
  idDepartamento: number;
  departamento: string;
  ciudad: string;
  fechaRegistro: string;
}

// Lo que se envía en POST y PUT
export interface ClienteRequest {
  idTipoDocumento: number;
  numeroDocumento: string;
  nombres: string;
  apellidos: string;
  email: string;
  telefono: string;
  direccion: string;
  idDepartamento: number;
}

export interface Contacto {
  idContacto: number;
  nombreContacto: string;
  parentesco: string;
  telefono: string | null;
  email: string | null;
  idCliente: number;
  cliente: string;
  ciudadCliente: string;
}

export interface ClienteDetalle {
  cliente: Cliente;
  contactos: Contacto[];
}

export interface Departamento {
  idDepartamento: number;
  nombre: string;
  capital: string;
}

export interface TipoDocumento {
  idTipoDocumento: number;
  codigo: string;
  descripcion: string;
}
