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
@Table(name = "review_source")
@NoArgsConstructor
public class ReviewSource {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "title", length = 15, nullable = false, unique = true)
    private String title;

    @Column(name = "name", length = 15, nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "reviewSource")
    private final Set<Rating> ratings = new HashSet<>();

    public ReviewSource(String title, String name) {
        this.title = title;
        this.name = name;
    }
}
