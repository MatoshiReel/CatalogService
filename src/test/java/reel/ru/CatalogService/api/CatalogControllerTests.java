package reel.ru.CatalogService.api;

import io.restassured.RestAssured;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import reel.ru.CatalogService.service.issue.error.ErrorReason;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.nullValue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CatalogControllerTests {
    @LocalServerPort
    private int port;

    @BeforeAll
    public static void init() {
        RestAssured.baseURI = "http://127.0.0.1/catalog/movie";
    }

    @Nested
    @TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
    @DisplayName("/catalog/movie/push")
    public class MoviesPushTests {
        @Test
        @Order(1)
        @DisplayName("Push movies with null sourceType.")
        public void pushMoviesWithNullParamTest() {
            given().body("some_body").contentType("application/json")
                    .port(port)
                    .post("/push")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("param", equalTo("sourceType"))
                    .body("errorReason", equalTo(ErrorReason.EMPTY.name()));
        }

        @Test
        @Order(2)
        @DisplayName("Push movies with empty sourceType.")
        public void pushMoviesWithEmptyParamTest() {
            given().body("some_body").contentType("application/json")
                    .port(port)
                    .post("/push?sourceType=")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("param", equalTo("sourceType"))
                    .body("errorReason", equalTo(ErrorReason.EMPTY.name()));
        }

        @Test
        @Order(3)
        @DisplayName("Push movies with empty body.")
        public void pushMoviesWithEmptyBodyTest() {
            given().contentType("application/json")
                    .port(port)
                    .post("/push?sourceType=some_type")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("param", nullValue())
                    .body("errorReason", equalTo(ErrorReason.EMPTY.name()));
        }

        @Test
        @Order(4)
        @DisplayName("Push movies with bad param format.")
        public void pushMoviesWithBadParamFormatTest() {
            given().body("[ { \"name\" : \" movie name \" } ]").contentType("application/json")
                    .port(port)
                    .post("/push?sourceType=not_existing_source_type")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("param", equalTo("sourceType"))
                    .body("errorReason", equalTo(ErrorReason.NOT_MATCH.name()));

        }

        @Test
        @Order(5)
        @DisplayName("Push movies with bad JSON in the body.")
        public void pushMoviesWithBadJsonTest() {
            given().body("{ \"name\" : \" movie name \" }").contentType("application/json")
                    .port(port)
                    .post("/push?sourceType=origin")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("param", nullValue())
                    .body("errorReason", equalTo(ErrorReason.JSON_FORMAT.name()));
        }

        @Test
        @Order(6)
        @DisplayName("Push movies with valid data.")
        public void pushMoviesWithValidDataTest() {
            given().body("[ { \"name\" : \" movie name \" } ]").contentType("application/json")
                    .port(port)
                    .post("/push?sourceType=origin")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.OK.value());
        }
    }

    @Nested
    @TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
    @DisplayName("/catalog/movie/search/{id}")
    public class MovieSearchByIdTests {
        @Test
        @Order(1)
        @DisplayName("Search movie by invalid id.")
        public void searchMovieByInvalidIdTest() {
            given().pathParam("id", "1234")
                    .port(port)
                    .get("/search/{id}")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("errorReason", equalTo(ErrorReason.BAD_FORMAT.name()));
        }

        @Test
        @Order(2)
        @DisplayName("Search movie by valid id.")
        public void searchMovieByValidIdTest() {
            given().pathParam("id", UUID.randomUUID())
                    .port(port)
                    .get("/search/{id}")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.OK.value());
        }
    }

    @Nested
    @TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
    @DisplayName("/catalog/movie/search")
    public class MovieSearchByQueryTests {
        @Test
        @Order(1)
        @DisplayName("Search movie by null query.")
        public void searchMovieByNullQueryTest() {
            given()
                    .port(port)
                    .get("/search")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("errorReason", equalTo(ErrorReason.EMPTY.name()));
        }

        @Test
        @Order(2)
        @DisplayName("Search movie by empty query.")
        public void searchMovieByEmptyQueryTest() {
            given().param("query", "")
                    .port(port)
                    .get("/search")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .body("errorReason", equalTo(ErrorReason.EMPTY.name()));
        }

        @Test
        @Order(3)
        @DisplayName("Search movie by valid query.")
        public void searchMovieByValidQueryTest() {
            given().param("query", "1+1")
                    .port(port)
                    .get("/search")
                    .then()
                    .assertThat()
                    .statusCode(HttpStatus.OK.value());
        }
    }
}
