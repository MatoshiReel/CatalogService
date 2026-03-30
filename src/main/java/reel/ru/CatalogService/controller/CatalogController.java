package reel.ru.CatalogService.controller;

import com.google.gson.JsonSyntaxException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reel.ru.CatalogService.dto.origin.MovieDto;
import reel.ru.CatalogService.entity.Movie;
import reel.ru.CatalogService.service.issue.error.ErrorMessageFactory;
import reel.ru.CatalogService.service.issue.error.ErrorReason;
import reel.ru.CatalogService.service.issue.error.ParamRequestError;
import reel.ru.CatalogService.service.issue.error.RequestError;
import reel.ru.CatalogService.service.json.MovieDeserializer;
import reel.ru.CatalogService.service.MovieService;
import reel.ru.CatalogService.service.issue.warning.RequestWarning;
import reel.ru.CatalogService.service.json.SourceType;
import reel.ru.CatalogService.service.search.MovieSmartSearcher;

import java.util.*;


@RestController
@RequestMapping("/catalog")
public class CatalogController {
    private final MovieDeserializer movieDeserializer;
    private final MovieService movieService;
    private final MovieSmartSearcher movieSmartSearcher;

    public CatalogController(MovieDeserializer movieDeserializer, MovieService movieService, MovieSmartSearcher movieSmartSearcher) {
        this.movieDeserializer = movieDeserializer;
        this.movieService = movieService;
        this.movieSmartSearcher = movieSmartSearcher;
    }

    @PostMapping(value = "/movie/push", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> pushMovies(@RequestParam(value = "sourceType", required = false) String sourceType, @RequestBody(required = false) String moviesData) {
        if(sourceType == null || sourceType.isEmpty())
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("sourceType").errorReason(ErrorReason.EMPTY).message(String.format(ErrorMessageFactory.get(ErrorReason.EMPTY), "sourceType")).build());
        if(moviesData == null)
            return ResponseEntity.badRequest().body(RequestError.builder().errorReason(ErrorReason.EMPTY).message(String.format(ErrorMessageFactory.get(ErrorReason.EMPTY), "body")).build());
        List<Movie> movies;
        try {
            movies = movieDeserializer.deserializeListBySourceType(moviesData, SourceType.valueOf(sourceType.toUpperCase()));
        } catch(JsonSyntaxException e) {
            return ResponseEntity.badRequest().body(RequestError.builder().errorReason(ErrorReason.JSON_FORMAT).message(String.format(ErrorMessageFactory.get(ErrorReason.JSON_FORMAT))).build());
        } catch(NullPointerException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("sourceType").errorReason(ErrorReason.NOT_MATCH).message(String.format(ErrorMessageFactory.get(ErrorReason.NOT_MATCH), sourceType)).build());
        }
        List<RequestWarning> warnings = new ArrayList<>();
        for(Movie movie : movies)
            warnings.add(movieService.saveWithoutDuplicate(movie));
        return ResponseEntity.ok(warnings);
    }

    @GetMapping(value = "/movie/search/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> searchById(@PathVariable String id) {
        UUID uuid;
        try {
            uuid = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("uuid").errorReason(ErrorReason.BAD_FORMAT).message(ErrorMessageFactory.get(ErrorReason.BAD_FORMAT)).build());
        }
        return ResponseEntity.ok(movieService.getById(uuid));
    }

    @GetMapping(value = "/movie/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> search(@RequestParam(value = "query", required = false) String query) {
        if(query == null || query.isEmpty())
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("query").errorReason(ErrorReason.EMPTY).message(String.format(ErrorMessageFactory.get(ErrorReason.EMPTY), "query")).build());
        List<MovieDto> moviesDto = movieSmartSearcher.search(query).stream().map(id -> movieService.getById(UUID.fromString(id))).toList();
        return ResponseEntity.ok(moviesDto);
    }
}
