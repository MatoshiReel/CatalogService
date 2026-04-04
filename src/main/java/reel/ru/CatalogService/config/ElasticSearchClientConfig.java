package reel.ru.CatalogService.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;


@Configuration
public class ElasticSearchClientConfig extends ElasticsearchConfiguration {
    @Value("${ES_URL}")
    private String url;
    @Value("${ES_SSL_FINGERPRINT}")
    private String ssl;
    @Value("${ES_USERNAME}")
    private String username;
    @Value("${ES_PASSWORD}")
    private String password;

    @Override
    public ClientConfiguration clientConfiguration() {
        return ClientConfiguration.builder()
                .connectedTo(url)
                .usingSsl(ssl)
                .withBasicAuth(username, password)
                .build();
    }
}
