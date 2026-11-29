package pe.edu.demo.clientes.dto;

import java.util.List;

// Detalle de un cliente con su lista de contactos (relación @OneToMany)
public record ClienteDetalleResponse(
        ClienteResponse cliente,
        List<ContactoResponse> contactos
) {
}
