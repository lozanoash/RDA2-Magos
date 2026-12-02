package com.jr.hechiceros.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Gremio {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;

    @OneToMany
    @JoinColumn(name="gremio_id")
    private List<Mago> magos;
}
