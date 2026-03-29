package reel.ru.CatalogService.document;

import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.TypeAlias;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Getter
@Document(indexName = "catalog")
@TypeAlias("movie")
public class MovieDoc {
    @Id
    private String id;
    @Field(name = "name", type = FieldType.Text, analyzer = "movie_analyzer")
    private String name;
    @Field(name = "alternativeName", type = FieldType.Text, analyzer = "movie_analyzer")
    private String alternativeName;
    @Field(name = "description", type = FieldType.Text, ignoreAbove = 2048, analyzer = "movie_analyzer")
    private String description;
}
