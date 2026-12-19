package com.pragma.powerup.domain.exception;

public class PersonaNoEncontradaException extends DomainException {
    public PersonaNoEncontradaException(String numeroIdentificacion) {
        super("No existe una persona con el numero de identificacion " + numeroIdentificacion);
    }
}
