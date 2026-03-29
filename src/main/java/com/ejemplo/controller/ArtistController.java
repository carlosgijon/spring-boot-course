package com.ejemplo.controller;

import com.ejemplo.dto.CreateArtistRequest;
import com.ejemplo.model.Artist;
import com.ejemplo.service.ArtistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
@RequiredArgsConstructor
@Tag(name = "Artists", description = "CRUD de artistas musicales")
@SecurityRequirement(name = "bearerAuth")
public class ArtistController {

    private final ArtistService artistService;

    @GetMapping
    @Operation(summary = "Listar todos los artistas")
    public List<Artist> getAll() {
        return artistService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener artista por ID")
    public Artist getById(@PathVariable Long id) {
        return artistService.findById(id);
    }

    @GetMapping("/{id}/with-albums")
    @Operation(summary = "Obtener artista con sus álbumes")
    public Artist getByIdWithAlbums(@PathVariable Long id) {
        return artistService.findByIdWithAlbums(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Buscar artistas por nombre (parcial, sin distinción de mayúsculas)")
    public List<Artist> search(@RequestParam String name) {
        return artistService.searchByName(name);
    }

    @GetMapping("/by-country")
    @Operation(summary = "Filtrar artistas por país")
    public List<Artist> byCountry(@RequestParam String country) {
        return artistService.findByCountry(country);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Crear artista (solo ADMIN)")
    public ResponseEntity<Artist> create(@Valid @RequestBody CreateArtistRequest request) {
        return ResponseEntity.status(201).body(artistService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualizar artista (solo ADMIN)")
    public Artist update(@PathVariable Long id, @Valid @RequestBody CreateArtistRequest request) {
        return artistService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar artista (solo ADMIN)")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        artistService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
