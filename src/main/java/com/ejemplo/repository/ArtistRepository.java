package com.ejemplo.repository;

import com.ejemplo.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArtistRepository extends JpaRepository<Artist, Long> {

    // Queries derivadas del nombre del método
    List<Artist> findByCountry(String country);
    List<Artist> findByNameContainingIgnoreCase(String name);
    boolean existsByName(String name);
    List<Artist> findByFormedYearBetween(Integer from, Integer to);

    // JPQL con JOIN FETCH para evitar N+1
    @Query("SELECT a FROM Artist a LEFT JOIN FETCH a.albums WHERE a.id = :id")
    Optional<Artist> findByIdWithAlbums(@Param("id") Long id);

    // Query nativa
    @Query(value = "SELECT * FROM artists ORDER BY formed_year ASC", nativeQuery = true)
    List<Artist> findAllOrderedByFormedYear();
}
