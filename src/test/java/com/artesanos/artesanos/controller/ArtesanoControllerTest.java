package com.artesanos.artesanos.controller;

import com.artesanos.artesanos.model.Artesano;
import com.artesanos.artesanos.service.ArtesanoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.NoSuchElementException;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ArtesanoController.class)
@AutoConfigureMockMvc(addFilters = false)
class ArtesanoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ArtesanoService service;

    @Test
    void getAll_returns200() throws Exception {
        Artesano a = new Artesano();
        a.setId(1L);
        a.setNombre("Juan");

        when(service.getAllArtesanos()).thenReturn(List.of(a));

        mockMvc.perform(get("/api/artesanos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nombre").value("Juan"));
    }

    @Test
    void getById_returns404_whenNotFound() throws Exception {
        // ✔ El controller espera una excepción, NO null
        when(service.getArtesanoById(99L))
                .thenThrow(new RuntimeException("Artesano no encontrado"));

        mockMvc.perform(get("/api/artesanos/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void delete_returns404_whenNotFound() throws Exception {
        doThrow(new RuntimeException("Artesano no encontrado"))
                .when(service).deleteArtesano(99L);

        mockMvc.perform(delete("/api/artesanos/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Artesano no encontrado"));
    }

    @Test
    void delete_returns200_whenDeleted() throws Exception {
        doNothing().when(service).deleteArtesano(1L);

        mockMvc.perform(delete("/api/artesanos/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Artesano eliminado correctamente"));
    }
}
