package pe.edu.demo.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.demo.clientes.model.Departamento;

import java.util.List;

public interface DepartamentoRepository extends JpaRepository<Departamento, Integer> {

    List<Departamento> findAllByOrderByNombreAsc();
}
