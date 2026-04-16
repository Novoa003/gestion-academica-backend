package com.prueba.backend.controller;

import com.prueba.backend.model.Materia;
import com.prueba.backend.repository.MateriaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
@CrossOrigin("*")
public class MateriaController {

    private final MateriaRepository repo;

    public MateriaController(MateriaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Materia> listar() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Materia> crear(@RequestBody Materia materia) {
        return ResponseEntity.status(201).body(repo.save(materia));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Materia> obtener(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Materia> actualizar(@PathVariable Long id, @RequestBody Materia materia) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        materia.setId(id);
        return ResponseEntity.ok(repo.save(materia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}