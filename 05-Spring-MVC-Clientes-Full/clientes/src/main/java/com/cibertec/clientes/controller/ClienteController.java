package com.cibertec.clientes.controller;

import com.cibertec.clientes.model.Cliente;
import com.cibertec.clientes.model.Departamento;
import com.cibertec.clientes.model.TipoDocumento;
import com.cibertec.clientes.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService){
        this.clienteService = clienteService;
    }

    // localhost:8080/clientes    localhost:8080/clientes?idDepartamento=15
    //localhost:8080/clientes/lista    localhost:8080/lista?idDepartamento=15
    //localhost:8080/clientes/listado    localhost:8080/listado?idDepartamento=15
    @GetMapping({"/listado","","/lista"})
    public String listar(@RequestParam(required = false) Integer idDepartamento, Model model){
        model.addAttribute("clientes", clienteService.listar(idDepartamento));
        model.addAttribute("departamentos", clienteService.listarDepartamentos());
        model.addAttribute("idDepartamento", idDepartamento);
        return "clientes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo (Model model){
        Cliente cliente = new Cliente();
        cliente.setTipoDocumento(new TipoDocumento());
        cliente.setDepartamento(new Departamento());
        model.addAttribute("cliente", cliente);
        model.addAttribute("titulo", "Nuevo Cliente");
        cargarCombos(model);
        return "clientes/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model){
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        model.addAttribute("titulo", "Editar Cliente");
        cargarCombos(model);
        return "clientes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("cliente") Cliente cliente, RedirectAttributes redirect){
        clienteService.guardar(cliente);
        redirect.addFlashAttribute("mensaje", "Cliente guardado correctamente");
        return "redirect:/clientes";
    }


    //Post  Base_url /clientes/eliminar/10
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect){
        clienteService.eliminar(id);
        redirect.addFlashAttribute("mensaje","Cliente se elimino correctamente");
        return "redirect:/clientes";
    }

    private void cargarCombos(Model model){
        model.addAttribute("tiposDocumento", clienteService.listarTiposDocumento());
        model.addAttribute("departamentos", clienteService.listarDepartamentos());
    }

}
