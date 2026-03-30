package reel.ru.CatalogService.unit;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reel.ru.CatalogService.service.search.MovieSmartSearcher;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
public class MovieSmartSearcherTests {
    @Autowired
    private MovieSmartSearcher smartSearcher;

    @Test
    @Order(1)
    @DisplayName("Search with null query.")
    public void smartSearchWithNullQueryTest() {
        assertThrows(NullPointerException.class, () -> smartSearcher.search(null));
    }

    @Test
    @Order(2)
    @DisplayName("Search with valid query.")
    public void smartSearchWithValidQueryTest() {
        String query = "1+1";
        assertFalse(smartSearcher.search(query).isEmpty());
    }
}
