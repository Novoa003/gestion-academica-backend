package com.prueba.backend.controller;

import com.prueba.backend.model.Nota;
import com.prueba.backend.repository.NotaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
@CrossOrigin("*")
public class NotaController {

    private final NotaRepository repo;

    public NotaController(NotaRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Nota> crear(@RequestBody Nota nota) {
        return ResponseEntity.status(201).body(repo.save(nota));
    }

    @GetMapping
    public List<Nota> listar() {
        return repo.findAll();
    }

    // Listar notas de un alumno (incluye materia por la relación JPA)
    @GetMapping("/alumno/{id}")
    public ResponseEntity<List<Nota>> porAlumno(@PathVariable Long id) {
        List<Nota> notas = repo.findByAlumnoId(id);
        if (notas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(notas);
    }

    // Listar notas de un alumno en una materia específica
    @GetMapping("/alumno/{alumnoId}/materia/{materiaId}")
    public ResponseEntity<List<Nota>> porAlumnoYMateria(
            @PathVariable Long alumnoId,
            @PathVariable Long materiaId) {
        List<Nota> notas = repo.findByAlumnoIdAndMateriaId(alumnoId, materiaId);
        if (notas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(notas);
    }
}