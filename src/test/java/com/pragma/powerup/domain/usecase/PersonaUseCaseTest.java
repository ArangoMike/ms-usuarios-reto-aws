package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.domain.exception.PersonaNoEncontradaException;
import com.pragma.powerup.domain.exception.PersonaYaExisteException;
import com.pragma.powerup.domain.model.PersonaModel;
import com.pragma.powerup.domain.spi.IPersonaPersistencePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonaUseCaseTest {

    @Mock
    private IPersonaPersistencePort persistencePort;

    @InjectMocks
    private PersonaUseCase useCase;

    private final PersonaModel persona = new PersonaModel(null, "1234567890", "Ana Perez", "ana@correo.com");

    @Test
    void guardarPersonaNuevaLaPersiste() {
        PersonaModel guardada = new PersonaModel(1L, "1234567890", "Ana Perez", "ana@correo.com");
        when(persistencePort.existePorNumeroIdentificacion("1234567890")).thenReturn(false);
        when(persistencePort.guardarPersona(persona)).thenReturn(guardada);

        assertEquals(1L, useCase.guardarPersona(persona).getId());
    }

    @Test
    void guardarPersonaExistenteLanzaExcepcion() {
        when(persistencePort.existePorNumeroIdentificacion("1234567890")).thenReturn(true);

        assertThrows(PersonaYaExisteException.class, () -> useCase.guardarPersona(persona));
        verify(persistencePort, never()).guardarPersona(any());
    }

    @Test
    void consultarPersonaExistenteLaRetorna() {
        when(persistencePort.buscarPorNumeroIdentificacion("1234567890")).thenReturn(Optional.of(persona));

        assertEquals("Ana Perez", useCase.consultarPersona("1234567890").getNombre());
    }

    @Test
    void consultarPersonaInexistenteLanzaExcepcion() {
        when(persistencePort.buscarPorNumeroIdentificacion("999")).thenReturn(Optional.empty());

        assertThrows(PersonaNoEncontradaException.class, () -> useCase.consultarPersona("999"));
    }
}
