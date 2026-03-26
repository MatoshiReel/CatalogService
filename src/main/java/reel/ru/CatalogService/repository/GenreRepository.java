package reel.ru.CatalogService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reel.ru.CatalogService.entity.Genre;

import java.util.Optional;
import java.util.UUID;

public interface GenreRepository extends JpaRepository<Genre, UUID> {
    Optional<Genre> findByName(String name);
}
