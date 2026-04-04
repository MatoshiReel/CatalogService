package reel.ru.CatalogService.service.json;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.MovieDto;
import reel.ru.CatalogService.dto.poiskkino.MoviePkDto;
import reel.ru.CatalogService.entity.Movie;
import reel.ru.CatalogService.mapper.origin.MovieDtoMapper;
import reel.ru.CatalogService.mapper.poiskkino.MoviePkDtoMapper;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Component
public class MovieDeserializer {
    private final MoviePkDtoMapper moviePkDtoMapper;
    private final MovieDtoMapper movieDtoMapper;

    public MovieDeserializer(MoviePkDtoMapper moviePkDtoMapper, MovieDtoMapper movieDtoMapper) {
        this.moviePkDtoMapper = moviePkDtoMapper;
        this.movieDtoMapper = movieDtoMapper;
    }

    /**
     * Deserialize JSON {@link String} of the DTO array structure to {@link List} of the {@link Movie} entities.
     * @param moviesJson is a JSON {@link String} with one of the DTO structure.
     * @see MovieDto
     * @see MoviePkDto
     * @see SourceType
     */
    public List<Movie> deserializeListBySourceType(String moviesJson, SourceType sourceType) throws JsonSyntaxException, IllegalArgumentException, NullPointerException {
        List<Movie> movies = new ArrayList<>();
        if(sourceType == null) {
            throw new NullPointerException("sourceType is null");
        } else {
            if (sourceType == SourceType.ORIGIN) {
                HashSet<MovieDto> moviesDto = GsonFactory.get().fromJson(moviesJson, new TypeToken<HashSet<MovieDto>>() {}.getType());
                for(MovieDto movieDto : moviesDto)
                    movies.add(movieDtoMapper.fromDto(movieDto));
                return movies;
            } else if (sourceType == SourceType.POISKKINO) {
                HashSet<MoviePkDto> moviesPkDto = GsonFactory.get().fromJson(moviesJson, new TypeToken<HashSet<MoviePkDto>>() {}.getType());
                for(MoviePkDto moviePkDto : moviesPkDto)
                    movies.add(moviePkDtoMapper.fromDto(moviePkDto));
                return movies;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }
}