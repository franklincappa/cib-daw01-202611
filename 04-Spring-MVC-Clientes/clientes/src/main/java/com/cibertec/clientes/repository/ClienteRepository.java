package com.cibertec.clientes.repository;

import com.cibertec.clientes.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    //Todos los clientes ordenados por apellidos
    List<Cliente> findAllByOrderByApellidosAsc();

    //Filtrar clientes por idDepartamento
    List<Cliente> findByDepartamentoIdDepartamentoOrderByApellidosAsc(Integer idDepartamento);
}
