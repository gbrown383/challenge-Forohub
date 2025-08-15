package com.alura.forohub.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaDTO {
    private String mensaje;
    private String usernameAutor;
    private Long topicoId;
}
