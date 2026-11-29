package pe.edu.demo.clientes.mapper;

import pe.edu.demo.clientes.dto.ClienteResponse;
import pe.edu.demo.clientes.model.Cliente;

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

}

