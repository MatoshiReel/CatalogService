package reel.ru.CatalogService.mapper.poiskkino;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.poiskkino.CountryPkDto;
import reel.ru.CatalogService.dto.poiskkino.GenrePkDto;
import reel.ru.CatalogService.dto.poiskkino.MoviePkDto;
import reel.ru.CatalogService.entity.*;
import reel.ru.CatalogService.mapper.SingleDtoMapper;

/**
 * @see MoviePkDto
 */
@Component
public class MoviePkDtoMapper implements SingleDtoMapper<MoviePkDto, Movie> {
    private final RatingPkDtoMapper ratingPkDtoMapper;

    public MoviePkDtoMapper(RatingPkDtoMapper ratingPkDtoMapper) {
        this.ratingPkDtoMapper = ratingPkDtoMapper;
    }

    @Override
    public Movie fromDto(MoviePkDto dto) {
        Movie entity = new Movie();
        entity.setName(dto.name);
        entity.setAlternativeName(dto.alternativeName);
        entity.setYear(dto.year);
        entity.setDescription(dto.description);
        if(dto.poster != null)
            entity.setPoster(dto.poster.url);
        if(dto.backdrop != null)
            entity.setBackdrop(dto.backdrop.url);
        entity.setLength(dto.isSeries ? dto.seriesLength : dto.movieLength);
        entity.setSeries(dto.isSeries);
        if(dto.type != null && !dto.type.isEmpty())
            entity.setType(new MovieType(dto.type));
        if(dto.ageRating != null)
            entity.setAgeRating(new AgeRating(dto.ageRating));
        if(dto.rating != null) {
            entity.getRatings().addAll(ratingPkDtoMapper.fromDto(dto));
        }
        if(dto.genres != null)
            for(GenrePkDto genre : dto.genres)
                entity.getGenres().add(new Genre(genre.name));
        if(dto.countries != null)
            for(CountryPkDto country : dto.countries)
                entity.getCountries().add(new Country(country.name));
        return entity;
    }
}