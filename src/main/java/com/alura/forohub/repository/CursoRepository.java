package com.alura.forohub.repository;

import com.alura.forohub.model.Curso;
import org.springframework.data.repository.CrudRepository;

public interface CursoRepository extends CrudRepository<Curso, Long> {
}