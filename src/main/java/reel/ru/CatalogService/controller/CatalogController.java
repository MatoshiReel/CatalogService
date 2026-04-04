package reel.ru.CatalogService.controller;

import com.google.gson.JsonSyntaxException;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reel.ru.CatalogService.dto.origin.MovieDto;
import reel.ru.CatalogService.dto.poiskkino.MoviePkDto;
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

@OpenAPIDefinition(info = @Info(title = "CatalogService API", description = "catalog of movies with smart search in the Reel app.", version = "1.0"))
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

    @Tag(name = "Movie Push")
    @Operation(
            summary = "Push new movies to the catalog",
            description = "Accepts a JSON array of movies and deserializes it based on the specified sourceType for saving to the catalog"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Movies saved successfully. May include warnings about duplicates or empty data", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RequestWarning.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request parameter or body", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(oneOf = {ParamRequestError.class, RequestError.class})))
    })
    @PostMapping(value = "/movie/push", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> pushMovies(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "JSON array of movies", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(oneOf = {MovieDto.class, MoviePkDto.class})))
                                                 @RequestBody(required = false) String moviesData, @Parameter(description = "Defines the format of the input JSON (e.g., `origin` or `poiskkino`)") @RequestParam(value = "sourceType", required = false) String sourceType) {
        if(sourceType == null || sourceType.isEmpty())
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("sourceType").errorReason(ErrorReason.EMPTY).message(String.format(ErrorMessageFactory.get(ErrorReason.EMPTY), "sourceType")).build());
        if(moviesData == null)
            return ResponseEntity.badRequest().body(RequestError.builder().errorReason(ErrorReason.EMPTY).message(String.format(ErrorMessageFactory.get(ErrorReason.EMPTY), "body")).build());
        List<RequestWarning> warnings = new ArrayList<>();
        try {
            movieDeserializer.deserializeListBySourceType(moviesData, SourceType.valueOf(sourceType.toUpperCase())).forEach(movie -> warnings.add(movieService.saveWithoutDuplicate(movie)));
        } catch(JsonSyntaxException e) {
            return ResponseEntity.badRequest().body(RequestError.builder().errorReason(ErrorReason.JSON_FORMAT).message(String.format(ErrorMessageFactory.get(ErrorReason.JSON_FORMAT))).build());
        } catch(NullPointerException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("sourceType").errorReason(ErrorReason.NOT_MATCH).message(String.format(ErrorMessageFactory.get(ErrorReason.NOT_MATCH), sourceType)).build());
        }
        return ResponseEntity.ok(warnings);
    }

    @Tag(name = "Movie Search")
    @Operation(
            summary = "Get a movie by UUID",
            description = "Retrieves a movie from the catalog by its UUID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Movie found or empty response", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MovieDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid UUID format", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(oneOf = {ParamRequestError.class, RequestError.class})))
    })
    @GetMapping(value = "/movie/search/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> searchById(@Parameter(description = "UUID of the movie (e.g, xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx)") @PathVariable String id) {
        UUID uuid;
        try {
            uuid = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("uuid").errorReason(ErrorReason.BAD_FORMAT).message(ErrorMessageFactory.get(ErrorReason.BAD_FORMAT)).build());
        }
        return ResponseEntity.ok(movieService.getById(uuid));
    }

    @Tag(name = "Movie Search")
    @Operation(
            summary = "Search movies",
            description = "Searches for movies using a query parameter"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of Movies matching the query or empty response", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MovieDto.class))),
            @ApiResponse(responseCode = "400", description = "Missing query parameter", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(oneOf = {ParamRequestError.class, RequestError.class})))
    })
    @GetMapping(value = "/movie/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> search(@RequestParam(value = "query", required = false) String query) {
        if(query == null || query.isEmpty())
            return ResponseEntity.badRequest().body(ParamRequestError.builder().param("query").errorReason(ErrorReason.EMPTY).message(String.format(ErrorMessageFactory.get(ErrorReason.EMPTY), "query")).build());
        List<MovieDto> moviesDto = movieSmartSearcher.search(query).stream().map(id -> movieService.getById(UUID.fromString(id))).toList();
        return ResponseEntity.ok(moviesDto);
    }
}