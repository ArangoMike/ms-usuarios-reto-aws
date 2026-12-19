package com.pragma.powerup.infrastructure.input.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PersonaRestControllerIT {

    private static final String URL = "/api/v1/personas";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void guardarYConsultarPersona() throws Exception {
        String body = """
                {"numeroIdentificacion":"1017000111","nombre":"Ana Perez","email":"ana@correo.com"}
                """;

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber());

        mockMvc.perform(get(URL + "/1017000111"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Ana Perez"))
                .andExpect(jsonPath("$.email").value("ana@correo.com"));

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isConflict());
    }

    @Test
    void consultarPersonaInexistenteRetorna404() throws Exception {
        mockMvc.perform(get(URL + "/55555555"))
                .andExpect(status().isNotFound());
    }

    @Test
    void guardarPersonaInvalidaRetorna400() throws Exception {
        String body = """
                {"numeroIdentificacion":"abc","nombre":"","email":"no-es-email"}
                """;

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.nombre").exists())
                .andExpect(jsonPath("$.numeroIdentificacion").exists());
    }
}
