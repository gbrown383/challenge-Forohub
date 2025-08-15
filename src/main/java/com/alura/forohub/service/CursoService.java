package com.alura.forohub.service;

import com.alura.forohub.model.Curso;
import com.alura.forohub.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public Optional<Curso> buscarPorId(Long id) {
        return cursoRepository.findById(id);
    }

    public Iterable<Curso> listarTodos() {
        return cursoRepository.findAll();
    }
}