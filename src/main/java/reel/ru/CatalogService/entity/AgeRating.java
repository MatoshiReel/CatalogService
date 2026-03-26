package reel.ru.CatalogService.entity;

import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "age_rating")
@NoArgsConstructor
public class AgeRating {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "age", nullable = false, unique = true)
    private short age;

    @OneToMany(mappedBy = "ageRating")
    private final Set<Movie> movies = new HashSet<>();

    public AgeRating(short age) {
        this.age = age;
    }
}
