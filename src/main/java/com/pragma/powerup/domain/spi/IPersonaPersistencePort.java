package com.pragma.powerup.domain.spi;

import com.pragma.powerup.domain.model.PersonaModel;

import java.util.Optional;

public interface IPersonaPersistencePort {

    PersonaModel guardarPersona(PersonaModel personaModel);

    Optional<PersonaModel> buscarPorNumeroIdentificacion(String numeroIdentificacion);

    boolean existePorNumeroIdentificacion(String numeroIdentificacion);
}
