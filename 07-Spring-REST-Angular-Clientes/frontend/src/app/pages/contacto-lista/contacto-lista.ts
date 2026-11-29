import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Contacto } from '../../models/cliente';
import { ContactoApi } from '../../services/contacto-api';

@Component({
  imports: [RouterLink],
  selector: 'app-contacto-lista',
  templateUrl: './contacto-lista.html',
})
export class ContactoLista implements OnInit {
  private readonly contactoApi = inject(ContactoApi);

  protected readonly contactos = signal<Contacto[]>([]);

  ngOnInit(): void {
    this.contactoApi.listar().subscribe(data => this.contactos.set(data));
  }
}
