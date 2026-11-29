package pe.edu.demo.clientes.dto;

import java.time.LocalDate;

// Lo que la API DEVUELVE de un cliente (Java -> JSON).
// Es "plano": incluye los datos de sus relaciones @ManyToOne ya resueltos.
public record ClienteResponse(
        Integer idCliente,
        Integer idTipoDocumento,
        String tipoDocumento,      // DNI, CE, PAS, RUC
        String numeroDocumento,
        String nombres,
        String apellidos,
        String email,
        String telefono,
        String direccion,
        Integer idDepartamento,
        String departamento,       // Ej.: La Libertad
        String ciudad,             // Ej.: Trujillo (capital del departamento)
        LocalDate fechaRegistro
) {
}
