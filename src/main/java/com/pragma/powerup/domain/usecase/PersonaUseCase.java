package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.domain.api.IPersonaServicePort;
import com.pragma.powerup.domain.exception.PersonaNoEncontradaException;
import com.pragma.powerup.domain.exception.PersonaYaExisteException;
import com.pragma.powerup.domain.model.PersonaModel;
import com.pragma.powerup.domain.spi.IPersonaPersistencePort;

public class PersonaUseCase implements IPersonaServicePort {

    private final IPersonaPersistencePort personaPersistencePort;

    public PersonaUseCase(IPersonaPersistencePort personaPersistencePort) {
        this.personaPersistencePort = personaPersistencePort;
    }

    @Override
    public PersonaModel guardarPersona(PersonaModel personaModel) {
        if (personaPersistencePort.existePorNumeroIdentificacion(personaModel.getNumeroIdentificacion())) {
            throw new PersonaYaExisteException(personaModel.getNumeroIdentificacion());
        }
        return personaPersistencePort.guardarPersona(personaModel);
    }

    @Override
    public PersonaModel consultarPersona(String numeroIdentificacion) {
        return personaPersistencePort.buscarPorNumeroIdentificacion(numeroIdentificacion)
                .orElseThrow(() -> new PersonaNoEncontradaException(numeroIdentificacion));
    }
}
