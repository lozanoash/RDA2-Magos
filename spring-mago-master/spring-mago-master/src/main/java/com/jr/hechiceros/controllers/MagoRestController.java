package com.jr.hechiceros.controllers;

import com.jr.hechiceros.models.Mago;
import com.jr.hechiceros.services.MagoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mago")
public class MagoRestController {

    private MagoService magoService;

    public MagoRestController(MagoService magoService){
        this.magoService= magoService;
    }

    @GetMapping
    public List<Mago> verTodos(){
        return magoService.traerTodos();
    }

    @PostMapping
    public ResponseEntity<Mago> guardar(@RequestBody Mago mago){
        Mago nuevoMago = magoService.guardar(mago);
        return new ResponseEntity<>(nuevoMago, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Mago> eliminar (@PathVariable int id){
        if (magoService.eliminar(id)){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.notFound().build();
        }

    }
}
