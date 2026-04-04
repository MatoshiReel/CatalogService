package reel.ru.CatalogService.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reel.ru.CatalogService.dto.origin.MovieDto;
import reel.ru.CatalogService.entity.*;
import reel.ru.CatalogService.mapper.origin.MovieDtoMapper;
import reel.ru.CatalogService.repository.*;
import reel.ru.CatalogService.service.issue.warning.RequestWarning;
import reel.ru.CatalogService.service.issue.warning.WarningMessageFactory;
import reel.ru.CatalogService.service.issue.warning.WarningReason;

import java.util.*;

@Service
public class MovieService {
    private final MovieTypeRepository movieTypeRepository;
    private final AgeRatingRepository ageRatingRepository;
    private final ReviewSourceRepository reviewSourceRepository;
    private final GenreRepository genreRepository;
    private final CountryRepository countryRepository;
    private final RatingRepository ratingRepository;
    private final MovieRepository movieRepository;
    private final MovieDtoMapper movieDtoMapper;

    public MovieService(MovieTypeRepository movieTypeRepository, AgeRatingRepository ageRatingRepository, ReviewSourceRepository reviewSourceRepository, GenreRepository genreRepository, CountryRepository countryRepository, RatingRepository ratingRepository, MovieRepository movieRepository, MovieDtoMapper movieDtoMapper) {
        this.movieTypeRepository = movieTypeRepository;
        this.ageRatingRepository = ageRatingRepository;
        this.reviewSourceRepository = reviewSourceRepository;
        this.genreRepository = genreRepository;
        this.countryRepository = countryRepository;
        this.ratingRepository = ratingRepository;
        this.movieRepository = movieRepository;
        this.movieDtoMapper = movieDtoMapper;
    }

    @Transactional
    public MovieDto getById(UUID id) throws NullPointerException {
        if(id == null)
            throw new NullPointerException();
        Optional<Movie> movie = movieRepository.findById(id);
        return movie.map(movieDtoMapper::toDto).orElse(null);
    }

    /**
     * Save {@link Movie} entity to the database,
     * if it doesn't exist yet or return {@link RequestWarning} to point out
     * that this movie already exist without duplication.
     * @see RequestWarning
     */
    @Transactional
    public RequestWarning saveWithoutDuplicate(Movie movie) {
        if(movie == null)
            return RequestWarning.builder().warningReason(WarningReason.EMPTY).message(String.format(WarningMessageFactory.get(WarningReason.EMPTY), "movie")).build();
        if(movieRepository.findByNameAndAlternativeNameAndYearAndPoster(movie.getName(), movie.getAlternativeName(), movie.getYear(), movie.getPoster()).isEmpty()) {
            movie.setType(this.saveMovieTypeWithoutDuplicate(movie.getType()));
            movie.setAgeRating(this.saveAgeRatingWithoutDuplicate(movie.getAgeRating()));
            if(!movie.getGenres().isEmpty()) {
                Genre[] genres = movie.getGenres().toArray(new Genre[0]);
                for(Genre genre : genres) {
                    movie.getGenres().remove(genre);
                    movie.getGenres().add(this.saveGenreWithoutDuplicate(genre));
                }
            }
            if(!movie.getCountries().isEmpty()) {
                Country[] countries = movie.getCountries().toArray(new Country[0]);
                for(Country country : countries) {
                    movie.getCountries().remove(country);
                    movie.getCountries().add(this.saveCountryWithoutDuplicate(country));
                }
            }
            movieRepository.save(movie);
            for(Rating rating : movie.getRatings()) {
                rating.setMovie(movie);
                rating.setReviewSource(this.saveReviewSourceWithoutDuplicate(rating.getReviewSource()));
                ratingRepository.save(rating);
            }
            return null;
        } else {
            return RequestWarning.builder().warningReason(WarningReason.DUPLICATION).message(String.format(WarningMessageFactory.get(WarningReason.DUPLICATION), movie.getName())).build();
        }
    }

    public MovieType saveMovieTypeWithoutDuplicate(MovieType movieType) {
        if(movieType != null)
            return movieTypeRepository.findByName(movieType.getName()).orElseGet(() -> movieTypeRepository.save(movieType));
        return null;
    }

    public AgeRating saveAgeRatingWithoutDuplicate(AgeRating ageRating) {
        if(ageRating != null)
            return ageRatingRepository.findByAge(ageRating.getAge()).orElseGet(() -> ageRatingRepository.save(ageRating));
        return null;
    }

    public Genre saveGenreWithoutDuplicate(Genre genre) {
        if(genre != null)
            return genreRepository.findByName(genre.getName()).orElseGet(() -> genreRepository.save(genre));
        return null;
    }

    public Country saveCountryWithoutDuplicate(Country country) {
        if(country != null)
            return countryRepository.findByName(country.getName()).orElseGet(() -> countryRepository.save(country));
        return null;
    }

    public ReviewSource saveReviewSourceWithoutDuplicate(ReviewSource reviewSource) {
        if(reviewSource != null)
            return reviewSourceRepository.findByTitle(reviewSource.getTitle()).orElseGet(() -> reviewSourceRepository.save(reviewSource));
        return null;
    }
}