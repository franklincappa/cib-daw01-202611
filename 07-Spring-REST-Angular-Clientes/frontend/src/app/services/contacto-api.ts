import { HttpClient } from '@angular/common/http';
import { Service, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { API_URL } from '../api.config';
import { Contacto } from '../models/cliente';

@Service()
export class ContactoApi {
  private readonly http = inject(HttpClient);

  listar(): Observable<Contacto[]> {
    return this.http.get<Contacto[]>(`${API_URL}/contactos`);
  }
}
