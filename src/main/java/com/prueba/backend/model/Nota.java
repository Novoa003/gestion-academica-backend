package com.prueba.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double valor;
    private LocalDate fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "alumno_id")
    @JsonIgnoreProperties({"notas"})
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "materia_id")
    @JsonIgnoreProperties({"notas"})
    private Materia materia;
}