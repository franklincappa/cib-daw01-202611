package pe.edu.demo.clientes.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.demo.clientes.dto.ClienteDetalleResponse;
import pe.edu.demo.clientes.dto.ClienteRequest;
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

    @Operation(summary = "Obtener un cliente con sus contactos")
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    @GetMapping("/{id}")
    public ClienteDetalleResponse obtener(@PathVariable Integer id) {
        return clienteService.obtener(id);
    }

    @Operation(summary = "Registrar un cliente")
    @ApiResponse(responseCode = "201", description = "Cliente creado")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @PostMapping
    public ResponseEntity<ClienteResponse> crear(@Valid @RequestBody ClienteRequest request) {
        ClienteResponse creado = clienteService.crear(request);
        return ResponseEntity
                .created(URI.create("/api/clientes/" + creado.idCliente()))   // 201 + cabecera Location
                .body(creado);
    }

    @Operation(summary = "Actualizar un cliente")
    @ApiResponse(responseCode = "200", description = "Cliente actualizado")
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    @PutMapping("/{id}")
    public ClienteResponse actualizar(@PathVariable Integer id, @Valid @RequestBody ClienteRequest request) {
        return clienteService.actualizar(id, request);
    }

    @Operation(summary = "Eliminar un cliente y sus contactos")
    @ApiResponse(responseCode = "204", description = "Cliente eliminado")
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();   // 204 sin cuerpo
    }
}
