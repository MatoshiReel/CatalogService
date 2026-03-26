package reel.ru.CatalogService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reel.ru.CatalogService.entity.Movie;

import java.util.Optional;
import java.util.UUID;

public interface MovieRepository extends JpaRepository<Movie, UUID> {
    Optional<Movie> findByNameAndAlternativeNameAndYearAndPoster(String name, String alternativeName, short year, String poster);
}
