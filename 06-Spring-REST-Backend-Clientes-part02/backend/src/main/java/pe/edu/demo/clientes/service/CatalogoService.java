package pe.edu.demo.clientes.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.demo.clientes.model.Departamento;
import pe.edu.demo.clientes.model.TipoDocumento;
import pe.edu.demo.clientes.repository.DepartamentoRepository;
import pe.edu.demo.clientes.repository.TipoDocumentoRepository;

import java.util.List;

// Catálogos para los combos del front (tablas sin relaciones: se devuelven tal cual)
@Service
@Transactional(readOnly = true)
public class CatalogoService {

    private final DepartamentoRepository departamentoRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;

    public CatalogoService(DepartamentoRepository departamentoRepository,
                           TipoDocumentoRepository tipoDocumentoRepository) {
        this.departamentoRepository = departamentoRepository;
        this.tipoDocumentoRepository = tipoDocumentoRepository;
    }

    public List<Departamento> listarDepartamentos() {
        return departamentoRepository.findAllByOrderByNombreAsc();
    }

    public List<TipoDocumento> listarTiposDocumento() {
        return tipoDocumentoRepository.findAll();
    }
}
