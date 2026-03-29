package com.ejemplo.service;

import com.ejemplo.dto.AlbumDTO;
import com.ejemplo.model.Album;
import com.ejemplo.model.Artist;
import com.ejemplo.repository.AlbumRepository;
import com.ejemplo.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;

    public List<Album> findByArtist(Long artistId) {
        return albumRepository.findByArtistId(artistId);
    }

    public Page<Album> findByArtistPaged(Long artistId, int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return albumRepository.findByArtistId(artistId, pageable);
    }

    public Album findById(Long id) {
        return albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Álbum no encontrado: " + id));
    }

    @Transactional
    public Album create(Long artistId, Album albumData) {
        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado: " + artistId));
        albumData.setArtist(artist);
        return albumRepository.save(albumData);
    }

    @Transactional
    public Album update(Long id, Album data) {
        Album existing = findById(id);
        existing.setTitle(data.getTitle());
        existing.setReleaseYear(data.getReleaseYear());
        return albumRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        albumRepository.deleteById(id);
    }

    // Conversión entidad -> DTO
    public AlbumDTO toDTO(Album album) {
        return AlbumDTO.builder()
                .id(album.getId())
                .title(album.getTitle())
                .releaseYear(album.getReleaseYear())
                .artistId(album.getArtist().getId())
                .artistName(album.getArtist().getName())
                .build();
    }
}
