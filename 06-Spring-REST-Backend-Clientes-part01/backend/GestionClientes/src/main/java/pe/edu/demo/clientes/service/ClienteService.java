package pe.edu.demo.clientes.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.demo.clientes.dto.ClienteResponse;
import pe.edu.demo.clientes.mapper.ClienteMapper;
import pe.edu.demo.clientes.model.Cliente;
import pe.edu.demo.clientes.repository.ClienteRepository;
import pe.edu.demo.clientes.repository.DepartamentoRepository;
import pe.edu.demo.clientes.repository.TipoDocumentoRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteResponse> listar(Integer idDepartamento) {
        List<Cliente> clientes = (idDepartamento == null)
                ? clienteRepository.findAllByOrderByApellidosAsc()
                : clienteRepository.findByDepartamentoIdDepartamentoOrderByApellidosAsc(idDepartamento);
        return clientes.stream().map(ClienteMapper::toResponse).toList();
    }

}

