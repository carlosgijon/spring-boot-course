package com.ejemplo.controller;

import com.ejemplo.dto.AlbumDTO;
import com.ejemplo.model.Album;
import com.ejemplo.service.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Albums", description = "Gestión de álbumes")
@SecurityRequirement(name = "bearerAuth")
public class AlbumController {

    private final AlbumService albumService;

    // Anidado bajo artistas
    @GetMapping("/api/artists/{artistId}/albums")
    public List<AlbumDTO> getByArtist(@PathVariable Long artistId) {
        return albumService.findByArtist(artistId)
                .stream().map(albumService::toDTO).toList();
    }

    @GetMapping("/api/artists/{artistId}/albums/paged")
    public Page<Album> getByArtistPaged(
            @PathVariable Long artistId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "releaseYear") String sort) {
        return albumService.findByArtistPaged(artistId, page, size, sort);
    }

    @PostMapping("/api/artists/{artistId}/albums")
    public ResponseEntity<AlbumDTO> create(
            @PathVariable Long artistId,
            @RequestBody Album album) {
        Album saved = albumService.create(artistId, album);
        return ResponseEntity.status(201).body(albumService.toDTO(saved));
    }

    // También accesible directamente
    @GetMapping("/api/albums/{id}")
    public AlbumDTO getById(@PathVariable Long id) {
        return albumService.toDTO(albumService.findById(id));
    }

    @PutMapping("/api/albums/{id}")
    public AlbumDTO update(@PathVariable Long id, @RequestBody Album album) {
        return albumService.toDTO(albumService.update(id, album));
    }

    @DeleteMapping("/api/albums/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        albumService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
