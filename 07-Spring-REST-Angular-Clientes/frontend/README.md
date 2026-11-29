# gestion-clientes-web (Angular 22)

Front de la versión 3 de Gestión de Clientes. Consume la API REST del backend en `http://localhost:8080/api`.

## Ejecutar

```bash
npm install
npm start          # o: ng serve
```

Abre <http://localhost:4200>. El backend debe estar corriendo en el puerto 8080.

## Estructura

```
src/app/
├── api.config.ts            URL base de la API
├── models/cliente.ts        Interfaces con la forma de los JSON
├── services/                ClienteApi, CatalogoApi, ContactoApi (HttpClient)
├── pages/
│   ├── cliente-lista/       Listado + filtro por departamento + eliminar
│   ├── cliente-form/        Crear y editar (formulario reactivo)
│   ├── cliente-detalle/     Cliente con sus contactos
│   └── contacto-lista/      Todos los contactos
├── app.routes.ts            Rutas
└── app.config.ts            provideHttpClient + provideRouter
```
