package com.ejemplo.repository;

import com.ejemplo.model.Album;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {

    List<Album> findByArtistId(Long artistId);
    Page<Album> findByArtistId(Long artistId, Pageable pageable);
    List<Album> findByReleaseYearBetween(Integer from, Integer to);

    @Query("SELECT a FROM Album a JOIN FETCH a.artist WHERE a.id = :id")
    java.util.Optional<Album> findByIdWithArtist(@Param("id") Long id);
}
