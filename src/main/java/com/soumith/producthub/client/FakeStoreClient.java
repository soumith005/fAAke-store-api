package com.soumith.producthub.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.soumith.producthub.exception.ExternalServiceException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.math.BigDecimal;
import java.util.List;

@Component
public class FakeStoreClient {
    private final RestClient client;

    public FakeStoreClient(RestClient fakeStoreRestClient) {
        this.client = fakeStoreRestClient;
    }

    public List<RemoteProduct> findAll() {
        try {
            return client.get().uri("/products").retrieve()
                    .body(new ParameterizedTypeReference<List<RemoteProduct>>() { });
        } catch (Exception ex) {
            throw new ExternalServiceException("Could not retrieve FakeStore products", ex);
        }
    }

    public RemoteProduct findById(Long id) {
        try {
            return client.get().uri("/products/{id}", id).retrieve().body(RemoteProduct.class);
        } catch (Exception ex) {
            throw new ExternalServiceException("Could not retrieve FakeStore product " + id, ex);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RemoteProduct(Long id, String title, BigDecimal price, String description,
                                String category, String image) { }
}
