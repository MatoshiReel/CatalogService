package reel.ru.CatalogService.unit;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reel.ru.CatalogService.dto.poiskkino.MoviePkDto;
import reel.ru.CatalogService.entity.Movie;
import reel.ru.CatalogService.entity.MovieType;
import reel.ru.CatalogService.mapper.poiskkino.MoviePkDtoMapper;
import reel.ru.CatalogService.repository.MovieRepository;
import reel.ru.CatalogService.service.MovieService;
import reel.ru.CatalogService.service.issue.warning.WarningReason;
import reel.ru.CatalogService.service.json.GsonFactory;

import java.util.UUID;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
public class MovieServiceTests {
    @Autowired
    private MovieService service;
    @Autowired
    private MoviePkDtoMapper mapper;
    @Autowired
    private MovieRepository repository;
    private final String movieJson = "{\n" +
            "            \"id\": 535341,\n" +
            "            \"name\": \"1+1\",\n" +
            "            \"alternativeName\": \"Intouchables\",\n" +
            "            \"enName\": \"\",\n" +
            "            \"type\": \"movie\",\n" +
            "            \"year\": 2011,\n" +
            "            \"description\": \"Пострадав в результате несчастного случая, богатый аристократ Филипп нанимает в помощники человека, который менее всего подходит для этой работы, – молодого жителя предместья Дрисса, только что освободившегося из тюрьмы. Несмотря на то, что Филипп прикован к инвалидному креслу, Дриссу удается привнести в размеренную жизнь аристократа дух приключений.\",\n" +
            "            \"shortDescription\": \"Аристократ на коляске нанимает в сиделки бывшего заключенного. Искрометная французская комедия с Омаром Си\",\n" +
            "            \"movieLength\": 112,\n" +
            "            \"isSeries\": false,\n" +
            "            \"ticketsOnSale\": false,\n" +
            "            \"ratingMpaa\": \"r\",\n" +
            "            \"ageRating\": 18,\n" +
            "            \"top250\": 4,\n" +
            "            \"typeNumber\": 1,\n" +
            "            \"names\": [\n" +
            "                {\n" +
            "                    \"name\": \"1+1\",\n" +
            "                    \"language\": \"RU\",\n" +
            "                    \"type\": \"Russian title on kinopoisk\"\n" +
            "                },\n" +
            "                {\n" +
            "                    \"name\": \"Intouchables\",\n" +
            "                    \"language\": null,\n" +
            "                    \"type\": \"Original title on kinopoisk\"\n" +
            "                }\n" +
            "            ],\n" +
            "            \"externalId\": {\n" +
            "                \"kpHD\": \"4127663ed234fa8584aeb969ceb02cd8\",\n" +
            "                \"imdb\": \"tt1675434\",\n" +
            "                \"tmdb\": 77338\n" +
            "            },\n" +
            "            \"logo\": {\n" +
            "                \"url\": \"https://image.tmdb.org/t/p/original/hvptcK6WmDqu4xZZ0WuBQ3vYInE.png\",\n" +
            "                \"previewUrl\": \"https://image.tmdb.org/t/p/w500/hvptcK6WmDqu4xZZ0WuBQ3vYInE.png\"\n" +
            "            },\n" +
            "            \"poster\": {\n" +
            "                \"url\": \"https://avatars.mds.yandex.net/get-kinopoisk-image/10900341/caf9f155-1a19-42f1-a0f3-9c8773e9083e/600x900\",\n" +
            "                \"previewUrl\": \"https://avatars.mds.yandex.net/get-kinopoisk-image/10900341/caf9f155-1a19-42f1-a0f3-9c8773e9083e/300x450\"\n" +
            "            },\n" +
            "            \"backdrop\": {\n" +
            "                \"url\": \"https://avatars.mds.yandex.net/get-ott/2385704/2a00000195040905dea964ff4bcf3e9c3df7/1344x756\",\n" +
            "                \"previewUrl\": \"https://avatars.mds.yandex.net/get-ott/2385704/2a00000195040905dea964ff4bcf3e9c3df7/678x380\"\n" +
            "            },\n" +
            "            \"rating\": {\n" +
            "                \"kp\": 8.859,\n" +
            "                \"imdb\": 8.5,\n" +
            "                \"filmCritics\": 6.8,\n" +
            "                \"russianFilmCritics\": 100,\n" +
            "                \"await\": 0\n" +
            "            },\n" +
            "            \"votes\": {\n" +
            "                \"kp\": 2784044,\n" +
            "                \"imdb\": 1000000,\n" +
            "                \"filmCritics\": 127,\n" +
            "                \"russianFilmCritics\": 12,\n" +
            "                \"await\": 0\n" +
            "            },\n" +
            "            \"genres\": [\n" +
            "                {\n" +
            "                    \"name\": \"драма\"\n" +
            "                },\n" +
            "                {\n" +
            "                    \"name\": \"комедия\"\n" +
            "                }\n" +
            "            ],\n" +
            "            \"countries\": [\n" +
            "                {\n" +
            "                    \"name\": \"Франция\"\n" +
            "                }\n" +
            "            ],\n" +
            "            \"releaseYears\": []\n" +
            "        }";

    @Test
    @Order(1)
    @Tag("Save without duplicate.")
    @DisplayName("Save with null parameter.")
    public void saveWithNullTest() {
        assertThat(service.saveWithoutDuplicate(null).getWarningReason(), equalTo(WarningReason.EMPTY));
    }

    @Test
    @Order(2)
    @Tag("Save without duplicate.")
    @DisplayName("Save not existing movie.")
    public void saveWithNotExistingMovieTest() {
        MoviePkDto moviePkDto = GsonFactory.get().fromJson(this.movieJson, MoviePkDto.class);
        Movie movie = mapper.fromDto(moviePkDto);
        Assertions.assertNull(service.saveWithoutDuplicate(movie));
    }

    @Test
    @Order(3)
    @Tag("Save without duplicate.")
    @DisplayName("Save existing movie.")
    public void saveWithExistingMovieTest() {
        MoviePkDto moviePkDto = GsonFactory.get().fromJson(this.movieJson, MoviePkDto.class);
        Movie movie = mapper.fromDto(moviePkDto);
        assertThat(service.saveWithoutDuplicate(movie).getWarningReason(), equalTo(WarningReason.DUPLICATION));
    }

    @Test
    @Order(4)
    @Tag("Save without duplicate.")
    @DisplayName("Save MovieType twins without duplicate.")
    public void saveMovieTypeWithoutDuplicateTest() {
        assertThat(service.saveMovieTypeWithoutDuplicate(new MovieType("origin_type")).getId(), equalTo(service.saveMovieTypeWithoutDuplicate(new MovieType("origin_type")).getId()));
    }

    @Test
    @Order(5)
    @Tag("Get by id.")
    @DisplayName("Get by null id.")
    public void getByNullIdTest() {
        assertThrows(NullPointerException.class, () -> service.getById(null));
    }

    @Test
    @Order(6)
    @Tag("Get by id.")
    @DisplayName("Get by not existing id.")
    public void getByNotExistingIdTest() {
        assertThat(service.getById(UUID.randomUUID()), nullValue());
    }
}
