package pe.edu.demo.clientes.dto;

// Un contacto con los datos básicos de su cliente (relación @ManyToOne)
public record ContactoResponse(
        Integer idContacto,
        String nombreContacto,
        String parentesco,
        String telefono,
        String email,
        Integer idCliente,
        String cliente,            // "Apellidos, Nombres"
        String ciudadCliente
) {
}
