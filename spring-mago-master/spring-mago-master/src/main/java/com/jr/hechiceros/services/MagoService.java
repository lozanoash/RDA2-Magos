package com.jr.hechiceros.services;

import com.jr.hechiceros.models.Mago;
import com.jr.hechiceros.repository.MagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MagoService {
    private MagoRepository magoRepository;

    public MagoService(MagoRepository magoRepository){
        this.magoRepository = magoRepository;
    }

    //TRAER TODOS
    public List<Mago> traerTodos(){
        return magoRepository.findAll();
    }

    //GUARDAR
    public Mago  guardar (Mago mago){
        return magoRepository.save(mago);
    }

    //ELIMINAR
    public boolean eliminar (int id){
        if ( magoRepository.existsById(id)){
            magoRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }

}
