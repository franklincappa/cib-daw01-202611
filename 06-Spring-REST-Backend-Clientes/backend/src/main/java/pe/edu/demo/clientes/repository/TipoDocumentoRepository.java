package pe.edu.demo.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.demo.clientes.model.TipoDocumento;

public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Integer> {
}
