package com.artesanos.artesanos.controller;

import com.artesanos.artesanos.model.Artesano;
import com.artesanos.artesanos.service.ArtesanoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artesanos")
public class ArtesanoController {

    private final ArtesanoService service;

    public ArtesanoController(ArtesanoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Artesano> getAll() {
        return service.getAllArtesanos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artesano> getById(@PathVariable Long id) {
        try {
            Artesano artesano = service.getArtesanoById(id);
            return ResponseEntity.ok(artesano);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Artesano> create(@RequestBody Artesano artesano) {
        Artesano created = service.createArtesano(artesano);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artesano> update(
            @PathVariable Long id,
            @RequestBody Artesano artesano) {

        try {
            artesano.setId(id);
            Artesano updated = service.updateArtesano(artesano);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            service.deleteArtesano(id);
            return ResponseEntity.ok("Artesano eliminado correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Artesano no encontrado");
        }
    }
}
