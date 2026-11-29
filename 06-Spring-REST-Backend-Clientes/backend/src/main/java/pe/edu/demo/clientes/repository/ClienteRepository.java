package pe.edu.demo.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.demo.clientes.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    // Todos los clientes ordenados por apellidos
    List<Cliente> findAllByOrderByApellidosAsc();

    // Filtra navegando la relación: Cliente -> departamento -> idDepartamento
    List<Cliente> findByDepartamentoIdDepartamentoOrderByApellidosAsc(Integer idDepartamento);

    // Trae el cliente y sus contactos en UNA sola consulta (JOIN FETCH)
    @Query("""
            SELECT c FROM Cliente c
            LEFT JOIN FETCH c.contactos
            WHERE c.idCliente = :id""")
    Optional<Cliente> buscarConContactos(@Param("id") Integer id);
}
