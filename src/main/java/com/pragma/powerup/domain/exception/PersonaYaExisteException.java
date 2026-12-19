package com.pragma.powerup.domain.exception;

public class PersonaYaExisteException extends DomainException {
    public PersonaYaExisteException(String numeroIdentificacion) {
        super("Ya existe una persona con el numero de identificacion " + numeroIdentificacion);
    }
}
