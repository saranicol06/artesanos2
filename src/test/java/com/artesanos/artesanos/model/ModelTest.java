package com.artesanos.artesanos.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.artesanos.artesanos.model.Artesano;
import com.artesanos.artesanos.model.Producto;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    @Test
    void testArtesanoModel() {
        Artesano a = new Artesano();
        a.setId(1L);
        a.setNombre("Ana");
        a.setUbicacion("Cali");
        a.setTipoArtesania("Tejidos");
        a.setDescripcion("Tejedora");

        assertEquals("Ana", a.getNombre());
        assertEquals("Cali", a.getUbicacion());
    }


    @Test
    void testProductoModel() {
        Producto p = new Producto();
        p.setNombre("Sombrero");
        p.setPrecio(120_000.0);
        assertEquals("Sombrero", p.getNombre());
        assertEquals(120_000.0, p.getPrecio());
    }
}
