package com.jr.hechiceros.controllers;

import com.jr.hechiceros.models.Mago;
import com.jr.hechiceros.services.MagoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/magos")
public class MagoController {
    private MagoService magoService;
    //funcion: constructor
    public MagoController(MagoService magoService){
        this.magoService = magoService;
    }
    //leer todos los registros
    @GetMapping
    public String listar(Model model){
        model.addAttribute("magos", magoService.traerTodos());
        return "magos/lista";

    }

    //guardar registro... GET trae la ruta
    @GetMapping("/guardar")
    public String guardar(Model model){
        model.addAttribute("mago",new Mago());
        return "magos/formulario";  // ruta del formulario
    }
    //Post envia la informacion
    @PostMapping("/guardar")
    public String guardar(Mago mago){
        magoService.guardar(mago);
        return "magos/formulario";
    }

    //ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        magoService.eliminar(id);
        return "redirect:/magos";

    }
}
