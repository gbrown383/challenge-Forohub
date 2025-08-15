package com.alura.forohub.controller;

import com.alura.forohub.dto.RespuestaDTO;
import com.alura.forohub.model.Respuesta;
import com.alura.forohub.model.Topico;
import com.alura.forohub.model.Usuario;
import com.alura.forohub.service.RespuestaService;
import com.alura.forohub.service.TopicoService;
import com.alura.forohub.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    private final RespuestaService respuestaService;
    private final UsuarioService usuarioService;
    private final TopicoService topicoService;

    public RespuestaController(RespuestaService respuestaService,
                               UsuarioService usuarioService,
                               TopicoService topicoService) {
        this.respuestaService = respuestaService;
        this.usuarioService = usuarioService;
        this.topicoService = topicoService;
    }

    @GetMapping("/topico/{id}")
    public List<Respuesta> listarPorTopico(@PathVariable Long id) {
        return respuestaService.listarPorTopicoId(id);
    }

    @PostMapping
    public ResponseEntity<Respuesta> crear(@RequestBody RespuestaDTO dto) {
        Usuario autor = usuarioService.buscarPorUsername(dto.getUsernameAutor())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Topico topico = topicoService.buscarPorId(dto.getTopicoId())
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        Respuesta respuesta = new Respuesta();
        respuesta.setMensaje(dto.getMensaje());
        respuesta.setAutor(autor);
        respuesta.setTopico(topico);

        return ResponseEntity.ok(respuestaService.crear(respuesta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        respuestaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
