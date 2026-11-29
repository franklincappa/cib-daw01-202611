package pe.edu.demo.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.edu.demo.clientes.model.ClienteContacto;

import java.util.List;

public interface ClienteContactoRepository extends JpaRepository<ClienteContacto, Integer> {

    // Contactos con su cliente, ordenados por el apellido del cliente
    @Query("""
            SELECT cc FROM ClienteContacto cc
            JOIN FETCH cc.cliente c
            ORDER BY c.apellidos, cc.nombreContacto""")
    List<ClienteContacto> listarConCliente();
}
