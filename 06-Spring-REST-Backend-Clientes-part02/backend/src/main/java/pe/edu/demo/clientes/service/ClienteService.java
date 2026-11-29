package pe.edu.demo.clientes.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.demo.clientes.dto.ClienteDetalleResponse;
import pe.edu.demo.clientes.dto.ClienteRequest;
import pe.edu.demo.clientes.dto.ClienteResponse;
import pe.edu.demo.clientes.exception.RecursoNoEncontradoException;
import pe.edu.demo.clientes.mapper.ClienteMapper;
import pe.edu.demo.clientes.model.Cliente;
import pe.edu.demo.clientes.model.Departamento;
import pe.edu.demo.clientes.model.TipoDocumento;
import pe.edu.demo.clientes.repository.ClienteRepository;
import pe.edu.demo.clientes.repository.DepartamentoRepository;
import pe.edu.demo.clientes.repository.TipoDocumentoRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final DepartamentoRepository departamentoRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;

    public ClienteService(ClienteRepository clienteRepository,
                          DepartamentoRepository departamentoRepository,
                          TipoDocumentoRepository tipoDocumentoRepository) {
        this.clienteRepository = clienteRepository;
        this.departamentoRepository = departamentoRepository;
        this.tipoDocumentoRepository = tipoDocumentoRepository;
    }

    // ---------- Lecturas ----------
    public List<ClienteResponse> listar(Integer idDepartamento) {
        List<Cliente> clientes = (idDepartamento == null)
                ? clienteRepository.findAllByOrderByApellidosAsc()
                : clienteRepository.findByDepartamentoIdDepartamentoOrderByApellidosAsc(idDepartamento);
        return clientes.stream().map(ClienteMapper::toResponse).toList();
    }

    public ClienteDetalleResponse obtener(Integer id) {
        Cliente cliente = clienteRepository.buscarConContactos(id)   // JOIN FETCH de los contactos
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado: " + id));
        return ClienteMapper.toDetalle(cliente);
    }

    // ---------- Escrituras ----------
    @Transactional
    public ClienteResponse crear(ClienteRequest request) {
        Cliente cliente = new Cliente();
        copiarDatos(request, cliente);
        return ClienteMapper.toResponse(clienteRepository.save(cliente));   // INSERT
    }

    @Transactional
    public ClienteResponse actualizar(Integer id, ClienteRequest request) {
        Cliente cliente = buscarEntidad(id);   // Entidad existente: sus contactos no se tocan
        copiarDatos(request, cliente);
        return ClienteMapper.toResponse(clienteRepository.save(cliente));   // UPDATE
    }

    @Transactional
    public void eliminar(Integer id) {
        Cliente cliente = buscarEntidad(id);
        clienteRepository.delete(cliente);   // cascade ALL: primero sus contactos, luego el cliente
    }

    // ---------- Apoyo ----------
    private Cliente buscarEntidad(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado: " + id));
    }

    // Pasa los datos del JSON a la entidad; las relaciones se buscan por su id
    private void copiarDatos(ClienteRequest request, Cliente cliente) {
        TipoDocumento tipo = tipoDocumentoRepository.findById(request.idTipoDocumento())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Tipo de documento no encontrado: " + request.idTipoDocumento()));
        Departamento departamento = departamentoRepository.findById(request.idDepartamento())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Departamento no encontrado: " + request.idDepartamento()));

        cliente.setTipoDocumento(tipo);
        cliente.setDepartamento(departamento);
        cliente.setNumeroDocumento(request.numeroDocumento());
        cliente.setNombres(request.nombres());
        cliente.setApellidos(request.apellidos());
        cliente.setEmail(request.email());
        cliente.setTelefono(request.telefono());
        cliente.setDireccion(request.direccion());
    }
}
