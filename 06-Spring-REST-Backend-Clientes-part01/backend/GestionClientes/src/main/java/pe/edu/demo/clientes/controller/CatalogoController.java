package pe.edu.demo.clientes.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.demo.clientes.model.Departamento;
import pe.edu.demo.clientes.model.TipoDocumento;
import pe.edu.demo.clientes.service.CatalogoService;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Catálogos", description = "Departamentos y tipos de documento para los combos")
public class CatalogoController {

    private final CatalogoService catalogoService;

    public CatalogoController(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    @Operation(summary = "Listar los departamentos del Perú")
    @GetMapping("/departamentos")
    public List<Departamento> departamentos() {
        return catalogoService.listarDepartamentos();
    }

    @Operation(summary = "Listar los tipos de documento")
    @GetMapping("/tipos-documento")
    public List<TipoDocumento> tiposDocumento() {
        return catalogoService.listarTiposDocumento();
    }
}
