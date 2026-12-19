package com.pragma.powerup.infrastructure.input.rest;

import com.pragma.powerup.application.dto.request.PersonaRequestDto;
import com.pragma.powerup.application.dto.response.PersonaResponseDto;
import com.pragma.powerup.application.handler.IPersonaHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/personas")
@RequiredArgsConstructor
public class PersonaRestController {

    private final IPersonaHandler personaHandler;

    @Operation(summary = "Guardar una persona")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Persona creada",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PersonaResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content),
            @ApiResponse(responseCode = "409", description = "La persona ya existe", content = @Content)
    })
    @PostMapping
    public ResponseEntity<PersonaResponseDto> guardarPersona(@Valid @RequestBody PersonaRequestDto personaRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personaHandler.guardarPersona(personaRequestDto));
    }

    @Operation(summary = "Consultar una persona por numero de identificacion")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Persona encontrada",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PersonaResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Persona no encontrada", content = @Content)
    })
    @GetMapping("/{numeroIdentificacion}")
    public ResponseEntity<PersonaResponseDto> consultarPersona(@PathVariable String numeroIdentificacion) {
        return ResponseEntity.ok(personaHandler.consultarPersona(numeroIdentificacion));
    }
}
