package com.prueba.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String codigo;
    private Integer creditos;
}