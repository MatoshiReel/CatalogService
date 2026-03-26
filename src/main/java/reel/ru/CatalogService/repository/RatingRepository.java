package reel.ru.CatalogService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reel.ru.CatalogService.entity.Rating;

import java.util.UUID;

public interface RatingRepository extends JpaRepository<Rating, UUID> {
}
