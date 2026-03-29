package com.ejemplo.controller;

import com.ejemplo.dto.SongDTO;
import com.ejemplo.model.Song;
import com.ejemplo.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
@RequiredArgsConstructor
@Tag(name = "Songs", description = "Gestión de canciones y géneros")
@SecurityRequirement(name = "bearerAuth")
public class SongController {

    private final SongService songService;

    @GetMapping("/{id}")
    public SongDTO getById(@PathVariable Long id) {
        return songService.toDTO(songService.findById(id));
    }

    @GetMapping("/by-artist/{artistId}")
    public List<SongDTO> getByArtist(@PathVariable Long artistId) {
        return songService.findByArtist(artistId)
                .stream().map(songService::toDTO).toList();
    }

    @PostMapping("/albums/{albumId}")
    public ResponseEntity<SongDTO> create(
            @PathVariable Long albumId,
            @RequestBody Song song) {
        Song saved = songService.create(albumId, song);
        return ResponseEntity.status(201).body(songService.toDTO(saved));
    }

    @PostMapping("/{songId}/genres/{genreId}")
    public SongDTO addGenre(@PathVariable Long songId, @PathVariable Long genreId) {
        return songService.toDTO(songService.addGenre(songId, genreId));
    }

    @DeleteMapping("/{songId}/genres/{genreId}")
    public SongDTO removeGenre(@PathVariable Long songId, @PathVariable Long genreId) {
        return songService.toDTO(songService.removeGenre(songId, genreId));
    }
}
