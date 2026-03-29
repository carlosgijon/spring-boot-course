package com.ejemplo;

import com.ejemplo.model.Artist;
import com.ejemplo.service.ArtistService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
// @SpringBootTest carga el contexto completo; @AutoConfigureMockMvc te da MockMvc para simular HTTP
class ArtistControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockBean  // reemplaza el bean real con un mock de Mockito
    private ArtistService artistService;

    @Test
    @WithMockUser  // simula un usuario autenticado
    void shouldReturnAllArtists() throws Exception {
        when(artistService.findAll()).thenReturn(List.of(
                Artist.builder().id(1L).name("Metallica").country("USA").build(),
                Artist.builder().id(2L).name("Iron Maiden").country("UK").build()
        ));

        mockMvc.perform(get("/api/artists"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Metallica"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminShouldCreateArtist() throws Exception {
        var request = new com.ejemplo.dto.CreateArtistRequest();
        request.setName("Pantera");
        request.setCountry("USA");
        request.setFormedYear(1981);

        when(artistService.create(org.mockito.ArgumentMatchers.any()))
                .thenReturn(Artist.builder().id(3L).name("Pantera").build());

        mockMvc.perform(post("/api/artists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Pantera"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void userShouldNotCreateArtist() throws Exception {
        var request = new com.ejemplo.dto.CreateArtistRequest();
        request.setName("Test");

        mockMvc.perform(post("/api/artists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }

    @Test
    void unauthenticatedShouldGetUnauthorized() throws Exception {
        mockMvc.perform(get("/api/artists"))
                .andExpect(status().isUnauthorized());
    }
}
