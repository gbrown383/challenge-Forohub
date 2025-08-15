package com.alura.forohub.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class TopicoDTO {
    private String titulo;
    private String mensaje;
    private String usernameAutor;
    private Long cursoId;
}
