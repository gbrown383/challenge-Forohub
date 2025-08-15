package com.alura.forohub.service;

import com.alura.forohub.model.Respuesta;
import com.alura.forohub.repository.RespuestaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RespuestaService {

    private final RespuestaRepository respuestaRepository;

    public RespuestaService(RespuestaRepository respuestaRepository) {
        this.respuestaRepository = respuestaRepository;
    }

    public Respuesta crear(Respuesta respuesta) {
        return respuestaRepository.save(respuesta);
    }

    public List<Respuesta> listarPorTopicoId(Long topicoId) {
        return respuestaRepository.findByTopicoId(topicoId);
    }

    public void eliminar(Long id) {
        Respuesta respuesta = respuestaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Respuesta no encontrada"));
        respuestaRepository.delete(respuesta);
    }

}
