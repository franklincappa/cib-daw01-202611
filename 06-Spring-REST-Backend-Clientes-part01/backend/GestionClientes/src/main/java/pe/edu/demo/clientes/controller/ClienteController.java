package pe.edu.demo.clientes.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.demo.clientes.dto.ClienteResponse;
import pe.edu.demo.clientes.service.ClienteService;

import java.net.URI;
import java.util.List;

@RestController                      // Devuelve JSON (no vistas)
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "CRUD de clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @Operation(summary = "Listar clientes", description = "Opcionalmente filtra por departamento")
    @GetMapping
    public List<ClienteResponse> listar(
            @Parameter(description = "Id del departamento (opcional)", example = "15")
            @RequestParam(required = false) Integer idDepartamento) {
        return clienteService.listar(idDepartamento);
    }
}

