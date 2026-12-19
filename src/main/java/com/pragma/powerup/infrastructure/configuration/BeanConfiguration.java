package com.pragma.powerup.infrastructure.configuration;

import com.pragma.powerup.domain.api.IPersonaServicePort;
import com.pragma.powerup.domain.spi.IPersonaPersistencePort;
import com.pragma.powerup.domain.usecase.PersonaUseCase;
import com.pragma.powerup.infrastructure.out.jpa.adapter.PersonaJpaAdapter;
import com.pragma.powerup.infrastructure.out.jpa.mapper.IPersonaEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.IPersonaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public IPersonaPersistencePort personaPersistencePort(IPersonaRepository personaRepository,
                                                          IPersonaEntityMapper personaEntityMapper) {
        return new PersonaJpaAdapter(personaRepository, personaEntityMapper);
    }

    @Bean
    public IPersonaServicePort personaServicePort(IPersonaPersistencePort personaPersistencePort) {
        return new PersonaUseCase(personaPersistencePort);
    }
}
