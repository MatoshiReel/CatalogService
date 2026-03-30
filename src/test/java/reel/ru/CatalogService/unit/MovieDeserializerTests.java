package reel.ru.CatalogService.unit;

import com.google.gson.JsonSyntaxException;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reel.ru.CatalogService.service.json.MovieDeserializer;
import reel.ru.CatalogService.service.json.SourceType;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
public class MovieDeserializerTests {
    @Autowired
    public MovieDeserializer deserializer;

    @Test
    @Order(1)
    @DisplayName("Deserialize with null source type.")
    public void deserializeWithNullSourceTypeTest() {
        String movieJson = "{ \"name\" : \"1+1\" }";
        assertThrows(NullPointerException.class, () -> deserializer.deserializeListBySourceType(movieJson, null));
    }

    @Test
    @Order(2)
    @DisplayName("Deserialize with null movies JSON data.")
    public void deserializeWithNullMoviesDataTest() {
        SourceType sourceType = SourceType.ORIGIN;
        assertThrows(NullPointerException.class, () -> deserializer.deserializeListBySourceType(null, sourceType));
    }

    @Test
    @Order(3)
    @DisplayName("Deserialize with wrong source type.")
    public void deserializeWithWrongSourceTypeTest() {
        String movieJson = "{ \"name\" : \"1+1\" }";
        String sourceType = "wrong_type";
        assertThrows(IllegalArgumentException.class, () -> this.deserializer.deserializeListBySourceType(movieJson, SourceType.valueOf(sourceType)));
    }

    @Test
    @Order(4)
    @DisplayName("Deserialize with wrong movies JSON data.")
    public void deserializeWithWrongMoviesJsonDataTest() {
        String movieJson = "{ \"name\" : \"1+1\" }";
        SourceType sourceType = SourceType.ORIGIN;
        assertThrows(JsonSyntaxException.class, () -> deserializer.deserializeListBySourceType(movieJson, sourceType));
    }

    @Test
    @Order(5)
    @DisplayName("Deserialize with wrong movies JSON format.")
    public void deserializeWithWrongMoviesJsonFormatTest() {
        String movieJson = "{ \"name\" = \"1+1\" ";
        SourceType sourceType = SourceType.ORIGIN;
        assertThrows(JsonSyntaxException.class, () -> deserializer.deserializeListBySourceType(movieJson, sourceType));
    }

    @Test
    @Order(6)
    @DisplayName("Deserialize valid data.")
    public void deserializeWithDataTest() {
        String movieJson = "[ { \"name\" : \"1+1\" } ]";
        SourceType sourceType = SourceType.POISKKINO;
        assertThat(deserializer.deserializeListBySourceType(movieJson, sourceType).getFirst().getName(), equalTo("1+1"));
    }
}
