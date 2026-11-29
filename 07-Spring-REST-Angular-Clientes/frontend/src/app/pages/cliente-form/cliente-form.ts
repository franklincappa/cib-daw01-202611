import { Component, OnInit, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ClienteRequest, Departamento, TipoDocumento } from '../../models/cliente';
import { CatalogoApi } from '../../services/catalogo-api';
import { ClienteApi } from '../../services/cliente-api';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-cliente-form',
  templateUrl: './cliente-form.html',
})
export class ClienteForm implements OnInit {
  private readonly clienteApi = inject(ClienteApi);
  private readonly catalogoApi = inject(CatalogoApi);
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);
  private readonly fb = inject(FormBuilder);

  protected readonly tiposDocumento = signal<TipoDocumento[]>([]);
  protected readonly departamentos = signal<Departamento[]>([]);
  protected readonly titulo = signal('Nuevo cliente');
  protected readonly error = signal('');
  private id: number | null = null;

  // Formulario reactivo: mismos campos que ClienteRequest
  protected readonly form = this.fb.nonNullable.group({
    idTipoDocumento: [null as number | null, Validators.required],
    numeroDocumento: ['', Validators.required],
    nombres: ['', Validators.required],
    apellidos: ['', Validators.required],
    email: [''],
    telefono: [''],
    direccion: [''],
    idDepartamento: [null as number | null, Validators.required],
  });

  ngOnInit(): void {
    this.catalogoApi.tiposDocumento().subscribe(data => this.tiposDocumento.set(data));
    this.catalogoApi.departamentos().subscribe(data => this.departamentos.set(data));

    // Si la ruta trae :id estamos editando: cargamos el cliente en el formulario
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.id = Number(idParam);
      this.titulo.set('Editar cliente');
      this.clienteApi.obtener(this.id).subscribe(({ cliente: c }) => this.form.patchValue({
        idTipoDocumento: c.idTipoDocumento,
        numeroDocumento: c.numeroDocumento,
        nombres: c.nombres,
        apellidos: c.apellidos,
        email: c.email ?? '',
        telefono: c.telefono ?? '',
        direccion: c.direccion ?? '',
        idDepartamento: c.idDepartamento,
      }));
    }
  }

  protected guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const datos = this.form.getRawValue() as ClienteRequest;
    const peticion = this.id
      ? this.clienteApi.actualizar(this.id, datos)   // PUT
      : this.clienteApi.crear(datos);                // POST

    peticion.subscribe({
      next: () => this.router.navigate(['/clientes'], { state: { mensaje: 'Cliente guardado correctamente' } }),
      error: err => this.error.set(err.error?.detail ?? 'No se pudo guardar el cliente'),
    });
  }

  // true si el campo fue tocado y no es válido (para pintarlo en rojo)
  protected invalido(campo: string): boolean {
    const control = this.form.get(campo);
    return !!control && control.invalid && control.touched;
  }
}
