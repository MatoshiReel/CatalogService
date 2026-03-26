package reel.ru.CatalogService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reel.ru.CatalogService.entity.Country;

import java.util.Optional;
import java.util.UUID;

public interface CountryRepository extends JpaRepository<Country, UUID> {
    Optional<Country> findByName(String name);
}
