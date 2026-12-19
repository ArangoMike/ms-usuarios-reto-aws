package com.pragma.powerup.application.handler.impl;

import com.pragma.powerup.application.dto.request.PersonaRequestDto;
import com.pragma.powerup.application.dto.response.PersonaResponseDto;
import com.pragma.powerup.application.handler.IPersonaHandler;
import com.pragma.powerup.application.mapper.IPersonaRequestMapper;
import com.pragma.powerup.application.mapper.IPersonaResponseMapper;
import com.pragma.powerup.domain.api.IPersonaServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PersonaHandler implements IPersonaHandler {

    private final IPersonaServicePort personaServicePort;
    private final IPersonaRequestMapper personaRequestMapper;
    private final IPersonaResponseMapper personaResponseMapper;

    @Override
    @Transactional
    public PersonaResponseDto guardarPersona(PersonaRequestDto personaRequestDto) {
        return personaResponseMapper.toResponse(
                personaServicePort.guardarPersona(personaRequestMapper.toPersona(personaRequestDto)));
    }

    @Override
    @Transactional(readOnly = true)
    public PersonaResponseDto consultarPersona(String numeroIdentificacion) {
        return personaResponseMapper.toResponse(personaServicePort.consultarPersona(numeroIdentificacion));
    }
}
