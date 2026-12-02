package com.jr.hechiceros.controllers;

import com.jr.hechiceros.models.Gremio;
import com.jr.hechiceros.services.GremioService;
import com.jr.hechiceros.services.MagoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/gremios")
public class GremioController {
    private GremioService gremioService;
    //funcion: constructor
    public GremioController(GremioService gremioService){
        this.gremioService = gremioService;
    }
    //LEER
    @GetMapping
    public String ver(Model model){
        model.addAttribute("gremios", gremioService.traerTodos());
        return "gremio/lista";

    }
}
