package com.ejemplo.service;

import com.ejemplo.dto.CreateArtistRequest;
import com.ejemplo.model.Artist;
import com.ejemplo.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArtistService {

    private final ArtistRepository artistRepository;

    @Cacheable("artists")
    public List<Artist> findAll() {
        return artistRepository.findAll();
    }

    public Artist findById(Long id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado: " + id));
    }

    public Artist findByIdWithAlbums(Long id) {
        return artistRepository.findByIdWithAlbums(id)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado: " + id));
    }

    public List<Artist> findByCountry(String country) {
        return artistRepository.findByCountry(country);
    }

    public List<Artist> searchByName(String name) {
        return artistRepository.findByNameContainingIgnoreCase(name);
    }

    @Transactional
    @CacheEvict(value = "artists", allEntries = true)
    public Artist create(CreateArtistRequest request) {
        if (artistRepository.existsByName(request.getName())) {
            throw new RuntimeException("Ya existe un artista con el nombre: " + request.getName());
        }
        Artist artist = Artist.builder()
                .name(request.getName())
                .country(request.getCountry())
                .formedYear(request.getFormedYear())
                .build();
        return artistRepository.save(artist);
    }

    @Transactional
    @CacheEvict(value = "artists", allEntries = true)
    public Artist update(Long id, CreateArtistRequest request) {
        Artist existing = findById(id);
        existing.setName(request.getName());
        existing.setCountry(request.getCountry());
        existing.setFormedYear(request.getFormedYear());
        return artistRepository.save(existing);
    }

    @Transactional
    @CacheEvict(value = "artists", allEntries = true)
    public void delete(Long id) {
        Artist artist = findById(id);
        artistRepository.delete(artist);
    }
}
