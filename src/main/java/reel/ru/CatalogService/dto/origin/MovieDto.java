package reel.ru.CatalogService.dto.origin;


import reel.ru.CatalogService.entity.*;

import java.util.HashSet;
import java.util.Set;

public class MovieDto {
    public String id;
    public String name;
    public String alternativeName;
    public short year;
    public String description;
    public String poster;
    public String backdrop;
    public short length;
    public boolean isSeries = false;
    public MovieTypeDto type;
    public AgeRatingDto ageRating;
    public final Set<RatingDto> ratings = new HashSet<>();
    public final Set<GenreDto> genres = new HashSet<>();
    public final Set<CountryDto> countries = new HashSet<>();
}
