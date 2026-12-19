package com.pragma.powerup.application.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonaResponseDto {
    private Long id;
    private String numeroIdentificacion;
    private String nombre;
    private String email;
}
