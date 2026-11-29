import { Routes } from '@angular/router';
import { ClienteDetalle } from './pages/cliente-detalle/cliente-detalle';
import { ClienteForm } from './pages/cliente-form/cliente-form';
import { ClienteLista } from './pages/cliente-lista/cliente-lista';
import { ContactoLista } from './pages/contacto-lista/contacto-lista';

export const routes: Routes = [
  { path: '', redirectTo: 'clientes', pathMatch: 'full' },
  { path: 'clientes', component: ClienteLista },
  { path: 'clientes/nuevo', component: ClienteForm },
  { path: 'clientes/editar/:id', component: ClienteForm },
  { path: 'clientes/:id', component: ClienteDetalle },
  { path: 'contactos', component: ContactoLista },
  { path: '**', redirectTo: 'clientes' }
];
