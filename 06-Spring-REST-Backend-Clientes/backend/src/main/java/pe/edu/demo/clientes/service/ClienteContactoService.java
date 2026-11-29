package pe.edu.demo.clientes.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.demo.clientes.dto.ContactoResponse;
import pe.edu.demo.clientes.mapper.ClienteMapper;
import pe.edu.demo.clientes.repository.ClienteContactoRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClienteContactoService {

    private final ClienteContactoRepository clienteContactoRepository;

    public ClienteContactoService(ClienteContactoRepository clienteContactoRepository) {
        this.clienteContactoRepository = clienteContactoRepository;
    }

    public List<ContactoResponse> listar() {
        return clienteContactoRepository.listarConCliente().stream()
                .map(ClienteMapper::toResponse)
                .toList();
    }
}
