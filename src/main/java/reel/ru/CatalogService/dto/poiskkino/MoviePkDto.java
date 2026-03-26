package reel.ru.CatalogService.dto.poiskkino;

import java.util.List;

public class MoviePkDto {
    public String name;
    public String alternativeName;
    public String type;
    public short year;
    public String description;
    public boolean isSeries;
    public short movieLength;
    public short seriesLength;
    public Short ageRating;
    public ImagePkDto poster;
    public ImagePkDto backdrop;
    public RatingPkDto rating;
    public VotesPkDto votes;
    public List<GenrePkDto> genres;
    public List<CountryPkDto> countries;
}
