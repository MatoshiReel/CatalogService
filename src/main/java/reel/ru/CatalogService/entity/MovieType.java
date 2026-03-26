package reel.ru.CatalogService.entity;

import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "movie_type")
@NoArgsConstructor
public class MovieType {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", length = 25, nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "type")
    private final Set<Movie> movies = new HashSet<>();

    public MovieType(String name) {
        this.name = name;
    }
}
