package reel.ru.CatalogService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reel.ru.CatalogService.entity.MovieType;

import java.util.Optional;
import java.util.UUID;

public interface MovieTypeRepository extends JpaRepository<MovieType, UUID> {
    Optional<MovieType> findByName(String name);
}
