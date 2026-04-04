package reel.ru.CatalogService.mapper.poiskkino;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.poiskkino.MoviePkDto;
import reel.ru.CatalogService.dto.poiskkino.RatingPkDto;
import reel.ru.CatalogService.dto.poiskkino.VotesPkDto;
import reel.ru.CatalogService.entity.Rating;
import reel.ru.CatalogService.entity.ReviewSource;
import reel.ru.CatalogService.mapper.SingleDtoMapper;

import java.util.HashSet;
import java.util.Set;

/**
 * @see RatingPkDto
 * @see MoviePkDto
 */
@Component
public class RatingPkDtoMapper implements SingleDtoMapper<MoviePkDto, Set<Rating>> {
    @Override
    public Set<Rating> fromDto(MoviePkDto dto) {
        RatingPkDto ratingPkDto = dto.rating;
        VotesPkDto votesPkDto = dto.votes;
        Set<Rating> entities = new HashSet<>();
        if(ratingPkDto.kp != 0.0) {
            ReviewSource reviewSource = new ReviewSource("Kp", "Kinopoisk");
            Rating rating = new Rating();
            rating.setReviewSource(reviewSource);
            rating.setScore(ratingPkDto.kp);
            if(votesPkDto != null)
                rating.setVotesCount(votesPkDto.kp);
            entities.add(rating);
        }
        if(ratingPkDto.imdb != 0.0) {
            ReviewSource reviewSource = new ReviewSource("IMDb", "IMDb");
            Rating rating = new Rating();
            rating.setReviewSource(reviewSource);
            rating.setScore(ratingPkDto.imdb);
            if(votesPkDto != null)
                rating.setVotesCount(votesPkDto.imdb);
            entities.add(rating);
        }
        if(ratingPkDto.filmCritics != 0.0) {
            ReviewSource reviewSource = new ReviewSource("FlCr", "Film Critics");
            Rating rating = new Rating();
            rating.setReviewSource(reviewSource);
            rating.setScore(ratingPkDto.filmCritics);
            if(votesPkDto != null)
                rating.setVotesCount(votesPkDto.filmCritics);
            entities.add(rating);
        }
        return entities;
    }
}