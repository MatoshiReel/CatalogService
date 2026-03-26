package reel.ru.CatalogService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reel.ru.CatalogService.entity.AgeRating;

import java.util.Optional;
import java.util.UUID;

public interface AgeRatingRepository extends JpaRepository<AgeRating, UUID> {
    Optional<AgeRating> findByAge(short age);
}
