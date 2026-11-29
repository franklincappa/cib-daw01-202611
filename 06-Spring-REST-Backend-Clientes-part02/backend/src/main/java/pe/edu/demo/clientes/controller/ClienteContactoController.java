package pe.edu.demo.clientes.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.demo.clientes.dto.ContactoResponse;
import pe.edu.demo.clientes.service.ClienteContactoService;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
@Tag(name = "Contactos", description = "Listado de contactos de clientes")
public class ClienteContactoController {

    private final ClienteContactoService clienteContactoService;

    public ClienteContactoController(ClienteContactoService clienteContactoService) {
        this.clienteContactoService = clienteContactoService;
    }

    @Operation(summary = "Listar todos los contactos con su cliente")
    @GetMapping
    public List<ContactoResponse> listar() {
        return clienteContactoService.listar();
    }
}
