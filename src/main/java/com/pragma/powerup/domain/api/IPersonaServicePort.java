package com.pragma.powerup.domain.api;

import com.pragma.powerup.domain.model.PersonaModel;

public interface IPersonaServicePort {

    PersonaModel guardarPersona(PersonaModel personaModel);

    PersonaModel consultarPersona(String numeroIdentificacion);
}
