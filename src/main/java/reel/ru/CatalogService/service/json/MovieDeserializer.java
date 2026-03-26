package reel.ru.CatalogService.service.json;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.MovieDto;
import reel.ru.CatalogService.dto.poiskkino.MoviePkDto;
import reel.ru.CatalogService.entity.Movie;
import reel.ru.CatalogService.mapper.origin.MovieDtoMapper;
import reel.ru.CatalogService.mapper.poiskkino.MoviePkDtoMapper;

import java.lang.reflect.Type;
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

    public List<Movie> deserializeListBySourceType(String moviesData, String sourceType) throws JsonSyntaxException, IllegalArgumentException {
        List<Movie> movies = new ArrayList<>();
        if (sourceType.equalsIgnoreCase(SourceType.ORIGIN.name())) {
            HashSet<MovieDto> moviesDto = GsonFactory.get().fromJson(moviesData, new TypeToken<HashSet<MovieDto>>() {}.getType());
            for(MovieDto movieDto : moviesDto)
                movies.add(movieDtoMapper.fromDto(movieDto));
            return movies;
        } else if (sourceType.equalsIgnoreCase(SourceType.POISKKINO.name())) {
            HashSet<MoviePkDto> moviesPkDto = GsonFactory.get().fromJson(moviesData, new TypeToken<HashSet<MoviePkDto>>() {}.getType());
            for(MoviePkDto moviePkDto : moviesPkDto)
                movies.add(moviePkDtoMapper.fromDto(moviePkDto));
            return movies;
        } else {
            throw new IllegalArgumentException();
        }
    }
}
