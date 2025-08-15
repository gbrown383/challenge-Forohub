package com.alura.forohub.controller;

import com.alura.forohub.dto.TopicoDTO;
import com.alura.forohub.model.Topico;
import com.alura.forohub.model.Usuario;
import com.alura.forohub.model.Curso;
import com.alura.forohub.service.TopicoService;
import com.alura.forohub.service.UsuarioService;
import com.alura.forohub.service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService topicoService;
    private final UsuarioService usuarioService;
    private final CursoService cursoService;

    public TopicoController(TopicoService topicoService, UsuarioService usuarioService, CursoService cursoService) {
        this.topicoService = topicoService;
        this.usuarioService = usuarioService;
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<Topico> listar() {
        return topicoService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<Topico> crear(@RequestBody TopicoDTO dto) {
        Usuario autor = usuarioService.buscarPorUsername(dto.getUsernameAutor())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Curso curso = cursoService.buscarPorId(dto.getCursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Topico topico = new Topico();
        topico.setTitulo(dto.getTitulo());
        topico.setMensaje(dto.getMensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        return ResponseEntity.ok(topicoService.crear(topico));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topico> actualizar(@PathVariable Long id, @RequestBody TopicoDTO dto) {
        Topico topicoExistente = topicoService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        topicoExistente.setTitulo(dto.getTitulo());
        topicoExistente.setMensaje(dto.getMensaje());

        return ResponseEntity.ok(topicoService.crear(topicoExistente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        topicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}