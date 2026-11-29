import { HttpClient, HttpParams } from '@angular/common/http';
import { Service, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { API_URL } from '../api.config';
import { Cliente, ClienteDetalle, ClienteRequest } from '../models/cliente';

@Service()
export class ClienteApi {
  private readonly http = inject(HttpClient);
  private readonly url = `${API_URL}/clientes`;

  // GET /api/clientes  o  /api/clientes?idDepartamento=15
  listar(idDepartamento?: number | null): Observable<Cliente[]> {
    let params = new HttpParams();
    if (idDepartamento) {
      params = params.set('idDepartamento', idDepartamento);
    }
    return this.http.get<Cliente[]>(this.url, { params });
  }

  // GET /api/clientes/1  (cliente + contactos)
  obtener(id: number): Observable<ClienteDetalle> {
    return this.http.get<ClienteDetalle>(`${this.url}/${id}`);
  }

  // POST /api/clientes
  crear(cliente: ClienteRequest): Observable<Cliente> {
    return this.http.post<Cliente>(this.url, cliente);
  }

  // PUT /api/clientes/1
  actualizar(id: number, cliente: ClienteRequest): Observable<Cliente> {
    return this.http.put<Cliente>(`${this.url}/${id}`, cliente);
  }

  // DELETE /api/clientes/1
  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
