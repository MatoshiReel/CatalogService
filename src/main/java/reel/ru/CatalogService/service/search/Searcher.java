package reel.ru.CatalogService.service.search;

import java.util.List;

public interface Searcher {
    List<String> search(String query);
}
