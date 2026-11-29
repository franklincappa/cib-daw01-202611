import { Component, OnInit, inject, signal } from '@angular/core';
import { DatePipe } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { ClienteDetalle as Detalle } from '../../models/cliente';
import { ClienteApi } from '../../services/cliente-api';

@Component({
  imports: [RouterLink, DatePipe],
  selector: 'app-cliente-detalle',
  templateUrl: './cliente-detalle.html',
})
export class ClienteDetalle implements OnInit {
  private readonly clienteApi = inject(ClienteApi);
  private readonly route = inject(ActivatedRoute);

  protected readonly detalle = signal<Detalle | null>(null);

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.clienteApi.obtener(id).subscribe(data => this.detalle.set(data));
  }
}
