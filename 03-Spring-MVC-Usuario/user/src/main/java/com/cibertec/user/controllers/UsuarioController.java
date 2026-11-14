package com.cibertec.user.controllers;

import com.cibertec.user.entities.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @GetMapping({"/vista","/otros"})
    public String vistaUsuario(Model model){
        model.addAttribute("titulo", "Web Spring MVC");
        model.addAttribute("mensaje", "Bienvenido a la aplicación Usuarios");
        model.addAttribute("usuario", new Usuario(1, "Franklin","Cappa", "franklincappa@gmail.com"));
        return "vista";
    }
}
