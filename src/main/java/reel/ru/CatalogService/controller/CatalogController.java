package reel.ru.CatalogService.controller;

import com.google.gson.JsonSyntaxException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reel.ru.CatalogService.dto.origin.MovieDto;
import reel.ru.CatalogService.entity.Movie;
import reel.ru.CatalogService.service.json.MovieDeserializer;
import reel.ru.CatalogService.service.MovieService;

import java.util.*;


@RestController
@RequestMapping("/catalog")
public class CatalogController {
    private final MovieDeserializer movieDeserializer;
    private final MovieService movieService;

    public CatalogController(MovieDeserializer movieDeserializer, MovieService movieService) {
        this.movieDeserializer = movieDeserializer;
        this.movieService = movieService;
    }

    @PostMapping(value = "/movie/push", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Set<Movie>> pushMovies(@RequestParam(value = "sourceType", required = false) String sourceType, @RequestBody(required = false) String moviesData) {
        if(sourceType == null || sourceType.isEmpty())
            return ResponseEntity.badRequest().build(); //TODO ParamRequestError
        if(moviesData == null)
            return ResponseEntity.badRequest().build(); //TODO RequestError
        List<Movie> movies;
        try {
            movies = movieDeserializer.deserializeListBySourceType(moviesData, sourceType);
        } catch(JsonSyntaxException e) {
            return ResponseEntity.badRequest().build(); //TODO RequestError
        } catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); //TODO ParamRequestError
        }
        for(Movie movie : movies)
            movieService.saveWithoutDuplicates(movie); //TODO RequestWarning
        return ResponseEntity.ok(null); //TODO RequestWarning
    }

    @GetMapping(value = "/movie/search/{id}")
    public ResponseEntity<MovieDto> searchById(@PathVariable String id) {
        UUID uuid;
        try {
            uuid = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); //TODO ParamRequestError
        }
        return ResponseEntity.ok(movieService.getById(uuid));
    }
}
