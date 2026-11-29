import { Component, OnInit, inject, signal } from '@angular/core';
import { DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Cliente, Departamento } from '../../models/cliente';
import { CatalogoApi } from '../../services/catalogo-api';
import { ClienteApi } from '../../services/cliente-api';

@Component({
  imports: [RouterLink, FormsModule, DatePipe],
  selector: 'app-cliente-lista',
  templateUrl: './cliente-lista.html',
})
export class ClienteLista implements OnInit {
  private readonly clienteApi = inject(ClienteApi);
  private readonly catalogoApi = inject(CatalogoApi);

  // signal: cuando cambia su valor, la vista se actualiza sola
  protected readonly clientes = signal<Cliente[]>([]);
  protected readonly departamentos = signal<Departamento[]>([]);
  protected readonly mensaje = signal('');
  protected idDepartamento: number | null = null;

  ngOnInit(): void {
    // Mensaje enviado por el formulario al volver (router state)
    this.mensaje.set(history.state?.mensaje ?? '');
    this.catalogoApi.departamentos().subscribe(data => this.departamentos.set(data));
    this.listar();
  }

  protected listar(): void {
    this.clienteApi.listar(this.idDepartamento).subscribe(data => this.clientes.set(data));
  }

  protected eliminar(cliente: Cliente): void {
    if (!confirm(`¿Eliminar a ${cliente.nombres} ${cliente.apellidos} y todos sus contactos?`)) {
      return;
    }
    this.clienteApi.eliminar(cliente.idCliente).subscribe(() => {
      this.mensaje.set('Cliente y sus contactos eliminados');
      this.listar();
    });
  }
}
