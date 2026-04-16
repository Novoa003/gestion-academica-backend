package com.prueba.backend.repository;

import com.prueba.backend.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    List<Nota> findByAlumnoId(Long alumnoId);
    List<Nota> findByAlumnoIdAndMateriaId(Long alumnoId, Long materiaId);
}