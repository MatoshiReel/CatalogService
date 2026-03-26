package reel.ru.CatalogService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reel.ru.CatalogService.entity.ReviewSource;

import java.util.Optional;
import java.util.UUID;

public interface ReviewSourceRepository extends JpaRepository<ReviewSource, UUID> {
    Optional<ReviewSource> findByTitle(String title);
}
