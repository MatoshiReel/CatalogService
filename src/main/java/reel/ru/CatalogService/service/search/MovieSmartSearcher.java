package reel.ru.CatalogService.service.search;

import co.elastic.clients.elasticsearch._types.query_dsl.MultiMatchQuery;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.client.elc.NativeQueryBuilder;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Component;
import reel.ru.CatalogService.document.MovieDoc;

import java.util.List;

@Component
public class MovieSmartSearcher implements Searcher {
    private final ElasticsearchOperations operations;

    public MovieSmartSearcher(ElasticsearchOperations operations) {
        this.operations = operations;
    }

    /**
     * @return {@link List} of {@link String} with UUID values for {@link reel.ru.CatalogService.entity.Movie} entity.
     */
    @Override
    public List<String> search(String query) throws NullPointerException {
        if(query == null)
            throw new NullPointerException();
        MultiMatchQuery multiMatchQuery = new MultiMatchQuery.Builder().query(query).fields("name").boost(3.0f).fields("alternativeName").boost(2.0f).fields("description").build();
        NativeQuery nativeQuery = new NativeQueryBuilder().withQuery(multiMatchQuery._toQuery()).withMaxResults(30).build();
        SearchHits<MovieDoc> searchHits = operations.search(nativeQuery, MovieDoc.class);
        return searchHits.get().map(SearchHit::getContent).map(MovieDoc::getId).toList();
    }
}