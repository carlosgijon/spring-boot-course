package com.ejemplo.service;

import com.ejemplo.dto.SongDTO;
import com.ejemplo.model.Genre;
import com.ejemplo.model.Song;
import com.ejemplo.repository.AlbumRepository;
import com.ejemplo.repository.GenreRepository;
import com.ejemplo.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SongService {

    private final SongRepository songRepository;
    private final AlbumRepository albumRepository;
    private final GenreRepository genreRepository;

    public List<Song> findByAlbum(Long albumId) {
        return songRepository.findByAlbumId(albumId);
    }

    public List<Song> findByArtist(Long artistId) {
        return songRepository.findAllByArtistId(artistId);
    }

    public Song findById(Long id) {
        return songRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new RuntimeException("Canción no encontrada: " + id));
    }

    @Transactional
    public Song create(Long albumId, Song songData) {
        var album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Álbum no encontrado: " + albumId));
        songData.setAlbum(album);
        return songRepository.save(songData);
    }

    @Transactional
    public Song addGenre(Long songId, Long genreId) {
        Song song = findById(songId);
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException("Género no encontrado: " + genreId));
        song.addGenre(genre);
        return songRepository.save(song);
    }

    @Transactional
    public Song removeGenre(Long songId, Long genreId) {
        Song song = findById(songId);
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException("Género no encontrado: " + genreId));
        song.removeGenre(genre);
        return songRepository.save(song);
    }

    public SongDTO toDTO(Song song) {
        String duration = song.getDurationSeconds() != null
                ? String.format("%d:%02d", song.getDurationSeconds() / 60, song.getDurationSeconds() % 60)
                : null;

        return SongDTO.builder()
                .id(song.getId())
                .title(song.getTitle())
                .durationSeconds(song.getDurationSeconds())
                .durationFormatted(duration)
                .albumId(song.getAlbum() != null ? song.getAlbum().getId() : null)
                .albumTitle(song.getAlbum() != null ? song.getAlbum().getTitle() : null)
                .artistName(song.getAlbum() != null && song.getAlbum().getArtist() != null
                        ? song.getAlbum().getArtist().getName() : null)
                .genres(song.getGenres().stream().map(Genre::getName).collect(Collectors.toSet()))
                .build();
    }
}
