import { HttpClient } from '@angular/common/http';
import { Service, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { API_URL } from '../api.config';
import { Departamento, TipoDocumento } from '../models/cliente';

@Service()
export class CatalogoApi {
  private readonly http = inject(HttpClient);

  departamentos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${API_URL}/departamentos`);
  }

  tiposDocumento(): Observable<TipoDocumento[]> {
    return this.http.get<TipoDocumento[]>(`${API_URL}/tipos-documento`);
  }
}
