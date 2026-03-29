package com.ejemplo;

import com.ejemplo.model.Artist;
import com.ejemplo.repository.ArtistRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
// @DataJpaTest solo carga la capa JPA (repositorios + entidades), mucho más rápido que @SpringBootTest
class ArtistRepositoryTest {

    @Autowired
    private ArtistRepository artistRepository;

    @Test
    void shouldSaveAndFindArtist() {
        Artist artist = Artist.builder()
                .name("Pantera")
                .country("USA")
                .formedYear(1981)
                .build();

        Artist saved = artistRepository.save(artist);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Pantera");
    }

    @Test
    void shouldFindByCountry() {
        artistRepository.save(Artist.builder().name("Kreator").country("Germany").build());
        artistRepository.save(Artist.builder().name("Accept").country("Germany").build());
        artistRepository.save(Artist.builder().name("Metallica").country("USA").build());

        List<Artist> german = artistRepository.findByCountry("Germany");

        assertThat(german).hasSize(2);
        assertThat(german).extracting(Artist::getName).containsExactlyInAnyOrder("Kreator", "Accept");
    }

    @Test
    void shouldFindByNameContaining() {
        artistRepository.save(Artist.builder().name("Iron Maiden").build());
        artistRepository.save(Artist.builder().name("Iron Butterfly").build());
        artistRepository.save(Artist.builder().name("Metallica").build());

        List<Artist> results = artistRepository.findByNameContainingIgnoreCase("iron");

        assertThat(results).hasSize(2);
    }

    @Test
    void shouldCheckExistsByName() {
        artistRepository.save(Artist.builder().name("Slayer").build());

        assertThat(artistRepository.existsByName("Slayer")).isTrue();
        assertThat(artistRepository.existsByName("Anthrax")).isFalse();
    }
}
