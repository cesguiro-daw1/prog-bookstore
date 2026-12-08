package es.cesguiro.bookstore.persistence.dao.impl;

import es.cesguiro.bookstore.domain.exception.DistributorException;
import es.cesguiro.bookstore.persistence.dao.StockDao;
import es.cesguiro.bookstore.persistence.dao.entity.StockEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Repository
public class StockDaoRest implements StockDao {

    private final RestClient restClient;

    public StockDaoRest(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public Optional<StockEntity> findByIsbn(String isbn) {
        try {
            StockEntity stock = restClient.get()
                    .uri("/stock/{isbn}", isbn)
                    .retrieve()                      // 4xx y 5xx lanzan excepción
                    .body(StockEntity.class);        // JSON -> entity
            return Optional.ofNullable(stock);
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();                 // 404: no distribuyen ese libro
        } catch (RestClientException e) {
            throw new DistributorException(e);       // cualquier otro fallo
        }
    }
}
