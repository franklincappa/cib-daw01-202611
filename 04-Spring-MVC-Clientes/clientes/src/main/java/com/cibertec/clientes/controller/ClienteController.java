package com.cibertec.clientes.controller;

import com.cibertec.clientes.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService){
        this.clienteService = clienteService;
    }

    // localhost:8080/clientes    localhost:8080/clientes?idDepartamento=15
    @GetMapping("/listado")
    public String listar(@RequestParam(required = false) Integer idDepartamento, Model model){
        model.addAttribute("clientes", clienteService.listar(idDepartamento));
        model.addAttribute("departamentos", clienteService.listarDepartamentos());
        model.addAttribute("idDepartamento", idDepartamento);
        return "clientes/lista";
    }


}
