package com.ejemplo.repository;

import com.ejemplo.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {

    List<Song> findByAlbumId(Long albumId);

    @Query("SELECT s FROM Song s WHERE s.album.artist.id = :artistId")
    List<Song> findAllByArtistId(@Param("artistId") Long artistId);

    @Query(value = "SELECT * FROM songs WHERE duration_seconds > :seconds", nativeQuery = true)
    List<Song> findLongSongs(@Param("seconds") Integer seconds);

    @Query("SELECT s FROM Song s JOIN FETCH s.album a JOIN FETCH a.artist JOIN FETCH s.genres WHERE s.id = :id")
    Optional<Song> findByIdWithDetails(@Param("id") Long id);
}
