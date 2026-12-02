package com.jr.hechiceros.services;

import com.jr.hechiceros.models.Gremio;
import com.jr.hechiceros.models.Mago;
import com.jr.hechiceros.repository.GremioRepository;
import com.jr.hechiceros.repository.MagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GremioService {
    private GremioRepository gremioRepository;

    public GremioService(GremioRepository gremioRepository){
        this.gremioRepository = gremioRepository;
    }

    //TRAER TODOS
    public List<Gremio> traerTodos(){
        return gremioRepository.findAll();
    }

    //GUARDAR
    public Gremio  guardar (Gremio gremio){
        return gremioRepository.save(gremio);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( gremioRepository.existsById(id)){
            gremioRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}
