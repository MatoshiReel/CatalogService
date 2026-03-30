package reel.ru.CatalogService.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "movie")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "alternative_name")
    private String alternativeName;

    @Column(name = "release_year", nullable = false)
    private short year;

    @Column(name = "description", length = 2048)
    private String description;

    @Column(name = "poster", unique = true)
    private String poster;

    @Column(name = "backdrop", unique = true)
    private String backdrop;

    @Column(name = "length")
    private short length;

    @Column(name = "is_series")
    private boolean isSeries = false;

    @ManyToOne
    @JoinColumn(name = "movie_type_id")
    private MovieType type;

    @ManyToOne
    @JoinColumn(name = "age_rating_id")
    private AgeRating ageRating;

    @OneToMany(mappedBy = "movie")
    private final Set<Rating> ratings = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "movie_genre",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private final Set<Genre> genres = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "movie_country",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "country_id")
    )
    private final Set<Country> countries = new HashSet<>();
}
