package com.cibertec.clientes.service;

import com.cibertec.clientes.model.Cliente;
import com.cibertec.clientes.model.Departamento;
import com.cibertec.clientes.model.TipoDocumento;
import com.cibertec.clientes.repository.ClienteRepository;
import com.cibertec.clientes.repository.DepartamentoRepository;
import com.cibertec.clientes.repository.TipoDocumentoRepository;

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

    public List<Departamento> listarDepartamentos(){
        return departamentoRepository.findAllByOrderByNombreAsc();
    }

    public List<TipoDocumento> listarTipoDocumento(){
        return tipoDocumentoRepository.findAll();
    }
}
