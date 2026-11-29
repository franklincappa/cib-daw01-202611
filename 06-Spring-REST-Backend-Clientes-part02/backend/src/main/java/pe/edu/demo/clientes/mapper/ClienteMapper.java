package pe.edu.demo.clientes.mapper;

import pe.edu.demo.clientes.dto.ClienteDetalleResponse;
import pe.edu.demo.clientes.dto.ClienteResponse;
import pe.edu.demo.clientes.dto.ContactoResponse;
import pe.edu.demo.clientes.model.Cliente;
import pe.edu.demo.clientes.model.ClienteContacto;

// Convierte entidades JPA en DTOs. Se usa DENTRO de una transacción,
// para poder leer las relaciones sin LazyInitializationException.
public final class ClienteMapper {

    private ClienteMapper() {
    }

    public static ClienteResponse toResponse(Cliente c) {
        return new ClienteResponse(
                c.getIdCliente(),
                c.getTipoDocumento().getIdTipoDocumento(),
                c.getTipoDocumento().getCodigo(),
                c.getNumeroDocumento(),
                c.getNombres(),
                c.getApellidos(),
                c.getEmail(),
                c.getTelefono(),
                c.getDireccion(),
                c.getDepartamento().getIdDepartamento(),
                c.getDepartamento().getNombre(),
                c.getDepartamento().getCapital(),
                c.getFechaRegistro());
    }

    public static ContactoResponse toResponse(ClienteContacto cc) {
        Cliente c = cc.getCliente();
        return new ContactoResponse(
                cc.getIdContacto(),
                cc.getNombreContacto(),
                cc.getParentesco(),
                cc.getTelefono(),
                cc.getEmail(),
                c.getIdCliente(),
                c.getApellidos() + ", " + c.getNombres(),
                c.getDepartamento().getCapital());
    }

    public static ClienteDetalleResponse toDetalle(Cliente c) {
        return new ClienteDetalleResponse(
                toResponse(c),
                c.getContactos().stream().map(ClienteMapper::toResponse).toList());
    }
}
