package reel.ru.CatalogService.mapper.origin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.CountryDto;
import reel.ru.CatalogService.dto.origin.GenreDto;
import reel.ru.CatalogService.dto.origin.MovieDto;
import reel.ru.CatalogService.dto.origin.RatingDto;
import reel.ru.CatalogService.entity.Country;
import reel.ru.CatalogService.entity.Genre;
import reel.ru.CatalogService.entity.Movie;
import reel.ru.CatalogService.entity.Rating;
import reel.ru.CatalogService.mapper.DtoMapper;

import java.util.UUID;

@Component
public class MovieDtoMapper implements DtoMapper<MovieDto, Movie> {
    private final MovieTypeDtoMapper movieTypeDtoMapper;
    private final AgeRatingDtoMapper ageRatingDtoMapper;
    private final RatingDtoMapper ratingDtoMapper;
    private final GenreDtoMapper genreDtoMapper;
    private final CountryDtoMapper countryDtoMapper;

    @Autowired
    public MovieDtoMapper(MovieTypeDtoMapper movieTypeDtoMapper, AgeRatingDtoMapper ageRatingDtoMapper, RatingDtoMapper ratingDtoMapper, GenreDtoMapper genreDtoMapper, CountryDtoMapper countryDtoMapper) {
        this.movieTypeDtoMapper = movieTypeDtoMapper;
        this.ageRatingDtoMapper = ageRatingDtoMapper;
        this.ratingDtoMapper = ratingDtoMapper;
        this.genreDtoMapper = genreDtoMapper;
        this.countryDtoMapper = countryDtoMapper;
    }

    @Override
    public MovieDto toDto(Movie entity) {
        if(entity == null)
            return  null;
        MovieDto dto = new MovieDto();
        if(entity.getId() != null)
            dto.id = entity.getId().toString();
        dto.name = entity.getName();
        dto.alternativeName = entity.getAlternativeName();
        dto.year = entity.getYear();
        dto.description = entity.getDescription();
        dto.poster = entity.getPoster();
        dto.backdrop = entity.getBackdrop();
        dto.length = entity.getLength();
        dto.isSeries = entity.isSeries();
        dto.type = movieTypeDtoMapper.toDto(entity.getType());
        dto.ageRating = ageRatingDtoMapper.toDto(entity.getAgeRating());
        for(Rating rating : entity.getRatings())
            dto.ratings.add(ratingDtoMapper.toDto(rating));
        for(Genre genre : entity.getGenres())
            dto.genres.add(genreDtoMapper.toDto(genre));
        for(Country country : entity.getCountries())
            dto.countries.add(countryDtoMapper.toDto(country));
        return dto;
    }

    @Override
    public Movie fromDto(MovieDto dto) {
        if(dto == null)
            return  null;
        Movie entity = new Movie();
        entity.setName(dto.name);
        entity.setAlternativeName(dto.alternativeName);
        entity.setYear(dto.year);
        entity.setDescription(dto.description);
        entity.setPoster(dto.poster);
        entity.setBackdrop(dto.backdrop);
        entity.setLength(dto.length);
        entity.setSeries(dto.isSeries);
        if(dto.type != null)
            entity.setType(movieTypeDtoMapper.fromDto(dto.type));
        if(dto.ageRating != null)
            entity.setAgeRating(ageRatingDtoMapper.fromDto(dto.ageRating));
        for(RatingDto ratingDto : dto.ratings)
            entity.getRatings().add(ratingDtoMapper.fromDto(ratingDto));
        for(GenreDto genreDto : dto.genres)
            entity.getGenres().add(genreDtoMapper.fromDto(genreDto));
        for(CountryDto countryDto : dto.countries)
            entity.getCountries().add(countryDtoMapper.fromDto(countryDto));
        return entity;
    }
}
