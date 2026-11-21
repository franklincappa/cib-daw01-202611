package com.cibertec.clientes.service;

import com.cibertec.clientes.model.Cliente;
import com.cibertec.clientes.model.Departamento;
import com.cibertec.clientes.model.TipoDocumento;
import com.cibertec.clientes.repository.ClienteRepository;
import com.cibertec.clientes.repository.DepartamentoRepository;
import com.cibertec.clientes.repository.TipoDocumentoRepository;

import org.hibernate.boot.beanvalidation.IntegrationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final DepartamentoRepository departamentoRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;

    public ClienteService(ClienteRepository clienteRepository, DepartamentoRepository departamentoRepository, TipoDocumentoRepository tipoDocumentoRepository) {
        this.clienteRepository= clienteRepository;
        this.departamentoRepository= departamentoRepository;
        this.tipoDocumentoRepository=tipoDocumentoRepository;
    }

    public List<Cliente> listar(Integer idDepartamento){
        if (idDepartamento == null){
            return clienteRepository.findAllByOrderByApellidosAsc();
        }
        return clienteRepository.findByDepartamentoIdDepartamentoOrderByApellidosAsc(idDepartamento);
    }

    @Transactional
    public void guardar(Cliente form) {
        Cliente cliente = (form.getIdCliente() == null) ? new Cliente() : buscarPorId(form.getIdCliente());
        cliente.setTipoDocumento(
                tipoDocumentoRepository.getReferenceById(form.getTipoDocumento().getIdTipoDocumento()));
        cliente.setDepartamento(
                departamentoRepository.getReferenceById(form.getDepartamento().getIdDepartamento()));

        cliente.setNumeroDocumento(form.getNumeroDocumento());
        cliente.setNombres(form.getNombres());
        cliente.setApellidos(form.getApellidos());
        cliente.setEmail(form.getEmail());
        cliente.setTelefono(form.getTelefono());
        cliente.setDireccion(form.getDireccion());

        clienteRepository.save(cliente);
    }

    @Transactional
    public void eliminar(Integer id){
        clienteRepository.deleteById(id);
    }

    public Cliente buscarPorId(Integer id){
        return clienteRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado" + id));
    }

    public List<Departamento> listarDepartamentos(){
        return departamentoRepository.findAllByOrderByNombreAsc();
    }

    public List<TipoDocumento> listarTiposDocumento(){
        return tipoDocumentoRepository.findAll();
    }
}
