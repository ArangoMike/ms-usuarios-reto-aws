package com.pragma.powerup.infrastructure.out.jpa.adapter;

import com.pragma.powerup.domain.model.PersonaModel;
import com.pragma.powerup.domain.spi.IPersonaPersistencePort;
import com.pragma.powerup.infrastructure.out.jpa.mapper.IPersonaEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.IPersonaRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class PersonaJpaAdapter implements IPersonaPersistencePort {

    private final IPersonaRepository personaRepository;
    private final IPersonaEntityMapper personaEntityMapper;

    @Override
    public PersonaModel guardarPersona(PersonaModel personaModel) {
        return personaEntityMapper.toPersonaModel(
                personaRepository.save(personaEntityMapper.toEntity(personaModel)));
    }

    @Override
    public Optional<PersonaModel> buscarPorNumeroIdentificacion(String numeroIdentificacion) {
        return personaRepository.findByNumeroIdentificacion(numeroIdentificacion)
                .map(personaEntityMapper::toPersonaModel);
    }

    @Override
    public boolean existePorNumeroIdentificacion(String numeroIdentificacion) {
        return personaRepository.existsByNumeroIdentificacion(numeroIdentificacion);
    }
}
